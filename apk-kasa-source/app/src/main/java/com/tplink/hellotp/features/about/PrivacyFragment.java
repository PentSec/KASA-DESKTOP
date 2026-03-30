package com.tplink.hellotp.features.about;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.ConsentUrlHelper;
import u7.i;
import u7.j;
import u7.k;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class PrivacyFragment extends TPFragment {

    private class b extends WebViewClient {
        private b() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }
    }

    private void td() {
        setHasOptionsMenu(true);
        WebView webView = (WebView) this.f21518b.findViewById(i.web_content);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setAllowContentAccess(false);
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setSavePassword(false);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new b());
        webView.loadUrl(ConsentUrlHelper.a(getContext(), ConsentUrlHelper.UserConsentType.PP));
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    public String Vc() {
        return getString(p.about_privacy_policy);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        menuInflater.inflate(k.menu_empty, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_privacy, viewGroup, false);
        td();
        return this.f21518b;
    }
}
