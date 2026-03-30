package com.tplink.hellotp.features.locationassistant;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class IOTLocationAssistantActivity extends TPActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f18324g = "IOTLocationAssistantActivity";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f18325i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f18326k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f18327f;

    static {
        String simpleName = IOTLocationAssistantActivity.class.getSimpleName();
        f18325i = simpleName + ".EXTRA_KEY_DEVICE_CONTEXT";
        f18326k = simpleName + ".TAG_LOCATION_ASSISTANT_FRAGMENT";
    }

    private void oh() {
        Intent intent = getIntent();
        if (intent != null) {
            String str = f18325i;
            if (intent.hasExtra(str)) {
                this.f18327f = (DeviceContext) intent.getSerializableExtra(str);
            }
        }
    }

    @Nullable
    public static Intent ph(Context context, DeviceContextImpl deviceContextImpl) {
        if (context == null || deviceContextImpl == null) {
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) IOTLocationAssistantActivity.class);
        intent.putExtra(f18325i, deviceContextImpl);
        return intent;
    }

    private void qh() {
        oh();
        DeviceContext deviceContext = this.f18327f;
        if (deviceContext == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, IOTLocationAssistantFragment.Od(deviceContext.getDeviceId()), f18326k).commit();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        r.e(f18324g, "on Create");
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        qh();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }
}
