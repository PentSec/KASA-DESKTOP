package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.ActivityRecordAudioSettingBinding;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.RecordAudioSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class RecordAudioSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecordAudioSettingViewModel f53564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityRecordAudioSettingBinding f53565b;

    class a implements Observer<p20.a<String>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<String> aVar) {
            if (aVar == null || aVar.b()) {
                return;
            }
            String strA = aVar.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            com.tplink.libbaseui.base.utils.f0.C(RecordAudioSettingActivity.this, strA);
        }
    }

    class b implements TPLongMaterialDialogV2.c {
        b() {
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            RecordAudioSettingActivity.this.f53564a.z(false);
        }
    }

    class c implements TPLongMaterialDialogV2.c {
        c() {
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            RecordAudioSettingActivity.this.f53564a.f60263a.set(true);
        }
    }

    private void gh() {
        setToolbarTitle(R.string.camera_record_audio);
        this.f53565b.f28937a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.aa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53807a.hh(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hh(View view) {
        if (!this.f53564a.f60263a.get()) {
            this.f53564a.z(true);
        } else {
            this.f53564a.f60263a.set(false);
            jh();
        }
    }

    private void ih() {
        this.f53564a.f60266d.observe(this, new a());
    }

    private void jh() {
        new TPLongMaterialDialogV2.Builder(this).f(R.string.record_audio_close_tips, R.color.common_iot_dark_black).l(R.string.record_audio_close_keep, R.color.common_iot_main_blue, new c()).i(R.string.record_audio_close_cancel, R.color.common_iot_light_black, new b()).setCancelable(false).c(false).d(8, 8).show();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f53564a = (RecordAudioSettingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, getIntent().getStringExtra("device_id_md5"))).get(RecordAudioSettingViewModel.class);
        ActivityRecordAudioSettingBinding activityRecordAudioSettingBinding = (ActivityRecordAudioSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_record_audio_setting);
        this.f53565b = activityRecordAudioSettingBinding;
        activityRecordAudioSettingBinding.d(this.f53564a);
        gh();
        ih();
    }
}
