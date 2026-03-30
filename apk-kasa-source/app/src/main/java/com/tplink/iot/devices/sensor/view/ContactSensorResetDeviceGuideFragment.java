package com.tplink.iot.devices.sensor.view;

import android.view.View;
import com.tplink.iot.databinding.FragmentContactSensorResetDeviceGuideBinding;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/ContactSensorResetDeviceGuideFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentContactSensorResetDeviceGuideBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ContactSensorResetDeviceGuideFragment extends BaseBottomSheetFragment<FragmentContactSensorResetDeviceGuideBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f40864g = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(ContactSensorResetDeviceGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(ContactSensorResetDeviceGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        sx.f.n(this$0.getActivity(), SubDeviceModel.SENSOR_T110);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(ContactSensorResetDeviceGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        sx.f.p(this$0.getActivity(), SubDeviceModel.SENSOR_T110);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f40864g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_contact_sensor_reset_device_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentContactSensorResetDeviceGuideBinding mBinding = getMBinding();
        mBinding.f32498g.setText(getString(R.string.subg_qs_reset_t110, 5));
        mBinding.f32494c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactSensorResetDeviceGuideFragment.jd(this.f41010a, view);
            }
        });
        mBinding.f32492a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactSensorResetDeviceGuideFragment.kd(this.f41013a, view);
            }
        });
        mBinding.f32493b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactSensorResetDeviceGuideFragment.pd(this.f41016a, view);
            }
        });
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = getMBinding().f32495d;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagRemoveCover1");
        PAGViewFeature.Companion.d(companion, this, pAGView, com.tplink.libbaseui.base.core.m.i() ? "subg/t110_open_kasaui.pag" : "subg/t110_open.pag", null, 8, null);
        PAGView pAGView2 = getMBinding().f32496e;
        kotlin.jvm.internal.j.g(pAGView2, "mBinding.pagRemoveCover2");
        PAGViewFeature.Companion.d(companion, this, pAGView2, com.tplink.libbaseui.base.core.m.i() ? "subg/t110_open_on_wall_kasaui.pag" : "subg/t110_open_on_wall.pag", null, 8, null);
        PAGView pAGView3 = getMBinding().f32497f;
        kotlin.jvm.internal.j.g(pAGView3, "mBinding.pagResetDevice");
        PAGViewFeature.Companion.d(companion, this, pAGView3, "subg/t110_reset.pag", null, 8, null);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
