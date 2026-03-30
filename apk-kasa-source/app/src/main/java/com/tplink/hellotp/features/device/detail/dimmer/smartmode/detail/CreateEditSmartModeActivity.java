package com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeGuideActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import pn.d;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CreateEditSmartModeActivity extends TPActivity implements on.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f13606r = pn.a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f13607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13608g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f13609i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SmartMode f13610k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f13611o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13612p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13613q;

    private void oh() {
        if (getIntent() != null && getIntent().getExtras().containsKey("CreateEditModeActivity.EXTRA_KEY_DEVICE_ID")) {
            String stringExtra = getIntent().getStringExtra("CreateEditModeActivity.EXTRA_KEY_DEVICE_ID");
            this.f13607f = stringExtra;
            if (stringExtra != null) {
                this.f13609i = this.f10589a.c().z(this.f13607f);
            }
        }
        if (getIntent() != null && getIntent().getExtras().containsKey("CreateEditModeActivity.EXTRA_KEY_IS_EDIT")) {
            this.f13608g = getIntent().getBooleanExtra("CreateEditModeActivity.EXTRA_KEY_IS_EDIT", false);
        }
        if (getIntent() != null && getIntent().getExtras().containsKey("CreateEditModeActivity_EXTRA_KEY_SMART_MODE")) {
            this.f13610k = (SmartMode) getIntent().getSerializableExtra("CreateEditModeActivity_EXTRA_KEY_SMART_MODE");
        }
        if (getIntent() != null && getIntent().getExtras().containsKey("CreateEditModeActivity_EXTRA_KEY_IS_PREDEFINED")) {
            this.f13611o = getIntent().getBooleanExtra("CreateEditModeActivity_EXTRA_KEY_IS_PREDEFINED", false);
        }
        if (getIntent() != null && getIntent().getExtras().containsKey("CreateEditModeActivityEXTRA_KEY_IS_MOTION_SENSOR_ENABLED")) {
            this.f13612p = getIntent().getBooleanExtra("CreateEditModeActivityEXTRA_KEY_IS_MOTION_SENSOR_ENABLED", false);
        }
        if (getIntent() == null || !getIntent().getExtras().containsKey("CreateEditModeActivityEXTRA_KEY_IS_LIGHT_SENSOR_ENABLED")) {
            return;
        }
        this.f13613q = getIntent().getBooleanExtra("CreateEditModeActivityEXTRA_KEY_IS_LIGHT_SENSOR_ENABLED", false);
    }

    private void ph() {
        CreateEditSmartModeFragment createEditSmartModeFragmentWf = CreateEditSmartModeFragment.Wf(this.f13607f, this.f13608g, this.f13610k, this.f13611o, this.f13612p, this.f13613q);
        if (createEditSmartModeFragmentWf != null) {
            L2(createEditSmartModeFragmentWf, "CreateEditModeActivity");
        }
    }

    private boolean qh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof d)) {
            return false;
        }
        return ((d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    public static void rh(Activity activity, String str, boolean z11, SmartMode smartMode, boolean z12, boolean z13) {
        Intent intent = new Intent(activity, (Class<?>) CreateEditSmartModeActivity.class);
        intent.putExtra("CreateEditModeActivity.EXTRA_KEY_DEVICE_ID", str);
        intent.putExtra("CreateEditModeActivity.EXTRA_KEY_IS_EDIT", z11);
        intent.putExtra("CreateEditModeActivity_EXTRA_KEY_SMART_MODE", smartMode);
        intent.putExtra("CreateEditModeActivityEXTRA_KEY_IS_MOTION_SENSOR_ENABLED", z12);
        intent.putExtra("CreateEditModeActivityEXTRA_KEY_IS_LIGHT_SENSOR_ENABLED", z13);
        activity.startActivityForResult(intent, f13606r);
    }

    public static void sh(Activity activity, String str, boolean z11, SmartMode smartMode, boolean z12, boolean z13, boolean z14) {
        Intent intent = new Intent(activity, (Class<?>) CreateEditSmartModeActivity.class);
        intent.putExtra("CreateEditModeActivity.EXTRA_KEY_DEVICE_ID", str);
        intent.putExtra("CreateEditModeActivity.EXTRA_KEY_IS_EDIT", z11);
        intent.putExtra("CreateEditModeActivity_EXTRA_KEY_SMART_MODE", smartMode);
        intent.putExtra("CreateEditModeActivity_EXTRA_KEY_IS_PREDEFINED", z12);
        intent.putExtra("CreateEditModeActivityEXTRA_KEY_IS_MOTION_SENSOR_ENABLED", z13);
        intent.putExtra("CreateEditModeActivityEXTRA_KEY_IS_LIGHT_SENSOR_ENABLED", z14);
        activity.startActivityForResult(intent, f13606r);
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
            r.b("CreateEditModeActivity", r.d(e11));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        Fragment fragmentFindFragmentById;
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1 || (fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(i.content)) == null) {
            return;
        }
        fragmentFindFragmentById.onActivityResult(i11, i12, intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (qh()) {
            return;
        }
        SmartModeDataManager.INSTANCE.clearData();
        finish();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        oh();
        ph();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SmartModeDataManager.INSTANCE.clearData();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (zd0.a.s(this).g0()) {
            return;
        }
        SmartModeGuideActivity.vh(this, this.f13609i);
    }
}
