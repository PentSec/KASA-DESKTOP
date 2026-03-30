package com.tplink.hellotp.features.manualwansetup;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.manualwansetup.a;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.WanConnectionType;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ManualWanSetupActivity extends AbstractMvpActivity<bi.c, bi.b> implements a.b, bi.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f18353q = "ManualWanSetupActivity";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f18354r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f18355s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f18356v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f18357w;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f18358k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    a f18359o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    b f18360p;

    static {
        String simpleName = ManualWanSetupActivity.class.getSimpleName();
        f18354r = simpleName + "_EXTRA_KEY_DEVICE_ID";
        f18355s = simpleName + "_EXTRA_KEY_DEVICE_CONTEXT";
        f18356v = simpleName + "_EXTRA_MANUAL_SETUP_RESULT";
        f18357w = pn.a.a();
    }

    private void Ah() {
        zh();
        if (this.f18359o.o()) {
            finish();
        }
    }

    private void Bh(boolean z11) {
        ci.a aVarVh = vh();
        if (aVarVh != null) {
            try {
                View viewFindViewById = findViewById(aVarVh.K());
                if (viewFindViewById != null && (viewFindViewById instanceof ButtonWithProgressView)) {
                    ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) viewFindViewById;
                    if (z11) {
                        buttonWithProgressView.c();
                    } else {
                        buttonWithProgressView.a();
                    }
                }
            } catch (ClassCastException e11) {
                r.b(f18353q, Log.getStackTraceString(e11));
            }
        }
    }

    public static void Ch(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) ManualWanSetupActivity.class);
        intent.putExtra(f18354r, str);
        activity.startActivity(intent);
    }

    public static void Dh(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) ManualWanSetupActivity.class);
        intent.putExtra(f18355s, str);
        activity.startActivityForResult(intent, f18357w);
    }

    @Nullable
    private DeviceContext getDeviceContext() {
        AppManager appManagerC = this.f10589a.c();
        String strXh = xh();
        this.f18358k = strXh;
        return appManagerC.z(strXh) != null ? appManagerC.z(this.f18358k) : yh();
    }

    @Nullable
    private Pair<Fragment, String> uh() {
        ManualWanSetupChooseTypeFragment manualWanSetupChooseTypeFragmentSd = ManualWanSetupChooseTypeFragment.Sd(wh());
        if (!(manualWanSetupChooseTypeFragmentSd instanceof ci.a)) {
            return null;
        }
        manualWanSetupChooseTypeFragmentSd.oa(new ci.c(this.f18360p, this));
        return new Pair<>(manualWanSetupChooseTypeFragmentSd, manualWanSetupChooseTypeFragmentSd.f());
    }

    @Nullable
    private ci.a vh() {
        try {
            return (ci.a) getSupportFragmentManager().findFragmentById(i.content);
        } catch (ClassCastException e11) {
            r.b(f18353q, Log.getStackTraceString(e11));
            return null;
        }
    }

    private WanConnectionType wh() {
        DeviceContext deviceContext = getDeviceContext();
        if (deviceContext == null) {
            return WanConnectionType.DHCP;
        }
        RouterDeviceState routerDeviceState = (RouterDeviceState) td0.b.e(deviceContext, RouterDeviceState.class);
        if (routerDeviceState == null) {
            return WanConnectionType.DHCP;
        }
        com.tplinkra.iot.devices.router.impl.WanConnectionType wanConnectionType = routerDeviceState.getWanConnectionType();
        if (wanConnectionType == null) {
            return WanConnectionType.DHCP;
        }
        WanConnectionType wanConnectionTypeFromValue = WanConnectionType.fromValue(wanConnectionType.value());
        return wanConnectionTypeFromValue == null ? WanConnectionType.DHCP : wanConnectionTypeFromValue;
    }

    private String xh() {
        if (getIntent() == null) {
            return "";
        }
        Intent intent = getIntent();
        String str = f18354r;
        return intent.hasExtra(str) ? getIntent().getStringExtra(str) : "";
    }

    @Nullable
    private DeviceContext yh() {
        if (getIntent() == null) {
            return null;
        }
        Intent intent = getIntent();
        String str = f18355s;
        if (intent.hasExtra(str)) {
            return (DeviceContext) Utils.C(getIntent().getStringExtra(str), DeviceContextImpl.class);
        }
        return null;
    }

    private void zh() {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (!inputMethodManager.isActive() || getCurrentFocus() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getApplicationWindowToken(), 0);
    }

    @Override // bi.c
    public void Rg() {
        Toast.makeText(this, p.error_try_again_later, 0).show();
        Intent intent = new Intent();
        intent.putExtra(f18356v, false);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.hellotp.features.manualwansetup.a.b
    public void T1() {
        Ah();
    }

    @Override // com.tplink.hellotp.features.manualwansetup.a.b
    public void j() {
        if (this.f18359o.p()) {
            Bh(true);
            getPresenter().t1(this.f18360p);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Ah();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f18360p = new b();
        b bVar = this.f18360p;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int i11 = i.content;
        this.f18359o = new a(bVar, supportFragmentManager, i11, this);
        Pair<Fragment, String> pairUh = uh();
        if (pairUh == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i11, pairUh.first).addToBackStack(pairUh.second).commit();
    }

    @Override // bi.c
    public void q2() {
        Intent intent = new Intent();
        intent.putExtra(f18356v, true);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    /* JADX INFO: renamed from: th, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public bi.b i1() {
        return new c(getDeviceContext(), zd0.a.t(this.f10589a), this.f10589a.c());
    }
}
