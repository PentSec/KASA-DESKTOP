package com.tplink.iot.kasalogin;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.viewmodel.login.RetrieveAccountViewModel;
import com.tplink.iot.viewmodel.signup.SignUpCheckViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import xk.b;
import zn.d;

/* JADX INFO: compiled from: KasaCheckMailboxActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\bH\u0010IJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0019\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\b\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0002J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\b\u0010\u0011\u001a\u00020\u0002H\u0002J\b\u0010\u0012\u001a\u00020\u0002H\u0002J\b\u0010\u0013\u001a\u00020\u0002H\u0002J\u0012\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010-\u001a\u00020*8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010 R\u0016\u00101\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010 R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u0010,R\u0016\u00109\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u0010,R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010BR\u0014\u0010G\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010B¨\u0006J"}, d2 = {"Lcom/tplink/iot/kasalogin/KasaCheckMailboxActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "Eh", "initView", "Uh", "Dh", "", "eventCode", "Qh", "(Ljava/lang/Integer;)V", "code", "Th", "Mh", "Rh", "Ph", "Gh", "Fh", "Hh", "Lh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lcom/tplink/iot/viewmodel/signup/SignUpCheckViewModel;", "a", "Lcom/tplink/iot/viewmodel/signup/SignUpCheckViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/login/RetrieveAccountViewModel;", "b", "Lcom/tplink/iot/viewmodel/login/RetrieveAccountViewModel;", "retrieveAccountViewModel", "c", "I", "mMailCheckType", "d", "intoType", "", "e", "Z", "isFromForgotPassword", "f", "mIsCheckingAccountStatus", "", "g", "Ljava/lang/String;", "SVG_BACKGROUND", "i", "mResendCount", "k", "mCheckBtnActivatedCount", "Ljava/lang/Runnable;", "o", "Ljava/lang/Runnable;", "timeRunnable", "p", "mSignUpEmail", "q", "mSignUpPassword", "Landroid/widget/TextView;", "r", "Landroid/widget/TextView;", "mResendEmailTv", "s", "mCheckMailButton", "Landroid/view/View$OnClickListener;", "v", "Landroid/view/View$OnClickListener;", "resendEmailOnClickListener", "w", "checkVerifiedOnClickListener", "x", "resetPasswordConfirmOnClickListener", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCheckMailboxActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private SignUpCheckViewModel mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private RetrieveAccountViewModel retrieveAccountViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isFromForgotPassword;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsCheckingAccountStatus;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mResendCount;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mCheckBtnActivatedCount;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Runnable timeRunnable;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String mSignUpEmail;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String mSignUpPassword;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private TextView mResendEmailTv;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private TextView mCheckMailButton;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f45815y = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mMailCheckType = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int intoType = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String SVG_BACKGROUND = "svg/emailverification/email_verification.svg";

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener resendEmailOnClickListener = new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.s
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KasaCheckMailboxActivity.Jh(this.f45928a, view);
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener checkVerifiedOnClickListener = new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.t
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KasaCheckMailboxActivity.Ch(this.f45930a, view);
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener resetPasswordConfirmOnClickListener = new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.u
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KasaCheckMailboxActivity.Kh(this.f45932a, view);
        }
    };

    /* JADX INFO: compiled from: KasaCheckMailboxActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/kasalogin/KasaCheckMailboxActivity$a;", "Ljava/lang/Runnable;", "Lpf0/j;", "run", "<init>", "(Lcom/tplink/iot/kasalogin/KasaCheckMailboxActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = null;
            if (KasaCheckMailboxActivity.this.mCheckBtnActivatedCount > 0) {
                KasaCheckMailboxActivity kasaCheckMailboxActivity = KasaCheckMailboxActivity.this;
                kasaCheckMailboxActivity.mCheckBtnActivatedCount--;
            } else if (KasaCheckMailboxActivity.this.mCheckBtnActivatedCount == 0) {
                TextView textView = KasaCheckMailboxActivity.this.mCheckMailButton;
                if (textView == null) {
                    kotlin.jvm.internal.j.y("mCheckMailButton");
                    textView = null;
                }
                textView.setEnabled(true);
                KasaCheckMailboxActivity kasaCheckMailboxActivity2 = KasaCheckMailboxActivity.this;
                kasaCheckMailboxActivity2.mCheckBtnActivatedCount--;
            }
            KasaCheckMailboxActivity kasaCheckMailboxActivity3 = KasaCheckMailboxActivity.this;
            kasaCheckMailboxActivity3.mResendCount--;
            if (KasaCheckMailboxActivity.this.mResendCount < 1) {
                KasaCheckMailboxActivity.this.Dh();
                return;
            }
            TextView textView2 = KasaCheckMailboxActivity.this.mResendEmailTv;
            if (textView2 == null) {
                kotlin.jvm.internal.j.y("mResendEmailTv");
                textView2 = null;
            }
            KasaCheckMailboxActivity kasaCheckMailboxActivity4 = KasaCheckMailboxActivity.this;
            textView2.setText(kasaCheckMailboxActivity4.getString(R.string.tplink_id_secure_resend_email_with_time, Integer.valueOf(kasaCheckMailboxActivity4.mResendCount)));
            com.tplink.libbaseui.base.core.r rVar = ((BaseActivity) KasaCheckMailboxActivity.this).mHandler;
            Runnable runnable2 = KasaCheckMailboxActivity.this.timeRunnable;
            if (runnable2 == null) {
                kotlin.jvm.internal.j.y("timeRunnable");
            } else {
                runnable = runnable2;
            }
            rVar.postDelayed(runnable, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(KasaCheckMailboxActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.w(this$0);
        String str = this$0.mSignUpEmail;
        String str2 = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
            str = null;
        }
        uo.p.x(ac0.a.h(str));
        SignUpCheckViewModel signUpCheckViewModel = this$0.mViewModel;
        if (signUpCheckViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            signUpCheckViewModel = null;
        }
        String str3 = this$0.mSignUpEmail;
        if (str3 == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
        } else {
            str2 = str3;
        }
        signUpCheckViewModel.r(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dh() {
        TextView textView = this.mResendEmailTv;
        Runnable runnable = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("mResendEmailTv");
            textView = null;
        }
        textView.setEnabled(true);
        TextView textView2 = this.mResendEmailTv;
        if (textView2 == null) {
            kotlin.jvm.internal.j.y("mResendEmailTv");
            textView2 = null;
        }
        textView2.setAlpha(1.0f);
        TextView textView3 = this.mResendEmailTv;
        if (textView3 == null) {
            kotlin.jvm.internal.j.y("mResendEmailTv");
            textView3 = null;
        }
        textView3.setText(getString(R.string.cloud_verification_resend_email));
        com.tplink.libbaseui.base.core.r rVar = this.mHandler;
        Runnable runnable2 = this.timeRunnable;
        if (runnable2 == null) {
            kotlin.jvm.internal.j.y("timeRunnable");
        } else {
            runnable = runnable2;
        }
        rVar.removeCallbacks(runnable);
    }

    private final void Eh() {
        if (getIntent() == null) {
            return;
        }
        String stringExtra = getIntent().getStringExtra("SignUpEmail");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mSignUpEmail = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("SignUpPassword");
        this.mSignUpPassword = stringExtra2 != null ? stringExtra2 : "";
        this.mMailCheckType = getIntent().getIntExtra("EmailType", 1);
        int intExtra = getIntent().getIntExtra("IntoType", 4);
        this.intoType = intExtra;
        this.isFromForgotPassword = intExtra == 6;
        if (intExtra == 5 || intExtra == 6) {
            String str = this.mSignUpEmail;
            String str2 = null;
            if (str == null) {
                kotlin.jvm.internal.j.y("mSignUpEmail");
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            SignUpCheckViewModel signUpCheckViewModel = this.mViewModel;
            if (signUpCheckViewModel == null) {
                kotlin.jvm.internal.j.y("mViewModel");
                signUpCheckViewModel = null;
            }
            String str3 = this.mSignUpEmail;
            if (str3 == null) {
                kotlin.jvm.internal.j.y("mSignUpEmail");
            } else {
                str2 = str3;
            }
            signUpCheckViewModel.w(str2);
        }
    }

    private final void Fh() {
        Intent intent = new Intent(this, (Class<?>) KasaLoginActivity.class);
        String str = this.mSignUpEmail;
        if (str == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
            str = null;
        }
        intent.putExtra("SignUpEmail", str);
        intent.putExtra("SignUpPassword", "");
        startActivity(intent);
        finish();
    }

    private final void Gh() {
        Intent intent = new Intent(this, (Class<?>) KasaSettingLocationActivity.class);
        String str = this.mSignUpEmail;
        if (str == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
            str = null;
        }
        intent.putExtra("SignUpEmail", str);
        startActivity(intent);
        finish();
    }

    private final void Hh() {
        zn.d dVarC = new d.b().e("Roboto/Roboto-Medium.ttf").c();
        Object[] objArr = new Object[1];
        String str = this.mSignUpEmail;
        String str2 = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
            str = null;
        }
        objArr[0] = str;
        String string = getString(R.string.tplink_id_secure_forgot_password_verify, objArr);
        String[] strArr = new String[1];
        String str3 = this.mSignUpEmail;
        if (str3 == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
        } else {
            str2 = str3;
        }
        strArr[0] = str2;
        new xk.a(findViewById(R.id.content)).d(new b.C0802b().f0(getString(R.string.cloud_onboarding_verify_account_title)).S(2131232495).W(this.SVG_BACKGROUND).e0(zn.c.e(this, dVarC, string, strArr)).V(getString(R.string.cloud_verification_resend_email)).b0(getString(R.string.tplink_id_secure_already_reset)).T(this.resendEmailOnClickListener).Z(this.resetPasswordConfirmOnClickListener).E());
        Lh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(KasaCheckMailboxActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(KasaCheckMailboxActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.w(this$0);
        int i11 = this$0.mMailCheckType;
        String str = null;
        if (1 != i11) {
            if (2 == i11) {
                SignUpCheckViewModel signUpCheckViewModel = this$0.mViewModel;
                if (signUpCheckViewModel == null) {
                    kotlin.jvm.internal.j.y("mViewModel");
                    signUpCheckViewModel = null;
                }
                String str2 = this$0.mSignUpEmail;
                if (str2 == null) {
                    kotlin.jvm.internal.j.y("mSignUpEmail");
                } else {
                    str = str2;
                }
                signUpCheckViewModel.y(str);
                return;
            }
            return;
        }
        String str3 = this$0.mSignUpEmail;
        if (str3 == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
            str3 = null;
        }
        uo.p.p(ac0.a.h(str3));
        SignUpCheckViewModel signUpCheckViewModel2 = this$0.mViewModel;
        if (signUpCheckViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            signUpCheckViewModel2 = null;
        }
        String str4 = this$0.mSignUpEmail;
        if (str4 == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
        } else {
            str = str4;
        }
        signUpCheckViewModel2.w(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(KasaCheckMailboxActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Intent intent = new Intent();
        String str = this$0.mSignUpEmail;
        if (str == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
            str = null;
        }
        intent.putExtra("ResetAccountMail", str);
        this$0.setResult(-1, intent);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lh() {
        this.mResendCount = 59;
        this.mCheckBtnActivatedCount = 9;
        TextView textView = this.mResendEmailTv;
        Runnable runnable = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("mResendEmailTv");
            textView = null;
        }
        textView.setText(getString(R.string.tplink_id_secure_resend_email_with_time, Integer.valueOf(this.mResendCount)));
        TextView textView2 = this.mResendEmailTv;
        if (textView2 == null) {
            kotlin.jvm.internal.j.y("mResendEmailTv");
            textView2 = null;
        }
        textView2.setEnabled(false);
        com.tplink.libbaseui.base.core.r rVar = this.mHandler;
        Runnable runnable2 = this.timeRunnable;
        if (runnable2 == null) {
            kotlin.jvm.internal.j.y("timeRunnable");
        } else {
            runnable = runnable2;
        }
        rVar.postDelayed(runnable, 1000L);
    }

    private final void Mh() {
        new TPMaterialDialogV2.Builder(this).setView(R.layout.layout_dialog_image_and_message).x(new TPMaterialDialogV2.c() { // from class: com.tplink.iot.kasalogin.x
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.c
            public final void a(TPMaterialDialogV2 tPMaterialDialogV2, View view) {
                KasaCheckMailboxActivity.Nh(tPMaterialDialogV2, view);
            }
        }).o(R.string.common_register, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasalogin.y
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                KasaCheckMailboxActivity.Oh(this.f45943a, view);
            }
        }).g(8, 8).l(R.string.common_cancel, R.color.common_iot_light_black, null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(TPMaterialDialogV2 tPMaterialDialogV2, View view) {
        TextView textView = (TextView) view.findViewById(R.id.dialog_message_tv);
        textView.setText(R.string.account_not_exist_tip);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.mipmap.ill_email_empty, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(KasaCheckMailboxActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Intent intent = new Intent(this$0, (Class<?>) KasaSignUpActivity.class);
        String str = this$0.mSignUpEmail;
        if (str == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
            str = null;
        }
        intent.putExtra("SignUpEmail", str);
        this$0.startActivity(intent);
        this$0.finish();
    }

    private final void Ph() {
        new TPMaterialDialogV2.Builder(this).i(R.string.activate_email_remind, R.color.common_iot_dark_black).o(R.string.common_ok, R.color.common_iot_main_blue, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Qh(Integer eventCode) {
        if (eventCode == null) {
            this.mIsCheckingAccountStatus = true;
            return;
        }
        this.mIsCheckingAccountStatus = false;
        int iIntValue = eventCode.intValue();
        if (iIntValue != 16 && iIntValue != 17) {
            if (iIntValue != 19) {
                com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.account_check_email_common_failed_tip));
                return;
            } else {
                com.tplink.libbaseui.base.utils.f0.j();
                Ph();
                return;
            }
        }
        String str = null;
        if (this.intoType != 6) {
            Gh();
            com.tplink.libbaseui.base.core.l.b(KasaSignUpActivity.class);
            String str2 = this.mSignUpEmail;
            if (str2 == null) {
                kotlin.jvm.internal.j.y("mSignUpEmail");
            } else {
                str = str2;
            }
            uo.p.w(str);
            return;
        }
        RetrieveAccountViewModel retrieveAccountViewModel = this.retrieveAccountViewModel;
        if (retrieveAccountViewModel == null) {
            kotlin.jvm.internal.j.y("retrieveAccountViewModel");
            retrieveAccountViewModel = null;
        }
        String str3 = this.mSignUpEmail;
        if (str3 == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
        } else {
            str = str3;
        }
        retrieveAccountViewModel.r(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Rh() {
        if (this.mIsCheckingAccountStatus) {
            return;
        }
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).i(R.string.signup_use_email_already_reg, R.color.common_tplink_light_gray).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_login, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasalogin.w
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                KasaCheckMailboxActivity.Sh(this.f45940a, view);
            }
        }).g(8, 8).create();
        kotlin.jvm.internal.j.g(tPMaterialDialogV2Create, "builder.setMessage(R.str…GONE, View.GONE).create()");
        tPMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(KasaCheckMailboxActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Fh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Th(Integer code) {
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
            Mh();
            return;
        }
        if (iIntValue == -20200) {
            com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
        } else if (iIntValue != 0) {
            com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.common_operation_failed));
        } else {
            Hh();
        }
    }

    private final void Uh() {
        SignUpCheckViewModel signUpCheckViewModel = this.mViewModel;
        SignUpCheckViewModel signUpCheckViewModel2 = null;
        if (signUpCheckViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            signUpCheckViewModel = null;
        }
        LiveData<Integer> liveDataT = signUpCheckViewModel.t();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaCheckMailboxActivity$subscribeViewModel$1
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
                if (num != null) {
                    com.tplink.libbaseui.base.utils.f0.j();
                    int iIntValue = num.intValue();
                    if (iIntValue == -21002) {
                        com.tplink.iot.Utils.e.k(this.this$0);
                        return;
                    }
                    if (iIntValue == -20623) {
                        this.this$0.Rh();
                        this.this$0.Dh();
                    } else if (iIntValue != 0) {
                        KasaCheckMailboxActivity kasaCheckMailboxActivity = this.this$0;
                        com.tplink.libbaseui.base.utils.f0.C(kasaCheckMailboxActivity, kasaCheckMailboxActivity.getString(R.string.common_operation_failed));
                        this.this$0.Dh();
                    } else {
                        this.this$0.Lh();
                        KasaCheckMailboxActivity kasaCheckMailboxActivity2 = this.this$0;
                        com.tplink.libbaseui.base.utils.f0.Q(kasaCheckMailboxActivity2, kasaCheckMailboxActivity2.getString(R.string.account_email_resend_success_tip), null);
                    }
                }
            }
        };
        liveDataT.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaCheckMailboxActivity.Vh(lVar, obj);
            }
        });
        RetrieveAccountViewModel retrieveAccountViewModel = this.retrieveAccountViewModel;
        if (retrieveAccountViewModel == null) {
            kotlin.jvm.internal.j.y("retrieveAccountViewModel");
            retrieveAccountViewModel = null;
        }
        LiveData<Integer> liveDataQ = retrieveAccountViewModel.q();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaCheckMailboxActivity$subscribeViewModel$2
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
                this.this$0.Th(num);
            }
        };
        liveDataQ.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaCheckMailboxActivity.Wh(lVar2, obj);
            }
        });
        SignUpCheckViewModel signUpCheckViewModel3 = this.mViewModel;
        if (signUpCheckViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            signUpCheckViewModel2 = signUpCheckViewModel3;
        }
        LiveData<Integer> liveDataS = signUpCheckViewModel2.s();
        final yf0.l<Integer, pf0.j> lVar3 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasalogin.KasaCheckMailboxActivity$subscribeViewModel$3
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
                this.this$0.Qh(num);
                String str = this.this$0.mSignUpEmail;
                if (str == null) {
                    kotlin.jvm.internal.j.y("mSignUpEmail");
                    str = null;
                }
                uo.p.v(str, num);
            }
        };
        liveDataS.observe(this, new Observer() { // from class: com.tplink.iot.kasalogin.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaCheckMailboxActivity.Xh(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initView() {
        xk.a aVar = new xk.a(findViewById(R.id.content));
        boolean z11 = this.mMailCheckType == 2;
        zn.d dVarC = new d.b().e("Roboto/Roboto-Medium.ttf").c();
        int i11 = z11 ? R.string.tplink_id_secure_forgot_password_verify : R.string.cloud_onboarding_verify_account_detail;
        Object[] objArr = new Object[1];
        String str = this.mSignUpEmail;
        String str2 = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
            str = null;
        }
        objArr[0] = str;
        String string = getString(i11, objArr);
        String[] strArr = new String[1];
        String str3 = this.mSignUpEmail;
        if (str3 == null) {
            kotlin.jvm.internal.j.y("mSignUpEmail");
        } else {
            str2 = str3;
        }
        strArr[0] = str2;
        aVar.d(new b.C0802b().f0(getString(z11 ? R.string.cloud_onboarding_verify_account_title : R.string.tplink_id_secure_reset_password_title)).S(2131232495).W(this.SVG_BACKGROUND).e0(zn.c.e(this, dVarC, string, strArr)).V(getString(R.string.cloud_verification_resend_email)).b0(getString(z11 ? R.string.tplink_id_secure_already_reset : R.string.text_already_verified)).R(new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaCheckMailboxActivity.Ih(this.f45934a, view);
            }
        }).T(this.resendEmailOnClickListener).Z(z11 ? this.resetPasswordConfirmOnClickListener : this.checkVerifiedOnClickListener).E());
        View viewFindViewById = findViewById(R.id.button_primary);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.button_primary)");
        this.mResendEmailTv = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.button_secondary);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.button_secondary)");
        this.mCheckMailButton = (TextView) viewFindViewById2;
        Lh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.fragment_common_page_with_svg_dual_buttons_template);
        this.mViewModel = (SignUpCheckViewModel) new ViewModelProvider(this).get(SignUpCheckViewModel.class);
        this.retrieveAccountViewModel = (RetrieveAccountViewModel) new ViewModelProvider(this).get(RetrieveAccountViewModel.class);
        this.timeRunnable = new a();
        Eh();
        initView();
        Uh();
    }
}
