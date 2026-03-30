package com.tplink.iot.kasadevices.kasatrv.view.setting;

import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.databinding.ActivityKasaTrvSetPowerSaveBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.ths.viewmodel.THSReportModeViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.THSReportMode;
import com.tplink.libtpnetwork.enumerate.EnumTHSReportMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaKE110PowerSaveSettingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016R\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/setting/KasaKE110PowerSaveSettingActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvSetPowerSaveBinding;", "", "getLayoutId", "Lpf0/j;", "loadData", "setupDataBinding", "initView", "subscribeToViewModel", "Lcom/tplink/iot/devices/ths/viewmodel/THSReportModeViewModel;", "a", "Lpf0/f;", "lh", "()Lcom/tplink/iot/devices/ths/viewmodel/THSReportModeViewModel;", "mViewModel", "", "b", "Z", "mIsHighSensitivity", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKE110PowerSaveSettingActivity extends IoTMVVMBaseActivity<ActivityKasaTrvSetPowerSaveBinding> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f44023c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<THSReportModeViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKE110PowerSaveSettingActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final THSReportModeViewModel invoke() {
            KasaKE110PowerSaveSettingActivity kasaKE110PowerSaveSettingActivity = this.this$0;
            return (THSReportModeViewModel) ((AndroidViewModel) new ViewModelProvider(kasaKE110PowerSaveSettingActivity, new IoTViewModelFactory(kasaKE110PowerSaveSettingActivity, kasaKE110PowerSaveSettingActivity.getMDeviceIdMD5())).get(THSReportModeViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean mIsHighSensitivity = true;

    public static final /* synthetic */ ActivityKasaTrvSetPowerSaveBinding gh(KasaKE110PowerSaveSettingActivity kasaKE110PowerSaveSettingActivity) {
        return kasaKE110PowerSaveSettingActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final THSReportModeViewModel lh() {
        return (THSReportModeViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(KasaKE110PowerSaveSettingActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            TPSwitchCompat tPSwitchCompat = this$0.getMBinding().f27807b;
            kotlin.jvm.internal.j.g(tPSwitchCompat, "mBinding.switchButton");
            z.f(tPSwitchCompat, 0L, 1, null);
            kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new KasaKE110PowerSaveSettingActivity$setupDataBinding$1$1(this$0, z11, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f44023c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f44023c;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_kasa_trv_set_power_save;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.bat_cam_power_saving_mode);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        lh().p();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().f27807b.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.a
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                KasaKE110PowerSaveSettingActivity.mh(this.f44052a, compoundButton, z11, z12);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MutableLiveData<THSReportMode> mutableLiveDataO = lh().o();
        final yf0.l<THSReportMode, pf0.j> lVar = new yf0.l<THSReportMode, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKE110PowerSaveSettingActivity.subscribeToViewModel.1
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
                    KasaKE110PowerSaveSettingActivity kasaKE110PowerSaveSettingActivity = KasaKE110PowerSaveSettingActivity.this;
                    kasaKE110PowerSaveSettingActivity.mIsHighSensitivity = TextUtils.equals(tHSReportMode.getReportMode(), EnumTHSReportMode.HIGH_SENSITIVITY.getValue());
                    KasaKE110PowerSaveSettingActivity.gh(kasaKE110PowerSaveSettingActivity).f27807b.setChecked(!kasaKE110PowerSaveSettingActivity.mIsHighSensitivity);
                }
            }
        };
        mutableLiveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaKE110PowerSaveSettingActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
    }
}
