package com.tplink.iot.view.quicksetup.sub.camera;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubCameraCheckLedStatusBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGOnboardingEntry;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGPairingDeviceListViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SubCameraCheckLedStatusFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camera/SubCameraCheckLedStatusFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraCheckLedStatusBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lpf0/j;", "Cd", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "cd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraCheckLedStatusFragment extends SubGBaseFragment<FragmentSubCameraCheckLedStatusBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f56610e = new LinkedHashMap();

    private final void Cd() {
        String strH0 = this.f56518d.H0();
        boolean z11 = false;
        if (!(strH0 == null || strH0.length() == 0) && this.f56518d.N0() != SubGOnboardingEntry.SELECT_CATEGORY_NEW) {
            z11 = true;
        }
        if (!z11) {
            this.f56517c.Od("SubGHubListFragment.TAG", null);
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        j.g(fragmentActivityRequireActivity, "requireActivity()");
        SubGPairingDeviceListViewModel subGPairingDeviceListViewModel = (SubGPairingDeviceListViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SubGPairingDeviceListViewModel.class);
        String strH02 = this.f56518d.H0();
        j.g(strH02, "subGViewModel.currentHubDeviceIdMD5");
        subGPairingDeviceListViewModel.B(strH02);
        Rc(subGPairingDeviceListViewModel);
    }

    public void _$_clearFindViewByIdCache() {
        this.f56610e.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_check_led_status;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_bottom_tip) {
            this.f56517c.Od("SubCameraResetDeviceFragment.TAG", null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_bottom_tip2) {
            this.f56517c.Od("SubCameraChargeBatteryFragment.TAG", null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            Cd();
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
        ((FragmentSubCameraCheckLedStatusBinding) this.f56515a).f34881e.setPaintFlags(8);
        ((FragmentSubCameraCheckLedStatusBinding) this.f56515a).f34882f.setPaintFlags(8);
        VariousImageViewLayout variousImageViewLayout = ((FragmentSubCameraCheckLedStatusBinding) this.f56515a).f34879c;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        j.g(viewLifecycleOwner, "viewLifecycleOwner");
        variousImageViewLayout.setDynamicImageResource(viewLifecycleOwner, this.f56518d.Y0().s());
    }
}
