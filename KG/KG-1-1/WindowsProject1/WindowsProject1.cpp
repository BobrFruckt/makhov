// Task1_InitialsJump.cpp
// Компиляция: Visual Studio, проект Win32, использование Unicode (рекомендуется)
#define UNICODE
#define _UNICODE
#include <windows.h>
#include <tchar.h>
#include <cmath>
#include <vector>

// Имя класса окна
static const TCHAR CLASS_NAME[] = _T("InitialsJumpClass");
// Заголовок окна
static const TCHAR WINDOW_TITLE[] = _T("Инициалы с анимацией прыжка");

// Структура для хранения данных одной буквы (инициала)
struct Letter {
    wchar_t ch;          // символ буквы
    int x, y;            // координаты левого верхнего угла прямоугольника (статическая позиция)
    COLORREF color;      // цвет буквы
    double yOffset;      // текущее смещение по Y (для прыжка)
    double velocity;     // текущая скорость прыжка
    double phase;        // фаза прыжка (от 0 до 2*PI) – для независимого движения
    bool isJumping;      // активен ли прыжок

    Letter(wchar_t c, int ix, int iy, COLORREF col, double ph)
        : ch(c), x(ix), y(iy), color(col), yOffset(0.0), velocity(0.0), phase(ph), isJumping(true) {
    }
};

// Глобальные данные приложения
struct AppData {
    HWND hwnd;
    std::vector<Letter> letters;
    bool animationEnabled;  // включена ли анимация (для оценки "4-5")
    double gravity;         // ускорение свободного падения (пиксели/тик²)
    double groundY;         // уровень земли (Y, на котором буква стоит)
    double jumpHeight;      // максимальная высота прыжка (пиксели)
    HBRUSH hBackgroundBrush;
} app;

// Прототипы функций
LRESULT CALLBACK WindowProc(HWND hwnd, UINT uMsg, WPARAM wParam, LPARAM lParam);
void DrawLetter(HDC hdc, const Letter& letter);
void UpdateJump(double dt);
void InitLetters();

// Отрисовка одной буквы в её текущей позиции (с учётом yOffset)
void DrawLetter(HDC hdc, const Letter& letter) {
    // Вычисляем текущие координаты
    int currentY = letter.y + static_cast<int>(letter.yOffset);
    // Создаём кисть и перо для буквы
    HPEN hPen = CreatePen(PS_SOLID, 2, letter.color);
    HBRUSH hBrush = CreateSolidBrush(letter.color);
    HGDIOBJ oldPen = SelectObject(hdc, hPen);
    HGDIOBJ oldBrush = SelectObject(hdc, hBrush);

    // Прямоугольник, в котором будет рисоваться буква (размер 60x80)
    RECT rc = { letter.x, currentY, letter.x + 60, currentY + 80 };
    // Заливаем фон прямоугольника цветом буквы (можно и просто обвести)
    Rectangle(hdc, rc.left, rc.top, rc.right, rc.bottom);

    // Вывод текста белым цветом поверх заливки
    SetBkMode(hdc, TRANSPARENT);
    SetTextColor(hdc, RGB(255, 255, 255));
    // Шрифт: Arial, высота 60
    HFONT hFont = CreateFont(60, 0, 0, 0, FW_BOLD, FALSE, FALSE, FALSE,
        DEFAULT_CHARSET, OUT_DEFAULT_PRECIS, CLIP_DEFAULT_PRECIS,
        DEFAULT_QUALITY, DEFAULT_PITCH | FF_DONTCARE, _T("Arial"));
    HGDIOBJ oldFont = SelectObject(hdc, hFont);

    // Центрируем символ в прямоугольнике
    TCHAR str[2] = { letter.ch, 0 };
    SIZE sz;
    GetTextExtentPoint32(hdc, str, 1, &sz);
    int textX = letter.x + (60 - sz.cx) / 2;
    int textY = currentY + (80 - sz.cy) / 2;
    TextOut(hdc, textX, textY, str, 1);

    // Восстановление GDI объектов
    SelectObject(hdc, oldFont);
    DeleteObject(hFont);
    SelectObject(hdc, oldPen);
    SelectObject(hdc, oldBrush);
    DeleteObject(hPen);
    DeleteObject(hBrush);
}

// Обновление физики прыжка для всех букв
void UpdateJump(double dt) {
    if (!app.animationEnabled) return;
    for (auto& letter : app.letters) {
        if (!letter.isJumping) continue;
        // Равноускоренное движение: v = v + g*dt, y = y + v*dt
        letter.velocity += app.gravity * dt;
        letter.yOffset += letter.velocity * dt;

        // Если достигли земли (yOffset <= 0) и скорость направлена вниз, то отскок
        if (letter.yOffset <= 0.0) {
            letter.yOffset = 0.0;
            // Останавливаем, если скорость маленькая, иначе отскок с затуханием
            if (fabs(letter.velocity) < 1.0) {
                letter.velocity = 0.0;
                letter.isJumping = false;   // прыжок закончен
            }
            else {
                // Отскок с коэффициентом восстановления 0.7
                letter.velocity = -letter.velocity * 0.7;
                // Если после отскока скорость слишком мала, прекращаем
                if (fabs(letter.velocity) < 1.0) {
                    letter.velocity = 0.0;
                    letter.isJumping = false;
                }
            }
        }
        // Не даём уйти слишком глубоко под землю (на всякий случай)
        if (letter.yOffset < -app.jumpHeight) {
            letter.yOffset = -app.jumpHeight;
            if (letter.velocity < 0) letter.velocity = -letter.velocity * 0.5;
        }
    }

    // Инициируем новый прыжок для букв, которые не прыгают, с разной периодичностью
    static double timer = 0.0;
    timer += dt;
    if (timer > 1.0) { // каждую секунду проверяем
        timer = 0.0;
        for (auto& letter : app.letters) {
            if (!letter.isJumping) {
                // Разная вероятность начала прыжка в зависимости от фазы
                double prob = (sin(letter.phase + GetTickCount() * 0.001) + 1.0) / 2.0;
                if (prob > 0.7) {
                    letter.isJumping = true;
                    letter.velocity = -sqrt(2.0 * app.gravity * app.jumpHeight); // начальная скорость вверх
                    letter.yOffset = 0.0;
                }
            }
        }
    }
}

// Инициализация инициалов (например, "A" и "B")
void InitLetters() {
    app.letters.clear();
    // Первая буква – красная, X=100, Y=200 (основание)
    app.letters.emplace_back(L'A', 100, 200, RGB(255, 80, 80), 0.0);
    // Вторая буква – зелёная, X=200, Y=200, фаза сдвинута на PI
    app.letters.emplace_back(L'B', 200, 200, RGB(80, 255, 80), 3.14159);
    // Для трёх инициалов можно добавить третью, например, 'C'
    // app.letters.emplace_back(L'C', 300, 200, RGB(80, 80, 255), 1.5);
    app.gravity = 600.0;     // пикселей/сек²
    app.jumpHeight = 80.0;   // максимальная высота прыжка 80 пикселей
    app.animationEnabled = true;
}

// Обработка сообщений окна
LRESULT CALLBACK WindowProc(HWND hwnd, UINT uMsg, WPARAM wParam, LPARAM lParam) {
    switch (uMsg) {
    case WM_CREATE:
        // Устанавливаем таймер для анимации (каждые 20 мс ~ 50 FPS)
        SetTimer(hwnd, 1, 20, NULL);
        app.hwnd = hwnd;
        InitLetters();
        app.hBackgroundBrush = CreateSolidBrush(RGB(240, 240, 240));
        return 0;

    case WM_TIMER:
    {
        static DWORD lastTime = GetTickCount();
        DWORD currentTime = GetTickCount();
        double dt = (currentTime - lastTime) / 1000.0;
        if (dt > 0.05) dt = 0.05; // ограничение
        lastTime = currentTime;
        UpdateJump(dt);
        InvalidateRect(hwnd, NULL, TRUE);
    }
    return 0;

    case WM_PAINT:
    {
        PAINTSTRUCT ps;
        HDC hdc = BeginPaint(hwnd, &ps);
        // Заливка фона
        RECT rc;
        GetClientRect(hwnd, &rc);
        FillRect(hdc, &rc, app.hBackgroundBrush);
        // Рисуем каждую букву
        for (const auto& letter : app.letters) {
            DrawLetter(hdc, letter);
        }
        EndPaint(hwnd, &ps);
    }
    return 0;

    case WM_DESTROY:
        KillTimer(hwnd, 1);
        DeleteObject(app.hBackgroundBrush);
        PostQuitMessage(0);
        return 0;

    default:
        return DefWindowProc(hwnd, uMsg, wParam, lParam);
    }
}

// Регистрация класса окна
bool RegisterWndClass(HINSTANCE hInstance) {
    WNDCLASSEX wc = { sizeof(WNDCLASSEX) };
    wc.style = CS_HREDRAW | CS_VREDRAW;
    wc.lpfnWndProc = WindowProc;
    wc.hInstance = hInstance;
    wc.hCursor = LoadCursor(NULL, IDC_ARROW);
    wc.hbrBackground = (HBRUSH)(COLOR_WINDOW + 1);
    wc.lpszClassName = CLASS_NAME;
    return RegisterClassEx(&wc) != 0;
}

// Создание главного окна
HWND CreateMainWindow(HINSTANCE hInstance, int nCmdShow) {
    HWND hwnd = CreateWindowEx(0, CLASS_NAME, WINDOW_TITLE,
        WS_OVERLAPPEDWINDOW, CW_USEDEFAULT, CW_USEDEFAULT,
        500, 400, NULL, NULL, hInstance, NULL);
    if (hwnd) {
        ShowWindow(hwnd, nCmdShow);
        UpdateWindow(hwnd);
    }
    return hwnd;
}

// Главный цикл сообщений
int MainLoop() {
    MSG msg;
    while (GetMessage(&msg, NULL, 0, 0)) {
        TranslateMessage(&msg);
        DispatchMessage(&msg);
    }
    return (int)msg.wParam;
}

// Точка входа
int WINAPI WinMain(HINSTANCE hInstance, HINSTANCE, LPSTR, int nCmdShow) {
    if (!RegisterWndClass(hInstance)) return 1;
    if (!CreateMainWindow(hInstance, nCmdShow)) return 1;
    return MainLoop();
}