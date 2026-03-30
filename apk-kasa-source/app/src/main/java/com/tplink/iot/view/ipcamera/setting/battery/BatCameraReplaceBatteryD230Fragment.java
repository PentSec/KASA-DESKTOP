package com.tplink.iot.view.ipcamera.setting.battery;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tplink.iot.databinding.FragmentSubCameraPowerUpBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import qx.c;
import vv.f;

/* JADX INFO: compiled from: BatCameraReplaceBatteryFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/battery/BatCameraReplaceBatteryD230Fragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraPowerUpBinding;", "Lvv/f;", "", "getLayoutId", "Lpf0/j;", "initView", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BatCameraReplaceBatteryD230Fragment extends BaseBottomSheetFragment<FragmentSubCameraPowerUpBinding> implements f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f54103g = new LinkedHashMap();

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f54103g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_power_up;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentSubCameraPowerUpBinding mBinding = getMBinding();
        mBinding.getRoot().setBackground(null);
        mBinding.d(this);
        mBinding.f35101b.setImageResource(R.mipmap.close);
        mBinding.f35110p.setText(R.string.switch_how_to_replace_battery);
        mBinding.f35108k.setText(R.string.onboarding_sub_camera_doorbell_power_up_step_1);
        mBinding.f35109o.setText(R.string.onboarding_sub_camera_doorbell_power_up_step_2);
        FrameLayout llBottom = mBinding.f35107i;
        j.g(llBottom, "llBottom");
        llBottom.setVisibility(8);
        c cVar = c.f87312a;
        mBinding.f35102c.setImageResource(cVar.c());
        mBinding.f35103d.setImageResource(cVar.g());
        LinearLayout layoutStep3 = mBinding.f35106g;
        j.g(layoutStep3, "layoutStep3");
        layoutStep3.setVisibility(8);
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
