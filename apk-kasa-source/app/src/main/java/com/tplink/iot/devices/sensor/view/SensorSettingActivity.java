package com.tplink.iot.devices.sensor.view;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.LayoutHubVersionLowerTipCardBinding;
import com.tplink.iot.databinding.LayoutSensorSettingsFeatureExtBinding;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity;
import com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.devicefeature.subgcompat.HubVersionLowerReminder;
import com.tplink.iot.devices.sensor.viewmodel.SensorSettingViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorSettingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0014J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SensorSettingActivity;", "Lcom/tplink/iot/devicecommon/view/IoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorSettingViewModel;", "Lpf0/j;", "initView", "subscribeToViewModel", "onResume", "Landroid/view/View;", "v", "onClick", "Landroid/widget/FrameLayout;", "flTopTipContextExt", "nh", "flFeatureExt", "lh", "sh", "Lcom/tplink/iot/databinding/LayoutHubVersionLowerTipCardBinding;", "g", "Lcom/tplink/iot/databinding/LayoutHubVersionLowerTipCardBinding;", "mTopTipExtBinding", "Lcom/tplink/iot/databinding/LayoutSensorSettingsFeatureExtBinding;", "i", "Lcom/tplink/iot/databinding/LayoutSensorSettingsFeatureExtBinding;", "mFeatureExtBinding", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "k", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "mFirmwareErrorStatusFeature", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "o", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "p", "Lpf0/f;", "Jh", "()Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "mWaterLeakSensorHubVersionLowerReminder", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorSettingActivity extends IoTSettingsBaseActivity<SensorSettingViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutHubVersionLowerTipCardBinding mTopTipExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private LayoutSensorSettingsFeatureExtBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private FirmwareErrorStatusFeature mFirmwareErrorStatusFeature;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private LowBatteryFeature mLowBatteryFeature;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mWaterLeakSensorHubVersionLowerReminder;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f40955q = new LinkedHashMap();

    public SensorSettingActivity() {
        super(SensorSettingViewModel.class);
        this.mWaterLeakSensorHubVersionLowerReminder = kotlin.b.b(new yf0.a<HubVersionLowerReminder>() { // from class: com.tplink.iot.devices.sensor.view.SensorSettingActivity$mWaterLeakSensorHubVersionLowerReminder$2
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

    private final HubVersionLowerReminder Jh() {
        return (HubVersionLowerReminder) this.mWaterLeakSensorHubVersionLowerReminder.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void initView() {
        super.initView();
        ItemInfoLayout itemInfoLayout = ph().f25795q;
        kotlin.jvm.internal.j.g(itemInfoLayout, "mBinding.itemInstallGuide");
        itemInfoLayout.setVisibility(com.tplink.iot.Utils.iot.a0.r(qh().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String()) ? 0 : 8);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void lh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_sensor_settings_feature_ext, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…ureExt,\n            true)");
        LayoutSensorSettingsFeatureExtBinding layoutSensorSettingsFeatureExtBinding = (LayoutSensorSettingsFeatureExtBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutSensorSettingsFeatureExtBinding;
        if (layoutSensorSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutSensorSettingsFeatureExtBinding = null;
        }
        zh(layoutSensorSettingsFeatureExtBinding);
        wh(true);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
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
        zh(layoutHubVersionLowerTipCardBinding);
        LayoutHubVersionLowerTipCardBinding layoutHubVersionLowerTipCardBinding3 = this.mTopTipExtBinding;
        if (layoutHubVersionLowerTipCardBinding3 == null) {
            kotlin.jvm.internal.j.y("mTopTipExtBinding");
        } else {
            layoutHubVersionLowerTipCardBinding2 = layoutHubVersionLowerTipCardBinding3;
        }
        com.tplink.iot.Utils.extension.z.c(layoutHubVersionLowerTipCardBinding2.f37267c);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_subg_update_hub) {
            Jh().c(this);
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
            gotoActivityByDeviceIdMD5(SensorNotificationsActivity.class, getMDeviceIdMD5());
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
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_install_guide) {
            gotoActivityByDeviceIdMD5(SensorInstallGuideActivity.class, getMDeviceIdMD5());
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
            HubVersionLowerReminder hubVersionLowerReminderJh = Jh();
            LayoutHubVersionLowerTipCardBinding layoutHubVersionLowerTipCardBinding = this.mTopTipExtBinding;
            if (layoutHubVersionLowerTipCardBinding == null) {
                kotlin.jvm.internal.j.y("mTopTipExtBinding");
                layoutHubVersionLowerTipCardBinding = null;
            }
            View root = layoutHubVersionLowerTipCardBinding.getRoot();
            kotlin.jvm.internal.j.g(root, "mTopTipExtBinding.root");
            hubVersionLowerReminderJh.f(root);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void sh() {
        ThingFirmware value = qh().Q().getValue();
        if (!(value != null && value.isNeedToUpgrade())) {
            super.sh();
            return;
        }
        FirmwareErrorStatusFeature firmwareErrorStatusFeature = this.mFirmwareErrorStatusFeature;
        if (firmwareErrorStatusFeature != null && firmwareErrorStatusFeature.i()) {
            FirmwareErrorStatusUtils.e(this, getMBaseALIoTDevice(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorSettingActivity$gotoFirmwareUpdateActivity$1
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

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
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
    }
}
