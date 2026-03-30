package com.tplink.iot.kasalogin;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.features.accountmanagement.ui.UserEmailInputView;
import com.tplink.iot.databinding.ActivityKasaForgotPasswordBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.login.RetrieveAccountViewModel;
import com.tplink.iot.viewmodel.signup.SignUpCheckViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: KasaForgotPasswordActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001*\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b2\u00103J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0019\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/tplink/iot/kasalogin/KasaForgotPasswordActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initView", "yh", "", "email", "oh", "vh", "", "code", "uh", "(Ljava/lang/Integer;)V", "eventCode", "th", "rh", "ph", "nh", "mh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserEmailInputView;", "a", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserEmailInputView;", "layoutRegisterEmail", "Lcom/tplink/iot/viewmodel/login/RetrieveAccountViewModel;", "b", "Lcom/tplink/iot/viewmodel/login/RetrieveAccountViewModel;", "mRetrieveAccountViewModel", "Lcom/tplink/iot/viewmodel/signup/SignUpCheckViewModel;", "c", "Lcom/tplink/iot/viewmodel/signup/SignUpCheckViewModel;", "mSignUpCheckViewModel", "Lcom/tplink/iot/databinding/ActivityKasaForgotPasswordBinding;", "d", "Lcom/tplink/iot/databinding/ActivityKasaForgotPasswordBinding;", "mBinding", "com/tplink/iot/kasalogin/KasaForgotPasswordActivity$a", "e", "Lcom/tplink/iot/kasalogin/KasaForgotPasswordActivity$a;", "emailTextChangeListener", "Landroid/widget/TextView$OnEditorActionListener;", "f", "Landroid/widget/TextView$OnEditorActionListener;", "emailEditorActionListener", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaForgotPasswordActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private UserEmailInputView layoutRegisterEmail;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private RetrieveAccountViewModel mRetrieveAccountViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private SignUpCheckViewModel mSignUpCheckViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ActivityKasaForgotPasswordBinding mBinding;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f45830g = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a emailTextChangeListener = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TextView.OnEditorActionListener emailEditorActionListener = new TextView.OnEditorActionListener() { // from class: com.tplink.iot.kasalogin.d0
        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            return KasaForgotPasswordActivity.lh(this.f45892a, textView, i11, keyEvent);
        }
    };

    private final void initView() {
        String stringExtra;
        View viewFindViewById = findViewById(R.id.layout_register_email);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.layout_register_email)");
        UserEmailInputView userEmailInputView = (UserEmailInputView) viewFindViewById;
        this.layoutRegisterEmail = userEmailInputView;
        UserEmailInputView userEmailInputView2 = null;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        userEmailInputView.a(this.emailTextChangeListener);
        UserEmailInputView userEmailInputView3 = this.layoutRegisterEmail;
        if (userEmailInputView3 == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView3 = null;
        }
        userEmailInputView3.b(this.emailEditorActionListener);
        ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding = this.mBinding;
        if (activityKasaForgotPasswordBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityKasaForgotPasswordBinding = null;
        }
        activityKasaForgotPasswordBinding.f27271b.setOnClickListener(this);
        if (getIntent() != null && (stringExtra = getIntent().getStringExtra("ResetAccountMail")) != null) {
            UserEmailInputView userEmailInputView4 = this.layoutRegisterEmail;
            if (userEmailInputView4 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterEmail");
                userEmailInputView4 = null;
            }
            userEmailInputView4.setEtEmail(stringExtra);
        }
        UserEmailInputView userEmailInputView5 = this.layoutRegisterEmail;
        if (userEmailInputView5 == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
        } else {
            userEmailInputView2 = userEmailInputView5;
        }
        userEmailInputView2.e();
        wb0.a.i(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean lh(KasaForgotPasswordActivity this$0, TextView textView, int i11, KeyEvent keyEvent) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i11 != 6) {
            return false;
        }
        this$0.yh();
        return true;
    }

    private final void mh() {
        Intent intent = new Intent(this, (Class<?>) KasaCheckMailboxActivity.class);
        UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        intent.putExtra("SignUpEmail", userEmailInputView.getEtEmail());
        intent.putExtra("EmailType", 1);
        intent.putExtra("IntoType", 6);
        intent.setFlags(33554432);
        startActivity(intent);
        finish();
    }

    private final void nh() {
        Intent intent = new Intent(this, (Class<?>) KasaCheckMailboxActivity.class);
        UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        intent.putExtra("SignUpEmail", userEmailInputView.getEtEmail());
        intent.putExtra("EmailType", 2);
        intent.setFlags(33554432);
        startActivity(intent);
        finish();
    }

    private final void oh(String str) {
        wb0.a.g(this);
        SignUpCheckViewModel signUpCheckViewModel = this.mSignUpCheckViewModel;
        UserEmailInputView userEmailInputView = null;
        if (signUpCheckViewModel == null) {
            kotlin.jvm.internal.j.y("mSignUpCheckViewModel");
            signUpCheckViewModel = null;
        }
        UserEmailInputView userEmailInputView2 = this.layoutRegisterEmail;
        if (userEmailInputView2 == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
        } else {
            userEmailInputView = userEmailInputView2;
        }
        signUpCheckViewModel.r(userEmailInputView.getEtEmail());
    }

    private final void ph() {
        TSnackbar.x(this, R.string.cloud_account_login_not_reg, -1).G(R.string.register_sign_up, new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaForgotPasswordActivity.qh(this.f45895a, view);
            }
        }).J(getResources().getColor(R.color.common_iot_main_blue)).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(KasaForgotPasswordActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Intent intent = new Intent(this$0, (Class<?>) KasaSignUpActivity.class);
        UserEmailInputView userEmailInputView = this$0.layoutRegisterEmail;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        String etEmail = userEmailInputView.getEtEmail();
        kotlin.jvm.internal.j.g(etEmail, "layoutRegisterEmail.etEmail");
        intent.putExtra("SignUpEmail", StringsKt__StringsKt.F0(etEmail).toString());
        com.tplink.libbaseui.base.core.l.b(KasaLoginActivity.class);
        this$0.startActivity(intent);
        this$0.finish();
    }

    private final void rh() {
        new TPMaterialDialogV2.Builder(this).i(R.string.email_not_activated, R.color.common_iot_dark_black).o(R.string.common_activated, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasalogin.f0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                KasaForgotPasswordActivity.sh(this.f45899a, view);
            }
        }).l(R.string.common_cancel, R.color.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(KasaForgotPasswordActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mh();
    }

    private final void th(Integer eventCode) {
        if (eventCode == null) {
            com.tplink.libbaseui.base.utils.f0.y(this, getString(R.string.common_waiting));
            return;
        }
        if (eventCode.intValue() == 16) {
            RetrieveAccountViewModel retrieveAccountViewModel = this.mRetrieveAccountViewModel;
            UserEmailInputView userEmailInputView = null;
            if (retrieveAccountViewModel == null) {
                kotlin.jvm.internal.j.y("mRetrieveAccountViewModel");
                retrieveAccountViewModel = null;
            }
            UserEmailInputView userEmailInputView2 = this.layoutRegisterEmail;
            if (userEmailInputView2 == null) {
                kotlin.jvm.internal.j.y("layoutRegisterEmail");
            } else {
                userEmailInputView = userEmailInputView2;
            }
            String etEmail = userEmailInputView.getEtEmail();
            kotlin.jvm.internal.j.g(etEmail, "layoutRegisterEmail.etEmail");
            retrieveAccountViewModel.r(StringsKt__StringsKt.F0(etEmail).toString());
            return;
        }
        com.tplink.libbaseui.base.utils.f0.j();
        int iIntValue = eventCode.intValue();
        if (iIntValue == -20200) {
            com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
            return;
        }
        if (iIntValue == 18) {
            ph();
        } else if (iIntValue != 19) {
            com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.account_check_email_common_failed_tip));
        } else {
            rh();
        }
    }

    private final void uh(Integer code) {
        if (code == null) {
            com.tplink.libbaseui.base.utils.f0.y(this, getString(R.string.common_waiting));
            return;
        }
        com.tplink.libbaseui.base.utils.f0.j();
        int iIntValue = code.intValue();
        if (iIntValue == -21002) {
            com.tplink.iot.Utils.e.k(this);
            return;
        }
        if (iIntValue == -20600) {
            ph();
            return;
        }
        if (iIntValue == -20200) {
            com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
        } else if (iIntValue != 0) {
            com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.common_operation_failed));
        } else {
            nh();
        }
    }

    private final void vh() {
        RetrieveAccountViewModel retrieveAccountViewModel = this.mRetrieveAccountViewModel;
        SignUpCheckViewModel signUpCheckViewModel = null;
        if (retrieveAccountViewModel == null) {
            kotlin.jvm.internal.j.y("mRetrieveAccountViewModel");
            retrieveAccountViewModel = null;
        }
        retrieveAccountViewModel.q().observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaForgotPasswordActivity.wh(this.f45885a, (Integer) obj);
            }
        });
        SignUpCheckViewModel signUpCheckViewModel2 = this.mSignUpCheckViewModel;
        if (signUpCheckViewModel2 == null) {
            kotlin.jvm.internal.j.y("mSignUpCheckViewModel");
        } else {
            signUpCheckViewModel = signUpCheckViewModel2;
        }
        signUpCheckViewModel.s().observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaForgotPasswordActivity.xh(this.f45888a, (Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(KasaForgotPasswordActivity this$0, Integer num) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.uh(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(KasaForgotPasswordActivity this$0, Integer num) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.th(num);
    }

    private final void yh() {
        UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
        ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding = null;
        UserEmailInputView userEmailInputView2 = null;
        if (userEmailInputView == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        if (!userEmailInputView.d()) {
            ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding2 = this.mBinding;
            if (activityKasaForgotPasswordBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityKasaForgotPasswordBinding = activityKasaForgotPasswordBinding2;
            }
            activityKasaForgotPasswordBinding.f27271b.setEnabled(false);
            return;
        }
        UserEmailInputView userEmailInputView3 = this.layoutRegisterEmail;
        if (userEmailInputView3 == null) {
            kotlin.jvm.internal.j.y("layoutRegisterEmail");
        } else {
            userEmailInputView2 = userEmailInputView3;
        }
        String etEmail = userEmailInputView2.getEtEmail();
        kotlin.jvm.internal.j.g(etEmail, "layoutRegisterEmail.etEmail");
        oh(etEmail);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.reset_button) {
            yh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_kasa_forgot_password);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ity_kasa_forgot_password)");
        this.mBinding = (ActivityKasaForgotPasswordBinding) contentView;
        this.mRetrieveAccountViewModel = (RetrieveAccountViewModel) new ViewModelProvider(this).get(RetrieveAccountViewModel.class);
        this.mSignUpCheckViewModel = (SignUpCheckViewModel) new ViewModelProvider(this).get(SignUpCheckViewModel.class);
        initView();
        vh();
    }

    /* JADX INFO: compiled from: KasaForgotPasswordActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasalogin/KasaForgotPasswordActivity$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            UserEmailInputView userEmailInputView = KasaForgotPasswordActivity.this.layoutRegisterEmail;
            ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding = null;
            if (userEmailInputView == null) {
                kotlin.jvm.internal.j.y("layoutRegisterEmail");
                userEmailInputView = null;
            }
            userEmailInputView.c();
            ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding2 = KasaForgotPasswordActivity.this.mBinding;
            if (activityKasaForgotPasswordBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityKasaForgotPasswordBinding = activityKasaForgotPasswordBinding2;
            }
            activityKasaForgotPasswordBinding.f27271b.setEnabled(com.tplink.common.i.h(StringsKt__StringsKt.F0(String.valueOf(charSequence)).toString()));
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
