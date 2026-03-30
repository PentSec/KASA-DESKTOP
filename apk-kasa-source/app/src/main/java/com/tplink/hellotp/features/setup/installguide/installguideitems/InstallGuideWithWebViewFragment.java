package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideWithWebViewFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f20749a = "InstallGuideWithWebViewFragment";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f20750b = InstallGuideWithWebViewFragment.class.getSimpleName() + ".EXTRA_EXTERNAL_URL";

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InstallGuideWithWebViewFragment.this.dismiss();
        }
    }

    class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (InstallGuideWithWebViewFragment.this.isVisible()) {
                Toast.makeText(InstallGuideWithWebViewFragment.this.getActivity(), p.error_no_internet_connection_1_5_and_5_1_obc1b, 0).show();
            }
        }
    }

    public static InstallGuideWithWebViewFragment Jc(Bundle bundle) {
        InstallGuideWithWebViewFragment installGuideWithWebViewFragment = new InstallGuideWithWebViewFragment();
        installGuideWithWebViewFragment.setArguments(bundle);
        return installGuideWithWebViewFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(u7.j.fragment_with_exit_webview, viewGroup, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(-1, -1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0030  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewCreated(android.view.View r4, @androidx.annotation.Nullable android.os.Bundle r5) {
        /*
            r3 = this;
            super.onViewCreated(r4, r5)
            int r5 = u7.i.view_exit
            android.view.View r5 = r4.findViewById(r5)
            com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment$a r0 = new com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment$a
            r0.<init>()
            r5.setOnClickListener(r0)
            r5 = 1
            r3.setHasOptionsMenu(r5)
            android.os.Bundle r0 = r3.getArguments()
            if (r0 == 0) goto L30
            android.os.Bundle r0 = r3.getArguments()
            java.lang.String r1 = com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment.f20750b
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L30
            android.os.Bundle r0 = r3.getArguments()
            java.lang.String r0 = r0.getString(r1)
            goto L32
        L30:
            java.lang.String r0 = "https://www.tp-link.com/en/faq-2009.html"
        L32:
            int r1 = u7.i.web_content
            android.view.View r4 = r4.findViewById(r1)
            android.webkit.WebView r4 = (android.webkit.WebView) r4
            android.webkit.WebSettings r1 = r4.getSettings()
            r2 = 2
            r1.setCacheMode(r2)
            r4.loadUrl(r0)
            com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment$b r0 = new com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment$b
            r0.<init>()
            r4.setWebViewClient(r0)
            android.webkit.WebSettings r0 = r4.getSettings()
            r0.setJavaScriptEnabled(r5)
            android.webkit.WebSettings r5 = r4.getSettings()
            r0 = 0
            r5.setAllowContentAccess(r0)
            android.webkit.WebSettings r5 = r4.getSettings()
            r5.setAllowFileAccess(r0)
            android.webkit.WebSettings r4 = r4.getSettings()
            r4.setSavePassword(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
