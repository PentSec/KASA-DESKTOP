package com.tplink.hellotp.ui.web;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class WebViewerFragment extends TPFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f22953i = "WebViewerFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WebView f22954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f22955g;

    private static class b extends WebViewClient {
        private b() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }
    }

    private void td() {
        if (getArguments() != null) {
            this.f22955g = getArguments().getString("EXTRA_WEB_URL");
        }
    }

    public static WebViewerFragment ud(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_WEB_URL", str);
        WebViewerFragment webViewerFragment = new WebViewerFragment();
        webViewerFragment.setArguments(bundle);
        return webViewerFragment;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_webviewer, viewGroup, false);
        td();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        WebView webView = (WebView) view.findViewById(i.web_content);
        this.f22954f = webView;
        webView.setWebViewClient(new b());
        this.f22954f.getSettings().setJavaScriptEnabled(true);
        this.f22954f.getSettings().setAllowContentAccess(false);
        this.f22954f.getSettings().setAllowFileAccess(false);
        this.f22954f.getSettings().setSavePassword(false);
        if (TextUtils.isEmpty(this.f22955g)) {
            return;
        }
        this.f22954f.loadUrl(this.f22955g);
    }
}
