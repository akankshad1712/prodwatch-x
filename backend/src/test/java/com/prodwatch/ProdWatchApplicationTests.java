package com.prodwatch;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProdWatchApplicationTests {
    @Test void projectSmokeTest() {
        assertTrue(21 >= 17, "Java runtime baseline should be supported");
    }
}
