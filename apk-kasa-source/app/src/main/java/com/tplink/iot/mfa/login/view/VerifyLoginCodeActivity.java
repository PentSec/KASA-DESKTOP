package com.tplink.iot.mfa.login.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.ActivityVerifyLoginCodeBinding;
import com.tplink.iot.mfa.login.VerifyLoginCodeViewModel;
import com.tplink.iot.mfa.login.view.VerifyCodeView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplinkra.iot.events.EventConstants;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: VerifyLoginCodeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\b*\u00013\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001\u001dB\u0007¢\u0006\u0004\b7\u00108J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0014R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00102\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u0006:"}, d2 = {"Lcom/tplink/iot/mfa/login/view/VerifyLoginCodeActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/mfa/login/view/c;", "Lpf0/j;", "initDataBinding", "initData", "vh", "Eh", "Lzy/n;", "Lcom/tplink/cloud/bean/account/result/LoginV2Result;", "tmpDataWrapperResult", "uh", "zh", "th", "Ch", "initView", "rh", "Ah", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Aa", "", "code", "S4", "onPause", "Lcom/tplink/iot/databinding/ActivityVerifyLoginCodeBinding;", "a", "Lcom/tplink/iot/databinding/ActivityVerifyLoginCodeBinding;", "binding", "Lcom/tplink/iot/mfa/login/VerifyLoginCodeViewModel;", "b", "Lcom/tplink/iot/mfa/login/VerifyLoginCodeViewModel;", "verifyLoginCodeViewModel", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView;", "c", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView;", "inputCodeView", "d", "Z", "hasSendInitial", "Landroid/view/View$OnClickListener;", "e", "Landroid/view/View$OnClickListener;", "verifyClickListener", "f", "changeCodeMethodClickListener", "g", "getCodeClickListener", "com/tplink/iot/mfa/login/view/VerifyLoginCodeActivity$b", "i", "Lcom/tplink/iot/mfa/login/view/VerifyLoginCodeActivity$b;", "onInputCodeViewClickListener", "<init>", "()V", "o", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VerifyLoginCodeActivity extends BaseActivity implements c {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityVerifyLoginCodeBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private VerifyLoginCodeViewModel verifyLoginCodeViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private VerifyCodeView inputCodeView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean hasSendInitial;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f46490k = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener verifyClickListener = new View.OnClickListener() { // from class: com.tplink.iot.mfa.login.view.l
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VerifyLoginCodeActivity.Gh(this.f46502a, view);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener changeCodeMethodClickListener = new View.OnClickListener() { // from class: com.tplink.iot.mfa.login.view.m
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VerifyLoginCodeActivity.qh(this.f46503a, view);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener getCodeClickListener = new View.OnClickListener() { // from class: com.tplink.iot.mfa.login.view.n
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VerifyLoginCodeActivity.sh(this.f46504a, view);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b onInputCodeViewClickListener = new b();

    /* JADX INFO: renamed from: com.tplink.iot.mfa.login.view.VerifyLoginCodeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VerifyLoginCodeActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J@\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/mfa/login/view/VerifyLoginCodeActivity$a;", "", "Landroid/app/Activity;", "activity", "", "cloudUsername", "cloudPassword", "mfaProcessId", "Lcom/tplink/iot/mfa/login/view/CodeMethod;", "codeMethod", "", "hasSent", "currentMfaEmail", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String cloudUsername, String cloudPassword, String mfaProcessId, CodeMethod codeMethod, boolean z11, String str) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(cloudUsername, "cloudUsername");
            kotlin.jvm.internal.j.h(cloudPassword, "cloudPassword");
            kotlin.jvm.internal.j.h(mfaProcessId, "mfaProcessId");
            kotlin.jvm.internal.j.h(codeMethod, "codeMethod");
            Intent intent = new Intent(activity, (Class<?>) VerifyLoginCodeActivity.class);
            intent.putExtra("USER_EMAIL", cloudUsername);
            intent.putExtra("USER_PASSWORD", cloudPassword);
            intent.putExtra("MFA_PROCESS_ID", mfaProcessId);
            intent.putExtra("CODE_METHOD", codeMethod);
            intent.putExtra("HAS_GET_CODE_SUCCESS", z11);
            if (!(str == null || str.length() == 0)) {
                intent.putExtra("MFA_EMAIL", str);
            }
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: VerifyLoginCodeActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/mfa/login/view/VerifyLoginCodeActivity$b", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView$a;", "Lpf0/j;", "T3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements VerifyCodeView.a {
        b() {
        }

        @Override // com.tplink.iot.mfa.login.view.VerifyCodeView.a
        public void T3() {
            wb0.a.i(VerifyLoginCodeActivity.this);
        }
    }

    private final void Ah() {
        this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.mfa.login.view.h
            @Override // java.lang.Runnable
            public final void run() {
                VerifyLoginCodeActivity.Bh(this.f46498a);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(VerifyLoginCodeActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding = this$0.binding;
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding2 = null;
        if (activityVerifyLoginCodeBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityVerifyLoginCodeBinding = null;
        }
        activityVerifyLoginCodeBinding.f30491a.setExpanded(false);
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding3 = this$0.binding;
        if (activityVerifyLoginCodeBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityVerifyLoginCodeBinding2 = activityVerifyLoginCodeBinding3;
        }
        activityVerifyLoginCodeBinding2.f30497g.fullScroll(BR.longClickListener);
    }

    private final void Ch() {
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(this);
        final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        kotlin.jvm.internal.j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        builder.q(getString(R.string.session_timeout)).l(R.string.common_ok, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.login.view.p
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                VerifyLoginCodeActivity.Dh(tPLongMaterialDialogV2Create, this, view);
            }
        }).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(TPLongMaterialDialogV2 mTooMuchCodeDialog, VerifyLoginCodeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(mTooMuchCodeDialog, "$mTooMuchCodeDialog");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        mTooMuchCodeDialog.dismiss();
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Eh() {
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(this);
        final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        kotlin.jvm.internal.j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        builder.g(getString(R.string.two_many_code_request_in_24_hours)).l(R.string.common_ok, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.login.view.o
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                VerifyLoginCodeActivity.Fh(tPLongMaterialDialogV2Create, view);
            }
        }).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(TPLongMaterialDialogV2 mTooMuchCodeDialog, View view) {
        kotlin.jvm.internal.j.h(mTooMuchCodeDialog, "$mTooMuchCodeDialog");
        mTooMuchCodeDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(VerifyLoginCodeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        wb0.a.g(this$0);
        VerifyLoginCodeViewModel verifyLoginCodeViewModel = this$0.verifyLoginCodeViewModel;
        VerifyCodeView verifyCodeView = null;
        if (verifyLoginCodeViewModel == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
            verifyLoginCodeViewModel = null;
        }
        VerifyCodeView verifyCodeView2 = this$0.inputCodeView;
        if (verifyCodeView2 == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
        } else {
            verifyCodeView = verifyCodeView2;
        }
        verifyLoginCodeViewModel.s(verifyCodeView.getCode());
    }

    private final void initData() {
        VerifyLoginCodeViewModel verifyLoginCodeViewModel = this.verifyLoginCodeViewModel;
        VerifyLoginCodeViewModel verifyLoginCodeViewModel2 = null;
        if (verifyLoginCodeViewModel == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
            verifyLoginCodeViewModel = null;
        }
        verifyLoginCodeViewModel.f46452c = getIntent().getStringExtra("USER_EMAIL");
        VerifyLoginCodeViewModel verifyLoginCodeViewModel3 = this.verifyLoginCodeViewModel;
        if (verifyLoginCodeViewModel3 == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
            verifyLoginCodeViewModel3 = null;
        }
        verifyLoginCodeViewModel3.f46453d = getIntent().getStringExtra("USER_PASSWORD");
        VerifyLoginCodeViewModel verifyLoginCodeViewModel4 = this.verifyLoginCodeViewModel;
        if (verifyLoginCodeViewModel4 == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
            verifyLoginCodeViewModel4 = null;
        }
        verifyLoginCodeViewModel4.f46454e = getIntent().getStringExtra("MFA_PROCESS_ID");
        VerifyLoginCodeViewModel verifyLoginCodeViewModel5 = this.verifyLoginCodeViewModel;
        if (verifyLoginCodeViewModel5 == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
            verifyLoginCodeViewModel5 = null;
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("CODE_METHOD");
        kotlin.jvm.internal.j.f(serializableExtra, "null cannot be cast to non-null type com.tplink.iot.mfa.login.view.CodeMethod");
        verifyLoginCodeViewModel5.B((CodeMethod) serializableExtra);
        this.hasSendInitial = getIntent().getBooleanExtra("HAS_GET_CODE_SUCCESS", false);
        VerifyLoginCodeViewModel verifyLoginCodeViewModel6 = this.verifyLoginCodeViewModel;
        if (verifyLoginCodeViewModel6 == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
            verifyLoginCodeViewModel6 = null;
        }
        String stringExtra = getIntent().getStringExtra("MFA_EMAIL");
        if (stringExtra == null) {
            VerifyLoginCodeViewModel verifyLoginCodeViewModel7 = this.verifyLoginCodeViewModel;
            if (verifyLoginCodeViewModel7 == null) {
                kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
            } else {
                verifyLoginCodeViewModel2 = verifyLoginCodeViewModel7;
            }
            stringExtra = verifyLoginCodeViewModel2.f46452c;
        }
        verifyLoginCodeViewModel6.f46455f = stringExtra;
    }

    private final void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_verify_login_code);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…tivity_verify_login_code)");
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding = (ActivityVerifyLoginCodeBinding) contentView;
        this.binding = activityVerifyLoginCodeBinding;
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding2 = null;
        if (activityVerifyLoginCodeBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityVerifyLoginCodeBinding = null;
        }
        activityVerifyLoginCodeBinding.h(this.verifyClickListener);
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding3 = this.binding;
        if (activityVerifyLoginCodeBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityVerifyLoginCodeBinding3 = null;
        }
        activityVerifyLoginCodeBinding3.d(this.changeCodeMethodClickListener);
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding4 = this.binding;
        if (activityVerifyLoginCodeBinding4 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityVerifyLoginCodeBinding2 = activityVerifyLoginCodeBinding4;
        }
        activityVerifyLoginCodeBinding2.e(this.getCodeClickListener);
    }

    private final void initView() {
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding = this.binding;
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding2 = null;
        if (activityVerifyLoginCodeBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityVerifyLoginCodeBinding = null;
        }
        activityVerifyLoginCodeBinding.f(Boolean.valueOf(com.tplink.libbaseui.base.core.m.i()));
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding3 = this.binding;
        if (activityVerifyLoginCodeBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityVerifyLoginCodeBinding3 = null;
        }
        View view = activityVerifyLoginCodeBinding3.f30496f;
        kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.iot.mfa.login.view.VerifyCodeView");
        VerifyCodeView verifyCodeView = (VerifyCodeView) view;
        this.inputCodeView = verifyCodeView;
        if (verifyCodeView == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
            verifyCodeView = null;
        }
        verifyCodeView.setOnTextChangeListener(this);
        VerifyCodeView verifyCodeView2 = this.inputCodeView;
        if (verifyCodeView2 == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
            verifyCodeView2 = null;
        }
        verifyCodeView2.P();
        wb0.a.i(this);
        VerifyCodeView verifyCodeView3 = this.inputCodeView;
        if (verifyCodeView3 == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
            verifyCodeView3 = null;
        }
        verifyCodeView3.setOnViewClickedListener(this.onInputCodeViewClickListener);
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding4 = this.binding;
        if (activityVerifyLoginCodeBinding4 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityVerifyLoginCodeBinding2 = activityVerifyLoginCodeBinding4;
        }
        activityVerifyLoginCodeBinding2.f30494d.setEnabled(false);
        Ah();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(VerifyLoginCodeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        wb0.a.g(this$0);
        ChangeCodeMethodBottomSheetDialogFragment changeCodeMethodBottomSheetDialogFragment = new ChangeCodeMethodBottomSheetDialogFragment();
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        changeCodeMethodBottomSheetDialogFragment.showSingle(supportFragmentManager);
    }

    private final void rh() {
        f0.w(this);
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding = this.binding;
        VerifyLoginCodeViewModel verifyLoginCodeViewModel = null;
        if (activityVerifyLoginCodeBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityVerifyLoginCodeBinding = null;
        }
        activityVerifyLoginCodeBinding.f30493c.k();
        VerifyLoginCodeViewModel verifyLoginCodeViewModel2 = this.verifyLoginCodeViewModel;
        if (verifyLoginCodeViewModel2 == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
        } else {
            verifyLoginCodeViewModel = verifyLoginCodeViewModel2;
        }
        verifyLoginCodeViewModel.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(VerifyLoginCodeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.rh();
    }

    private final void th() {
        gotoMainActivity();
        finish();
        y00.b.f92962a.W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uh(zy.n<LoginV2Result> nVar) {
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding = null;
        VerifyCodeView verifyCodeView = null;
        VerifyCodeView verifyCodeView2 = null;
        if (nVar.b() != 0 || nVar.a() == null) {
            ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding2 = this.binding;
            if (activityVerifyLoginCodeBinding2 == null) {
                kotlin.jvm.internal.j.y("binding");
            } else {
                activityVerifyLoginCodeBinding = activityVerifyLoginCodeBinding2;
            }
            activityVerifyLoginCodeBinding.f30494d.f();
            f0.C(this, getString(R.string.account_login_common_failed_tip));
            return;
        }
        LoginV2Result loginV2ResultA = nVar.a();
        if (kotlin.jvm.internal.j.c("0", loginV2ResultA.getErrorCode())) {
            VerifyLoginCodeViewModel verifyLoginCodeViewModel = this.verifyLoginCodeViewModel;
            if (verifyLoginCodeViewModel == null) {
                kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
                verifyLoginCodeViewModel = null;
            }
            ft.a.d(verifyLoginCodeViewModel.f46452c, loginV2ResultA.getErrorCode());
        } else {
            ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding3 = this.binding;
            if (activityVerifyLoginCodeBinding3 == null) {
                kotlin.jvm.internal.j.y("binding");
                activityVerifyLoginCodeBinding3 = null;
            }
            activityVerifyLoginCodeBinding3.f30494d.f();
            VerifyLoginCodeViewModel verifyLoginCodeViewModel2 = this.verifyLoginCodeViewModel;
            if (verifyLoginCodeViewModel2 == null) {
                kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
                verifyLoginCodeViewModel2 = null;
            }
            ft.a.e(verifyLoginCodeViewModel2.f46452c);
            f0.j();
        }
        String errorCode = loginV2ResultA.getErrorCode();
        if (errorCode != null) {
            int iHashCode = errorCode.hashCode();
            if (iHashCode != 48) {
                if (iHashCode != 1335971250) {
                    if (iHashCode != 1335971466) {
                        if (iHashCode == 1335971492 && errorCode.equals("-20681")) {
                            Ch();
                            return;
                        }
                    } else if (errorCode.equals("-20676")) {
                        VerifyCodeView verifyCodeView3 = this.inputCodeView;
                        if (verifyCodeView3 == null) {
                            kotlin.jvm.internal.j.y("inputCodeView");
                        } else {
                            verifyCodeView = verifyCodeView3;
                        }
                        String string = getString(R.string.error_too_many_attampt_with_one_code);
                        kotlin.jvm.internal.j.g(string, "getString(R.string.error…ny_attampt_with_one_code)");
                        verifyCodeView.N(string);
                        return;
                    }
                } else if (errorCode.equals("-20607")) {
                    VerifyCodeView verifyCodeView4 = this.inputCodeView;
                    if (verifyCodeView4 == null) {
                        kotlin.jvm.internal.j.y("inputCodeView");
                    } else {
                        verifyCodeView2 = verifyCodeView4;
                    }
                    String string2 = getString(R.string.error_incorrect_code);
                    kotlin.jvm.internal.j.g(string2, "getString(R.string.error_incorrect_code)");
                    verifyCodeView2.N(string2);
                    return;
                }
            } else if (errorCode.equals("0")) {
                if (com.tplink.libbaseui.base.core.m.i()) {
                    zh();
                } else {
                    kt.c.m();
                    gotoMainActivity();
                }
                uo.p.n();
                return;
            }
        }
        f0.C(this, getString(R.string.account_login_common_failed_tip));
    }

    private final void vh() {
        VerifyLoginCodeViewModel verifyLoginCodeViewModel = (VerifyLoginCodeViewModel) ViewModelProviders.of(this).get(VerifyLoginCodeViewModel.class);
        this.verifyLoginCodeViewModel = verifyLoginCodeViewModel;
        VerifyLoginCodeViewModel verifyLoginCodeViewModel2 = null;
        if (verifyLoginCodeViewModel == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
            verifyLoginCodeViewModel = null;
        }
        verifyLoginCodeViewModel.B(CodeMethod.PUSH);
        VerifyLoginCodeViewModel verifyLoginCodeViewModel3 = this.verifyLoginCodeViewModel;
        if (verifyLoginCodeViewModel3 == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
            verifyLoginCodeViewModel3 = null;
        }
        verifyLoginCodeViewModel3.u().observe(this, new Observer() { // from class: com.tplink.iot.mfa.login.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyLoginCodeActivity.wh(this.f46499a, (CodeMethod) obj);
            }
        });
        VerifyLoginCodeViewModel verifyLoginCodeViewModel4 = this.verifyLoginCodeViewModel;
        if (verifyLoginCodeViewModel4 == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
            verifyLoginCodeViewModel4 = null;
        }
        LiveData<zy.n<LoginV2Result>> liveDataT = verifyLoginCodeViewModel4.t();
        final yf0.l<zy.n<LoginV2Result>, pf0.j> lVar = new yf0.l<zy.n<LoginV2Result>, pf0.j>() { // from class: com.tplink.iot.mfa.login.view.VerifyLoginCodeActivity$initViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<LoginV2Result> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<LoginV2Result> tmpDataWrapperResult) {
                VerifyLoginCodeActivity verifyLoginCodeActivity = this.this$0;
                kotlin.jvm.internal.j.g(tmpDataWrapperResult, "tmpDataWrapperResult");
                verifyLoginCodeActivity.uh(tmpDataWrapperResult);
            }
        };
        liveDataT.observe(this, new Observer() { // from class: com.tplink.iot.mfa.login.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyLoginCodeActivity.xh(lVar, obj);
            }
        });
        VerifyLoginCodeViewModel verifyLoginCodeViewModel5 = this.verifyLoginCodeViewModel;
        if (verifyLoginCodeViewModel5 == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
        } else {
            verifyLoginCodeViewModel2 = verifyLoginCodeViewModel5;
        }
        LiveData<zy.n<CloudResult<Void>>> liveDataW = verifyLoginCodeViewModel2.w();
        final yf0.l<zy.n<CloudResult<Void>>, pf0.j> lVar2 = new yf0.l<zy.n<CloudResult<Void>>, pf0.j>() { // from class: com.tplink.iot.mfa.login.view.VerifyLoginCodeActivity$initViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CloudResult<Void>> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<CloudResult<Void>> nVar) {
                f0.j();
                ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding = null;
                if (nVar.b() == 0) {
                    ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding2 = this.this$0.binding;
                    if (activityVerifyLoginCodeBinding2 == null) {
                        kotlin.jvm.internal.j.y("binding");
                    } else {
                        activityVerifyLoginCodeBinding = activityVerifyLoginCodeBinding2;
                    }
                    activityVerifyLoginCodeBinding.f30493c.l();
                    return;
                }
                if (nVar.a() == null || nVar.a().getErrorCode() != -20662) {
                    ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding3 = this.this$0.binding;
                    if (activityVerifyLoginCodeBinding3 == null) {
                        kotlin.jvm.internal.j.y("binding");
                    } else {
                        activityVerifyLoginCodeBinding = activityVerifyLoginCodeBinding3;
                    }
                    activityVerifyLoginCodeBinding.f30493c.i();
                    f0.A(this.this$0, R.string.common_operation_failed);
                    return;
                }
                ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding4 = this.this$0.binding;
                if (activityVerifyLoginCodeBinding4 == null) {
                    kotlin.jvm.internal.j.y("binding");
                } else {
                    activityVerifyLoginCodeBinding = activityVerifyLoginCodeBinding4;
                }
                activityVerifyLoginCodeBinding.f30493c.i();
                this.this$0.Eh();
            }
        };
        liveDataW.observe(this, new Observer() { // from class: com.tplink.iot.mfa.login.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyLoginCodeActivity.yh(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(VerifyLoginCodeActivity this$0, CodeMethod codeMethod) {
        String string;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        VerifyLoginCodeViewModel verifyLoginCodeViewModel = null;
        if (this$0.hasSendInitial) {
            ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding = this$0.binding;
            if (activityVerifyLoginCodeBinding == null) {
                kotlin.jvm.internal.j.y("binding");
                activityVerifyLoginCodeBinding = null;
            }
            activityVerifyLoginCodeBinding.f30493c.l();
            this$0.hasSendInitial = false;
        } else {
            this$0.rh();
        }
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding2 = this$0.binding;
        if (activityVerifyLoginCodeBinding2 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityVerifyLoginCodeBinding2 = null;
        }
        TextView textView = activityVerifyLoginCodeBinding2.f30500o;
        CodeMethod codeMethod2 = CodeMethod.EMAIL;
        if (codeMethod == codeMethod2) {
            Object[] objArr = new Object[1];
            VerifyLoginCodeViewModel verifyLoginCodeViewModel2 = this$0.verifyLoginCodeViewModel;
            if (verifyLoginCodeViewModel2 == null) {
                kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
                verifyLoginCodeViewModel2 = null;
            }
            objArr[0] = verifyLoginCodeViewModel2.f46455f;
            string = this$0.getString(R.string.verify_login_code_subtitle_via_emial, objArr);
        } else {
            string = this$0.getString(R.string.verify_login_code_subtitle_via_push, this$0.getString(jt.c.INSTANCE.c()));
        }
        textView.setText(string);
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding3 = this$0.binding;
        if (activityVerifyLoginCodeBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityVerifyLoginCodeBinding3 = null;
        }
        activityVerifyLoginCodeBinding3.f30499k.setText(codeMethod == codeMethod2 ? this$0.getString(R.string.default_method_push_code, this$0.getString(jt.c.INSTANCE.c())) : this$0.getString(R.string.alternative_method_email_code));
        VerifyLoginCodeViewModel verifyLoginCodeViewModel3 = this$0.verifyLoginCodeViewModel;
        if (verifyLoginCodeViewModel3 == null) {
            kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
        } else {
            verifyLoginCodeViewModel = verifyLoginCodeViewModel3;
        }
        ft.a.s(verifyLoginCodeViewModel.u().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void zh() {
        th();
    }

    @Override // com.tplink.iot.mfa.login.view.c
    public void Aa(boolean z11) {
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding = this.binding;
        if (activityVerifyLoginCodeBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityVerifyLoginCodeBinding = null;
        }
        activityVerifyLoginCodeBinding.f30494d.setEnabled(z11);
    }

    @Override // com.tplink.iot.mfa.login.view.c
    public void S4(String code) {
        kotlin.jvm.internal.j.h(code, "code");
        ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding = this.binding;
        VerifyLoginCodeViewModel verifyLoginCodeViewModel = null;
        if (activityVerifyLoginCodeBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityVerifyLoginCodeBinding = null;
        }
        if (activityVerifyLoginCodeBinding.f30494d.isEnabled()) {
            ActivityVerifyLoginCodeBinding activityVerifyLoginCodeBinding2 = this.binding;
            if (activityVerifyLoginCodeBinding2 == null) {
                kotlin.jvm.internal.j.y("binding");
                activityVerifyLoginCodeBinding2 = null;
            }
            activityVerifyLoginCodeBinding2.f30494d.e();
            VerifyLoginCodeViewModel verifyLoginCodeViewModel2 = this.verifyLoginCodeViewModel;
            if (verifyLoginCodeViewModel2 == null) {
                kotlin.jvm.internal.j.y("verifyLoginCodeViewModel");
            } else {
                verifyLoginCodeViewModel = verifyLoginCodeViewModel2;
            }
            verifyLoginCodeViewModel.s(code);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initDataBinding();
        vh();
        initData();
        initView();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        wb0.a.g(this);
    }
}
