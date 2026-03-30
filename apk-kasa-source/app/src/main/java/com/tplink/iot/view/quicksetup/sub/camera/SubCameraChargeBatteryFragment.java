package com.tplink.iot.view.quicksetup.sub.camera;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubCameraChargeBatteryBinding;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SubCameraChargeBatteryFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0005\u001a\u00020\u0004H\u0003J\b\u0010\u0006\u001a\u00020\u0004H\u0003J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\u001a\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camera/SubCameraChargeBatteryFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraChargeBatteryBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "", "Cd", "Dd", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "getLayoutId", "cd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraChargeBatteryFragment extends SubGBaseFragment<FragmentSubCameraChargeBatteryBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f56608e = new LinkedHashMap();

    @StringRes
    private final int Cd() {
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        j.g(subDeviceModelJ0, "subGViewModel.currentModel");
        return sx.e.a(subDeviceModelJ0) ? R.string.battery_already_charged : R.string.onboarding_sub_camera_led_is_on;
    }

    @StringRes
    private final int Dd() {
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        j.g(subDeviceModelJ0, "subGViewModel.currentModel");
        return sx.e.a(subDeviceModelJ0) ? R.string.onboarding_sub_camera_doorbell_led_still_off : R.string.onboarding_sub_camera_led_still_off;
    }

    public void _$_clearFindViewByIdCache() {
        this.f56608e.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_charge_battery;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z11 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.img_back) && (numValueOf == null || numValueOf.intValue() != R.id.btn_next)) {
            z11 = false;
        }
        if (z11) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_bottom_tip) {
            this.f56517c.Od("SubCameraLedStillOffFragment.TAG", null);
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
        qx.d dVarU0 = this.f56518d.u0();
        j.g(dVarU0, "subGViewModel.childCameraGuideResources");
        FragmentSubCameraChargeBatteryBinding fragmentSubCameraChargeBatteryBinding = (FragmentSubCameraChargeBatteryBinding) this.f56515a;
        fragmentSubCameraChargeBatteryBinding.f34865i.setText(dVarU0.j());
        fragmentSubCameraChargeBatteryBinding.f34864g.setPaintFlags(8);
        fragmentSubCameraChargeBatteryBinding.f34866k.setText(getString(R.string.method_num_prefix, 1));
        fragmentSubCameraChargeBatteryBinding.f34867o.setText(getString(R.string.method_num_prefix, 2));
        fragmentSubCameraChargeBatteryBinding.f34861d.setImageResource(dVarU0.d());
        TextView tvMethod1 = fragmentSubCameraChargeBatteryBinding.f34866k;
        j.g(tvMethod1, "tvMethod1");
        tvMethod1.setVisibility(dVarU0.k() ? 0 : 8);
        LinearLayout layoutMethod2 = fragmentSubCameraChargeBatteryBinding.f34862e;
        j.g(layoutMethod2, "layoutMethod2");
        layoutMethod2.setVisibility(dVarU0.k() ? 0 : 8);
        fragmentSubCameraChargeBatteryBinding.f34864g.setText(Dd());
        fragmentSubCameraChargeBatteryBinding.f34858a.setText(Cd());
    }
}
