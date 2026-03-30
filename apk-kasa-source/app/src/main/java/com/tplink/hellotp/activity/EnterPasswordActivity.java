package com.tplink.hellotp.activity;

import android.os.Bundle;
import android.view.MenuItem;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity;
import u7.h;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
@Route(path = "/kasarangeextender/changePassword")
public class EnterPasswordActivity extends RECompatTPActivity {
    private void rh() {
        finish();
    }

    private void sh() {
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeAsUpIndicator(h.icon_back);
        getSupportActionBar().setTitle(p.connect_to_device);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        rh();
    }

    @Override // com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_enter_password);
        sh();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            rh();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
