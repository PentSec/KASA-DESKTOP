package com.tplink.iot.view.ipcamera.preview.mode;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityModeDetectSettingBinding;
import com.tplink.iot.view.ipcamera.setting.AlarmSettingActivity;
import com.tplink.iot.view.ipcamera.setting.AreaIntrusionActivity;
import com.tplink.iot.view.ipcamera.setting.LineCrossingDetectionActivity;
import com.tplink.iot.view.ipcamera.setting.MotionDetectionActivity;
import com.tplink.iot.view.ipcamera.setting.MsgPushActivity;
import com.tplink.iot.view.ipcamera.setting.VideoTamperingActivity;
import com.tplink.iot.view.ipcamera.setting.aidetection.AIDetectionActivity;
import com.tplink.iot.view.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingActivity;
import com.tplink.iot.view.ipcamera.setting.targrttrack.TargetTrackActivity;
import com.tplink.iot.viewmodel.ipcamera.play.ModeDetectionSettingsViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;

/* JADX INFO: loaded from: classes5.dex */
public class ModeDetectSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityModeDetectSettingBinding f52945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ModeDetectionSettingsViewModel f52946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f52948d;

    private void ih() {
        this.f52946b.f59165x2.set(ResourcesCompat.getDrawable(getResources(), vv.c.c(this.f52946b.f59160v2.get()), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh() {
        this.f52946b.N();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh() {
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(View view) {
        onBackPressed();
    }

    public static void mh(Activity activity, String str, boolean z11) {
        Intent intent = new Intent(activity, (Class<?>) ModeDetectSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", z11);
        activity.startActivity(intent);
    }

    private void nh() {
        String str = this.f52947c;
        if (str != null) {
            ((CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CameraSettingRepository.class)).I1(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ai_detection /* 2131362042 */:
                AIDetectionActivity.INSTANCE.a(this, this.f52947c, this.f52948d ? 1 : 2);
                break;
            case R.id.alarm_setting /* 2131362066 */:
                AlarmSettingActivity.INSTANCE.a(this, this.f52947c, this.f52948d ? 1 : 2);
                break;
            case R.id.bat_cam_alarm_setting /* 2131362249 */:
                BatteryCamAlarmSettingActivity.Kh(this, this.f52947c, this.f52948d ? 1 : 2);
                break;
            case R.id.ll_intrusion /* 2131366122 */:
                if (this.f52946b.A.get()) {
                    AreaIntrusionActivity.INSTANCE.a(this, this.f52947c, this.f52948d ? 1 : 2);
                }
                break;
            case R.id.ll_line_crossing /* 2131366138 */:
                if (this.f52946b.B.get()) {
                    LineCrossingDetectionActivity.INSTANCE.a(this, this.f52947c, this.f52948d ? 1 : 2);
                }
                break;
            case R.id.ll_motion /* 2131366152 */:
                MotionDetectionActivity.INSTANCE.a(this, this.f52947c, this.f52948d ? 1 : 2);
                break;
            case R.id.ll_tamper /* 2131366235 */:
                if (this.f52946b.f59169z.get()) {
                    VideoTamperingActivity.INSTANCE.a(this, this.f52947c, this.f52948d ? 1 : 2);
                }
                break;
            case R.id.notification_setting /* 2131366726 */:
                if (this.f52946b.Y.get()) {
                    MsgPushActivity.INSTANCE.a(this, this.f52947c, this.f52948d ? 1 : 2);
                }
                break;
            case R.id.target_track /* 2131368469 */:
                TargetTrackActivity.INSTANCE.a(this, this.f52947c, this.f52948d ? 1 : 2);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f52946b.F()) {
            new UniversalDialog.a().r(getString(R.string.cloud_notification_check_messsage)).v(getString(R.string.turn_on)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.preview.mode.o
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f53137a.jh();
                }
            }).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.preview.mode.p
                @Override // com.tplink.iot.widget.UniversalDialog.c
                public final void a() {
                    this.f53138a.kh();
                }
            }).m().show(getSupportFragmentManager(), "");
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f52948d = getIntent().getBooleanExtra("detection_home_mode", true);
        this.f52947c = getIntent().getStringExtra("device_id_md5");
        this.f52945a = (ActivityModeDetectSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_mode_detect_setting);
        ModeDetectionSettingsViewModel modeDetectionSettingsViewModel = (ModeDetectionSettingsViewModel) ViewModelProviders.of(this).get(ModeDetectionSettingsViewModel.class);
        this.f52946b = modeDetectionSettingsViewModel;
        this.f52945a.e(modeDetectionSettingsViewModel);
        this.f52945a.d(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53135a.onClick(view);
            }
        });
        setSupportActionBar(this.f52945a.f28317k);
        this.f52945a.f28317k.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53136a.lh(view);
            }
        });
        ih();
        this.f52946b.D(this.f52947c, this.f52948d);
        nh();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.f52946b.L();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f52946b.L();
        this.f52946b.A().L0();
    }
}
