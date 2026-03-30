package com.tplink.iot.devices.powerstrip.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.databinding.FragmentPowerStripChildBulbBinding;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.widget.BulbPresetsView;
import com.tplink.libbaseui.base.widget.colorbulb.HorizontalVP2LightBulbView;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBgAnimView;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import java.util.ArrayList;
import java.util.List;
import lr.DetailBgOnStatus;

/* JADX INFO: loaded from: classes4.dex */
public class PowerStripChildBulbFragment extends PowerStripChildDeviceBaseFragment<FragmentPowerStripChildBulbBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    MutableLiveData<Integer> f40706g = new MutableLiveData<>();

    class a implements BulbPresetsView.c {
        a() {
        }

        @Override // com.tplink.libbaseui.base.widget.BulbPresetsView.c
        public void a(int i11) {
            PowerStripChildBulbFragment.this.f40711b.y(i11);
            ((PowerStripDetailActivity) PowerStripChildBulbFragment.this.requireActivity()).ri().setBrightness(i11);
        }
    }

    class b implements LightBulbView.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
        public void R7(boolean z11) {
            BaseALIoTDevice baseALIoTDevice = PowerStripChildBulbFragment.this.f40714e;
            boolean z12 = baseALIoTDevice == null || !baseALIoTDevice.isDeviceOn();
            PowerStripChildBulbFragment.this.f40710a.Z0().setValue(new DetailBgOnStatus(z.i(PowerStripChildBulbFragment.this.f40714e), z12, true));
            if (z.a(PowerStripChildBulbFragment.this.f40714e, EnumOverheatStatus.COOL_DOWN)) {
                ((FragmentPowerStripChildBulbBinding) PowerStripChildBulbFragment.this.f40715f).f33844c.setVisibility(8);
                z.o(PowerStripChildBulbFragment.this.f40714e.getDeviceId());
            }
            h0.a(PowerStripChildBulbFragment.this.getContext(), 200L);
            PowerStripChildBulbFragment.this.f40711b.z(z12);
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
        public void b5(int i11) {
            ((FragmentPowerStripChildBulbBinding) PowerStripChildBulbFragment.this.f40715f).f33842a.a(true, i11, false);
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
        public void wc(int i11, boolean z11) {
            PowerStripChildBulbFragment.this.f40711b.y(i11);
        }
    }

    class c extends com.tplink.iot.view.quicksetup.base.b {
        c() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            new OverheatProtectionHelpFragment().show(PowerStripChildBulbFragment.this.getParentFragmentManager(), (String) null);
        }
    }

    private List<Integer> Pc() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        arrayList.add(25);
        arrayList.add(50);
        arrayList.add(75);
        arrayList.add(100);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Rc(BaseALIoTDevice baseALIoTDevice) {
        this.f40714e = baseALIoTDevice;
        Wc(baseALIoTDevice);
    }

    public static PowerStripChildBulbFragment Tc(String str, String str2) {
        PowerStripChildBulbFragment powerStripChildBulbFragment = new PowerStripChildBulbFragment();
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", str);
        bundle.putString("parent_device_id_md5", str2);
        powerStripChildBulbFragment.setArguments(bundle);
        return powerStripChildBulbFragment;
    }

    private void Uc() {
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33843b.setSwitchEnabled(true);
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33844c.setVisibility(0);
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33844c.setCardBackgroundColor(getResources().getColor(R.color.local_only_tip_bg));
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33846e.setVisibility(8);
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33848g.setText(R.string.overheat_detail_cool_down);
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33848g.setTextColor(getResources().getColor(R.color.text_cool_down));
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33845d.setImageResource(R.drawable.more_local_only);
        this.f40710a.X0().postValue(Boolean.FALSE);
    }

    private void Vc() {
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33843b.setSwitchEnabled(false);
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33844c.setVisibility(0);
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33844c.setCardBackgroundColor(getResources().getColor(R.color.overheat_warning_bg));
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33846e.setVisibility(0);
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33848g.setText(R.string.overheat_detail_warning);
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33848g.setTextColor(getResources().getColor(R.color.common_iot_red));
        this.f40710a.X0().postValue(Boolean.FALSE);
    }

    private void Wc(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || !(baseALIoTDevice.getLocalIoTDevice() instanceof IoTPowerStripDevice)) {
            return;
        }
        IoTPowerStripDevice ioTPowerStripDevice = (IoTPowerStripDevice) baseALIoTDevice.getLocalIoTDevice();
        if (baseALIoTDevice.isDeviceOn()) {
            int iIntValue = ioTPowerStripDevice.getBrightness().intValue();
            this.f40706g.postValue(Integer.valueOf(iIntValue));
            ((FragmentPowerStripChildBulbBinding) this.f40715f).f33843b.setStatusAndBrightness(true, iIntValue, com.tplink.iot.Utils.iot.a.i());
        } else {
            ((FragmentPowerStripChildBulbBinding) this.f40715f).f33843b.setStatusAndBrightness(false, 0, getResources().getColor(R.color.common_iot_dark_black));
        }
        if (z.a(baseALIoTDevice, EnumOverheatStatus.OVERHEATED)) {
            Vc();
        } else if (z.a(baseALIoTDevice, EnumOverheatStatus.COOL_DOWN)) {
            Uc();
        } else {
            ((FragmentPowerStripChildBulbBinding) this.f40715f).f33844c.setVisibility(8);
            this.f40710a.X0().postValue(Boolean.TRUE);
        }
        this.f40710a.Z0().setValue(new DetailBgOnStatus(z.i(baseALIoTDevice), baseALIoTDevice.isDeviceOn(), false));
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33847f.d();
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment
    protected void Jc() {
        this.f40711b.s().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f40767a.Rc((BaseALIoTDevice) obj);
            }
        });
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment
    protected int getLayoutId() {
        return R.layout.fragment_power_strip_child_bulb;
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33847f.setPresets(Pc());
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33847f.setOnPresetItemCheckListener(new a());
        HorizontalVP2LightBulbView horizontalVP2LightBulbView = ((FragmentPowerStripChildBulbBinding) this.f40715f).f33843b;
        LightBgAnimView lightBgAnimViewRi = ((PowerStripDetailActivity) requireActivity()).ri();
        T t11 = this.f40715f;
        horizontalVP2LightBulbView.l(lightBgAnimViewRi, ((FragmentPowerStripChildBulbBinding) t11).f33847f, ((FragmentPowerStripChildBulbBinding) t11).f33842a);
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33843b.setOnBulbOperationListener(new b());
        NextEventFeature.f(getViewLifecycleOwner(), ((PowerStripDetailActivity) requireActivity()).qi()).l(this.f40711b.v());
        ((FragmentPowerStripChildBulbBinding) this.f40715f).f33844c.setOnClickListener(new c());
    }
}
