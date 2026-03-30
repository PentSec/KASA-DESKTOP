package com.tplink.iot.view.ipcamera.preview;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class CameraPreferenceActivity extends BaseActivity {
    private void gh() {
        boolean zJ0 = r10.d.H0().J0();
        final View viewFindViewById = findViewById(R.id.camera_live_tag);
        viewFindViewById.setVisibility(zJ0 ? 0 : 8);
        CheckBox checkBox = (CheckBox) findViewById(R.id.camera_live_tag_switch);
        checkBox.setChecked(zJ0);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.ipcamera.preview.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                CameraPreferenceActivity.jh(viewFindViewById, compoundButton, z11);
            }
        });
    }

    private void hh() {
        findViewById(R.id.camera_software_layout).setVisibility(8);
        findViewById(R.id.camera_software_hint).setVisibility(8);
    }

    private void ih() {
        boolean zN0 = r10.d.H0().N0();
        final TextView textView = (TextView) findViewById(R.id.camera_speed_tag);
        textView.setVisibility(zN0 ? 0 : 8);
        textView.setText(String.format("%dKB/s", 50));
        CheckBox checkBox = (CheckBox) findViewById(R.id.camera_speed_tag_switch);
        checkBox.setChecked(zN0);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.ipcamera.preview.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                CameraPreferenceActivity.kh(textView, compoundButton, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void jh(View view, CompoundButton compoundButton, boolean z11) {
        r10.d.H0().R1(z11);
        view.setVisibility(z11 ? 0 : 8);
        uo.q.g(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void kh(TextView textView, CompoundButton compoundButton, boolean z11) {
        r10.d.H0().V1(z11);
        textView.setVisibility(z11 ? 0 : 8);
        uo.q.h(z11);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_camera_preference);
        setTitle(R.string.drawer_camera_preference);
        gh();
        ih();
        hh();
    }
}
