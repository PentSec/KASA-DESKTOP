package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentSubGT100CheckLedBinding;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class SubGCheckLEDStatusFragment extends SubGBaseFragment<FragmentSubGT100CheckLedBinding, SubGBaseViewModel> {
    private void Dd() {
        ((FragmentSubGT100CheckLedBinding) this.f56515a).f35362c.setDynamicImageResource(getViewLifecycleOwner(), this.f56518d.Y0().s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ed() {
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        uo.y.J(subDeviceModelJ0.value());
        if (!sx.f.k(subDeviceModelJ0)) {
            SubGLedNotBlinkingHelpFragment.Rc(subDeviceModelJ0).show(getChildFragmentManager(), (String) null);
        } else if (subDeviceModelJ0 == SubDeviceModel.BUTTON_S200B || subDeviceModelJ0 == SubDeviceModel.BUTTON_S200D) {
            this.f56517c.Od("SubGPairingModeSecondGuideFragment.TAG", null);
        } else {
            this.f56517c.Od("SubGPairingModeFirstGuideFragment.TAG", null);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_t100_check_led;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_next) {
            if (id2 != R.id.img_back) {
                return;
            }
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        } else if (com.tplink.libbaseui.base.core.m.i()) {
            this.f56517c.Od("SubGSearchingDeviceKasaFragment.TAG", null);
        } else {
            this.f56517c.Od("SubGSearchingDeviceFragment.TAG", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Dd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        w0.o((TextView) view.findViewById(R.id.tv_bottom_tip), getString(R.string.subg_qs_led_is_off), ContextCompat.getColor(requireContext(), R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.quicksetup.sub.e
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f56709a.Ed();
            }
        });
        uo.y.a(this.f56518d.J0().value());
    }
}
