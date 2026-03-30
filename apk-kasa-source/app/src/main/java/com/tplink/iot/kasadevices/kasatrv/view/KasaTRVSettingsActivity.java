package com.tplink.iot.kasadevices.kasatrv.view;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.LayoutTrvKasaSettingsFeatureExtBinding;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicefeature.subgcompat.UpdateKasaHubForAllSubGFeatureReminder;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity;
import com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKE110PowerSaveSettingActivity;
import com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110ComfortConfigActivity;
import com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110DisplaySettingActivity;
import com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVBoostTemperatureActivity;
import com.tplink.iot.kasadevices.kasatrv.view.setting.KasaTRVHoldTemperatureActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTSettingAvatarActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTSettingNameActivity;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import hq.LowBatteryStatus;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: KasaTRVSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0014\u0010\u000b\u001a\u00020\u0005*\n\u0012\u0006\b\u0001\u0012\u00020\n0\tH\u0002J\u0015\u0010\u000f\u001a\u00020\u0003*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0082\u0004J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0014J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSettingsActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/KasaDeviceSettingsBaseActivity;", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "", "hi", "Lpf0/j;", "ei", "ci", "bi", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "gi", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "enumState", "di", "Landroid/widget/FrameLayout;", "flFeatureExt", "rh", "initView", "subscribeToViewModel", "onResume", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/databinding/LayoutTrvKasaSettingsFeatureExtBinding;", "k", "Lcom/tplink/iot/databinding/LayoutTrvKasaSettingsFeatureExtBinding;", "mFeatureExtBinding", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "o", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "Lcom/tplink/iot/devicefeature/subgcompat/UpdateKasaHubForAllSubGFeatureReminder;", "p", "Lpf0/f;", "ai", "()Lcom/tplink/iot/devicefeature/subgcompat/UpdateKasaHubForAllSubGFeatureReminder;", "mUpdateHubReminder", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSettingsActivity extends KasaDeviceSettingsBaseActivity<TRVSettingsViewModel> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private LayoutTrvKasaSettingsFeatureExtBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private LowBatteryFeature mLowBatteryFeature;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mUpdateHubReminder;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f43446q = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity$subscribeToViewModel$8, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass8 extends Lambda implements yf0.l<String, pf0.j> {
        AnonymousClass8() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(yf0.l tmp0, Object obj) {
            kotlin.jvm.internal.j.h(tmp0, "$tmp0");
            tmp0.invoke(obj);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
            invoke2(str);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final String str) {
            LiveData<IoTSubDevice> liveDataY1 = KasaTRVSettingsActivity.Yh(KasaTRVSettingsActivity.this).Y1();
            final KasaTRVSettingsActivity kasaTRVSettingsActivity = KasaTRVSettingsActivity.this;
            final yf0.l<IoTSubDevice, pf0.j> lVar = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity.subscribeToViewModel.8.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(IoTSubDevice ioTSubDevice) {
                    invoke2(ioTSubDevice);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(IoTSubDevice ioTSubDevice) {
                    if (ioTSubDevice != null) {
                        KasaTRVSettingsActivity kasaTRVSettingsActivity2 = kasaTRVSettingsActivity;
                        String str2 = str;
                        LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding = null;
                        if (kasaTRVSettingsActivity2.di(ioTSubDevice, EnumTRVState.SHUTDOWN)) {
                            LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding2 = kasaTRVSettingsActivity2.mFeatureExtBinding;
                            if (layoutTrvKasaSettingsFeatureExtBinding2 == null) {
                                kotlin.jvm.internal.j.y("mFeatureExtBinding");
                            } else {
                                layoutTrvKasaSettingsFeatureExtBinding = layoutTrvKasaSettingsFeatureExtBinding2;
                            }
                            layoutTrvKasaSettingsFeatureExtBinding.f38383w.getRightAnnotationTv().setText(kasaTRVSettingsActivity2.getString(R.string.common_off));
                            return;
                        }
                        LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding3 = kasaTRVSettingsActivity2.mFeatureExtBinding;
                        if (layoutTrvKasaSettingsFeatureExtBinding3 == null) {
                            kotlin.jvm.internal.j.y("mFeatureExtBinding");
                        } else {
                            layoutTrvKasaSettingsFeatureExtBinding = layoutTrvKasaSettingsFeatureExtBinding3;
                        }
                        layoutTrvKasaSettingsFeatureExtBinding.f38383w.getRightAnnotationTv().setText(str2);
                    }
                }
            };
            liveDataY1.observe(kasaTRVSettingsActivity, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.e7
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    KasaTRVSettingsActivity.AnonymousClass8.b(lVar, obj);
                }
            });
        }
    }

    public KasaTRVSettingsActivity() {
        super(TRVSettingsViewModel.class);
        this.mUpdateHubReminder = kotlin.b.b(new yf0.a<UpdateKasaHubForAllSubGFeatureReminder>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity$mUpdateHubReminder$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final UpdateKasaHubForAllSubGFeatureReminder invoke() {
                return new UpdateKasaHubForAllSubGFeatureReminder(this.this$0.getMDeviceIdMD5(), "1.2.3");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ TRVSettingsViewModel Yh(KasaTRVSettingsActivity kasaTRVSettingsActivity) {
        return kasaTRVSettingsActivity.vh();
    }

    private final UpdateKasaHubForAllSubGFeatureReminder ai() {
        return (UpdateKasaHubForAllSubGFeatureReminder) this.mUpdateHubReminder.getValue();
    }

    private final void bi() {
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        if (lowBatteryFeature.getMLowBatteryStatus().getIsDisallowUpgrade()) {
            com.tplink.iot.Utils.extension.l.i(this, new yf0.l<com.tplink.iot.Utils.extension.r, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity$gotoProgressCalibrationActivity$dialogBuilder$1
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(com.tplink.iot.Utils.extension.r rVar) {
                    invoke2(rVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(com.tplink.iot.Utils.extension.r customTPMaterialDialogV2) {
                    kotlin.jvm.internal.j.h(customTPMaterialDialogV2, "$this$customTPMaterialDialogV2");
                    customTPMaterialDialogV2.g(R.string.disallow_calibrate_due_to_low_battery);
                    com.tplink.iot.Utils.extension.r.e(customTPMaterialDialogV2, R.string.action_got_it, customTPMaterialDialogV2.getBtnColorBlue(), null, 4, null);
                }
            }).g(8, 8).show();
        } else {
            gi(KasaTRVSetProgressCalibrationActivity.class);
        }
    }

    private final void ci() {
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        if (lowBatteryFeature.getMLowBatteryStatus().getIsDisallowUpgrade()) {
            com.tplink.iot.Utils.extension.l.i(this, new yf0.l<com.tplink.iot.Utils.extension.r, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity$gotoShutdownModeActivity$dialogBuilder$1
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(com.tplink.iot.Utils.extension.r rVar) {
                    invoke2(rVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(com.tplink.iot.Utils.extension.r customTPMaterialDialogV2) {
                    kotlin.jvm.internal.j.h(customTPMaterialDialogV2, "$this$customTPMaterialDialogV2");
                    customTPMaterialDialogV2.g(R.string.trv_low_battery_not_work_tip);
                    com.tplink.iot.Utils.extension.r.e(customTPMaterialDialogV2, R.string.action_got_it, customTPMaterialDialogV2.getBtnColorBlue(), null, 4, null);
                }
            }).g(8, 8).show();
        } else {
            KasaTRVSetShutdownModeActivity.INSTANCE.a(this, getMDeviceIdMD5(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean di(IoTSubDevice ioTSubDevice, EnumTRVState enumTRVState) {
        List<EnumTRVState> trvStates = ioTSubDevice.getTrvStates();
        if (trvStates != null) {
            return trvStates.contains(enumTRVState);
        }
        return false;
    }

    private final void ei() {
        final ToastTipBarView toastTipBarView = uh().f25835s;
        toastTipBarView.setMessage(getString(R.string.temp_correction_bind_to_ke110_setting_toast));
        toastTipBarView.setArrowLeftColor(-1);
        toastTipBarView.setOnTipBarClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.d7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSettingsActivity.fi(toastTipBarView, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fi(ToastTipBarView this_apply, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this_apply.c();
    }

    private final void gi(Class<? extends AppCompatActivity> cls) {
        gotoActivityByDeviceIdMD5(cls, getMDeviceIdMD5());
    }

    private final boolean hi() {
        if (es.a.f75371a.a()) {
            return true;
        }
        LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding = this.mFeatureExtBinding;
        LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding2 = null;
        if (layoutTrvKasaSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutTrvKasaSettingsFeatureExtBinding = null;
        }
        if (!(layoutTrvKasaSettingsFeatureExtBinding.f38373f.getAlpha() == 0.5f)) {
            LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding3 = this.mFeatureExtBinding;
            if (layoutTrvKasaSettingsFeatureExtBinding3 == null) {
                kotlin.jvm.internal.j.y("mFeatureExtBinding");
            } else {
                layoutTrvKasaSettingsFeatureExtBinding2 = layoutTrvKasaSettingsFeatureExtBinding3;
            }
            if (!(layoutTrvKasaSettingsFeatureExtBinding2.f38380r.getAlpha() == 0.5f)) {
                return false;
            }
        }
        uh().f25835s.f(3000);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ii(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ji(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ki(yf0.l tmp0, Object obj) {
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

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity
    public void initView() {
        super.initView();
        ei();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_avatar) {
            gi(KasaIoTSettingAvatarActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_name) {
            gi(KasaIoTSettingNameActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_frost_protection) {
            if (hi()) {
                return;
            }
            gi(KasaTRVSetFrostProtectionActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_comfort_config) {
            IoTSubDevice value = vh().Y1().getValue();
            if (value != null) {
                KasaKe110ComfortConfigActivity.Companion aVar = KasaKe110ComfortConfigActivity.INSTANCE;
                String mDeviceIdMD5 = getMDeviceIdMD5();
                String tempUnit = value.getTempUnit();
                kotlin.jvm.internal.j.g(tempUnit, "it.tempUnit");
                aVar.a(this, mDeviceIdMD5, tempUnit);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_child_protection) {
            gi(KasaTRVSetChildProtectionActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_temp_offset) {
            if (hi()) {
                return;
            }
            if (!vh().getIsSupportTempCorrction().get() || kotlin.jvm.internal.j.c(vh().h2().getValue(), Boolean.TRUE)) {
                gi(KasaTRVSetTemperatureOffsetActivity.class);
                return;
            } else {
                gi(KasaTRVTemperatureCorrectionActivity.class);
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_window_open) {
            gi(KasaTRVOpenWindowDetectionActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_shutdown_mode) {
            ci();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_report_mode) {
            gotoActivityByDeviceIdMD5(KasaKE110PowerSaveSettingActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_progress_calibration) {
            bi();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_display_settings) {
            gi(KasaTRVScreenSettingActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_display_settings2) {
            gi(KasaKe110DisplaySettingActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_night_mode) {
            gi(KasaTRVNightModeActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_hold_temperature) {
            gi(KasaTRVHoldTemperatureActivity.class);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_boost_temperature) {
            gi(KasaTRVBoostTemperatureActivity.class);
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        vh().U1();
        ai().a(this);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity
    public void rh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_trv_kasa_settings_feature_ext, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…_ext, flFeatureExt, true)");
        LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding = (LayoutTrvKasaSettingsFeatureExtBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutTrvKasaSettingsFeatureExtBinding;
        if (layoutTrvKasaSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutTrvKasaSettingsFeatureExtBinding = null;
        }
        Dh(layoutTrvKasaSettingsFeatureExtBinding);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LowBatteryFeature lowBatteryFeatureA = LowBatteryFeature.INSTANCE.a(this, getMDeviceIdMD5(), vh().getLowBatteryFeatureHelper());
        this.mLowBatteryFeature = lowBatteryFeatureA;
        if (lowBatteryFeatureA == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeatureA = null;
        }
        LiveData<LowBatteryStatus> liveDataK = lowBatteryFeatureA.k();
        final AnonymousClass1 anonymousClass1 = new yf0.l<LowBatteryStatus, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity.subscribeToViewModel.1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LowBatteryStatus lowBatteryStatus) {
                invoke2(lowBatteryStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LowBatteryStatus lowBatteryStatus) {
                qb0.a.q("TRV", "TRVSetting lowBatteryStatus: " + lowBatteryStatus);
            }
        };
        liveDataK.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.u6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSettingsActivity.ii(anonymousClass1, obj);
            }
        });
        LiveData<String> liveDataW1 = vh().w1();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity.subscribeToViewModel.2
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
                LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding = KasaTRVSettingsActivity.this.mFeatureExtBinding;
                if (layoutTrvKasaSettingsFeatureExtBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutTrvKasaSettingsFeatureExtBinding = null;
                }
                layoutTrvKasaSettingsFeatureExtBinding.f38373f.getRightAnnotationTv().setText(str);
            }
        };
        liveDataW1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.v6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSettingsActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        LiveData<String> liveDataQ1 = vh().q1();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity.subscribeToViewModel.3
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
                LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding = KasaTRVSettingsActivity.this.mFeatureExtBinding;
                if (layoutTrvKasaSettingsFeatureExtBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutTrvKasaSettingsFeatureExtBinding = null;
                }
                layoutTrvKasaSettingsFeatureExtBinding.f38369b.getRightAnnotationTv().setText(str);
            }
        };
        liveDataQ1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.w6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSettingsActivity.ji(lVar2, obj);
            }
        });
        LiveData<String> liveDataV1 = vh().V1();
        final yf0.l<String, pf0.j> lVar3 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity.subscribeToViewModel.4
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
                LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding = KasaTRVSettingsActivity.this.mFeatureExtBinding;
                if (layoutTrvKasaSettingsFeatureExtBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutTrvKasaSettingsFeatureExtBinding = null;
                }
                layoutTrvKasaSettingsFeatureExtBinding.f38380r.getRightAnnotationTv().setText(str);
            }
        };
        liveDataV1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.x6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSettingsActivity.Hh(lVar3, obj);
            }
        });
        LiveData<Boolean> liveDataH2 = vh().h2();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity.subscribeToViewModel.5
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
                if (bool.booleanValue() || !KasaTRVSettingsActivity.Yh(KasaTRVSettingsActivity.this).getIsSupportTempCorrction().get()) {
                    return;
                }
                LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding = KasaTRVSettingsActivity.this.mFeatureExtBinding;
                LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding2 = null;
                if (layoutTrvKasaSettingsFeatureExtBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutTrvKasaSettingsFeatureExtBinding = null;
                }
                layoutTrvKasaSettingsFeatureExtBinding.f38380r.setItemTitleHint(KasaTRVSettingsActivity.this.getString(R.string.temp_correction));
                LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding3 = KasaTRVSettingsActivity.this.mFeatureExtBinding;
                if (layoutTrvKasaSettingsFeatureExtBinding3 == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                } else {
                    layoutTrvKasaSettingsFeatureExtBinding2 = layoutTrvKasaSettingsFeatureExtBinding3;
                }
                layoutTrvKasaSettingsFeatureExtBinding2.f38380r.setRightAnnotationTvVisible(false);
            }
        };
        liveDataH2.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.y6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSettingsActivity.Ih(lVar4, obj);
            }
        });
        LiveData<String> liveDataG1 = vh().G1();
        final yf0.l<String, pf0.j> lVar5 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity.subscribeToViewModel.6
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
                LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding = KasaTRVSettingsActivity.this.mFeatureExtBinding;
                if (layoutTrvKasaSettingsFeatureExtBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutTrvKasaSettingsFeatureExtBinding = null;
                }
                layoutTrvKasaSettingsFeatureExtBinding.f38375i.getRightAnnotationTv().setText(str);
            }
        };
        liveDataG1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.z6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSettingsActivity.subscribeToViewModel$lambda$5(lVar5, obj);
            }
        });
        LiveData<String> liveDataQ12 = vh().Q1();
        final yf0.l<String, pf0.j> lVar6 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity.subscribeToViewModel.7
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
                LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding = KasaTRVSettingsActivity.this.mFeatureExtBinding;
                if (layoutTrvKasaSettingsFeatureExtBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutTrvKasaSettingsFeatureExtBinding = null;
                }
                layoutTrvKasaSettingsFeatureExtBinding.f38371d.getRightAnnotationTv().setText(str);
            }
        };
        liveDataQ12.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.a7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSettingsActivity.Jh(lVar6, obj);
            }
        });
        LiveData<String> liveDataA2 = vh().a2();
        final AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        liveDataA2.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.b7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSettingsActivity.Kh(anonymousClass8, obj);
            }
        });
        LiveData<String> liveDataT1 = vh().T1();
        final yf0.l<String, pf0.j> lVar7 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSettingsActivity.subscribeToViewModel.9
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
                LayoutTrvKasaSettingsFeatureExtBinding layoutTrvKasaSettingsFeatureExtBinding = KasaTRVSettingsActivity.this.mFeatureExtBinding;
                if (layoutTrvKasaSettingsFeatureExtBinding == null) {
                    kotlin.jvm.internal.j.y("mFeatureExtBinding");
                    layoutTrvKasaSettingsFeatureExtBinding = null;
                }
                layoutTrvKasaSettingsFeatureExtBinding.f38379q.getRightAnnotationTv().setText(str);
            }
        };
        liveDataT1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.c7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSettingsActivity.ki(lVar7, obj);
            }
        });
    }
}
