package com.tplink.hellotp.features.clientlist;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ClientListActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f12297f;

    private void oh() {
        if (getIntent() == null || !getIntent().hasExtra("ClientListActivity.EXTRA_KEY_DEVICE_ID")) {
            return;
        }
        this.f12297f = this.f10589a.c().z(getIntent().getStringExtra("ClientListActivity.EXTRA_KEY_DEVICE_ID"));
    }

    private void ph() {
        oh();
        DeviceContext deviceContext = this.f12297f;
        if (deviceContext == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, ClientListFragment.ce(deviceContext), "ClientListActivity.TAG_CLIENT_LIST_FRAGMENT").commit();
    }

    public static void qh(Context context, DeviceContext deviceContext) {
        Intent intent = new Intent(context, (Class<?>) ClientListActivity.class);
        intent.putExtra("ClientListActivity.EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        context.startActivity(intent);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        r.e("ClientListActivity", "on Create");
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        ph();
    }
}
