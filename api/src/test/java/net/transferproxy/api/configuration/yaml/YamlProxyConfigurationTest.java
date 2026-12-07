/*
 * MIT License
 *
 * Copyright (c) 2026 Yvan Mazy
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package net.transferproxy.api.configuration.yaml;

import net.transferproxy.api.configuration.ProxyConfiguration;
import net.transferproxy.api.util.ResourceUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class YamlProxyConfigurationTest {

    // A fresh install copies the bundled config.yml and reads it, so it must match the configuration class
    @Test
    void testBundledConfigurationLoads(final @TempDir Path directory) throws IOException {
        final ProxyConfiguration bundled = ResourceUtil.copyAndReadYaml(directory.resolve("config.yml"), YamlProxyConfiguration.class);
        final ProxyConfiguration defaults = new YamlProxyConfiguration();

        assertEquals(defaults.getStatus().getProtocol(), bundled.getStatus().getProtocol());
        assertEquals(defaults.getStatus().getName(), bundled.getStatus().getName());
        assertEquals(defaults.getMiscellaneous().isKickOldProtocol(), bundled.getMiscellaneous().isKickOldProtocol());
    }

}
