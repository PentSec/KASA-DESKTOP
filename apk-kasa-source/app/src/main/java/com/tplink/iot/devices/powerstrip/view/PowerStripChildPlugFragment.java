package com.tplink.iot.devices.powerstrip.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.databinding.FragmentPowerStripChildPlugBinding;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libutility.enumerate.EnumDeviceType;
import lr.DetailBgOnStatus;

/* JADX INFO: loaded from: classes4.dex */
public class PowerStripChildPlugFragment extends PowerStripChildDeviceBaseFragment<FragmentPowerStripChildPlugBinding> {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseALIoTDevice baseALIoTDevice = PowerStripChildPlugFragment.this.f40714e;
            boolean z11 = baseALIoTDevice == null || !baseALIoTDevice.isDeviceOn();
            PowerStripChildPlugFragment.this.f40710a.a1().setValue(new DetailBgOnStatus(z.i(PowerStripChildPlugFragment.this.f40714e), z11, true));
            if (z11) {
                ((FragmentPowerStripChildPlugBinding) PowerStripChildPlugFragment.this.f40715f).f33854b.c();
            } else if (((FragmentPowerStripChildPlugBinding) PowerStripChildPlugFragment.this.f40715f).f33854b.b()) {
                ((FragmentPowerStripChildPlugBinding) PowerStripChildPlugFragment.this.f40715f).f33854b.d();
            }
            if (z.a(PowerStripChildPlugFragment.this.f40714e, EnumOverheatStatus.COOL_DOWN)) {
                ((FragmentPowerStripChildPlugBinding) PowerStripChildPlugFragment.this.f40715f).f33853a.setVisibility(8);
                z.o(PowerStripChildPlugFragment.this.f40714e.getDeviceId());
            }
            h0.a(PowerStripChildPlugFragment.this.getContext(), 200L);
            PowerStripChildPlugFragment.this.f40711b.z(z11);
            ((FragmentPowerStripChildPlugBinding) PowerStripChildPlugFragment.this.f40715f).f33853a.setVisibility(8);
        }
    }

    class b extends com.tplink.iot.view.quicksetup.base.b {
        b() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            new OverheatProtectionHelpFragment().show(PowerStripChildPlugFragment.this.getParentFragmentManager(), (String) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Rc(BaseALIoTDevice baseALIoTDevice) {
        this.f40714e = baseALIoTDevice;
        Yc(baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Tc(ThingUsage thingUsage) {
        this.f40710a.V0().postValue(thingUsage);
    }

    public static PowerStripChildPlugFragment Uc(String str, String str2) {
        PowerStripChildPlugFragment powerStripChildPlugFragment = new PowerStripChildPlugFragment();
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", str);
        bundle.putString("parent_device_id_md5", str2);
        powerStripChildPlugFragment.setArguments(bundle);
        return powerStripChildPlugFragment;
    }

    private void Vc() {
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33858f.setEnabled(true);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33853a.setVisibility(0);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33853a.setCardBackgroundColor(getResources().getColor(R.color.local_only_tip_bg));
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33857e.setImageResource(0);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33862o.setText(R.string.overheat_detail_cool_down);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33862o.setTextColor(getResources().getColor(R.color.text_cool_down));
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33856d.setImageResource(R.drawable.more_local_only);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33863p.setVisibility(8);
        this.f40710a.X0().postValue(Boolean.FALSE);
    }

    private void Wc() {
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33858f.setEnabled(false);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33861k.setText(R.string.overheat_detail_tip);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33853a.setVisibility(0);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33853a.setCardBackgroundColor(getResources().getColor(R.color.overheat_warning_bg));
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33857e.setImageResource(2131236119);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33862o.setText(R.string.overheat_detail_warning);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33862o.setTextColor(getResources().getColor(R.color.common_iot_red));
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33858f.setImageResource(R.mipmap.ic_plug_off_disabled);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33863p.setVisibility(8);
        this.f40710a.X0().postValue(Boolean.FALSE);
    }

    private void Yc(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        if (baseALIoTDevice.isUserRoleTypeDevice()) {
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33863p.setVisibility(4);
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33863p.setText("");
        } else {
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33863p.setVisibility(0);
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33863p.setText(z.g(EnumDeviceType.TAPO_PLUG.getDeviceType(), ((IoTPowerStripDevice) baseALIoTDevice.getLocalIoTDevice()).getPosition().intValue()));
        }
        if (baseALIoTDevice.isDeviceOn()) {
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33858f.setImageResource(R.mipmap.ic_plug_big_on);
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33860i.setText(R.string.common_on);
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33861k.setText(R.string.tap_turn_off);
        } else {
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33858f.setImageResource(R.mipmap.ic_plug_big_off);
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33860i.setText(R.string.common_off);
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33861k.setText(R.string.tap_turn_on);
        }
        if (z.a(baseALIoTDevice, EnumOverheatStatus.OVERHEATED)) {
            Wc();
        } else if (z.a(baseALIoTDevice, EnumOverheatStatus.COOL_DOWN)) {
            Vc();
        } else {
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33863p.setVisibility(0);
            ((FragmentPowerStripChildPlugBinding) this.f40715f).f33853a.setVisibility(8);
            this.f40710a.X0().postValue(Boolean.TRUE);
        }
        this.f40710a.a1().setValue(new DetailBgOnStatus(z.i(baseALIoTDevice), baseALIoTDevice.isDeviceOn(), false));
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment
    protected void Jc() {
        this.f40711b.s().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f40768a.Rc((BaseALIoTDevice) obj);
            }
        });
        this.f40711b.u().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f40769a.Tc((ThingUsage) obj);
            }
        });
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment
    protected int getLayoutId() {
        return R.layout.fragment_power_strip_child_plug;
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f40711b.t();
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33858f.setOnClickListener(new a());
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33853a.setOnClickListener(new b());
        ((FragmentPowerStripChildPlugBinding) this.f40715f).f33854b.setIsAutoStop(true);
        NextEventFeature.f(getViewLifecycleOwner(), ((PowerStripDetailActivity) requireActivity()).qi()).l(this.f40711b.v());
    }
}
