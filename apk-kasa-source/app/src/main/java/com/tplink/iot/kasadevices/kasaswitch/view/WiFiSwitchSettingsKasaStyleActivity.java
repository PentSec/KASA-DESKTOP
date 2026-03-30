package com.tplink.iot.kasadevices.kasaswitch.view;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.LayoutWifiSwitchSettingsExtKasaStyleBinding;
import com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingTestActivity;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.kasadevices.common.view.TapoIoTDefaultStatesActivity;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity;
import com.tplink.iot.kasadevices.tapoplug.view.autooff.AutoOffFeatureKasaStyle;
import com.tplink.iot.kasadevices.tapoplug.view.ledcontrol.TapoLedStatusKasaStyleActivity;
import com.tplink.iot.kasadevices.tapoplug.view.ledcontrol.TapoLedStatusKasaStyleV3Activity;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedNightModeBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WiFiSwitchSettingsKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b,\u0010-J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0014R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010%\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010\u001eR\u0014\u0010'\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010\u001eR\u0014\u0010)\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010\u001eR\u0014\u0010+\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010\u001e¨\u0006."}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/WiFiSwitchSettingsKasaStyleActivity;", "Lcom/tplink/iot/kasadevices/common/view/TapoIoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "info", "Lpf0/j;", "Qh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/LedInfoBean;", "ledInfoBean", "Th", "", "Oh", "Ph", "startStr", "endStr", "Nh", "Landroid/widget/FrameLayout;", "flFeatureExt", "mh", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "onResume", "Lcom/tplink/iot/databinding/LayoutWifiSwitchSettingsExtKasaStyleBinding;", "g", "Lcom/tplink/iot/databinding/LayoutWifiSwitchSettingsExtKasaStyleBinding;", "mFeatureExtBinding", "i", "Ljava/lang/String;", "LED_RULE_ALWAYS", "k", "LED_RULE_NEVER", "o", "LED_RULE_AUTO", "p", "LED_RULE_REVERSE", "q", "LED_RULE_NIGHT_MODE", "r", "NIGHT_MODE_CUSTOM", "s", "NIGHT_NODE_SUNRISE_SUNSET", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchSettingsKasaStyleActivity extends TapoIoTSettingsBaseActivity<WiFiSwitchSettingsViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutWifiSwitchSettingsExtKasaStyleBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String LED_RULE_ALWAYS;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String LED_RULE_NEVER;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final String LED_RULE_AUTO;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final String LED_RULE_REVERSE;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String LED_RULE_NIGHT_MODE;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_MODE_CUSTOM;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_NODE_SUNRISE_SUNSET;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f43017v = new LinkedHashMap();

    public WiFiSwitchSettingsKasaStyleActivity() {
        super(WiFiSwitchSettingsViewModel.class);
        this.LED_RULE_ALWAYS = "always";
        this.LED_RULE_NEVER = "never";
        this.LED_RULE_AUTO = CurrentSmartMode.AUTO_MODE;
        this.LED_RULE_REVERSE = "toggle";
        this.LED_RULE_NIGHT_MODE = "night_mode";
        this.NIGHT_MODE_CUSTOM = "custom";
        this.NIGHT_NODE_SUNRISE_SUNSET = "sunrise_sunset";
    }

    public static final /* synthetic */ WiFiSwitchSettingsViewModel Kh(WiFiSwitchSettingsKasaStyleActivity wiFiSwitchSettingsKasaStyleActivity) {
        return wiFiSwitchSettingsKasaStyleActivity.qh();
    }

    private final String Nh(String startStr, String endStr) {
        return getString(R.string.status_off) + " (" + startStr + '-' + endStr + ')';
    }

    private final String Oh(LedInfoBean ledInfoBean) {
        LedNightModeBean nightMode;
        int iI0;
        int iI02;
        if (TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_ALWAYS)) {
            return getString(R.string.kc_vision_mode_auto);
        }
        if (TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_NEVER)) {
            return getString(R.string.always_off);
        }
        if (TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_NIGHT_MODE) && (nightMode = ledInfoBean.getNightMode()) != null) {
            if (TextUtils.equals(nightMode.getNightModeType(), this.NIGHT_MODE_CUSTOM)) {
                if (nightMode.getStartTime() == null) {
                    iI0 = 1200;
                } else {
                    WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModelQh = qh();
                    Integer startTime = nightMode.getStartTime();
                    kotlin.jvm.internal.j.g(startTime, "ledNightModeBean.startTime");
                    iI0 = wiFiSwitchSettingsViewModelQh.I0(startTime.intValue());
                }
                if (nightMode.getEndTime() == null) {
                    iI02 = 420;
                } else {
                    WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModelQh2 = qh();
                    Integer endTime = nightMode.getEndTime();
                    kotlin.jvm.internal.j.g(endTime, "ledNightModeBean.endTime");
                    iI02 = wiFiSwitchSettingsViewModelQh2.I0(endTime.intValue());
                }
                String strA = com.tplink.libbaseui.base.utils.y.a(this, iI0);
                kotlin.jvm.internal.j.g(strA, "get12And24hourTimeStr(this, startTime)");
                String strA2 = com.tplink.libbaseui.base.utils.y.a(this, iI02);
                kotlin.jvm.internal.j.g(strA2, "get12And24hourTimeStr(this, endTime)");
                return Nh(strA, strA2);
            }
            if (TextUtils.equals(nightMode.getNightModeType(), this.NIGHT_NODE_SUNRISE_SUNSET)) {
                String string = getString(R.string.sunset);
                kotlin.jvm.internal.j.g(string, "getString(R.string.sunset)");
                String string2 = getString(R.string.sunrise);
                kotlin.jvm.internal.j.g(string2, "getString(R.string.sunrise)");
                return Nh(string, string2);
            }
        }
        return null;
    }

    private final String Ph(LedInfoBean ledInfoBean) {
        return TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_ALWAYS) ? getString(R.string.always_on) : TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_NEVER) ? getString(R.string.always_off) : TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_AUTO) ? getString(R.string.synchronous) : TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_REVERSE) ? getString(R.string.inverse) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Qh(DelayActionInfoBean delayActionInfoBean) {
        LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding = null;
        if (delayActionInfoBean.getEnabled()) {
            LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding2 = this.mFeatureExtBinding;
            if (layoutWifiSwitchSettingsExtKasaStyleBinding2 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutWifiSwitchSettingsExtKasaStyleBinding = layoutWifiSwitchSettingsExtKasaStyleBinding2;
            }
            layoutWifiSwitchSettingsExtKasaStyleBinding.f38518d.setRightAnnotationTv(getString(R.string.time_seconds, Integer.valueOf(delayActionInfoBean.getTime())));
            return;
        }
        LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding3 = this.mFeatureExtBinding;
        if (layoutWifiSwitchSettingsExtKasaStyleBinding3 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
        } else {
            layoutWifiSwitchSettingsExtKasaStyleBinding = layoutWifiSwitchSettingsExtKasaStyleBinding3;
        }
        layoutWifiSwitchSettingsExtKasaStyleBinding.f38518d.setRightAnnotationTv(getString(R.string.item_disabled));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Th(LedInfoBean ledInfoBean) {
        LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding = this.mFeatureExtBinding;
        if (layoutWifiSwitchSettingsExtKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutWifiSwitchSettingsExtKasaStyleBinding = null;
        }
        layoutWifiSwitchSettingsExtKasaStyleBinding.f38520f.setRightAnnotationTv(qh().getIsSupportLedControlV3().get() ? Ph(ledInfoBean) : Oh(ledInfoBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void initView() {
        super.initView();
        AutoOffFeatureKasaStyle.Companion aVar = AutoOffFeatureKasaStyle.INSTANCE;
        String mDeviceIdMD5 = getMDeviceIdMD5();
        LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding = this.mFeatureExtBinding;
        LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding2 = null;
        if (layoutWifiSwitchSettingsExtKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutWifiSwitchSettingsExtKasaStyleBinding = null;
        }
        aVar.a(this, mDeviceIdMD5, layoutWifiSwitchSettingsExtKasaStyleBinding.f38515a);
        if (qh().getIsSupportDimmerCustomAction().get()) {
            LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding3 = this.mFeatureExtBinding;
            if (layoutWifiSwitchSettingsExtKasaStyleBinding3 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutWifiSwitchSettingsExtKasaStyleBinding2 = layoutWifiSwitchSettingsExtKasaStyleBinding3;
            }
            layoutWifiSwitchSettingsExtKasaStyleBinding2.f38521g.setItemTitleHint(getString(R.string.smart_dimmer_configuration_title));
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void mh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_wifi_switch_settings_ext_kasa_style, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(\n               …eatureExt, true\n        )");
        LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding = (LayoutWifiSwitchSettingsExtKasaStyleBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutWifiSwitchSettingsExtKasaStyleBinding;
        if (layoutWifiSwitchSettingsExtKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutWifiSwitchSettingsExtKasaStyleBinding = null;
        }
        xh(layoutWifiSwitchSettingsExtKasaStyleBinding);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_brightness_preset) {
            gotoActivityByDeviceIdMD5(WiFiSwitchBrightnessPresetKasaStyleActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_default_state) {
            gotoActivityByDeviceIdMD5(TapoIoTDefaultStatesActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_light_on_off_gradually) {
            if (qh().getIsSupportDimmerCustomAction().get()) {
                gotoActivityByDeviceIdMD5(SwitchDimmerConfigurationActivity.class, getMDeviceIdMD5());
                return;
            } else {
                gotoActivityByDeviceIdMD5(WiFiSwitchLightOnOffGraduallyKasaStyleActivity.class, getMDeviceIdMD5());
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_delay_off) {
            gotoActivityByDeviceIdMD5(SwitchSetDelayOffKasaStyleActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_dimming_calibration) {
            gotoActivityByDeviceIdMD5(WiFiSwitchDimmingTestActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_led) {
            if (qh().getIsSupportLedControlV3().get()) {
                TapoLedStatusKasaStyleV3Activity.ih(this, getMDeviceIdMD5());
                return;
            } else {
                TapoLedStatusKasaStyleActivity.nh(this, getMDeviceIdMD5());
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_smart_switch) {
            gotoActivityByDeviceIdMD5(SmartSwitchActivity.class, getMDeviceIdMD5());
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (qh().getIsSupportBrightness().get()) {
            qh().Q0().C();
        } else {
            qh().F0();
        }
        if (so.a.m(getMDeviceIdMD5())) {
            qh().M0();
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<DelayActionInfoBean> liveDataG0 = qh().G0();
        final yf0.l<DelayActionInfoBean, pf0.j> lVar = new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchSettingsKasaStyleActivity.subscribeToViewModel.1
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
                    WiFiSwitchSettingsKasaStyleActivity.this.Qh(delayActionInfoBean);
                }
            }
        };
        liveDataG0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.u1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchSettingsKasaStyleActivity.Rh(lVar, obj);
            }
        });
        LiveData<IoTWiFiSwitchDevice> liveDataH0 = qh().H0();
        final yf0.l<IoTWiFiSwitchDevice, pf0.j> lVar2 = new yf0.l<IoTWiFiSwitchDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchSettingsKasaStyleActivity.subscribeToViewModel.2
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
                LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding = null;
                String strA = com.tplink.iot.devicefeature.defaultstates.b.a(WiFiSwitchSettingsKasaStyleActivity.this, ioTWiFiSwitchDevice != null ? ioTWiFiSwitchDevice.getDefaultStates() : null, WiFiSwitchSettingsKasaStyleActivity.Kh(WiFiSwitchSettingsKasaStyleActivity.this).getDefaultStatesTextHelper());
                LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding2 = WiFiSwitchSettingsKasaStyleActivity.this.mFeatureExtBinding;
                if (layoutWifiSwitchSettingsExtKasaStyleBinding2 == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutWifiSwitchSettingsExtKasaStyleBinding2 = null;
                }
                layoutWifiSwitchSettingsExtKasaStyleBinding2.f38517c.setRightAnnotationTv(strA);
                String string = ioTWiFiSwitchDevice != null && ioTWiFiSwitchDevice.getSmartSwitchState() ? WiFiSwitchSettingsKasaStyleActivity.this.getString(R.string.common_on) : WiFiSwitchSettingsKasaStyleActivity.this.getString(R.string.common_off);
                kotlin.jvm.internal.j.g(string, "if (device?.smartSwitchS…common_off)\n            }");
                LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding3 = WiFiSwitchSettingsKasaStyleActivity.this.mFeatureExtBinding;
                if (layoutWifiSwitchSettingsExtKasaStyleBinding3 == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutWifiSwitchSettingsExtKasaStyleBinding3 = null;
                }
                layoutWifiSwitchSettingsExtKasaStyleBinding3.f38522i.setRightAnnotationTv(string);
                LayoutWifiSwitchSettingsExtKasaStyleBinding layoutWifiSwitchSettingsExtKasaStyleBinding4 = WiFiSwitchSettingsKasaStyleActivity.this.mFeatureExtBinding;
                if (layoutWifiSwitchSettingsExtKasaStyleBinding4 == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                } else {
                    layoutWifiSwitchSettingsExtKasaStyleBinding = layoutWifiSwitchSettingsExtKasaStyleBinding4;
                }
                ItemSettingLayout2 itemSettingLayout2 = layoutWifiSwitchSettingsExtKasaStyleBinding.f38515a;
                kotlin.jvm.internal.j.g(itemSettingLayout2, "mFeatureExtBinding.itemAutoOff");
                itemSettingLayout2.setVisibility(!(ioTWiFiSwitchDevice != null && ioTWiFiSwitchDevice.getSmartSwitchState()) && so.b.b(ioTWiFiSwitchDevice, EnumIoTComponent.AUTO_OFF) ? 0 : 8);
            }
        };
        liveDataH0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.v1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchSettingsKasaStyleActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
        MediatorLiveData<LedInfoBean> mediatorLiveDataO0 = qh().O0();
        final yf0.l<LedInfoBean, pf0.j> lVar3 = new yf0.l<LedInfoBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchSettingsKasaStyleActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LedInfoBean ledInfoBean) {
                invoke2(ledInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LedInfoBean ledInfoBean) {
                if (ledInfoBean != null) {
                    WiFiSwitchSettingsKasaStyleActivity.this.Th(ledInfoBean);
                }
            }
        };
        mediatorLiveDataO0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.w1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchSettingsKasaStyleActivity.Sh(lVar3, obj);
            }
        });
    }
}
