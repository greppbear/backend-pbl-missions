import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class StringUtilsPublicTest {

    @Test
    void normalizeSpaces_basicCase() {
        assertEquals("hello world", StringUtils.normalizeSpaces("  hello   world  "));
    }

    @Test
    void normalizeSpaces_nullShouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> StringUtils.normalizeSpaces(null));
    }

    @Test
    void reverse_basicCase() {
        assertEquals("cba", StringUtils.reverse("abc"));
    }

    @Test
    void reverse_nullShouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> StringUtils.reverse(null));
    }

    @Test
    void isPalindrome_ignoreCaseAndWhitespace() {
        assertTrue(StringUtils.isPalindrome("Nurses Run"));
    }

    @Test
    void isPalindrome_nullShouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> StringUtils.isPalindrome(null));
    }

    @Test
    void countWords_basicCase() {
        assertEquals(3, StringUtils.countWords("  one   two\nthree  "));
    }

    @Test
    void countWords_blankStringShouldBeZero() {
        assertEquals(0, StringUtils.countWords(" \t\n "));
    }

    @Test
    void countWords_nullShouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> StringUtils.countWords(null));
    }
}
