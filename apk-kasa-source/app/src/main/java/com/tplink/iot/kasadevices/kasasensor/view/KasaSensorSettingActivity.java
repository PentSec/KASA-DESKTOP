package com.tplink.iot.kasadevices.kasasensor.view;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.LayoutHubVersionLowerTipCardBinding;
import com.tplink.iot.databinding.LayoutSensorSettingsFeatureExtKasaStyleBinding;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.devicefeature.subgcompat.HubVersionLowerReminder;
import com.tplink.iot.devices.sensor.view.SensorAlarmVolumeActivity;
import com.tplink.iot.devices.sensor.view.SensorEffectiveRangeTestActivity;
import com.tplink.iot.devices.sensor.view.SensorInstallGuideActivity;
import com.tplink.iot.devices.sensor.view.SensorSetReportIntervalActivity;
import com.tplink.iot.devices.sensor.view.SensorSetSensitivityActivity;
import com.tplink.iot.devices.sensor.viewmodel.SensorSettingViewModel;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaSensorSettingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0014J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorSettingActivity;", "Lcom/tplink/iot/kasadevices/common/view/TapoIoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorSettingViewModel;", "Lpf0/j;", "initView", "subscribeToViewModel", "onResume", "Landroid/view/View;", "v", "onClick", "Landroid/widget/FrameLayout;", "flTopTipContextExt", "nh", "flFeatureExt", "mh", "sh", "Lcom/tplink/iot/databinding/LayoutHubVersionLowerTipCardBinding;", "g", "Lcom/tplink/iot/databinding/LayoutHubVersionLowerTipCardBinding;", "mTopTipExtBinding", "Lcom/tplink/iot/databinding/LayoutSensorSettingsFeatureExtKasaStyleBinding;", "i", "Lcom/tplink/iot/databinding/LayoutSensorSettingsFeatureExtKasaStyleBinding;", "mFeatureExtBinding", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "k", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "mFirmwareErrorStatusFeature", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "o", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "p", "Lpf0/f;", "Qh", "()Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "mWaterLeakSensorHubVersionLowerReminder", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSensorSettingActivity extends TapoIoTSettingsBaseActivity<SensorSettingViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutHubVersionLowerTipCardBinding mTopTipExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private LayoutSensorSettingsFeatureExtKasaStyleBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private FirmwareErrorStatusFeature mFirmwareErrorStatusFeature;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private LowBatteryFeature mLowBatteryFeature;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mWaterLeakSensorHubVersionLowerReminder;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f42703q = new LinkedHashMap();

    public KasaSensorSettingActivity() {
        super(SensorSettingViewModel.class);
        this.mWaterLeakSensorHubVersionLowerReminder = kotlin.b.b(new yf0.a<HubVersionLowerReminder>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity$mWaterLeakSensorHubVersionLowerReminder$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final HubVersionLowerReminder invoke() {
                return new HubVersionLowerReminder(this.this$0.getMDeviceIdMD5(), "1.2.1");
            }
        });
    }

    public static final /* synthetic */ SensorSettingViewModel Ph(KasaSensorSettingActivity kasaSensorSettingActivity) {
        return kasaSensorSettingActivity.qh();
    }

    private final HubVersionLowerReminder Qh() {
        return (HubVersionLowerReminder) this.mWaterLeakSensorHubVersionLowerReminder.getValue();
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
    public static final void Uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void initView() {
        super.initView();
        ph().f25814q.setVisibility(8);
        LayoutSensorSettingsFeatureExtKasaStyleBinding layoutSensorSettingsFeatureExtKasaStyleBinding = this.mFeatureExtBinding;
        if (layoutSensorSettingsFeatureExtKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutSensorSettingsFeatureExtKasaStyleBinding = null;
        }
        ItemSettingLayout2 itemSettingLayout2 = layoutSensorSettingsFeatureExtKasaStyleBinding.f38108e;
        kotlin.jvm.internal.j.g(itemSettingLayout2, "mFeatureExtBinding.itemPlacementGuide");
        itemSettingLayout2.setVisibility(com.tplink.iot.Utils.iot.a0.r(qh().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String()) ? 0 : 8);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void mh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_sensor_settings_feature_ext_kasa_style, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…ureExt,\n            true)");
        LayoutSensorSettingsFeatureExtKasaStyleBinding layoutSensorSettingsFeatureExtKasaStyleBinding = (LayoutSensorSettingsFeatureExtKasaStyleBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutSensorSettingsFeatureExtKasaStyleBinding;
        if (layoutSensorSettingsFeatureExtKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutSensorSettingsFeatureExtKasaStyleBinding = null;
        }
        xh(layoutSensorSettingsFeatureExtKasaStyleBinding);
        FrameLayout frameLayout = ph().f25804b;
        kotlin.jvm.internal.j.g(frameLayout, "mBinding.flFeatureExt");
        frameLayout.setVisibility(0);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void nh(FrameLayout flTopTipContextExt) {
        kotlin.jvm.internal.j.h(flTopTipContextExt, "flTopTipContextExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_hub_version_lower_tip_card, flTopTipContextExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(\n            lay…           true\n        )");
        LayoutHubVersionLowerTipCardBinding layoutHubVersionLowerTipCardBinding = (LayoutHubVersionLowerTipCardBinding) viewDataBindingInflate;
        this.mTopTipExtBinding = layoutHubVersionLowerTipCardBinding;
        LayoutHubVersionLowerTipCardBinding layoutHubVersionLowerTipCardBinding2 = null;
        if (layoutHubVersionLowerTipCardBinding == null) {
            kotlin.jvm.internal.j.y("mTopTipExtBinding");
            layoutHubVersionLowerTipCardBinding = null;
        }
        xh(layoutHubVersionLowerTipCardBinding);
        LayoutHubVersionLowerTipCardBinding layoutHubVersionLowerTipCardBinding3 = this.mTopTipExtBinding;
        if (layoutHubVersionLowerTipCardBinding3 == null) {
            kotlin.jvm.internal.j.y("mTopTipExtBinding");
        } else {
            layoutHubVersionLowerTipCardBinding2 = layoutHubVersionLowerTipCardBinding3;
        }
        com.tplink.iot.Utils.extension.z.c(layoutHubVersionLowerTipCardBinding2.f37267c);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_subg_update_hub) {
            Qh().c(this);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_sensitivity) {
            gotoActivityByDeviceIdMD5(SensorSetSensitivityActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_report_interval) {
            gotoActivityByDeviceIdMD5(SensorSetReportIntervalActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_notification) {
            gotoActivityByDeviceIdMD5(SensorNotificationsKasaStyleActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_double_click) {
            gotoActivityByDeviceIdMD5(DoubleClickActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_alarm_volume) {
            gotoActivityByDeviceIdMD5(SensorAlarmVolumeActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_effective_range_test) {
            uo.x.o(getMDeviceIdMD5());
            gotoActivity(SensorEffectiveRangeTestActivity.class);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_placement_guide) {
            gotoActivityByDeviceIdMD5(SensorInstallGuideActivity.class, getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_user_manual) {
            AboutWebActivity.lh(this, qh().getUserManualUrl());
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        qh().J0();
        qh().B0();
        qh().y0();
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(getMDeviceIdMD5());
        if (com.tplink.iot.Utils.iot.a0.w(baseALIoTDeviceW0) || com.tplink.iot.Utils.iot.a0.u(baseALIoTDeviceW0) || com.tplink.iot.Utils.iot.a0.A(baseALIoTDeviceW0)) {
            qh().G0();
        }
        if (qh().getIsWaterLeakSensor()) {
            HubVersionLowerReminder hubVersionLowerReminderQh = Qh();
            LayoutHubVersionLowerTipCardBinding layoutHubVersionLowerTipCardBinding = this.mTopTipExtBinding;
            if (layoutHubVersionLowerTipCardBinding == null) {
                kotlin.jvm.internal.j.y("mTopTipExtBinding");
                layoutHubVersionLowerTipCardBinding = null;
            }
            View root = layoutHubVersionLowerTipCardBinding.getRoot();
            kotlin.jvm.internal.j.g(root, "mTopTipExtBinding.root");
            hubVersionLowerReminderQh.f(root);
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void sh() {
        ThingFirmware value = qh().Q().getValue();
        if (!(value != null && value.isNeedToUpgrade())) {
            super.sh();
            return;
        }
        FirmwareErrorStatusFeature firmwareErrorStatusFeature = this.mFirmwareErrorStatusFeature;
        if (firmwareErrorStatusFeature != null && firmwareErrorStatusFeature.i()) {
            FirmwareErrorStatusUtils.e(this, getMBaseALIoTDevice(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity$gotoFirmwareUpdateActivity$1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }
            }, null, 8, null);
            return;
        }
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        if (lowBatteryFeature.n()) {
            DeviceLowBatteryUtils.d(this, getMBaseALIoTDevice());
        } else {
            super.sh();
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        if (!qh().getIsDeviceUser()) {
            this.mFirmwareErrorStatusFeature = FirmwareErrorStatusFeature.Companion.b(FirmwareErrorStatusFeature.INSTANCE, this, null, qh().getFirmwareErrorStatusFeatureHelper(), null, 8, null);
        }
        LowBatteryFeature lowBatteryFeatureA = LowBatteryFeature.INSTANCE.a(this, getMDeviceIdMD5(), qh().getLowBatteryFeatureHelper());
        this.mLowBatteryFeature = lowBatteryFeatureA;
        if (lowBatteryFeatureA == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeatureA = null;
        }
        lowBatteryFeatureA.h();
        LiveData<String> liveDataZ0 = qh().z0();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                LayoutSensorSettingsFeatureExtKasaStyleBinding layoutSensorSettingsFeatureExtKasaStyleBinding = KasaSensorSettingActivity.this.mFeatureExtBinding;
                if (layoutSensorSettingsFeatureExtKasaStyleBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutSensorSettingsFeatureExtKasaStyleBinding = null;
                }
                layoutSensorSettingsFeatureExtKasaStyleBinding.f38104a.setRightAnnotationTv(str);
            }
        };
        liveDataZ0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorSettingActivity.Rh(lVar, obj);
            }
        });
        LiveData<String> liveDataC0 = qh().C0();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                LayoutSensorSettingsFeatureExtKasaStyleBinding layoutSensorSettingsFeatureExtKasaStyleBinding = KasaSensorSettingActivity.this.mFeatureExtBinding;
                if (layoutSensorSettingsFeatureExtKasaStyleBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutSensorSettingsFeatureExtKasaStyleBinding = null;
                }
                layoutSensorSettingsFeatureExtKasaStyleBinding.f38105b.setRightAnnotationTv(str);
            }
        };
        liveDataC0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorSettingActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
        LiveData<Integer> liveDataI0 = qh().I0();
        final yf0.l<Integer, pf0.j> lVar3 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                LayoutSensorSettingsFeatureExtKasaStyleBinding layoutSensorSettingsFeatureExtKasaStyleBinding = KasaSensorSettingActivity.this.mFeatureExtBinding;
                if (layoutSensorSettingsFeatureExtKasaStyleBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutSensorSettingsFeatureExtKasaStyleBinding = null;
                }
                layoutSensorSettingsFeatureExtKasaStyleBinding.f38109f.setRightAnnotationTv(KasaSensorSettingActivity.this.getString(R.string.time_seconds, num));
            }
        };
        liveDataI0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorSettingActivity.Sh(lVar3, obj);
            }
        });
        LiveData<String> liveDataK0 = qh().K0();
        final yf0.l<String, pf0.j> lVar4 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(java.lang.String r3) {
                /*
                    r2 = this;
                    if (r3 == 0) goto L4e
                    int r0 = r3.hashCode()
                    r1 = -1039745817(0xffffffffc206bce7, float:-33.684475)
                    if (r0 == r1) goto L3b
                    r1 = 107348(0x1a354, float:1.50427E-40)
                    if (r0 == r1) goto L29
                    r1 = 3202466(0x30dda2, float:4.48761E-39)
                    if (r0 == r1) goto L16
                    goto L4e
                L16:
                    java.lang.String r0 = "high"
                    boolean r3 = r3.equals(r0)
                    if (r3 != 0) goto L1f
                    goto L4e
                L1f:
                    com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity r3 = com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.this
                    r0 = 2131957575(0x7f131747, float:1.9551738E38)
                    java.lang.String r3 = r3.getString(r0)
                    goto L50
                L29:
                    java.lang.String r0 = "low"
                    boolean r3 = r3.equals(r0)
                    if (r3 == 0) goto L4e
                    com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity r3 = com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.this
                    r0 = 2131957576(0x7f131748, float:1.955174E38)
                    java.lang.String r3 = r3.getString(r0)
                    goto L50
                L3b:
                    java.lang.String r0 = "normal"
                    boolean r3 = r3.equals(r0)
                    if (r3 != 0) goto L44
                    goto L4e
                L44:
                    com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity r3 = com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.this
                    r0 = 2131957577(0x7f131749, float:1.9551742E38)
                    java.lang.String r3 = r3.getString(r0)
                    goto L50
                L4e:
                    java.lang.String r3 = ""
                L50:
                    java.lang.String r0 = "when (it) {\n            … else -> \"\"\n            }"
                    kotlin.jvm.internal.j.g(r3, r0)
                    com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity r0 = com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.this
                    com.tplink.iot.databinding.LayoutSensorSettingsFeatureExtKasaStyleBinding r0 = com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.Oh(r0)
                    if (r0 != 0) goto L63
                    java.lang.String r0 = "mFeatureExtBinding"
                    kotlin.jvm.internal.j.y(r0)
                    r0 = 0
                L63:
                    com.tplink.iot.widget.trv.ItemSettingLayout2 r0 = r0.f38110g
                    r0.setRightAnnotationTv(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.AnonymousClass4.invoke2(java.lang.String):void");
            }
        };
        liveDataK0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorSettingActivity.Th(lVar4, obj);
            }
        });
        LiveData<String> liveDataH0 = qh().H0();
        final yf0.l<String, pf0.j> lVar5 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.subscribeToViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                LayoutSensorSettingsFeatureExtKasaStyleBinding layoutSensorSettingsFeatureExtKasaStyleBinding = KasaSensorSettingActivity.this.mFeatureExtBinding;
                if (layoutSensorSettingsFeatureExtKasaStyleBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutSensorSettingsFeatureExtKasaStyleBinding = null;
                }
                layoutSensorSettingsFeatureExtKasaStyleBinding.f38107d.setRightAnnotationTv(str);
            }
        };
        liveDataH0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorSettingActivity.Uh(lVar5, obj);
            }
        });
        LiveData<Boolean> liveDataO0 = qh().O0();
        final yf0.l<Boolean, pf0.j> lVar6 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorSettingActivity.subscribeToViewModel.6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool != null) {
                    KasaSensorSettingActivity kasaSensorSettingActivity = KasaSensorSettingActivity.this;
                    if (bool.booleanValue() || !KasaSensorSettingActivity.Ph(kasaSensorSettingActivity).getIsT110()) {
                        kasaSensorSettingActivity.ph().f25817v.setVisibility(0);
                    } else {
                        kasaSensorSettingActivity.ph().f25817v.setVisibility(8);
                    }
                }
            }
        };
        liveDataO0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorSettingActivity.subscribeToViewModel$lambda$5(lVar6, obj);
            }
        });
    }
}
