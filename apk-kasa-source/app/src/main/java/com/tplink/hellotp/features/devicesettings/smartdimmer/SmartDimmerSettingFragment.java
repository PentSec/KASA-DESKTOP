package com.tplink.hellotp.features.devicesettings.smartdimmer;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import gh.b;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartDimmerSettingFragment extends AbstractSmartDimmerSettingFragment {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private gh.a f17207b1;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) SmartDimmerSettingFragment.this).f15819r.jf(SmartDimmerConfigurationFragment.Sd(((AbstractDeviceSettingFragment) SmartDimmerSettingFragment.this).f15814i), SmartDimmerConfigurationFragment.f17191x);
        }
    }

    public static SmartDimmerSettingFragment tf(Bundle bundle) {
        SmartDimmerSettingFragment smartDimmerSettingFragment = new SmartDimmerSettingFragment();
        smartDimmerSettingFragment.setArguments(bundle);
        return smartDimmerSettingFragment;
    }

    private void wf(View view) {
        DeviceContext deviceContext = this.f15814i;
        if (deviceContext == null || !DeviceRegistry.SmartPlug.KS230.equals(deviceContext.getModel()) || td0.b.f0(this.f15814i)) {
            return;
        }
        view.findViewById(i.led_switch_header).setVisibility(8);
        ((TextView) view.findViewById(i.tv_switch_message)).setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment
    protected int Ed() {
        DeviceContext deviceContext = this.f15814i;
        return (deviceContext == null || !DeviceRegistry.SmartPlug.KS230.equals(deviceContext.getModel())) ? j.fragment_smart_dimmer_setting : j.fragment_smart_three_way_dimmer_setting;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.AbstractSmartDimmerSettingFragment, com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, on.b
    public void X() {
        super.X();
        if (getPresenter() != 0) {
            W0(true);
            ((c) getPresenter()).F(this.f15814i);
            ((c) getPresenter()).u(this.f15814i);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.AbstractSmartDimmerSettingFragment, com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        gh.a aVar = new gh.a(view.findViewById(i.view_row_dimmer_configuration));
        this.f17207b1 = aVar;
        aVar.a(new b.C0502b().o(getString(p.smart_dimmer_configuration_title)).p(new a()).n());
        wf(view);
    }
}
