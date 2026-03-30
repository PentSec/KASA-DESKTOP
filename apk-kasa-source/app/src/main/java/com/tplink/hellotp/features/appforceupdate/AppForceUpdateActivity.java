package com.tplink.hellotp.features.appforceupdate;

import android.os.Bundle;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.fragment.PostSetupFirmwareUpdateFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class AppForceUpdateActivity extends TPActivity {
    private void oh() {
        getSupportFragmentManager().beginTransaction().add(i.content, new AppForceUpdateFragment(), PostSetupFirmwareUpdateFragment.A).commit();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        oh();
    }
}
