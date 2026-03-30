package com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import on.a;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchOnOffActivity extends TPActivity implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13730g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13731i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f13732k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f13733o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f13734p;

    private void oh() {
        if (getIntent() != null) {
            if (getIntent().getExtras().containsKey("SwitchOnOffActivity.EXTRA_ROUTINE_POSITION")) {
                this.f13729f = getIntent().getIntExtra("SwitchOnOffActivity.EXTRA_ROUTINE_POSITION", -1);
            }
            if (getIntent().getExtras().containsKey("SwitchOnOffActivity.EXTRA_KEY_IS_ON")) {
                this.f13730g = getIntent().getBooleanExtra("SwitchOnOffActivity.EXTRA_KEY_IS_ON", true);
            }
            if (getIntent().getExtras().containsKey("SwitchOnOffActivity.EXTRA_KEY_FADE_MODE")) {
                this.f13731i = getIntent().getIntExtra("SwitchOnOffActivity.EXTRA_KEY_FADE_MODE", 0);
            }
            if (getIntent().getExtras().containsKey("SwitchOnOffActivity.EXTRA_KEY_BRIGHTNESS_MODE")) {
                this.f13732k = getIntent().getIntExtra("SwitchOnOffActivity.EXTRA_KEY_BRIGHTNESS_MODE", 0);
            }
            if (getIntent().getExtras().containsKey("SwitchOnOffActivity.EXTRA_KEY_SLEEP_MODE")) {
                this.f13733o = getIntent().getIntExtra("SwitchOnOffActivity.EXTRA_KEY_SLEEP_MODE", 0);
            }
            if (getIntent().getExtras().containsKey("SwitchOnOffActivity.EXTRA_KEY_DEVICE_ID")) {
                this.f13734p = getIntent().getStringExtra("SwitchOnOffActivity.EXTRA_KEY_DEVICE_ID");
            }
        }
    }

    private void ph() {
        Fragment fragmentQh = qh();
        if (fragmentQh != null) {
            L2(fragmentQh, "SwitchOnOffActivity");
        }
    }

    private Fragment qh() {
        switch ((getIntent() == null || getIntent().getExtras() == null || !getIntent().getExtras().containsKey("SwitchOnOffActivity.KEY_REQUEST_CODE")) ? 0 : getIntent().getExtras().getInt("SwitchOnOffActivity.KEY_REQUEST_CODE")) {
            case 16:
                return FadeOnOffFragment.Ld(this.f13729f, this.f13731i);
            case 17:
                return BrightnessSelectFragment.Od(this.f13729f, this.f13732k);
            case 18:
                return SleepTypeSelectFragment.Ld(this.f13729f, this.f13733o, this.f13734p);
            case 19:
                return SwitchOnFragment.re(this.f13729f, this.f13734p);
            case 20:
                return SwitchOffFragment.fe(this.f13729f, this.f13734p);
            case 21:
                return SwitchOnOffModeSelectFragment.Ed(this.f13729f, this.f13730g);
            case 22:
                return SwitchOnTriggerFragment.Cd(this.f13729f);
            case 23:
                return SwitchOffTriggerFragment.Cd(this.f13729f, this.f13734p);
            default:
                return null;
        }
    }

    public static void rh(Activity activity, int i11, int i12, int i13) {
        Intent intent = new Intent(activity, (Class<?>) SwitchOnOffActivity.class);
        intent.putExtra("SwitchOnOffActivity.EXTRA_ROUTINE_POSITION", i11);
        intent.putExtra("SwitchOnOffActivity.KEY_REQUEST_CODE", i12);
        intent.putExtra("SwitchOnOffActivity.EXTRA_KEY_BRIGHTNESS_MODE", i13);
        activity.startActivity(intent);
    }

    public static void sh(Activity activity, int i11, int i12, int i13) {
        Intent intent = new Intent(activity, (Class<?>) SwitchOnOffActivity.class);
        intent.putExtra("SwitchOnOffActivity.EXTRA_ROUTINE_POSITION", i11);
        intent.putExtra("SwitchOnOffActivity.KEY_REQUEST_CODE", i12);
        intent.putExtra("SwitchOnOffActivity.EXTRA_KEY_FADE_MODE", i13);
        activity.startActivity(intent);
    }

    public static void th(Activity activity, int i11, int i12, String str) {
        Intent intent = new Intent(activity, (Class<?>) SwitchOnOffActivity.class);
        intent.putExtra("SwitchOnOffActivity.EXTRA_ROUTINE_POSITION", i11);
        intent.putExtra("SwitchOnOffActivity.KEY_REQUEST_CODE", i12);
        intent.putExtra("SwitchOnOffActivity.EXTRA_KEY_DEVICE_ID", str);
        activity.startActivityForResult(intent, 22);
    }

    public static void uh(Activity activity, int i11, int i12) {
        Intent intent = new Intent(activity, (Class<?>) SwitchOnOffActivity.class);
        intent.putExtra("SwitchOnOffActivity.EXTRA_ROUTINE_POSITION", i11);
        intent.putExtra("SwitchOnOffActivity.KEY_REQUEST_CODE", i12);
        activity.startActivityForResult(intent, 22);
    }

    public static void vh(Activity activity, int i11, int i12, boolean z11) {
        Intent intent = new Intent(activity, (Class<?>) SwitchOnOffActivity.class);
        intent.putExtra("SwitchOnOffActivity.EXTRA_ROUTINE_POSITION", i11);
        intent.putExtra("SwitchOnOffActivity.KEY_REQUEST_CODE", i12);
        intent.putExtra("SwitchOnOffActivity.EXTRA_KEY_IS_ON", z11);
        activity.startActivity(intent);
    }

    public static void wh(Activity activity, int i11, int i12, int i13, String str) {
        Intent intent = new Intent(activity, (Class<?>) SwitchOnOffActivity.class);
        intent.putExtra("SwitchOnOffActivity.EXTRA_ROUTINE_POSITION", i11);
        intent.putExtra("SwitchOnOffActivity.KEY_REQUEST_CODE", i12);
        intent.putExtra("SwitchOnOffActivity.EXTRA_KEY_SLEEP_MODE", i13);
        intent.putExtra("SwitchOnOffActivity.EXTRA_KEY_DEVICE_ID", str);
        activity.startActivity(intent);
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
            Log.e("SwitchOnOffActivity", Log.getStackTraceString(e11));
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(-1);
        finish();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        oh();
        ph();
    }
}
