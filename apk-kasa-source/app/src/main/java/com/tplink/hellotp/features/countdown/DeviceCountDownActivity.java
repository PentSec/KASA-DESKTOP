package com.tplink.hellotp.features.countdown;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tplink.hellotp.activity.TPActivity;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceCountDownActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f12461f;

    private void oh() {
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra("DeviceCountDownActivity.EXTRA_KEY_DEVICE_ID")) {
            return;
        }
        this.f12461f = intent.getStringExtra("DeviceCountDownActivity.EXTRA_KEY_DEVICE_ID");
    }

    public static Intent ph(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) DeviceCountDownActivity.class);
        intent.putExtra("DeviceCountDownActivity.EXTRA_KEY_DEVICE_ID", str);
        return intent;
    }

    private void qh() {
        oh();
        if (TextUtils.isEmpty(this.f12461f)) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, DeviceCountDownFragment.Ke(this.f12461f), "DeviceCountDownActivity.TAG_DEVICE_COUNT_DOWN_FRAGMENT").commit();
    }

    public static void rh(Activity activity, String str) {
        activity.startActivity(ph(activity, str));
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        qh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    protected void onSaveInstanceState(Bundle bundle) {
        this.f10593e = false;
    }
}
