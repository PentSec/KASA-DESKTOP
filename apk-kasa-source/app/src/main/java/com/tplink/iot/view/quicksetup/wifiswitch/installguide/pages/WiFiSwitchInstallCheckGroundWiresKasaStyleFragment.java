package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.annotation.SuppressLint;
import android.view.View;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import ux.WiFiSwitchInstallGuideKasaViewData;

/* JADX INFO: compiled from: WifiSwitchInstallGuideKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallCheckGroundWiresKasaStyleFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonKasaStyleFragment;", "Lpf0/j;", "td", "ud", "Lux/a;", "yd", "()Lux/a;", "mViewData", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallCheckGroundWiresKasaStyleFragment extends WiFiSwitchInstallGuideCommonKasaStyleFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f56818s = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56819q = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallCheckGroundWiresKasaStyleFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WifiSwitchInstallGuideKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallCheckGroundWiresKasaStyleFragment$a;", "", "", "hasGround", "Z", "a", "()Z", "setHasGround", "(Z)V", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final boolean a() {
            return WiFiSwitchInstallCheckGroundWiresKasaStyleFragment.f56818s;
        }

        private Companion() {
        }
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56819q.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    public void td() {
        f56818s = true;
        BasePageFragment.Vc(this, WiFiSwitchInstallLabelGroundWiresKasaStyleFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    public void ud() {
        f56818s = false;
        String strKd = kd();
        if (j.c(strKd, DeviceRegistry.SmartPlug.HS220)) {
            BasePageFragment.Vc(this, WiFiSwitchInstallTurnOnPowerKasaStyleFragment.class, null, 2, null);
        } else if (j.c(strKd, DeviceRegistry.SmartPlug.HS200)) {
            BasePageFragment.Vc(this, WiFiSwitchInstallIdentifyLabelLoadWiresKasaStyleFragment.class, null, 2, null);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    @SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: yd */
    protected WiFiSwitchInstallGuideKasaViewData getMViewData() {
        return new WiFiSwitchInstallGuideKasaViewData(R.string.hs220_qig_do_you_have_ground_wire, R.string.hs220_qig_do_you_have_ground_wire_detail, R.string.button_yes, Integer.valueOf(R.string.button_no), null, "svg/wireinguide/common/wsd_08.svg", null, 80, null);
    }
}
