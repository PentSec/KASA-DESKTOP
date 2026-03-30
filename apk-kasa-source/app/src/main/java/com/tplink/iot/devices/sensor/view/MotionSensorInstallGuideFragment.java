package com.tplink.iot.devices.sensor.view;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.databinding.FragmentMotionSensorInstallGuideBinding;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/MotionSensorInstallGuideFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentMotionSensorInstallGuideBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "", "isAsChildFragment", "gd", "g", "Z", "()Z", "setAsChildFragment", "(Z)V", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MotionSensorInstallGuideFragment extends BaseBottomSheetFragment<FragmentMotionSensorInstallGuideBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isAsChildFragment;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f40867i = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(MotionSensorInstallGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f40867i.clear();
    }

    public final void gd(boolean z11) {
        this.isAsChildFragment = z11;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_motion_sensor_install_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().f33506a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MotionSensorInstallGuideFragment.cd(this.f41028a, view);
            }
        });
        if (this.isAsChildFragment) {
            getMBinding().f33506a.setVisibility(8);
        }
        if (com.tplink.libbaseui.base.core.m.i()) {
            FragmentMotionSensorInstallGuideBinding mBinding = getMBinding();
            mBinding.f33510e.setGravity(17);
            mBinding.f33511f.setGravity(17);
            mBinding.f33512g.setGravity(17);
            mBinding.f33507b.setImageResource(R.drawable.ic_t100_step_1);
            mBinding.f33508c.setImageResource(R.drawable.ic_t100_step_2);
            mBinding.f33509d.setImageResource(R.drawable.ic_t100_step_3);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
