package com.tplink.hellotp.features.powerstats.smartplug;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.tpanalytics.a;
import com.tplink.hellotp.tpanalytics.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SPEnergyActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f20229f;

    private void oh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f20229f = intent.getStringExtra("SPEnergyActivity.EXTRA_KEY_DEVICE_ID");
        }
    }

    private void ph() {
        oh();
        if (TextUtils.isEmpty(this.f20229f)) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, EnergyFragment.fe(this.f20229f), "SPEnergyActivity.TAG_RUN_TIME_FRAGMENT").commit();
    }

    private void qh() {
        DeviceContext deviceContextZ = this.f10589a.c().z(this.f20229f);
        a.c(b.c().i("usage_energy_begin").g(AnalyticsUtil.a(deviceContextZ)).h());
        a.e(b.c().i("usage_energy_end").g(AnalyticsUtil.a(deviceContextZ)).h());
    }

    private void rh() {
        a.a(b.c().i("usage_energy_end").g(AnalyticsUtil.a(this.f10589a.c().z(this.f20229f))).h());
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        r.e("SPEnergyActivity", "on Create");
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        ph();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        qh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        rh();
    }
}
