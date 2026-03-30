package com.tplink.hellotp.features.thirdpartyintegration;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.helpers.KeyValue;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.network.common.URLBuilder;
import java.util.List;
import pl.l;
import pl.m;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ThirdPartyIntegrationAuthFragment extends TPFragment implements m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f21160k = "ThirdPartyIntegrationAuthFragment";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f21161o = f21160k + "_AUTH_URL";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f21162p = f21160k + "_TOOL_BAR_TITLE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WebView f21163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f21164g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WebViewClient f21165i = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ThirdPartyIntegrationAuthFragment.this.getActivity().onBackPressed();
        }
    }

    class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!TextUtils.isEmpty(str)) {
                r.e(ThirdPartyIntegrationAuthFragment.f21160k, "redirect url" + str);
            }
            List<KeyValue> queryParams = new URLBuilder(str).getQueryParams();
            for (KeyValue keyValue : queryParams) {
                if (keyValue.getKey().equals("status") && (keyValue.getValue() instanceof String)) {
                    String str2 = (String) keyValue.getValue();
                    if (str2.equalsIgnoreCase("SUCCESS")) {
                        ThirdPartyIntegrationAuthFragment.this.Wd(queryParams);
                    } else if (str2.equalsIgnoreCase("FAILED") || str2.equalsIgnoreCase("ACCESS_DENIED")) {
                        ThirdPartyIntegrationAuthFragment.this.Sd();
                    }
                }
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExternalNetwork f21168a;

        c(ExternalNetwork externalNetwork) {
            this.f21168a = externalNetwork;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!((TPFragment) ThirdPartyIntegrationAuthFragment.this).f21519c || ThirdPartyIntegrationAuthFragment.this.f21164g == null) {
                return;
            }
            ThirdPartyIntegrationAuthFragment.this.f21164g.M9(this.f21168a);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!((TPFragment) ThirdPartyIntegrationAuthFragment.this).f21519c || ThirdPartyIntegrationAuthFragment.this.f21164g == null) {
                return;
            }
            ThirdPartyIntegrationAuthFragment.this.f21164g.Jc();
        }
    }

    public interface e {
        void Jc();

        void M9(ExternalNetwork externalNetwork);
    }

    private void Dd(Context context) {
        this.f21163f.clearCache(true);
        this.f21163f.clearHistory();
        this.f21163f.getSettings().setSaveFormData(false);
        CookieManager.getInstance().removeAllCookies(null);
        CookieManager.getInstance().flush();
    }

    private ExternalNetwork Ed(String str) {
        return ExternalNetwork.valueOf(str.toLowerCase());
    }

    private String Gd() {
        return (getArguments() == null || !getArguments().containsKey(f21161o)) ? "" : getArguments().getString(f21161o);
    }

    private void Ld(ExternalNetwork externalNetwork) {
        new Handler().postDelayed(new c(externalNetwork), 1500L);
    }

    public static ThirdPartyIntegrationAuthFragment Od(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f21161o, str);
        ThirdPartyIntegrationAuthFragment thirdPartyIntegrationAuthFragment = new ThirdPartyIntegrationAuthFragment();
        thirdPartyIntegrationAuthFragment.setArguments(bundle);
        return thirdPartyIntegrationAuthFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd() {
        new Handler().postDelayed(new d(), 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd(List<KeyValue> list) {
        for (KeyValue keyValue : list) {
            if (keyValue.getKey().equals("partner") && (keyValue.getValue() instanceof String)) {
                Ld(Ed((String) keyValue.getValue()));
            }
        }
    }

    private void ce() {
        this.f21518b.findViewById(i.back_exit).setOnClickListener(new a());
        if (getArguments() == null || !getArguments().containsKey(f21162p)) {
            return;
        }
        ((TextView) this.f21518b.findViewById(i.tool_bar_title)).setText(getArguments().getString(f21162p));
    }

    private void de() {
        this.f21163f.getSettings().setJavaScriptEnabled(true);
        this.f21163f.setWebViewClient(this.f21165i);
        this.f21163f.getSettings().setAllowContentAccess(false);
        this.f21163f.getSettings().setAllowFileAccess(false);
        this.f21163f.getSettings().setSavePassword(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof e) {
            this.f21164g = (e) activity;
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_third_party_integration_auth, viewGroup, false);
        this.f21518b = viewInflate;
        this.f21163f = (WebView) viewInflate.findViewById(i.web_view);
        ce();
        de();
        if (!TextUtils.isEmpty(Gd())) {
            this.f21163f.loadUrl(Gd());
        }
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Dd(getActivity());
    }

    @Override // pl.m
    public void g1(l lVar) {
    }
}
