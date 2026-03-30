package com.tplink.iot.kasalogin;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.cloud.define.CloudException;
import com.tplink.hellotp.features.accountmanagement.ui.UserEmailInputView;
import com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityKasaSignUpBinding;
import com.tplink.iot.kasame.KasaMeCommonActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.signup.SignUpViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.login.CloudRegionCode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: KasaSignUpActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b<\u0010=J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\"\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014R\u001a\u0010$\u001a\u00020\u001f8\u0006X\u0086D¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010'\u001a\u00020\u001f8\u0006X\u0086D¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00106R\u0018\u0010;\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010!¨\u0006>"}, d2 = {"Lcom/tplink/iot/kasalogin/KasaSignUpActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initView", "Qh", "Sh", "", "xh", "Nh", "Lcom/tplink/cloud/define/CloudException;", "signUpErr", "Mh", "Kh", "Ih", "Ah", "zh", "yh", "Bh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "", "a", "Ljava/lang/String;", "getFRAGMENT_TERMS_OF_USE", "()Ljava/lang/String;", "FRAGMENT_TERMS_OF_USE", "b", "getFRAGMENT_PRIVACY_POLICY", "FRAGMENT_PRIVACY_POLICY", "Lcom/tplink/iot/viewmodel/signup/SignUpViewModel;", "c", "Lcom/tplink/iot/viewmodel/signup/SignUpViewModel;", "mSignUpViewModel", "Lcom/tplink/iot/databinding/ActivityKasaSignUpBinding;", "d", "Lcom/tplink/iot/databinding/ActivityKasaSignUpBinding;", "mBinding", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserEmailInputView;", "e", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserEmailInputView;", "mEmailInputView", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserPasswordInputView;", "f", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserPasswordInputView;", "mPasswordInputView", "g", "mConfirmPasswordInputView", "i", "mRegionCode", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSignUpActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private SignUpViewModel mSignUpViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ActivityKasaSignUpBinding mBinding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private UserEmailInputView mEmailInputView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private UserPasswordInputView mPasswordInputView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private UserPasswordInputView mConfirmPasswordInputView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mRegionCode;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f45873k = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String FRAGMENT_TERMS_OF_USE = "FRAGMENT_TERMS_OF_USE";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String FRAGMENT_PRIVACY_POLICY = "FRAGMENT_PRIVACY_POLICY";

    private final void Ah() {
        com.tplink.libbaseui.base.utils.f0.j();
        Intent intent = new Intent(this, (Class<?>) KasaCheckMailboxActivity.class);
        UserEmailInputView userEmailInputView = this.mEmailInputView;
        UserPasswordInputView userPasswordInputView = null;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("mEmailInputView");
            userEmailInputView = null;
        }
        intent.putExtra("SignUpEmail", userEmailInputView.getEtEmail());
        UserPasswordInputView userPasswordInputView2 = this.mPasswordInputView;
        if (userPasswordInputView2 == null) {
            kotlin.jvm.internal.j.y("mPasswordInputView");
        } else {
            userPasswordInputView = userPasswordInputView2;
        }
        intent.putExtra("SignUpPassword", userPasswordInputView.getEtPassword());
        intent.putExtra("EmailType", 1);
        startActivityForResult(intent, 0);
    }

    private final void Bh() {
        KasaMeCommonActivity.rh(this, this.FRAGMENT_TERMS_OF_USE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(KasaSignUpActivity this$0, View view, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!z11) {
            UserEmailInputView userEmailInputView = this$0.mEmailInputView;
            UserEmailInputView userEmailInputView2 = null;
            if (userEmailInputView == null) {
                kotlin.jvm.internal.j.y("mEmailInputView");
                userEmailInputView = null;
            }
            String etEmail = userEmailInputView.getEtEmail();
            kotlin.jvm.internal.j.g(etEmail, "mEmailInputView.etEmail");
            if (etEmail.length() > 0) {
                UserEmailInputView userEmailInputView3 = this$0.mEmailInputView;
                if (userEmailInputView3 == null) {
                    kotlin.jvm.internal.j.y("mEmailInputView");
                    userEmailInputView3 = null;
                }
                if (!ac0.b.c(userEmailInputView3.getEtEmail())) {
                    UserEmailInputView userEmailInputView4 = this$0.mEmailInputView;
                    if (userEmailInputView4 == null) {
                        kotlin.jvm.internal.j.y("mEmailInputView");
                    } else {
                        userEmailInputView2 = userEmailInputView4;
                    }
                    userEmailInputView2.setErrorAndFocus(this$0.getString(R.string.account_invalid_email_address));
                }
            }
        }
        this$0.Sh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(KasaSignUpActivity this$0, View view, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z11) {
            return;
        }
        UserPasswordInputView userPasswordInputView = this$0.mPasswordInputView;
        UserPasswordInputView userPasswordInputView2 = null;
        if (userPasswordInputView == null) {
            kotlin.jvm.internal.j.y("mPasswordInputView");
            userPasswordInputView = null;
        }
        if (com.tplink.iot.Utils.y0.e(userPasswordInputView.getEtPassword())) {
            UserPasswordInputView userPasswordInputView3 = this$0.mPasswordInputView;
            if (userPasswordInputView3 == null) {
                kotlin.jvm.internal.j.y("mPasswordInputView");
            } else {
                userPasswordInputView2 = userPasswordInputView3;
            }
            userPasswordInputView2.setError(this$0.getString(R.string.tplink_id_secure_password_contains_invalid_character));
            return;
        }
        UserPasswordInputView userPasswordInputView4 = this$0.mPasswordInputView;
        if (userPasswordInputView4 == null) {
            kotlin.jvm.internal.j.y("mPasswordInputView");
            userPasswordInputView4 = null;
        }
        if (com.tplink.iot.Utils.y0.f(userPasswordInputView4.getEtPassword())) {
            return;
        }
        UserPasswordInputView userPasswordInputView5 = this$0.mPasswordInputView;
        if (userPasswordInputView5 == null) {
            kotlin.jvm.internal.j.y("mPasswordInputView");
        } else {
            userPasswordInputView2 = userPasswordInputView5;
        }
        userPasswordInputView2.setError(this$0.getString(R.string.tplink_id_secure_password_invalid));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(KasaSignUpActivity this$0, View view, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!z11) {
            UserPasswordInputView userPasswordInputView = this$0.mConfirmPasswordInputView;
            UserPasswordInputView userPasswordInputView2 = null;
            if (userPasswordInputView == null) {
                kotlin.jvm.internal.j.y("mConfirmPasswordInputView");
                userPasswordInputView = null;
            }
            String etPassword = userPasswordInputView.getEtPassword();
            kotlin.jvm.internal.j.g(etPassword, "mConfirmPasswordInputView.etPassword");
            if (etPassword.length() > 0) {
                UserPasswordInputView userPasswordInputView3 = this$0.mConfirmPasswordInputView;
                if (userPasswordInputView3 == null) {
                    kotlin.jvm.internal.j.y("mConfirmPasswordInputView");
                    userPasswordInputView3 = null;
                }
                String etPassword2 = userPasswordInputView3.getEtPassword();
                UserPasswordInputView userPasswordInputView4 = this$0.mPasswordInputView;
                if (userPasswordInputView4 == null) {
                    kotlin.jvm.internal.j.y("mPasswordInputView");
                    userPasswordInputView4 = null;
                }
                if (!kotlin.jvm.internal.j.c(etPassword2, userPasswordInputView4.getEtPassword())) {
                    UserPasswordInputView userPasswordInputView5 = this$0.mConfirmPasswordInputView;
                    if (userPasswordInputView5 == null) {
                        kotlin.jvm.internal.j.y("mConfirmPasswordInputView");
                    } else {
                        userPasswordInputView2 = userPasswordInputView5;
                    }
                    userPasswordInputView2.setError(this$0.getString(R.string.account_check_pwd_passwords_not_match));
                }
            }
        }
        this$0.Sh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Fh(KasaSignUpActivity this$0, TextView textView, int i11, KeyEvent keyEvent) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i11 != 5) {
            return false;
        }
        wb0.a.g(this$0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(KasaSignUpActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.yh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(KasaSignUpActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Bh();
    }

    private final void Ih() {
        new TPMaterialDialogV3.Builder(this).h(R.string.resend_activation_email_confirm, R.color.common_iot_dark_black).n(R.string.common_resend, R.color.common_iot_main_blue, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.kasalogin.z0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                KasaSignUpActivity.Jh(this.f45946a, view);
            }
        }).k(R.string.common_cancel, R.color.common_iot_light_black, null).setCancelable(false).c(false).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(KasaSignUpActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ah();
    }

    private final void Kh() {
        TSnackbar.x(this, R.string.email_has_registered, -1).G(R.string.common_login, new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaSignUpActivity.Lh(this.f45925a, view);
            }
        }).J(getResources().getColor(R.color.common_iot_main_blue)).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(KasaSignUpActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Intent intent = new Intent(this$0, (Class<?>) WelcomeLandingActivity.class);
        UserEmailInputView userEmailInputView = this$0.mEmailInputView;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("mEmailInputView");
            userEmailInputView = null;
        }
        String etEmail = userEmailInputView.getEtEmail();
        kotlin.jvm.internal.j.g(etEmail, "mEmailInputView.etEmail");
        intent.putExtra("SignUpEmail", StringsKt__StringsKt.F0(etEmail).toString());
        this$0.setResult(-1, intent);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Mh(CloudException cloudException) {
        if (cloudException == null) {
            com.tplink.libbaseui.base.utils.f0.y(this, getString(R.string.common_waiting));
            return;
        }
        com.tplink.libbaseui.base.utils.f0.j();
        ActivityKasaSignUpBinding activityKasaSignUpBinding = null;
        if (cloudException.getErrCode() == 0) {
            UserEmailInputView userEmailInputView = this.mEmailInputView;
            if (userEmailInputView == null) {
                kotlin.jvm.internal.j.y("mEmailInputView");
                userEmailInputView = null;
            }
            String etEmail = userEmailInputView.getEtEmail();
            kotlin.jvm.internal.j.g(etEmail, "mEmailInputView.etEmail");
            uo.p.w(StringsKt__StringsKt.F0(etEmail).toString());
        } else {
            UserEmailInputView userEmailInputView2 = this.mEmailInputView;
            if (userEmailInputView2 == null) {
                kotlin.jvm.internal.j.y("mEmailInputView");
                userEmailInputView2 = null;
            }
            String etEmail2 = userEmailInputView2.getEtEmail();
            kotlin.jvm.internal.j.g(etEmail2, "mEmailInputView.etEmail");
            uo.p.v(StringsKt__StringsKt.F0(etEmail2).toString(), Integer.valueOf(cloudException.getErrCode()));
        }
        int errCode = cloudException.getErrCode();
        if (errCode != -20621) {
            if (errCode == -20615 || errCode == -20202 || errCode == -20200) {
                com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
                return;
            }
            if (errCode == 0) {
                UserEmailInputView userEmailInputView3 = this.mEmailInputView;
                if (userEmailInputView3 == null) {
                    kotlin.jvm.internal.j.y("mEmailInputView");
                    userEmailInputView3 = null;
                }
                String etEmail3 = userEmailInputView3.getEtEmail();
                kotlin.jvm.internal.j.g(etEmail3, "mEmailInputView.etEmail");
                uo.p.w(StringsKt__StringsKt.F0(etEmail3).toString());
                UserEmailInputView userEmailInputView4 = this.mEmailInputView;
                if (userEmailInputView4 == null) {
                    kotlin.jvm.internal.j.y("mEmailInputView");
                    userEmailInputView4 = null;
                }
                String etEmail4 = userEmailInputView4.getEtEmail();
                kotlin.jvm.internal.j.g(etEmail4, "mEmailInputView.etEmail");
                String string = StringsKt__StringsKt.F0(etEmail4).toString();
                ActivityKasaSignUpBinding activityKasaSignUpBinding2 = this.mBinding;
                if (activityKasaSignUpBinding2 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityKasaSignUpBinding = activityKasaSignUpBinding2;
                }
                d9.a.a(string, activityKasaSignUpBinding.f27566c.isChecked());
                Ah();
                return;
            }
            if (errCode == 19) {
                Ih();
                return;
            } else if (errCode != 16 && errCode != 17) {
                com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.account_login_common_failed_tip));
                return;
            }
        }
        Kh();
    }

    private final void Nh() {
        SignUpViewModel signUpViewModel = this.mSignUpViewModel;
        SignUpViewModel signUpViewModel2 = null;
        if (signUpViewModel == null) {
            kotlin.jvm.internal.j.y("mSignUpViewModel");
            signUpViewModel = null;
        }
        LiveData<Boolean> liveDataQ = signUpViewModel.q();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaSignUpActivity$subscribeViewModel$1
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
                if (bool == null || !bool.booleanValue()) {
                    KasaSignUpActivity kasaSignUpActivity = this.this$0;
                    com.tplink.libbaseui.base.utils.f0.C(kasaSignUpActivity, kasaSignUpActivity.getString(R.string.no_internet_connection_tip));
                    return;
                }
                SignUpViewModel signUpViewModel3 = this.this$0.mSignUpViewModel;
                ActivityKasaSignUpBinding activityKasaSignUpBinding = null;
                if (signUpViewModel3 == null) {
                    kotlin.jvm.internal.j.y("mSignUpViewModel");
                    signUpViewModel3 = null;
                }
                UserEmailInputView userEmailInputView = this.this$0.mEmailInputView;
                if (userEmailInputView == null) {
                    kotlin.jvm.internal.j.y("mEmailInputView");
                    userEmailInputView = null;
                }
                String etEmail = userEmailInputView.getEtEmail();
                kotlin.jvm.internal.j.g(etEmail, "mEmailInputView.etEmail");
                String string = StringsKt__StringsKt.F0(etEmail).toString();
                UserPasswordInputView userPasswordInputView = this.this$0.mPasswordInputView;
                if (userPasswordInputView == null) {
                    kotlin.jvm.internal.j.y("mPasswordInputView");
                    userPasswordInputView = null;
                }
                String etPassword = userPasswordInputView.getEtPassword();
                String str = this.this$0.mRegionCode;
                ActivityKasaSignUpBinding activityKasaSignUpBinding2 = this.this$0.mBinding;
                if (activityKasaSignUpBinding2 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityKasaSignUpBinding = activityKasaSignUpBinding2;
                }
                signUpViewModel3.s(string, etPassword, str, activityKasaSignUpBinding.f27566c.isChecked());
            }
        };
        liveDataQ.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.p0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSignUpActivity.Oh(lVar, obj);
            }
        });
        SignUpViewModel signUpViewModel3 = this.mSignUpViewModel;
        if (signUpViewModel3 == null) {
            kotlin.jvm.internal.j.y("mSignUpViewModel");
        } else {
            signUpViewModel2 = signUpViewModel3;
        }
        LiveData<CloudException> liveDataR = signUpViewModel2.r();
        final yf0.l<CloudException, pf0.j> lVar2 = new yf0.l<CloudException, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaSignUpActivity$subscribeViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudException cloudException) {
                invoke2(cloudException);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudException cloudException) {
                this.this$0.Mh(cloudException);
            }
        };
        liveDataR.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.r0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSignUpActivity.Ph(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Qh() {
        ActivityKasaSignUpBinding activityKasaSignUpBinding = this.mBinding;
        ActivityKasaSignUpBinding activityKasaSignUpBinding2 = null;
        if (activityKasaSignUpBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaSignUpBinding = null;
        }
        activityKasaSignUpBinding.f27567d.setChecked(false);
        ActivityKasaSignUpBinding activityKasaSignUpBinding3 = this.mBinding;
        if (activityKasaSignUpBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaSignUpBinding3 = null;
        }
        activityKasaSignUpBinding3.f27566c.setChecked(false);
        ActivityKasaSignUpBinding activityKasaSignUpBinding4 = this.mBinding;
        if (activityKasaSignUpBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityKasaSignUpBinding2 = activityKasaSignUpBinding4;
        }
        activityKasaSignUpBinding2.f27567d.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.kasalogin.y0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                KasaSignUpActivity.Rh(this.f45944a, compoundButton, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(KasaSignUpActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Sh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Sh() {
        /*
            r4 = this;
            com.tplink.iot.databinding.ActivityKasaSignUpBinding r0 = r4.mBinding
            r1 = 0
            java.lang.String r2 = "mBinding"
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.j.y(r2)
            r0 = r1
        Lb:
            com.tplink.hellotp.ui.TextViewPlus r0 = r0.f27569f
            boolean r3 = r4.xh()
            if (r3 == 0) goto L26
            com.tplink.iot.databinding.ActivityKasaSignUpBinding r3 = r4.mBinding
            if (r3 != 0) goto L1b
            kotlin.jvm.internal.j.y(r2)
            goto L1c
        L1b:
            r1 = r3
        L1c:
            android.widget.CheckBox r1 = r1.f27567d
            boolean r1 = r1.isChecked()
            if (r1 == 0) goto L26
            r1 = 1
            goto L27
        L26:
            r1 = 0
        L27:
            r0.setEnabled(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasalogin.KasaSignUpActivity.Sh():void");
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.layout_register_email);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.layout_register_email)");
        UserEmailInputView userEmailInputView = (UserEmailInputView) viewFindViewById;
        this.mEmailInputView = userEmailInputView;
        ActivityKasaSignUpBinding activityKasaSignUpBinding = null;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("mEmailInputView");
            userEmailInputView = null;
        }
        userEmailInputView.setOnEditFocusChangedListener(new View.OnFocusChangeListener() { // from class: com.tplink.iot.kasalogin.s0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                KasaSignUpActivity.Ch(this.f45929a, view, z11);
            }
        });
        UserEmailInputView userEmailInputView2 = this.mEmailInputView;
        if (userEmailInputView2 == null) {
            kotlin.jvm.internal.j.y("mEmailInputView");
            userEmailInputView2 = null;
        }
        userEmailInputView2.a(new a());
        View viewFindViewById2 = findViewById(R.id.layout_register_password);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.layout_register_password)");
        UserPasswordInputView userPasswordInputView = (UserPasswordInputView) viewFindViewById2;
        this.mPasswordInputView = userPasswordInputView;
        if (userPasswordInputView == null) {
            kotlin.jvm.internal.j.y("mPasswordInputView");
            userPasswordInputView = null;
        }
        userPasswordInputView.setOnEditFocusChangedListener(new View.OnFocusChangeListener() { // from class: com.tplink.iot.kasalogin.t0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                KasaSignUpActivity.Dh(this.f45931a, view, z11);
            }
        });
        UserPasswordInputView userPasswordInputView2 = this.mPasswordInputView;
        if (userPasswordInputView2 == null) {
            kotlin.jvm.internal.j.y("mPasswordInputView");
            userPasswordInputView2 = null;
        }
        userPasswordInputView2.c(new b());
        View viewFindViewById3 = findViewById(R.id.layout_confirm_register_password);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.layout…onfirm_register_password)");
        UserPasswordInputView userPasswordInputView3 = (UserPasswordInputView) viewFindViewById3;
        this.mConfirmPasswordInputView = userPasswordInputView3;
        if (userPasswordInputView3 == null) {
            kotlin.jvm.internal.j.y("mConfirmPasswordInputView");
            userPasswordInputView3 = null;
        }
        userPasswordInputView3.setHint(getString(R.string.common_confirm_psw));
        UserPasswordInputView userPasswordInputView4 = this.mConfirmPasswordInputView;
        if (userPasswordInputView4 == null) {
            kotlin.jvm.internal.j.y("mConfirmPasswordInputView");
            userPasswordInputView4 = null;
        }
        userPasswordInputView4.setOnEditFocusChangedListener(new View.OnFocusChangeListener() { // from class: com.tplink.iot.kasalogin.u0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                KasaSignUpActivity.Eh(this.f45933a, view, z11);
            }
        });
        UserPasswordInputView userPasswordInputView5 = this.mConfirmPasswordInputView;
        if (userPasswordInputView5 == null) {
            kotlin.jvm.internal.j.y("mConfirmPasswordInputView");
            userPasswordInputView5 = null;
        }
        userPasswordInputView5.c(new c());
        UserPasswordInputView userPasswordInputView6 = this.mConfirmPasswordInputView;
        if (userPasswordInputView6 == null) {
            kotlin.jvm.internal.j.y("mConfirmPasswordInputView");
            userPasswordInputView6 = null;
        }
        userPasswordInputView6.setIMEAction(5);
        UserPasswordInputView userPasswordInputView7 = this.mConfirmPasswordInputView;
        if (userPasswordInputView7 == null) {
            kotlin.jvm.internal.j.y("mConfirmPasswordInputView");
            userPasswordInputView7 = null;
        }
        userPasswordInputView7.setEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tplink.iot.kasalogin.v0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return KasaSignUpActivity.Fh(this.f45935a, textView, i11, keyEvent);
            }
        });
        ActivityKasaSignUpBinding activityKasaSignUpBinding2 = this.mBinding;
        if (activityKasaSignUpBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaSignUpBinding2 = null;
        }
        activityKasaSignUpBinding2.f27564a.setOnClickListener(this);
        String strA = ap.a.a(this);
        this.mRegionCode = strA;
        if (strA != null) {
            ActivityKasaSignUpBinding activityKasaSignUpBinding3 = this.mBinding;
            if (activityKasaSignUpBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityKasaSignUpBinding3 = null;
            }
            activityKasaSignUpBinding3.f27564a.setText(getString(CloudRegionCode.fromSymbol(this.mRegionCode)));
        }
        ActivityKasaSignUpBinding activityKasaSignUpBinding4 = this.mBinding;
        if (activityKasaSignUpBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaSignUpBinding4 = null;
        }
        activityKasaSignUpBinding4.f27569f.setOnClickListener(this);
        String string = getString(R.string.about_item_title_privacy);
        kotlin.jvm.internal.j.g(string, "getString(R.string.about_item_title_privacy)");
        String string2 = getString(R.string.about_item_title_terms);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.about_item_title_terms)");
        ActivityKasaSignUpBinding activityKasaSignUpBinding5 = this.mBinding;
        if (activityKasaSignUpBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaSignUpBinding5 = null;
        }
        com.tplink.iot.Utils.w0.l(this, activityKasaSignUpBinding5.f27568e, R.string.check_pp_tou, string, string2, R.color.common_iot_main_blue, new w0.i() { // from class: com.tplink.iot.kasalogin.w0
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                KasaSignUpActivity.Gh(this.f45941a);
            }
        }, new w0.h() { // from class: com.tplink.iot.kasalogin.x0
            @Override // com.tplink.iot.Utils.w0.h
            public final void a() {
                KasaSignUpActivity.Hh(this.f45942a);
            }
        });
        Qh();
        if (getIntent() != null && getIntent().getStringExtra("SignUpEmail") != null) {
            UserEmailInputView userEmailInputView3 = this.mEmailInputView;
            if (userEmailInputView3 == null) {
                kotlin.jvm.internal.j.y("mEmailInputView");
                userEmailInputView3 = null;
            }
            userEmailInputView3.setEtEmail(getIntent().getStringExtra("SignUpEmail"));
        }
        ActivityKasaSignUpBinding activityKasaSignUpBinding6 = this.mBinding;
        if (activityKasaSignUpBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityKasaSignUpBinding = activityKasaSignUpBinding6;
        }
        activityKasaSignUpBinding.f27569f.setEnabled(false);
    }

    private final boolean xh() {
        UserEmailInputView userEmailInputView = this.mEmailInputView;
        UserPasswordInputView userPasswordInputView = null;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("mEmailInputView");
            userEmailInputView = null;
        }
        if (ac0.b.c(userEmailInputView.getEtEmail())) {
            UserPasswordInputView userPasswordInputView2 = this.mPasswordInputView;
            if (userPasswordInputView2 == null) {
                kotlin.jvm.internal.j.y("mPasswordInputView");
                userPasswordInputView2 = null;
            }
            if (com.tplink.iot.Utils.y0.f(userPasswordInputView2.getEtPassword())) {
                UserPasswordInputView userPasswordInputView3 = this.mConfirmPasswordInputView;
                if (userPasswordInputView3 == null) {
                    kotlin.jvm.internal.j.y("mConfirmPasswordInputView");
                    userPasswordInputView3 = null;
                }
                String etPassword = userPasswordInputView3.getEtPassword();
                UserPasswordInputView userPasswordInputView4 = this.mPasswordInputView;
                if (userPasswordInputView4 == null) {
                    kotlin.jvm.internal.j.y("mPasswordInputView");
                } else {
                    userPasswordInputView = userPasswordInputView4;
                }
                if (kotlin.jvm.internal.j.c(etPassword, userPasswordInputView.getEtPassword())) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void yh() {
        KasaMeCommonActivity.rh(this, this.FRAGMENT_PRIVACY_POLICY);
    }

    private final void zh() {
        Intent intent = new Intent(this, (Class<?>) KasaSelectLocationActivity.class);
        if (TextUtils.isEmpty(this.mRegionCode)) {
            intent.putExtra("REGION_CODE", ap.a.b(getApplicationContext()));
        } else {
            intent.putExtra("REGION_CODE", this.mRegionCode);
        }
        startActivityForResult(intent, 1001);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (intent != null && i11 == 1001 && i12 == -1) {
            String stringExtra = intent.getStringExtra("REGION_CODE");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            this.mRegionCode = stringExtra;
            if (stringExtra != null) {
                ActivityKasaSignUpBinding activityKasaSignUpBinding = this.mBinding;
                if (activityKasaSignUpBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityKasaSignUpBinding = null;
                }
                activityKasaSignUpBinding.f27564a.setText(getString(CloudRegionCode.fromSymbol(this.mRegionCode)));
            }
            Qh();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SignUpViewModel signUpViewModel = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.create_account_button) {
            if (numValueOf != null && numValueOf.intValue() == R.id.account_region) {
                uo.p.h();
                wb0.a.g(this);
                zh();
                return;
            }
            return;
        }
        wb0.a.g(this);
        if (TextUtils.isEmpty(this.mRegionCode)) {
            zh();
            return;
        }
        UserEmailInputView userEmailInputView = this.mEmailInputView;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("mEmailInputView");
            userEmailInputView = null;
        }
        String etEmail = userEmailInputView.getEtEmail();
        kotlin.jvm.internal.j.g(etEmail, "mEmailInputView.etEmail");
        uo.p.u(ac0.a.h(StringsKt__StringsKt.F0(etEmail).toString()));
        SignUpViewModel signUpViewModel2 = this.mSignUpViewModel;
        if (signUpViewModel2 == null) {
            kotlin.jvm.internal.j.y("mSignUpViewModel");
        } else {
            signUpViewModel = signUpViewModel2;
        }
        signUpViewModel.t();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_kasa_sign_up);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ut.activity_kasa_sign_up)");
        this.mBinding = (ActivityKasaSignUpBinding) contentView;
        this.mSignUpViewModel = (SignUpViewModel) new ViewModelProvider(this).get(SignUpViewModel.class);
        initView();
        Nh();
    }

    /* JADX INFO: compiled from: KasaSignUpActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasalogin/KasaSignUpActivity$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            UserEmailInputView userEmailInputView = KasaSignUpActivity.this.mEmailInputView;
            if (userEmailInputView == null) {
                kotlin.jvm.internal.j.y("mEmailInputView");
                userEmailInputView = null;
            }
            userEmailInputView.c();
            KasaSignUpActivity.this.Sh();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* JADX INFO: compiled from: KasaSignUpActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasalogin/KasaSignUpActivity$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            UserPasswordInputView userPasswordInputView = KasaSignUpActivity.this.mPasswordInputView;
            if (userPasswordInputView == null) {
                kotlin.jvm.internal.j.y("mPasswordInputView");
                userPasswordInputView = null;
            }
            userPasswordInputView.d();
            KasaSignUpActivity.this.Sh();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* JADX INFO: compiled from: KasaSignUpActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasalogin/KasaSignUpActivity$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            UserPasswordInputView userPasswordInputView = KasaSignUpActivity.this.mConfirmPasswordInputView;
            if (userPasswordInputView == null) {
                kotlin.jvm.internal.j.y("mConfirmPasswordInputView");
                userPasswordInputView = null;
            }
            userPasswordInputView.d();
            KasaSignUpActivity.this.Sh();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
