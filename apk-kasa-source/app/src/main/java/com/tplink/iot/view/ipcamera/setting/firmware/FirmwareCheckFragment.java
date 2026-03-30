package com.tplink.iot.view.ipcamera.setting.firmware;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentFirmwareCheckBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.FirmwareCheckViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.net.CameraException;
import df0.g;
import io.reactivex.disposables.a;

/* JADX INFO: loaded from: classes5.dex */
public class FirmwareCheckFragment extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FirmwareCheckViewModel f54229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FirmwareUpdateNewIpcActivity f54230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FragmentFirmwareCheckBinding f54231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f54232f = new a();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yc(LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        qb0.a.d("FirmwareManager", "Firmware CheckFragment Check Success");
        if (latestFirmwareInfo.getVersion() != null) {
            this.f54230d.lh(1);
        } else {
            gd(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(Throwable th2) throws Exception {
        qb0.a.d("FirmwareManager", "Firmware CheckFragment Check Fail");
        if (!(th2 instanceof CameraException) || ((CameraException) th2).getErrorCode() == -51219) {
            TSnackbar.z(TSnackbar.t(this), R.string.onboarding_new_ipc_network_unstable, -1).O();
        }
        th2.printStackTrace();
        gd(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cd(View view) {
        this.f54230d.finish();
    }

    private void gd(int i11) {
        this.f54229c.f60045d.set(i11);
        if (i11 == 1) {
            this.f54229c.f60043b.set(getString(R.string.firmware_check));
            this.f54229c.f60044c.set(getString(R.string.firmware_checking));
            this.f54231e.f32848f.setImageResource(2131232947);
        } else if (i11 == 0) {
            this.f54229c.f60043b.set(getString(R.string.firmware_up_to_date));
            this.f54229c.f60044c.set(getString(R.string.firmware_check));
            this.f54231e.f32848f.setImageResource(2131232946);
        } else {
            this.f54229c.f60043b.set(getString(R.string.setting_firmware_version));
            this.f54229c.f60044c.set(getString(R.string.firmware_recheck));
            this.f54231e.f32848f.setImageResource(2131232945);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f54230d = (FirmwareUpdateNewIpcActivity) context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_firmware_check) {
            gd(1);
            this.f54232f.c(this.f54229c.t().R0(jf0.a.c()).o0(bf0.a.a()).N0(new g() { // from class: iw.f
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f79616a.Yc((LatestFirmwareInfo) obj);
                }
            }, new g() { // from class: iw.g
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f79617a.Zc((Throwable) obj);
                }
            }));
        } else if (view.getId() == R.id.item_auto_update) {
            FirmwareUpdateNewIpcActivity firmwareUpdateNewIpcActivity = this.f54230d;
            firmwareUpdateNewIpcActivity.gotoActivityByDeviceIdMD5(AutoUpdateSettingActivity.class, firmwareUpdateNewIpcActivity.eh());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FirmwareCheckViewModel firmwareCheckViewModel = (FirmwareCheckViewModel) ViewModelProviders.of(this.f54230d, new CameraViewModelFactory(this, this.f54230d.eh())).get(FirmwareCheckViewModel.class);
        this.f54229c = firmwareCheckViewModel;
        firmwareCheckViewModel.u();
        FragmentFirmwareCheckBinding fragmentFirmwareCheckBinding = (FragmentFirmwareCheckBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_firmware_check, viewGroup, false);
        this.f54231e = fragmentFirmwareCheckBinding;
        fragmentFirmwareCheckBinding.e(this.f54229c);
        this.f54231e.f32849g.setNavigationOnClickListener(new View.OnClickListener() { // from class: iw.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79618a.cd(view);
            }
        });
        this.f54231e.d(this);
        gd(0);
        return this.f54231e.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        FirmwareCheckViewModel firmwareCheckViewModel = this.f54229c;
        if (firmwareCheckViewModel != null) {
            firmwareCheckViewModel.C();
        }
    }
}
