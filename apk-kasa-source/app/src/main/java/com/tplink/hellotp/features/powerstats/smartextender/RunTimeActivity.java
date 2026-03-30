package com.tplink.hellotp.features.powerstats.smartextender;

import android.app.Activity;
import android.content.Context;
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
public class RunTimeActivity extends TPActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f20194g = "RunTimeActivity";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f20195i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f20196k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f20197f;

    static {
        String simpleName = RunTimeActivity.class.getSimpleName();
        f20195i = simpleName + ".EXTRA_KEY_EXTENDER_SMARTPLUG";
        f20196k = simpleName + ".TAG_RUN_TIME_FRAGMENT";
    }

    private void oh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f20197f = intent.getStringExtra(f20195i);
        }
    }

    public static Intent ph(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) RunTimeActivity.class);
        intent.putExtra(f20195i, str);
        return intent;
    }

    private void qh() {
        oh();
        if (TextUtils.isEmpty(this.f20197f)) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, RunTimeFragment.ve(this.f20197f), f20196k).commit();
    }

    public static void rh(Activity activity, String str) {
        activity.startActivity(ph(activity, str));
    }

    private void sh() {
        DeviceContext deviceContextZ = this.f10589a.c().z(this.f20197f);
        a.c(b.c().i("usage_runtime_begin").g(AnalyticsUtil.a(deviceContextZ)).h());
        a.e(b.c().i("usage_runtime_end").g(AnalyticsUtil.a(deviceContextZ)).h());
    }

    private void th() {
        a.a(b.c().i("usage_runtime_end").g(AnalyticsUtil.a(this.f10589a.c().z(this.f20197f))).h());
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        r.e(f20194g, "on Create");
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        qh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        sh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        th();
    }
}
