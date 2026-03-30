package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentSubGMoreHelpBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class SubGMoreHelpFragment extends SubGBaseFragment<FragmentSubGMoreHelpBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f56531e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd() {
        uo.y.N(this.f56518d.J0().value());
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_more_help;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f56531e >= 200) {
            this.f56531e = jCurrentTimeMillis;
            int id2 = view.getId();
            if (id2 == R.id.btn_video) {
                uo.y.O(this.f56518d.J0().value());
                sx.f.o(getActivity(), this.f56518d.J0());
            } else {
                if (id2 != R.id.img_back) {
                    return;
                }
                this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        com.tplink.iot.view.quicksetup.base.j.o0(requireActivity(), ((FragmentSubGMoreHelpBinding) this.f56515a).f35207g, this.f56518d.J0().value(), null, new w0.i() { // from class: com.tplink.iot.view.quicksetup.sub.w
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f56756a.Dd();
            }
        });
        ((VariousImageViewLayout) view.findViewById(R.id.iv_guide)).setStaticImageResource(this.f56518d.Y0().u());
        ((FragmentSubGMoreHelpBinding) this.f56515a).f35201a.setVisibility(sx.f.i(this.f56518d.J0()) ? 0 : 4);
        if (this.f56518d.J0() == SubDeviceModel.SENSOR_T100 || this.f56518d.J0() == SubDeviceModel.SENSOR_T110 || this.f56518d.J0() == SubDeviceModel.BUTTON_S200B || this.f56518d.J0() == SubDeviceModel.BUTTON_S200D || this.f56518d.J0() == SubDeviceModel.SENSOR_T310) {
            ((FragmentSubGMoreHelpBinding) this.f56515a).f35206f.setVisibility(0);
            ((FragmentSubGMoreHelpBinding) this.f56515a).f35206f.setContent(getString(R.string.subg_qs_led_off_note_insert_battery_back, 3));
        }
    }
}
