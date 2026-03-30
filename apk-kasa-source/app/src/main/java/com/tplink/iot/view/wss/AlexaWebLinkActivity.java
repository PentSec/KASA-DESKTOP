package com.tplink.iot.view.wss;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType;
import com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpnetwork.libwss.bean.params.SkillActiveParams;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;
import yf0.l;

/* JADX INFO: compiled from: AlexaWebLinkActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u001b\u001fB\u0007¢\u0006\u0004\b6\u00107J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J,\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002J\u001c\u0010\u000f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0003J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0014R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/tplink/iot/view/wss/AlexaWebLinkActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "oh", "rh", "sh", "", "code", DefaultStatesBean.KEY_STATE, "scope", "ph", "url", "paramTag", "nh", "Landroid/webkit/WebSettings;", "webSettings", "uh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "onDestroy", "Landroid/webkit/WebView;", "a", "Landroid/webkit/WebView;", "mWebView", "Landroid/widget/ProgressBar;", "b", "Landroid/widget/ProgressBar;", "mLoadingProgress", "c", "Landroid/view/View;", "mRefreshLayout", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType;", "d", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType;", "appType", "e", "Ljava/lang/String;", "linkUrl", "f", "givenRedirectUrl", "Lcom/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel;", "g", "Lcom/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel;", "mViewModel", "", "i", "Z", "isLoadError", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AlexaWebLinkActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private WebView mWebView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ProgressBar mLoadingProgress;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private View mRefreshLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ThirdPartLinkAppType appType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String linkUrl;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String givenRedirectUrl;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ThirdPartLinkViewModel mViewModel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isLoadError;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f57857k = new LinkedHashMap();

    /* JADX INFO: compiled from: AlexaWebLinkActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/wss/AlexaWebLinkActivity$a;", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "", "shouldOverrideUrlLoading", "Lpf0/j;", "onPageFinished", "<init>", "(Lcom/tplink/iot/view/wss/AlexaWebLinkActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            j.h(view, "view");
            j.h(url, "url");
            super.onPageFinished(view, url);
            if (AlexaWebLinkActivity.this.isLoadError) {
                return;
            }
            View view2 = AlexaWebLinkActivity.this.mRefreshLayout;
            WebView webView = null;
            if (view2 == null) {
                j.y("mRefreshLayout");
                view2 = null;
            }
            view2.setVisibility(8);
            WebView webView2 = AlexaWebLinkActivity.this.mWebView;
            if (webView2 == null) {
                j.y("mWebView");
            } else {
                webView = webView2;
            }
            webView.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) throws UnsupportedEncodingException {
            j.h(view, "view");
            j.h(url, "url");
            qb0.a.f("url", url + "");
            if (url.length() > 0) {
                String str = AlexaWebLinkActivity.this.givenRedirectUrl;
                if (str == null) {
                    j.y("givenRedirectUrl");
                    str = null;
                }
                if (str.length() > 0) {
                    String str2 = AlexaWebLinkActivity.this.givenRedirectUrl;
                    if (str2 == null) {
                        j.y("givenRedirectUrl");
                        str2 = null;
                    }
                    if (t.C(url, str2, false, 2, null)) {
                        AlexaWebLinkActivity.this.ph(AlexaWebLinkActivity.this.nh(url, "code="), AlexaWebLinkActivity.this.nh(url, "state="), AlexaWebLinkActivity.this.nh(url, "scope="));
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: AlexaWebLinkActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/wss/AlexaWebLinkActivity$b;", "Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebView;", "view", "", "newProgress", "Lpf0/j;", "onProgressChanged", "<init>", "(Lcom/tplink/iot/view/wss/AlexaWebLinkActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class b extends WebChromeClient {
        public b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int i11) {
            j.h(view, "view");
            ProgressBar progressBar = null;
            if (i11 == 100) {
                ProgressBar progressBar2 = AlexaWebLinkActivity.this.mLoadingProgress;
                if (progressBar2 == null) {
                    j.y("mLoadingProgress");
                } else {
                    progressBar = progressBar2;
                }
                progressBar.setVisibility(8);
                return;
            }
            ProgressBar progressBar3 = AlexaWebLinkActivity.this.mLoadingProgress;
            if (progressBar3 == null) {
                j.y("mLoadingProgress");
            } else {
                progressBar = progressBar3;
            }
            progressBar.setProgress(i11);
        }
    }

    private final void initData() throws UnsupportedEncodingException {
        Serializable serializableExtra = getIntent().getSerializableExtra("app_type");
        if (serializableExtra == null) {
            serializableExtra = ThirdPartLinkAppType.TAPO;
        }
        j.f(serializableExtra, "null cannot be cast to non-null type com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType");
        this.appType = (ThirdPartLinkAppType) serializableExtra;
        String stringExtra = getIntent().getStringExtra("link_url");
        if (stringExtra == null) {
            stringExtra = "https://www.amazon.com/ap/oa?client_id=amzn1.application-oa2-client.06037d9eeed544e1b0490368ab295cae&scope=alexa::skills:account_linking%20frustration_free_setup::device:setup&redirect_uri=https://alexa-ffs.tplinknbu.com/v1/public/ffs/redirect/android&response_type=code&stage=live";
        }
        this.linkUrl = stringExtra;
        this.mViewModel = (ThirdPartLinkViewModel) new ViewModelProvider(this).get(ThirdPartLinkViewModel.class);
        String str = this.linkUrl;
        String str2 = null;
        if (str == null) {
            j.y("linkUrl");
            str = null;
        }
        String strDecode = URLDecoder.decode(nh(str, "redirect_uri="), kotlin.text.d.UTF_8.name());
        j.g(strDecode, "decode(getParamStrFromUr…), Charsets.UTF_8.name())");
        this.givenRedirectUrl = strDecode;
        if (strDecode == null) {
            j.y("givenRedirectUrl");
        } else {
            str2 = strDecode;
        }
        qb0.a.f("redirect_uri:", str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String nh(String url, String paramTag) {
        boolean z11 = true;
        if (url == null || url.length() == 0) {
            return "";
        }
        if (paramTag != null && paramTag.length() != 0) {
            z11 = false;
        }
        if (z11 || !StringsKt__StringsKt.F(url, paramTag, false, 2, null)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int iQ = StringsKt__StringsKt.Q(url, paramTag, 0, false, 6, null) + paramTag.length(); iQ < url.length() && url.charAt(iQ) != '&'; iQ++) {
            sb2.append(url.charAt(iQ));
        }
        String string = sb2.toString();
        j.g(string, "sb.toString()");
        return string;
    }

    private final void oh() {
        setToolbarTitle("");
        View viewFindViewById = findViewById(R.id.web_progressbar);
        j.g(viewFindViewById, "findViewById(R.id.web_progressbar)");
        ProgressBar progressBar = (ProgressBar) viewFindViewById;
        this.mLoadingProgress = progressBar;
        WebView webView = null;
        if (progressBar == null) {
            j.y("mLoadingProgress");
            progressBar = null;
        }
        progressBar.setMax(100);
        ProgressBar progressBar2 = this.mLoadingProgress;
        if (progressBar2 == null) {
            j.y("mLoadingProgress");
            progressBar2 = null;
        }
        progressBar2.setVisibility(0);
        ProgressBar progressBar3 = this.mLoadingProgress;
        if (progressBar3 == null) {
            j.y("mLoadingProgress");
            progressBar3 = null;
        }
        progressBar3.setProgress(0);
        View viewFindViewById2 = findViewById(R.id.web_refresh_layout);
        j.g(viewFindViewById2, "findViewById(R.id.web_refresh_layout)");
        this.mRefreshLayout = viewFindViewById2;
        if (viewFindViewById2 == null) {
            j.y("mRefreshLayout");
            viewFindViewById2 = null;
        }
        viewFindViewById2.setOnClickListener(this);
        View viewFindViewById3 = findViewById(R.id.lwa_webview);
        j.g(viewFindViewById3, "findViewById(R.id.lwa_webview)");
        WebView webView2 = (WebView) viewFindViewById3;
        this.mWebView = webView2;
        if (webView2 == null) {
            j.y("mWebView");
            webView2 = null;
        }
        WebSettings settings = webView2.getSettings();
        j.g(settings, "mWebView.settings");
        uh(settings);
        WebView webView3 = this.mWebView;
        if (webView3 == null) {
            j.y("mWebView");
            webView3 = null;
        }
        webView3.getSettings().setAllowFileAccess(false);
        WebView webView4 = this.mWebView;
        if (webView4 == null) {
            j.y("mWebView");
            webView4 = null;
        }
        webView4.setWebViewClient(new a());
        WebView webView5 = this.mWebView;
        if (webView5 == null) {
            j.y("mWebView");
        } else {
            webView = webView5;
        }
        webView.setWebChromeClient(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ph(String str, String str2, String str3) throws UnsupportedEncodingException {
        runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.wss.g
            @Override // java.lang.Runnable
            public final void run() {
                AlexaWebLinkActivity.qh(this.f57874a);
            }
        });
        ThirdPartLinkViewModel thirdPartLinkViewModel = this.mViewModel;
        ThirdPartLinkAppType thirdPartLinkAppType = null;
        if (thirdPartLinkViewModel == null) {
            j.y("mViewModel");
            thirdPartLinkViewModel = null;
        }
        ThirdPartLinkAppType thirdPartLinkAppType2 = this.appType;
        if (thirdPartLinkAppType2 == null) {
            j.y("appType");
        } else {
            thirdPartLinkAppType = thirdPartLinkAppType2;
        }
        SkillActiveParams skillActiveParams = new SkillActiveParams();
        skillActiveParams.setCode(str);
        skillActiveParams.setState(str2);
        skillActiveParams.setScope(str3);
        pf0.j jVar = pf0.j.f86523a;
        thirdPartLinkViewModel.K(thirdPartLinkAppType, skillActiveParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(AlexaWebLinkActivity this$0) {
        j.h(this$0, "this$0");
        f0.w(this$0);
    }

    private final void rh() {
        ProgressBar progressBar = null;
        String str = null;
        if (!g0.g(this)) {
            this.isLoadError = true;
            View view = this.mRefreshLayout;
            if (view == null) {
                j.y("mRefreshLayout");
                view = null;
            }
            view.setVisibility(0);
            WebView webView = this.mWebView;
            if (webView == null) {
                j.y("mWebView");
                webView = null;
            }
            webView.setVisibility(8);
            ProgressBar progressBar2 = this.mLoadingProgress;
            if (progressBar2 == null) {
                j.y("mLoadingProgress");
            } else {
                progressBar = progressBar2;
            }
            progressBar.setVisibility(8);
            return;
        }
        this.isLoadError = false;
        ProgressBar progressBar3 = this.mLoadingProgress;
        if (progressBar3 == null) {
            j.y("mLoadingProgress");
            progressBar3 = null;
        }
        progressBar3.setProgress(0);
        ProgressBar progressBar4 = this.mLoadingProgress;
        if (progressBar4 == null) {
            j.y("mLoadingProgress");
            progressBar4 = null;
        }
        progressBar4.setVisibility(0);
        View view2 = this.mRefreshLayout;
        if (view2 == null) {
            j.y("mRefreshLayout");
            view2 = null;
        }
        view2.setVisibility(8);
        WebView webView2 = this.mWebView;
        if (webView2 == null) {
            j.y("mWebView");
            webView2 = null;
        }
        String str2 = this.linkUrl;
        if (str2 == null) {
            j.y("linkUrl");
        } else {
            str = str2;
        }
        webView2.loadUrl(str);
    }

    private final void sh() {
        ThirdPartLinkViewModel thirdPartLinkViewModel = this.mViewModel;
        if (thirdPartLinkViewModel == null) {
            j.y("mViewModel");
            thirdPartLinkViewModel = null;
        }
        SingleLiveEvent<Boolean> singleLiveEventX = thirdPartLinkViewModel.X();
        final l<Boolean, pf0.j> lVar = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.wss.AlexaWebLinkActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                f0.j();
                if (org.apache.commons.lang.b.d(bool)) {
                    this.this$0.setResult(-1);
                    this.this$0.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
                    this.this$0.finish();
                } else {
                    if (bool == null || bool.booleanValue()) {
                        return;
                    }
                    f0.F(this.this$0, R.string.common_operation_failed);
                }
            }
        };
        singleLiveEventX.observe(this, new Observer() { // from class: com.tplink.iot.view.wss.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlexaWebLinkActivity.th(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void uh(WebSettings webSettings) {
        webSettings.setJavaScriptEnabled(true);
        webSettings.setAllowContentAccess(false);
        webSettings.setAllowFileAccess(false);
        webSettings.setSavePassword(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        if (v11.getId() == R.id.web_refresh_layout) {
            rh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) throws UnsupportedEncodingException {
        super.onCreate(bundle);
        setContentView(R.layout.activity_wss_account_link_web);
        initData();
        oh();
        rh();
        sh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        WebView webView = this.mWebView;
        WebView webView2 = null;
        if (webView == null) {
            j.y("mWebView");
            webView = null;
        }
        webView.stopLoading();
        WebView webView3 = this.mWebView;
        if (webView3 == null) {
            j.y("mWebView");
            webView3 = null;
        }
        webView3.getSettings().setJavaScriptEnabled(false);
        WebView webView4 = this.mWebView;
        if (webView4 == null) {
            j.y("mWebView");
            webView4 = null;
        }
        webView4.clearHistory();
        WebView webView5 = this.mWebView;
        if (webView5 == null) {
            j.y("mWebView");
            webView5 = null;
        }
        webView5.removeAllViews();
        WebView webView6 = this.mWebView;
        if (webView6 == null) {
            j.y("mWebView");
        } else {
            webView2 = webView6;
        }
        webView2.destroy();
        super.onDestroy();
    }
}
