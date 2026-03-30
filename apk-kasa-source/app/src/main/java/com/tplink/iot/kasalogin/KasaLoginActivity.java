package com.tplink.iot.kasalogin;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.hellotp.features.accountmanagement.ui.UserEmailInputView;
import com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView;
import com.tplink.iot.databinding.ActivityKasaLoginBinding;
import com.tplink.iot.mfa.login.view.CodeMethod;
import com.tplink.iot.mfa.login.view.RequestTooMuchCodDialog;
import com.tplink.iot.mfa.login.view.VerifyLoginCodeActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.login.LoginViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplinkra.iot.ErrorConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaLoginActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Route(path = "/kasalogin/login")
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\bF\u0010GJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u001a\u0010\t\u001a\u00020\u00032\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\u0012\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u001b\u001a\u00020\u0003H\u0014J\u0012\u0010\u001e\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\"\u0010#\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010\u0013H\u0014R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u00020\u001f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006H"}, d2 = {"Lcom/tplink/iot/kasalogin/KasaLoginActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initView", "Dh", "Lzy/n;", "Lcom/tplink/cloud/bean/account/result/LoginV2Result;", "resultTMPDataWrapper", "th", "xh", "rh", "wh", "vh", "", "qh", "yh", "Ah", "sh", "Landroid/content/Intent;", "intent", "ph", "Ch", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onNewIntent", "onResume", "Landroid/view/View;", "v", "onClick", "", "requestCode", "resultCode", "data", "onActivityResult", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserEmailInputView;", "a", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserEmailInputView;", "layoutRegisterEmail", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserPasswordInputView;", "b", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserPasswordInputView;", "layoutRegisterPassword", "Lcom/tplink/iot/databinding/ActivityKasaLoginBinding;", "c", "Lcom/tplink/iot/databinding/ActivityKasaLoginBinding;", "mBinding", "Lcom/tplink/iot/viewmodel/login/LoginViewModel;", "d", "Lcom/tplink/iot/viewmodel/login/LoginViewModel;", "mLoginViewModel", "e", "I", "REQUEST_RETRIEVE_ACCOUNT", "f", "Ljava/lang/String;", "mfaProcessId", "g", "mfaEmail", "Landroid/text/TextWatcher;", "i", "Landroid/text/TextWatcher;", "emailTextWatcher", "k", "passwordTextWatcher", "Landroid/widget/TextView$OnEditorActionListener;", "o", "Landroid/widget/TextView$OnEditorActionListener;", "loginFragmentOnEditorActionListener", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaLoginActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private UserEmailInputView layoutRegisterEmail;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private UserPasswordInputView layoutRegisterPassword;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ActivityKasaLoginBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private LoginViewModel mLoginViewModel;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f45842p = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int REQUEST_RETRIEVE_ACCOUNT = 100;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String mfaProcessId = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mfaEmail = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final TextWatcher emailTextWatcher = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final TextWatcher passwordTextWatcher = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final TextView.OnEditorActionListener loginFragmentOnEditorActionListener = new TextView.OnEditorActionListener() { // from class: com.tplink.iot.kasalogin.g0
        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            return KasaLoginActivity.uh(this.f45901a, textView, i11, keyEvent);
        }
    };

    /* JADX INFO: compiled from: KasaLoginActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasalogin/KasaLoginActivity$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "before", "count", "Lpf0/j;", "onTextChanged", "after", "beforeTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {
        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void afterTextChanged(android.text.Editable r3) {
            /*
                r2 = this;
                java.lang.String r0 = "s"
                kotlin.jvm.internal.j.h(r3, r0)
                com.tplink.iot.kasalogin.KasaLoginActivity r0 = com.tplink.iot.kasalogin.KasaLoginActivity.this
                com.tplink.hellotp.features.accountmanagement.ui.UserEmailInputView r0 = com.tplink.iot.kasalogin.KasaLoginActivity.ih(r0)
                r1 = 0
                if (r0 != 0) goto L14
                java.lang.String r0 = "layoutRegisterEmail"
                kotlin.jvm.internal.j.y(r0)
                r0 = r1
            L14:
                r0.c()
                com.tplink.iot.kasalogin.KasaLoginActivity r0 = com.tplink.iot.kasalogin.KasaLoginActivity.this
                com.tplink.iot.databinding.ActivityKasaLoginBinding r0 = com.tplink.iot.kasalogin.KasaLoginActivity.kh(r0)
                if (r0 != 0) goto L25
                java.lang.String r0 = "mBinding"
                kotlin.jvm.internal.j.y(r0)
                r0 = r1
            L25:
                com.tplink.hellotp.ui.TextViewPlus r0 = r0.f27420c
                java.lang.CharSequence r3 = kotlin.text.l.F0(r3)
                boolean r3 = android.text.TextUtils.isEmpty(r3)
                if (r3 != 0) goto L4c
                com.tplink.iot.kasalogin.KasaLoginActivity r3 = com.tplink.iot.kasalogin.KasaLoginActivity.this
                com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView r3 = com.tplink.iot.kasalogin.KasaLoginActivity.jh(r3)
                if (r3 != 0) goto L3f
                java.lang.String r3 = "layoutRegisterPassword"
                kotlin.jvm.internal.j.y(r3)
                goto L40
            L3f:
                r1 = r3
            L40:
                java.lang.String r3 = r1.getEtPassword()
                boolean r3 = android.text.TextUtils.isEmpty(r3)
                if (r3 != 0) goto L4c
                r3 = 1
                goto L4d
            L4c:
                r3 = 0
            L4d:
                r0.setEnabled(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasalogin.KasaLoginActivity.a.afterTextChanged(android.text.Editable):void");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(s11, "s");
        }
    }

    /* JADX INFO: compiled from: KasaLoginActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasalogin/KasaLoginActivity$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "before", "count", "Lpf0/j;", "onTextChanged", "after", "beforeTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void afterTextChanged(android.text.Editable r3) {
            /*
                r2 = this;
                java.lang.String r0 = "s"
                kotlin.jvm.internal.j.h(r3, r0)
                com.tplink.iot.kasalogin.KasaLoginActivity r0 = com.tplink.iot.kasalogin.KasaLoginActivity.this
                com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView r0 = com.tplink.iot.kasalogin.KasaLoginActivity.jh(r0)
                r1 = 0
                if (r0 != 0) goto L14
                java.lang.String r0 = "layoutRegisterPassword"
                kotlin.jvm.internal.j.y(r0)
                r0 = r1
            L14:
                r0.d()
                com.tplink.iot.kasalogin.KasaLoginActivity r0 = com.tplink.iot.kasalogin.KasaLoginActivity.this
                com.tplink.iot.databinding.ActivityKasaLoginBinding r0 = com.tplink.iot.kasalogin.KasaLoginActivity.kh(r0)
                if (r0 != 0) goto L25
                java.lang.String r0 = "mBinding"
                kotlin.jvm.internal.j.y(r0)
                r0 = r1
            L25:
                com.tplink.hellotp.ui.TextViewPlus r0 = r0.f27420c
                boolean r3 = android.text.TextUtils.isEmpty(r3)
                if (r3 != 0) goto L48
                com.tplink.iot.kasalogin.KasaLoginActivity r3 = com.tplink.iot.kasalogin.KasaLoginActivity.this
                com.tplink.hellotp.features.accountmanagement.ui.UserEmailInputView r3 = com.tplink.iot.kasalogin.KasaLoginActivity.ih(r3)
                if (r3 != 0) goto L3b
                java.lang.String r3 = "layoutRegisterEmail"
                kotlin.jvm.internal.j.y(r3)
                goto L3c
            L3b:
                r1 = r3
            L3c:
                java.lang.String r3 = r1.getEtEmail()
                boolean r3 = android.text.TextUtils.isEmpty(r3)
                if (r3 != 0) goto L48
                r3 = 1
                goto L49
            L48:
                r3 = 0
            L49:
                r0.setEnabled(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasalogin.KasaLoginActivity.b.afterTextChanged(android.text.Editable):void");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(s11, "s");
        }
    }

    private final void Ah() {
        new TPMaterialDialogV2.Builder(this).i(R.string.resend_activation_email_confirm, R.color.common_iot_dark_black).o(R.string.common_resend, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasalogin.i0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                KasaLoginActivity.Bh(this.f45907a, view);
            }
        }).l(R.string.common_cancel, R.color.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(KasaLoginActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.sh();
    }

    private final void Ch() {
        new TPMaterialDialogV2.Builder(this).i(R.string.account_login_expired, R.color.common_iot_dark_black).o(R.string.common_ok, R.color.common_iot_main_blue, null).setCancelable(false).c(false).g(8, 8).show();
    }

    private final void Dh() {
        LoginViewModel loginViewModel = this.mLoginViewModel;
        LoginViewModel loginViewModel2 = null;
        if (loginViewModel == null) {
            kotlin.jvm.internal.j.y("mLoginViewModel");
            loginViewModel = null;
        }
        LiveData<zy.n<LoginV2Result>> liveDataU = loginViewModel.u();
        final yf0.l<zy.n<LoginV2Result>, pf0.j> lVar = new yf0.l<zy.n<LoginV2Result>, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaLoginActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<LoginV2Result> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<LoginV2Result> nVar) {
                this.this$0.th(nVar);
            }
        };
        liveDataU.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaLoginActivity.Eh(lVar, obj);
            }
        });
        LoginViewModel loginViewModel3 = this.mLoginViewModel;
        if (loginViewModel3 == null) {
            kotlin.jvm.internal.j.y("mLoginViewModel");
        } else {
            loginViewModel2 = loginViewModel3;
        }
        loginViewModel2.w().observe(this, new Observer<Integer>() { // from class: com.tplink.iot.kasalogin.KasaLoginActivity$subscribeViewModel$2
            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Integer errorCode) {
                UserEmailInputView userEmailInputView = this.f45845a.layoutRegisterEmail;
                LoginViewModel loginViewModel4 = null;
                if (userEmailInputView == null) {
                    kotlin.jvm.internal.j.y("layoutRegisterEmail");
                    userEmailInputView = null;
                }
                String etEmail = userEmailInputView.getEtEmail();
                kotlin.jvm.internal.j.g(etEmail, "layoutRegisterEmail.etEmail");
                UserPasswordInputView userPasswordInputView = this.f45845a.layoutRegisterPassword;
                if (userPasswordInputView == null) {
                    kotlin.jvm.internal.j.y("layoutRegisterPassword");
                    userPasswordInputView = null;
                }
                String etPassword = userPasswordInputView.getEtPassword();
                kotlin.jvm.internal.j.g(etPassword, "layoutRegisterPassword.etPassword");
                if (errorCode != null && errorCode.intValue() == 1) {
                    com.tplink.libbaseui.base.utils.f0.j();
                    VerifyLoginCodeActivity.Companion companion = VerifyLoginCodeActivity.INSTANCE;
                    KasaLoginActivity kasaLoginActivity = this.f45845a;
                    companion.a(kasaLoginActivity, etEmail, etPassword, kasaLoginActivity.mfaProcessId, CodeMethod.PUSH, true, this.f45845a.mfaEmail);
                    return;
                }
                if (errorCode != null && errorCode.intValue() == 2) {
                    com.tplink.libbaseui.base.utils.f0.j();
                    VerifyLoginCodeActivity.Companion companion2 = VerifyLoginCodeActivity.INSTANCE;
                    KasaLoginActivity kasaLoginActivity2 = this.f45845a;
                    companion2.a(kasaLoginActivity2, etEmail, etPassword, kasaLoginActivity2.mfaProcessId, CodeMethod.PUSH, false, this.f45845a.mfaEmail);
                    return;
                }
                if (errorCode != null && errorCode.intValue() == 3) {
                    com.tplink.libbaseui.base.utils.f0.j();
                    VerifyLoginCodeActivity.Companion companion3 = VerifyLoginCodeActivity.INSTANCE;
                    KasaLoginActivity kasaLoginActivity3 = this.f45845a;
                    companion3.a(kasaLoginActivity3, etEmail, etPassword, kasaLoginActivity3.mfaProcessId, CodeMethod.EMAIL, true, this.f45845a.mfaEmail);
                    return;
                }
                if (errorCode != null && errorCode.intValue() == 4) {
                    com.tplink.libbaseui.base.utils.f0.j();
                    VerifyLoginCodeActivity.Companion companion4 = VerifyLoginCodeActivity.INSTANCE;
                    KasaLoginActivity kasaLoginActivity4 = this.f45845a;
                    companion4.a(kasaLoginActivity4, etEmail, etPassword, kasaLoginActivity4.mfaProcessId, CodeMethod.EMAIL, false, this.f45845a.mfaEmail);
                    return;
                }
                if (errorCode != null && errorCode.intValue() == 5) {
                    LoginViewModel loginViewModel5 = this.f45845a.mLoginViewModel;
                    if (loginViewModel5 == null) {
                        kotlin.jvm.internal.j.y("mLoginViewModel");
                    } else {
                        loginViewModel4 = loginViewModel5;
                    }
                    loginViewModel4.y(etEmail, etPassword);
                    return;
                }
                if (errorCode != null && errorCode.intValue() == 6) {
                    RequestTooMuchCodDialog.Companion companion5 = RequestTooMuchCodDialog.INSTANCE;
                    FragmentManager supportFragmentManager = this.f45845a.getSupportFragmentManager();
                    kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
                    companion5.a(supportFragmentManager);
                    com.tplink.libbaseui.base.utils.f0.j();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.layout_register_email);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.layout_register_email)");
        this.layoutRegisterEmail = (UserEmailInputView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.layout_register_password);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.layout_register_password)");
        this.layoutRegisterPassword = (UserPasswordInputView) viewFindViewById2;
        UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
        UserEmailInputView userEmailInputView2 = null;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        userEmailInputView.a(this.emailTextWatcher);
        UserPasswordInputView userPasswordInputView = this.layoutRegisterPassword;
        if (userPasswordInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterPassword");
            userPasswordInputView = null;
        }
        userPasswordInputView.setPassword("");
        UserPasswordInputView userPasswordInputView2 = this.layoutRegisterPassword;
        if (userPasswordInputView2 == null) {
            kotlin.jvm.internal.j.y("layoutRegisterPassword");
            userPasswordInputView2 = null;
        }
        userPasswordInputView2.c(this.passwordTextWatcher);
        UserPasswordInputView userPasswordInputView3 = this.layoutRegisterPassword;
        if (userPasswordInputView3 == null) {
            kotlin.jvm.internal.j.y("layoutRegisterPassword");
            userPasswordInputView3 = null;
        }
        userPasswordInputView3.setIMEAction(6);
        UserPasswordInputView userPasswordInputView4 = this.layoutRegisterPassword;
        if (userPasswordInputView4 == null) {
            kotlin.jvm.internal.j.y("layoutRegisterPassword");
            userPasswordInputView4 = null;
        }
        userPasswordInputView4.setEditorActionListener(this.loginFragmentOnEditorActionListener);
        ActivityKasaLoginBinding activityKasaLoginBinding = this.mBinding;
        if (activityKasaLoginBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaLoginBinding = null;
        }
        activityKasaLoginBinding.f27420c.setEnabled(false);
        ActivityKasaLoginBinding activityKasaLoginBinding2 = this.mBinding;
        if (activityKasaLoginBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaLoginBinding2 = null;
        }
        activityKasaLoginBinding2.f27420c.setOnClickListener(this);
        ActivityKasaLoginBinding activityKasaLoginBinding3 = this.mBinding;
        if (activityKasaLoginBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaLoginBinding3 = null;
        }
        activityKasaLoginBinding3.f27422e.setOnClickListener(this);
        String stringExtra = getIntent().getStringExtra("SignUpEmail");
        if (!TextUtils.isEmpty(stringExtra)) {
            UserEmailInputView userEmailInputView3 = this.layoutRegisterEmail;
            if (userEmailInputView3 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterEmail");
            } else {
                userEmailInputView2 = userEmailInputView3;
            }
            userEmailInputView2.setEtEmail(stringExtra);
        }
        ((EditText) findViewById(R.id.et_email)).requestFocus();
        wb0.a.i(this);
    }

    private final void ph(Intent intent) {
        if (intent != null && intent.hasExtra("SignUpE_pwd_error") && intent.getBooleanExtra("SignUpE_pwd_error", false)) {
            UserPasswordInputView userPasswordInputView = this.layoutRegisterPassword;
            if (userPasswordInputView == null) {
                kotlin.jvm.internal.j.y("layoutRegisterPassword");
                userPasswordInputView = null;
            }
            userPasswordInputView.f();
            Ch();
        }
    }

    private final String qh() {
        UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
        UserEmailInputView userEmailInputView2 = null;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        if (!userEmailInputView.d()) {
            return "";
        }
        UserEmailInputView userEmailInputView3 = this.layoutRegisterEmail;
        if (userEmailInputView3 == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
        } else {
            userEmailInputView2 = userEmailInputView3;
        }
        String etEmail = userEmailInputView2.getEtEmail();
        kotlin.jvm.internal.j.g(etEmail, "layoutRegisterEmail.etEmail");
        return etEmail;
    }

    private final void rh() {
        com.tplink.libbaseui.base.utils.f0.j();
        gotoMainActivity();
        y00.b.f92962a.W();
    }

    private final void sh() {
        Intent intent = new Intent(this, (Class<?>) KasaCheckMailboxActivity.class);
        intent.putExtra("SignUpEmail", qh());
        UserPasswordInputView userPasswordInputView = this.layoutRegisterPassword;
        if (userPasswordInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterPassword");
            userPasswordInputView = null;
        }
        intent.putExtra("SignUpPassword", userPasswordInputView.getEtPassword());
        intent.putExtra("EmailType", 1);
        intent.putExtra("IntoType", 5);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void th(zy.n<LoginV2Result> nVar) {
        if (nVar == null) {
            com.tplink.libbaseui.base.utils.f0.w(this);
            return;
        }
        if (nVar.b() != 0 || nVar.a() == null) {
            com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.account_login_common_failed_tip));
        }
        LoginV2Result loginV2ResultA = nVar.a();
        kotlin.jvm.internal.j.e(loginV2ResultA);
        LoginV2Result loginV2Result = loginV2ResultA;
        int iD = r10.a.d(loginV2Result.getErrorCode());
        int lockedMinutes = loginV2Result.getLockedMinutes();
        if (iD == -20212) {
            wh();
            return;
        }
        if (iD != 0) {
            com.tplink.libbaseui.base.utils.f0.j();
        }
        if (iD == 0) {
            uo.p.k(Integer.valueOf(iD), qh());
        } else {
            uo.p.k(Integer.valueOf(iD), qh());
        }
        if (iD == -23003) {
            com.tplink.iot.Utils.e.m(this);
            return;
        }
        UserPasswordInputView userPasswordInputView = null;
        if (iD == -20677) {
            String mfaProcessId = loginV2Result.getMfaProcessId();
            kotlin.jvm.internal.j.g(mfaProcessId, "loginV2Result.mfaProcessId");
            this.mfaProcessId = mfaProcessId;
            String mfaEmail = loginV2Result.getMfaEmail();
            kotlin.jvm.internal.j.g(mfaEmail, "loginV2Result.mfaEmail");
            this.mfaEmail = mfaEmail;
            if (!TextUtils.isEmpty(loginV2Result.getAppServerUrl())) {
                r10.d dVarH0 = r10.d.H0();
                UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
                if (userEmailInputView == null) {
                    kotlin.jvm.internal.j.y("layoutRegisterEmail");
                    userEmailInputView = null;
                }
                dVarH0.h1(userEmailInputView.getEtEmail(), loginV2Result.getAppServerUrl());
            }
            LoginViewModel loginViewModel = this.mLoginViewModel;
            if (loginViewModel == null) {
                kotlin.jvm.internal.j.y("mLoginViewModel");
                loginViewModel = null;
            }
            UserEmailInputView userEmailInputView2 = this.layoutRegisterEmail;
            if (userEmailInputView2 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterEmail");
                userEmailInputView2 = null;
            }
            String etEmail = userEmailInputView2.getEtEmail();
            UserPasswordInputView userPasswordInputView2 = this.layoutRegisterPassword;
            if (userPasswordInputView2 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterPassword");
            } else {
                userPasswordInputView = userPasswordInputView2;
            }
            loginViewModel.v(etEmail, userPasswordInputView.getEtPassword());
            return;
        }
        if (iD == -20661) {
            com.tplink.iot.Utils.e.g(this, lockedMinutes, qh());
            return;
        }
        if (iD == -20615 || iD == -20200) {
            UserPasswordInputView userPasswordInputView3 = this.layoutRegisterPassword;
            if (userPasswordInputView3 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterPassword");
            } else {
                userPasswordInputView = userPasswordInputView3;
            }
            userPasswordInputView.setErrorAndFocus(getString(R.string.error_incorrect_email_or_password));
            return;
        }
        if (iD == -20004) {
            com.tplink.iot.Utils.e.l(this, lockedMinutes);
            return;
        }
        if (iD == 0) {
            xh();
            return;
        }
        switch (iD) {
            case ErrorConstants.APP_ACCOUNT_INACTIVE /* -20602 */:
                Ah();
                break;
            case ErrorConstants.APP_CREDENTIAL_MISMATCH /* -20601 */:
                int failedAttempts = loginV2Result.getFailedAttempts();
                int remainAttempts = loginV2Result.getRemainAttempts();
                int remainAttempts2 = loginV2Result.getRemainAttempts() + loginV2Result.getFailedAttempts();
                if (failedAttempts == remainAttempts2) {
                    com.tplink.iot.Utils.e.g(this, lockedMinutes, qh());
                } else if (remainAttempts != 1) {
                    UserPasswordInputView userPasswordInputView4 = this.layoutRegisterPassword;
                    if (userPasswordInputView4 == null) {
                        kotlin.jvm.internal.j.y("layoutRegisterPassword");
                    } else {
                        userPasswordInputView = userPasswordInputView4;
                    }
                    userPasswordInputView.setErrorAndFocus(getString(R.string.error_incorrect_email_or_password));
                } else {
                    com.tplink.iot.Utils.e.i(this, remainAttempts, remainAttempts2, lockedMinutes);
                }
                break;
            case -20600:
                yh();
                break;
            default:
                com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.account_login_common_failed_tip));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean uh(KasaLoginActivity this$0, TextView textView, int i11, KeyEvent keyEvent) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i11 != 6) {
            return false;
        }
        wb0.a.g(this$0);
        this$0.wh();
        return true;
    }

    private final void vh() {
        String strH;
        wb0.a.g(this);
        Intent intent = new Intent(this, (Class<?>) KasaForgotPasswordActivity.class);
        UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
        UserEmailInputView userEmailInputView2 = null;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        String etEmail = userEmailInputView.getEtEmail();
        kotlin.jvm.internal.j.g(etEmail, "layoutRegisterEmail.etEmail");
        if (etEmail.length() > 0) {
            UserEmailInputView userEmailInputView3 = this.layoutRegisterEmail;
            if (userEmailInputView3 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterEmail");
                userEmailInputView3 = null;
            }
            intent.putExtra("ResetAccountMail", userEmailInputView3.getEtEmail());
            UserEmailInputView userEmailInputView4 = this.layoutRegisterEmail;
            if (userEmailInputView4 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterEmail");
            } else {
                userEmailInputView2 = userEmailInputView4;
            }
            strH = ac0.a.h(userEmailInputView2.getEtEmail());
            kotlin.jvm.internal.j.g(strH, "getMD5String(layoutRegisterEmail.etEmail)");
        } else {
            strH = "";
        }
        startActivityForResult(intent, this.REQUEST_RETRIEVE_ACCOUNT);
        uo.p.g(strH);
    }

    private final void wh() {
        UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
        ActivityKasaLoginBinding activityKasaLoginBinding = null;
        LoginViewModel loginViewModel = null;
        ActivityKasaLoginBinding activityKasaLoginBinding2 = null;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        String etEmail = userEmailInputView.getEtEmail();
        kotlin.jvm.internal.j.g(etEmail, "layoutRegisterEmail.etEmail");
        UserPasswordInputView userPasswordInputView = this.layoutRegisterPassword;
        if (userPasswordInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterPassword");
            userPasswordInputView = null;
        }
        String etPassword = userPasswordInputView.getEtPassword();
        kotlin.jvm.internal.j.g(etPassword, "layoutRegisterPassword.etPassword");
        UserEmailInputView userEmailInputView2 = this.layoutRegisterEmail;
        if (userEmailInputView2 == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView2 = null;
        }
        if (!userEmailInputView2.d()) {
            UserPasswordInputView userPasswordInputView2 = this.layoutRegisterPassword;
            if (userPasswordInputView2 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterPassword");
                userPasswordInputView2 = null;
            }
            userPasswordInputView2.e();
            ActivityKasaLoginBinding activityKasaLoginBinding3 = this.mBinding;
            if (activityKasaLoginBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityKasaLoginBinding = activityKasaLoginBinding3;
            }
            activityKasaLoginBinding.f27420c.setEnabled(false);
            return;
        }
        UserPasswordInputView userPasswordInputView3 = this.layoutRegisterPassword;
        if (userPasswordInputView3 == null) {
            kotlin.jvm.internal.j.y("layoutRegisterPassword");
            userPasswordInputView3 = null;
        }
        if (userPasswordInputView3.e()) {
            LoginViewModel loginViewModel2 = this.mLoginViewModel;
            if (loginViewModel2 == null) {
                kotlin.jvm.internal.j.y("mLoginViewModel");
            } else {
                loginViewModel = loginViewModel2;
            }
            loginViewModel.B(etEmail, etPassword);
            return;
        }
        ActivityKasaLoginBinding activityKasaLoginBinding4 = this.mBinding;
        if (activityKasaLoginBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityKasaLoginBinding2 = activityKasaLoginBinding4;
        }
        activityKasaLoginBinding2.f27420c.setEnabled(false);
    }

    private final void xh() {
        rh();
    }

    private final void yh() {
        TSnackbar.x(this, R.string.cloud_account_login_not_reg, 0).G(R.string.register_sign_up, new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaLoginActivity.zh(this.f45910a, view);
            }
        }).J(getResources().getColor(R.color.common_iot_main_blue)).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(KasaLoginActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Intent intent = new Intent(this$0, (Class<?>) KasaSignUpActivity.class);
        intent.putExtra("SignUpEmail", this$0.qh());
        this$0.startActivity(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (intent != null && i11 == this.REQUEST_RETRIEVE_ACCOUNT && i12 == -1) {
            String stringExtra = intent.getStringExtra("ResetAccountMail");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
            UserPasswordInputView userPasswordInputView = null;
            if (userEmailInputView == null) {
                kotlin.jvm.internal.j.y("layoutRegisterEmail");
                userEmailInputView = null;
            }
            userEmailInputView.setEtEmail(stringExtra);
            UserPasswordInputView userPasswordInputView2 = this.layoutRegisterPassword;
            if (userPasswordInputView2 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterPassword");
            } else {
                userPasswordInputView = userPasswordInputView2;
            }
            userPasswordInputView.setPassword("");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        UserEmailInputView userEmailInputView = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.login_button) {
            UserEmailInputView userEmailInputView2 = this.layoutRegisterEmail;
            if (userEmailInputView2 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterEmail");
            } else {
                userEmailInputView = userEmailInputView2;
            }
            uo.p.j(ac0.a.h(userEmailInputView.getEtEmail()));
            wb0.a.g(this);
            wh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_forgot_password) {
            UserEmailInputView userEmailInputView3 = this.layoutRegisterEmail;
            if (userEmailInputView3 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterEmail");
            } else {
                userEmailInputView = userEmailInputView3;
            }
            uo.p.g(ac0.a.h(userEmailInputView.getEtEmail()));
            vh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_kasa_login);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.layout.activity_kasa_login)");
        this.mBinding = (ActivityKasaLoginBinding) contentView;
        this.mLoginViewModel = (LoginViewModel) new ViewModelProvider(this).get(LoginViewModel.class);
        initView();
        Dh();
        ph(getIntent());
        uo.p.l();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("SignUpEmail");
        UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
        UserPasswordInputView userPasswordInputView = null;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        if (stringExtra == null || stringExtra.length() == 0) {
            stringExtra = "";
        }
        userEmailInputView.setEtEmail(stringExtra);
        ph(intent);
        UserPasswordInputView userPasswordInputView2 = this.layoutRegisterPassword;
        if (userPasswordInputView2 == null) {
            kotlin.jvm.internal.j.y("layoutRegisterPassword");
        } else {
            userPasswordInputView = userPasswordInputView2;
        }
        userPasswordInputView.setPassword("");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        LoginViewModel loginViewModel = this.mLoginViewModel;
        if (loginViewModel == null) {
            kotlin.jvm.internal.j.y("mLoginViewModel");
            loginViewModel = null;
        }
        if (loginViewModel.z()) {
            rh();
        }
    }
}
