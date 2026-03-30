package com.tplink.hellotp.features.about;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.ConsentUrlHelper;
import u7.i;
import u7.j;
import u7.k;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCareServiceAgreementFragment extends TPFragment {

    class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            try {
                Toast.makeText(KasaCareServiceAgreementFragment.this.getContext(), p.error_no_internet_connection_1_5_and_5_1_obc1b, 0).show();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    private void td() {
        setHasOptionsMenu(true);
        WebView webView = (WebView) this.f21518b.findViewById(i.web_content);
        webView.getSettings().setCacheMode(2);
        webView.loadUrl(ConsentUrlHelper.a(getContext(), ConsentUrlHelper.UserConsentType.TOS));
        webView.setWebViewClient(new a());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setAllowContentAccess(false);
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setSavePassword(false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    public String Vc() {
        return getString(p.kasa_care_service_agreement_title);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        menuInflater.inflate(k.menu_empty, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_kasacare_agreement, viewGroup, false);
        td();
        return this.f21518b;
    }
}
