package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.FragmentSubGCompleteBinding;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGCompleteViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class SubGCompleteFragment extends SubGBaseFragment<FragmentSubGCompleteBinding, SubGCompleteViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SubGQsFirmwareViewModel f56521e;

    private void Dd() {
        qb0.a.f("SubG", "checkFirmwareLatestInfo");
        this.f56521e.Q();
    }

    private void Gd() {
        this.f56518d.M.set(0);
        this.f56517c.Od("SubGQsFirmwareDoneFragment.TAG", null);
    }

    private void Ld() {
        this.f56518d.M.set(-1);
        this.f56517c.Od("SubGQsFirmwareDoneFragment.TAG", null);
    }

    private void Od() {
        this.f56517c.Od("SubGQsFirmwareFragment.TAG", Zc(this.f56518d.P0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd(zy.n<ThingFirmware> nVar) {
        if (nVar == null) {
            return;
        }
        int iB = nVar.b();
        if (iB == 0) {
            qb0.a.f("SubG", "handleFirmwareLatestInfoResult 固件信息：" + xc0.b.k(nVar.a()));
            if (nVar.a() != null && nVar.a().isNeedToUpgrade()) {
                Od();
                return;
            } else {
                Gd();
                return;
            }
        }
        if (iB == -1) {
            qb0.a.f("SubG", "handleFirmwareLatestInfoResult 固件检查失败 ");
            Gd();
        } else if (iB != 1) {
            Gd();
        } else {
            qb0.a.f("SubG", "handleFirmwareLatestInfoResult 低电量");
            Ld();
        }
    }

    private void Wd() {
        this.f56521e.b0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.quicksetup.sub.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f56711a.Sd((zy.n) obj);
            }
        });
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public SubGCompleteViewModel cd() {
        return (SubGCompleteViewModel) ViewModelProviders.of(this).get(SubGCompleteViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_complete;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.quicksetup_done) {
            return;
        }
        ((FragmentSubGCompleteBinding) this.f56515a).f35156e.setVisibility(0);
        ((FragmentSubGCompleteBinding) this.f56515a).f35152a.setImageResource(this.f56518d.Y0().f());
        Dd();
        uo.y.e(this.f56518d);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f56521e = (SubGQsFirmwareViewModel) new ViewModelProvider(this, new TPBaseDeviceViewModelFactory(this, this.f56518d.P0())).get(SubGQsFirmwareViewModel.class);
        ((FragmentSubGCompleteBinding) this.f56515a).f35152a.setImageResource(this.f56518d.Y0().v());
        ((FragmentSubGCompleteBinding) this.f56515a).f35155d.setText(getString(R.string.quicksetup_plug_connect_complete).replace("Kasa", "Tapo"));
        this.f56517c.Le();
        Wd();
        if (this.f56518d.J0().isCamera()) {
            Gd();
        }
    }
}
