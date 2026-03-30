package com.tplink.hellotp.features.powerstats.light;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SBPowerUsageActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f20169f;

    private String oh() {
        return getIntent() != null ? getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID") : "";
    }

    public static Intent ph(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SBPowerUsageActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", str);
        return intent;
    }

    private void qh() {
        String strOh = oh();
        this.f20169f = strOh;
        getSupportFragmentManager().beginTransaction().add(i.content, SBPowerUsageFragment.Od(strOh), "SBPowerUsageActivity.TAG_POWER_USAGE_FRAGMENT").commit();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        r.a("SBPowerUsageActivity", "on Create");
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        qh();
    }
}
