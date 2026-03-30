package com.tplink.iot.kasalogin;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView;
import com.tplink.iot.viewmodel.account.AccountPasswordVerifyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaCheckUserPasswordActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u001a\u0010\b\u001a\u00020\u00022\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\r\u001a\u00020\u0002H\u0014R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/iot/kasalogin/KasaCheckUserPasswordActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "lh", "Lzy/n;", "Lcom/tplink/cloud/bean/account/result/CheckPasswordV2Result;", "resultTMPDataWrapper", "kh", "jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onPause", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "loginBtn", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserPasswordInputView;", "b", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserPasswordInputView;", "passwordInputView", "Lcom/tplink/iot/viewmodel/account/AccountPasswordVerifyViewModel;", "c", "Lcom/tplink/iot/viewmodel/account/AccountPasswordVerifyViewModel;", "mViewModel", "", "d", "Ljava/lang/String;", "checkingPassword", "Landroid/text/TextWatcher;", "e", "Landroid/text/TextWatcher;", "passwordTextWatcher", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCheckUserPasswordActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TextView loginBtn;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private UserPasswordInputView passwordInputView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private AccountPasswordVerifyViewModel mViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f45822f = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String checkingPassword = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TextWatcher passwordTextWatcher = new a();

    /* JADX INFO: compiled from: KasaCheckUserPasswordActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasalogin/KasaCheckUserPasswordActivity$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            kotlin.jvm.internal.j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(s11, "s");
            TextView textView = KasaCheckUserPasswordActivity.this.loginBtn;
            if (textView == null) {
                kotlin.jvm.internal.j.y("loginBtn");
                textView = null;
            }
            textView.setEnabled(s11.length() > 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(KasaCheckUserPasswordActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        wb0.a.g(this$0);
        UserPasswordInputView userPasswordInputView = this$0.passwordInputView;
        AccountPasswordVerifyViewModel accountPasswordVerifyViewModel = null;
        if (userPasswordInputView == null) {
            kotlin.jvm.internal.j.y("passwordInputView");
            userPasswordInputView = null;
        }
        String etPassword = userPasswordInputView.getEtPassword();
        kotlin.jvm.internal.j.g(etPassword, "passwordInputView.etPassword");
        this$0.checkingPassword = etPassword;
        AccountPasswordVerifyViewModel accountPasswordVerifyViewModel2 = this$0.mViewModel;
        if (accountPasswordVerifyViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            accountPasswordVerifyViewModel = accountPasswordVerifyViewModel2;
        }
        accountPasswordVerifyViewModel.p(this$0.checkingPassword);
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.next_button);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.next_button)");
        TextView textView = (TextView) viewFindViewById;
        this.loginBtn = textView;
        UserPasswordInputView userPasswordInputView = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("loginBtn");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaCheckUserPasswordActivity.ih(this.f45882a, view);
            }
        });
        View viewFindViewById2 = findViewById(R.id.layout_current_password);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.layout_current_password)");
        UserPasswordInputView userPasswordInputView2 = (UserPasswordInputView) viewFindViewById2;
        this.passwordInputView = userPasswordInputView2;
        if (userPasswordInputView2 == null) {
            kotlin.jvm.internal.j.y("passwordInputView");
            userPasswordInputView2 = null;
        }
        userPasswordInputView2.c(this.passwordTextWatcher);
        UserPasswordInputView userPasswordInputView3 = this.passwordInputView;
        if (userPasswordInputView3 == null) {
            kotlin.jvm.internal.j.y("passwordInputView");
        } else {
            userPasswordInputView = userPasswordInputView3;
        }
        userPasswordInputView.f();
        wb0.a.i(this);
    }

    private final void jh() {
        com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.account_check_pwd_invalid_psw));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kh(zy.n<CheckPasswordV2Result> nVar) {
        if (nVar == null) {
            com.tplink.libbaseui.base.utils.f0.w(this);
            return;
        }
        com.tplink.libbaseui.base.utils.f0.j();
        if (nVar.b() != 0) {
            jh();
            return;
        }
        CheckPasswordV2Result checkPasswordV2ResultA = nVar.a();
        if (checkPasswordV2ResultA == null) {
            jh();
            return;
        }
        int iD = r10.a.d(checkPasswordV2ResultA.getErrorCode());
        int lockedMinutes = checkPasswordV2ResultA.getLockedMinutes();
        AccountPasswordVerifyViewModel accountPasswordVerifyViewModel = null;
        if (iD == -20661) {
            AccountPasswordVerifyViewModel accountPasswordVerifyViewModel2 = this.mViewModel;
            if (accountPasswordVerifyViewModel2 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                accountPasswordVerifyViewModel = accountPasswordVerifyViewModel2;
            }
            com.tplink.iot.Utils.e.g(this, lockedMinutes, accountPasswordVerifyViewModel.q());
            return;
        }
        if (iD != -20601) {
            if (iD != 0) {
                jh();
                return;
            }
            uo.p.e();
            startActivityForResult(new Intent(this, (Class<?>) KasaChangeUserPasswordActivity.class), 0);
            finish();
            return;
        }
        int remainAttempts = checkPasswordV2ResultA.getRemainAttempts();
        int failedAttempts = checkPasswordV2ResultA.getFailedAttempts();
        int remainAttempts2 = checkPasswordV2ResultA.getRemainAttempts() + checkPasswordV2ResultA.getFailedAttempts();
        UserPasswordInputView userPasswordInputView = this.passwordInputView;
        if (userPasswordInputView == null) {
            kotlin.jvm.internal.j.y("passwordInputView");
            userPasswordInputView = null;
        }
        userPasswordInputView.setErrorAndFocus(getString(R.string.device_pwd_incorrect));
        if (failedAttempts != remainAttempts2) {
            if (remainAttempts == 1) {
                com.tplink.iot.Utils.e.i(this, remainAttempts, remainAttempts2, lockedMinutes);
            }
        } else {
            AccountPasswordVerifyViewModel accountPasswordVerifyViewModel3 = this.mViewModel;
            if (accountPasswordVerifyViewModel3 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                accountPasswordVerifyViewModel = accountPasswordVerifyViewModel3;
            }
            com.tplink.iot.Utils.e.g(this, lockedMinutes, accountPasswordVerifyViewModel.q());
        }
    }

    private final void lh() {
        AccountPasswordVerifyViewModel accountPasswordVerifyViewModel = this.mViewModel;
        if (accountPasswordVerifyViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            accountPasswordVerifyViewModel = null;
        }
        LiveData<zy.n<CheckPasswordV2Result>> liveDataR = accountPasswordVerifyViewModel.r();
        final yf0.l<zy.n<CheckPasswordV2Result>, pf0.j> lVar = new yf0.l<zy.n<CheckPasswordV2Result>, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaCheckUserPasswordActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CheckPasswordV2Result> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<CheckPasswordV2Result> nVar) {
                this.this$0.kh(nVar);
            }
        };
        liveDataR.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaCheckUserPasswordActivity.mh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_check_user_password);
        this.mViewModel = (AccountPasswordVerifyViewModel) new ViewModelProvider(this).get(AccountPasswordVerifyViewModel.class);
        initView();
        lh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        wb0.a.g(this);
    }
}
