package com.tplink.iot.view.ipcamera.setting.detection;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.databinding.ActivityDetectSettingBinding;
import com.tplink.iot.view.ipcamera.setting.AlarmSettingActivity;
import com.tplink.iot.view.ipcamera.setting.AreaIntrusionActivity;
import com.tplink.iot.view.ipcamera.setting.DetectionRectActivity;
import com.tplink.iot.view.ipcamera.setting.LineCrossingDetectionActivity;
import com.tplink.iot.view.ipcamera.setting.MotionDetectionActivity;
import com.tplink.iot.view.ipcamera.setting.MsgPushActivity;
import com.tplink.iot.view.ipcamera.setting.NotificationCloseDialog;
import com.tplink.iot.view.ipcamera.setting.VideoTamperingActivity;
import com.tplink.iot.view.ipcamera.setting.aidetection.AIDetectionActivity;
import com.tplink.iot.view.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingActivity;
import com.tplink.iot.view.ipcamera.setting.pir.PirSettingActivity;
import com.tplink.iot.view.ipcamera.setting.targrttrack.TargetTrackActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.detection.DetectionSettingsViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import r10.d;
import vv.c;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"Registered"})
public class DetectionSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ActivityDetectSettingBinding f54181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected DetectionSettingsViewModel f54182c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54180a = DetectionSettingActivity.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.disposables.a f54183d = new io.reactivex.disposables.a();

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (org.apache.commons.lang.b.d(bool)) {
                DetectionSettingActivity.this.lh();
            }
        }
    }

    private void kh() {
        qb0.a.f("DetectSettingActivity", "type:" + this.f54182c.I4.get());
        this.f54182c.J4.set(getResources().getDrawable(c.c(this.f54182c.I4.get())));
    }

    private void mh() {
        this.f54182c.f60938x2.observe(this, new Observer() { // from class: hw.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77632a.nh((Boolean) obj);
            }
        });
        this.f54182c.f60931v2.observe(this, new Observer() { // from class: hw.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77633a.oh((String) obj);
            }
        });
        this.f54182c.f60919p3.observe(this, new a());
        if (c.Q(m.p(this.f54182c.f60918p2))) {
            this.f54181b.f26332x.setText(R.string.target_track_introduction_c500);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(Boolean bool) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ai_detection /* 2131362042 */:
                AIDetectionActivity.INSTANCE.a(this, this.f54182c.f60918p2, 3);
                break;
            case R.id.alarm_setting /* 2131362066 */:
                AlarmSettingActivity.INSTANCE.a(this, this.f54182c.f60918p2, 3);
                break;
            case R.id.bat_cam_alarm_setting /* 2131362249 */:
                BatteryCamAlarmSettingActivity.Kh(this, this.f54182c.f60918p2, 3);
                break;
            case R.id.detection_rect /* 2131363503 */:
                DetectionRectActivity.lh(this, this.f54182c.f60918p2, 3);
                break;
            case R.id.item_wake_up_setting /* 2131364904 */:
                PirSettingActivity.INSTANCE.a(this, this.f54182c.f60918p2, false);
                break;
            case R.id.ll_intrusion /* 2131366122 */:
                if (this.f54182c.f60903d.get()) {
                    AreaIntrusionActivity.INSTANCE.a(this, this.f54182c.f60918p2, 3);
                }
                break;
            case R.id.ll_line_crossing /* 2131366138 */:
                if (this.f54182c.f60904e.get()) {
                    LineCrossingDetectionActivity.INSTANCE.a(this, this.f54182c.f60918p2, 3);
                }
                break;
            case R.id.ll_motion /* 2131366152 */:
                MotionDetectionActivity.INSTANCE.a(this, this.f54182c.f60918p2, 3);
                break;
            case R.id.ll_tamper /* 2131366235 */:
                if (this.f54182c.f60902c.get()) {
                    VideoTamperingActivity.INSTANCE.a(this, this.f54182c.f60918p2, 3);
                }
                break;
            case R.id.ll_wakeup /* 2131366276 */:
                PirSettingActivity.INSTANCE.a(this, this.f54182c.f60918p2, true);
                break;
            case R.id.notification_setting /* 2131366726 */:
                if (this.f54182c.Y.get()) {
                    MsgPushActivity.INSTANCE.a(this, this.f54182c.f60918p2, 3);
                }
                break;
            case R.id.target_track /* 2131368469 */:
                TargetTrackActivity.INSTANCE.a(this, this.f54182c.f60918p2, 3);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph() {
        MsgPushActivity.INSTANCE.a(this, this.f54182c.f60918p2, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(View view) {
        onBackPressed();
    }

    public static void sh(Activity activity, String str) {
        if (activity == null || str == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) DetectionSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        activity.startActivity(intent);
    }

    public static void th(Activity activity, String str) {
        if (activity == null || str == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) DetectionSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        activity.startActivityForResult(intent, 12580);
    }

    public void lh() {
        boolean zAreNotificationsEnabled = NotificationManagerCompat.from(this).areNotificationsEnabled();
        boolean z11 = System.currentTimeMillis() - d.H0().w0() > 86400000;
        if (zAreNotificationsEnabled || !z11) {
            return;
        }
        NotificationCloseDialog notificationCloseDialog = new NotificationCloseDialog();
        notificationCloseDialog.Tc(new b());
        notificationCloseDialog.show(getSupportFragmentManager(), "");
        d.H0().U1(System.currentTimeMillis());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f54182c.Z()) {
            new UniversalDialog.a().r(getString(R.string.cloud_notification_check_messsage_v2)).v(getString(R.string.turn_on)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: hw.a
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f77628a.ph();
                }
            }).s(new UniversalDialog.c() { // from class: hw.b
                @Override // com.tplink.iot.widget.UniversalDialog.c
                public final void a() {
                    this.f77629a.qh();
                }
            }).m().show(getSupportFragmentManager(), "");
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f54181b = (ActivityDetectSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_detect_setting);
        if (stringExtra == null) {
            stringExtra = "";
        }
        DetectionSettingsViewModel detectionSettingsViewModel = (DetectionSettingsViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(DetectionSettingsViewModel.class);
        this.f54182c = detectionSettingsViewModel;
        this.f54181b.e(detectionSettingsViewModel);
        this.f54181b.d(new View.OnClickListener() { // from class: hw.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77630a.onClick(view);
            }
        });
        setSupportActionBar(this.f54181b.f26327q);
        this.f54181b.f26327q.setNavigationOnClickListener(new View.OnClickListener() { // from class: hw.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77631a.rh(view);
            }
        });
        kh();
        this.f54182c.k0(this);
        this.f54182c.h0();
        mh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f54183d.dispose();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f54182c.m0();
    }

    class b implements NotificationCloseDialog.a {
        b() {
        }

        @Override // com.tplink.iot.view.ipcamera.setting.NotificationCloseDialog.a
        public void b() {
            try {
                Intent intent = new Intent();
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", DetectionSettingActivity.this.getPackageName());
                intent.putExtra(NotificationCompat.EXTRA_CHANNEL_ID, DetectionSettingActivity.this.getApplicationInfo().uid);
                intent.putExtra("app_package", DetectionSettingActivity.this.getPackageName());
                intent.putExtra("app_uid", DetectionSettingActivity.this.getApplicationInfo().uid);
                if ("MI 6".equals(Build.MODEL)) {
                    intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.fromParts("package", DetectionSettingActivity.this.getPackageName(), null));
                }
                DetectionSettingActivity.this.startActivity(intent);
            } catch (Exception e11) {
                e11.printStackTrace();
                Intent intent2 = new Intent();
                intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent2.setData(Uri.fromParts("package", DetectionSettingActivity.this.getPackageName(), null));
                DetectionSettingActivity.this.startActivity(intent2);
            }
        }

        @Override // com.tplink.iot.view.ipcamera.setting.NotificationCloseDialog.a
        public void a() {
        }
    }
}
