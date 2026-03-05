import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class laskinTest {

    @Test
    void testAddMe() {
        double result = laskin.addMe(5.0, 3.0);
        assertEquals(8.0, result);
    }

    @Test
    void testAddMeWithNegative() {
        double result = laskin.addMe(-2.0, 3.0);
        assertEquals(1.0, result);
    }

    @Test
    void testSubMe() {
        double result = laskin.subMe(5.0, 3.0);
        assertEquals(2.0, result);
    }

    @Test
    void testSubMeNegativeResult() {
        double result = laskin.subMe(3.0, 5.0);
        assertEquals(-2.0, result);
    }
}