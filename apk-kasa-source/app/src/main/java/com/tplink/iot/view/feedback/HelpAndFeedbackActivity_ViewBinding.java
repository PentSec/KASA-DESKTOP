package com.tplink.iot.view.feedback;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.tplink.iot.widget.viewgroup.AutoScrolledWebView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class HelpAndFeedbackActivity_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HelpAndFeedbackActivity f50162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f50164d;

    class a extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ HelpAndFeedbackActivity f50165c;

        a(HelpAndFeedbackActivity helpAndFeedbackActivity) {
            this.f50165c = helpAndFeedbackActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f50165c.refreshLayout();
        }
    }

    class b extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ HelpAndFeedbackActivity f50167c;

        b(HelpAndFeedbackActivity helpAndFeedbackActivity) {
            this.f50167c = helpAndFeedbackActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f50167c.gotoSelectFeedbackDeviceActivity();
        }
    }

    @UiThread
    public HelpAndFeedbackActivity_ViewBinding(HelpAndFeedbackActivity helpAndFeedbackActivity, View view) {
        this.f50162b = helpAndFeedbackActivity;
        helpAndFeedbackActivity.mLoadingProgress = (ProgressBar) b.c.d(view, R.id.feedback_progressbar, "field 'mLoadingProgress'", ProgressBar.class);
        View viewC = b.c.c(view, R.id.feed_back_reflash_layout, "field 'mRefreshLayout' and method 'refreshLayout'");
        helpAndFeedbackActivity.mRefreshLayout = viewC;
        this.f50163c = viewC;
        viewC.setOnClickListener(new a(helpAndFeedbackActivity));
        helpAndFeedbackActivity.mFeedbackWebView = (AutoScrolledWebView) b.c.d(view, R.id.feed_back_webview, "field 'mFeedbackWebView'", AutoScrolledWebView.class);
        View viewC2 = b.c.c(view, R.id.btn_feedback, "field 'mFeedback' and method 'gotoSelectFeedbackDeviceActivity'");
        helpAndFeedbackActivity.mFeedback = (TextView) b.c.b(viewC2, R.id.btn_feedback, "field 'mFeedback'", TextView.class);
        this.f50164d = viewC2;
        viewC2.setOnClickListener(new b(helpAndFeedbackActivity));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        HelpAndFeedbackActivity helpAndFeedbackActivity = this.f50162b;
        if (helpAndFeedbackActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f50162b = null;
        helpAndFeedbackActivity.mLoadingProgress = null;
        helpAndFeedbackActivity.mRefreshLayout = null;
        helpAndFeedbackActivity.mFeedbackWebView = null;
        helpAndFeedbackActivity.mFeedback = null;
        this.f50163c.setOnClickListener(null);
        this.f50163c = null;
        this.f50164d.setOnClickListener(null);
        this.f50164d = null;
    }
}
