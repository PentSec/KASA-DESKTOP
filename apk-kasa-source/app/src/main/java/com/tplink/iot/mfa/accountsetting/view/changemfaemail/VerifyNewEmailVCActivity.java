package com.tplink.iot.mfa.accountsetting.view.changemfaemail;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityVerifyNewEmailVcBinding;
import com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity;
import com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel;
import com.tplink.iot.mfa.login.view.VerifyCodeView;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import zy.n;

/* JADX INFO: compiled from: VerifyNewEmailVCActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\b*\u0001(\u0018\u0000 .2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0018B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0014R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006/"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/changemfaemail/VerifyNewEmailVCActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/mfa/login/view/c;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "mh", "initData", "initView", "ph", "kh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Aa", "", "code", "S4", "onPause", "Lcom/tplink/iot/databinding/ActivityVerifyNewEmailVcBinding;", "a", "Lcom/tplink/iot/databinding/ActivityVerifyNewEmailVcBinding;", "mBinding", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "b", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "mViewModel", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView;", "c", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView;", "inputCodeView", "d", "Ljava/lang/String;", "email", "e", "mfaEmailChangeId", "com/tplink/iot/mfa/accountsetting/view/changemfaemail/VerifyNewEmailVCActivity$b", "f", "Lcom/tplink/iot/mfa/accountsetting/view/changemfaemail/VerifyNewEmailVCActivity$b;", "onInputCodeViewClickListener", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VerifyNewEmailVCActivity extends BaseActivity implements com.tplink.iot.mfa.login.view.c, View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityVerifyNewEmailVcBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MFASettingsViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private VerifyCodeView inputCodeView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String email;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mfaEmailChangeId;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f46251g = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final b onInputCodeViewClickListener = new b();

    /* JADX INFO: renamed from: com.tplink.iot.mfa.accountsetting.view.changemfaemail.VerifyNewEmailVCActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VerifyNewEmailVCActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/changemfaemail/VerifyNewEmailVCActivity$a;", "", "Landroid/app/Activity;", "activity", "", "mfaEmailChangeId", "email", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String mfaEmailChangeId, String email) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(mfaEmailChangeId, "mfaEmailChangeId");
            kotlin.jvm.internal.j.h(email, "email");
            Intent intent = new Intent(activity, (Class<?>) VerifyNewEmailVCActivity.class);
            intent.putExtra("MFA_EMAIL_CHANGE_ID", mfaEmailChangeId);
            intent.putExtra("MFA_EMAIL_CHANGE", email);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: VerifyNewEmailVCActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/mfa/accountsetting/view/changemfaemail/VerifyNewEmailVCActivity$b", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView$a;", "Lpf0/j;", "T3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements VerifyCodeView.a {
        b() {
        }

        @Override // com.tplink.iot.mfa.login.view.VerifyCodeView.a
        public void T3() {
            wb0.a.i(VerifyNewEmailVCActivity.this);
        }
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("MFA_EMAIL_CHANGE");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.email = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("MFA_EMAIL_CHANGE_ID");
        this.mfaEmailChangeId = stringExtra2 != null ? stringExtra2 : "";
    }

    private final void initView() {
        ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding = this.mBinding;
        ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding2 = null;
        if (activityVerifyNewEmailVcBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyNewEmailVcBinding = null;
        }
        TextView textView = activityVerifyNewEmailVcBinding.f30517i;
        Object[] objArr = new Object[1];
        String str = this.email;
        if (str == null) {
            kotlin.jvm.internal.j.y("email");
            str = null;
        }
        objArr[0] = str;
        textView.setText(getString(R.string.verify_turn_on_mfa_code_subtitle, objArr));
        ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding3 = this.mBinding;
        if (activityVerifyNewEmailVcBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyNewEmailVcBinding3 = null;
        }
        activityVerifyNewEmailVcBinding3.f30516g.setNavigationIcon(R.mipmap.close);
        ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding4 = this.mBinding;
        if (activityVerifyNewEmailVcBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyNewEmailVcBinding4 = null;
        }
        activityVerifyNewEmailVcBinding4.d(Boolean.FALSE);
        ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding5 = this.mBinding;
        if (activityVerifyNewEmailVcBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyNewEmailVcBinding5 = null;
        }
        activityVerifyNewEmailVcBinding5.f30511b.setOnClickListener(this);
        ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding6 = this.mBinding;
        if (activityVerifyNewEmailVcBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyNewEmailVcBinding6 = null;
        }
        View view = activityVerifyNewEmailVcBinding6.f30515f;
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
        ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding7 = this.mBinding;
        if (activityVerifyNewEmailVcBinding7 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyNewEmailVcBinding7 = null;
        }
        activityVerifyNewEmailVcBinding7.f30512c.setOnClickListener(this);
        String string = getString(R.string.technical_support_upper);
        kotlin.jvm.internal.j.g(string, "getString(R.string.technical_support_upper)");
        ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding8 = this.mBinding;
        if (activityVerifyNewEmailVcBinding8 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyNewEmailVcBinding8 = null;
        }
        w0.h(this, activityVerifyNewEmailVcBinding8.f30513d, R.string.change_method_bottom_guide, string, new w0.i() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.j
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                VerifyNewEmailVCActivity.lh(this.f46268a);
            }
        });
        ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding9 = this.mBinding;
        if (activityVerifyNewEmailVcBinding9 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityVerifyNewEmailVcBinding2 = activityVerifyNewEmailVcBinding9;
        }
        activityVerifyNewEmailVcBinding2.f30512c.l();
    }

    private final void kh() {
        wb0.a.g(this);
        MFASettingsViewModel mFASettingsViewModel = this.mViewModel;
        VerifyCodeView verifyCodeView = null;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        String str = this.email;
        if (str == null) {
            kotlin.jvm.internal.j.y("email");
            str = null;
        }
        String str2 = this.mfaEmailChangeId;
        if (str2 == null) {
            kotlin.jvm.internal.j.y("mfaEmailChangeId");
            str2 = null;
        }
        VerifyCodeView verifyCodeView2 = this.inputCodeView;
        if (verifyCodeView2 == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
        } else {
            verifyCodeView = verifyCodeView2;
        }
        mFASettingsViewModel.t0(str, str2, verifyCodeView.getCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(VerifyNewEmailVCActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WssAmazonInstrWebActivity.jh(this$0, "https://www.tp-link.com/support/contact-technical-support/");
    }

    private final void mh() {
        MFASettingsViewModel mFASettingsViewModel = (MFASettingsViewModel) ViewModelProviders.of(this).get(MFASettingsViewModel.class);
        this.mViewModel = mFASettingsViewModel;
        MFASettingsViewModel mFASettingsViewModel2 = null;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        LiveData<n<CloudResult<Void>>> liveDataA1 = mFASettingsViewModel.a1();
        final yf0.l<n<CloudResult<Void>>, pf0.j> lVar = new yf0.l<n<CloudResult<Void>>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.VerifyNewEmailVCActivity$initViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(n<CloudResult<Void>> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(n<CloudResult<Void>> nVar) {
                f0.j();
                ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding = this.this$0.mBinding;
                ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding2 = null;
                if (activityVerifyNewEmailVcBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityVerifyNewEmailVcBinding = null;
                }
                activityVerifyNewEmailVcBinding.f30511b.f();
                if (nVar.b() == 0) {
                    ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding3 = this.this$0.mBinding;
                    if (activityVerifyNewEmailVcBinding3 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        activityVerifyNewEmailVcBinding2 = activityVerifyNewEmailVcBinding3;
                    }
                    activityVerifyNewEmailVcBinding2.f30512c.l();
                    return;
                }
                ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding4 = this.this$0.mBinding;
                if (activityVerifyNewEmailVcBinding4 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityVerifyNewEmailVcBinding2 = activityVerifyNewEmailVcBinding4;
                }
                activityVerifyNewEmailVcBinding2.f30512c.i();
                if (nVar.a() == null) {
                    f0.A(this.this$0, R.string.common_operation_failed);
                    return;
                }
                int errorCode = nVar.a().getErrorCode();
                if (errorCode == -20681) {
                    jt.c.INSTANCE.f(this.this$0);
                } else if (errorCode != -20662) {
                    f0.A(this.this$0, R.string.operation_failed_try_again);
                } else {
                    jt.c.INSTANCE.h(this.this$0);
                }
            }
        };
        liveDataA1.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyNewEmailVCActivity.nh(lVar, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel3 = this.mViewModel;
        if (mFASettingsViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            mFASettingsViewModel2 = mFASettingsViewModel3;
        }
        LiveData<n<CloudResult<Void>>> liveDataH0 = mFASettingsViewModel2.H0();
        final yf0.l<n<CloudResult<Void>>, pf0.j> lVar2 = new yf0.l<n<CloudResult<Void>>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.VerifyNewEmailVCActivity$initViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(n<CloudResult<Void>> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(n<CloudResult<Void>> nVar) {
                ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding = this.this$0.mBinding;
                VerifyCodeView verifyCodeView = null;
                String str = null;
                VerifyCodeView verifyCodeView2 = null;
                if (activityVerifyNewEmailVcBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityVerifyNewEmailVcBinding = null;
                }
                activityVerifyNewEmailVcBinding.f30511b.f();
                if (nVar.b() == 0) {
                    String str2 = this.this$0.email;
                    if (str2 == null) {
                        kotlin.jvm.internal.j.y("email");
                    } else {
                        str = str2;
                    }
                    ft.a.p(str);
                    this.this$0.gotoActivity(LoginSecurityActivity.class);
                    return;
                }
                if (nVar.a() == null) {
                    f0.A(this.this$0, R.string.common_operation_failed);
                    return;
                }
                int errorCode = nVar.a().getErrorCode();
                if (errorCode == -20676) {
                    VerifyCodeView verifyCodeView3 = this.this$0.inputCodeView;
                    if (verifyCodeView3 == null) {
                        kotlin.jvm.internal.j.y("inputCodeView");
                    } else {
                        verifyCodeView = verifyCodeView3;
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
                VerifyCodeView verifyCodeView4 = this.this$0.inputCodeView;
                if (verifyCodeView4 == null) {
                    kotlin.jvm.internal.j.y("inputCodeView");
                } else {
                    verifyCodeView2 = verifyCodeView4;
                }
                String string2 = this.this$0.getString(R.string.error_incorrect_code);
                kotlin.jvm.internal.j.g(string2, "getString(R.string.error_incorrect_code)");
                verifyCodeView2.N(string2);
            }
        };
        liveDataH0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyNewEmailVCActivity.oh(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ph() {
        ft.a.b();
    }

    @Override // com.tplink.iot.mfa.login.view.c
    public void Aa(boolean z11) {
        ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding = this.mBinding;
        if (activityVerifyNewEmailVcBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyNewEmailVcBinding = null;
        }
        activityVerifyNewEmailVcBinding.d(Boolean.valueOf(z11));
    }

    @Override // com.tplink.iot.mfa.login.view.c
    public void S4(String code) {
        kotlin.jvm.internal.j.h(code, "code");
        kh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_resend_code) {
            if (numValueOf != null && numValueOf.intValue() == R.id.btn_continue) {
                kh();
                return;
            }
            return;
        }
        f0.w(this);
        ActivityVerifyNewEmailVcBinding activityVerifyNewEmailVcBinding = this.mBinding;
        if (activityVerifyNewEmailVcBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyNewEmailVcBinding = null;
        }
        activityVerifyNewEmailVcBinding.f30512c.k();
        MFASettingsViewModel mFASettingsViewModel = this.mViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        String str2 = this.email;
        if (str2 == null) {
            kotlin.jvm.internal.j.y("email");
            str2 = null;
        }
        String str3 = this.mfaEmailChangeId;
        if (str3 == null) {
            kotlin.jvm.internal.j.y("mfaEmailChangeId");
        } else {
            str = str3;
        }
        mFASettingsViewModel.X0(str2, str);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_verify_new_email_vc);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…vity_verify_new_email_vc)");
        this.mBinding = (ActivityVerifyNewEmailVcBinding) contentView;
        mh();
        initData();
        initView();
        ph();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        wb0.a.g(this);
    }
}
