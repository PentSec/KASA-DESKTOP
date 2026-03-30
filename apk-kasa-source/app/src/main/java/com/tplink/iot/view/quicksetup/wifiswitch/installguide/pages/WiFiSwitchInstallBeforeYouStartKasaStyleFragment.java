package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.view.View;
import com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonKasaStyleBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WifiSwitchInstallGuideKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00068UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallBeforeYouStartKasaStyleFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonKasaStyleFragment;", "Lpf0/j;", "initView", "td", "sd", "Lux/a;", "yd", "()Lux/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallBeforeYouStartKasaStyleFragment extends WiFiSwitchInstallGuideCommonKasaStyleFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56816q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56816q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        ((FragmentWifiSwitchInstallGuideCommonKasaStyleBinding) getMBinding()).f36079e.setVisibility(8);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    public void sd() {
        super.sd();
        rd();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    public void td() {
        BasePageFragment.Vc(this, WiFiSwitchLetsGetStartedKasaStyleFragment.class, null, 2, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    @android.annotation.SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: yd */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected ux.WiFiSwitchInstallGuideKasaViewData getMViewData() {
        /*
            r14 = this;
            java.lang.String r0 = r14.kd()
            int r1 = r0.hashCode()
            java.lang.String r2 = "KS225"
            java.lang.String r3 = "HS220"
            switch(r1) {
                case 69015751: goto L36;
                case 69015813: goto L2c;
                case 71786319: goto L23;
                case 71786381: goto L1c;
                case 71786438: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L42
        L10:
            java.lang.String r1 = "KS240"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L19
            goto L42
        L19:
            java.lang.String r0 = "svg/installguide/fan/before_we_start_background.svg"
            goto L4e
        L1c:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L33
            goto L42
        L23:
            java.lang.String r1 = "KS205"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3f
            goto L42
        L2c:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L33
            goto L42
        L33:
            java.lang.String r0 = "svg/installguide/dimmer/ble/isd_1.svg"
            goto L4e
        L36:
            java.lang.String r1 = "HS200"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3f
            goto L42
        L3f:
            java.lang.String r0 = "svg/installguide/smartswitch/ble/before_we_start_background.svg"
            goto L4e
        L42:
            r0 = 2131101072(0x7f060590, float:1.7814543E38)
            java.lang.String r0 = r14.getString(r0)
            java.lang.String r1 = "getString(R.color.white)"
            kotlin.jvm.internal.j.g(r0, r1)
        L4e:
            r10 = r0
            java.lang.String r0 = r14.kd()
            boolean r1 = kotlin.jvm.internal.j.c(r0, r3)
            if (r1 == 0) goto L5b
            r0 = 1
            goto L5f
        L5b:
            boolean r0 = kotlin.jvm.internal.j.c(r0, r2)
        L5f:
            if (r0 == 0) goto L65
            r0 = 2131955681(0x7f130fe1, float:1.9547896E38)
            goto L68
        L65:
            r0 = 2131961298(0x7f1325d2, float:1.9559289E38)
        L68:
            r6 = r0
            ux.a r0 = new ux.a
            r5 = 2131952473(0x7f130359, float:1.954139E38)
            r7 = 2131955706(0x7f130ffa, float:1.9547947E38)
            r8 = 0
            r1 = 2131951848(0x7f1300e8, float:1.9540122E38)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            r11 = 0
            r12 = 72
            r13 = 0
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallBeforeYouStartKasaStyleFragment.getMViewData():ux.a");
    }
}
