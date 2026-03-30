package com.tplink.iot.kasadevices.onboarding.subg.view.pairing;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.FragmentKasaSubgCompleteBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGQsFirmwareDoneFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGQsFirmwareFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGCompleteViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel;
import com.tplink.kasa_android.R;
import uo.y;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSubGCompleteFragment extends KasaSubGBaseFragment<FragmentKasaSubgCompleteBinding, SubGCompleteViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SubGQsFirmwareViewModel f44653e;

    private void Ed() {
        qb0.a.f("SubG", "checkFirmwareLatestInfo");
        this.f44653e.Q();
    }

    private void Ld() {
        this.f44597d.M.set(0);
        new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f44670a.ce();
            }
        }, 5000L);
    }

    private void Od() {
        this.f44597d.M.set(-1);
        new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f44669a.de();
            }
        }, 5000L);
    }

    private void Sd() {
        Wc(KasaSubGQsFirmwareFragment.class, cd(this.f44597d.P0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd(zy.n<ThingFirmware> nVar) {
        if (nVar == null) {
            return;
        }
        int iB = nVar.b();
        if (iB == 0) {
            qb0.a.f("SubG", "handleFirmwareLatestInfoResult 固件信息：" + xc0.b.k(nVar.a()));
            if (nVar.a() != null && nVar.a().isNeedToUpgrade()) {
                Sd();
                return;
            } else {
                Ld();
                return;
            }
        }
        if (iB == -1) {
            qb0.a.f("SubG", "handleFirmwareLatestInfoResult 固件检查失败 ");
            Ld();
        } else if (iB != 1) {
            Ld();
        } else {
            qb0.a.f("SubG", "handleFirmwareLatestInfoResult 低电量");
            Od();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ce() {
        Vc(KasaSubGQsFirmwareDoneFragment.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void de() {
        Vc(KasaSubGQsFirmwareDoneFragment.class);
    }

    private void fe() {
        SubDeviceModel subDeviceModelJ0 = this.f44597d.J0();
        SubDeviceModel subDeviceModel = SubDeviceModel.TRV_KE110;
        ((FragmentKasaSubgCompleteBinding) this.f44594a).f33090d.setImageAsset(subDeviceModelJ0 == subDeviceModel ? "svg/onboarding/background/kc_background_artwork.svg" : "svg/onboarding/background/kh100_background_artwork.svg");
        ((FragmentKasaSubgCompleteBinding) this.f44594a).f33091e.setImageAsset(this.f44597d.J0() == subDeviceModel ? "svg/onboarding/devicegraphics/ke110_device_artwork_big.svg" : "svg/onboarding/devicegraphics/ke100_device_artwork.svg");
    }

    private void initView() {
        ((FragmentKasaSubgCompleteBinding) this.f44594a).d(this);
        fe();
    }

    private void je() {
        this.f44653e.b0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f44668a.Wd((zy.n) obj);
            }
        });
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public SubGCompleteViewModel gd() {
        return (SubGCompleteViewModel) ViewModelProviders.of(this).get(SubGCompleteViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_subg_complete;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.button_with_progress) {
            return;
        }
        ((FragmentKasaSubgCompleteBinding) this.f44594a).f33088b.c(true);
        ((FragmentKasaSubgCompleteBinding) this.f44594a).f33095k.setVisibility(0);
        Ed();
        y.e(this.f44597d);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f44653e = (SubGQsFirmwareViewModel) new ViewModelProvider(this, new TPBaseDeviceViewModelFactory(this, this.f44597d.P0())).get(SubGQsFirmwareViewModel.class);
        this.f44596c.Le();
        initView();
        je();
    }
}
