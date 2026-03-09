import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class LibraryServicePublicTest {
    @Test
    void registerShouldValidateTitle() {
        LibraryService s = new LibraryService();
        assertThrows(IllegalArgumentException.class, () -> s.registerBook(null));
    }
}
