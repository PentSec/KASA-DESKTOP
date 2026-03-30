package com.tplink.iot.kasadevices.kasasensor.view;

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
import com.tplink.iot.databinding.LayoutThsSettingsFeatureExtKasaStyleBinding;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.devicefeature.subgcompat.HubVersionLowerReminder;
import com.tplink.iot.devices.ths.view.THSEffectiveRangeTestActivity;
import com.tplink.iot.devices.ths.view.THSPlacementGuideActivity;
import com.tplink.iot.devices.ths.view.THSTipsForUseActivity;
import com.tplink.iot.devices.ths.viewmodel.THSSettingsViewModel;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.THSReportMode;
import com.tplink.libtpnetwork.enumerate.EnumTHSReportMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTHSSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0014J\b\u0010\u000f\u001a\u00020\u0005H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/KasaTHSSettingsActivity;", "Lcom/tplink/iot/kasadevices/common/view/TapoIoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/ths/viewmodel/THSSettingsViewModel;", "Landroid/widget/FrameLayout;", "flTopTipContextExt", "Lpf0/j;", "nh", "flFeatureExt", "mh", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "onResume", "sh", "Lcom/tplink/iot/databinding/LayoutHubVersionLowerTipCardBinding;", "g", "Lcom/tplink/iot/databinding/LayoutHubVersionLowerTipCardBinding;", "mTopTipExtBinding", "Lcom/tplink/iot/databinding/LayoutThsSettingsFeatureExtKasaStyleBinding;", "i", "Lcom/tplink/iot/databinding/LayoutThsSettingsFeatureExtKasaStyleBinding;", "mFeatureExtBinding", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "k", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "mFirmwareErrorStatusFeature", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "o", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "p", "Lpf0/f;", "Lh", "()Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "mHubVersionLowerReminder", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTHSSettingsActivity extends TapoIoTSettingsBaseActivity<THSSettingsViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutHubVersionLowerTipCardBinding mTopTipExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private LayoutThsSettingsFeatureExtKasaStyleBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private FirmwareErrorStatusFeature mFirmwareErrorStatusFeature;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private LowBatteryFeature mLowBatteryFeature;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mHubVersionLowerReminder;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f42716q = new LinkedHashMap();

    public KasaTHSSettingsActivity() {
        super(THSSettingsViewModel.class);
        this.mHubVersionLowerReminder = kotlin.b.b(new yf0.a<HubVersionLowerReminder>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSSettingsActivity$mHubVersionLowerReminder$2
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

    private final HubVersionLowerReminder Lh() {
        return (HubVersionLowerReminder) this.mHubVersionLowerReminder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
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

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void initView() {
        super.initView();
        ph().f25814q.setVisibility(8);
        LayoutThsSettingsFeatureExtKasaStyleBinding layoutThsSettingsFeatureExtKasaStyleBinding = null;
        if (qh().getIsT310()) {
            LayoutThsSettingsFeatureExtKasaStyleBinding layoutThsSettingsFeatureExtKasaStyleBinding2 = this.mFeatureExtBinding;
            if (layoutThsSettingsFeatureExtKasaStyleBinding2 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutThsSettingsFeatureExtKasaStyleBinding = layoutThsSettingsFeatureExtKasaStyleBinding2;
            }
            layoutThsSettingsFeatureExtKasaStyleBinding.f38260b.setVisibility(0);
            return;
        }
        LayoutThsSettingsFeatureExtKasaStyleBinding layoutThsSettingsFeatureExtKasaStyleBinding3 = this.mFeatureExtBinding;
        if (layoutThsSettingsFeatureExtKasaStyleBinding3 == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
        } else {
            layoutThsSettingsFeatureExtKasaStyleBinding = layoutThsSettingsFeatureExtKasaStyleBinding3;
        }
        layoutThsSettingsFeatureExtKasaStyleBinding.f38264f.setVisibility(0);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity
    public void mh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_ths_settings_feature_ext_kasa_style, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…tyle, flFeatureExt, true)");
        LayoutThsSettingsFeatureExtKasaStyleBinding layoutThsSettingsFeatureExtKasaStyleBinding = (LayoutThsSettingsFeatureExtKasaStyleBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutThsSettingsFeatureExtKasaStyleBinding;
        if (layoutThsSettingsFeatureExtKasaStyleBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutThsSettingsFeatureExtKasaStyleBinding = null;
        }
        xh(layoutThsSettingsFeatureExtKasaStyleBinding);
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
            Lh().c(this);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_temp_unit) {
            gotoActivityByDeviceIdMD5(TemperatureUnitsKasaStyleActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_comfort_config) {
            String value = qh().E0().getValue();
            SensorComfortConfigKasaStyleActivity.INSTANCE.a(this, getMDeviceIdMD5(), (value != null && value.hashCode() == 8457 && value.equals("℉")) ? EnumTemperatureUnit.FAHRENHEIT.getValue() : EnumTemperatureUnit.CELSIUS.getValue());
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
            gotoActivityByDeviceIdMD5(THSReportModeKasaStyleActivity.class, getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_user_manual) {
            AboutWebActivity.lh(this, qh().getUserManualUrl());
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        qh().x0();
        HubVersionLowerReminder hubVersionLowerReminderLh = Lh();
        LayoutHubVersionLowerTipCardBinding layoutHubVersionLowerTipCardBinding = this.mTopTipExtBinding;
        if (layoutHubVersionLowerTipCardBinding == null) {
            kotlin.jvm.internal.j.y("mTopTipExtBinding");
            layoutHubVersionLowerTipCardBinding = null;
        }
        View root = layoutHubVersionLowerTipCardBinding.getRoot();
        kotlin.jvm.internal.j.g(root, "mTopTipExtBinding.root");
        hubVersionLowerReminderLh.f(root);
        qh().F0();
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
            FirmwareErrorStatusUtils.e(this, getMBaseALIoTDevice(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSSettingsActivity$gotoFirmwareUpdateActivity$1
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
        LiveData<BaseALIoTDevice> liveDataJ = qh().J();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSSettingsActivity.subscribeToViewModel.1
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
                    com.tplink.iot.kasadevices.kasasensor.view.KasaTHSSettingsActivity r0 = com.tplink.iot.kasadevices.kasasensor.view.KasaTHSSettingsActivity.this
                    com.tplink.iot.databinding.LayoutThsSettingsFeatureExtKasaStyleBinding r0 = com.tplink.iot.kasadevices.kasasensor.view.KasaTHSSettingsActivity.Kh(r0)
                    r1 = 0
                    if (r0 != 0) goto Lf
                    java.lang.String r0 = "mFeatureExtBinding"
                    kotlin.jvm.internal.j.y(r0)
                    r0 = r1
                Lf:
                    com.tplink.iot.widget.trv.ItemSettingLayout2 r0 = r0.f38262d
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
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSSettingsActivity.AnonymousClass1.invoke2(com.tplink.libbasenetwork.base.BaseALIoTDevice):void");
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTHSSettingsActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        MutableLiveData<THSReportMode> mutableLiveDataG0 = qh().G0();
        final yf0.l<THSReportMode, pf0.j> lVar2 = new yf0.l<THSReportMode, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSSettingsActivity.subscribeToViewModel.2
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
                    KasaTHSSettingsActivity kasaTHSSettingsActivity = KasaTHSSettingsActivity.this;
                    LayoutThsSettingsFeatureExtKasaStyleBinding layoutThsSettingsFeatureExtKasaStyleBinding = kasaTHSSettingsActivity.mFeatureExtBinding;
                    if (layoutThsSettingsFeatureExtKasaStyleBinding == null) {
                        kotlin.jvm.internal.j.y("mFeatureExtBinding");
                        layoutThsSettingsFeatureExtKasaStyleBinding = null;
                    }
                    layoutThsSettingsFeatureExtKasaStyleBinding.f38262d.setRightAnnotationTv(TextUtils.equals(tHSReportMode.getReportMode(), EnumTHSReportMode.HIGH_SENSITIVITY.getValue()) ? kasaTHSSettingsActivity.getString(R.string.report_mode_high_sensitivity) : kasaTHSSettingsActivity.getString(R.string.report_mode_long_battery_life));
                }
            }
        };
        mutableLiveDataG0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTHSSettingsActivity.Mh(lVar2, obj);
            }
        });
        LiveData<String> liveDataE0 = qh().E0();
        final yf0.l<String, pf0.j> lVar3 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSSettingsActivity.subscribeToViewModel.3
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
                LayoutThsSettingsFeatureExtKasaStyleBinding layoutThsSettingsFeatureExtKasaStyleBinding = KasaTHSSettingsActivity.this.mFeatureExtBinding;
                if (layoutThsSettingsFeatureExtKasaStyleBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutThsSettingsFeatureExtKasaStyleBinding = null;
                }
                layoutThsSettingsFeatureExtKasaStyleBinding.f38263e.setRightAnnotationTv(str);
            }
        };
        liveDataE0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTHSSettingsActivity.Nh(lVar3, obj);
            }
        });
    }
}
