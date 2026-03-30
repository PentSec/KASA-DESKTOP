package com.tplink.iot.view.quicksetup.plug.powerstrip;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.iotplug.PowerStripQuickSetupAdapter;
import com.tplink.iot.databinding.FragmentPowerStripCustomizeBinding;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.iot.viewmodel.quicksetup.powerstrip.PowerStripQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PowerStripCustomizeFragment extends com.tplink.iot.view.quicksetup.plug.powerstrip.b<FragmentPowerStripCustomizeBinding> {

    class a implements mp.a {
        a() {
        }

        @Override // mp.a
        public void a(int i11) {
            PowerStripCustomizeFragment.this.f56476c.G(i11);
            PowerStripCustomizeFragment.this.f56478e.Od("PowerStripSetupNameFragment", null);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PowerStripCustomizeFragment.this.Zc();
        }
    }

    private int Vc() {
        List<PowerStripQuickSetupViewModel.a> listV = this.f56476c.v();
        if (listV == null || listV.size() == 0) {
            return R.mipmap.quick_set_up_preview_p400;
        }
        String strD = listV.get(0).d();
        return com.tplink.iot.view.quicksetup.base.c.L1(strD) ? R.mipmap.quick_set_up_preview_p300 : com.tplink.iot.view.quicksetup.base.c.M1(strD) ? R.drawable.quick_set_up_preview_p306 : com.tplink.iot.view.quicksetup.base.c.N1(strD) ? R.drawable.quick_set_up_preview_ep40m : l.n(strD) ? R.drawable.ic_quick_set_up_preview_ks240 : R.mipmap.quick_set_up_preview_p400;
    }

    private int Wc() {
        List<PowerStripQuickSetupViewModel.a> listV = this.f56476c.v();
        if (listV != null && listV.size() != 0) {
            String strD = listV.get(0).d();
            if (!com.tplink.iot.view.quicksetup.base.c.L1(strD) && !com.tplink.iot.view.quicksetup.base.c.M1(strD) && strD.contains(DeviceRegistry.SmartPlug.KS240)) {
                return R.string.quick_setup_switch_strip_name_and_icon_subtitle;
            }
        }
        return R.string.customize_plugs_sub_title;
    }

    private int Yc() {
        List<PowerStripQuickSetupViewModel.a> listV = this.f56476c.v();
        return (listV == null || listV.size() == 0 || !listV.get(0).d().contains(DeviceRegistry.SmartPlug.KS240)) ? R.string.customize_plugs_title : R.string.customize_switches_title;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zc() {
        if (this.f56476c.r() == null || this.f56476c.r().isEmpty()) {
            this.f56478e.Od("PowerStripCustomLocationFragment", null);
        } else {
            this.f56478e.Od("PowerStripSetupLocationFragment", null);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b
    int getLayoutId() {
        return R.layout.fragment_power_strip_customize;
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ void onAttach(@NonNull Context context) {
        super.onAttach(context);
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b, androidx.fragment.app.Fragment
    @Nullable
    public /* bridge */ /* synthetic */ View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f56478e.Le();
        PowerStripQuickSetupAdapter powerStripQuickSetupAdapter = new PowerStripQuickSetupAdapter(this.f56476c.v());
        powerStripQuickSetupAdapter.o(new a());
        ((FragmentPowerStripCustomizeBinding) this.f56477d).f33879c.setAdapter(powerStripQuickSetupAdapter);
        ((FragmentPowerStripCustomizeBinding) this.f56477d).f33879c.setLayoutManager(new LinearLayoutManager(requireActivity()));
        ((FragmentPowerStripCustomizeBinding) this.f56477d).f33877a.setOnClickListener(new b());
        ((FragmentPowerStripCustomizeBinding) this.f56477d).f33878b.setImageResource(Vc());
        ((FragmentPowerStripCustomizeBinding) this.f56477d).f33882f.setText(Yc());
        ((FragmentPowerStripCustomizeBinding) this.f56477d).f33881e.setText(Wc());
    }
}
