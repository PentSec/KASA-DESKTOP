package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class AudioSpeakerModeSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f53276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f53277b;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hh(String str, View view) {
        jh(str, false);
        this.f53276a.setVisibility(0);
        this.f53277b.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ih(String str, View view) {
        jh(str, true);
        this.f53276a.setVisibility(4);
        this.f53277b.setVisibility(0);
    }

    public boolean gh(String str) {
        return r10.d.H0().c("RECORDER_USE_MIC_" + str, false);
    }

    public void jh(String str, boolean z11) {
        r10.d.H0().h("RECORDER_USE_MIC_" + str, z11);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        final String stringExtra = getIntent().getStringExtra("device_id_md5");
        setContentView(R.layout.activity_speaker_mode_setting);
        setToolbarTitle(getString(R.string.setting_audio_speaker_mode));
        this.f53276a = (ImageView) findViewById(R.id.standard_check);
        this.f53277b = (ImageView) findViewById(R.id.compatible_check);
        if (gh(stringExtra)) {
            this.f53276a.setVisibility(4);
            this.f53277b.setVisibility(0);
        } else {
            this.f53276a.setVisibility(0);
            this.f53277b.setVisibility(4);
        }
        findViewById(R.id.standard_layout).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54188a.hh(stringExtra, view);
            }
        });
        findViewById(R.id.compatible_layout).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54204a.ih(stringExtra, view);
            }
        });
    }
}
