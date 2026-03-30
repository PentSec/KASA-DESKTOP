package com.tplink.iot.privacypolicy.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityPrivacyPolicyBinding;
import com.tplink.iot.privacypolicy.viewmodel.PrivacyPolicyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import com.tplink.libtpnetwork.enumerate.PrivacyType;
import com.tplinkra.iot.messagebroker.AbstractMessageBroker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import org.json.JSONException;
import yf0.l;

/* JADX INFO: compiled from: PrivacyPolicyActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 -2\u00020\u0001:\u0005\u0016\u001a\u001e#&B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0002H\u0003J\b\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u0002H\u0014J\b\u0010\u0013\u001a\u00020\u0002H\u0016J\b\u0010\u0014\u001a\u00020\u0002H\u0016R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010%\u001a\n \"*\u0004\u0018\u00010!0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'¨\u0006."}, d2 = {"Lcom/tplink/iot/privacypolicy/view/PrivacyPolicyActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "yh", "zh", "Bh", "Ah", "", "agree", "needUpdateToCloud", "qh", "initData", "initView", "rh", "uh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStart", StreamFinish.StreamFinishReason.FINISH, "onBackPressed", "Lcom/tplink/iot/databinding/ActivityPrivacyPolicyBinding;", "a", "Lcom/tplink/iot/databinding/ActivityPrivacyPolicyBinding;", "mBinding", "Lcom/tplink/iot/privacypolicy/viewmodel/PrivacyPolicyViewModel;", "b", "Lcom/tplink/iot/privacypolicy/viewmodel/PrivacyPolicyViewModel;", "mViewModel", "Lcom/tplink/libtpnetwork/enumerate/PrivacyType;", "c", "Lcom/tplink/libtpnetwork/enumerate/PrivacyType;", "mPrivacyType", "", "kotlin.jvm.PlatformType", "d", "Ljava/lang/String;", "mWebsiteUrl", "e", "Z", "mUserClickedAgree", "f", "mLoadWebSuccess", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PrivacyPolicyActivity extends BaseActivity {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityPrivacyPolicyBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private PrivacyPolicyViewModel mViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mUserClickedAgree;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mLoadWebSuccess;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f46828g = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private PrivacyType mPrivacyType = PrivacyType.WEEKLY_REPORT;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mWebsiteUrl = v.e(PrivacyType.COMING_LATER);

    /* JADX INFO: renamed from: com.tplink.iot.privacypolicy.view.PrivacyPolicyActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PrivacyPolicyActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/privacypolicy/view/PrivacyPolicyActivity$a;", "", "Landroid/app/Activity;", "activity", "", "sourceFlag", "Lpf0/j;", "a", "Landroidx/fragment/app/Fragment;", "fr", "b", "", "ACTIVITY_RESULT_AGREE", "I", "ACTIVITY_RESULT_DISAGREE", "ACTIVITY_RESULT_ERROR", "INTENT_SOURCE_COMING_LATER", "Ljava/lang/String;", "INTENT_SOURCE_DAILY_SUMMARY", "INTENT_SOURCE_FLAG", "INTENT_SOURCE_WEEKLY_REPORT", "PRIVACY_POLICY_REQUEST_CODE", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Activity activity, String sourceFlag) {
            j.h(activity, "activity");
            j.h(sourceFlag, "sourceFlag");
            Intent intent = new Intent(activity, (Class<?>) PrivacyPolicyActivity.class);
            intent.putExtra("intent_source_flag", sourceFlag);
            activity.startActivityForResult(intent, 2048);
            activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
        }

        public final void b(Fragment fr2, String sourceFlag) {
            j.h(fr2, "fr");
            j.h(sourceFlag, "sourceFlag");
            Intent intent = new Intent(fr2.requireContext(), (Class<?>) PrivacyPolicyActivity.class);
            intent.putExtra("intent_source_flag", sourceFlag);
            fr2.startActivityForResult(intent, 2048);
            fr2.requireActivity().overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PrivacyPolicyActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/privacypolicy/view/PrivacyPolicyActivity$b;", "", "", "rawParams", "Lpf0/j;", "a", "params", AbstractMessageBroker.postMessage, "<init>", "(Lcom/tplink/iot/privacypolicy/view/PrivacyPolicyActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class b {
        public b() {
        }

        private final void a(String str) {
            qb0.a.f("PrivacyPolicyActivity", "handleWebBackToAppResult: rawParams = " + str);
            if (str != null) {
                PrivacyPolicyActivity privacyPolicyActivity = PrivacyPolicyActivity.this;
                try {
                    int i11 = new org.json.b(str).getInt("agree");
                    if (i11 == 0) {
                        privacyPolicyActivity.qh(false, true);
                        return;
                    }
                    if (i11 == 1) {
                        privacyPolicyActivity.qh(true, false);
                        return;
                    }
                    throw new JSONException("Param 'agree' = " + i11 + " is not valid! \nit should be 0 (for disagree) or 1 (for agree)");
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    qb0.a.e("JsInterfaceBack failed: " + e11.getMessage());
                    privacyPolicyActivity.qh(privacyPolicyActivity.mUserClickedAgree, privacyPolicyActivity.mUserClickedAgree);
                }
            }
        }

        @JavascriptInterface
        public final void postMessage(String str) {
            a(str);
        }
    }

    /* JADX INFO: compiled from: PrivacyPolicyActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/iot/privacypolicy/view/PrivacyPolicyActivity$c;", "", "", "params", "Lpf0/j;", "a", AbstractMessageBroker.postMessage, "<init>", "(Lcom/tplink/iot/privacypolicy/view/PrivacyPolicyActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class c {
        public c() {
        }

        private final void a(String str) {
            qb0.a.f("PrivacyPolicyActivity", "handleWebBackToAppResult: params = " + str);
            PrivacyPolicyActivity.this.mUserClickedAgree = true;
        }

        @JavascriptInterface
        public final void postMessage(String str) {
            a(str);
        }
    }

    /* JADX INFO: compiled from: PrivacyPolicyActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/iot/privacypolicy/view/PrivacyPolicyActivity$d;", "", "", "params", "Lpf0/j;", "a", AbstractMessageBroker.postMessage, "<init>", "(Lcom/tplink/iot/privacypolicy/view/PrivacyPolicyActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class d {
        public d() {
        }

        private final void a(String str) {
            if (str != null) {
                PrivacyPolicyActivity privacyPolicyActivity = PrivacyPolicyActivity.this;
                qb0.a.f("PrivacyPolicyActivity", "handleViewPolicyWeb: url = " + str);
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                privacyPolicyActivity.startActivity(intent);
            }
        }

        @JavascriptInterface
        public final void postMessage(String str) {
            a(str);
        }
    }

    /* JADX INFO: compiled from: PrivacyPolicyActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017J&\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010\u000f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/privacypolicy/view/PrivacyPolicyActivity$e;", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", StreamControlType.REQUEST, "Landroid/webkit/WebResourceError;", "error", "Lpf0/j;", "onReceivedError", "", "url", "Landroid/graphics/Bitmap;", "favicon", "onPageStarted", "onPageFinished", "", "a", "Z", "getReceivedError", "()Z", "setReceivedError", "(Z)V", "receivedError", "<init>", "(Lcom/tplink/iot/privacypolicy/view/PrivacyPolicyActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class e extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean receivedError;

        public e() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (this.receivedError) {
                return;
            }
            PrivacyPolicyActivity.this.mLoadWebSuccess = true;
            PrivacyPolicyActivity.this.Ah();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            qb0.a.f("PrivacyPolicyActivity", "onPageStarted: url = " + str);
            PrivacyPolicyActivity.this.Bh();
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(23)
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            j.h(view, "view");
            j.h(request, "request");
            j.h(error, "error");
            super.onReceivedError(view, request, error);
            qb0.a.f("PrivacyPolicyActivity", "onReceivedError: " + ((Object) error.getDescription()));
            this.receivedError = true;
            PrivacyPolicyActivity.this.zh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah() {
        ActivityPrivacyPolicyBinding activityPrivacyPolicyBinding = this.mBinding;
        if (activityPrivacyPolicyBinding == null) {
            j.y("mBinding");
            activityPrivacyPolicyBinding = null;
        }
        activityPrivacyPolicyBinding.f28895d.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bh() {
        ActivityPrivacyPolicyBinding activityPrivacyPolicyBinding = this.mBinding;
        if (activityPrivacyPolicyBinding == null) {
            j.y("mBinding");
            activityPrivacyPolicyBinding = null;
        }
        activityPrivacyPolicyBinding.f28894c.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void initData() {
        /*
            r3 = this;
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r1 = "intent_source_flag"
            java.lang.String r0 = r0.getStringExtra(r1)
            if (r0 == 0) goto L5f
            int r1 = r0.hashCode()
            r2 = -1763019579(0xffffffff96ea74c5, float:-3.787843E-25)
            if (r1 == r2) goto L47
            r2 = 778832275(0x2e6c0993, float:5.366869E-11)
            if (r1 == r2) goto L35
            r2 = 1221187355(0x48c9d71b, float:413368.84)
            if (r1 == r2) goto L20
            goto L4f
        L20:
            java.lang.String r1 = "privacy_for_coming_later"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L29
            goto L4f
        L29:
            uo.z.O()
            com.tplink.libtpnetwork.enumerate.PrivacyType r0 = com.tplink.libtpnetwork.enumerate.PrivacyType.COMING_LATER
            java.lang.String r1 = com.tplink.libbaseui.base.utils.v.e(r0)
            r3.mWebsiteUrl = r1
            goto L5d
        L35:
            java.lang.String r1 = "privacy_for_daily_summary"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3e
            goto L4f
        L3e:
            com.tplink.libtpnetwork.enumerate.PrivacyType r0 = com.tplink.libtpnetwork.enumerate.PrivacyType.DAILY_SUMMARY
            java.lang.String r1 = com.tplink.libbaseui.base.utils.v.e(r0)
            r3.mWebsiteUrl = r1
            goto L5d
        L47:
            java.lang.String r1 = "privacy_for_weekly_report"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
        L4f:
            com.tplink.libtpnetwork.enumerate.PrivacyType r0 = r3.mPrivacyType
            goto L5d
        L52:
            uo.z.O()
            com.tplink.libtpnetwork.enumerate.PrivacyType r0 = com.tplink.libtpnetwork.enumerate.PrivacyType.WEEKLY_REPORT
            java.lang.String r1 = com.tplink.libbaseui.base.utils.v.e(r0)
            r3.mWebsiteUrl = r1
        L5d:
            r3.mPrivacyType = r0
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.privacypolicy.view.PrivacyPolicyActivity.initData():void");
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void initView() {
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.automation_disable_gray));
        ActivityPrivacyPolicyBinding activityPrivacyPolicyBinding = this.mBinding;
        if (activityPrivacyPolicyBinding == null) {
            j.y("mBinding");
            activityPrivacyPolicyBinding = null;
        }
        WebView webView = activityPrivacyPolicyBinding.f28895d;
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new e());
        webView.addJavascriptInterface(new b(), "backToApp");
        webView.addJavascriptInterface(new c(), "clickAgree");
        webView.addJavascriptInterface(new d(), "openBrowser");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh(boolean z11, boolean z12) {
        if (!this.mLoadWebSuccess || this.mPrivacyType == PrivacyType.COMING_LATER) {
            finish();
            return;
        }
        PrivacyPolicyViewModel privacyPolicyViewModel = null;
        if (!z11) {
            PrivacyPolicyViewModel privacyPolicyViewModel2 = this.mViewModel;
            if (privacyPolicyViewModel2 == null) {
                j.y("mViewModel");
            } else {
                privacyPolicyViewModel = privacyPolicyViewModel2;
            }
            privacyPolicyViewModel.A(this.mPrivacyType, false);
            return;
        }
        if (z12) {
            PrivacyPolicyViewModel privacyPolicyViewModel3 = this.mViewModel;
            if (privacyPolicyViewModel3 == null) {
                j.y("mViewModel");
                privacyPolicyViewModel3 = null;
            }
            privacyPolicyViewModel3.A(this.mPrivacyType, true);
        } else {
            setResult(1024);
            finish();
        }
        if (this.mPrivacyType == PrivacyType.WEEKLY_REPORT) {
            PrivacyPolicyViewModel privacyPolicyViewModel4 = this.mViewModel;
            if (privacyPolicyViewModel4 == null) {
                j.y("mViewModel");
            } else {
                privacyPolicyViewModel = privacyPolicyViewModel4;
            }
            privacyPolicyViewModel.F();
        }
    }

    private final void rh() {
        ActivityPrivacyPolicyBinding activityPrivacyPolicyBinding = this.mBinding;
        if (activityPrivacyPolicyBinding == null) {
            j.y("mBinding");
            activityPrivacyPolicyBinding = null;
        }
        activityPrivacyPolicyBinding.f28894c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.privacypolicy.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrivacyPolicyActivity.sh(this.f46837a, view);
            }
        });
        activityPrivacyPolicyBinding.f28892a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.privacypolicy.view.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrivacyPolicyActivity.th(this.f46838a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(PrivacyPolicyActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.yh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(PrivacyPolicyActivity this$0, View view) {
        j.h(this$0, "this$0");
        boolean z11 = this$0.mUserClickedAgree;
        this$0.qh(z11, z11);
    }

    private final void uh() {
        PrivacyPolicyViewModel privacyPolicyViewModel = this.mViewModel;
        if (privacyPolicyViewModel == null) {
            j.y("mViewModel");
            privacyPolicyViewModel = null;
        }
        MutableLiveData<Boolean> mutableLiveDataY = privacyPolicyViewModel.y();
        final l<Boolean, pf0.j> lVar = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.privacypolicy.view.PrivacyPolicyActivity$initObserver$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                if (f0.o()) {
                    f0.j();
                }
                j.g(it, "it");
                if (it.booleanValue()) {
                    f0.w(this.this$0);
                }
            }
        };
        mutableLiveDataY.observe(this, new Observer() { // from class: com.tplink.iot.privacypolicy.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PrivacyPolicyActivity.vh(lVar, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataW = privacyPolicyViewModel.w();
        final l<Boolean, pf0.j> lVar2 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.privacypolicy.view.PrivacyPolicyActivity$initObserver$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                j.g(it, "it");
                if (it.booleanValue()) {
                    this.this$0.setResult(1027);
                    this.this$0.finish();
                }
            }
        };
        mutableLiveDataW.observe(this, new Observer() { // from class: com.tplink.iot.privacypolicy.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PrivacyPolicyActivity.wh(lVar2, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataZ = privacyPolicyViewModel.z();
        final l<Boolean, pf0.j> lVar3 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.privacypolicy.view.PrivacyPolicyActivity$initObserver$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                j.g(it, "it");
                if (it.booleanValue()) {
                    if (this.this$0.mUserClickedAgree) {
                        this.this$0.setResult(1024);
                    } else {
                        this.this$0.setResult(InputDeviceCompat.SOURCE_GAMEPAD);
                    }
                    this.this$0.finish();
                }
            }
        };
        mutableLiveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.privacypolicy.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PrivacyPolicyActivity.xh(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void yh() {
        ActivityPrivacyPolicyBinding activityPrivacyPolicyBinding = this.mBinding;
        if (activityPrivacyPolicyBinding == null) {
            j.y("mBinding");
            activityPrivacyPolicyBinding = null;
        }
        activityPrivacyPolicyBinding.f28894c.setVisibility(8);
        if (g0.g(this)) {
            activityPrivacyPolicyBinding.f28895d.loadUrl(this.mWebsiteUrl);
        } else {
            zh();
        }
        this.mUserClickedAgree = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zh() {
        ActivityPrivacyPolicyBinding activityPrivacyPolicyBinding = this.mBinding;
        if (activityPrivacyPolicyBinding == null) {
            j.y("mBinding");
            activityPrivacyPolicyBinding = null;
        }
        activityPrivacyPolicyBinding.f28895d.setVisibility(8);
        activityPrivacyPolicyBinding.f28894c.setVisibility(0);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.translate_between_interface_fade_in, R.anim.translate_between_interface_bottom_out);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean z11 = this.mUserClickedAgree;
        qh(z11, z11);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mViewModel = (PrivacyPolicyViewModel) new ViewModelProvider(this).get(PrivacyPolicyViewModel.class);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_privacy_policy);
        j.g(contentView, "setContentView<ActivityP…_privacy_policy\n        )");
        this.mBinding = (ActivityPrivacyPolicyBinding) contentView;
        initData();
        initView();
        rh();
        uh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        yh();
    }
}
