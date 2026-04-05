// Task2_HouseDragDrop.cpp
// Компиляция: Visual Studio, проект Win32, Unicode
#define UNICODE
#define _UNICODE
#include <windows.h>
#include <tchar.h>
#include <vector>

static const TCHAR CLASS_NAME[] = _T("HouseDragClass");
static const TCHAR WINDOW_TITLE[] = _T("Домик в деревне (перетаскивание)");

// Структура для хранения смещения картинки
struct DragData {
    bool isDragging;
    int startX, startY;      // начальная позиция мыши в момент захвата
    int offsetX, offsetY;    // текущее смещение всей сцены
} drag = { false, 0, 0, 0, 0 };

// Функция отрисовки всей сцены с учётом смещения
void DrawScene(HDC hdc, int offsetX, int offsetY) {
    // Для удобства введём локальные координаты со смещением
    auto X = [offsetX](int x) { return x + offsetX; };
    auto Y = [offsetY](int y) { return y + offsetY; };

    // ---- Небо (заливка фона) ----
    RECT rcClient;
    GetClientRect(WindowFromDC(hdc), &rcClient);
    HBRUSH hSkyBrush = CreateSolidBrush(RGB(135, 206, 235)); // светло-голубой
    FillRect(hdc, &rcClient, hSkyBrush);
    DeleteObject(hSkyBrush);

    // ---- Солнце ----
    HBRUSH hSunBrush = CreateSolidBrush(RGB(255, 255, 0));
    HPEN hSunPen = CreatePen(PS_SOLID, 1, RGB(255, 255, 0));
    SelectObject(hdc, hSunBrush);
    SelectObject(hdc, hSunPen);
    Ellipse(hdc, X(500), Y(50), X(580), Y(130));
    DeleteObject(hSunBrush);
    DeleteObject(hSunPen);

    // ---- Трава (зелёный прямоугольник внизу) ----
    HBRUSH hGrassBrush = CreateSolidBrush(RGB(34, 139, 34));
    RECT grassRect = { X(0), Y(250), X(800), Y(450) };
    FillRect(hdc, &grassRect, hGrassBrush);
    DeleteObject(hGrassBrush);

    // ---- Забор (серия вертикальных и горизонтальных линий) ----
    HPEN hFencePen = CreatePen(PS_SOLID, 3, RGB(160, 82, 45));
    SelectObject(hdc, hFencePen);
    for (int i = 0; i < 12; i++) {
        int x = X(30 + i * 40);
        // вертикальные доски
        MoveToEx(hdc, x, Y(260), NULL);
        LineTo(hdc, x, Y(290));
        // горизонтальные перекладины
        if (i % 2 == 0) {
            MoveToEx(hdc, x - 5, Y(270), NULL);
            LineTo(hdc, x + 5, Y(270));
        }
    }
    // горизонтальные брусья
    MoveToEx(hdc, X(20), Y(275), NULL);
    LineTo(hdc, X(500), Y(275));
    MoveToEx(hdc, X(20), Y(285), NULL);
    LineTo(hdc, X(500), Y(285));
    DeleteObject(hFencePen);

    // ---- Дом: стена ----
    HBRUSH hWallBrush = CreateSolidBrush(RGB(210, 180, 140)); // песочный
    HPEN hWallPen = CreatePen(PS_SOLID, 2, RGB(0, 0, 0));
    SelectObject(hdc, hWallBrush);
    SelectObject(hdc, hWallPen);
    Rectangle(hdc, X(200), Y(180), X(380), Y(320));

    // ---- Крыша (треугольник) ----
    POINT roofPoints[3] = { {X(180), Y(180)}, {X(290), Y(120)}, {X(400), Y(180)} };
    HBRUSH hRoofBrush = CreateSolidBrush(RGB(139, 69, 19)); // коричневая
    SelectObject(hdc, hRoofBrush);
    Polygon(hdc, roofPoints, 3);
    DeleteObject(hRoofBrush);

    // ---- Труба ----
    HBRUSH hPipeBrush = CreateSolidBrush(RGB(128, 128, 128));
    SelectObject(hdc, hPipeBrush);
    Rectangle(hdc, X(330), Y(130), X(360), Y(180));
    DeleteObject(hPipeBrush);

    // ---- Окно ----
    HBRUSH hWindowBrush = CreateSolidBrush(RGB(135, 206, 235));
    SelectObject(hdc, hWindowBrush);
    Rectangle(hdc, X(240), Y(220), X(290), Y(270));
    // рама
    HPEN hFramePen = CreatePen(PS_SOLID, 2, RGB(0, 0, 0));
    SelectObject(hdc, hFramePen);
    MoveToEx(hdc, X(265), Y(220), NULL);
    LineTo(hdc, X(265), Y(270));
    MoveToEx(hdc, X(240), Y(245), NULL);
    LineTo(hdc, X(290), Y(245));
    DeleteObject(hFramePen);
    DeleteObject(hWindowBrush);

    // ---- Дверь ----
    HBRUSH hDoorBrush = CreateSolidBrush(RGB(101, 67, 33));
    SelectObject(hdc, hDoorBrush);
    Rectangle(hdc, X(310), Y(250), X(360), Y(320));
    // ручка
    HPEN hHandlePen = CreatePen(PS_SOLID, 2, RGB(255, 215, 0));
    SelectObject(hdc, hHandlePen);
    HBRUSH hHandleBrush = CreateSolidBrush(RGB(255, 215, 0));
    SelectObject(hdc, hHandleBrush);
    Ellipse(hdc, X(350), Y(280), X(357), Y(287));
    DeleteObject(hHandlePen);
    DeleteObject(hHandleBrush);
    DeleteObject(hDoorBrush);

    // ---- Дерево слева ----
    HBRUSH hTrunkBrush = CreateSolidBrush(RGB(102, 51, 0));
    SelectObject(hdc, hTrunkBrush);
    Rectangle(hdc, X(70), Y(200), X(100), Y(320));
    HBRUSH hLeavesBrush = CreateSolidBrush(RGB(0, 128, 0));
    SelectObject(hdc, hLeavesBrush);
    Ellipse(hdc, X(50), Y(160), X(120), Y(220));
    Ellipse(hdc, X(40), Y(180), X(130), Y(240));
    DeleteObject(hTrunkBrush);
    DeleteObject(hLeavesBrush);

    DeleteObject(hWallBrush);
    DeleteObject(hWallPen);
}

// Обработка сообщений
LRESULT CALLBACK WindowProc(HWND hwnd, UINT uMsg, WPARAM wParam, LPARAM lParam) {
    switch (uMsg) {
    case WM_PAINT:
    {
        PAINTSTRUCT ps;
        HDC hdc = BeginPaint(hwnd, &ps);
        DrawScene(hdc, drag.offsetX, drag.offsetY);
        EndPaint(hwnd, &ps);
    }
    return 0;

    case WM_LBUTTONDOWN:
        drag.isDragging = true;
        drag.startX = LOWORD(lParam);
        drag.startY = HIWORD(lParam);
        SetCapture(hwnd);
        return 0;

    case WM_MOUSEMOVE:
        if (drag.isDragging) {
            int newX = LOWORD(lParam);
            int newY = HIWORD(lParam);
            int deltaX = newX - drag.startX;
            int deltaY = newY - drag.startY;
            drag.offsetX += deltaX;
            drag.offsetY += deltaY;
            drag.startX = newX;
            drag.startY = newY;
            InvalidateRect(hwnd, NULL, TRUE);
        }
        return 0;

    case WM_LBUTTONUP:
        if (drag.isDragging) {
            drag.isDragging = false;
            ReleaseCapture();
        }
        return 0;

    case WM_DESTROY:
        PostQuitMessage(0);
        return 0;

    default:
        return DefWindowProc(hwnd, uMsg, wParam, lParam);
    }
}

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

HWND CreateMainWindow(HINSTANCE hInstance, int nCmdShow) {
    HWND hwnd = CreateWindowEx(0, CLASS_NAME, WINDOW_TITLE,
        WS_OVERLAPPEDWINDOW, CW_USEDEFAULT, CW_USEDEFAULT,
        850, 550, NULL, NULL, hInstance, NULL);
    if (hwnd) {
        ShowWindow(hwnd, nCmdShow);
        UpdateWindow(hwnd);
    }
    return hwnd;
}

int MainLoop() {
    MSG msg;
    while (GetMessage(&msg, NULL, 0, 0)) {
        TranslateMessage(&msg);
        DispatchMessage(&msg);
    }
    return (int)msg.wParam;
}

int WINAPI WinMain(HINSTANCE hInstance, HINSTANCE, LPSTR, int nCmdShow) {
    if (!RegisterWndClass(hInstance)) return 1;
    if (!CreateMainWindow(hInstance, nCmdShow)) return 1;
    return MainLoop();
}