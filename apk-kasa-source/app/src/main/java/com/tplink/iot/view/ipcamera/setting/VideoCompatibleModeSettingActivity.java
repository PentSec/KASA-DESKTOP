package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class VideoCompatibleModeSettingActivity extends BaseActivity {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gh(String str, CompoundButton compoundButton, boolean z11) {
        hh(str, z11);
    }

    public boolean fh(String str) {
        return r10.d.H0().c("SOFTWARE_DECODE_" + str, false);
    }

    public void hh(String str, boolean z11) {
        r10.d.H0().h("SOFTWARE_DECODE_" + str, z11);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        final String stringExtra = getIntent().getStringExtra("device_id_md5");
        setContentView(R.layout.activity_video_mode_setting);
        setToolbarTitle(getString(R.string.camera_preference_tool_soft_decode));
        boolean zFh = fh(stringExtra);
        CheckBox checkBox = (CheckBox) findViewById(R.id.camera_soft_decode_switch);
        checkBox.setChecked(zFh);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.ipcamera.setting.zb
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f54844a.gh(stringExtra, compoundButton, z11);
            }
        });
    }
}
