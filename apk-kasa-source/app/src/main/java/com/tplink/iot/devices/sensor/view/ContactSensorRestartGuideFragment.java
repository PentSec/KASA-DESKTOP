package com.tplink.iot.devices.sensor.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.databinding.FragmentContactSensorRestartGuideBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;

/* JADX INFO: compiled from: SensorRestartGuideFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/ContactSensorRestartGuideFragment;", "Lcom/tplink/iot/devicecommon/view/subg/BaseRestartGuideFragment;", "Lcom/tplink/iot/databinding/FragmentContactSensorRestartGuideBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ContactSensorRestartGuideFragment extends BaseRestartGuideFragment<FragmentContactSensorRestartGuideBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f40865o = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(ContactSensorRestartGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(ContactSensorRestartGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        sx.f.n(this$0.getActivity(), SubDeviceModel.SENSOR_T110);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(ContactSensorRestartGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        sx.f.o(this$0.getActivity(), SubDeviceModel.SENSOR_T110);
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f40865o.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_contact_sensor_restart_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentContactSensorRestartGuideBinding fragmentContactSensorRestartGuideBinding = (FragmentContactSensorRestartGuideBinding) getMBinding();
        TextView tvTitle = fragmentContactSensorRestartGuideBinding.f32513i;
        kotlin.jvm.internal.j.g(tvTitle, "tvTitle");
        tvTitle.setVisibility(getMIsShowTopContent() ? 0 : 8);
        ImageView imgClose = fragmentContactSensorRestartGuideBinding.f32508c;
        kotlin.jvm.internal.j.g(imgClose, "imgClose");
        imgClose.setVisibility(getMIsShowTopContent() ? 0 : 8);
        com.tplink.iot.Utils.w0.b(fragmentContactSensorRestartGuideBinding.f32512g, getString(R.string.subg_restart_guide_remove_battery_and_wait_power_off_t110, 3), String.valueOf(3), 1.3f);
        fragmentContactSensorRestartGuideBinding.f32511f.setText(R.string.subg_restart_guide_insert_button_battery_back);
        fragmentContactSensorRestartGuideBinding.f32508c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactSensorRestartGuideFragment.kd(this.f41019a, view);
            }
        });
        fragmentContactSensorRestartGuideBinding.f32506a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactSensorRestartGuideFragment.pd(this.f41022a, view);
            }
        });
        fragmentContactSensorRestartGuideBinding.f32507b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactSensorRestartGuideFragment.qd(this.f41025a, view);
            }
        });
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = ((FragmentContactSensorRestartGuideBinding) getMBinding()).f32509d;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagRemoveCover1");
        PAGViewFeature.Companion.d(companion, this, pAGView, com.tplink.libbaseui.base.core.m.i() ? "subg/t110_open_kasaui.pag" : "subg/t110_open.pag", null, 8, null);
        PAGView pAGView2 = ((FragmentContactSensorRestartGuideBinding) getMBinding()).f32510e;
        kotlin.jvm.internal.j.g(pAGView2, "mBinding.pagRemoveCover2");
        PAGViewFeature.Companion.d(companion, this, pAGView2, com.tplink.libbaseui.base.core.m.i() ? "subg/t110_open_on_wall_kasaui.pag" : "subg/t110_open_on_wall.pag", null, 8, null);
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
