package com.tplink.iot.view.quicksetup.sub.camera;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubCameraWpsQuickPairGuideBinding;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SubCameraWPSQuickPairGuideFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0003J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u001a\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camera/SubCameraWPSQuickPairGuideFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraWpsQuickPairGuideBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "", "Dd", "Ed", "", "Cd", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "getLayoutId", "cd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraWPSQuickPairGuideFragment extends SubGBaseFragment<FragmentSubCameraWpsQuickPairGuideBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f56633e = new LinkedHashMap();

    @DrawableRes
    private final int Cd() {
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        j.g(subDeviceModelJ0, "subGViewModel.currentModel");
        return sx.e.a(subDeviceModelJ0) ? R.drawable.wps_quick_pair_sync_d230 : R.drawable.wps_quick_pair_sync_c420;
    }

    private final String Dd() {
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        j.g(subDeviceModelJ0, "subGViewModel.currentModel");
        if (sx.e.a(subDeviceModelJ0)) {
            String string = getString(R.string.onboarding_sub_camera_doorbell_wps_quick_pair_guide_1);
            j.g(string, "{\n                getStr…ir_guide_1)\n            }");
            return string;
        }
        String string2 = getString(R.string.onboarding_sub_camera_wps_quick_pair_guide_1);
        j.g(string2, "{\n                getStr…ir_guide_1)\n            }");
        return string2;
    }

    private final String Ed() {
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        j.g(subDeviceModelJ0, "subGViewModel.currentModel");
        if (sx.e.a(subDeviceModelJ0)) {
            String string = getString(R.string.onboarding_sub_camera_doorbell_wps_quick_pair_guide_2);
            j.g(string, "{\n                getStr…ir_guide_2)\n            }");
            return string;
        }
        String string2 = getString(R.string.onboarding_sub_camera_wps_quick_pair_guide_2);
        j.g(string2, "{\n                getStr…ir_guide_2)\n            }");
        return string2;
    }

    public void _$_clearFindViewByIdCache() {
        this.f56633e.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_wps_quick_pair_guide;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            this.f56517c.Od("SubCameraCompleteFragment.TAG", null);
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
        FragmentSubCameraWpsQuickPairGuideBinding fragmentSubCameraWpsQuickPairGuideBinding = (FragmentSubCameraWpsQuickPairGuideBinding) this.f56515a;
        fragmentSubCameraWpsQuickPairGuideBinding.f35134e.setContent(Dd());
        fragmentSubCameraWpsQuickPairGuideBinding.f35135f.setContent(Ed());
        fragmentSubCameraWpsQuickPairGuideBinding.f35132c.setImageResource(Cd());
    }
}
