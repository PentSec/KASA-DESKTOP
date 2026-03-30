package com.tplink.iot.devices.wifiswitch.view.dimmingcalibration;

import android.view.View;
import com.tplink.iot.databinding.FragmentWifiSwitchDimmingJudgeBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;

/* JADX INFO: compiled from: WiFiSwitchDimmingJudgeFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchDimmingJudgeFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentWifiSwitchDimmingJudgeBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchDimmingJudgeFragment extends BaseBottomSheetFragment<FragmentWifiSwitchDimmingJudgeBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f41885g = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(WiFiSwitchDimmingJudgeFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f41885g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_wifi_switch_dimming_judge;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().cancelable(true).skipCollapsed(true).fullscreen(true).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().f36043a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchDimmingJudgeFragment.cd(this.f41933a, view);
            }
        });
        getMBinding().f36046d.setText(getString(R.string.do_not_change_brightness_smoothly_and_turn_off1) + '\n' + getString(R.string.do_not_change_brightness_smoothly_and_turn_off2) + '\n' + getString(R.string.do_not_change_brightness_smoothly_and_turn_off3));
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = getMBinding().f36045c;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagSwitchSlow");
        PAGViewFeature.Companion.d(companion, this, pAGView, "wifi_switch/wifi_switch_dimming_calibration_smooth_small.pag", null, 8, null);
        PAGView pAGView2 = getMBinding().f36044b;
        kotlin.jvm.internal.j.g(pAGView2, "mBinding.pagSwitchFast");
        PAGViewFeature.Companion.d(companion, this, pAGView2, "wifi_switch/wifi_switch_dimming_calibration_flash_small.pag", null, 8, null);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
