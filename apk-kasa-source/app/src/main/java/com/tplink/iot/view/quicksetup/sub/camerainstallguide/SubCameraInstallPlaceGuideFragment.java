package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.StringRes;
import com.tplink.iot.databinding.FragmentSubCameraInstallPlaceGuideBinding;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubCameraInstallPlaceGuideFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0004\u001a\u00020\u0003H\u0003J\b\u0010\u0005\u001a\u00020\u0003H\u0003J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u001a\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallPlaceGuideFragment;", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraInstallPlaceGuideBinding;", "", "Yc", "Wc", "Lpf0/j;", "Zc", "Landroid/view/View;", "v", "onClick", "getLayoutId", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraInstallPlaceGuideFragment extends SubCameraInstallBaseFragment<FragmentSubCameraInstallPlaceGuideBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f56668k = new LinkedHashMap();

    @StringRes
    private final int Wc() {
        return R.string.common_next;
    }

    @StringRes
    private final int Yc() {
        return sx.e.a(Vc().getSubDeviceModel()) ? R.string.onboarding_sub_camera_doorbell_install_place_guide_hint : R.string.onboarding_sub_camera_install_place_guide_hint;
    }

    private final void Zc() {
        getMStepShowCallback().Od("SubCameraInstallPreviewAndTestSignalFragment.TAG", null);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56668k.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_install_place_guide;
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            Zc();
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        qx.d cameraGuideResources = Vc().getCameraGuideResources();
        FragmentSubCameraInstallPlaceGuideBinding fragmentSubCameraInstallPlaceGuideBinding = (FragmentSubCameraInstallPlaceGuideBinding) getMBinding();
        fragmentSubCameraInstallPlaceGuideBinding.f34994f.setText(Yc());
        fragmentSubCameraInstallPlaceGuideBinding.f34992d.setImageResource(cameraGuideResources.a());
        fragmentSubCameraInstallPlaceGuideBinding.f34989a.setText(Wc());
    }
}
