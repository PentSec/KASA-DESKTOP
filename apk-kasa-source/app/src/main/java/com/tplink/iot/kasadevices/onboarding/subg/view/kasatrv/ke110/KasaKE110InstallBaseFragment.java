package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentKasaKe110InstallBaseLayoutBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaKE110InstallBaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u001a\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0007H&¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/ke110/KasaKE110InstallBaseFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaKe110InstallBaseLayoutBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lvv/f;", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "gd", "", "getLayoutId", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "initView", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class KasaKE110InstallBaseFragment extends KasaSubGBaseFragment<FragmentKasaKe110InstallBaseLayoutBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f44639e = new LinkedHashMap();

    public void _$_clearFindViewByIdCache() {
        this.f44639e.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public SubGBaseViewModel gd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_ke110_install_base_layout;
    }

    public abstract void initView();

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.image_nav_back) {
            this.f44597d.z2(SubCameraInstallGuideViewModel.INSTANCE.a());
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
