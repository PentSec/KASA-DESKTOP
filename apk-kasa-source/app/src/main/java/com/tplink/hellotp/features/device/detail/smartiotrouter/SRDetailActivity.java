package com.tplink.hellotp.features.device.detail.smartiotrouter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.detail.smartiotrouter.view.internetstatus.SRInternetStatusView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
@Route(path = "/kasarouter/plugDetail")
public class SRDetailActivity extends TPActivity implements SRInternetStatusView.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f14454g = "SRDetailActivity";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f14455f;

    private String oh() {
        return getIntent() != null ? getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID") : "";
    }

    private void ph() {
        this.f14455f = oh();
        c.i().m(this.f10589a.c().z(this.f14455f));
    }

    public static void th(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SRDetailActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", str);
        context.startActivity(intent);
    }

    @Override // com.tplink.hellotp.features.device.detail.smartiotrouter.view.internetstatus.SRInternetStatusView.c
    public void Jg() {
        sh();
    }

    @Override // com.tplink.hellotp.features.device.detail.smartiotrouter.view.internetstatus.SRInternetStatusView.c
    public void fe() {
        rh();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e(f14454g, "onBackPressed");
        TPFragment tPFragment = (TPFragment) getSupportFragmentManager().findFragmentById(i.content);
        if (tPFragment instanceof SRSpeedTestFragment) {
            qh();
        } else if (tPFragment instanceof SRTroubleShootFragment) {
            qh();
        } else {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        ph();
        qh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f10589a.c().getDiscoveryManager().o();
    }

    public void qh() {
        SRDetailFragment sRDetailFragment = (SRDetailFragment) getSupportFragmentManager().findFragmentByTag(SRDetailFragment.f14456s);
        if (sRDetailFragment == null) {
            sRDetailFragment = new SRDetailFragment();
        }
        if (sRDetailFragment.isAdded()) {
            return;
        }
        getSupportFragmentManager().beginTransaction().replace(i.content, sRDetailFragment, SRDetailFragment.f14456s).commit();
    }

    public void rh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        String str = SRSpeedTestFragment.H;
        SRSpeedTestFragment sRSpeedTestFragment = (SRSpeedTestFragment) supportFragmentManager.findFragmentByTag(str);
        if (sRSpeedTestFragment == null) {
            sRSpeedTestFragment = new SRSpeedTestFragment();
        }
        ih(sRSpeedTestFragment, str, null);
    }

    public void sh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        String str = SRTroubleShootFragment.f14484f;
        SRTroubleShootFragment sRTroubleShootFragment = (SRTroubleShootFragment) supportFragmentManager.findFragmentByTag(str);
        if (sRTroubleShootFragment == null) {
            sRTroubleShootFragment = new SRTroubleShootFragment();
        }
        ih(sRTroubleShootFragment, str, null);
    }
}
