package com.tplink.iot.kasadevices.switchstrip.view;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.databinding.LayoutSwitchStripSettingsFeatureExtKasaStyleBinding;
import com.tplink.iot.devices.switches.view.SwitchSetDelayOffActivity;
import com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripSettingsViewModel;
import com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingTestActivity;
import com.tplink.iot.kasadevices.common.view.TapoIoTDefaultStatesActivity;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingLocationSelectActivity;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity;
import com.tplink.iot.kasadevices.common.view.TapoSwitchStripDefaultStatesActivity;
import com.tplink.iot.kasadevices.ftt.KasaDeviceFeatureTutorialActivity;
import com.tplink.iot.kasadevices.kasaswitch.view.SleepModeActivity;
import com.tplink.iot.kasadevices.kasaswitch.view.TapoIoTDeviceInfoCommonKasaStyleActivity;
import com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchBrightnessPresetKasaStyleActivity;
import com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchLightOnOffGraduallyKasaStyleActivity;
import com.tplink.iot.kasadevices.switchstrip.adapter.SwitchStripSettingsKasaStyleAdapter;
import com.tplink.iot.kasadevices.tapoplug.view.ledcontrol.TapoLedStatusKasaStyleActivity;
import com.tplink.iot.kasadevices.tapoplug.view.ledcontrol.TapoLedStatusV2KasaStyleActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplink.libtpnetwork.enumerate.EnumPowerOnState;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: SwitchStripSettingsKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b1\u00102J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\u000f\u001a\u00020\u00052\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0014J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010(\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010#R\u0014\u0010*\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010#R\u0014\u0010,\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010#R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00065"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/view/SwitchStripSettingsKasaStyleActivity;", "Lcom/tplink/iot/kasadevices/common/view/TapoIoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/switchstrip/viewmodel/SwitchStripSettingsViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "info", "Lpf0/j;", "Qh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/LedInfoBean;", "ledInfoBean", "Uh", "", "Ph", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevices", "Vh", "Landroid/widget/FrameLayout;", "flFeatureExt", "mh", "initData", "initView", "onResume", "Landroid/view/View;", "v", "onClick", "subscribeToViewModel", "Lcom/tplink/iot/databinding/LayoutSwitchStripSettingsFeatureExtKasaStyleBinding;", "g", "Lcom/tplink/iot/databinding/LayoutSwitchStripSettingsFeatureExtKasaStyleBinding;", "mFeatureExtBinding", "Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripSettingsKasaStyleAdapter;", "i", "Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripSettingsKasaStyleAdapter;", "adapter", "k", "Ljava/lang/String;", "LED_RULE_ALWAYS", "o", "LED_RULE_NEVER", "p", "LED_RULE_AUTO", "q", "NIGHT_MODE_CUSTOM", "r", "NIGHT_NODE_SUNRISE_SUNSET", "", "s", "I", "startPosition", "<init>", "()V", "w", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchStripSettingsKasaStyleActivity extends TapoIoTSettingsBaseActivity<SwitchStripSettingsViewModel> {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutSwitchStripSettingsFeatureExtKasaStyleBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final SwitchStripSettingsKasaStyleAdapter adapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String LED_RULE_ALWAYS;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final String LED_RULE_NEVER;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final String LED_RULE_AUTO;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_MODE_CUSTOM;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_NODE_SUNRISE_SUNSET;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int startPosition;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f44869v = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripSettingsKasaStyleActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchStripSettingsKasaStyleActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/view/SwitchStripSettingsKasaStyleActivity$a;", "", "Landroid/content/Context;", "context", "", "parentDeviceIdMD5", "", "startPosition", "Lpf0/j;", "a", "START_POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String parentDeviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(parentDeviceIdMD5, "parentDeviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) SwitchStripSettingsKasaStyleActivity.class);
            intent.putExtra("device_id_md5", parentDeviceIdMD5);
            intent.putExtra("start_position", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public SwitchStripSettingsKasaStyleActivity() {
        super(SwitchStripSettingsViewModel.class);
        this.adapter = new SwitchStripSettingsKasaStyleAdapter();
        this.LED_RULE_ALWAYS = "always";
        this.LED_RULE_NEVER = "never";
        this.LED_RULE_AUTO = CurrentSmartMode.AUTO_MODE;
        this.NIGHT_MODE_CUSTOM = "custom";
        this.NIGHT_NODE_SUNRISE_SUNSET = "sunrise_sunset";
        this.startPosition = -1;
    }

    private final String Ph(LedInfoBean ledInfoBean) {
        if (TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_ALWAYS)) {
            return getString(R.string.night_vision_always_on);
        }
        if (TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_NEVER)) {
            return getString(R.string.always_off);
        }
        if (TextUtils.equals(ledInfoBean.getLedRule(), this.LED_RULE_AUTO)) {
            return getString(R.string.setting_auto);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Qh(DelayActionInfoBean delayActionInfoBean) {
        LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding = null;
        if (delayActionInfoBean.getEnabled()) {
            LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding2 = this.mFeatureExtBinding;
            if (layoutSwitchStripSettingsFeatureExtKasaStyleBinding2 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutSwitchStripSettingsFeatureExtKasaStyleBinding = layoutSwitchStripSettingsFeatureExtKasaStyleBinding2;
            }
            layoutSwitchStripSettingsFeatureExtKasaStyleBinding.f38185c.setRightAnnotationTv(getString(R.string.time_seconds, Integer.valueOf(delayActionInfoBean.getTime())));
            return;
        }
        LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding3 = this.mFeatureExtBinding;
        if (layoutSwitchStripSettingsFeatureExtKasaStyleBinding3 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
        } else {
            layoutSwitchStripSettingsFeatureExtKasaStyleBinding = layoutSwitchStripSettingsFeatureExtKasaStyleBinding3;
        }
        layoutSwitchStripSettingsFeatureExtKasaStyleBinding.f38185c.setRightAnnotationTv(getString(R.string.item_disabled));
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
    public static final void Th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Uh(LedInfoBean ledInfoBean) {
        LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding = this.mFeatureExtBinding;
        if (layoutSwitchStripSettingsFeatureExtKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutSwitchStripSettingsFeatureExtKasaStyleBinding = null;
        }
        layoutSwitchStripSettingsFeatureExtKasaStyleBinding.f38188f.setRightAnnotationTv(Ph(ledInfoBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Vh(List<? extends BaseALIoTDevice> list) {
        List<? extends BaseALIoTDevice> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            this.adapter.o(new ArrayList(), false);
        } else {
            this.adapter.o(list, true);
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.startPosition = intent != null ? intent.getIntExtra("start_position", -1) : -1;
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void initView() {
        super.initView();
        ph().f25817v.setVisibility(8);
        ph().f25810i.getRightAnnotationTv().setVisibility(8);
        LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding = null;
        if (this.startPosition != -1) {
            LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding2 = this.mFeatureExtBinding;
            if (layoutSwitchStripSettingsFeatureExtKasaStyleBinding2 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutSwitchStripSettingsFeatureExtKasaStyleBinding = layoutSwitchStripSettingsFeatureExtKasaStyleBinding2;
            }
            layoutSwitchStripSettingsFeatureExtKasaStyleBinding.f38192o.setVisibility(8);
            layoutSwitchStripSettingsFeatureExtKasaStyleBinding.f38191k.setVisibility(8);
            qh().j1(this.startPosition);
            return;
        }
        ph().f25807e.setVisibility(8);
        ph().f25811k.setVisibility(8);
        LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding3 = this.mFeatureExtBinding;
        if (layoutSwitchStripSettingsFeatureExtKasaStyleBinding3 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutSwitchStripSettingsFeatureExtKasaStyleBinding3 = null;
        }
        layoutSwitchStripSettingsFeatureExtKasaStyleBinding3.f38192o.setLayoutManager(new LinearLayoutManager(this));
        LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding4 = this.mFeatureExtBinding;
        if (layoutSwitchStripSettingsFeatureExtKasaStyleBinding4 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
        } else {
            layoutSwitchStripSettingsFeatureExtKasaStyleBinding = layoutSwitchStripSettingsFeatureExtKasaStyleBinding4;
        }
        layoutSwitchStripSettingsFeatureExtKasaStyleBinding.f38192o.setAdapter(this.adapter);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void mh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_switch_strip_settings_feature_ext_kasa_style, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…tyle, flFeatureExt, true)");
        LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding = (LayoutSwitchStripSettingsFeatureExtKasaStyleBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutSwitchStripSettingsFeatureExtKasaStyleBinding;
        if (layoutSwitchStripSettingsFeatureExtKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutSwitchStripSettingsFeatureExtKasaStyleBinding = null;
        }
        xh(layoutSwitchStripSettingsFeatureExtKasaStyleBinding);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        BaseALIoTDevice baseALIoTDevice;
        String deviceId;
        String deviceIdMD5 = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_switch_strip_location) {
            BaseALIoTDevice mBaseALIoTDevice = getMBaseALIoTDevice();
            if (mBaseALIoTDevice == null || (deviceId = mBaseALIoTDevice.getDeviceId()) == null) {
                return;
            }
            TapoIoTSettingLocationSelectActivity.mh(this, deviceId);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_brightness_preset) {
            String strV0 = qh().V0(EnumIoTComponent.BRIGHTNESS);
            if (strV0 != null) {
                gotoActivityByDeviceIdMD5(WiFiSwitchBrightnessPresetKasaStyleActivity.class, strV0);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_default_state) {
            if (qh().W0()) {
                gotoActivityByDeviceIdMD5(TapoSwitchStripDefaultStatesActivity.class, getMDeviceIdMD5());
                return;
            }
            String strV02 = qh().V0(EnumIoTComponent.DEFAULT_STATES);
            if (strV02 != null) {
                gotoActivityByDeviceIdMD5(TapoIoTDefaultStatesActivity.class, strV02);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_light_on_off_gradually) {
            String strL0 = qh().L0();
            if (strL0 != null) {
                gotoActivityByDeviceIdMD5(WiFiSwitchLightOnOffGraduallyKasaStyleActivity.class, strL0);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_delay_off) {
            String strV03 = qh().V0(EnumIoTComponent.DELAY_ACTION);
            if (strV03 != null) {
                gotoActivityByDeviceIdMD5(SwitchSetDelayOffActivity.class, strV03);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_feature_tutorial) {
            KasaDeviceFeatureTutorialActivity.Fh(this, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_dimming_calibration) {
            String strV04 = qh().V0(EnumIoTComponent.DIMMER_CALIBRATION);
            if (strV04 != null) {
                gotoActivityByDeviceIdMD5(WiFiSwitchDimmingTestActivity.class, strV04);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_sleep_mode) {
            String strV05 = qh().V0(EnumIoTComponent.FAN_CONTROL);
            if (strV05 != null) {
                gotoActivityByDeviceIdMD5(SleepModeActivity.class, strV05);
                return;
            }
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.item_device_info) {
            if (numValueOf != null && numValueOf.intValue() == R.id.item_led) {
                if (so.a.a(getMDeviceIdMD5(), EnumIoTComponent.LED) >= 2) {
                    TapoLedStatusV2KasaStyleActivity.uh(this, getMDeviceIdMD5());
                    return;
                } else {
                    TapoLedStatusKasaStyleActivity.nh(this, getMDeviceIdMD5());
                    return;
                }
            }
            if (numValueOf != null && numValueOf.intValue() == R.id.item_group) {
                SwitchStripGroupSettingActivity.INSTANCE.a(this, getMDeviceIdMD5());
                return;
            } else {
                super.onClick(view);
                return;
            }
        }
        BaseALIoTDevice mBaseALIoTDevice2 = getMBaseALIoTDevice();
        boolean z11 = false;
        if (mBaseALIoTDevice2 != null && !mBaseALIoTDevice2.isUserRoleTypeDevice()) {
            z11 = true;
        }
        if (z11) {
            gotoActivityByDeviceIdMD5(TapoIoTDeviceInfoCommonKasaStyleActivity.class, getMDeviceIdMD5());
            return;
        }
        List<BaseALIoTDevice> value = qh().H0().getValue();
        if (value != null && (baseALIoTDevice = (BaseALIoTDevice) CollectionsKt___CollectionsKt.N(value)) != null) {
            deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        }
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        gotoActivityByDeviceIdMD5(TapoIoTDeviceInfoCommonKasaStyleActivity.class, deviceIdMD5);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (qh().getIsSupportBrightness().get()) {
            qh().S0().C();
        } else {
            qh().I0();
        }
        if (so.a.m(getMDeviceIdMD5())) {
            qh().O0();
        }
        qh().M0();
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<List<BaseALIoTDevice>> liveDataH0 = qh().H0();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripSettingsKasaStyleActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
                SwitchStripSettingsKasaStyleActivity.this.Vh(list);
                LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding = null;
                if (list == null || list.isEmpty()) {
                    SwitchStripSettingsKasaStyleActivity.this.ph().f25811k.setRightAnnotationTv("");
                    LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding2 = SwitchStripSettingsKasaStyleActivity.this.mFeatureExtBinding;
                    if (layoutSwitchStripSettingsFeatureExtKasaStyleBinding2 == null) {
                        kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    } else {
                        layoutSwitchStripSettingsFeatureExtKasaStyleBinding = layoutSwitchStripSettingsFeatureExtKasaStyleBinding2;
                    }
                    layoutSwitchStripSettingsFeatureExtKasaStyleBinding.f38191k.setRightAnnotationTv("");
                    return;
                }
                String strE = com.tplink.iot.Utils.iot.q.e(SwitchStripSettingsKasaStyleActivity.this, list.get(0));
                SwitchStripSettingsKasaStyleActivity.this.ph().f25811k.setRightAnnotationTv(strE);
                LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding3 = SwitchStripSettingsKasaStyleActivity.this.mFeatureExtBinding;
                if (layoutSwitchStripSettingsFeatureExtKasaStyleBinding3 == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutSwitchStripSettingsFeatureExtKasaStyleBinding3 = null;
                }
                layoutSwitchStripSettingsFeatureExtKasaStyleBinding3.f38191k.setRightAnnotationTv(strE);
                if (SwitchStripSettingsKasaStyleActivity.this.startPosition == -1) {
                    LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding4 = SwitchStripSettingsKasaStyleActivity.this.mFeatureExtBinding;
                    if (layoutSwitchStripSettingsFeatureExtKasaStyleBinding4 == null) {
                        kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    } else {
                        layoutSwitchStripSettingsFeatureExtKasaStyleBinding = layoutSwitchStripSettingsFeatureExtKasaStyleBinding4;
                    }
                    layoutSwitchStripSettingsFeatureExtKasaStyleBinding.f38184b.setRightAnnotationTv("");
                    return;
                }
                for (BaseALIoTDevice baseALIoTDevice : list) {
                    Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
                    if (com.tplink.iot.Utils.iot.z.k(baseALIoTDevice, SwitchStripSettingsKasaStyleActivity.this.startPosition) && (localIoTDevice instanceof IoTWiFiSwitchDevice)) {
                        DefaultStatesBean defaultStates = ((IoTWiFiSwitchDevice) localIoTDevice).getDefaultStates();
                        String strB = (defaultStates == null || kotlin.jvm.internal.j.c(EnumPowerOnState.LAST_STATES.getType(), defaultStates.getType()) || defaultStates.getLightState() == null) ? com.tplink.libbaseui.base.utils.q.b(R.string.last_on_state) : defaultStates.getLightState().isOn() ? com.tplink.libbaseui.base.utils.q.b(R.string.status_on) : com.tplink.libbaseui.base.utils.q.b(R.string.status_off);
                        LayoutSwitchStripSettingsFeatureExtKasaStyleBinding layoutSwitchStripSettingsFeatureExtKasaStyleBinding5 = SwitchStripSettingsKasaStyleActivity.this.mFeatureExtBinding;
                        if (layoutSwitchStripSettingsFeatureExtKasaStyleBinding5 == null) {
                            kotlin.jvm.internal.j.y("mFeatureExtBinding");
                        } else {
                            layoutSwitchStripSettingsFeatureExtKasaStyleBinding = layoutSwitchStripSettingsFeatureExtKasaStyleBinding5;
                        }
                        layoutSwitchStripSettingsFeatureExtKasaStyleBinding.f38184b.setRightAnnotationTv(strB);
                        return;
                    }
                }
            }
        };
        liveDataH0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripSettingsKasaStyleActivity.Sh(lVar, obj);
            }
        });
        LiveData<DelayActionInfoBean> liveDataK0 = qh().K0();
        final yf0.l<DelayActionInfoBean, pf0.j> lVar2 = new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripSettingsKasaStyleActivity.subscribeToViewModel.2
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
                    SwitchStripSettingsKasaStyleActivity.this.Qh(delayActionInfoBean);
                }
            }
        };
        liveDataK0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripSettingsKasaStyleActivity.Th(lVar2, obj);
            }
        });
        MediatorLiveData<LedInfoBean> mediatorLiveDataQ0 = qh().Q0();
        final yf0.l<LedInfoBean, pf0.j> lVar3 = new yf0.l<LedInfoBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripSettingsKasaStyleActivity.subscribeToViewModel.3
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
                    SwitchStripSettingsKasaStyleActivity.this.Uh(ledInfoBean);
                }
            }
        };
        mediatorLiveDataQ0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripSettingsKasaStyleActivity.Rh(lVar3, obj);
            }
        });
    }
}
