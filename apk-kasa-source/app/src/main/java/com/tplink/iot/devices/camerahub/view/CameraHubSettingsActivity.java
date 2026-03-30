package com.tplink.iot.devices.camerahub.view;

import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.databinding.ActivityCameraHubSettingsBinding;
import com.tplink.iot.devicecommon.feature.DeviceRemoveFeature;
import com.tplink.iot.devicecommon.view.IoTDeviceInfoCommonActivity;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.camerahub.view.CameraHubSettingsActivity;
import com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenSettingActivity;
import com.tplink.iot.devices.camerahub.viewmodel.CameraHubSettingsViewModel;
import com.tplink.iot.view.iotcommon.IoTSettingAvatarActivity;
import com.tplink.iot.view.iotcommon.IoTSettingLocationSelectActivity;
import com.tplink.iot.view.iotcommon.IoTSettingNameActivity;
import com.tplink.iot.view.ipcamera.setting.AutoRebootActivity;
import com.tplink.iot.view.ipcamera.setting.DiagnoseSettingActivity;
import com.tplink.iot.view.ipcamera.setting.firmware.FirmwareUpdateNewIpcActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.DiagnoseSettingViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CameraHubSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u001a\u0010\n\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0002J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0014J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/tplink/iot/devices/camerahub/view/CameraHubSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityCameraHubSettingsBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/devicecommon/feature/DeviceRemoveFeature$b;", "Lpf0/j;", "qh", "Lp20/a;", "", NotificationCompat.CATEGORY_EVENT, "oh", "getLayoutId", "setupDataBinding", "initView", "Landroid/view/View;", "v", "onClick", "subscribeToViewModel", "loadData", "onResume", "onSuccess", "Q2", "Lcom/tplink/iot/devices/camerahub/viewmodel/CameraHubSettingsViewModel;", "a", "Lpf0/f;", "nh", "()Lcom/tplink/iot/devices/camerahub/viewmodel/CameraHubSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/ipcamera/setting/DiagnoseSettingViewModel;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/setting/DiagnoseSettingViewModel;", "mDiagnoseModel", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "c", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mBaseALIoTDevice", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubSettingsActivity extends IoTMVVMBaseActivity<ActivityCameraHubSettingsBinding> implements View.OnClickListener, DeviceRemoveFeature.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private DiagnoseSettingViewModel mDiagnoseModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f39658d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<CameraHubSettingsViewModel>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubSettingsActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CameraHubSettingsViewModel invoke() {
            CameraHubSettingsActivity cameraHubSettingsActivity = this.this$0;
            return (CameraHubSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(cameraHubSettingsActivity, new CameraViewModelFactory(cameraHubSettingsActivity, cameraHubSettingsActivity.getMDeviceIdMD5())).get(CameraHubSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.camerahub.view.CameraHubSettingsActivity$loadData$1, reason: invalid class name */
    /* JADX INFO: compiled from: CameraHubSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpf0/j;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.a<pf0.j> {
        AnonymousClass1() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(CameraHubSettingsActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            ItemInfoLayout itemInfoLayout = CameraHubSettingsActivity.ih(this$0).f26074v;
            kotlin.jvm.internal.j.g(itemInfoLayout, "mBinding.itemUserManual");
            itemInfoLayout.setVisibility(0);
        }

        @Override // yf0.a
        public /* bridge */ /* synthetic */ pf0.j invoke() {
            invoke2();
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final CameraHubSettingsActivity cameraHubSettingsActivity = CameraHubSettingsActivity.this;
            cameraHubSettingsActivity.runOnUiThread(new Runnable() { // from class: com.tplink.iot.devices.camerahub.view.p
                @Override // java.lang.Runnable
                public final void run() {
                    CameraHubSettingsActivity.AnonymousClass1.b(cameraHubSettingsActivity);
                }
            });
        }
    }

    public static final /* synthetic */ ActivityCameraHubSettingsBinding ih(CameraHubSettingsActivity cameraHubSettingsActivity) {
        return cameraHubSettingsActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CameraHubSettingsViewModel nh() {
        return (CameraHubSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oh(p20.a<Integer> aVar) {
        if (aVar == null) {
            com.tplink.iot.Utils.extension.l.j();
            return;
        }
        Integer numA = aVar.a();
        if (numA == null) {
            return;
        }
        int iIntValue = numA.intValue();
        if (iIntValue == -1) {
            com.tplink.iot.Utils.extension.l.l(this, null, 1, null);
            return;
        }
        if (iIntValue == 0) {
            com.tplink.iot.Utils.extension.l.j();
            gotoMainActivity();
        } else {
            if (iIntValue != 10) {
                return;
            }
            com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(CameraHubSettingsActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            this$0.nh().t0(z11);
        }
    }

    private final void qh() {
        com.tplink.iot.Utils.extension.l.I(this, new yf0.l<u, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubSettingsActivity$showRebootHubConfirmDialog$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(u uVar) {
                invoke2(uVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(u showTPMaterialDialogV3) {
                kotlin.jvm.internal.j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                showTPMaterialDialogV3.l(R.string.device_setting_reboot_tips);
                showTPMaterialDialogV3.f(R.string.common_cancel, showTPMaterialDialogV3.getBtnColorBlack(), null);
                int btnColorRed = showTPMaterialDialogV3.getBtnColorRed();
                final CameraHubSettingsActivity cameraHubSettingsActivity = this.this$0;
                showTPMaterialDialogV3.i(R.string.device_setting_reboot, btnColorRed, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubSettingsActivity$showRebootHubConfirmDialog$1.1
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        cameraHubSettingsActivity.nh().q0();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.feature.DeviceRemoveFeature.b
    public void Q2() {
        com.tplink.iot.Utils.extension.l.l(this, null, 1, null);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f39658d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f39658d;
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
        return R.layout.activity_camera_hub_settings;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.common_device_settings);
        getMBinding().f26078z.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devices.camerahub.view.l
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                CameraHubSettingsActivity.ph(this.f39671a, compoundButton, z11, z12);
            }
        });
        DeviceRemoveFeature.Companion companion = DeviceRemoveFeature.INSTANCE;
        Button button = getMBinding().f26061b;
        kotlin.jvm.internal.j.g(button, "mBinding.btnRemove");
        companion.a(this, button, getMDeviceIdMD5()).v(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        tq.b.b(nh().getUserManualUrl(), new AnonymousClass1());
        nh().T();
        nh().M();
        nh().I();
        DiagnoseSettingViewModel diagnoseSettingViewModel = this.mDiagnoseModel;
        DiagnoseSettingViewModel diagnoseSettingViewModel2 = null;
        if (diagnoseSettingViewModel == null) {
            kotlin.jvm.internal.j.y("mDiagnoseModel");
            diagnoseSettingViewModel = null;
        }
        diagnoseSettingViewModel.D(getMDeviceIdMD5());
        DiagnoseSettingViewModel diagnoseSettingViewModel3 = this.mDiagnoseModel;
        if (diagnoseSettingViewModel3 == null) {
            kotlin.jvm.internal.j.y("mDiagnoseModel");
        } else {
            diagnoseSettingViewModel2 = diagnoseSettingViewModel3;
        }
        diagnoseSettingViewModel2.E(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String deviceId;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_avatar) {
            gotoActivityByDeviceIdMD5(IoTSettingAvatarActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_name) {
            gotoActivityByDeviceIdMD5(IoTSettingNameActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_location) {
            BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
            if (baseALIoTDevice == null || (deviceId = baseALIoTDevice.getDeviceId()) == null) {
                return;
            }
            IoTSettingLocationSelectActivity.mh(this, deviceId);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_siren) {
            gotoActivityByDeviceIdMD5(CameraHubSirenSettingActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_device_info) {
            gotoActivityByDeviceIdMD5(IoTDeviceInfoCommonActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_fw_version) {
            FirmwareUpdateNewIpcActivity.ih(this, getMDeviceIdMD5(), false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_diagnose) {
            gotoActivityByDeviceIdMD5(DiagnoseSettingActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_auto_reboot) {
            gotoActivityByDeviceIdMD5(AutoRebootActivity.class, getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_reboot) {
            qh();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        nh().Y();
    }

    @Override // com.tplink.iot.devicecommon.feature.DeviceRemoveFeature.b
    public void onSuccess() {
        gotoMainActivity();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        this.mDiagnoseModel = (DiagnoseSettingViewModel) new ViewModelProvider(this).get(DiagnoseSettingViewModel.class);
        ActivityCameraHubSettingsBinding mBinding = getMBinding();
        mBinding.e(this);
        mBinding.f(nh());
        DiagnoseSettingViewModel diagnoseSettingViewModel = this.mDiagnoseModel;
        if (diagnoseSettingViewModel == null) {
            kotlin.jvm.internal.j.y("mDiagnoseModel");
            diagnoseSettingViewModel = null;
        }
        mBinding.d(diagnoseSettingViewModel);
        mBinding.f26066g.getItemInfoTextView().setMaxLines(2);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataG = nh().G();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubSettingsActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                CameraHubSettingsActivity.this.mBaseALIoTDevice = baseALIoTDevice;
            }
        };
        liveDataG.observe(this, new Observer() { // from class: com.tplink.iot.devices.camerahub.view.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubSettingsActivity.rh(lVar, obj);
            }
        });
        LiveData<LatestFirmwareInfo> liveDataO = nh().O();
        final yf0.l<LatestFirmwareInfo, pf0.j> lVar2 = new yf0.l<LatestFirmwareInfo, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubSettingsActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LatestFirmwareInfo latestFirmwareInfo) {
                invoke2(latestFirmwareInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LatestFirmwareInfo latestFirmwareInfo) {
                ItemSettingLayout itemSettingLayout = CameraHubSettingsActivity.ih(CameraHubSettingsActivity.this).f26068k;
                boolean z11 = false;
                if (latestFirmwareInfo != null && latestFirmwareInfo.needToUpgrade()) {
                    z11 = true;
                }
                itemSettingLayout.setNotificationVisible(z11);
            }
        };
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.devices.camerahub.view.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubSettingsActivity.sh(lVar2, obj);
            }
        });
        MutableLiveData<p20.a<Integer>> mutableLiveDataW = nh().W();
        final yf0.l<p20.a<Integer>, pf0.j> lVar3 = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubSettingsActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                CameraHubSettingsActivity.this.oh(aVar);
            }
        };
        mutableLiveDataW.observe(this, new Observer() { // from class: com.tplink.iot.devices.camerahub.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubSettingsActivity.subscribeToViewModel$lambda$5(lVar3, obj);
            }
        });
    }
}
