package com.tplink.hellotp.features.networkdetail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import com.tplink.hellotp.activity.TPActivity;
import com.tplinkra.iot.devices.DeviceContext;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartReNetworkDetailsActivity extends TPActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f18580g = SmartReNetworkDetailsActivity.class.getSimpleName() + "_EXTRA_DEVICE_ID";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f18581f;

    private void oh() {
        getSupportFragmentManager().beginTransaction().add(i.content, qh(), (String) null).commit();
    }

    private void ph() {
        if (getIntent() != null) {
            Intent intent = getIntent();
            String str = f18580g;
            if (intent.hasExtra(str)) {
                this.f18581f = this.f10589a.c().z(getIntent().getStringExtra(str));
            }
        }
    }

    private SmartReNetworkDetailsFragment qh() {
        return SmartReNetworkDetailsFragment.Sd(this.f18581f);
    }

    private void rh() {
        if (this.f18581f == null) {
            return;
        }
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeAsUpIndicator(h.icon_back);
        getSupportActionBar().setTitle(p.network_details_title);
        oh();
    }

    public static void sh(Context context, DeviceContext deviceContext) {
        Intent intent = new Intent(context, (Class<?>) SmartReNetworkDetailsActivity.class);
        intent.putExtra(f18580g, deviceContext.getDeviceId());
        context.startActivity(intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        ph();
        rh();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
