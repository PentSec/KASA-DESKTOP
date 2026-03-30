package com.tplink.iot.devices.wifiswitch.view;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.LayoutWifiSwitchSettingsFeatureExtBinding;
import com.tplink.iot.devicecommon.feature.LedStatusFeature;
import com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity;
import com.tplink.iot.devicefeature.defaultstates.IoTDefaultStatesActivity;
import com.tplink.iot.devices.switches.view.SwitchSetDelayOffActivity;
import com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingTestActivity;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffState;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import uo.v;

/* JADX INFO: compiled from: WiFiSwitchSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0014R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/WiFiSwitchSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "info", "Lpf0/j;", "Oh", "Landroid/widget/FrameLayout;", "flFeatureExt", "lh", "subscribeToViewModel", "initView", "Landroid/view/View;", "v", "onClick", "onResume", "Lcom/tplink/iot/databinding/LayoutWifiSwitchSettingsFeatureExtBinding;", "g", "Lcom/tplink/iot/databinding/LayoutWifiSwitchSettingsFeatureExtBinding;", "mFeatureExtBinding", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchSettingsActivity extends IoTSettingsBaseActivity<WiFiSwitchSettingsViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutWifiSwitchSettingsFeatureExtBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f41875i = new LinkedHashMap();

    public WiFiSwitchSettingsActivity() {
        super(WiFiSwitchSettingsViewModel.class);
    }

    public static final /* synthetic */ WiFiSwitchSettingsViewModel Mh(WiFiSwitchSettingsActivity wiFiSwitchSettingsActivity) {
        return wiFiSwitchSettingsActivity.qh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Oh(DelayActionInfoBean delayActionInfoBean) {
        LayoutWifiSwitchSettingsFeatureExtBinding layoutWifiSwitchSettingsFeatureExtBinding = null;
        if (delayActionInfoBean.getEnabled()) {
            LayoutWifiSwitchSettingsFeatureExtBinding layoutWifiSwitchSettingsFeatureExtBinding2 = this.mFeatureExtBinding;
            if (layoutWifiSwitchSettingsFeatureExtBinding2 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutWifiSwitchSettingsFeatureExtBinding = layoutWifiSwitchSettingsFeatureExtBinding2;
            }
            layoutWifiSwitchSettingsFeatureExtBinding.f38532d.setItemInfo(getString(R.string.time_seconds, Integer.valueOf(delayActionInfoBean.getTime())));
            return;
        }
        LayoutWifiSwitchSettingsFeatureExtBinding layoutWifiSwitchSettingsFeatureExtBinding3 = this.mFeatureExtBinding;
        if (layoutWifiSwitchSettingsFeatureExtBinding3 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
        } else {
            layoutWifiSwitchSettingsFeatureExtBinding = layoutWifiSwitchSettingsFeatureExtBinding3;
        }
        layoutWifiSwitchSettingsFeatureExtBinding.f38532d.setItemInfo(getString(R.string.item_disabled));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void initView() {
        super.initView();
        LedStatusFeature.Companion companion = LedStatusFeature.INSTANCE;
        String mDeviceIdMD5 = getMDeviceIdMD5();
        LayoutWifiSwitchSettingsFeatureExtBinding layoutWifiSwitchSettingsFeatureExtBinding = this.mFeatureExtBinding;
        if (layoutWifiSwitchSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutWifiSwitchSettingsFeatureExtBinding = null;
        }
        companion.a(this, mDeviceIdMD5, layoutWifiSwitchSettingsFeatureExtBinding.f38534f);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void lh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_wifi_switch_settings_feature_ext, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(\n            lay…eatureExt, true\n        )");
        LayoutWifiSwitchSettingsFeatureExtBinding layoutWifiSwitchSettingsFeatureExtBinding = (LayoutWifiSwitchSettingsFeatureExtBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutWifiSwitchSettingsFeatureExtBinding;
        if (layoutWifiSwitchSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutWifiSwitchSettingsFeatureExtBinding = null;
        }
        zh(layoutWifiSwitchSettingsFeatureExtBinding);
        wh(true);
        View view = ph().f25785b;
        kotlin.jvm.internal.j.g(view, "mBinding.featureExtBottomDivider");
        view.setVisibility(8);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_brightness_preset) {
            v.h(getMDeviceIdMD5());
            gotoActivityByDeviceIdMD5(WiFiSwitchBrightnessPresetActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_default_state) {
            gotoActivityByDeviceIdMD5(IoTDefaultStatesActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_light_on_off_gradually) {
            v.g(getMDeviceIdMD5());
            gotoActivityByDeviceIdMD5(WiFiSwitchLightOnOffGraduallyActivity.class, getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_delay_off) {
            gotoActivityByDeviceIdMD5(SwitchSetDelayOffActivity.class, getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_dimming_calibration) {
            gotoActivityByDeviceIdMD5(WiFiSwitchDimmingTestActivity.class, getMDeviceIdMD5());
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (qh().getIsSupportBrightness().get()) {
            qh().Q0().C();
        } else {
            qh().F0();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<DelayActionInfoBean> liveDataG0 = qh().G0();
        final yf0.l<DelayActionInfoBean, pf0.j> lVar = new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.WiFiSwitchSettingsActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DelayActionInfoBean delayActionInfoBean) {
                invoke2(delayActionInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DelayActionInfoBean delayActionInfoBean) {
                if (delayActionInfoBean != null) {
                    WiFiSwitchSettingsActivity.this.Oh(delayActionInfoBean);
                }
            }
        };
        liveDataG0.observe(this, new Observer() { // from class: com.tplink.iot.devices.wifiswitch.view.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchSettingsActivity.Ph(lVar, obj);
            }
        });
        LiveData<OnOffGraduallyInfoResult> liveDataR0 = qh().R0();
        final yf0.l<OnOffGraduallyInfoResult, pf0.j> lVar2 = new yf0.l<OnOffGraduallyInfoResult, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.WiFiSwitchSettingsActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
                invoke2(onOffGraduallyInfoResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
                OnOffState off_state;
                OnOffState on_state;
                boolean zC = false;
                LayoutWifiSwitchSettingsFeatureExtBinding layoutWifiSwitchSettingsFeatureExtBinding = null;
                if (!((onOffGraduallyInfoResult == null || (on_state = onOffGraduallyInfoResult.getOn_state()) == null) ? false : kotlin.jvm.internal.j.c(on_state.getEnable(), Boolean.TRUE))) {
                    if (onOffGraduallyInfoResult != null && (off_state = onOffGraduallyInfoResult.getOff_state()) != null) {
                        zC = kotlin.jvm.internal.j.c(off_state.getEnable(), Boolean.TRUE);
                    }
                    if (!zC) {
                        LayoutWifiSwitchSettingsFeatureExtBinding layoutWifiSwitchSettingsFeatureExtBinding2 = WiFiSwitchSettingsActivity.this.mFeatureExtBinding;
                        if (layoutWifiSwitchSettingsFeatureExtBinding2 == null) {
                            kotlin.jvm.internal.j.y("mFeatureExtBinding");
                        } else {
                            layoutWifiSwitchSettingsFeatureExtBinding = layoutWifiSwitchSettingsFeatureExtBinding2;
                        }
                        layoutWifiSwitchSettingsFeatureExtBinding.f38535g.setItemInfo(WiFiSwitchSettingsActivity.this.getString(R.string.common_off));
                        return;
                    }
                }
                LayoutWifiSwitchSettingsFeatureExtBinding layoutWifiSwitchSettingsFeatureExtBinding3 = WiFiSwitchSettingsActivity.this.mFeatureExtBinding;
                if (layoutWifiSwitchSettingsFeatureExtBinding3 == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                } else {
                    layoutWifiSwitchSettingsFeatureExtBinding = layoutWifiSwitchSettingsFeatureExtBinding3;
                }
                layoutWifiSwitchSettingsFeatureExtBinding.f38535g.setItemInfo(WiFiSwitchSettingsActivity.this.getString(R.string.common_on));
            }
        };
        liveDataR0.observe(this, new Observer() { // from class: com.tplink.iot.devices.wifiswitch.view.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchSettingsActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
        LiveData<IoTWiFiSwitchDevice> liveDataH0 = qh().H0();
        final yf0.l<IoTWiFiSwitchDevice, pf0.j> lVar3 = new yf0.l<IoTWiFiSwitchDevice, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.WiFiSwitchSettingsActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
                invoke2(ioTWiFiSwitchDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
                LayoutWifiSwitchSettingsFeatureExtBinding layoutWifiSwitchSettingsFeatureExtBinding = null;
                String strA = com.tplink.iot.devicefeature.defaultstates.b.a(WiFiSwitchSettingsActivity.this, ioTWiFiSwitchDevice != null ? ioTWiFiSwitchDevice.getDefaultStates() : null, WiFiSwitchSettingsActivity.Mh(WiFiSwitchSettingsActivity.this).getDefaultStatesTextHelper());
                LayoutWifiSwitchSettingsFeatureExtBinding layoutWifiSwitchSettingsFeatureExtBinding2 = WiFiSwitchSettingsActivity.this.mFeatureExtBinding;
                if (layoutWifiSwitchSettingsFeatureExtBinding2 == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                } else {
                    layoutWifiSwitchSettingsFeatureExtBinding = layoutWifiSwitchSettingsFeatureExtBinding2;
                }
                layoutWifiSwitchSettingsFeatureExtBinding.f38531c.setItemInfo(strA);
            }
        };
        liveDataH0.observe(this, new Observer() { // from class: com.tplink.iot.devices.wifiswitch.view.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchSettingsActivity.Qh(lVar3, obj);
            }
        });
    }
}
