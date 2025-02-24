package gr.aueb.reserveat.util;
import gr.aueb.resreveat.util.SystemDate;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class SystemDateTest {

    @Test
    void testConstructor_WithReflection() throws Exception {
        Constructor<SystemDate> constructor = SystemDate.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        SystemDate instance = constructor.newInstance();
        assertNotNull(instance);
    }

    @Test
    void testNow_ReturnsCurrentDate_WhenNoStubSet() {
        LocalDate today = LocalDate.now();
        assertEquals(today, SystemDate.now());
    }

    @Test
    void testNow_ReturnsStubDate_WhenStubIsSet() throws Exception {
        LocalDate stubDate = LocalDate.of(2025, 2, 24);

        // Reflection για να καλέσουμε την protected μέθοδο setStub
        var setStubMethod = SystemDate.class.getDeclaredMethod("setStub", LocalDate.class);
        setStubMethod.setAccessible(true);
        setStubMethod.invoke(null, stubDate);

        assertEquals(stubDate, SystemDate.now());

        // Καθαρίζουμε το stub
        var removeStubMethod = SystemDate.class.getDeclaredMethod("removeStub");
        removeStubMethod.setAccessible(true);
        removeStubMethod.invoke(null);
    }

    @Test
    void testRemoveStub_RestoresCurrentDate() throws Exception {
        LocalDate stubDate = LocalDate.of(2025, 2, 24);

        // Set stub μέσω Reflection
        var setStubMethod = SystemDate.class.getDeclaredMethod("setStub", LocalDate.class);
        setStubMethod.setAccessible(true);
        setStubMethod.invoke(null, stubDate);
        assertEquals(stubDate, SystemDate.now());

        // Remove stub μέσω Reflection
        var removeStubMethod = SystemDate.class.getDeclaredMethod("removeStub");
        removeStubMethod.setAccessible(true);
        removeStubMethod.invoke(null);
        assertEquals(LocalDate.now(), SystemDate.now());
    }
}
