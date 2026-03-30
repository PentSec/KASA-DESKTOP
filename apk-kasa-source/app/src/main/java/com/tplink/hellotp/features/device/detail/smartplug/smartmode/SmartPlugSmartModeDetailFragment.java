package com.tplink.hellotp.features.device.detail.smartplug.smartmode;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlAndSensorStateInteractorImpl;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartModeState;
import com.tplink.hellotp.features.device.detail.smartplug.base.AbstractSmartPlugDetailFragment;
import com.tplink.hellotp.util.y;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPlugSmartModeDetailFragment extends AbstractSmartPlugDetailFragment<b, a<b>> implements b {
    private View H;
    private SmartModeState I;

    public static SmartPlugSmartModeDetailFragment De(Bundle bundle) {
        SmartPlugSmartModeDetailFragment smartPlugSmartModeDetailFragment = new SmartPlugSmartModeDetailFragment();
        smartPlugSmartModeDetailFragment.setArguments(bundle);
        return smartPlugSmartModeDetailFragment;
    }

    private void Fe(SmartModeState smartModeState) {
        if (smartModeState != null && smartModeState.getSmartMode() != null && smartModeState.getSmartMode().isEnable() == 1) {
            if (!ie.b.c(getContext()).a("TAG_SMART_MODE_SENSOR_NEED_DETAIL_INDICATOR" + this.f14525y.getDeviceId()) && oc.a.u(smartModeState) != 0) {
                this.H.setVisibility(0);
                return;
            }
        }
        this.H.setVisibility(8);
    }

    private void xe() {
        ((a) getPresenter()).M(this.f14525y);
    }

    @Override // com.tplink.hellotp.features.device.detail.smartplug.base.AbstractSmartPlugDetailFragment, on.b
    public void X() {
        super.X();
        Fe(this.I);
    }

    @Override // com.tplink.hellotp.features.device.detail.smartplug.base.AbstractSmartPlugDetailFragment
    protected int de() {
        return j.fragment_smart_plug_with_smart_mode_detail;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        y.e(getActivity(), true);
        y.a(getActivity(), i.title_bar_view);
    }

    @Override // com.tplink.hellotp.features.device.detail.smartplug.base.AbstractSmartPlugDetailFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.button_smart) {
            SmartControlActivity.INSTANCE.a(getActivity(), this.f14525y);
        }
        super.onClick(view);
    }

    @Override // com.tplink.hellotp.features.device.detail.smartplug.base.AbstractSmartPlugDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        xe();
    }

    @Override // com.tplink.hellotp.features.device.detail.smartplug.base.AbstractSmartPlugDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(i.button_smart).setOnClickListener(this);
        this.H = view.findViewById(i.sensor_state_indicator);
    }

    @Override // com.tplink.hellotp.features.device.detail.smartplug.base.AbstractSmartPlugDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: ve, reason: merged with bridge method [inline-methods] */
    public a<b> i1() {
        return new c(zd0.a.s(getContext()), this.f21517a.c(), new SmartControlAndSensorStateInteractorImpl(zd0.a.s(getContext())));
    }

    @Override // com.tplink.hellotp.features.device.detail.smartplug.smartmode.b
    public void z1(SmartModeState smartModeState) {
        if (smartModeState != null) {
            this.I = smartModeState;
        }
        Fe(smartModeState);
    }
}
