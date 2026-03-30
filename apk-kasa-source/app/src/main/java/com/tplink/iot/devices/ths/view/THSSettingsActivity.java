package com.tplink.iot.devices.ths.view;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.LayoutHubVersionLowerTipCardBinding;
import com.tplink.iot.databinding.LayoutThsSettingsFeatureExtBinding;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.devicefeature.subgcompat.HubVersionLowerReminder;
import com.tplink.iot.devices.ths.view.THSPlacementGuideActivity;
import com.tplink.iot.devices.ths.viewmodel.THSSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.THSReportMode;
import com.tplink.libtpnetwork.enumerate.EnumTHSReportMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: THSSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0014J\b\u0010\u000f\u001a\u00020\u0005H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/ths/viewmodel/THSSettingsViewModel;", "Landroid/widget/FrameLayout;", "flTopTipContextExt", "Lpf0/j;", "nh", "flFeatureExt", "lh", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "onResume", "sh", "Lcom/tplink/iot/databinding/LayoutHubVersionLowerTipCardBinding;", "g", "Lcom/tplink/iot/databinding/LayoutHubVersionLowerTipCardBinding;", "mTopTipExtBinding", "Lcom/tplink/iot/databinding/LayoutThsSettingsFeatureExtBinding;", "i", "Lcom/tplink/iot/databinding/LayoutThsSettingsFeatureExtBinding;", "mFeatureExtBinding", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "k", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "mFirmwareErrorStatusFeature", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "o", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "p", "Lpf0/f;", "Mh", "()Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "mHubVersionLowerReminder", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSSettingsActivity extends IoTSettingsBaseActivity<THSSettingsViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutHubVersionLowerTipCardBinding mTopTipExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private LayoutThsSettingsFeatureExtBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private FirmwareErrorStatusFeature mFirmwareErrorStatusFeature;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private LowBatteryFeature mLowBatteryFeature;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mHubVersionLowerReminder;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f41361q = new LinkedHashMap();

    public THSSettingsActivity() {
        super(THSSettingsViewModel.class);
        this.mHubVersionLowerReminder = kotlin.b.b(new yf0.a<HubVersionLowerReminder>() { // from class: com.tplink.iot.devices.ths.view.THSSettingsActivity$mHubVersionLowerReminder$2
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

    private final HubVersionLowerReminder Mh() {
        return (HubVersionLowerReminder) this.mHubVersionLowerReminder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(yf0.l tmp0, Object obj) {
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
        LayoutThsSettingsFeatureExtBinding layoutThsSettingsFeatureExtBinding = null;
        if (qh().getIsT310()) {
            ph().f25785b.setVisibility(8);
            LayoutThsSettingsFeatureExtBinding layoutThsSettingsFeatureExtBinding2 = this.mFeatureExtBinding;
            if (layoutThsSettingsFeatureExtBinding2 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
                layoutThsSettingsFeatureExtBinding2 = null;
            }
            layoutThsSettingsFeatureExtBinding2.f38246a.setVisibility(0);
            LayoutThsSettingsFeatureExtBinding layoutThsSettingsFeatureExtBinding3 = this.mFeatureExtBinding;
            if (layoutThsSettingsFeatureExtBinding3 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutThsSettingsFeatureExtBinding = layoutThsSettingsFeatureExtBinding3;
            }
            layoutThsSettingsFeatureExtBinding.f38248c.setVisibility(0);
            return;
        }
        ph().f25785b.setVisibility(8);
        LayoutThsSettingsFeatureExtBinding layoutThsSettingsFeatureExtBinding4 = this.mFeatureExtBinding;
        if (layoutThsSettingsFeatureExtBinding4 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutThsSettingsFeatureExtBinding4 = null;
        }
        layoutThsSettingsFeatureExtBinding4.f38252g.setVisibility(0);
        LayoutThsSettingsFeatureExtBinding layoutThsSettingsFeatureExtBinding5 = this.mFeatureExtBinding;
        if (layoutThsSettingsFeatureExtBinding5 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
        } else {
            layoutThsSettingsFeatureExtBinding = layoutThsSettingsFeatureExtBinding5;
        }
        layoutThsSettingsFeatureExtBinding.f38246a.setVisibility(0);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void lh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_ths_settings_feature_ext, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…_ext, flFeatureExt, true)");
        LayoutThsSettingsFeatureExtBinding layoutThsSettingsFeatureExtBinding = (LayoutThsSettingsFeatureExtBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutThsSettingsFeatureExtBinding;
        if (layoutThsSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutThsSettingsFeatureExtBinding = null;
        }
        zh(layoutThsSettingsFeatureExtBinding);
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
            Mh().c(this);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_temp_unit) {
            gotoActivityByDeviceIdMD5(TemperatureUnitsActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_comfort_config) {
            String value = qh().E0().getValue();
            THSComfortConfigActivity.INSTANCE.a(this, getMDeviceIdMD5(), (value != null && value.hashCode() == 8457 && value.equals("℉")) ? EnumTemperatureUnit.FAHRENHEIT.getValue() : EnumTemperatureUnit.CELSIUS.getValue());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_tips) {
            gotoActivity(THSTipsForUseActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_effective_range_test) {
            gotoActivity(THSEffectiveRangeTestActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_placement_guide) {
            THSPlacementGuideActivity.Companion companion = THSPlacementGuideActivity.INSTANCE;
            BaseALIoTDevice mBaseALIoTDevice = getMBaseALIoTDevice();
            companion.a(this, mBaseALIoTDevice != null ? mBaseALIoTDevice.getDeviceModel() : null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_report_mode) {
            gotoActivityByDeviceIdMD5(THSReportModeActivity.class, getMDeviceIdMD5());
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        qh().x0();
        HubVersionLowerReminder hubVersionLowerReminderMh = Mh();
        LayoutHubVersionLowerTipCardBinding layoutHubVersionLowerTipCardBinding = this.mTopTipExtBinding;
        if (layoutHubVersionLowerTipCardBinding == null) {
            kotlin.jvm.internal.j.y("mTopTipExtBinding");
            layoutHubVersionLowerTipCardBinding = null;
        }
        View root = layoutHubVersionLowerTipCardBinding.getRoot();
        kotlin.jvm.internal.j.g(root, "mTopTipExtBinding.root");
        hubVersionLowerReminderMh.f(root);
        qh().F0();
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
            FirmwareErrorStatusUtils.e(this, getMBaseALIoTDevice(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSSettingsActivity$gotoFirmwareUpdateActivity$1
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
        LiveData<BaseALIoTDevice> liveDataJ = qh().J();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSSettingsActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.libbasenetwork.base.BaseALIoTDevice r4) {
                /*
                    r3 = this;
                    com.tplink.iot.devices.ths.view.THSSettingsActivity r0 = com.tplink.iot.devices.ths.view.THSSettingsActivity.this
                    com.tplink.iot.databinding.LayoutThsSettingsFeatureExtBinding r0 = com.tplink.iot.devices.ths.view.THSSettingsActivity.Lh(r0)
                    r1 = 0
                    if (r0 != 0) goto Lf
                    java.lang.String r0 = "mFeatureExtBinding"
                    kotlin.jvm.internal.j.y(r0)
                    r0 = r1
                Lf:
                    com.tplink.libbaseui.base.widget.ItemSettingLayout r0 = r0.f38250e
                    java.lang.String r2 = "mFeatureExtBinding.itemReportMode"
                    kotlin.jvm.internal.j.g(r0, r2)
                    boolean r2 = r4 instanceof com.tplink.libtapoiotnetwork.common.ALIoTDevice
                    if (r2 == 0) goto L1d
                    r1 = r4
                    com.tplink.libtapoiotnetwork.common.ALIoTDevice r1 = (com.tplink.libtapoiotnetwork.common.ALIoTDevice) r1
                L1d:
                    r4 = 0
                    if (r1 == 0) goto L2a
                    com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent r2 = com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent.REPORT_MODE
                    boolean r1 = r1.isSupportIoTComponent(r2)
                    r2 = 1
                    if (r1 != r2) goto L2a
                    goto L2b
                L2a:
                    r2 = r4
                L2b:
                    if (r2 == 0) goto L2e
                    goto L30
                L2e:
                    r4 = 8
                L30:
                    r0.setVisibility(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.ths.view.THSSettingsActivity.AnonymousClass1.invoke2(com.tplink.libbasenetwork.base.BaseALIoTDevice):void");
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.devices.ths.view.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSSettingsActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        MutableLiveData<THSReportMode> mutableLiveDataG0 = qh().G0();
        final yf0.l<THSReportMode, pf0.j> lVar2 = new yf0.l<THSReportMode, pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSSettingsActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(THSReportMode tHSReportMode) {
                invoke2(tHSReportMode);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(THSReportMode tHSReportMode) {
                if (tHSReportMode != null) {
                    THSSettingsActivity tHSSettingsActivity = THSSettingsActivity.this;
                    LayoutThsSettingsFeatureExtBinding layoutThsSettingsFeatureExtBinding = tHSSettingsActivity.mFeatureExtBinding;
                    if (layoutThsSettingsFeatureExtBinding == null) {
                        kotlin.jvm.internal.j.y("mFeatureExtBinding");
                        layoutThsSettingsFeatureExtBinding = null;
                    }
                    layoutThsSettingsFeatureExtBinding.f38250e.setItemInfo(TextUtils.equals(tHSReportMode.getReportMode(), EnumTHSReportMode.HIGH_SENSITIVITY.getValue()) ? tHSSettingsActivity.getString(R.string.report_mode_high_sensitivity) : tHSSettingsActivity.getString(R.string.report_mode_long_battery_life));
                }
            }
        };
        mutableLiveDataG0.observe(this, new Observer() { // from class: com.tplink.iot.devices.ths.view.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSSettingsActivity.Nh(lVar2, obj);
            }
        });
    }
}
