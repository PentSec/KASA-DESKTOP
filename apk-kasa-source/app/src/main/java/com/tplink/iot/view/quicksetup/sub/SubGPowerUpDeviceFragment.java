package com.tplink.iot.view.quicksetup.sub;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentSubgPowerUpDeviceBinding;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGGuideFirstViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class SubGPowerUpDeviceFragment extends SubGBaseFragment<FragmentSubgPowerUpDeviceBinding, SubGGuideFirstViewModel> {
    private void Cd() {
        if (this.f56518d.J0() == SubDeviceModel.SENSOR_T315) {
            ((FragmentSubgPowerUpDeviceBinding) this.f56515a).f35446a.setText(R.string.subg_qs_check_batteries_installed_btn);
        }
    }

    private void Ed() {
        ((FragmentSubgPowerUpDeviceBinding) this.f56515a).f35448c.setImageResource(this.f56518d.Y0().c());
        Drawable drawable = ((FragmentSubgPowerUpDeviceBinding) this.f56515a).f35448c.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).start();
        }
    }

    private void Gd() {
        ((FragmentSubgPowerUpDeviceBinding) this.f56515a).f35451f.setText(this.f56518d.Y0().j());
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public SubGGuideFirstViewModel cd() {
        return (SubGGuideFirstViewModel) ViewModelProviders.of(this).get(SubGGuideFirstViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_subg_power_up_device;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_next) {
            uo.y.U(this.f56518d.J0().value());
            this.f56517c.Od("SubGCheckStatusFragment.TAG", null);
        } else {
            if (id2 != R.id.img_back) {
                return;
            }
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Ed();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Drawable drawable = ((FragmentSubgPowerUpDeviceBinding) this.f56515a).f35448c.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).stop();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((FragmentSubgPowerUpDeviceBinding) this.f56515a).f35452g.setText(getString(R.string.quicksetup_first_introduce_title).replace("Kasa", "Tapo"));
        Gd();
        Cd();
    }
}
