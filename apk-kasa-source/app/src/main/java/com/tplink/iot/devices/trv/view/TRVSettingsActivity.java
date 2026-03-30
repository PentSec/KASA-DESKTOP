package com.tplink.iot.devices.trv.view;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.LayoutTrvSettingsFeatureExtBinding;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.kasa_android.R;
import hq.LowBatteryStatus;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TRVSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0014\u0010\b\u001a\u00020\u0003*\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0014J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "Lpf0/j;", "Kh", "Jh", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "Lh", "Landroid/widget/FrameLayout;", "flFeatureExt", "lh", "subscribeToViewModel", "onResume", "Landroid/view/View;", "v", "onClick", "sh", "Lcom/tplink/iot/databinding/LayoutTrvSettingsFeatureExtBinding;", "g", "Lcom/tplink/iot/databinding/LayoutTrvSettingsFeatureExtBinding;", "mFeatureExtBinding", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "i", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVSettingsActivity extends IoTSettingsBaseActivity<TRVSettingsViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutTrvSettingsFeatureExtBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private LowBatteryFeature mLowBatteryFeature;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f41667k = new LinkedHashMap();

    public TRVSettingsActivity() {
        super(TRVSettingsViewModel.class);
    }

    private final void Jh() {
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        if (lowBatteryFeature.n()) {
            com.tplink.iot.Utils.extension.l.i(this, new yf0.l<com.tplink.iot.Utils.extension.r, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSettingsActivity$gotoProgressCalibrationActivity$dialogBuilder$1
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
            Lh(TRVSetProgressCalibrationActivity.class);
        }
    }

    private final void Kh() {
        TRVSetShutdownModeActivity.INSTANCE.a(this, getMDeviceIdMD5(), false);
    }

    private final void Lh(Class<? extends AppCompatActivity> cls) {
        gotoActivityByDeviceIdMD5(cls, getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void lh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_trv_settings_feature_ext, flFeatureExt, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…_ext, flFeatureExt, true)");
        LayoutTrvSettingsFeatureExtBinding layoutTrvSettingsFeatureExtBinding = (LayoutTrvSettingsFeatureExtBinding) viewDataBindingInflate;
        this.mFeatureExtBinding = layoutTrvSettingsFeatureExtBinding;
        if (layoutTrvSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutTrvSettingsFeatureExtBinding = null;
        }
        zh(layoutTrvSettingsFeatureExtBinding);
        wh(true);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_frost_protection) {
            Lh(TRVSetFrostProtectionActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_child_protection) {
            Lh(TRVSetChildProtectionActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_temp_unit) {
            Lh(TRVSetTemperatureUnitActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_temp_range) {
            Lh(TRVSetTemperatureRangeActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_temp_offset) {
            Lh(TRVSetTemperatureOffsetActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_remove_scale) {
            Lh(TRVSetRemoveScaleActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_shutdown_mode) {
            Kh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_progress_calibration) {
            Jh();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_fw_version) {
            sh();
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        qh().U1();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void sh() {
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        if (lowBatteryFeature.n()) {
            com.tplink.iot.Utils.extension.l.i(this, new yf0.l<com.tplink.iot.Utils.extension.r, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSettingsActivity$gotoFirmwareUpdateActivity$dialogBuilder$1
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(com.tplink.iot.Utils.extension.r rVar) {
                    invoke2(rVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(com.tplink.iot.Utils.extension.r customTPMaterialDialogV2) {
                    kotlin.jvm.internal.j.h(customTPMaterialDialogV2, "$this$customTPMaterialDialogV2");
                    customTPMaterialDialogV2.g(R.string.disallow_update_due_to_low_battery);
                    com.tplink.iot.Utils.extension.r.e(customTPMaterialDialogV2, R.string.action_got_it, customTPMaterialDialogV2.getBtnColorBlue(), null, 4, null);
                }
            }).g(8, 8).show();
        } else {
            super.sh();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LowBatteryFeature lowBatteryFeatureA = LowBatteryFeature.INSTANCE.a(this, getMDeviceIdMD5(), qh().getLowBatteryFeatureHelper());
        this.mLowBatteryFeature = lowBatteryFeatureA;
        if (lowBatteryFeatureA == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeatureA = null;
        }
        LiveData<LowBatteryStatus> liveDataK = lowBatteryFeatureA.k();
        final AnonymousClass1 anonymousClass1 = new yf0.l<LowBatteryStatus, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVSettingsActivity.subscribeToViewModel.1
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
        liveDataK.observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.w0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSettingsActivity.Mh(anonymousClass1, obj);
            }
        });
    }
}
