package com.tplink.iot.weeklyreport.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityWeeklyReportWebBinding;
import com.tplink.iot.weeklyreport.view.WeeklyReportWebActivity;
import com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import qb0.a;
import uo.z;

/* JADX INFO: compiled from: WeeklyReportWebActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002\u0015\u0019B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0003J\b\u0010\f\u001a\u00020\u0002H\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u0002H\u0014J\b\u0010\u0013\u001a\u00020\u0002H\u0014R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lcom/tplink/iot/weeklyreport/view/WeeklyReportWebActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "oh", "qh", "sh", "rh", "nh", "mh", "Landroid/webkit/WebSettings;", LocalDBAbstractLightingEffect.SETTINGS, "ph", "initData", "initView", "jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStart", "onDestroy", "Lcom/tplink/iot/databinding/ActivityWeeklyReportWebBinding;", "a", "Lcom/tplink/iot/databinding/ActivityWeeklyReportWebBinding;", "mBinding", "Lcom/tplink/iot/weeklyreport/viewmodel/WeeklyReportViewModel;", "b", "Lcom/tplink/iot/weeklyreport/viewmodel/WeeklyReportViewModel;", "mViewModel", "", "c", "Ljava/lang/String;", "mWeeklyReportUrl", "", "d", "J", "mPageStartTimestamp", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WeeklyReportWebActivity extends BaseActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityWeeklyReportWebBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private WeeklyReportViewModel mViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long mPageStartTimestamp;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f62416e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mWeeklyReportUrl = "";

    /* JADX INFO: renamed from: com.tplink.iot.weeklyreport.view.WeeklyReportWebActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WeeklyReportWebActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/weeklyreport/view/WeeklyReportWebActivity$a;", "", "Landroid/content/Context;", "context", "", "date", "Lpf0/j;", "a", "INTENT_KEY_WEEKLY_REPORT_DATE", "Ljava/lang/String;", "INTENT_NOTIFICAITON_JUMP_FLAG", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context context, String str) {
            j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) WeeklyReportWebActivity.class);
            intent.putExtra("intent_key_weekly_report_date", str);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: WeeklyReportWebActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J \u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017J\u001c\u0010\u000f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/weeklyreport/view/WeeklyReportWebActivity$b;", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "Landroid/graphics/Bitmap;", "favicon", "Lpf0/j;", "onPageStarted", "Landroid/webkit/WebResourceRequest;", StreamControlType.REQUEST, "Landroid/webkit/WebResourceError;", "error", "onReceivedError", "onPageFinished", "<init>", "(Lcom/tplink/iot/weeklyreport/view/WeeklyReportWebActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            WeeklyReportWebActivity.this.rh();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            a.d("tylertest", "onPageStarted: url = " + str);
            WeeklyReportWebActivity.this.sh();
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(23)
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            j.h(view, "view");
            j.h(request, "request");
            j.h(error, "error");
            a.f("tylertest", "onReceivedError: \n request method = " + request.getMethod() + " \n request requestHeaders = " + request.getRequestHeaders() + " \n request url = " + request.getUrl() + " \n error code = " + error.getErrorCode() + " \n error description = " + ((Object) error.getDescription()));
            WeeklyReportWebActivity.this.qh();
            super.onReceivedError(view, request, error);
        }
    }

    private final void initData() {
        this.mWeeklyReportUrl = v.E() + "&date=" + getIntent().getStringExtra("intent_key_weekly_report_date");
        this.mPageStartTimestamp = System.currentTimeMillis();
    }

    private final void initView() {
        ActivityWeeklyReportWebBinding activityWeeklyReportWebBinding = this.mBinding;
        if (activityWeeklyReportWebBinding == null) {
            j.y("mBinding");
            activityWeeklyReportWebBinding = null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(this, activityWeeklyReportWebBinding.f30584a);
        activityWeeklyReportWebBinding.f30587d.setWebViewClient(new b());
        WebSettings settings = activityWeeklyReportWebBinding.f30587d.getSettings();
        j.g(settings, "webviewWeeklyReport.settings");
        ph(settings);
        activityWeeklyReportWebBinding.f30587d.getSettings().setAllowFileAccess(false);
    }

    private final void jh() {
        ActivityWeeklyReportWebBinding activityWeeklyReportWebBinding = this.mBinding;
        if (activityWeeklyReportWebBinding == null) {
            j.y("mBinding");
            activityWeeklyReportWebBinding = null;
        }
        activityWeeklyReportWebBinding.f30586c.setOnClickListener(new View.OnClickListener() { // from class: ez.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WeeklyReportWebActivity.lh(this.f75467a, view);
            }
        });
        activityWeeklyReportWebBinding.f30584a.setOnClickListener(new View.OnClickListener() { // from class: ez.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WeeklyReportWebActivity.kh(this.f75468a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(WeeklyReportWebActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(WeeklyReportWebActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.oh();
    }

    private final void mh() {
        z.I((System.currentTimeMillis() - this.mPageStartTimestamp) / ((long) 1000));
    }

    private final void nh() {
        z.N();
    }

    private final void oh() {
        ActivityWeeklyReportWebBinding activityWeeklyReportWebBinding = this.mBinding;
        if (activityWeeklyReportWebBinding == null) {
            j.y("mBinding");
            activityWeeklyReportWebBinding = null;
        }
        activityWeeklyReportWebBinding.f30586c.setVisibility(8);
        if (g0.g(this)) {
            activityWeeklyReportWebBinding.f30587d.loadUrl(this.mWeeklyReportUrl);
        } else {
            qh();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void ph(WebSettings webSettings) {
        webSettings.setJavaScriptEnabled(true);
        webSettings.setAllowContentAccess(false);
        webSettings.setAllowFileAccess(false);
        webSettings.setSavePassword(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh() {
        ActivityWeeklyReportWebBinding activityWeeklyReportWebBinding = this.mBinding;
        if (activityWeeklyReportWebBinding == null) {
            j.y("mBinding");
            activityWeeklyReportWebBinding = null;
        }
        activityWeeklyReportWebBinding.f30586c.setVisibility(0);
        activityWeeklyReportWebBinding.f30587d.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rh() {
        ActivityWeeklyReportWebBinding activityWeeklyReportWebBinding = this.mBinding;
        if (activityWeeklyReportWebBinding == null) {
            j.y("mBinding");
            activityWeeklyReportWebBinding = null;
        }
        activityWeeklyReportWebBinding.f30587d.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sh() {
        ActivityWeeklyReportWebBinding activityWeeklyReportWebBinding = this.mBinding;
        if (activityWeeklyReportWebBinding == null) {
            j.y("mBinding");
            activityWeeklyReportWebBinding = null;
        }
        activityWeeklyReportWebBinding.f30586c.setVisibility(8);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mViewModel = (WeeklyReportViewModel) new ViewModelProvider(this).get(WeeklyReportViewModel.class);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_weekly_report_web);
        j.g(contentView, "setContentView<ActivityW…     ).apply {\n\n        }");
        this.mBinding = (ActivityWeeklyReportWebBinding) contentView;
        initData();
        initView();
        jh();
        nh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        ActivityWeeklyReportWebBinding activityWeeklyReportWebBinding = this.mBinding;
        if (activityWeeklyReportWebBinding == null) {
            j.y("mBinding");
            activityWeeklyReportWebBinding = null;
        }
        WebView webView = activityWeeklyReportWebBinding.f30587d;
        webView.stopLoading();
        webView.getSettings().setJavaScriptEnabled(false);
        webView.clearHistory();
        webView.removeAllViews();
        webView.destroy();
        mh();
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        oh();
        WeeklyReportViewModel weeklyReportViewModel = this.mViewModel;
        if (weeklyReportViewModel == null) {
            j.y("mViewModel");
            weeklyReportViewModel = null;
        }
        weeklyReportViewModel.Y();
    }
}
