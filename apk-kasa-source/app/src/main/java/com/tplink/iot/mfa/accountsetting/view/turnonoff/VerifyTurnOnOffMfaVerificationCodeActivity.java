package com.tplink.iot.mfa.accountsetting.view.turnonoff;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfo;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityTurnOnMfaVerificationCodeBinding;
import com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity;
import com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel;
import com.tplink.iot.mfa.login.view.VerifyCodeView;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: compiled from: VerifyTurnOnOffMfaVerificationCodeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\b\b*\u00017\u0018\u0000 =2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001eB\u0007¢\u0006\u0004\b;\u0010<J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0012\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0014J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R+\u00100\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006>"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/VerifyTurnOnOffMfaVerificationCodeActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/mfa/login/view/c;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "initView", "th", "zh", "Dh", "", "code", "Fh", "rh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Aa", "S4", "Landroid/view/View;", "v", "onClick", "onPause", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onBackPressed", "Lcom/tplink/iot/databinding/ActivityTurnOnMfaVerificationCodeBinding;", "a", "Lcom/tplink/iot/databinding/ActivityTurnOnMfaVerificationCodeBinding;", "mBinding", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView;", "b", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView;", "inputCodeView", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "c", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "mViewModel", "<set-?>", "d", "Lbg0/e;", "yh", "()Z", "Ch", "(Z)V", "isTurnOn", "e", "Z", "isFromHome", "f", "Landroid/view/View$OnClickListener;", "continueButtonClickListener", "com/tplink/iot/mfa/accountsetting/view/turnonoff/VerifyTurnOnOffMfaVerificationCodeActivity$b", "g", "Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/VerifyTurnOnOffMfaVerificationCodeActivity$b;", "onInputCodeViewClickListener", "<init>", "()V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VerifyTurnOnOffMfaVerificationCodeActivity extends BaseActivity implements com.tplink.iot.mfa.login.view.c, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityTurnOnMfaVerificationCodeBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private VerifyCodeView inputCodeView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private MFASettingsViewModel mViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isFromHome;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f46397o = {kotlin.jvm.internal.m.e(new MutablePropertyReference1Impl(VerifyTurnOnOffMfaVerificationCodeActivity.class, "isTurnOn", "isTurnOn()Z", 0))};

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f46405i = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bg0.e isTurnOn = bg0.a.f1272a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener continueButtonClickListener = new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.o
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VerifyTurnOnOffMfaVerificationCodeActivity.qh(this.f46424a, view);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b onInputCodeViewClickListener = new b();

    /* JADX INFO: renamed from: com.tplink.iot.mfa.accountsetting.view.turnonoff.VerifyTurnOnOffMfaVerificationCodeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VerifyTurnOnOffMfaVerificationCodeActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/VerifyTurnOnOffMfaVerificationCodeActivity$a;", "", "Landroid/app/Activity;", "activity", "", "isTurnOn", "isFromHome", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, boolean z11, boolean z12) {
            kotlin.jvm.internal.j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) VerifyTurnOnOffMfaVerificationCodeActivity.class);
            intent.putExtra("IS_TURN_ON_MFA", z11);
            intent.putExtra("IS_FROM_HOME_TURN_MFA", z12);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: VerifyTurnOnOffMfaVerificationCodeActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/mfa/accountsetting/view/turnonoff/VerifyTurnOnOffMfaVerificationCodeActivity$b", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView$a;", "Lpf0/j;", "T3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements VerifyCodeView.a {
        b() {
        }

        @Override // com.tplink.iot.mfa.login.view.VerifyCodeView.a
        public void T3() {
            wb0.a.i(VerifyTurnOnOffMfaVerificationCodeActivity.this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(VerifyTurnOnOffMfaVerificationCodeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(VerifyTurnOnOffMfaVerificationCodeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    private final void Ch(boolean z11) {
        this.isTurnOn.a(this, f46397o[0], Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dh() {
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(this);
        final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        kotlin.jvm.internal.j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        builder.g(getString(R.string.two_many_code_request_in_24_hours)).l(R.string.common_ok, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.w
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                VerifyTurnOnOffMfaVerificationCodeActivity.Eh(tPLongMaterialDialogV2Create, view);
            }
        }).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(TPLongMaterialDialogV2 mTooMuchCodeDialog, View view) {
        kotlin.jvm.internal.j.h(mTooMuchCodeDialog, "$mTooMuchCodeDialog");
        mTooMuchCodeDialog.dismiss();
    }

    private final void Fh(String str) {
        wb0.a.g(this);
        MFASettingsViewModel mFASettingsViewModel = null;
        if (yh()) {
            MFASettingsViewModel mFASettingsViewModel2 = this.mViewModel;
            if (mFASettingsViewModel2 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                mFASettingsViewModel = mFASettingsViewModel2;
            }
            mFASettingsViewModel.D0(str);
            return;
        }
        MFASettingsViewModel mFASettingsViewModel3 = this.mViewModel;
        if (mFASettingsViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            mFASettingsViewModel = mFASettingsViewModel3;
        }
        mFASettingsViewModel.z1(str);
    }

    private final void initData() {
        Intent intent = getIntent();
        if (intent == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Ch(intent.getBooleanExtra("IS_TURN_ON_MFA", true));
        Intent intent2 = getIntent();
        if (intent2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.isFromHome = intent2.getBooleanExtra("IS_FROM_HOME_TURN_MFA", false);
    }

    private final void initView() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_turn_on_mfa_verification_code);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…on_mfa_verification_code)");
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding = (ActivityTurnOnMfaVerificationCodeBinding) contentView;
        this.mBinding = activityTurnOnMfaVerificationCodeBinding;
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding2 = null;
        if (activityTurnOnMfaVerificationCodeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTurnOnMfaVerificationCodeBinding = null;
        }
        activityTurnOnMfaVerificationCodeBinding.d(Boolean.FALSE);
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding3 = this.mBinding;
        if (activityTurnOnMfaVerificationCodeBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTurnOnMfaVerificationCodeBinding3 = null;
        }
        activityTurnOnMfaVerificationCodeBinding3.f30413b.setOnClickListener(this.continueButtonClickListener);
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding4 = this.mBinding;
        if (activityTurnOnMfaVerificationCodeBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTurnOnMfaVerificationCodeBinding4 = null;
        }
        View view = activityTurnOnMfaVerificationCodeBinding4.f30417f;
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
        VerifyCodeView verifyCodeView3 = this.inputCodeView;
        if (verifyCodeView3 == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
            verifyCodeView3 = null;
        }
        verifyCodeView3.setOnViewClickedListener(this.onInputCodeViewClickListener);
        wb0.a.i(this);
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding5 = this.mBinding;
        if (activityTurnOnMfaVerificationCodeBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTurnOnMfaVerificationCodeBinding5 = null;
        }
        activityTurnOnMfaVerificationCodeBinding5.f30414c.setOnClickListener(this);
        String string = getString(R.string.technical_support_upper);
        kotlin.jvm.internal.j.g(string, "getString(R.string.technical_support_upper)");
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding6 = this.mBinding;
        if (activityTurnOnMfaVerificationCodeBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityTurnOnMfaVerificationCodeBinding2 = activityTurnOnMfaVerificationCodeBinding6;
        }
        w0.h(this, activityTurnOnMfaVerificationCodeBinding2.f30415d, R.string.change_method_bottom_guide, string, new w0.i() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.t
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                VerifyTurnOnOffMfaVerificationCodeActivity.sh(this.f46429a);
            }
        });
        rh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(VerifyTurnOnOffMfaVerificationCodeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        VerifyCodeView verifyCodeView = this$0.inputCodeView;
        if (verifyCodeView == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
            verifyCodeView = null;
        }
        this$0.Fh(verifyCodeView.getCode());
    }

    private final void rh() {
        f0.w(this);
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding = this.mBinding;
        MFASettingsViewModel mFASettingsViewModel = null;
        if (activityTurnOnMfaVerificationCodeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTurnOnMfaVerificationCodeBinding = null;
        }
        activityTurnOnMfaVerificationCodeBinding.f30414c.k();
        if (yh()) {
            MFASettingsViewModel mFASettingsViewModel2 = this.mViewModel;
            if (mFASettingsViewModel2 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                mFASettingsViewModel = mFASettingsViewModel2;
            }
            mFASettingsViewModel.q1();
            return;
        }
        MFASettingsViewModel mFASettingsViewModel3 = this.mViewModel;
        if (mFASettingsViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            mFASettingsViewModel = mFASettingsViewModel3;
        }
        mFASettingsViewModel.n1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(VerifyTurnOnOffMfaVerificationCodeActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WssAmazonInstrWebActivity.jh(this$0, "https://www.tp-link.com/support/contact-technical-support/");
    }

    private final void th() {
        MFASettingsViewModel mFASettingsViewModel = (MFASettingsViewModel) ViewModelProviders.of(this).get(MFASettingsViewModel.class);
        this.mViewModel = mFASettingsViewModel;
        MFASettingsViewModel mFASettingsViewModel2 = null;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        LiveData<String> liveDataT0 = mFASettingsViewModel.T0();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.VerifyTurnOnOffMfaVerificationCodeActivity$initViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding = this.this$0.mBinding;
                if (activityTurnOnMfaVerificationCodeBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityTurnOnMfaVerificationCodeBinding = null;
                }
                activityTurnOnMfaVerificationCodeBinding.f30419i.setText(this.this$0.getString(R.string.verify_turn_on_mfa_code_subtitle, str));
            }
        };
        liveDataT0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyTurnOnOffMfaVerificationCodeActivity.uh(lVar, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel3 = this.mViewModel;
        if (mFASettingsViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel3 = null;
        }
        LiveData<zy.n<List<CandidateTerminalInfo>>> liveDataM0 = mFASettingsViewModel3.M0();
        final VerifyTurnOnOffMfaVerificationCodeActivity$initViewModel$2 verifyTurnOnOffMfaVerificationCodeActivity$initViewModel$2 = new VerifyTurnOnOffMfaVerificationCodeActivity$initViewModel$2(this);
        liveDataM0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyTurnOnOffMfaVerificationCodeActivity.vh(verifyTurnOnOffMfaVerificationCodeActivity$initViewModel$2, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel4 = this.mViewModel;
        if (mFASettingsViewModel4 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel4 = null;
        }
        LiveData<zy.n<CloudResult<Void>>> liveDataN0 = mFASettingsViewModel4.N0();
        final yf0.l<zy.n<CloudResult<Void>>, pf0.j> lVar2 = new yf0.l<zy.n<CloudResult<Void>>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.VerifyTurnOnOffMfaVerificationCodeActivity$initViewModel$3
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
                ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding = null;
                if (nVar.b() == 0) {
                    ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding2 = this.this$0.mBinding;
                    if (activityTurnOnMfaVerificationCodeBinding2 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        activityTurnOnMfaVerificationCodeBinding = activityTurnOnMfaVerificationCodeBinding2;
                    }
                    activityTurnOnMfaVerificationCodeBinding.f30414c.l();
                    return;
                }
                if (nVar.a() == null || nVar.a().getErrorCode() != -20662) {
                    f0.A(this.this$0, R.string.operation_failed_try_again);
                    ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding3 = this.this$0.mBinding;
                    if (activityTurnOnMfaVerificationCodeBinding3 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        activityTurnOnMfaVerificationCodeBinding = activityTurnOnMfaVerificationCodeBinding3;
                    }
                    activityTurnOnMfaVerificationCodeBinding.f30414c.i();
                    return;
                }
                ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding4 = this.this$0.mBinding;
                if (activityTurnOnMfaVerificationCodeBinding4 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityTurnOnMfaVerificationCodeBinding = activityTurnOnMfaVerificationCodeBinding4;
                }
                activityTurnOnMfaVerificationCodeBinding.f30414c.i();
                this.this$0.Dh();
            }
        };
        liveDataN0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyTurnOnOffMfaVerificationCodeActivity.wh(lVar2, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel5 = this.mViewModel;
        if (mFASettingsViewModel5 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            mFASettingsViewModel2 = mFASettingsViewModel5;
        }
        LiveData<zy.n<CloudResult<Void>>> liveDataL0 = mFASettingsViewModel2.L0();
        final yf0.l<zy.n<CloudResult<Void>>, pf0.j> lVar3 = new yf0.l<zy.n<CloudResult<Void>>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.VerifyTurnOnOffMfaVerificationCodeActivity$initViewModel$4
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
                ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding = this.this$0.mBinding;
                VerifyCodeView verifyCodeView = null;
                if (activityTurnOnMfaVerificationCodeBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityTurnOnMfaVerificationCodeBinding = null;
                }
                activityTurnOnMfaVerificationCodeBinding.f30413b.f();
                if (nVar.b() == 0) {
                    ft.a.t();
                    this.this$0.gotoActivity(LoginSecurityActivity.class);
                    this.this$0.finish();
                    return;
                }
                if (nVar.a() == null) {
                    VerifyTurnOnOffMfaVerificationCodeActivity verifyTurnOnOffMfaVerificationCodeActivity = this.this$0;
                    f0.C(verifyTurnOnOffMfaVerificationCodeActivity, verifyTurnOnOffMfaVerificationCodeActivity.getString(R.string.common_operation_failed));
                    return;
                }
                int errorCode = nVar.a().getErrorCode();
                if (errorCode == -20676) {
                    ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding2 = this.this$0.mBinding;
                    if (activityTurnOnMfaVerificationCodeBinding2 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        activityTurnOnMfaVerificationCodeBinding2 = null;
                    }
                    activityTurnOnMfaVerificationCodeBinding2.f30413b.setEnabled(false);
                    VerifyCodeView verifyCodeView2 = this.this$0.inputCodeView;
                    if (verifyCodeView2 == null) {
                        kotlin.jvm.internal.j.y("inputCodeView");
                    } else {
                        verifyCodeView = verifyCodeView2;
                    }
                    String string = this.this$0.getString(R.string.error_too_many_attampt_with_one_code);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.error…ny_attampt_with_one_code)");
                    verifyCodeView.N(string);
                    return;
                }
                if (errorCode != -20607) {
                    f0.A(this.this$0, R.string.operation_failed_try_again);
                    return;
                }
                ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding3 = this.this$0.mBinding;
                if (activityTurnOnMfaVerificationCodeBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityTurnOnMfaVerificationCodeBinding3 = null;
                }
                activityTurnOnMfaVerificationCodeBinding3.f30413b.setEnabled(false);
                VerifyCodeView verifyCodeView3 = this.this$0.inputCodeView;
                if (verifyCodeView3 == null) {
                    kotlin.jvm.internal.j.y("inputCodeView");
                } else {
                    verifyCodeView = verifyCodeView3;
                }
                String string2 = this.this$0.getString(R.string.error_incorrect_code);
                kotlin.jvm.internal.j.g(string2, "getString(R.string.error_incorrect_code)");
                verifyCodeView.N(string2);
            }
        };
        liveDataL0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyTurnOnOffMfaVerificationCodeActivity.xh(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean yh() {
        return ((Boolean) this.isTurnOn.getValue(this, f46397o[0])).booleanValue();
    }

    private final void zh() {
        if (yh()) {
            ft.a.l();
        } else {
            ft.a.j();
        }
    }

    @Override // com.tplink.iot.mfa.login.view.c
    public void Aa(boolean z11) {
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding = this.mBinding;
        if (activityTurnOnMfaVerificationCodeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTurnOnMfaVerificationCodeBinding = null;
        }
        activityTurnOnMfaVerificationCodeBinding.d(Boolean.valueOf(z11));
    }

    @Override // com.tplink.iot.mfa.login.view.c
    public void S4(String code) {
        kotlin.jvm.internal.j.h(code, "code");
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding = this.mBinding;
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding2 = null;
        if (activityTurnOnMfaVerificationCodeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTurnOnMfaVerificationCodeBinding = null;
        }
        if (activityTurnOnMfaVerificationCodeBinding.f30413b.isEnabled()) {
            ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding3 = this.mBinding;
            if (activityTurnOnMfaVerificationCodeBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityTurnOnMfaVerificationCodeBinding3 = null;
            }
            if (activityTurnOnMfaVerificationCodeBinding3.f30413b.c()) {
                return;
            }
            ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding4 = this.mBinding;
            if (activityTurnOnMfaVerificationCodeBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityTurnOnMfaVerificationCodeBinding2 = activityTurnOnMfaVerificationCodeBinding4;
            }
            activityTurnOnMfaVerificationCodeBinding2.f30413b.e();
            Fh(code);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.isFromHome) {
            com.tplink.iot.Utils.e.j(this, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.v
                @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                public final void onClick(View view) {
                    VerifyTurnOnOffMfaVerificationCodeActivity.Ah(this.f46431a, view);
                }
            });
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_resend_code) {
            rh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        th();
        initData();
        initView();
        zh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (!this.isFromHome) {
            return super.onOptionsItemSelected(item);
        }
        if (item.getItemId() != 16908332) {
            return true;
        }
        com.tplink.iot.Utils.e.j(this, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.u
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                VerifyTurnOnOffMfaVerificationCodeActivity.Bh(this.f46430a, view);
            }
        });
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        wb0.a.g(this);
    }
}
