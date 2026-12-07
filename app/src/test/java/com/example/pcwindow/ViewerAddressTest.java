package com.example.pcwindow;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class ViewerAddressTest {
    @Test
    public void sameViewerUrlForBothServerModes() {
        String viewerUrl = "https://192.168.1.10:8443/b/";
        assertEquals(viewerUrl, ViewerAddress.normalize("192.168.1.10:8443"));
        assertEquals(viewerUrl, ViewerAddress.normalize("https://192.168.1.10:8443/"));
        assertEquals(viewerUrl, ViewerAddress.normalize("https://192.168.1.10:8443/b"));
        assertEquals(viewerUrl, ViewerAddress.normalize(" " + viewerUrl + " "));
    }

    @Test
    public void normalizesHttpsHostAndDefaultPort() {
        assertEquals("https://viewer.local/b/", ViewerAddress.normalize("HTTPS://Viewer.Local:443/b/"));
        assertEquals("https://[fd00::1]:8443/b/", ViewerAddress.normalize("[fd00::1]:8443"));
    }

    @Test
    public void rejectsOtherPathsAndNonHttpsUrls() {
        assertNull(ViewerAddress.normalize(""));
        assertNull(ViewerAddress.normalize("http://viewer.local/b/"));
        assertNull(ViewerAddress.normalize("https://viewer.local/v1/"));
        assertNull(ViewerAddress.normalize("https://viewer.local:65536/b/"));
        assertNull(ViewerAddress.normalize("https://viewer.local/b/?other=page"));
        assertNull(ViewerAddress.normalize("https://viewer.local/b/#fragment"));
        assertNull(ViewerAddress.normalize("https://name@viewer.local/b/"));
    }
}
