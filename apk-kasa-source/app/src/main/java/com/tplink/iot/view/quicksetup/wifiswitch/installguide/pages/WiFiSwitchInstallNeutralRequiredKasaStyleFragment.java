package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.core.util.Pair;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonKasaStyleBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ux.WiFiSwitchInstallGuideKasaViewData;

/* JADX INFO: compiled from: WifiSwitchInstallGuideKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00068UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallNeutralRequiredKasaStyleFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonKasaStyleFragment;", "Lpf0/j;", "initView", "td", "ud", "Lux/a;", "yd", "()Lux/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallNeutralRequiredKasaStyleFragment extends WiFiSwitchInstallGuideCommonKasaStyleFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56869q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56869q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        ((FragmentWifiSwitchInstallGuideCommonKasaStyleBinding) getMBinding()).f36076b.setBackgroundResource(R.drawable.selector_floating_button_negative_primary);
        TextViewPlus textViewPlus = ((FragmentWifiSwitchInstallGuideCommonKasaStyleBinding) getMBinding()).f36077c;
        textViewPlus.setTextAppearance(textViewPlus.getContext(), 2132017598);
        textViewPlus.setBackgroundResource(R.drawable.selector_floating_button_negative_with_border);
        textViewPlus.setAnimationRes(new Pair<>(Integer.valueOf(R.drawable.btn_negative_with_border_animation_pressed), Integer.valueOf(R.drawable.btn_negative_with_border_animation_unpressed)));
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    public void td() {
        qd();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    public void ud() {
        BasePageFragment.Vc(this, WiFiSwitchInstalDoYouHaveNeutralWireKasaStyleFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    @SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: yd */
    protected WiFiSwitchInstallGuideKasaViewData getMViewData() {
        return new WiFiSwitchInstallGuideKasaViewData(R.string.hs220_qig_neutral_required, j.c(kd(), DeviceRegistry.SmartPlug.HS220) ? R.string.hs220_qig_dead_end_detail : R.string.tws_deadend_desc, R.string.camera_onboarding_preconfigured_exit, Integer.valueOf(R.string.check_again), null, "svg/wireinguide/common/wsd_06_2.svg", null, 80, null);
    }
}
