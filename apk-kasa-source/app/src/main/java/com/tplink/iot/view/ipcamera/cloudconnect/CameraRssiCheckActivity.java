package com.tplink.iot.view.ipcamera.cloudconnect;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityCameraRssiBitrateLowBinding;
import com.tplink.iot.view.feedback.DeviceTypeListActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;

/* JADX INFO: loaded from: classes5.dex */
public class CameraRssiCheckActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f51714a;

    private void gh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f51714a = intent.getStringExtra("device_id_md5");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ih() {
        gotoActivity(DeviceTypeListActivity.class);
    }

    public static void jh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) CameraRssiCheckActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        ActivityCameraRssiBitrateLowBinding activityCameraRssiBitrateLowBinding = (ActivityCameraRssiBitrateLowBinding) DataBindingUtil.setContentView(this, R.layout.activity_camera_rssi_bitrate_low);
        activityCameraRssiBitrateLowBinding.setLifecycleOwner(this);
        gh();
        activityCameraRssiBitrateLowBinding.f26149a.setOnClickListener(new View.OnClickListener() { // from class: wv.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f92301a.hh(view);
            }
        });
        String upperCase = getString(R.string.quicksetup_common_contact_us_end).toUpperCase();
        w0.g(activityCameraRssiBitrateLowBinding.f26151c, getString(R.string.quicksetup_common_contact_us_problem, upperCase), upperCase, ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: wv.c
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f92302a.ih();
            }
        });
    }
}
