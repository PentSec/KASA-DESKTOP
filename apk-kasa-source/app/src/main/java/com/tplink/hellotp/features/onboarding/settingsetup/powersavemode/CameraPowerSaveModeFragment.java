package com.tplink.hellotp.features.onboarding.settingsetup.powersavemode;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.camera.impl.PowerSaveModeType;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CameraPowerSaveModeFragment extends AbstractMvpFragment<rk.b, rk.a> implements rk.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f19471r = "CameraPowerSaveModeFragment";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected static final String f19472s = CameraPowerSaveModeFragment.class.getSimpleName() + "_EXTRA_KEY_DEVICE_CONTEXT";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f19473i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f19474k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f19475o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f19476p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f19477q = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CameraPowerSaveModeFragment.this.f1(true);
            CameraPowerSaveModeFragment.this.getPresenter().N7(PowerSaveModeType.AUTO, CameraPowerSaveModeFragment.this.f19474k);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CameraPowerSaveModeFragment.this.f1(true);
            CameraPowerSaveModeFragment.this.getPresenter().N7(PowerSaveModeType.OFF, CameraPowerSaveModeFragment.this.f19474k);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CameraPowerSaveModeFragment.this.getActivity() == null) {
                return;
            }
            CameraPowerSaveModeFragment.this.getActivity().onBackPressed();
        }
    }

    @Nullable
    private DeviceContext Gd() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return null;
        }
        String str = f19472s;
        if (!arguments.containsKey(str)) {
            return null;
        }
        String string = arguments.getString(str, "");
        if (TextUtils.a(string)) {
            return null;
        }
        return (DeviceContext) Utils.C(string, DeviceContextImpl.class);
    }

    private void Ld() {
        com.tplink.hellotp.features.onboarding.settingsetup.a aVar = this.f19473i;
        if (aVar != null) {
            aVar.a(this.f19474k);
        }
    }

    public static CameraPowerSaveModeFragment Od(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString(f19472s, Utils.A0(deviceContext));
        CameraPowerSaveModeFragment cameraPowerSaveModeFragment = new CameraPowerSaveModeFragment();
        cameraPowerSaveModeFragment.setArguments(bundle);
        return cameraPowerSaveModeFragment;
    }

    private int Sd() {
        String model = this.f19474k.getModel();
        model.hashCode();
        return !model.equals(DeviceRegistry.IPCamera.KC310) ? h.ic_power_save_mode_artwork_kc300 : h.ic_power_save_mode_artwork_kc310;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            ln.b.b((AppCompatActivity) getActivity(), ln.b.f82009a);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public rk.a i1() {
        return new rk.c(zd0.a.t(this.f21517a));
    }

    @Override // rk.b
    public void F3() {
        Ld();
    }

    public void Wd(com.tplink.hellotp.features.onboarding.settingsetup.a aVar) {
        this.f19473i = aVar;
    }

    @Override // rk.b
    public void h0() {
        f1(false);
    }

    @Override // rk.b
    public void ke(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        Snackbar.make(getView(), str, 0).show();
        Ld();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_with_background_image_template, viewGroup, false);
        this.f19474k = Gd();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        new xk.a(view).d(new b.C0802b().f0(getString(p.battery_camera_power_save_mode_title)).c0(getString(p.battery_camera_power_save_mode_text)).V(getString(p.battery_camera_power_save_mode_button)).L(getString(p.button_not_now)).G(Sd()).T(this.f19475o).J(this.f19476p).R(this.f19477q).S(h.ic_arrow_back).E());
    }
}
