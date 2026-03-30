package com.tplink.hellotp.features.device.firmwareupdate;

import android.os.Bundle;
import android.view.MenuItem;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class FirmwareUpdateActivity extends TPActivity {
    private void oh() {
        r.e("FirmwareUpdateActivity", "Add FirmwareUpdateFragment");
        getSupportFragmentManager().beginTransaction().add(i.content, ph()).commit();
    }

    private FirmwareUpdateFragment ph() {
        FirmwareUpdateFragment firmwareUpdateFragment = (FirmwareUpdateFragment) getSupportFragmentManager().findFragmentByTag("FirmwareUpdateActivity.TAG_FIRMWARE_UPDATE_FRAGMENT");
        return firmwareUpdateFragment == null ? new FirmwareUpdateFragment() : firmwareUpdateFragment;
    }

    private FirmwareUpdateProgressFragment qh() {
        FirmwareUpdateProgressFragment firmwareUpdateProgressFragment = (FirmwareUpdateProgressFragment) getSupportFragmentManager().findFragmentByTag("FirmwareUpdateActivity.TAG_FIRMWARE_UPDATE_PROGRESS_FRAGMENT");
        return firmwareUpdateProgressFragment == null ? new FirmwareUpdateProgressFragment() : firmwareUpdateProgressFragment;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e("FirmwareUpdateActivity", "onBackPressed()");
        TPFragment tPFragment = (TPFragment) getSupportFragmentManager().findFragmentById(i.content);
        if (tPFragment == null || !(tPFragment instanceof FirmwareUpdateProgressFragment)) {
            super.onBackPressed();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        if (bundle == null) {
            oh();
        }
    }

    public void onEventMainThread(cn.j jVar) {
        throw null;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    public void rh(String str, Bundle bundle) {
        r.e("FirmwareUpdateActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        ih(str.equals("FirmwareUpdateActivity.TAG_FIRMWARE_UPDATE_FRAGMENT") ? ph() : str.equals("FirmwareUpdateActivity.TAG_FIRMWARE_UPDATE_PROGRESS_FRAGMENT") ? qh() : null, str, bundle);
    }
}
