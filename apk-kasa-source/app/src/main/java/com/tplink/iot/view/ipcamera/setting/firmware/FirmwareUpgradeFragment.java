package com.tplink.iot.view.ipcamera.setting.firmware;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.databinding.FragmentFirmwareUpdateNewIpcBinding;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devices.iothub.exception.HubNeedUpgradeException;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.FirmwareUpdateViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import df0.g;
import df0.l;
import org.apache.commons.lang.b;
import p20.a;
import vv.f;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes5.dex */
public class FirmwareUpgradeFragment extends BaseFragment implements View.OnClickListener, f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FirmwareUpdateViewModel f54237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FirmwareUpdateNewIpcActivity f54238d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(a aVar) {
        Boolean bool = aVar != null ? (Boolean) aVar.a() : null;
        if (bool != null) {
            if (b.d(bool)) {
                this.f54237c.b0().A(new df0.a() { // from class: iw.o
                    @Override // df0.a
                    public final void run() throws Exception {
                        this.f79625a.yd();
                    }
                }).L0();
            } else {
                TSnackbar.z(TSnackbar.t(this), R.string.firmware_update_fail, -1).O();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cd(View view) {
        String parentDeviceIDMD5 = this.f54237c.F() != null ? this.f54237c.F().getParentDeviceIDMD5() : null;
        if (TextUtils.isEmpty(parentDeviceIDMD5)) {
            return;
        }
        FirmwareUpdateNewIpcActivity.ih(this.f54238d, parentDeviceIDMD5, false);
    }

    private void Dd() {
        DeviceLowBatteryUtils.c(this.f54238d);
    }

    private void Ed() {
        v.o(this.f54238d, new TPMaterialDialogV2.d() { // from class: iw.p
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f79626a.Cd(view);
            }
        });
    }

    private void Gd() {
        qb0.a.d("FirmwareUpgradeFragment", "startUpgrade");
        this.f54237c.f60055b.set(true);
        this.f54238d.kh(true);
        this.f54237c.Z();
    }

    private void kd() {
        if (this.f54237c.I()) {
            pd();
        } else {
            Gd();
        }
    }

    private void pd() {
        this.f54237c.B(this.f54237c.D().H(new g() { // from class: iw.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f79620a.qd((io.reactivex.disposables.b) obj);
            }
        }).o0(bf0.a.a()).P(new l() { // from class: iw.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f79621a.rd((Boolean) obj);
            }
        }).G(new g() { // from class: iw.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f79622a.sd((Boolean) obj);
            }
        }).E(new g() { // from class: iw.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f79623a.td((Throwable) obj);
            }
        }).A(new df0.a() { // from class: iw.n
            @Override // df0.a
            public final void run() throws Exception {
                this.f79624a.ud();
            }
        }).L0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(io.reactivex.disposables.b bVar) throws Exception {
        this.f54237c.f60064p.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t rd(Boolean bool) throws Exception {
        return bool.booleanValue() ? q.L(new HubNeedUpgradeException()) : this.f54237c.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sd(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            Dd();
        } else {
            Gd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void td(Throwable th2) throws Exception {
        if (th2 instanceof HubNeedUpgradeException) {
            Ed();
        } else {
            qb0.a.g("DeviceDetailInfoActivity", th2, "checkUpdateConditionsForChildCamera error.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ud() throws Exception {
        this.f54237c.f60064p.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd() throws Exception {
        this.f54238d.lh(0);
        this.f54238d.kh(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f54238d = (FirmwareUpdateNewIpcActivity) context;
    }

    @Override // android.view.View.OnClickListener, vv.f
    public void onClick(View view) {
        if (view.getId() == R.id.btn_firmware_update) {
            kd();
            this.f54237c.W();
        } else if (view.getId() == R.id.img_back) {
            this.f54238d.onBackPressed();
        } else if (view.getId() == R.id.item_auto_update) {
            FirmwareUpdateNewIpcActivity firmwareUpdateNewIpcActivity = this.f54238d;
            firmwareUpdateNewIpcActivity.gotoActivityByDeviceIdMD5(AutoUpdateSettingActivity.class, firmwareUpdateNewIpcActivity.eh());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f54237c = (FirmwareUpdateViewModel) ViewModelProviders.of(this.f54238d, new CameraViewModelFactory(this, this.f54238d.eh())).get(FirmwareUpdateViewModel.class);
        FragmentFirmwareUpdateNewIpcBinding fragmentFirmwareUpdateNewIpcBinding = (FragmentFirmwareUpdateNewIpcBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_firmware_update_new_ipc, viewGroup, false);
        fragmentFirmwareUpdateNewIpcBinding.e(this.f54237c);
        fragmentFirmwareUpdateNewIpcBinding.d(this);
        this.f54237c.f60065q.observe(getViewLifecycleOwner(), new Observer() { // from class: iw.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f79619a.Ad((p20.a) obj);
            }
        });
        fragmentFirmwareUpdateNewIpcBinding.f32864e.setText(this.f54237c.H() ? R.string.camera_hub_firmware_update_tip : R.string.firmware_update_tip);
        fragmentFirmwareUpdateNewIpcBinding.f32870p.setVisibility(this.f54238d.gh() ? 0 : 8);
        if (this.f54238d.fh()) {
            kd();
        }
        return fragmentFirmwareUpdateNewIpcBinding.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f54237c.f60066r.dispose();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        FirmwareUpdateViewModel firmwareUpdateViewModel = this.f54237c;
        if (firmwareUpdateViewModel != null) {
            firmwareUpdateViewModel.a0();
        }
    }
}
