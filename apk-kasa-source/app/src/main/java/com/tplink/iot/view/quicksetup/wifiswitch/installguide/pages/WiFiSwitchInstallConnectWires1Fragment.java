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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallConnectWires1Fragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonFragment;", "Lpf0/j;", "initView", "sd", "Lux/b;", "ud", "()Lux/b;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallConnectWires1Fragment extends WiFiSwitchInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56823q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56823q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        FragmentWifiSwitchInstallGuideCommonBinding fragmentWifiSwitchInstallGuideCommonBinding = (FragmentWifiSwitchInstallGuideCommonBinding) getMBinding();
        if (j.c(kd(), DeviceRegistry.SmartPlug.KS205) || j.c(kd(), DeviceRegistry.SmartPlug.KS225)) {
            fragmentWifiSwitchInstallGuideCommonBinding.f36069o.setVisibility(8);
            fragmentWifiSwitchInstallGuideCommonBinding.f36066g.setVisibility(0);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    public void sd() {
        if (j.c(kd(), DeviceRegistry.SmartPlug.KS205) || j.c(kd(), DeviceRegistry.SmartPlug.KS225)) {
            BasePageFragment.Vc(this, WiFiSwitchInstallDoubleCheckWiresFragment.class, null, 2, null);
        } else {
            BasePageFragment.Vc(this, WiFiSwitchInstallConnectWires2Fragment.class, null, 2, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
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
            r13 = this;
            java.lang.String r0 = r13.kd()
            int r1 = r0.hashCode()
            java.lang.String r2 = "KS225"
            java.lang.String r3 = "KS205"
            switch(r1) {
                case 71786319: goto L2d;
                case 71786381: goto L26;
                case 78278850: goto L19;
                case 78279005: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L38
        L10:
            java.lang.String r1 = "S505D"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L38
        L19:
            java.lang.String r1 = "S500D"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L38
        L22:
            r0 = 2131236239(0x7f08158f, float:1.8088695E38)
            goto L3b
        L26:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L34
            goto L38
        L2d:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L34
            goto L38
        L34:
            r0 = 2131099757(0x7f06006d, float:1.7811876E38)
            goto L3b
        L38:
            r0 = 2131236238(0x7f08158e, float:1.8088693E38)
        L3b:
            r7 = r0
            java.lang.String r0 = r13.kd()
            boolean r1 = kotlin.jvm.internal.j.c(r0, r3)
            if (r1 == 0) goto L4a
            java.lang.String r0 = "svg/wireinguide/smartswitch/ic_ks205_connect_wires.svg"
        L48:
            r10 = r0
            goto L60
        L4a:
            boolean r0 = kotlin.jvm.internal.j.c(r0, r2)
            if (r0 == 0) goto L53
            java.lang.String r0 = "svg/wireinguide/smartswitch/ic_ks225_connect_wires.svg"
            goto L48
        L53:
            r0 = 2131101072(0x7f060590, float:1.7814543E38)
            java.lang.String r0 = r13.getString(r0)
            java.lang.String r1 = "getString(R.color.white)"
            kotlin.jvm.internal.j.g(r0, r1)
            goto L48
        L60:
            ux.b r0 = new ux.b
            r5 = 2131963376(0x7f132df0, float:1.9563504E38)
            r6 = 2131963375(0x7f132def, float:1.9563502E38)
            r8 = 2131953898(0x7f1308ea, float:1.954428E38)
            r9 = 0
            r11 = 16
            r12 = 0
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallConnectWires1Fragment.getMViewData():ux.b");
    }
}
