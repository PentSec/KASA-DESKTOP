package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubgRemoveBatteryInsulationTabBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class SubGRemoveBatteryInsulationTabFragment extends SubGBaseFragment<FragmentSubgRemoveBatteryInsulationTabBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f56564e = Boolean.FALSE;

    private void Cd() {
        ((FragmentSubgRemoveBatteryInsulationTabBinding) this.f56515a).f35520c.setDynamicImageResource(getViewLifecycleOwner(), this.f56518d.Y0().d());
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_subg_remove_battery_insulation_tab;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_next) {
            this.f56517c.Od(this.f56564e.booleanValue() ? "SubGT100CheckLEDFragment.TAG" : "SubGCheckStatusFragment.TAG", null);
        } else {
            if (id2 != R.id.img_back) {
                return;
            }
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f56564e = Boolean.valueOf(getArguments().getBoolean("isCheckLedDirectly"));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Cd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((FragmentSubgRemoveBatteryInsulationTabBinding) this.f56515a).f35526k.setText(getString(R.string.quicksetup_first_introduce_title).replace("Kasa", "Tapo"));
    }
}
