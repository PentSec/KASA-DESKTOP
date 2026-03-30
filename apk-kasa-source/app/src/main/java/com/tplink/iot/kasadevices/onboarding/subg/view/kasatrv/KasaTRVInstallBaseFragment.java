package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVInstallBaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/KasaTRVInstallBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lvv/f;", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "gd", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class KasaTRVInstallBaseFragment<VDB extends ViewDataBinding> extends KasaSubGBaseFragment<VDB, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f44628e = new LinkedHashMap();

    public void _$_clearFindViewByIdCache() {
        this.f44628e.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public SubGBaseViewModel gd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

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
}
