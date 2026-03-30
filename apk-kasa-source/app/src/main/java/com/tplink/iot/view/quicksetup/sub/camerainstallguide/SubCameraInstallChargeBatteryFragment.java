package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubCameraInstallChargeBatteryBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubCameraInstallChargeBatteryFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u001a\u0010\u000f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallChargeBatteryFragment;", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraInstallChargeBatteryBinding;", "", "Wc", "", "Yc", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "getLayoutId", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/tplink/iot/viewmodel/quicksetup/subg/camerainstallguide/SubCameraInstallGuideViewModel;", "k", "Lcom/tplink/iot/viewmodel/quicksetup/subg/camerainstallguide/SubCameraInstallGuideViewModel;", "mViewMode", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraInstallChargeBatteryFragment extends SubCameraInstallBaseFragment<FragmentSubCameraInstallChargeBatteryBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private SubCameraInstallGuideViewModel mViewMode;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f56650o = new LinkedHashMap();

    @StringRes
    private final int Wc() {
        return Yc() ? R.string.onboarding_sub_camera_doorbell_install_charge_battery_tip_2 : R.string.onboarding_sub_camera_install_charge_battery_tip_2;
    }

    private final boolean Yc() {
        return sx.e.a(Vc().getSubDeviceModel());
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56650o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_install_charge_battery;
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        SubCameraInstallGuideViewModel subCameraInstallGuideViewModel = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            getMStepShowCallback().Od("SubCameraInstallPlaceGuideFragment.TAG", null);
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.tv_bottom_tip) {
            super.onClick(view);
            return;
        }
        SubCameraInstallGuideViewModel subCameraInstallGuideViewModel2 = this.mViewMode;
        if (subCameraInstallGuideViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewMode");
        } else {
            subCameraInstallGuideViewModel = subCameraInstallGuideViewModel2;
        }
        uo.g.U(subCameraInstallGuideViewModel.getMDeviceIdMD5());
        Vc().c0(SubCameraInstallGuideViewModel.INSTANCE.b());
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
        FragmentSubCameraInstallChargeBatteryBinding fragmentSubCameraInstallChargeBatteryBinding = (FragmentSubCameraInstallChargeBatteryBinding) getMBinding();
        fragmentSubCameraInstallChargeBatteryBinding.f34947i.setText(cameraGuideResources.j());
        fragmentSubCameraInstallChargeBatteryBinding.f34946g.setPaintFlags(8);
        fragmentSubCameraInstallChargeBatteryBinding.f34948k.setText(getString(R.string.method_num_prefix, 1));
        fragmentSubCameraInstallChargeBatteryBinding.f34949o.setText(getString(R.string.method_num_prefix, 2));
        fragmentSubCameraInstallChargeBatteryBinding.f34943d.setImageResource(cameraGuideResources.d());
        TextView tvMethod1 = fragmentSubCameraInstallChargeBatteryBinding.f34948k;
        kotlin.jvm.internal.j.g(tvMethod1, "tvMethod1");
        tvMethod1.setVisibility(cameraGuideResources.k() ? 0 : 8);
        LinearLayout layoutMethod2 = fragmentSubCameraInstallChargeBatteryBinding.f34944e;
        kotlin.jvm.internal.j.g(layoutMethod2, "layoutMethod2");
        layoutMethod2.setVisibility(cameraGuideResources.k() ? 0 : 8);
        PointTextView tvPoint1 = fragmentSubCameraInstallChargeBatteryBinding.f34950p;
        kotlin.jvm.internal.j.g(tvPoint1, "tvPoint1");
        tvPoint1.setVisibility(Yc() ^ true ? 0 : 8);
        fragmentSubCameraInstallChargeBatteryBinding.f34951q.setContent(getString(Wc()));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        this.mViewMode = (SubCameraInstallGuideViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SubCameraInstallGuideViewModel.class);
    }
}
