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
import com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView;
import com.tplink.iot.viewmodel.account.AccountChangePasswordViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaChangeUserPasswordActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b(\u0010)J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0019\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$¨\u0006*"}, d2 = {"Lcom/tplink/iot/kasalogin/KasaChangeUserPasswordActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "", "kh", "rh", "mh", "ph", "", "code", "oh", "(Ljava/lang/Integer;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lcom/tplink/iot/viewmodel/account/AccountChangePasswordViewModel;", "a", "Lcom/tplink/iot/viewmodel/account/AccountChangePasswordViewModel;", "mViewModel", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "saveBtn", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserPasswordInputView;", "c", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserPasswordInputView;", "newPasswordInputView", "d", "confirmPasswordInputView", "Landroid/view/View$OnFocusChangeListener;", "e", "Landroid/view/View$OnFocusChangeListener;", "newPasswordFocusChangeListener", "Landroid/text/TextWatcher;", "f", "Landroid/text/TextWatcher;", "newPasswordTextWatcher", "g", "confirmPasswordTextWatcher", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaChangeUserPasswordActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private AccountChangePasswordViewModel mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextView saveBtn;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private UserPasswordInputView newPasswordInputView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private UserPasswordInputView confirmPasswordInputView;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f45795i = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final View.OnFocusChangeListener newPasswordFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.tplink.iot.kasalogin.n
        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z11) {
            KasaChangeUserPasswordActivity.nh(this.f45918a, view, z11);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TextWatcher newPasswordTextWatcher = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final TextWatcher confirmPasswordTextWatcher = new a();

    /* JADX INFO: compiled from: KasaChangeUserPasswordActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasalogin/KasaChangeUserPasswordActivity$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
            KasaChangeUserPasswordActivity.this.rh();
        }
    }

    /* JADX INFO: compiled from: KasaChangeUserPasswordActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasalogin/KasaChangeUserPasswordActivity$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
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
            UserPasswordInputView userPasswordInputView = KasaChangeUserPasswordActivity.this.newPasswordInputView;
            UserPasswordInputView userPasswordInputView2 = null;
            if (userPasswordInputView == null) {
                kotlin.jvm.internal.j.y("newPasswordInputView");
                userPasswordInputView = null;
            }
            userPasswordInputView.d();
            if (s11.length() > 32) {
                UserPasswordInputView userPasswordInputView3 = KasaChangeUserPasswordActivity.this.newPasswordInputView;
                if (userPasswordInputView3 == null) {
                    kotlin.jvm.internal.j.y("newPasswordInputView");
                    userPasswordInputView3 = null;
                }
                String strSubstring = s11.toString().substring(0, 32);
                kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                userPasswordInputView3.setPassword(strSubstring);
                UserPasswordInputView userPasswordInputView4 = KasaChangeUserPasswordActivity.this.newPasswordInputView;
                if (userPasswordInputView4 == null) {
                    kotlin.jvm.internal.j.y("newPasswordInputView");
                    userPasswordInputView4 = null;
                }
                userPasswordInputView4.setError(KasaChangeUserPasswordActivity.this.getString(R.string.tplink_id_secure_password_invalid));
            }
            if (com.tplink.common.i.k(s11.toString())) {
                UserPasswordInputView userPasswordInputView5 = KasaChangeUserPasswordActivity.this.newPasswordInputView;
                if (userPasswordInputView5 == null) {
                    kotlin.jvm.internal.j.y("newPasswordInputView");
                } else {
                    userPasswordInputView2 = userPasswordInputView5;
                }
                userPasswordInputView2.setError(KasaChangeUserPasswordActivity.this.getString(R.string.tplink_id_secure_password_contains_invalid_character));
            }
            KasaChangeUserPasswordActivity.this.rh();
        }
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.save_button);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.save_button)");
        this.saveBtn = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.layout_new_password);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.layout_new_password)");
        this.newPasswordInputView = (UserPasswordInputView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.layout_confirm_password);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.layout_confirm_password)");
        UserPasswordInputView userPasswordInputView = (UserPasswordInputView) viewFindViewById3;
        this.confirmPasswordInputView = userPasswordInputView;
        TextView textView = null;
        if (userPasswordInputView == null) {
            kotlin.jvm.internal.j.y("confirmPasswordInputView");
            userPasswordInputView = null;
        }
        userPasswordInputView.c(this.confirmPasswordTextWatcher);
        UserPasswordInputView userPasswordInputView2 = this.newPasswordInputView;
        if (userPasswordInputView2 == null) {
            kotlin.jvm.internal.j.y("newPasswordInputView");
            userPasswordInputView2 = null;
        }
        userPasswordInputView2.setHint(getString(R.string.text_new_password));
        UserPasswordInputView userPasswordInputView3 = this.confirmPasswordInputView;
        if (userPasswordInputView3 == null) {
            kotlin.jvm.internal.j.y("confirmPasswordInputView");
            userPasswordInputView3 = null;
        }
        userPasswordInputView3.setHint(getString(R.string.tplink_id_secure_password_confirm));
        UserPasswordInputView userPasswordInputView4 = this.newPasswordInputView;
        if (userPasswordInputView4 == null) {
            kotlin.jvm.internal.j.y("newPasswordInputView");
            userPasswordInputView4 = null;
        }
        userPasswordInputView4.setOnFocusChangeListener(this.newPasswordFocusChangeListener);
        UserPasswordInputView userPasswordInputView5 = this.newPasswordInputView;
        if (userPasswordInputView5 == null) {
            kotlin.jvm.internal.j.y("newPasswordInputView");
            userPasswordInputView5 = null;
        }
        userPasswordInputView5.c(this.newPasswordTextWatcher);
        TextView textView2 = this.saveBtn;
        if (textView2 == null) {
            kotlin.jvm.internal.j.y("saveBtn");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaChangeUserPasswordActivity.lh(this.f45916a, view);
            }
        });
    }

    private final boolean kh() {
        UserPasswordInputView userPasswordInputView = this.newPasswordInputView;
        UserPasswordInputView userPasswordInputView2 = null;
        if (userPasswordInputView == null) {
            kotlin.jvm.internal.j.y("newPasswordInputView");
            userPasswordInputView = null;
        }
        userPasswordInputView.d();
        UserPasswordInputView userPasswordInputView3 = this.newPasswordInputView;
        if (userPasswordInputView3 == null) {
            kotlin.jvm.internal.j.y("newPasswordInputView");
            userPasswordInputView3 = null;
        }
        if (com.tplink.common.i.k(userPasswordInputView3.getEtPassword())) {
            UserPasswordInputView userPasswordInputView4 = this.newPasswordInputView;
            if (userPasswordInputView4 == null) {
                kotlin.jvm.internal.j.y("newPasswordInputView");
            } else {
                userPasswordInputView2 = userPasswordInputView4;
            }
            userPasswordInputView2.setError(getString(R.string.tplink_id_secure_password_contains_invalid_character));
            return false;
        }
        UserPasswordInputView userPasswordInputView5 = this.newPasswordInputView;
        if (userPasswordInputView5 == null) {
            kotlin.jvm.internal.j.y("newPasswordInputView");
            userPasswordInputView5 = null;
        }
        if (com.tplink.common.i.l(userPasswordInputView5.getEtPassword())) {
            return true;
        }
        UserPasswordInputView userPasswordInputView6 = this.newPasswordInputView;
        if (userPasswordInputView6 == null) {
            kotlin.jvm.internal.j.y("newPasswordInputView");
        } else {
            userPasswordInputView2 = userPasswordInputView6;
        }
        userPasswordInputView2.setError(getString(R.string.tplink_id_secure_password_invalid));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(KasaChangeUserPasswordActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mh();
    }

    private final void mh() {
        wb0.a.g(this);
        UserPasswordInputView userPasswordInputView = this.newPasswordInputView;
        UserPasswordInputView userPasswordInputView2 = null;
        if (userPasswordInputView == null) {
            kotlin.jvm.internal.j.y("newPasswordInputView");
            userPasswordInputView = null;
        }
        userPasswordInputView.d();
        UserPasswordInputView userPasswordInputView3 = this.confirmPasswordInputView;
        if (userPasswordInputView3 == null) {
            kotlin.jvm.internal.j.y("confirmPasswordInputView");
            userPasswordInputView3 = null;
        }
        userPasswordInputView3.d();
        if (kh()) {
            UserPasswordInputView userPasswordInputView4 = this.newPasswordInputView;
            if (userPasswordInputView4 == null) {
                kotlin.jvm.internal.j.y("newPasswordInputView");
                userPasswordInputView4 = null;
            }
            String etPassword = userPasswordInputView4.getEtPassword();
            UserPasswordInputView userPasswordInputView5 = this.confirmPasswordInputView;
            if (userPasswordInputView5 == null) {
                kotlin.jvm.internal.j.y("confirmPasswordInputView");
                userPasswordInputView5 = null;
            }
            if (!kotlin.jvm.internal.j.c(etPassword, userPasswordInputView5.getEtPassword())) {
                UserPasswordInputView userPasswordInputView6 = this.confirmPasswordInputView;
                if (userPasswordInputView6 == null) {
                    kotlin.jvm.internal.j.y("confirmPasswordInputView");
                } else {
                    userPasswordInputView2 = userPasswordInputView6;
                }
                userPasswordInputView2.setError(getString(R.string.tplink_id_secure_change_password_not_match));
                return;
            }
            com.tplink.libbaseui.base.utils.f0.w(this);
            AccountChangePasswordViewModel accountChangePasswordViewModel = this.mViewModel;
            if (accountChangePasswordViewModel == null) {
                kotlin.jvm.internal.j.y("mViewModel");
                accountChangePasswordViewModel = null;
            }
            UserPasswordInputView userPasswordInputView7 = this.newPasswordInputView;
            if (userPasswordInputView7 == null) {
                kotlin.jvm.internal.j.y("newPasswordInputView");
            } else {
                userPasswordInputView2 = userPasswordInputView7;
            }
            accountChangePasswordViewModel.v(userPasswordInputView2.getEtPassword());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(KasaChangeUserPasswordActivity this$0, View view, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z11) {
            return;
        }
        this$0.kh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oh(Integer code) {
        com.tplink.libbaseui.base.utils.f0.j();
        if (code != null) {
            if (code.intValue() != 0) {
                com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.common_operation_failed));
            } else {
                startActivityForResult(new Intent(this, (Class<?>) KasaAccountPasswordChangedActivity.class), 0);
                finish();
            }
        }
    }

    private final void ph() {
        AccountChangePasswordViewModel accountChangePasswordViewModel = this.mViewModel;
        if (accountChangePasswordViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            accountChangePasswordViewModel = null;
        }
        LiveData<Integer> liveDataU = accountChangePasswordViewModel.u();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaChangeUserPasswordActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                this.this$0.oh(num);
            }
        };
        liveDataU.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaChangeUserPasswordActivity.qh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void rh() {
        /*
            r4 = this;
            android.widget.TextView r0 = r4.saveBtn
            r1 = 0
            if (r0 != 0) goto Lb
            java.lang.String r0 = "saveBtn"
            kotlin.jvm.internal.j.y(r0)
            r0 = r1
        Lb:
            com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView r2 = r4.newPasswordInputView
            java.lang.String r3 = "newPasswordInputView"
            if (r2 != 0) goto L15
            kotlin.jvm.internal.j.y(r3)
            r2 = r1
        L15:
            java.lang.String r2 = r2.getEtPassword()
            boolean r2 = com.tplink.iot.Utils.y0.f(r2)
            if (r2 == 0) goto L42
            com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView r2 = r4.newPasswordInputView
            if (r2 != 0) goto L27
            kotlin.jvm.internal.j.y(r3)
            r2 = r1
        L27:
            java.lang.String r2 = r2.getEtPassword()
            com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView r3 = r4.confirmPasswordInputView
            if (r3 != 0) goto L35
            java.lang.String r3 = "confirmPasswordInputView"
            kotlin.jvm.internal.j.y(r3)
            goto L36
        L35:
            r1 = r3
        L36:
            java.lang.String r1 = r1.getEtPassword()
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L42
            r1 = 1
            goto L43
        L42:
            r1 = 0
        L43:
            r0.setEnabled(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasalogin.KasaChangeUserPasswordActivity.rh():void");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_change_user_password);
        this.mViewModel = (AccountChangePasswordViewModel) new ViewModelProvider(this).get(AccountChangePasswordViewModel.class);
        initView();
        ph();
    }
}
