package com.tplink.iot.view.ipcamera.setting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.databinding.ActivityDeviceSettingNewIpcBinding;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceUserListActivity;
import com.tplink.iot.view.feedback.FeedBackWebActivity;
import com.tplink.iot.view.iotcommon.IoTSettingLocationSelectActivity;
import com.tplink.iot.view.ipcamera.setting.DetectionCloseDialog;
import com.tplink.iot.view.ipcamera.setting.battery.BatterySettingActivity;
import com.tplink.iot.view.ipcamera.setting.batterycamclips.BatteryClipsSettingActivity;
import com.tplink.iot.view.ipcamera.setting.detection.DetectionSettingActivity;
import com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightSettingActivity;
import com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage.ChildCamAndHubStoreManageActivity;
import com.tplink.iot.view.ipcamera.setting.patrolmode.PatrolModeActivity;
import com.tplink.iot.view.ipcamera.setting.privacymask.PrivacyMaskActivity;
import com.tplink.iot.view.ipcamera.setting.smartlight.SmartNightLightActivity;
import com.tplink.iot.view.ipcamera.setting.video.SmartHLVideoQualityActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.quicksetup.camera.c720installguide.CameraC720InstallGuideActivity;
import com.tplink.iot.view.quicksetup.camera.installguide.CameraInstallGuideActivity;
import com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallGuideActivity;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.DeviceSettingNewViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.r;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSettingsActivity extends BaseActivity implements View.OnClickListener, r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityDeviceSettingNewIpcBinding f53286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceSettingNewViewModel f53288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CloudVideoViewModel f53289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Activity f53290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f53291f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.disposables.a f53292g = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Boolean f53293i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.b f53294k;

    class a implements DetectionCloseDialog.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DetectionCloseDialog f53295a;

        a(DetectionCloseDialog detectionCloseDialog) {
            this.f53295a = detectionCloseDialog;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Boolean bool) throws Exception {
            CameraSettingsActivity.this.f53288c.T4.set(false);
            CameraSettingsActivity.this.f53288c.f59958r.set(false);
        }

        @Override // com.tplink.iot.view.ipcamera.setting.DetectionCloseDialog.a
        public void a() {
            CameraSettingsActivity.this.f53288c.T4.set(true);
            CameraSettingsActivity.this.f53288c.l0().M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.q2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f54612a.d((Boolean) obj);
                }
            });
            this.f53295a.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.setting.DetectionCloseDialog.a
        public void b() {
            this.f53295a.dismiss();
            CameraSettingsActivity cameraSettingsActivity = CameraSettingsActivity.this;
            DetectionSettingActivity.th(cameraSettingsActivity, cameraSettingsActivity.f53287b);
        }
    }

    class b implements Observer<Boolean> {

        class a implements df0.g<Long> {
            a() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Long l11) throws Exception {
                CameraSettingsActivity.this.f53288c.P1();
            }
        }

        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (CameraSettingsActivity.this.f53294k != null && !CameraSettingsActivity.this.f53294k.isDisposed()) {
                CameraSettingsActivity.this.f53294k.dispose();
            }
            if (bool.booleanValue()) {
                CameraSettingsActivity.this.f53294k = ze0.q.f1(3L, TimeUnit.SECONDS).M0(new a());
            }
        }
    }

    class c implements Observer<List<OrderInfo>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            CameraSettingsActivity cameraSettingsActivity = CameraSettingsActivity.this;
            cameraSettingsActivity.f53293i = Boolean.valueOf(cameraSettingsActivity.f53289d.X0(list));
        }
    }

    class d implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2 f53300a;

        d(TPMaterialDialogV2 tPMaterialDialogV2) {
            this.f53300a = tPMaterialDialogV2;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f53300a.dismiss();
        }
    }

    class e implements df0.g<DeviceCloudProductV2> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceCloudProductV2 deviceCloudProductV2) throws Exception {
            if (CameraSettingsActivity.this.f53289d.z0(deviceCloudProductV2)) {
                CameraSettingsActivity cameraSettingsActivity = CameraSettingsActivity.this;
                BillingDialogActivity.fh(cameraSettingsActivity, com.tplink.libbaseui.base.utils.v.k(com.tplink.iot.Utils.iot.m.o(cameraSettingsActivity.f53287b), CameraSettingsActivity.this.f53291f));
            } else if (CameraSettingsActivity.this.f53293i.booleanValue()) {
                BillingDialogActivity.fh(CameraSettingsActivity.this, com.tplink.libbaseui.base.utils.v.D());
            } else {
                CameraSettingsActivity cameraSettingsActivity2 = CameraSettingsActivity.this;
                BillingDialogActivity.fh(cameraSettingsActivity2, com.tplink.libbaseui.base.utils.v.k(com.tplink.iot.Utils.iot.m.o(cameraSettingsActivity2.f53287b), CameraSettingsActivity.this.f53291f));
            }
        }
    }

    class f implements Observer<List<OrderInfo>> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            CameraSettingsActivity.this.f53289d.d1().removeObserver(this);
            if (CameraSettingsActivity.this.f53289d.X0(list)) {
                BillingDialogActivity.fh(CameraSettingsActivity.this.f53290e, com.tplink.libbaseui.base.utils.v.D());
            } else {
                BillingDialogActivity.fh(CameraSettingsActivity.this.f53290e, com.tplink.libbaseui.base.utils.v.x(CameraSettingsActivity.this.f53288c.n0(), CameraSettingsActivity.this.f53291f));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ai(com.tplink.libtpmediaother.database.model.c cVar) {
        if (cVar == null || TextUtils.isEmpty(cVar.j())) {
            this.f53288c.f59984y2.set(false);
            this.f53286a.f26464i.setImageResource(2131235323);
        } else {
            this.f53288c.f59984y2.set(true);
            com.bumptech.glide.c.u(getApplication()).v(vv.d.a(cVar.j())).I0(this.f53286a.f26464i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bi() {
        this.f53288c.N1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j Ci(boolean z11) {
        if (z11) {
            this.f53288c.k0(this.f53287b);
        } else {
            this.f53288c.Q1();
        }
        return pf0.j.f86523a;
    }

    public static void Di(Context context, String str, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) CameraSettingsActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra(IoTSubDevice.STATUS_ONLINE, z11);
        context.startActivity(intent);
    }

    public static void Ei(Context context, String str, boolean z11, boolean z12) {
        Intent intent = new Intent(context, (Class<?>) CameraSettingsActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra(IoTSubDevice.STATUS_ONLINE, z12);
        intent.putExtra("video_play", z11);
        context.startActivity(intent);
    }

    private void Gi() {
        this.f53292g.c(com.tplink.iot.Utils.iot.m.f(this.f53287b, true, ComponentType.BLOCK_ZONE, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.b2
            @Override // h80.b
            public final void a(Object obj) {
                this.f54093a.ui((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.c2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54156a.vi((Integer) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.d2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54170a.wi((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hi() {
        z70.o.p(this.f53287b, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.a2
            @Override // h80.b
            public final void a(Object obj) {
                this.f53799a.Ai((com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    private void Ii() {
        if (this.f53288c.f59979x2.get()) {
            this.f53288c.A0();
        } else {
            this.f53288c.T4.set(false);
            this.f53288c.C0();
        }
    }

    private void Ji() {
        new UniversalDialog.a().r(getString(R.string.device_setting_reboot_tips)).t(getString(R.string.common_cancel)).v(getString(R.string.device_setting_reboot)).n(true).w(getResources().getColor(R.color.common_iot_red)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.z1
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f54836a.Bi();
            }
        }).m().show(getSupportFragmentManager(), "");
    }

    private void Ki() {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f53287b).getCameraDevice();
        final boolean z11 = cameraDevice == null || cameraDevice.isUserRoleTypeDevice();
        com.tplink.iot.devicecommon.utils.c.b(cameraDevice != null ? cameraDevice.getDeviceId() : "", getSupportFragmentManager(), new yf0.a() { // from class: com.tplink.iot.view.ipcamera.setting.e2
            @Override // yf0.a
            public final Object invoke() {
                return this.f54190a.Ci(z11);
            }
        });
    }

    private void Uh() {
        this.f53286a.A.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54481a.Xh(view);
            }
        });
        this.f53286a.f26483v1.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54494a.Yh(view);
            }
        });
        this.f53286a.M1.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54508a.Zh(view);
            }
        });
        this.f53286a.V2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54611a.ai(view);
            }
        });
    }

    private void Vh() {
        tq.b.b(this.f53288c.f59976w5, new yf0.a() { // from class: com.tplink.iot.view.ipcamera.setting.g2
            @Override // yf0.a
            public final Object invoke() {
                return this.f54341a.ci();
            }
        });
    }

    private void Wh() {
        this.f53288c.V1.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.r1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54625a.ji((p20.a) obj);
            }
        });
        this.f53288c.f59920b2.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.s1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54676a.ki((Boolean) obj);
            }
        });
        this.f53288c.f59935i2.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.t1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ((Boolean) obj).booleanValue();
            }
        });
        this.f53288c.Z.observe(this, new b());
        this.f53288c.f59970v2.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.v1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54760a.ei((String) obj);
            }
        });
        this.f53288c.f59951p2.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.w1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54788a.fi((Boolean) obj);
            }
        });
        this.f53289d.d1().observe(this, new c());
        g80.i.d(this.f53288c.f59983y1, this, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.x1
            @Override // h80.b
            public final void a(Object obj) {
                this.f54805a.gi((String) obj);
            }
        });
        this.f53288c.W1(this);
        this.f53288c.M1.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.y1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54823a.hi((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Xh(View view) {
        if (!this.f53288c.f59919b1.get()) {
            this.f53288c.H1();
            return;
        }
        this.f53288c.f59955q.set(!r2.get());
        Toast.makeText(this, R.string.camera_share_tip_no_permission, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yh(View view) {
        if (!this.f53288c.f59919b1.get()) {
            this.f53288c.I1();
            return;
        }
        this.f53288c.f59958r.set(!r2.get());
        Toast.makeText(this, R.string.camera_share_tip_no_permission, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zh(View view) {
        if (!this.f53288c.f59919b1.get()) {
            this.f53288c.G1();
            return;
        }
        this.f53288c.f59948p.set(!r2.get());
        Toast.makeText(this, R.string.camera_share_tip_no_permission, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ai(View view) {
        if (this.f53288c.f59919b1.get()) {
            this.f53288c.f59945o.set(!r4.get());
            Toast.makeText(this, R.string.camera_share_tip_no_permission, 0).show();
        } else {
            if (this.f53288c.f59945o.get()) {
                this.f53288c.w0(this, this.f53287b);
            } else {
                this.f53288c.v0(this, this.f53287b);
            }
            this.f53288c.f59945o.set(this.f53286a.f26485v3.isChecked());
            uo.z.E(this.f53287b, !this.f53288c.f59945o.get(), (int) this.f53288c.q0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void bi() {
        this.f53286a.f26490y.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j ci() {
        runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.i2
            @Override // java.lang.Runnable
            public final void run() {
                this.f54412a.bi();
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ei(String str) {
        if (!this.f53288c.E0()) {
            if (str == null) {
                this.f53288c.Q.set(null);
                return;
            } else {
                this.f53288c.Q.set(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(Integer.parseInt(str))));
                return;
            }
        }
        if (TextUtils.isEmpty(str) || Integer.parseInt(str) <= 2) {
            this.f53288c.Q.set(String.format(TimeModel.NUMBER_FORMAT, 1));
        } else {
            this.f53288c.Q.set(String.format(TimeModel.NUMBER_FORMAT, 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fi(Boolean bool) {
        String value = this.f53288c.f59970v2.getValue();
        if (value == null || TextUtils.isEmpty(value)) {
            return;
        }
        if (!this.f53288c.E0()) {
            this.f53288c.Q.set(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(Integer.parseInt(value))));
        } else if (Integer.parseInt(value) > 2) {
            this.f53288c.Q.set(String.format(TimeModel.NUMBER_FORMAT, 2));
        } else {
            this.f53288c.Q.set(String.format(TimeModel.NUMBER_FORMAT, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gi(String str) {
        TSnackbar.y(this, str, 3000).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hi(Boolean bool) {
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ii() {
        DetectionSettingActivity.sh(this, this.f53287b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ji(p20.a aVar) {
        if (aVar == null) {
            return;
        }
        String str = (String) aVar.a();
        if ("empty".equals(str)) {
            qb0.a.f("CameraSettingsActivity", "record schedule is empty!!!");
            this.f53288c.T1();
            return;
        }
        if ("both".equals(str) && !this.f53288c.z0()) {
            qb0.a.f("CameraSettingsActivity", "record schedule has both detect and record!!!");
            new UniversalDialog.a().r(getString(R.string.device_setting_detetion_close_msg_v2)).v(getString(R.string.video_control_detection_enable)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.h2
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f54354a.ii();
                }
            }).m().show(getSupportFragmentManager(), "");
        } else {
            if (!"detect".equals(str) || this.f53288c.z0()) {
                return;
            }
            qb0.a.f("CameraSettingsActivity", "record schedule has detect only!!!");
            DetectionCloseDialog detectionCloseDialog = new DetectionCloseDialog();
            detectionCloseDialog.Tc(new a(detectionCloseDialog));
            detectionCloseDialog.show(getSupportFragmentManager(), "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ki(Boolean bool) {
        if (bool.booleanValue()) {
            TrialDialogActivity.gh(this, com.tplink.libbaseui.base.utils.v.p());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void li(Boolean bool) {
        this.f53288c.T4.set(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mi(Integer num) throws Exception {
        this.f53288c.D0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void ni(Throwable th2) throws Exception {
        qb0.a.f("CameraSettingsActivity", Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oi(Boolean bool) {
        this.f53288c.T4.set(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pi(Integer num) throws Exception {
        this.f53288c.G0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void qi(Throwable th2) throws Exception {
        qb0.a.f("CameraSettingsActivity", Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ri(Boolean bool) throws Exception {
        this.f53288c.T4.set(false);
        this.f53288c.f59958r.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void si(TPMaterialDialogV2 tPMaterialDialogV2, View view) {
        TimezoneActivity.qh(this, this.f53288c.Y4.getParentDeviceIDMD5(), true);
        tPMaterialDialogV2.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ti(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ui(Boolean bool) {
        this.f53288c.T4.set(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vi(Integer num) throws Exception {
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            TrialDialogActivity.gh(this, com.tplink.libbaseui.base.utils.v.y(this.f53288c.n0(), this.f53291f));
            uo.z.o(ac0.a.h(this.f53288c.n0()));
        } else if (iIntValue == 2) {
            Intent intent = new Intent(this, (Class<?>) PrivacyMaskActivity.class);
            intent.putExtra("device_id_md5", this.f53287b);
            startActivity(intent);
        } else if (iIntValue != 3) {
            BillingDialogActivity.fh(this, com.tplink.libbaseui.base.utils.v.x(this.f53288c.n0(), this.f53291f));
        } else {
            Fi();
            uo.z.n(ac0.a.h(this.f53288c.n0()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wi(Throwable th2) throws Exception {
        if (th2 instanceof IoTCloudException) {
            BillingDialogActivity.fh(this, com.tplink.libbaseui.base.utils.v.x(this.f53288c.n0(), this.f53291f));
        } else {
            TSnackbar.x(this, R.string.common_operation_failed, -1).O();
        }
        qb0.a.f("CameraSettingsActivity", Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xi(Boolean bool) {
        this.f53288c.T4.set(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yi(Integer num) throws Exception {
        this.f53288c.D0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zi(Throwable th2) throws Exception {
        qb0.a.f("CameraSettingsActivity", Log.getStackTraceString(th2));
    }

    public void Fi() {
        this.f53289d.d1().observe(this, new f());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            this.f53292g.c(com.tplink.iot.Utils.iot.m.z(this.f53287b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.f2
                @Override // h80.b
                public final void a(Object obj) {
                    this.f54206a.li((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.j2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f54427a.mi((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.k2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    CameraSettingsActivity.ni((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        } else if (i11 == 1346) {
            this.f53292g.c(com.tplink.iot.Utils.iot.m.z(this.f53287b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.l2
                @Override // h80.b
                public final void a(Object obj) {
                    this.f54453a.oi((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.m2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f54468a.pi((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.n2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    CameraSettingsActivity.qi((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        } else {
            if (i11 != 12580 || this.f53288c.z0()) {
                return;
            }
            this.f53288c.T4.set(true);
            this.f53288c.l0().M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.o2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f54495a.ri((Boolean) obj);
                }
            });
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ALCameraDevice aLCameraDevice;
        int id2 = view.getId();
        if (this.f53288c.f59919b1.get() && id2 != R.id.main_info && id2 != R.id.unbind && id2 != R.id.camera_feedback) {
            Toast.makeText(this, R.string.camera_share_tip_no_permission, 0).show();
        }
        switch (view.getId()) {
            case R.id.advanced_item /* 2131362038 */:
                Intent intent = new Intent(this, (Class<?>) AdvancedSettingActivity.class);
                intent.putExtra("device_id_md5", this.f53287b);
                startActivity(intent);
                break;
            case R.id.anti_theft_setting_config /* 2131362116 */:
                AntiTheftFunctionActivity.nh(this, this.f53287b, 3);
                break;
            case R.id.auto_reboot /* 2131362153 */:
                AutoRebootActivity.th(this, this.f53287b);
                break;
            case R.id.camera_feedback /* 2131362798 */:
                ArrayList arrayList = new ArrayList();
                ArrayList<String> arrayList2 = new ArrayList<>();
                ALCameraDevice aLCameraDevice2 = this.f53288c.Y4;
                if (aLCameraDevice2 != null) {
                    arrayList.add(aLCameraDevice2);
                    arrayList2.add(this.f53288c.Y4.getDeviceId());
                }
                String strC = kt.d.c(this, arrayList, getString(R.string.iot_camera));
                Intent intent2 = new Intent(this, (Class<?>) FeedBackWebActivity.class);
                intent2.putExtra("feed_back_faq_params", strC);
                intent2.putStringArrayListExtra("feed_back_faq_devices", arrayList2);
                startActivity(intent2);
                break;
            case R.id.charging_privacy_mode_item /* 2131362974 */:
                ChargingPrivacyModeActivity.oh(this, this.f53287b, 3);
                break;
            case R.id.cloud_item /* 2131363121 */:
                uo.z.r(this.f53287b);
                com.tplink.iot.Utils.iot.m.n(this.f53287b, true).R0(jf0.a.c()).o0(bf0.a.a()).G(new e()).L0();
                break;
            case R.id.detection /* 2131363493 */:
                DetectionSettingActivity.sh(this, this.f53287b);
                break;
            case R.id.doorbell_ring_call_config /* 2131363755 */:
                DoorbellCallActivity.gh(this, this.f53287b);
                break;
            case R.id.doorbell_ring_setting_config /* 2131363757 */:
                DoorbellRingActivity.ph(this, this.f53287b, 3);
                break;
            case R.id.flood_light_item /* 2131364176 */:
                gotoActivityByDeviceIdMD5(FloodLightSettingActivity.class, this.f53287b);
                break;
            case R.id.infrared_night_vision /* 2131364589 */:
            case R.id.night_vision /* 2131366682 */:
                NightVisionModeActivity.INSTANCE.a(this, this.f53287b);
                break;
            case R.id.install_guide /* 2131364602 */:
                if (!this.f53288c.f59952p3.get()) {
                    ALCameraDevice aLCameraDevice3 = this.f53288c.Y4;
                    if (aLCameraDevice3 != null) {
                        if (!vv.c.R(DeviceModel.fromValue(aLCameraDevice3.getDeviceModel()))) {
                            CameraInstallGuideActivity.rh(this, this.f53287b, false);
                        } else {
                            CameraC720InstallGuideActivity.rh(this, this.f53288c.Y4.getDeviceModel(), false);
                        }
                    }
                } else {
                    startActivity(SubCameraInstallGuideActivity.vh(this, this.f53287b, false));
                }
                break;
            case R.id.item_connected_hub /* 2131364698 */:
                uo.h.n(this.f53287b);
                gotoActivityByDeviceIdMD5(ConnectHubInfoActivity.class, this.f53287b);
                break;
            case R.id.item_user_manual /* 2131364902 */:
                AboutWebActivity.lh(this, this.f53288c.f59976w5);
                break;
            case R.id.layout_batcam_white_light_config /* 2131365618 */:
                gotoActivityByDeviceIdMD5(WhiteLampBrightnessConfigActivity.class, this.f53287b);
                break;
            case R.id.light_night /* 2131365970 */:
                SmartNightLightActivity.ih(this, this.f53287b);
                break;
            case R.id.location_offline /* 2131366311 */:
            case R.id.location_online /* 2131366312 */:
                if (this.f53288c.f59979x2.get()) {
                    ALCameraDevice aLCameraDevice4 = this.f53288c.Y4;
                    if (aLCameraDevice4 == null || !aLCameraDevice4.isFirmwareSupportIoTCloud()) {
                        LocationSettingActivity.jh(this, this.f53287b, this.f53288c.f59918b.get());
                    } else if (this.f53288c.f59922c.get()) {
                        IoTSettingLocationSelectActivity.mh(this, this.f53288c.n0());
                    }
                }
                break;
            case R.id.main_info /* 2131366363 */:
                Intent intent3 = new Intent(this, (Class<?>) DeviceDetailInfoActivity.class);
                intent3.putExtra("device_id_md5", this.f53287b);
                intent3.putExtra(IoTSubDevice.STATUS_ONLINE, this.f53288c.f59979x2.get());
                startActivity(intent3);
                break;
            case R.id.nv_battery_clips_setting_config /* 2131366752 */:
                gotoActivityByDeviceIdMD5(BatteryClipsSettingActivity.class, this.f53287b);
                break;
            case R.id.nv_battery_setting_config /* 2131366753 */:
                BatterySettingActivity.ph(this, this.f53287b);
                break;
            case R.id.nv_white_lamp_config /* 2131366756 */:
                gotoActivityByDeviceIdMD5(WhiteLampConfigActivity.class, this.f53287b);
                break;
            case R.id.nv_white_lamp_config_v3 /* 2131366757 */:
                gotoActivityByDeviceIdMD5(WhiteLampConfigActivityV3.class, this.f53287b);
                break;
            case R.id.offline_unbind /* 2131366765 */:
            case R.id.unbind /* 2131370304 */:
                Ki();
                break;
            case R.id.patrol_mode_setting_content /* 2131366923 */:
                PatrolModeActivity.sh(this, this.f53287b, 3);
                break;
            case R.id.privacy_mask_item /* 2131367183 */:
                Gi();
                break;
            case R.id.recording_schedule /* 2131367432 */:
                ScheduleSettingActivity.xh(this, this.f53287b);
                break;
            case R.id.restart /* 2131367534 */:
                Ji();
                break;
            case R.id.sdcard /* 2131367892 */:
                SdCardStatus sdCardStatusR0 = this.f53288c.r0();
                if (SdCardStatus.FORMATTING.getRaw().equals(sdCardStatusR0 == null ? null : sdCardStatusR0.getRaw())) {
                    this.f53288c.K1(R.string.device_setting_formatting);
                } else if (!TextUtils.isEmpty(this.f53288c.W.get()) && com.tplink.iot.Utils.iot.m.M(this.f53287b)) {
                    Intent intent4 = new Intent(this, (Class<?>) ChildCamAndHubStoreManageActivity.class);
                    intent4.putExtra("device_id_md5", this.f53287b);
                    startActivity(intent4);
                } else if (!TextUtils.isEmpty(this.f53288c.W.get())) {
                    Intent intent5 = new Intent(this, (Class<?>) StoreManageActivity.class);
                    intent5.putExtra("device_id_md5", this.f53287b);
                    startActivity(intent5);
                }
                break;
            case R.id.share_item /* 2131368044 */:
                ShareDeviceUserListActivity.uh(this, this.f53287b);
                break;
            case R.id.timezone /* 2131368691 */:
                if (!this.f53288c.f59952p3.get() && this.f53288c.F0()) {
                    TimezoneActivity.ph(this, this.f53287b);
                    break;
                } else if (this.f53288c.f59952p3.get() && (aLCameraDevice = this.f53288c.Y4) != null && aLCameraDevice.getParentDeviceIDMD5() != null) {
                    TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
                    final TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
                    builder.j(getString(R.string.camera_setting_timezone)).o(R.string.action_go_to_change, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.ipcamera.setting.m1
                        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                        public final void onClick(View view2) {
                            this.f54466a.si(tPMaterialDialogV2Create, view2);
                        }
                    }).m(R.string.common_cancel, new d(tPMaterialDialogV2Create)).g(8, 0).setCancelable(false).c(false).create();
                    tPMaterialDialogV2Create.show();
                    break;
                }
                break;
            case R.id.video_quality /* 2131370387 */:
                if (this.f53288c.G4.get()) {
                    gotoActivityByDeviceIdMD5(SmartHLVideoQualityActivity.class, this.f53287b);
                } else if (this.f53288c.F4.get()) {
                    mw.i.a(this, this.f53287b);
                }
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f53290e = this;
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53287b = stringExtra;
        this.f53291f = com.tplink.iot.Utils.iot.m.r(stringExtra);
        ActivityDeviceSettingNewIpcBinding activityDeviceSettingNewIpcBinding = (ActivityDeviceSettingNewIpcBinding) DataBindingUtil.setContentView(this, R.layout.activity_device_setting_new_ipc);
        this.f53286a = activityDeviceSettingNewIpcBinding;
        activityDeviceSettingNewIpcBinding.setLifecycleOwner(this);
        this.f53288c = (DeviceSettingNewViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f53287b)).get(DeviceSettingNewViewModel.class);
        this.f53289d = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f53286a.e(this.f53288c);
        this.f53286a.d(this);
        setSupportActionBar(this.f53286a.f26492y2);
        this.f53286a.f26492y2.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54426a.ti(view);
            }
        });
        this.f53288c.f59979x2.set(getIntent().getBooleanExtra(IoTSubDevice.STATUS_ONLINE, false));
        this.f53288c.V4.set(getIntent().getBooleanExtra("video_play", false));
        this.f53288c.T4.set(true);
        new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.u1
            @Override // java.lang.Runnable
            public final void run() {
                this.f54745a.Hi();
            }
        }, 1000L);
        Wh();
        this.f53288c.D0(false);
        Uh();
        com.tplink.libbaseui.base.utils.r.a().c(this);
        Vh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.tplink.libbaseui.base.utils.r.a().d(this);
        io.reactivex.disposables.a aVar = this.f53292g;
        if (aVar != null) {
            aVar.dispose();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (16908332 != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return false;
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.f53288c.p0();
        this.f53288c.O1();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        Ii();
        this.f53288c.u0().postValue(this.f53288c.u0().getValue());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        io.reactivex.disposables.b bVar = this.f53288c.U4;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // com.tplink.libbaseui.base.utils.r.a
    public void z8() {
        this.f53292g.c(com.tplink.iot.Utils.iot.m.z(this.f53287b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.p2
            @Override // h80.b
            public final void a(Object obj) {
                this.f54509a.xi((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.k1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54440a.yi((Integer) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.l1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                CameraSettingsActivity.zi((Throwable) obj);
            }
        }));
    }
}
