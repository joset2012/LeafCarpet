package org.meversation.LeafCarpet;

import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 校验 plugin.yml 关键配置存在且正确
 */
class PluginYmlTest {

    @Test
    void pluginYmlHasRequiredFields() throws Exception {
        InputStream in = getClass().getClassLoader().getResourceAsStream("plugin.yml");
        assertNotNull(in, "plugin.yml should exist in resources");

        String content = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        assertTrue(content.contains("name: LeafCarpet"), "plugin.yml must declare the plugin name");
        assertTrue(content.contains("main: org.meversation.LeafCarpet.LeavesPlugin"), "plugin.yml must declare the main class");
        assertTrue(content.contains("api-version:"), "plugin.yml must declare an api-version");
    }
}
