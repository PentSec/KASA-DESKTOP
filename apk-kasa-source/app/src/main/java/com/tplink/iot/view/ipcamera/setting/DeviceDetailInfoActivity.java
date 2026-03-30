package com.tplink.iot.view.ipcamera.setting;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityDeviceDetailInfoNewIpcBinding;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devices.iothub.exception.HubNeedUpgradeException;
import com.tplink.iot.view.ipcamera.setting.firmware.FirmwareUpdateNewIpcActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.DeviceDetailInfoViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceDetailInfoActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityDeviceDetailInfoNewIpcBinding f53336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceDetailInfoViewModel f53337b;

    private void mh() {
        if (!this.f53337b.f59892b.get()) {
            oh();
        } else if (this.f53337b.L()) {
            nh();
        } else {
            oh();
        }
    }

    private void nh() {
        this.f53337b.L.c(this.f53337b.z().H(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.k3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54441a.ph((io.reactivex.disposables.b) obj);
            }
        }).o0(bf0.a.a()).P(new df0.l() { // from class: com.tplink.iot.view.ipcamera.setting.l3
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f54454a.qh((Boolean) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.m3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54469a.rh((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.n3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54482a.sh((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.view.ipcamera.setting.o3
            @Override // df0.a
            public final void run() throws Exception {
                this.f54496a.th();
            }
        }).L0());
    }

    private void oh() {
        Intent intent = new Intent(this, (Class<?>) FirmwareUpdateNewIpcActivity.class);
        intent.putExtra("device_id_md5", this.f53337b.G());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(io.reactivex.disposables.b bVar) throws Exception {
        this.f53337b.I.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t qh(Boolean bool) throws Exception {
        return bool.booleanValue() ? ze0.q.L(new HubNeedUpgradeException()) : this.f53337b.A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            yh();
        } else {
            oh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(Throwable th2) throws Exception {
        if (th2 instanceof HubNeedUpgradeException) {
            zh();
        } else {
            qb0.a.g("DeviceDetailInfoActivity", th2, "checkUpdateConditionsForChildCamera error.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th() throws Exception {
        this.f53337b.I.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(com.tplink.libtpmediaother.database.model.c cVar) {
        if (cVar == null || TextUtils.isEmpty(cVar.j())) {
            this.f53337b.f59903r.set(false);
            this.f53336a.f26414d.setImageResource(2131235323);
        } else {
            this.f53337b.f59903r.set(true);
            com.bumptech.glide.c.u(getApplication()).v(vv.d.a(cVar.j())).I0(this.f53336a.f26414d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(View view) {
        String parentDeviceIDMD5 = this.f53337b.E() != null ? this.f53337b.E().getParentDeviceIDMD5() : null;
        if (TextUtils.isEmpty(parentDeviceIDMD5)) {
            return;
        }
        FirmwareUpdateNewIpcActivity.ih(this, parentDeviceIDMD5, false);
    }

    private void xh() {
        z70.o.p(this.f53337b.G(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.p3
            @Override // h80.b
            public final void a(Object obj) {
                this.f54510a.vh((com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    private void yh() {
        DeviceLowBatteryUtils.c(this);
    }

    private void zh() {
        com.tplink.iot.Utils.iot.v.o(this, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.ipcamera.setting.q3
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f54613a.wh(view);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (this.f53337b.B.get() && (id2 == R.id.camera_icon || id2 == R.id.camera_name || id2 == R.id.firmware_update)) {
            Toast.makeText(this, R.string.camera_share_tip_no_permission, 0).show();
        }
        switch (id2) {
            case R.id.camera_icon /* 2131362801 */:
                if (this.f53337b.f59905v.get()) {
                    LocationSettingActivity.jh(this, this.f53337b.G(), this.f53337b.f59906w.get());
                }
                break;
            case R.id.camera_name /* 2131362810 */:
                if (this.f53337b.f59905v.get()) {
                    Intent intent = new Intent(this, (Class<?>) DeviceNameEditorActivity.class);
                    intent.putExtra("device_id_md5", this.f53337b.G());
                    startActivity(intent);
                }
                break;
            case R.id.firmware_update /* 2131364084 */:
                if (this.f53337b.f59905v.get()) {
                    mh();
                }
                break;
            case R.id.signal_info /* 2131368066 */:
                this.f53337b.B();
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53336a = (ActivityDeviceDetailInfoNewIpcBinding) DataBindingUtil.setContentView(this, R.layout.activity_device_detail_info_new_ipc);
        DeviceDetailInfoViewModel deviceDetailInfoViewModel = (DeviceDetailInfoViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(DeviceDetailInfoViewModel.class);
        this.f53337b = deviceDetailInfoViewModel;
        this.f53336a.e(deviceDetailInfoViewModel);
        this.f53336a.d(this);
        this.f53336a.P.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.j3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54428a.uh(view);
            }
        });
        this.f53337b.f59905v.set(getIntent().getBooleanExtra(IoTSubDevice.STATUS_ONLINE, false));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f53337b.C();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f53337b.F();
        xh();
        if (this.f53337b.f59906w.get()) {
            com.tplink.iot.Utils.iot.m.Y(this, this.f53337b.E(), this.f53336a.f26424s);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }
}
