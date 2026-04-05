package ru.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UsersTest {

    private Users users;

    @BeforeEach
    void setUp() {
        users = new Users();
        users.addUser("Иван", 25, "MALE");
        users.addUser("Мария", 30, "FEMALE");
        users.addUser("Петр", 28, "MALE");
        users.addUser("Анна", 22, "FEMALE");
    }

    @Test
    void testPrintAll() {
        assertEquals(4, users.getAll().size());
        assertDoesNotThrow(() -> users.printAll());
    }

    @Test
    void testGetMales() {
        assertEquals(2, users.getMales().size());
        for (var u : users.getMales()) {
            assertEquals("MALE", u.getGender());
        }
    }

    @Test
    void testGetFemales() {
        assertEquals(2, users.getFemales().size());
        for (var u : users.getFemales()) {
            assertEquals("FEMALE", u.getGender());
        }
    }

    @Test
    void testCount() {
        assertEquals(4, users.count());
        users.addUser("Сергей", 35, "MALE");
        assertEquals(5, users.count());
    }

    @Test
    void testAverageAge() {
        assertEquals(26.25, users.averageAge(), 0.0001);
    }
}