package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import android.os.Bundle;
import android.view.View;
import com.tplink.iot.databinding.FragmentSubCameraInstallInstallationOptionBinding;
import com.tplink.iot.view.quicksetup.sub.camerainstallguide.model.CameraMountingWay;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubCameraInstallDoorbellInstallationOptionFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u001a\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallDoorbellInstallationOptionFragment;", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraInstallInstallationOptionBinding;", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "", "getLayoutId", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraInstallDoorbellInstallationOptionFragment extends SubCameraInstallBaseFragment<FragmentSubCameraInstallInstallationOptionBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f56654k = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56654k.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_install_installation_option;
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_first) {
            uo.g.u(Vc().getMDeviceIdMD5(), "Mount with Adhesive");
            getMStepShowCallback().Od("SubCameraInstallMountingGuideFragment.TAG", SubCameraInstallMountingGuideFragment.INSTANCE.a(CameraMountingWay.MOUNT_WITH_ADHESIVE));
        } else if (numValueOf == null || numValueOf.intValue() != R.id.btn_second) {
            super.onClick(view);
        } else {
            uo.g.u(Vc().getMDeviceIdMD5(), "Mount with Screws");
            getMStepShowCallback().Od("SubCameraInstallMountingGuideFragment.TAG", SubCameraInstallMountingGuideFragment.INSTANCE.a(CameraMountingWay.MOUNT_WITH_SCREWS));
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
        FragmentSubCameraInstallInstallationOptionBinding fragmentSubCameraInstallInstallationOptionBinding = (FragmentSubCameraInstallInstallationOptionBinding) getMBinding();
        fragmentSubCameraInstallInstallationOptionBinding.f34967k.setText(R.string.onboarding_sub_camera_doorbell_install_mounting_option_title);
        fragmentSubCameraInstallInstallationOptionBinding.f34965g.setText(R.string.onboarding_sub_camera_doorbell_install_mount_with_adhesive_option);
        fragmentSubCameraInstallInstallationOptionBinding.f34966i.setText(R.string.onboarding_sub_camera_doorbell_install_mount_with_screws_option);
        fragmentSubCameraInstallInstallationOptionBinding.f34963e.setImageResource(cameraGuideResources.p());
        fragmentSubCameraInstallInstallationOptionBinding.f34964f.setImageResource(cameraGuideResources.v());
        fragmentSubCameraInstallInstallationOptionBinding.f34959a.setText(R.string.onboarding_sub_camera_doorbell_install_mount_with_adhesive);
        fragmentSubCameraInstallInstallationOptionBinding.f34960b.setText(R.string.onboarding_sub_camera_doorbell_install_mount_with_screws);
    }
}
