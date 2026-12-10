package io.root.patcher;

import org.gradle.api.GradleException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RootIoFlavorTest {

    @Test
    void acceptsEmptyAndFips() {
        assertEquals("", RootIoPatcherPlugin.normalizeFlavor(null));
        assertEquals("", RootIoPatcherPlugin.normalizeFlavor(""));
        assertEquals("fips", RootIoPatcherPlugin.normalizeFlavor("fips"));
    }

    @Test
    void rejectsAnythingElseCaseSensitive() {
        for (String bad : new String[] {"fedramp", "FIPS", " fips "}) {
            assertThrows(GradleException.class, () -> RootIoPatcherPlugin.normalizeFlavor(bad), bad);
        }
    }
}
