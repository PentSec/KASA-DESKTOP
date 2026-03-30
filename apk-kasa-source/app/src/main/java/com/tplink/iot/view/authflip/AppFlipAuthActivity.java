package com.tplink.iot.view.authflip;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType;
import com.tplink.iot.viewmodel.authflip.AppFlipAuthViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpgoogleassistant.config.AppType;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class AppFlipAuthActivity extends AppCompatActivity implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Stack<com.tplink.libbaseui.base.utils.o> f49353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f49354b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AppFlipAuthViewModel f49355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f49356d;

    private void eh() {
        if (this.f49353a.size() <= 1) {
            finish();
            return;
        }
        this.f49353a.pop();
        com.tplink.libbaseui.base.utils.o oVarPeek = this.f49353a.peek();
        mh(oVarPeek.b(), oVarPeek.a(), 4);
    }

    private AuthFragment fh() {
        AuthFragment authFragment = (AuthFragment) getSupportFragmentManager().findFragmentByTag(AuthFragment.class.getSimpleName());
        return authFragment == null ? new AuthFragment() : authFragment;
    }

    private ForgetPasswordFragment gh() {
        ForgetPasswordFragment forgetPasswordFragment = (ForgetPasswordFragment) getSupportFragmentManager().findFragmentByTag(ForgetPasswordFragment.class.getSimpleName());
        return forgetPasswordFragment == null ? new ForgetPasswordFragment() : forgetPasswordFragment;
    }

    private LoginFragment hh() {
        LoginFragment loginFragment = (LoginFragment) getSupportFragmentManager().findFragmentByTag(LoginFragment.class.getSimpleName());
        return loginFragment == null ? new LoginFragment() : loginFragment;
    }

    private VerifyLoginCodeFragment ih() {
        VerifyLoginCodeFragment verifyLoginCodeFragment = (VerifyLoginCodeFragment) getSupportFragmentManager().findFragmentByTag(VerifyLoginCodeFragment.class.getSimpleName());
        return verifyLoginCodeFragment == null ? new VerifyLoginCodeFragment() : verifyLoginCodeFragment;
    }

    private WebViewFragment jh() {
        WebViewFragment webViewFragment = (WebViewFragment) getSupportFragmentManager().findFragmentByTag(WebViewFragment.class.getSimpleName());
        return webViewFragment == null ? new WebViewFragment() : webViewFragment;
    }

    private void kh() {
        String strJ = this.f49355c.J();
        Bundle bundle = new Bundle();
        bundle.putBoolean("bundle_anim_tag", false);
        if (TextUtils.isEmpty(strJ)) {
            Od("LoginFragment", bundle);
        } else {
            Od("AuthFragment", bundle);
        }
    }

    private void mh(String str, Bundle bundle, int i11) {
        Fragment fragmentHh;
        fragmentHh = hh();
        this.f49356d = str;
        str.hashCode();
        switch (str) {
            case "WebViewFragment":
                fragmentHh = jh();
                break;
            case "AuthFragment":
                fragmentHh = fh();
                break;
            case "LoginFragment":
                fragmentHh = hh();
                break;
            case "VerifyLoginCodeFragment":
                fragmentHh = ih();
                break;
            case "ForgetPasswordFragment":
                fragmentHh = gh();
                break;
        }
        Fragment fragment = fragmentHh;
        this.f49354b = true;
        lh(fragment, str, bundle, i11, R.id.fragment_container);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
        this.f49354b = false;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String str, Bundle bundle) {
        boolean z11;
        com.tplink.libbaseui.base.utils.o oVar = new com.tplink.libbaseui.base.utils.o();
        oVar.d(str);
        oVar.c(bundle);
        if (this.f49353a.size() <= 0 || !TextUtils.equals(str, this.f49353a.peek().b())) {
            Iterator<com.tplink.libbaseui.base.utils.o> it = this.f49353a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                } else if (it.next().b().equalsIgnoreCase(str)) {
                    z11 = true;
                    break;
                }
            }
            if (z11) {
                while (!this.f49353a.pop().b().equalsIgnoreCase(str) && this.f49353a.size() > 0) {
                }
            }
            this.f49353a.push(oVar);
            if (!(bundle != null ? bundle.getBoolean("bundle_anim_tag", true) : true)) {
                mh(str, bundle, 2);
            } else if (z11) {
                mh(str, bundle, 4);
            } else {
                mh(str, bundle, 0);
            }
        }
    }

    protected void lh(Fragment fragment, String str, Bundle bundle, int i11, int i12) {
        int i13;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (bundle != null && bundle.size() > 0) {
            if (fragment.isAdded() || fragment.isVisible() || fragment.getArguments() != null) {
                Bundle arguments = fragment.getArguments();
                if (arguments != null) {
                    for (String str2 : bundle.keySet()) {
                        if (str2 != null) {
                            if (bundle.get(str2) instanceof String) {
                                arguments.putString(str2, bundle.getString(str2));
                            } else if (bundle.get(str2) instanceof Boolean) {
                                arguments.putBoolean(str2, bundle.getBoolean(str2));
                            } else if (bundle.get(str2) instanceof Long) {
                                arguments.putLong(str2, bundle.getLong(str2));
                            } else if (bundle.get(str2) instanceof Serializable) {
                                arguments.putSerializable(str2, bundle.getSerializable(str2));
                            } else if (bundle.get(str2) instanceof Parcelable) {
                                arguments.putParcelable(str2, bundle.getParcelable(str2));
                            }
                        }
                    }
                }
            } else {
                fragment.setArguments(bundle);
            }
        }
        int[] iArrA = com.tplink.libbaseui.base.utils.g.a(i11);
        int i14 = iArrA[0];
        if (i14 != 0 && (i13 = iArrA[1]) != 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(i14, i13);
        }
        fragmentTransactionBeginTransaction.replace(i12, fragment, str).commitAllowingStateLoss();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f49354b) {
            eh();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        ThirdPartLinkAppType thirdPartLinkAppTypeA;
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_flip_auth);
        this.f49355c = (AppFlipAuthViewModel) ViewModelProviders.of(this).get(AppFlipAuthViewModel.class);
        this.f49353a = new Stack<>();
        AppType appTypeE = u60.a.e(getApplicationContext(), getCallingActivity(), getIntent());
        if (appTypeE != null) {
            thirdPartLinkAppTypeA = ThirdPartLinkAppType.INSTANCE.a(appTypeE.getValue());
            this.f49355c.v0(ThirdPartLinkNetworkType.GOOGLE);
        } else {
            AppType appTypeD = u60.a.d(getIntent());
            if (appTypeD != null) {
                thirdPartLinkAppTypeA = ThirdPartLinkAppType.INSTANCE.a(appTypeD.getValue());
                this.f49355c.v0(ThirdPartLinkNetworkType.AMAZON);
            } else {
                thirdPartLinkAppTypeA = null;
            }
        }
        if (thirdPartLinkAppTypeA == null) {
            finish();
        } else {
            this.f49355c.q0(thirdPartLinkAppTypeA);
            kh();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
    }
}
