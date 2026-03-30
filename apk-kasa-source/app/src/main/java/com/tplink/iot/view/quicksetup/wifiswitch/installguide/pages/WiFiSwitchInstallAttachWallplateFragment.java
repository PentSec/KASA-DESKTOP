package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallAttachWallplateFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonFragment;", "Lpf0/j;", "sd", "td", "Lux/b;", "ud", "()Lux/b;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallAttachWallplateFragment extends WiFiSwitchInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56814q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56814q.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    public void sd() {
        rd();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonFragment
    public void td() {
        qd();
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
            r12 = this;
            java.lang.String r0 = r12.kd()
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
            r0 = 2131236234(0x7f08158a, float:1.8088684E38)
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
            r0 = 2131236233(0x7f081589, float:1.8088682E38)
        L44:
            r8 = r0
            java.lang.String r0 = r12.kd()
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
            java.lang.String r0 = "svg/wireinguide/fan/2-26.svg"
            goto L83
        L67:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L6e
            goto L77
        L6e:
            java.lang.String r0 = "svg/wireinguide/dimmer/ble/wsd_17.svg"
            goto L83
        L71:
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L85
        L77:
            r0 = 2131101072(0x7f060590, float:1.7814543E38)
            java.lang.String r0 = r12.getString(r0)
            java.lang.String r1 = "getString(R.color.white)"
            kotlin.jvm.internal.j.g(r0, r1)
        L83:
            r11 = r0
            goto L88
        L85:
            java.lang.String r0 = "svg/wireinguide/smartswitch/ble/attach_wall_plate.svg"
            goto L83
        L88:
            ux.b r0 = new ux.b
            r6 = 2131963373(0x7f132ded, float:1.9563498E38)
            r7 = 2131963372(0x7f132dec, float:1.9563496E38)
            r9 = 2131963030(0x7f132c96, float:1.9562802E38)
            r1 = 2131953979(0x7f13093b, float:1.9544444E38)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallAttachWallplateFragment.getMViewData():ux.b");
    }
}
