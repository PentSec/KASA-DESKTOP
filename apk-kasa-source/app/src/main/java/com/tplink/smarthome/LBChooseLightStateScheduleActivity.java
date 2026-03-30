package com.tplink.smarthome;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import pn.a;
import u7.i;

/* JADX INFO: loaded from: classes6.dex */
public class LBChooseLightStateScheduleActivity extends LBChooseLightStateActivity {
    public static final int P = a.a();

    @Override // com.tplink.smarthome.LBChooseLightStateActivity, com.tplink.smarthome.BaseActivity
    public void handleClick(View view) {
        if (view.getId() != i.lb_choose_light_state_color_save_btn) {
            super.handleClick(view);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("LBChooseLightStateActivity.EXTRA_LIGHTSTATE", ph());
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.smarthome.LBChooseLightStateActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
