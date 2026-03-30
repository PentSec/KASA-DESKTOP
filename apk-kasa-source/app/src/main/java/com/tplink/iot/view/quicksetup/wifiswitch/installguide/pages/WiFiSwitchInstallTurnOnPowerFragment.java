package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ux.WiFiSwitchInstallGuideViewData;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u001a\u0010\n\u001a\u00020\u00058\u0014X\u0095\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallTurnOnPowerFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonFragment;", "Lpf0/j;", "initView", "sd", "Lux/b;", "q", "Lux/b;", "ud", "()Lux/b;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallTurnOnPowerFragment extends WiFiSwitchInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @SuppressLint({"ResourceType"})
    private final WiFiSwitchInstallGuideViewData mViewData;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f56881r = new LinkedHashMap();

    public WiFiSwitchInstallTurnOnPowerFragment() {
        String string;
        int i11 = m.i() ? R.color.black_transparent : R.drawable.wifi_switch_install_turn_on_power;
        if (m.i()) {
            string = "svg/wireinguide/common/wsd_16.svg";
        } else {
            string = getString(R.color.white);
            j.g(string, "getString(R.color.white)");
        }
        this.mViewData = new WiFiSwitchInstallGuideViewData(R.string.wifi_switch_install_turn_on_power_title, R.string.wifi_switch_install_turn_on_power_hint_part_1, i11, R.string.common_next, null, string, 16, null);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56881r.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        String string = getString(R.string.wifi_switch_install_turn_on_power_hint_part_1);
        j.g(string, "getString(R.string.wifi_…urn_on_power_hint_part_1)");
        w0.f(((FragmentWifiSwitchInstallGuideCommonBinding) getMBinding()).f36067i, string + ' ' + getString(R.string.wifi_switch_install_turn_on_power_hint_part_2), string, ContextCompat.getColor(requireContext(), R.color.common_iot_red));
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    public void sd() {
        BasePageFragment.Vc(this, WiFiSwitchInstallAttachWallplateFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    /* JADX INFO: renamed from: ud, reason: from getter */
    protected WiFiSwitchInstallGuideViewData getMViewData() {
        return this.mViewData;
    }
}
