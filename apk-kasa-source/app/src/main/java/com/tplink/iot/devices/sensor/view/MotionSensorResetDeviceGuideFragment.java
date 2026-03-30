package com.tplink.iot.devices.sensor.view;

import android.view.View;
import com.tplink.iot.databinding.FragmentMotionSensorResetDeviceGuideBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;

/* JADX INFO: compiled from: SensorResetDeviceFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/MotionSensorResetDeviceGuideFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentMotionSensorResetDeviceGuideBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MotionSensorResetDeviceGuideFragment extends BaseBottomSheetFragment<FragmentMotionSensorResetDeviceGuideBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f40869g = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(MotionSensorResetDeviceGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(MotionSensorResetDeviceGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        sx.f.n(this$0.getActivity(), SubDeviceModel.SENSOR_T100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(MotionSensorResetDeviceGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        sx.f.p(this$0.getActivity(), SubDeviceModel.SENSOR_T100);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f40869g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_motion_sensor_reset_device_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentMotionSensorResetDeviceGuideBinding mBinding = getMBinding();
        mBinding.f33546o.setText(getString(R.string.sensor_reset_device_hint_t100, 5));
        mBinding.f33539c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MotionSensorResetDeviceGuideFragment.jd(this.f41036a, view);
            }
        });
        mBinding.f33537a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MotionSensorResetDeviceGuideFragment.kd(this.f41038a, view);
            }
        });
        mBinding.f33538b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MotionSensorResetDeviceGuideFragment.pd(this.f40970a, view);
            }
        });
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = getMBinding().f33540d;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagRemoveCover");
        PAGViewFeature.Companion.d(companion, this, pAGView, com.tplink.libbaseui.base.core.m.i() ? "subg/t100_open_kasaui.pag" : "subg/t100_open.pag", null, 8, null);
        PAGView pAGView2 = getMBinding().f33541e;
        kotlin.jvm.internal.j.g(pAGView2, "mBinding.pagResetDevice");
        PAGViewFeature.Companion.d(companion, this, pAGView2, com.tplink.libbaseui.base.core.m.i() ? "subg/t100_reset_kasaui.pag" : "subg/t100_reset.pag", null, 8, null);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
