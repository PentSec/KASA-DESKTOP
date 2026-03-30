package com.tplink.hellotp.activity;

import android.os.Bundle;
import android.view.MenuItem;
import com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity;
import u7.h;
import u7.j;
import v7.a;

/* JADX INFO: loaded from: classes3.dex */
public class LocationAssistantActivity extends RECompatTPActivity implements a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10557g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f10558i = 0;

    private void rh() {
        if (getIntent().hasExtra("LOCATION_ASSISTANCE_RSSI_RAW_RSSI")) {
            int intExtra = getIntent().getIntExtra("LOCATION_ASSISTANCE_RSSI_RAW_RSSI", -1);
            this.f10558i = intExtra;
            if (intExtra != -1) {
                this.f10557g = true;
            }
        }
    }

    private void sh() {
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeAsUpIndicator(h.icon_back);
        getSupportActionBar().hide();
    }

    @Override // v7.a
    public boolean E5() {
        return this.f10557g;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_re_location_assistant);
        this.f10589a.l().setIgnoreConnectionUnavailableTracking(true);
        rh();
        sh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f10589a.l().setIgnoreConnectionUnavailableTracking(false);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
