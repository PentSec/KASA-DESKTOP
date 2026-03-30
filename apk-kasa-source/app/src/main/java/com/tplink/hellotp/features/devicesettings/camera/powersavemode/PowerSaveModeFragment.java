package com.tplink.hellotp.features.devicesettings.camera.powersavemode;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.PowerSaveModeType;
import pn.d;
import u7.i;
import u7.j;
import uf.a;
import uf.b;
import uf.c;

/* JADX INFO: loaded from: classes3.dex */
public class PowerSaveModeFragment extends AbstractMvpFragment<b, a> implements b, d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f16548o = "PowerSaveModeFragment";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f16549p = PowerSaveModeFragment.class.getSimpleName() + "KEY_DEVICE_ID";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    PowerSaveModeControlView f16550i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f16551k;

    private void Dd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f16549p;
            if (arguments.containsKey(str)) {
                this.f16551k = this.f21517a.c().z(getArguments().getString(str));
            }
        }
    }

    public static PowerSaveModeFragment Ed(DeviceContext deviceContext) {
        PowerSaveModeFragment powerSaveModeFragment = new PowerSaveModeFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f16549p, deviceContext.getDeviceId());
        powerSaveModeFragment.setArguments(bundle);
        return powerSaveModeFragment;
    }

    private void f1(boolean z11) {
        if (!Zc() || getActivity() == null) {
            return;
        }
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), ln.b.f82009a, true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        return new c(zd0.a.t(this.f21517a), this.f16551k);
    }

    @Override // uf.b
    public void a(String str) {
        if (!Zc() || getView() == null) {
            return;
        }
        f1(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // uf.b
    public void of(PowerSaveModeType powerSaveModeType) {
        f1(false);
        this.f16550i.setPowerSaveModeType(powerSaveModeType);
    }

    @Override // pn.d
    public boolean onBackPressed() {
        PowerSaveModeType powerSaveModeType = this.f16550i.getPowerSaveModeType();
        if (powerSaveModeType == null || this.f16551k == null) {
            return false;
        }
        getPresenter().S2(powerSaveModeType);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Dd();
        return layoutInflater.inflate(j.fragment_power_save_mode_setting, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f16551k != null) {
            getPresenter().g5();
        }
        this.f16550i = (PowerSaveModeControlView) view.findViewById(i.power_save_mode_control);
        gd(true);
        f1(true);
    }
}
