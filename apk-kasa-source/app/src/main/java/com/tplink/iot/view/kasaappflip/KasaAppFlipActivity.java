package com.tplink.iot.view.kasaappflip;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.view.authflip.VerifyLoginCodeFragment;
import com.tplink.iot.view.authflip.WebViewFragment;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType;
import com.tplink.iot.viewmodel.authflip.AppFlipAuthViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.g;
import com.tplink.libbaseui.base.utils.o;
import com.tplink.libtpgoogleassistant.config.AppType;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Stack;
import u60.a;

/* JADX INFO: loaded from: classes5.dex */
public class KasaAppFlipActivity extends BaseActivity implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Stack<o> f55280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f55281b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppFlipAuthViewModel f55283d;

    private void eh() {
        if (this.f55280a.size() > 1) {
            this.f55280a.pop();
            o oVarPeek = this.f55280a.peek();
            if ("KasaLoginFragment".equals(oVarPeek.b())) {
                finish();
                return;
            } else {
                mh(oVarPeek.b(), oVarPeek.a(), 4);
                return;
            }
        }
        if (this.f55280a.size() > 0 && "KasaLoginFragment".equals(this.f55280a.get(0).b())) {
            if (this.f55283d.V() == ThirdPartLinkNetworkType.GOOGLE) {
                Intent intent = new Intent();
                intent.putExtra("ERROR_TYPE", 2);
                intent.putExtra("ERROR_CODE", 13);
                setResult(-2, intent);
            } else if (this.f55283d.V() == ThirdPartLinkNetworkType.AMAZON) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(getIntent().getData().getQueryParameter("REDIRECT_URI".toLowerCase())).buildUpon().build()));
            }
        }
        finish();
    }

    private KasaAuthFragment fh() {
        KasaAuthFragment kasaAuthFragment = (KasaAuthFragment) getSupportFragmentManager().findFragmentByTag("KasaAuthFragment");
        return kasaAuthFragment == null ? new KasaAuthFragment() : kasaAuthFragment;
    }

    private KasaForgetPasswordFragment gh() {
        KasaForgetPasswordFragment kasaForgetPasswordFragment = (KasaForgetPasswordFragment) getSupportFragmentManager().findFragmentByTag("KasaForgetPasswordFragment");
        return kasaForgetPasswordFragment == null ? new KasaForgetPasswordFragment() : kasaForgetPasswordFragment;
    }

    private KasaLoginFragment hh() {
        KasaLoginFragment kasaLoginFragment = (KasaLoginFragment) getSupportFragmentManager().findFragmentByTag("KasaLoginFragment");
        return kasaLoginFragment == null ? new KasaLoginFragment() : kasaLoginFragment;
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
        String strJ = this.f55283d.J();
        Bundle bundle = new Bundle();
        bundle.putBoolean("bundle_anim_tag", false);
        if (TextUtils.isEmpty(strJ)) {
            Od("KasaLoginFragment", bundle);
        } else {
            Od("KasaAuthFragment", bundle);
        }
    }

    private void mh(String str, Bundle bundle, int i11) {
        Fragment fragmentHh;
        fragmentHh = hh();
        this.f55282c = str;
        str.hashCode();
        switch (str) {
            case "KasaAuthFragment":
                fragmentHh = fh();
                break;
            case "WebViewFragment":
                fragmentHh = jh();
                break;
            case "VerifyLoginCodeFragment":
                fragmentHh = ih();
                break;
            case "KasaLoginFragment":
                fragmentHh = hh();
                break;
            case "KasaForgetPasswordFragment":
                fragmentHh = gh();
                break;
        }
        Fragment fragment = fragmentHh;
        this.f55281b = true;
        lh(fragment, str, bundle, i11, R.id.fragment_container);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
        this.f55281b = false;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String str, Bundle bundle) {
        boolean z11;
        o oVar = new o();
        oVar.d(str);
        oVar.c(bundle);
        if (this.f55280a.size() <= 0 || !TextUtils.equals(str, this.f55280a.peek().b())) {
            Iterator<o> it = this.f55280a.iterator();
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
                while (!this.f55280a.pop().b().equalsIgnoreCase(str) && this.f55280a.size() > 0) {
                }
            }
            this.f55280a.push(oVar);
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
        int[] iArrA = g.a(i11);
        int i14 = iArrA[0];
        if (i14 != 0 && (i13 = iArrA[1]) != 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(i14, i13);
        }
        fragmentTransactionBeginTransaction.replace(i12, fragment, str).commitAllowingStateLoss();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f55281b) {
            eh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        ThirdPartLinkAppType thirdPartLinkAppTypeA;
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_flip_auth);
        this.f55280a = new Stack<>();
        this.f55283d = (AppFlipAuthViewModel) new ViewModelProvider(this).get(AppFlipAuthViewModel.class);
        AppType appTypeE = a.e(getApplicationContext(), getCallingActivity(), getIntent());
        if (appTypeE != null) {
            thirdPartLinkAppTypeA = ThirdPartLinkAppType.INSTANCE.a(appTypeE.getValue());
            this.f55283d.v0(ThirdPartLinkNetworkType.GOOGLE);
        } else {
            AppType appTypeD = a.d(getIntent());
            if (appTypeD != null) {
                thirdPartLinkAppTypeA = ThirdPartLinkAppType.INSTANCE.a(appTypeD.getValue());
                this.f55283d.v0(ThirdPartLinkNetworkType.AMAZON);
            } else {
                thirdPartLinkAppTypeA = null;
            }
        }
        if (thirdPartLinkAppTypeA == null) {
            finish();
        } else {
            this.f55283d.q0(thirdPartLinkAppTypeA);
            kh();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
    }
}
