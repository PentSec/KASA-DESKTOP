package com.tplink.iot.devices.sensor.view;

import android.view.View;
import com.tplink.iot.databinding.FragmentWaterLeakSensorReplaceBatteryBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorReplaceBatteryFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/WaterLeakSensorReplaceBatteryFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentWaterLeakSensorReplaceBatteryBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WaterLeakSensorReplaceBatteryFragment extends BaseBottomSheetFragment<FragmentWaterLeakSensorReplaceBatteryBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f40965g = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(WaterLeakSensorReplaceBatteryFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f40965g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_water_leak_sensor_replace_battery;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().f35998a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WaterLeakSensorReplaceBatteryFragment.cd(this.f41024a, view);
            }
        });
        if (com.tplink.libbaseui.base.core.m.i()) {
            FragmentWaterLeakSensorReplaceBatteryBinding mBinding = getMBinding();
            mBinding.f35999b.setImageResource(R.drawable.t300_restart_step1_kasaui);
            mBinding.f36000c.setImageResource(R.drawable.t300_restart_step2_kasaui);
            mBinding.f36001d.setImageResource(R.drawable.t300_restart_step3_kasaui);
            mBinding.f36002e.setImageResource(R.drawable.t300_restart_step4_kasaui);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
