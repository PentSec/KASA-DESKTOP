package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.annotation.SuppressLint;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import ux.WiFiSwitchInstallGuideViewData;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u001a\u0010\n\u001a\u00020\u00058\u0014X\u0095\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallTurnOffPowerFragment2;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonFragment;", "Lpf0/j;", "initView", "sd", "Lux/b;", "q", "Lux/b;", "ud", "()Lux/b;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallTurnOffPowerFragment2 extends WiFiSwitchInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @SuppressLint({"ResourceType"})
    private final WiFiSwitchInstallGuideViewData mViewData;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f56877r = new LinkedHashMap();

    public WiFiSwitchInstallTurnOffPowerFragment2() {
        String string;
        int i11 = m.i() ? R.color.black_transparent : R.drawable.wifi_switch_install_turn_off_power;
        if (m.i()) {
            string = "svg/wireinguide/common/wsd_02.svg";
        } else {
            string = getString(R.color.white);
            j.g(string, "getString(R.color.white)");
        }
        this.mViewData = new WiFiSwitchInstallGuideViewData(R.string.wifi_switch_install_turn_off_power_title, R.string.switch_install_guide_tip1, i11, R.string.wifi_switch_install_turn_off_power_button, null, string, 16, null);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56877r.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        boolean z11 = false;
        if (j.c(kd(), DeviceRegistry.SmartPlug.KS240)) {
            String string = getString(R.string.hs220_qig_turn_off_highlighted);
            j.g(string, "getString(R.string.hs220_qig_turn_off_highlighted)");
            String string2 = getString(R.string.hs220_qig_turn_off_power_detail, getString(R.string.hs220_qig_turn_off_highlighted));
            j.g(string2, "getString(R.string.hs220…ig_turn_off_highlighted))");
            int color = ContextCompat.getColor(requireContext(), R.color.common_iot_red);
            SpannableString spannableString = new SpannableString(string2);
            int iQ = StringsKt__StringsKt.Q(string2, string, 0, false, 6, null);
            int iQ2 = StringsKt__StringsKt.Q(string2, string, 0, false, 6, null) + string.length();
            if (iQ >= 0 && iQ < iQ2) {
                z11 = true;
            }
            if (z11) {
                spannableString.setSpan(new ForegroundColorSpan(color), iQ, iQ2, 33);
                spannableString.setSpan(new StyleSpan(1), iQ, iQ2, 33);
            }
            ((FragmentWifiSwitchInstallGuideCommonBinding) getMBinding()).f36067i.setText(spannableString);
            return;
        }
        String string3 = getString(R.string.switch_install_guide_turn_off_power_red_part);
        j.g(string3, "getString(R.string.switc…_turn_off_power_red_part)");
        String string4 = getString(R.string.switch_install_guide_tip1);
        j.g(string4, "getString(R.string.switch_install_guide_tip1)");
        int color2 = ContextCompat.getColor(requireContext(), R.color.common_iot_red);
        SpannableString spannableString2 = new SpannableString(string4);
        int iQ3 = StringsKt__StringsKt.Q(string4, string3, 0, false, 6, null);
        int iQ4 = StringsKt__StringsKt.Q(string4, string3, 0, false, 6, null) + string3.length();
        if (iQ3 >= 0 && iQ3 < iQ4) {
            z11 = true;
        }
        if (z11) {
            spannableString2.setSpan(new ForegroundColorSpan(color2), iQ3, iQ4, 33);
            spannableString2.setSpan(new StyleSpan(1), iQ3, iQ4, 33);
        }
        ((FragmentWifiSwitchInstallGuideCommonBinding) getMBinding()).f36067i.setText(spannableString2);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    public void sd() {
        if (j.c(kd(), DeviceRegistry.SmartPlug.KS240)) {
            BasePageFragment.Vc(this, WiFiSwitchInstallLabelLineWireFragment.class, null, 2, null);
        } else {
            BasePageFragment.Vc(this, WiFiSwitchInstallLabelLineAndLoadWiresFragment.class, null, 2, null);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    /* JADX INFO: renamed from: ud, reason: from getter */
    protected WiFiSwitchInstallGuideViewData getMViewData() {
        return this.mViewData;
    }
}
