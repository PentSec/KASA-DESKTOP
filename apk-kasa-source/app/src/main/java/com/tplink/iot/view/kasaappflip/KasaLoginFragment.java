package com.tplink.iot.view.kasaappflip;

import android.os.Bundle;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.hellotp.features.accountmanagement.ui.UserEmailInputView;
import com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView;
import com.tplink.iot.Utils.e;
import com.tplink.iot.databinding.ActivityKasaLoginBinding;
import com.tplink.iot.mfa.login.view.CodeMethod;
import com.tplink.iot.mfa.login.view.RequestTooMuchCodDialog;
import com.tplink.iot.view.authflip.BaseAppFlipFragment;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.kasaappflip.KasaLoginFragment;
import com.tplink.iot.viewmodel.authflip.AppFlipAuthViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplinkra.iot.ErrorConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import rh.a;
import uo.p;
import x7.i;
import zy.n;

/* JADX INFO: compiled from: KasaLoginFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001BB\u0007¢\u0006\u0004\b@\u0010AJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\b\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u001c\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0016R\u0014\u0010\u001f\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00107\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006C"}, d2 = {"Lcom/tplink/iot/view/kasaappflip/KasaLoginFragment;", "Lcom/tplink/iot/view/authflip/BaseAppFlipFragment;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "kd", "Lzy/n;", "Lcom/tplink/cloud/bean/account/result/LoginV2Result;", "tmpDataWrapper", "Zc", "rd", "td", "initView", "gd", "jd", "yd", "", "getLayoutId", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "v", "onClick", "d", "I", "REQUEST_RETRIEVE_ACCOUNT", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserEmailInputView;", "e", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserEmailInputView;", "layoutRegisterEmail", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserPasswordInputView;", "f", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserPasswordInputView;", "layoutRegisterPassword", "Lcom/tplink/iot/databinding/ActivityKasaLoginBinding;", "g", "Lcom/tplink/iot/databinding/ActivityKasaLoginBinding;", "mBinding", "", "i", "Ljava/lang/String;", "mfaProcessId", "k", "mfaEmail", "Landroid/text/TextWatcher;", "o", "Landroid/text/TextWatcher;", "emailTextWatcher", "p", "passwordTextWatcher", "Landroid/widget/TextView$OnEditorActionListener;", "q", "Landroid/widget/TextView$OnEditorActionListener;", "loginFragmentOnEditorActionListener", "Lrh/a$g;", "r", "Lrh/a$g;", "userConsentDataSyncListener", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaLoginFragment extends BaseAppFlipFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private UserEmailInputView layoutRegisterEmail;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private UserPasswordInputView layoutRegisterPassword;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ActivityKasaLoginBinding mBinding;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f55310s = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int REQUEST_RETRIEVE_ACCOUNT = 100;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mfaProcessId = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mfaEmail = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final TextWatcher emailTextWatcher = new b();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final TextWatcher passwordTextWatcher = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final TextView.OnEditorActionListener loginFragmentOnEditorActionListener = new TextView.OnEditorActionListener() { // from class: xw.i
        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            return KasaLoginFragment.cd(this.f92944a, textView, i11, keyEvent);
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final a.g userConsentDataSyncListener = new d();

    /* JADX INFO: compiled from: KasaLoginFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/kasaappflip/KasaLoginFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "before", "count", "Lpf0/j;", "onTextChanged", "after", "beforeTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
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
                com.tplink.iot.view.kasaappflip.KasaLoginFragment r0 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.this
                com.tplink.hellotp.features.accountmanagement.ui.UserEmailInputView r0 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.Vc(r0)
                r1 = 0
                if (r0 != 0) goto L14
                java.lang.String r0 = "layoutRegisterEmail"
                kotlin.jvm.internal.j.y(r0)
                r0 = r1
            L14:
                r0.c()
                com.tplink.iot.view.kasaappflip.KasaLoginFragment r0 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.this
                com.tplink.iot.databinding.ActivityKasaLoginBinding r0 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.Yc(r0)
                if (r0 != 0) goto L25
                java.lang.String r0 = "mBinding"
                kotlin.jvm.internal.j.y(r0)
                r0 = r1
            L25:
                com.tplink.hellotp.ui.TextViewPlus r0 = r0.f27420c
                java.lang.CharSequence r3 = kotlin.text.l.F0(r3)
                boolean r3 = android.text.TextUtils.isEmpty(r3)
                if (r3 != 0) goto L4c
                com.tplink.iot.view.kasaappflip.KasaLoginFragment r3 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.this
                com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView r3 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.Wc(r3)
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
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.kasaappflip.KasaLoginFragment.b.afterTextChanged(android.text.Editable):void");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
            j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
            j.h(s11, "s");
        }
    }

    /* JADX INFO: compiled from: KasaLoginFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/kasaappflip/KasaLoginFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "before", "count", "Lpf0/j;", "onTextChanged", "after", "beforeTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {
        c() {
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
                com.tplink.iot.view.kasaappflip.KasaLoginFragment r0 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.this
                com.tplink.hellotp.features.accountmanagement.ui.UserPasswordInputView r0 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.Wc(r0)
                r1 = 0
                if (r0 != 0) goto L14
                java.lang.String r0 = "layoutRegisterPassword"
                kotlin.jvm.internal.j.y(r0)
                r0 = r1
            L14:
                r0.d()
                com.tplink.iot.view.kasaappflip.KasaLoginFragment r0 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.this
                com.tplink.iot.databinding.ActivityKasaLoginBinding r0 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.Yc(r0)
                if (r0 != 0) goto L25
                java.lang.String r0 = "mBinding"
                kotlin.jvm.internal.j.y(r0)
                r0 = r1
            L25:
                com.tplink.hellotp.ui.TextViewPlus r0 = r0.f27420c
                boolean r3 = android.text.TextUtils.isEmpty(r3)
                if (r3 != 0) goto L48
                com.tplink.iot.view.kasaappflip.KasaLoginFragment r3 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.this
                com.tplink.hellotp.features.accountmanagement.ui.UserEmailInputView r3 = com.tplink.iot.view.kasaappflip.KasaLoginFragment.Vc(r3)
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
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.kasaappflip.KasaLoginFragment.c.afterTextChanged(android.text.Editable):void");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
            j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
            j.h(s11, "s");
        }
    }

    private final void Zc(n<LoginV2Result> nVar) {
        if (nVar.b() != 0 || nVar.a() == null) {
            f0.C(getActivity(), getString(R.string.account_login_common_failed_tip));
        }
        LoginV2Result loginV2ResultA = nVar.a();
        j.e(loginV2ResultA);
        int iD = r10.a.d(loginV2ResultA.getErrorCode());
        int lockedMinutes = loginV2ResultA.getLockedMinutes();
        UserPasswordInputView userPasswordInputView = null;
        UserEmailInputView userEmailInputView = null;
        UserPasswordInputView userPasswordInputView2 = null;
        UserPasswordInputView userPasswordInputView3 = null;
        UserEmailInputView userEmailInputView2 = null;
        UserPasswordInputView userPasswordInputView4 = null;
        if (iD == -20677) {
            String mfaProcessId = loginV2ResultA.getMfaProcessId();
            AppFlipAuthViewModel appFlipAuthViewModel = this.f49361c;
            UserEmailInputView userEmailInputView3 = this.layoutRegisterEmail;
            if (userEmailInputView3 == null) {
                j.y("layoutRegisterEmail");
                userEmailInputView3 = null;
            }
            appFlipAuthViewModel.w0(userEmailInputView3.getEtEmail());
            AppFlipAuthViewModel appFlipAuthViewModel2 = this.f49361c;
            UserPasswordInputView userPasswordInputView5 = this.layoutRegisterPassword;
            if (userPasswordInputView5 == null) {
                j.y("layoutRegisterPassword");
                userPasswordInputView5 = null;
            }
            appFlipAuthViewModel2.x0(userPasswordInputView5.getEtPassword());
            this.f49361c.u0(mfaProcessId);
            this.f49361c.t0(loginV2ResultA.getMfaEmail());
            AppFlipAuthViewModel appFlipAuthViewModel3 = this.f49361c;
            UserEmailInputView userEmailInputView4 = this.layoutRegisterEmail;
            if (userEmailInputView4 == null) {
                j.y("layoutRegisterEmail");
                userEmailInputView4 = null;
            }
            String etEmail = userEmailInputView4.getEtEmail();
            UserPasswordInputView userPasswordInputView6 = this.layoutRegisterPassword;
            if (userPasswordInputView6 == null) {
                j.y("layoutRegisterPassword");
            } else {
                userPasswordInputView = userPasswordInputView6;
            }
            appFlipAuthViewModel3.c0(etEmail, userPasswordInputView.getEtPassword());
            return;
        }
        if (iD == -20212) {
            AppFlipAuthViewModel appFlipAuthViewModel4 = this.f49361c;
            UserEmailInputView userEmailInputView5 = this.layoutRegisterEmail;
            if (userEmailInputView5 == null) {
                j.y("layoutRegisterEmail");
                userEmailInputView5 = null;
            }
            String etEmail2 = userEmailInputView5.getEtEmail();
            UserPasswordInputView userPasswordInputView7 = this.layoutRegisterPassword;
            if (userPasswordInputView7 == null) {
                j.y("layoutRegisterPassword");
            } else {
                userPasswordInputView4 = userPasswordInputView7;
            }
            appFlipAuthViewModel4.n0(etEmail2, userPasswordInputView4.getEtPassword());
            return;
        }
        f0.j();
        if (iD == -23003) {
            e.m(getActivity());
            return;
        }
        if (iD == -20661) {
            FragmentActivity activity = getActivity();
            UserEmailInputView userEmailInputView6 = this.layoutRegisterEmail;
            if (userEmailInputView6 == null) {
                j.y("layoutRegisterEmail");
            } else {
                userEmailInputView2 = userEmailInputView6;
            }
            e.g(activity, lockedMinutes, userEmailInputView2.getEtEmail());
            return;
        }
        if (iD == -20615 || iD == -20200) {
            UserPasswordInputView userPasswordInputView8 = this.layoutRegisterPassword;
            if (userPasswordInputView8 == null) {
                j.y("layoutRegisterPassword");
            } else {
                userPasswordInputView3 = userPasswordInputView8;
            }
            userPasswordInputView3.setErrorAndFocus(getString(R.string.error_incorrect_email_or_password));
            return;
        }
        if (iD == 0) {
            if (this.f49360b != null) {
                jd();
                this.f49360b.Od("KasaAuthFragment", null);
                return;
            }
            return;
        }
        switch (iD) {
            case ErrorConstants.APP_ACCOUNT_INACTIVE /* -20602 */:
                td();
                break;
            case ErrorConstants.APP_CREDENTIAL_MISMATCH /* -20601 */:
                int failedAttempts = loginV2ResultA.getFailedAttempts();
                int remainAttempts = loginV2ResultA.getRemainAttempts();
                int remainAttempts2 = loginV2ResultA.getRemainAttempts() + loginV2ResultA.getFailedAttempts();
                if (failedAttempts == remainAttempts2) {
                    FragmentActivity activity2 = getActivity();
                    UserEmailInputView userEmailInputView7 = this.layoutRegisterEmail;
                    if (userEmailInputView7 == null) {
                        j.y("layoutRegisterEmail");
                    } else {
                        userEmailInputView = userEmailInputView7;
                    }
                    e.g(activity2, lockedMinutes, userEmailInputView.getEtEmail());
                } else if (remainAttempts != 1) {
                    UserPasswordInputView userPasswordInputView9 = this.layoutRegisterPassword;
                    if (userPasswordInputView9 == null) {
                        j.y("layoutRegisterPassword");
                    } else {
                        userPasswordInputView2 = userPasswordInputView9;
                    }
                    userPasswordInputView2.setErrorAndFocus(getString(R.string.error_incorrect_email_or_password));
                } else {
                    e.i(getActivity(), remainAttempts, remainAttempts2, lockedMinutes);
                }
                break;
            case -20600:
                rd();
                break;
            default:
                f0.C(getActivity(), getString(R.string.account_login_common_failed_tip));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean cd(KasaLoginFragment this$0, TextView textView, int i11, KeyEvent keyEvent) {
        j.h(this$0, "this$0");
        if (i11 != 6) {
            return false;
        }
        wb0.a.g(this$0.getActivity());
        this$0.gd();
        return true;
    }

    private final void gd() {
        UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
        ActivityKasaLoginBinding activityKasaLoginBinding = null;
        if (userEmailInputView == null) {
            j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        String etEmail = userEmailInputView.getEtEmail();
        j.g(etEmail, "layoutRegisterEmail.etEmail");
        UserPasswordInputView userPasswordInputView = this.layoutRegisterPassword;
        if (userPasswordInputView == null) {
            j.y("layoutRegisterPassword");
            userPasswordInputView = null;
        }
        String etPassword = userPasswordInputView.getEtPassword();
        j.g(etPassword, "layoutRegisterPassword.etPassword");
        UserEmailInputView userEmailInputView2 = this.layoutRegisterEmail;
        if (userEmailInputView2 == null) {
            j.y("layoutRegisterEmail");
            userEmailInputView2 = null;
        }
        if (!userEmailInputView2.d()) {
            UserPasswordInputView userPasswordInputView2 = this.layoutRegisterPassword;
            if (userPasswordInputView2 == null) {
                j.y("layoutRegisterPassword");
                userPasswordInputView2 = null;
            }
            userPasswordInputView2.e();
            ActivityKasaLoginBinding activityKasaLoginBinding2 = this.mBinding;
            if (activityKasaLoginBinding2 == null) {
                j.y("mBinding");
            } else {
                activityKasaLoginBinding = activityKasaLoginBinding2;
            }
            activityKasaLoginBinding.f27420c.setEnabled(false);
            return;
        }
        UserPasswordInputView userPasswordInputView3 = this.layoutRegisterPassword;
        if (userPasswordInputView3 == null) {
            j.y("layoutRegisterPassword");
            userPasswordInputView3 = null;
        }
        if (userPasswordInputView3.e()) {
            this.f49361c.n0(etEmail, etPassword);
            return;
        }
        ActivityKasaLoginBinding activityKasaLoginBinding3 = this.mBinding;
        if (activityKasaLoginBinding3 == null) {
            j.y("mBinding");
        } else {
            activityKasaLoginBinding = activityKasaLoginBinding3;
        }
        activityKasaLoginBinding.f27420c.setEnabled(false);
    }

    private final void initView() {
        View viewFindViewById = this.f49359a.findViewById(R.id.layout_register_email);
        j.g(viewFindViewById, "rootView.findViewById(R.id.layout_register_email)");
        this.layoutRegisterEmail = (UserEmailInputView) viewFindViewById;
        View viewFindViewById2 = this.f49359a.findViewById(R.id.layout_register_password);
        j.g(viewFindViewById2, "rootView.findViewById(R.…layout_register_password)");
        this.layoutRegisterPassword = (UserPasswordInputView) viewFindViewById2;
        UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
        ActivityKasaLoginBinding activityKasaLoginBinding = null;
        if (userEmailInputView == null) {
            j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        userEmailInputView.a(this.emailTextWatcher);
        UserEmailInputView userEmailInputView2 = this.layoutRegisterEmail;
        if (userEmailInputView2 == null) {
            j.y("layoutRegisterEmail");
            userEmailInputView2 = null;
        }
        userEmailInputView2.setEtEmail(this.f49361c.Y());
        UserPasswordInputView userPasswordInputView = this.layoutRegisterPassword;
        if (userPasswordInputView == null) {
            j.y("layoutRegisterPassword");
            userPasswordInputView = null;
        }
        userPasswordInputView.c(this.passwordTextWatcher);
        UserPasswordInputView userPasswordInputView2 = this.layoutRegisterPassword;
        if (userPasswordInputView2 == null) {
            j.y("layoutRegisterPassword");
            userPasswordInputView2 = null;
        }
        userPasswordInputView2.setIMEAction(6);
        UserPasswordInputView userPasswordInputView3 = this.layoutRegisterPassword;
        if (userPasswordInputView3 == null) {
            j.y("layoutRegisterPassword");
            userPasswordInputView3 = null;
        }
        userPasswordInputView3.setEditorActionListener(this.loginFragmentOnEditorActionListener);
        ActivityKasaLoginBinding activityKasaLoginBinding2 = this.mBinding;
        if (activityKasaLoginBinding2 == null) {
            j.y("mBinding");
            activityKasaLoginBinding2 = null;
        }
        activityKasaLoginBinding2.f27420c.setEnabled(false);
        ActivityKasaLoginBinding activityKasaLoginBinding3 = this.mBinding;
        if (activityKasaLoginBinding3 == null) {
            j.y("mBinding");
            activityKasaLoginBinding3 = null;
        }
        activityKasaLoginBinding3.f27420c.setOnClickListener(this);
        ActivityKasaLoginBinding activityKasaLoginBinding4 = this.mBinding;
        if (activityKasaLoginBinding4 == null) {
            j.y("mBinding");
        } else {
            activityKasaLoginBinding = activityKasaLoginBinding4;
        }
        activityKasaLoginBinding.f27422e.setOnClickListener(this);
        ((EditText) this.f49359a.findViewById(R.id.et_email)).requestFocus();
        wb0.a.i(getActivity());
    }

    private final void jd() {
        i.u().f().d();
        yd();
    }

    private final void kd() {
        this.f49361c.T().observe(this, new Observer() { // from class: xw.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaLoginFragment.pd(this.f92942a, (p20.a) obj);
            }
        });
        this.f49361c.a0().observe(this, new Observer() { // from class: xw.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaLoginFragment.qd(this.f92943a, (p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(KasaLoginFragment this$0, p20.a aVar) {
        j.h(this$0, "this$0");
        j.e(aVar);
        n<LoginV2Result> nVar = (n) aVar.a();
        if (nVar == null) {
            return;
        }
        this$0.Zc(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(KasaLoginFragment this$0, p20.a aVar) {
        j.h(this$0, "this$0");
        Integer num = (Integer) aVar.a();
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 5) {
            this$0.f49361c.d0();
            return;
        }
        if (iIntValue == 6) {
            RequestTooMuchCodDialog.Companion companion = RequestTooMuchCodDialog.INSTANCE;
            FragmentManager parentFragmentManager = this$0.getParentFragmentManager();
            j.g(parentFragmentManager, "parentFragmentManager");
            companion.a(parentFragmentManager);
            f0.j();
            return;
        }
        f0.j();
        if (iIntValue == 1) {
            this$0.f49361c.r0(CodeMethod.PUSH);
            this$0.f49361c.s0(true);
        } else if (iIntValue == 2) {
            this$0.f49361c.r0(CodeMethod.PUSH);
            this$0.f49361c.s0(false);
        } else if (iIntValue == 3) {
            this$0.f49361c.r0(CodeMethod.EMAIL);
            this$0.f49361c.s0(true);
        } else if (iIntValue == 4) {
            this$0.f49361c.r0(CodeMethod.EMAIL);
            this$0.f49361c.s0(false);
        }
        if (this$0.f49360b != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("bundle_anim_tag", true);
            this$0.f49360b.Od("VerifyLoginCodeFragment", bundle);
        }
    }

    private final void rd() {
        TSnackbar.B(this, R.string.cloud_account_login_not_reg, 0).G(R.string.register_sign_up, new View.OnClickListener() { // from class: xw.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaLoginFragment.sd(view);
            }
        }).J(getResources().getColor(R.color.common_iot_main_blue)).O();
    }

    private final void td() {
        new TPMaterialDialogV2.Builder(getActivity()).i(R.string.resend_activation_email_confirm, R.color.common_iot_dark_black).o(R.string.common_resend, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: xw.j
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                KasaLoginFragment.ud(view);
            }
        }).l(R.string.common_cancel, R.color.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
    }

    private final void yd() {
        new a(td0.c.o(zd0.a.r()), this.userConsentDataSyncListener, e9.c.d(AppContext.f64084c), rh.b.f(AppContext.f64084c)).r();
    }

    public void _$_clearFindViewByIdCache() {
        this.f55310s.clear();
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment
    public int getLayoutId() {
        return R.layout.activity_kasa_login;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        UserEmailInputView userEmailInputView = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.login_button) {
            f0.w(getActivity());
            UserEmailInputView userEmailInputView2 = this.layoutRegisterEmail;
            if (userEmailInputView2 == null) {
                j.y("layoutRegisterEmail");
            } else {
                userEmailInputView = userEmailInputView2;
            }
            p.j(ac0.a.h(userEmailInputView.getEtEmail()));
            wb0.a.g(getActivity());
            gd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_forgot_password) {
            AppFlipAuthViewModel appFlipAuthViewModel = this.f49361c;
            UserEmailInputView userEmailInputView3 = this.layoutRegisterEmail;
            if (userEmailInputView3 == null) {
                j.y("layoutRegisterEmail");
                userEmailInputView3 = null;
            }
            appFlipAuthViewModel.w0(userEmailInputView3.getEtEmail());
            h2 h2Var = this.f49360b;
            if (h2Var != null) {
                h2Var.Od("KasaForgetPasswordFragment", null);
            }
        }
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(inflater, getLayoutId(), container, false);
        j.g(viewDataBindingInflate, "inflate(inflater, getLayoutId(), container, false)");
        this.mBinding = (ActivityKasaLoginBinding) viewDataBindingInflate;
        FragmentActivity activity = getActivity();
        j.e(activity);
        this.f49361c = (AppFlipAuthViewModel) new ViewModelProvider(activity).get(AppFlipAuthViewModel.class);
        ActivityKasaLoginBinding activityKasaLoginBinding = this.mBinding;
        ActivityKasaLoginBinding activityKasaLoginBinding2 = null;
        if (activityKasaLoginBinding == null) {
            j.y("mBinding");
            activityKasaLoginBinding = null;
        }
        this.f49359a = activityKasaLoginBinding.getRoot();
        ActivityKasaLoginBinding activityKasaLoginBinding3 = this.mBinding;
        if (activityKasaLoginBinding3 == null) {
            j.y("mBinding");
        } else {
            activityKasaLoginBinding2 = activityKasaLoginBinding3;
        }
        return activityKasaLoginBinding2.getRoot();
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        kd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(View view) {
    }

    /* JADX INFO: compiled from: KasaLoginFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/kasaappflip/KasaLoginFragment$d", "Lrh/a$g;", "Lpf0/j;", "onSuccess", "b", "P", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements a.g {
        d() {
        }

        @Override // rh.a.g
        public void P() {
        }

        @Override // rh.a.g
        public void a() {
        }

        @Override // rh.a.g
        public void b() {
        }

        @Override // rh.a.g
        public void onSuccess() {
        }
    }
}
