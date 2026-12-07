package com.example.pcwindow;

import android.content.Context;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private static final String LAST_URL = "viewer_url";
    private static final String OPEN_URL = "open_url";
    private static final String VIEWER_CONTROLS = "(() => {"
            + "for (const button of document.querySelectorAll('#vr, #ar')) {"
            + "button.style.setProperty('display', 'none', 'important');"
            + "button.disabled = true;"
            + "}"
            + "})();";

    private EditText viewerAddress;
    private TextView status;
    private FrameLayout viewerContainer;
    private WebView webView;
    private String openUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets padding = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.ime());
            view.setPadding(padding.left, padding.top, padding.right, padding.bottom);
            return insets;
        });

        viewerAddress = findViewById(R.id.viewer_address);
        status = findViewById(R.id.status);
        viewerContainer = findViewById(R.id.viewer_container);
        viewerAddress.setText(getPreferences(MODE_PRIVATE).getString(LAST_URL, ""));
        findViewById(R.id.connect).setOnClickListener(view -> connectFromField());
        viewerAddress.setOnEditorActionListener((view, action, event) -> {
            if (action != EditorInfo.IME_ACTION_GO) {
                return false;
            }
            connectFromField();
            return true;
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (webView == null) {
                    finish();
                    return;
                }
                closeViewer();
                status.setText(R.string.disconnected);
                status.setVisibility(View.VISIBLE);
            }
        });

        if (savedInstanceState != null) {
            String previousUrl = savedInstanceState.getString(OPEN_URL);
            if (previousUrl != null) {
                openViewer(previousUrl);
            }
        }
    }

    private void connectFromField() {
        String url = ViewerAddress.normalize(viewerAddress.getText().toString());
        if (url == null) {
            viewerAddress.setError(getString(R.string.invalid_viewer_url));
            return;
        }
        viewerAddress.setError(null);
        viewerAddress.setText(url);
        getPreferences(MODE_PRIVATE).edit().putString(LAST_URL, url).apply();
        InputMethodManager keyboard =
                (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        keyboard.hideSoftInputFromWindow(viewerAddress.getWindowToken(), 0);
        viewerAddress.clearFocus();
        openViewer(url);
    }

    private void openViewer(String url) {
        closeViewer();
        status.setText(R.string.connecting);
        status.setVisibility(View.VISIBLE);

        WebView viewer = new WebView(this);
        webView = viewer;
        openUrl = url;
        viewer.setVisibility(View.INVISIBLE);
        WebSettings settings = viewer.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        viewer.setWebViewClient(new ViewerClient(url));
        viewerContainer.addView(viewer, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        viewer.loadUrl(url);
    }

    private void closeViewer() {
        WebView viewer = webView;
        webView = null;
        openUrl = null;
        if (viewer != null) {
            viewerContainer.removeView(viewer);
            viewer.destroy();
        }
    }

    private void showFailure(WebView viewer, CharSequence message) {
        if (viewer != webView) {
            return;
        }
        viewer.setVisibility(View.INVISIBLE);
        status.setText(message);
        status.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putString(OPEN_URL, openUrl);
    }

    @Override
    protected void onDestroy() {
        closeViewer();
        super.onDestroy();
    }

    private final class ViewerClient extends WebViewClient {
        private final String url;
        private boolean failed;

        ViewerClient(String url) {
            this.url = url;
        }

        private void fail(WebView viewer, CharSequence message) {
            if (!failed) {
                failed = true;
                showFailure(viewer, message);
            }
        }

        @Override
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            return !request.isForMainFrame() || !isViewerPage(request.getUrl());
        }

        private boolean isViewerPage(Uri uri) {
            return ("/b/".equals(uri.getEncodedPath()) || "/b".equals(uri.getEncodedPath()))
                    && url.equals(ViewerAddress.normalize(uri.toString()));
        }

        @Override
        public void onPageFinished(WebView viewer, String loadedUrl) {
            if (viewer != webView || failed || !isViewerPage(Uri.parse(loadedUrl))) {
                return;
            }
            viewer.evaluateJavascript(VIEWER_CONTROLS, ignored -> {
                if (viewer == webView && !failed) {
                    viewer.setVisibility(View.VISIBLE);
                    status.setVisibility(View.GONE);
                }
            });
        }

        @Override
        public void onReceivedSslError(WebView viewer, SslErrorHandler handler, SslError error) {
            handler.cancel();
            fail(viewer, getString(R.string.certificate_error));
        }

        @Override
        public void onReceivedError(WebView viewer, WebResourceRequest request, WebResourceError error) {
            if (request.isForMainFrame()) {
                int message = error.getErrorCode() == ERROR_FAILED_SSL_HANDSHAKE
                        ? R.string.certificate_error : R.string.connection_error;
                fail(viewer, getString(message));
            }
        }

        @Override
        public void onReceivedHttpError(
                WebView viewer, WebResourceRequest request, WebResourceResponse response) {
            if (request.isForMainFrame()) {
                fail(viewer, getString(R.string.http_error, response.getStatusCode()));
            }
        }

        @Override
        public boolean onRenderProcessGone(WebView viewer, RenderProcessGoneDetail detail) {
            if (viewer == webView) {
                closeViewer();
                status.setText(R.string.viewer_stopped);
                status.setVisibility(View.VISIBLE);
            }
            return true;
        }
    }
}
