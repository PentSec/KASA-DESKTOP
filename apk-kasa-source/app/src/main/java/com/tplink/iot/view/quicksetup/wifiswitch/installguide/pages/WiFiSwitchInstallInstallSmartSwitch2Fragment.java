package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.view.View;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallInstallSmartSwitch2Fragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonFragment;", "Lpf0/j;", "sd", "Lux/b;", "ud", "()Lux/b;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallInstallSmartSwitch2Fragment extends WiFiSwitchInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56854q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56854q.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    public void sd() {
        if (j.c(kd(), DeviceRegistry.SmartPlug.KS240)) {
            BasePageFragment.Vc(this, WiFiSwitchInstallAttachWallplateFragment.class, null, 2, null);
        } else {
            BasePageFragment.Vc(this, WiFiSwitchInstallTurnOnPowerFragment.class, null, 2, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    @android.annotation.SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: ud */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected ux.WiFiSwitchInstallGuideViewData getMViewData() {
        /*
            r14 = this;
            java.lang.String r0 = r14.kd()
            int r1 = r0.hashCode()
            java.lang.String r2 = "KS240"
            java.lang.String r3 = "KS225"
            java.lang.String r4 = "KS205"
            switch(r1) {
                case 71786319: goto L36;
                case 71786381: goto L2f;
                case 71786438: goto L28;
                case 78278850: goto L1b;
                case 78279005: goto L12;
                default: goto L11;
            }
        L11:
            goto L41
        L12:
            java.lang.String r1 = "S505D"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L24
            goto L41
        L1b:
            java.lang.String r1 = "S500D"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L24
            goto L41
        L24:
            r0 = 2131236256(0x7f0815a0, float:1.808873E38)
            goto L44
        L28:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L3d
            goto L41
        L2f:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L3d
            goto L41
        L36:
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L3d
            goto L41
        L3d:
            r0 = 2131099757(0x7f06006d, float:1.7811876E38)
            goto L44
        L41:
            r0 = 2131236259(0x7f0815a3, float:1.8088735E38)
        L44:
            r8 = r0
            java.lang.String r0 = r14.kd()
            int r1 = r0.hashCode()
            r5 = 71786319(0x4475f4f, float:2.3436101E-36)
            if (r1 == r5) goto L71
            r4 = 71786381(0x4475f8d, float:2.3436212E-36)
            if (r1 == r4) goto L67
            r3 = 71786438(0x4475fc6, float:2.3436315E-36)
            if (r1 == r3) goto L5d
            goto L77
        L5d:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L64
            goto L77
        L64:
            java.lang.String r0 = "svg/wireinguide/fan/2-25.svg"
            goto L83
        L67:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L6e
            goto L77
        L6e:
            java.lang.String r0 = "svg/wireinguide/dimmer/ble/wsd_15.svg"
            goto L83
        L71:
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L85
        L77:
            r0 = 2131101072(0x7f060590, float:1.7814543E38)
            java.lang.String r0 = r14.getString(r0)
            java.lang.String r1 = "getString(R.color.white)"
            kotlin.jvm.internal.j.g(r0, r1)
        L83:
            r11 = r0
            goto L88
        L85:
            java.lang.String r0 = "svg/wireinguide/smartswitch/ble/install_switch.svg"
            goto L83
        L88:
            ux.b r0 = new ux.b
            r6 = 2131963395(0x7f132e03, float:1.9563542E38)
            r7 = 2131963394(0x7f132e02, float:1.956354E38)
            r9 = 2131953898(0x7f1308ea, float:1.954428E38)
            r10 = 0
            r12 = 16
            r13 = 0
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallInstallSmartSwitch2Fragment.getMViewData():ux.b");
    }
}
