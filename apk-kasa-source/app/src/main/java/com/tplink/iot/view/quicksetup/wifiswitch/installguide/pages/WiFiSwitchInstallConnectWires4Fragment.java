package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.view.View;
import com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallConnectWires4Fragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonFragment;", "Lpf0/j;", "initView", "sd", "Lux/b;", "ud", "()Lux/b;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallConnectWires4Fragment extends WiFiSwitchInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56826q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56826q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        FragmentWifiSwitchInstallGuideCommonBinding fragmentWifiSwitchInstallGuideCommonBinding = (FragmentWifiSwitchInstallGuideCommonBinding) getMBinding();
        if (j.c(kd(), DeviceRegistry.SmartPlug.KS205) || j.c(kd(), DeviceRegistry.SmartPlug.KS225)) {
            fragmentWifiSwitchInstallGuideCommonBinding.f36069o.setVisibility(0);
            fragmentWifiSwitchInstallGuideCommonBinding.f36066g.setVisibility(8);
            fragmentWifiSwitchInstallGuideCommonBinding.f36069o.setAnimation(j.c(kd(), DeviceRegistry.SmartPlug.KS225) ? "lottie/wireinguide/dimmer/ble/wsd_15_k1.json" : "lottie/wireinguide/smartswitch/ble/connect_the_wires_a.json");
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
        BasePageFragment.Vc(this, WiFiSwitchInstallDoubleCheckWiresFragment.class, null, 2, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    @android.annotation.SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: ud */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected ux.WiFiSwitchInstallGuideViewData getMViewData() {
        /*
            r10 = this;
            java.lang.String r0 = r10.kd()
            int r1 = r0.hashCode()
            switch(r1) {
                case 71786319: goto L2b;
                case 71786381: goto L22;
                case 78278850: goto L15;
                case 78279005: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L38
        Lc:
            java.lang.String r1 = "S505D"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1e
            goto L38
        L15:
            java.lang.String r1 = "S500D"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1e
            goto L38
        L1e:
            r0 = 2131236245(0x7f081595, float:1.8088707E38)
            goto L3b
        L22:
            java.lang.String r1 = "KS225"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L34
            goto L38
        L2b:
            java.lang.String r1 = "KS205"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L34
            goto L38
        L34:
            r0 = 2131099757(0x7f06006d, float:1.7811876E38)
            goto L3b
        L38:
            r0 = 2131236244(0x7f081594, float:1.8088705E38)
        L3b:
            r4 = r0
            ux.b r0 = new ux.b
            r2 = 2131963376(0x7f132df0, float:1.9563504E38)
            r3 = 2131963375(0x7f132def, float:1.9563502E38)
            r5 = 2131953898(0x7f1308ea, float:1.954428E38)
            r6 = 0
            java.lang.String r7 = "svg/wireinguide/dimmer/wsd_13_k_4.svg"
            r8 = 16
            r9 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallConnectWires4Fragment.getMViewData():ux.b");
    }
}
