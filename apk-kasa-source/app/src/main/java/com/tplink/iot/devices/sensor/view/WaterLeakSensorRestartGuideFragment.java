package com.tplink.iot.devices.sensor.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.databinding.FragmentWaterLeakSensorRestartGuideBinding;
import com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorRestartGuideFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/WaterLeakSensorRestartGuideFragment;", "Lcom/tplink/iot/devicecommon/view/subg/BaseRestartGuideFragment;", "Lcom/tplink/iot/databinding/FragmentWaterLeakSensorRestartGuideBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WaterLeakSensorRestartGuideFragment extends BaseRestartGuideFragment<FragmentWaterLeakSensorRestartGuideBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f40967o = new LinkedHashMap();

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f40967o.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_water_leak_sensor_restart_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).noDim(false).skipCollapsed(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentWaterLeakSensorRestartGuideBinding fragmentWaterLeakSensorRestartGuideBinding = (FragmentWaterLeakSensorRestartGuideBinding) getMBinding();
        TextView tvTitle = fragmentWaterLeakSensorRestartGuideBinding.f36024g;
        kotlin.jvm.internal.j.g(tvTitle, "tvTitle");
        tvTitle.setVisibility(getMIsShowTopContent() ? 0 : 8);
        ImageView imgClose = fragmentWaterLeakSensorRestartGuideBinding.f36018a;
        kotlin.jvm.internal.j.g(imgClose, "imgClose");
        imgClose.setVisibility(getMIsShowTopContent() ? 0 : 8);
        fragmentWaterLeakSensorRestartGuideBinding.d(this);
        com.tplink.iot.Utils.w0.b(fragmentWaterLeakSensorRestartGuideBinding.f36023f, getString(R.string.subg_restart_guide_remove_battery_and_wait_power_off_switch, 3), String.valueOf(3), 1.3f);
        if (com.tplink.libbaseui.base.core.m.i()) {
            FragmentWaterLeakSensorRestartGuideBinding fragmentWaterLeakSensorRestartGuideBinding2 = (FragmentWaterLeakSensorRestartGuideBinding) getMBinding();
            fragmentWaterLeakSensorRestartGuideBinding2.f36019b.setImageResource(R.drawable.t300_restart_step1_kasaui);
            fragmentWaterLeakSensorRestartGuideBinding2.f36020c.setImageResource(R.drawable.t300_restart_step2_kasaui);
            fragmentWaterLeakSensorRestartGuideBinding2.f36021d.setImageResource(R.drawable.t300_restart_step3_kasaui);
            fragmentWaterLeakSensorRestartGuideBinding2.f36022e.setImageResource(R.drawable.t300_restart_step4_kasaui);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            dismiss();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
