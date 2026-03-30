package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110;

import android.os.Bundle;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentKasaKe110InstallPlaceDeviceBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallPlaceDeviceFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaKE110BindTrvFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import org.libpag.PAGView;

/* JADX INFO: compiled from: KasaKE110InstallPlaceDeviceFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/ke110/KasaKE110InstallPlaceDeviceFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaKe110InstallPlaceDeviceBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "gd", "", "getLayoutId", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKE110InstallPlaceDeviceFragment extends KasaSubGBaseFragment<FragmentKasaKe110InstallPlaceDeviceBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f44645e = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(KasaKE110InstallPlaceDeviceFragment this$0, NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
        j.h(this$0, "this$0");
        j.h(nestedScrollView, "<anonymous parameter 0>");
        ((FragmentKasaKe110InstallPlaceDeviceBinding) this$0.f44594a).f33026o.setVisibility(8);
        ((FragmentKasaKe110InstallPlaceDeviceBinding) this$0.f44594a).f33031v.setVisibility(8);
    }

    public void _$_clearFindViewByIdCache() {
        this.f44645e.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public SubGBaseViewModel gd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_ke110_install_place_device;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            Vc(KasaKE110BindTrvFragment.class);
        } else {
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
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = ((FragmentKasaKe110InstallPlaceDeviceBinding) this.f44594a).f33026o;
        j.g(pAGView, "binding.pagScroll");
        PAGViewFeature.Companion.d(companion, this, pAGView, "lottie/common/scroll_up.pag", null, 8, null);
        ((FragmentKasaKe110InstallPlaceDeviceBinding) this.f44594a).f33027p.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: ls.a
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
                KasaKE110InstallPlaceDeviceFragment.Cd(this.f82058a, nestedScrollView, i11, i12, i13, i14);
            }
        });
    }
}
