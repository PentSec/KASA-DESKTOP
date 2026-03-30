package com.tplink.hellotp.features.devicesettings.base;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import on.b;
import pn.d;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceSettingActivity extends TPActivity implements ve.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f15829o = "DeviceSettingActivity";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f15830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceType f15831g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15832i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FragmentManager.OnBackStackChangedListener f15833k = new a();

    class a implements FragmentManager.OnBackStackChangedListener {
        a() {
        }

        @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
        public void onBackStackChanged() {
            int backStackEntryCount = DeviceSettingActivity.this.getSupportFragmentManager().getBackStackEntryCount();
            boolean z11 = DeviceSettingActivity.this.f15832i > backStackEntryCount;
            r.a(DeviceSettingActivity.f15829o, "BackStack count lastKnown = " + DeviceSettingActivity.this.f15832i + " latest = " + backStackEntryCount);
            DeviceSettingActivity.this.f15832i = backStackEntryCount;
            DeviceSettingActivity.this.yh();
            LifecycleOwner lifecycleOwnerUh = DeviceSettingActivity.this.uh();
            if (lifecycleOwnerUh == null || !z11) {
                return;
            }
            try {
                if (lifecycleOwnerUh instanceof b) {
                    ((b) lifecycleOwnerUh).X();
                }
            } catch (ClassCastException e11) {
                r.b(DeviceSettingActivity.f15829o, Log.getStackTraceString(e11));
            }
        }
    }

    public static void Ah(Activity activity, DeviceContext deviceContext, int i11) {
        Intent intent = new Intent(activity, (Class<?>) DeviceSettingActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        activity.startActivity(intent);
    }

    private void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(i.content, fragment, str).addToBackStack(str).commit();
        }
    }

    private void th() {
        if (getIntent() != null) {
            x7.i iVarU = x7.i.u();
            String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(stringExtra)) {
                this.f15830f = iVarU.c().z(stringExtra);
            }
            String stringExtra2 = getIntent().getStringExtra("EXTRA_KEY_DEVICE_TYPE");
            if (!TextUtils.isEmpty(stringExtra2)) {
                this.f15831g = DeviceType.fromValue(stringExtra2);
            }
            DeviceType deviceType = this.f15831g;
            if (deviceType == null || deviceType == DeviceType.UNKNOWN) {
                this.f15831g = DeviceType.getDeviceTypeFrom(this.f15830f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Fragment uh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.getBackStackEntryCount() > 0 ? supportFragmentManager.findFragmentByTag(supportFragmentManager.getBackStackEntryAt(supportFragmentManager.getBackStackEntryCount() - 1).getName()) : null;
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.getView() != null) {
            fragmentFindFragmentByTag.getView().setImportantForAccessibility(2);
        }
        return fragmentFindFragmentByTag;
    }

    private void vh() {
        getSupportFragmentManager().addOnBackStackChangedListener(this.f15833k);
        th();
        DeviceContext deviceContext = this.f15830f;
        Fragment fragmentB = deviceContext != null ? com.tplink.hellotp.features.devicesettings.base.a.b(deviceContext) : null;
        if (fragmentB == null) {
            return;
        }
        L2(fragmentB, we.a.f92077l4);
    }

    private boolean wh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof d)) {
            return false;
        }
        return ((d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    private boolean xh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
        if (backStackEntryCount > 1) {
            for (int i11 = 0; i11 < backStackEntryCount - 1; i11++) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(supportFragmentManager.getBackStackEntryAt(i11).getName());
                if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.getView() != null) {
                    fragmentFindFragmentByTag.getView().setImportantForAccessibility(4);
                }
            }
        }
    }

    public static void zh(Activity activity, DeviceContext deviceContext) {
        Ah(activity, deviceContext, 0);
    }

    @Override // android.app.Activity
    public void finish() {
        if (xh()) {
            return;
        }
        super.finish();
    }

    @Override // ve.a
    public void jf(Fragment fragment, String str) {
        L2(fragment, str);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (wh()) {
            return;
        }
        if (xh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        vh();
    }
}
