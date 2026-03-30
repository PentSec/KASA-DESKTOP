package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.annotation.SuppressLint;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import kotlin.text.StringsKt__StringsKt;
import ux.WiFiSwitchInstallGuideViewData;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u001a\u0010\n\u001a\u00020\u00058\u0014X\u0095\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallIdentifyLineAndLoadWiresFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonFragment;", "Lpf0/j;", "initView", "sd", "Lux/b;", "q", "Lux/b;", "ud", "()Lux/b;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallIdentifyLineAndLoadWiresFragment extends WiFiSwitchInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @SuppressLint({"ResourceType"})
    private final WiFiSwitchInstallGuideViewData mViewData;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f56850r = new LinkedHashMap();

    public WiFiSwitchInstallIdentifyLineAndLoadWiresFragment() {
        String string;
        int i11 = m.i() ? R.color.black_transparent : R.drawable.wifi_switch_install_double_check_power;
        if (m.i()) {
            string = "svg/wireinguide/dimmer/wsd_10_2.svg";
        } else {
            string = getString(R.color.white);
            j.g(string, "getString(R.color.white)");
        }
        this.mViewData = new WiFiSwitchInstallGuideViewData(R.string.wifi_switch_install_identify_line_and_load_wires_title, R.string.wifi_switch_install_identify_line_and_load_wires_hint, i11, R.string.wifi_switch_install_identify_line_and_load_wires_button, null, string, 16, null);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56850r.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        String string = getString(R.string.wifi_switch_install_line_wire);
        j.g(string, "getString(R.string.wifi_switch_install_line_wire)");
        String string2 = getString(R.string.wifi_switch_install_load_wire);
        j.g(string2, "getString(R.string.wifi_switch_install_load_wire)");
        StringBuilder sb2 = new StringBuilder();
        p pVar = p.f81172a;
        String string3 = getString(R.string.dimming_calibration_step_x);
        j.g(string3, "getString(R.string.dimming_calibration_step_x)");
        boolean z11 = false;
        String str = String.format(string3, Arrays.copyOf(new Object[]{"1"}, 1));
        j.g(str, "format(format, *args)");
        sb2.append(str);
        sb2.append(' ');
        sb2.append(getString(R.string.wifi_switch_install_identify_line_and_load_wires_hint1));
        sb2.append('\n');
        String string4 = getString(R.string.dimming_calibration_step_x);
        j.g(string4, "getString(R.string.dimming_calibration_step_x)");
        String str2 = String.format(string4, Arrays.copyOf(new Object[]{ExifInterface.GPS_MEASUREMENT_2D}, 1));
        j.g(str2, "format(format, *args)");
        sb2.append(str2);
        sb2.append(' ');
        sb2.append(getString(R.string.wifi_switch_install_identify_line_and_load_wires_hint, string, string2));
        String string5 = sb2.toString();
        int color = ContextCompat.getColor(requireContext(), R.color.common_iot_dark_black);
        SpannableString spannableString = new SpannableString(string5);
        int iQ = StringsKt__StringsKt.Q(string5, string, 0, false, 6, null);
        int iQ2 = StringsKt__StringsKt.Q(string5, string, 0, false, 6, null) + string.length();
        if (iQ >= 0 && iQ < iQ2) {
            spannableString.setSpan(new ForegroundColorSpan(color), iQ, iQ2, 33);
            spannableString.setSpan(new StyleSpan(1), iQ, iQ2, 33);
        }
        int iQ3 = StringsKt__StringsKt.Q(string5, string2, 0, false, 6, null);
        int iQ4 = StringsKt__StringsKt.Q(string5, string2, 0, false, 6, null) + string2.length();
        if (iQ3 >= 0 && iQ3 < iQ4) {
            z11 = true;
        }
        if (z11) {
            spannableString.setSpan(new ForegroundColorSpan(color), iQ3, iQ4, 33);
            spannableString.setSpan(new StyleSpan(1), iQ3, iQ4, 33);
        }
        ((FragmentWifiSwitchInstallGuideCommonBinding) getMBinding()).f36067i.setText(spannableString);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    public void sd() {
        BasePageFragment.Vc(this, WiFiSwitchInstallTurnOffPowerFragment2.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    /* JADX INFO: renamed from: ud, reason: from getter */
    protected WiFiSwitchInstallGuideViewData getMViewData() {
        return this.mViewData;
    }
}
