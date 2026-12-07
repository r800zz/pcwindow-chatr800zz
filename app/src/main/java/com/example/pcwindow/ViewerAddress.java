package com.example.pcwindow;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;

final class ViewerAddress {
    private ViewerAddress() {
    }

    static String normalize(String address) {
        String input = address.trim();
        if (input.isEmpty()) {
            return null;
        }
        if (!input.contains("://")) {
            input = "https://" + input;
        }
        try {
            URI uri = new URI(input);
            String host = uri.getHost();
            String path = uri.getRawPath();
            int port = uri.getPort();
            if (!"https".equalsIgnoreCase(uri.getScheme()) || host == null
                    || uri.getRawUserInfo() != null || uri.getRawQuery() != null
                    || uri.getRawFragment() != null || port == 0 || port > 65535
                    || !(path.isEmpty() || path.equals("/") || path.equals("/b") || path.equals("/b/"))) {
                return null;
            }
            // WebView omits the default HTTPS port when it reports the loaded URL.
            return new URI("https", null, host.toLowerCase(Locale.ROOT),
                    port == 443 ? -1 : port, "/b/", null, null).toASCIIString();
        } catch (URISyntaxException exception) {
            return null;
        }
    }
}
