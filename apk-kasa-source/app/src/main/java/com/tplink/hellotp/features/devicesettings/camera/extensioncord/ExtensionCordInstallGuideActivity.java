package com.tplink.hellotp.features.devicesettings.camera.extensioncord;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.a;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import jj.b;
import qi.d;
import qi.g;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ExtensionCordInstallGuideActivity extends TPActivity implements d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f16355i = "ExtensionCordInstallGuideActivity";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f16356k = ExtensionCordInstallGuideActivity.class.getSimpleName() + ".EXTRA_KEY_DEVICE_ID";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f16357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f16358g;

    private void oh() {
        if (getIntent() == null || !getIntent().getExtras().containsKey(f16356k)) {
            return;
        }
        this.f16357f = getIntent().getStringExtra(f16356k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ph() {
        DeviceContext deviceContextZ = this.f10589a.c().z(this.f16357f);
        this.f16358g = deviceContextZ;
        if (deviceContextZ == null) {
            finish();
        }
        new a(this.f16358g.getDeviceType(), this.f16358g.getModel());
        Fragment fragmentCe = ExtensionCordInstallGuideFragment.ce(this.f16357f);
        g gVar = (g) fragmentCe;
        if (fragmentCe == 0) {
            return;
        }
        gVar.q8(this);
        L2(fragmentCe, b.f80171d4);
    }

    private boolean qh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof pn.d)) {
            return false;
        }
        return ((pn.d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    private boolean rh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    public static void sh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) ExtensionCordInstallGuideActivity.class);
        intent.putExtra(f16356k, str);
        activity.startActivity(intent);
    }

    @Override // qi.d
    public void A6() {
        finish();
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().add(i.content, fragment, str).addToBackStack(str).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f16355i, r.d(e11));
        }
    }

    @Override // qi.d
    public void ga() {
        if (getSupportFragmentManager() != null && rh()) {
            getSupportFragmentManager().popBackStackImmediate();
        }
    }

    @Override // qi.d
    public void o8() {
        finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (qh()) {
            return;
        }
        if (rh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        oh();
        ph();
    }

    @Override // qi.d
    public void p2() {
        finish();
    }
}
