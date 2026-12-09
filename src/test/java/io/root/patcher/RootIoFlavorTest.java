package io.root.patcher;

import org.gradle.api.GradleException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RootIoFlavorTest {

    @Test
    void defaultsToPlain() {
        assertEquals("", RootIoPatcherPlugin.resolveFlavor(null, null));
        assertEquals("", RootIoPatcherPlugin.resolveFlavor("", ""));
    }

    @Test
    void gradlePropertyBeatsEnv() {
        assertEquals("fips", RootIoPatcherPlugin.resolveFlavor("fips", null));
        assertEquals("fips", RootIoPatcherPlugin.resolveFlavor(null, "FIPS"));
        assertEquals("fips", RootIoPatcherPlugin.resolveFlavor(" fips ", "bogus"));
    }

    @Test
    void rejectsUnknownFlavor() {
        assertThrows(GradleException.class, () -> RootIoPatcherPlugin.normalizeFlavor("fedramp"));
    }
}
