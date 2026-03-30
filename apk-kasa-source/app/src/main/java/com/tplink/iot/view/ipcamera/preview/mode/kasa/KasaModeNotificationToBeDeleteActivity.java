package com.tplink.iot.view.ipcamera.preview.mode.kasa;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes5.dex */
public class KasaModeNotificationToBeDeleteActivity extends TPActivity {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f53043o = "KasaModeNotificationToBeDeleteActivity";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f53044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53045g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f53046i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FragmentManager.OnBackStackChangedListener f53047k = new FragmentManager.OnBackStackChangedListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.x0
        @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
        public final void onBackStackChanged() {
            this.f53129a.th();
        }
    };

    private void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(R.id.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Nullable
    private Fragment ph() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.getBackStackEntryCount() > 0) {
            return supportFragmentManager.findFragmentByTag(supportFragmentManager.getBackStackEntryAt(supportFragmentManager.getBackStackEntryCount() - 1).getName());
        }
        return null;
    }

    private void qh() {
        Fragment fragmentC;
        getSupportFragmentManager().addOnBackStackChangedListener(this.f53047k);
        this.f53046i = getIntent().getBooleanExtra("detection_home_mode", false);
        String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f53044f = t7.a.d(stringExtra);
        }
        DeviceContext deviceContext = this.f53044f;
        if (deviceContext == null || (fragmentC = ce.a.c(deviceContext)) == null) {
            return;
        }
        L2(fragmentC, ce.b.I2);
    }

    private boolean rh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof pn.d)) {
            return false;
        }
        return ((pn.d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    private boolean sh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th() {
        int backStackEntryCount = getSupportFragmentManager().getBackStackEntryCount();
        boolean z11 = this.f53045g > backStackEntryCount;
        com.tplink.hellotp.util.r.a(f53043o, "BackStack count lastKnown = " + this.f53045g + " latest = " + backStackEntryCount);
        this.f53045g = backStackEntryCount;
        LifecycleOwner lifecycleOwnerPh = ph();
        if (lifecycleOwnerPh == null || !z11) {
            return;
        }
        try {
            if (lifecycleOwnerPh instanceof on.b) {
                ((on.b) lifecycleOwnerPh).X();
            }
        } catch (ClassCastException e11) {
            com.tplink.hellotp.util.r.b(f53043o, Log.getStackTraceString(e11));
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (sh()) {
            return;
        }
        super.finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (rh()) {
            return;
        }
        if (sh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_base_layout);
        qh();
    }
}
