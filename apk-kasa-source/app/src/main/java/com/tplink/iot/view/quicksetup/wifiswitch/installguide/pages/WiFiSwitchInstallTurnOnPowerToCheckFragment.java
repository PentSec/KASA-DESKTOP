package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ux.WiFiSwitchInstallGuideViewData;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u001a\u0010\n\u001a\u00020\u00058\u0014X\u0095\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallTurnOnPowerToCheckFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonFragment;", "Lpf0/j;", "initView", "sd", "Lux/b;", "q", "Lux/b;", "ud", "()Lux/b;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallTurnOnPowerToCheckFragment extends WiFiSwitchInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @SuppressLint({"ResourceType"})
    private final WiFiSwitchInstallGuideViewData mViewData;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f56885r = new LinkedHashMap();

    public WiFiSwitchInstallTurnOnPowerToCheckFragment() {
        String string;
        int i11 = m.i() ? R.color.black_transparent : R.drawable.wifi_switch_install_turn_on_power;
        if (m.i()) {
            string = "svg/wireinguide/common/wsd_16.svg";
        } else {
            string = getString(R.color.white);
            j.g(string, "getString(R.color.white)");
        }
        this.mViewData = new WiFiSwitchInstallGuideViewData(R.string.wifi_switch_install_turn_on_power_title, R.string.wifi_switch_install_turn_on_power_to_check_hint, i11, R.string.wifi_switch_install_turn_on_power_button, null, string, 16, null);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56885r.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        if (j.c(kd(), DeviceRegistry.SmartPlug.KS240)) {
            String string = getString(R.string.wifi_switch_install_turn_on_power_hint_part_1);
            j.g(string, "getString(R.string.wifi_…urn_on_power_hint_part_1)");
            w0.f(((FragmentWifiSwitchInstallGuideCommonBinding) getMBinding()).f36067i, string + ' ' + getString(R.string.ks240_turn_on_power_detail), string, ContextCompat.getColor(requireContext(), R.color.common_iot_red));
            return;
        }
        yd(R.string.wifi_switch_install_turn_on_power_to_check_hint, R.string.wifi_switch_install_turn_on_power_to_check_hint_red_part);
        FragmentWifiSwitchInstallGuideCommonBinding fragmentWifiSwitchInstallGuideCommonBinding = (FragmentWifiSwitchInstallGuideCommonBinding) getMBinding();
        if (j.c(kd(), DeviceRegistry.SmartPlug.KS205) || j.c(kd(), DeviceRegistry.SmartPlug.KS225)) {
            fragmentWifiSwitchInstallGuideCommonBinding.f36069o.setVisibility(0);
            fragmentWifiSwitchInstallGuideCommonBinding.f36066g.setVisibility(8);
            fragmentWifiSwitchInstallGuideCommonBinding.f36069o.setAnimation("lottie/wireinguide/smartswitch/ble/turn_on_power.json");
            fragmentWifiSwitchInstallGuideCommonBinding.f36069o.o(true);
            fragmentWifiSwitchInstallGuideCommonBinding.f36069o.setProgress(0.0f);
            fragmentWifiSwitchInstallGuideCommonBinding.f36069o.q();
        }
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    public void sd() {
        if (j.c(kd(), DeviceRegistry.SmartPlug.KS240)) {
            BasePageFragment.Vc(this, WiFiSwitchInstallIdentifyLineWireFragment.class, null, 2, null);
        } else {
            BasePageFragment.Vc(this, WiFiSwitchInstallIdentifyLineAndLoadWiresFragment.class, null, 2, null);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    /* JADX INFO: renamed from: ud, reason: from getter */
    protected WiFiSwitchInstallGuideViewData getMViewData() {
        return this.mViewData;
    }
}
