package com.tplink.hellotp.features.devicesettings.common.time.devicetimehelper;

import android.os.Bundle;
import android.view.MenuItem;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceTimeHelperActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f16951f = "DeviceTimeHelperActivity";

    private void oh() {
        DeviceTimeHelperFragment deviceTimeHelperFragment = new DeviceTimeHelperFragment();
        this.f10592d.push(new TPActivity.e(DeviceTimeHelperFragment.f16952f, null));
        getSupportFragmentManager().beginTransaction().add(i.content, deviceTimeHelperFragment, DeviceTimeHelperFragment.f16952f).commit();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        r.e(f16951f, "on Create");
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        oh();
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
