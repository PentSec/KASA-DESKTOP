package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.annotation.SuppressLint;
import android.view.View;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import ux.WiFiSwitchInstallGuideKasaViewData;

/* JADX INFO: compiled from: WifiSwitchInstallGuideKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u001a\u0010\t\u001a\u00020\u00048\u0014X\u0095\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchDoubleCheckWiresKasaStyleFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonKasaStyleFragment;", "Lpf0/j;", "td", "Lux/a;", "q", "Lux/a;", "yd", "()Lux/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchDoubleCheckWiresKasaStyleFragment extends WiFiSwitchInstallGuideCommonKasaStyleFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f56808r = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @SuppressLint({"ResourceType"})
    private final WiFiSwitchInstallGuideKasaViewData mViewData = new WiFiSwitchInstallGuideKasaViewData(R.string.hs220_qig_double_check_wires, R.string.hs220_qig_double_check_wires_detail, R.string.common_next, null, null, "svg/wireinguide/common/wsd_14.svg", null, 88, null);

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56808r.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    public void td() {
        BasePageFragment.Vc(this, WiFiSwitchInstallDeviceKasaStyleFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    /* JADX INFO: renamed from: yd, reason: from getter */
    protected WiFiSwitchInstallGuideKasaViewData getMViewData() {
        return this.mViewData;
    }
}
