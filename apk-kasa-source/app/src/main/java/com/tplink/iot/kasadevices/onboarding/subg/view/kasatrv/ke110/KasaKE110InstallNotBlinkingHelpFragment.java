package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentKasaKe110InstallNotBlinkingHelpBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.pairing.KasaSubGSearchingDeviceFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import sx.h;

/* JADX INFO: compiled from: KasaKE110InstallNotBlinkingHelpFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/ke110/KasaKE110InstallNotBlinkingHelpFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaKe110InstallNotBlinkingHelpBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lpf0/j;", "initView", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "gd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKE110InstallNotBlinkingHelpFragment extends KasaSubGBaseFragment<FragmentKasaKe110InstallNotBlinkingHelpBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f44643e = new LinkedHashMap();

    private final void initView() {
        SubDeviceModel subDeviceModelJ0 = this.f44597d.J0();
        j.g(subDeviceModelJ0, "subGViewModel.currentModel");
        ((FragmentKasaKe110InstallNotBlinkingHelpBinding) this.f44594a).f33001c.setDynamicImageResource(this, h.b(subDeviceModelJ0).o());
    }

    public void _$_clearFindViewByIdCache() {
        this.f44643e.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public SubGBaseViewModel gd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_ke110_install_not_blinking_help;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            Vc(KasaSubGSearchingDeviceFragment.class);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f44597d.z2(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }
}
