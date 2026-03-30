package com.tplink.iot.robot.widget;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.databinding.FragmentRobotFaqBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.g0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotFAQBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003&'(B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003J\b\u0010\n\u001a\u00020\tH\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\u0006\u0010\u0011\u001a\u00020\u0004J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u0012\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016J\u0016\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019R\u0016\u0010\u001e\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006)"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotFAQBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotFaqBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "pd", "Landroid/webkit/WebSettings;", "webSettings", "rd", "", "getLayoutId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "initView", "kd", "onDestroyView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "v", "onClick", "Landroidx/fragment/app/FragmentManager;", "fm", "", "faqUrl", "qd", "g", "Ljava/lang/String;", "mFaqUrl", "", "i", "Z", "isLoadError", "<init>", "()V", "o", "a", "b", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotFAQBottomFragment extends BaseBottomSheetFragment<FragmentRobotFaqBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isLoadError;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f49003k = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mFaqUrl = "";

    /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotFAQBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotFAQBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotFAQBottomFragment$a;", "", "Lcom/tplink/iot/robot/widget/RobotFAQBottomFragment;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotFAQBottomFragment a() {
            return new RobotFAQBottomFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotFAQBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotFAQBottomFragment$b;", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "Lpf0/j;", "onPageFinished", "<init>", "(Lcom/tplink/iot/robot/widget/RobotFAQBottomFragment;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            kotlin.jvm.internal.j.h(view, "view");
            kotlin.jvm.internal.j.h(url, "url");
            super.onPageFinished(view, url);
            if (RobotFAQBottomFragment.this.isLoadError) {
                return;
            }
            RobotFAQBottomFragment.cd(RobotFAQBottomFragment.this).f34219c.setVisibility(8);
            RobotFAQBottomFragment.cd(RobotFAQBottomFragment.this).f34220d.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: RobotFAQBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotFAQBottomFragment$c;", "Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebView;", "view", "", "newProgress", "Lpf0/j;", "onProgressChanged", "<init>", "(Lcom/tplink/iot/robot/widget/RobotFAQBottomFragment;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class c extends WebChromeClient {
        public c() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int i11) {
            kotlin.jvm.internal.j.h(view, "view");
            if (i11 == 100) {
                RobotFAQBottomFragment.cd(RobotFAQBottomFragment.this).f34218b.setVisibility(8);
            } else {
                RobotFAQBottomFragment.cd(RobotFAQBottomFragment.this).f34218b.setProgress(i11);
            }
        }
    }

    public static final /* synthetic */ FragmentRobotFaqBinding cd(RobotFAQBottomFragment robotFAQBottomFragment) {
        return robotFAQBottomFragment.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean jd(RobotFAQBottomFragment this$0, View view, int i11, KeyEvent keyEvent) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (keyEvent.getAction() != 0 || i11 != 4) {
            return false;
        }
        this$0.kd();
        return true;
    }

    private final void pd() {
        if (!g0.g(getContext())) {
            this.isLoadError = true;
            FragmentRobotFaqBinding mBinding = getMBinding();
            mBinding.f34219c.setVisibility(0);
            mBinding.f34220d.setVisibility(8);
            mBinding.f34218b.setVisibility(8);
            return;
        }
        this.isLoadError = false;
        FragmentRobotFaqBinding mBinding2 = getMBinding();
        mBinding2.f34218b.setProgress(0);
        mBinding2.f34218b.setVisibility(0);
        mBinding2.f34219c.setVisibility(8);
        mBinding2.f34220d.loadUrl(this.mFaqUrl);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void rd(WebSettings webSettings) {
        webSettings.setJavaScriptEnabled(true);
        webSettings.setAllowContentAccess(false);
        webSettings.setAllowFileAccess(false);
        webSettings.setSavePassword(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f49003k.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_faq;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true).draggable(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentRobotFaqBinding mBinding = getMBinding();
        mBinding.d(this);
        mBinding.f34218b.setMax(100);
        WebSettings settings = mBinding.f34220d.getSettings();
        kotlin.jvm.internal.j.g(settings, "webview.settings");
        rd(settings);
        mBinding.f34220d.setWebViewClient(new b());
        mBinding.f34220d.setWebChromeClient(new c());
        mBinding.f34220d.setOnKeyListener(new View.OnKeyListener() { // from class: com.tplink.iot.robot.widget.m
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                return RobotFAQBottomFragment.jd(this.f49160a, view, i11, keyEvent);
            }
        });
    }

    public final void kd() {
        if (getMBinding().f34220d.canGoBack()) {
            getMBinding().f34220d.goBack();
        } else {
            dismissAllowingStateLoss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_show_robot_faq_back) {
            dismissAllowingStateLoss();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.web_refresh_layout) {
            pd();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        RobotFAQWebView robotFAQWebView = getMBinding().f34220d;
        robotFAQWebView.stopLoading();
        robotFAQWebView.getSettings().setJavaScriptEnabled(false);
        robotFAQWebView.clearHistory();
        robotFAQWebView.removeAllViews();
        robotFAQWebView.destroy();
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        pd();
    }

    public final void qd(FragmentManager fm2, String faqUrl) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        kotlin.jvm.internal.j.h(faqUrl, "faqUrl");
        showSingle(fm2);
        this.mFaqUrl = faqUrl;
    }
}
