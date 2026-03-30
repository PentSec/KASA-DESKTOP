package com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide;

import android.app.Application;
import androidx.core.app.NotificationCompat;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameranetwork.model.BasicInfo;
import com.tplink.libtapocameranetwork.model.BatteryCamMultiInfo;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.BatteryStatus;
import com.tplink.libtapocameranetwork.model.CameraInfo;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import sx.b;
import sx.h;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: SubCameraInstallGuideViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 h2\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\rJ\u0006\u0010\u0011\u001a\u00020\u0004J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R$\u0010+\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020&8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R$\u00104\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u000101008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R'\u0010:\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u000101058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001c\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00103R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002058\u0006¢\u0006\f\n\u0004\b=\u00107\u001a\u0004\b>\u00109R\u0017\u0010E\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010H\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bF\u0010B\u001a\u0004\bG\u0010DR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00060I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010T\u001a\u00020O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00060I8\u0006¢\u0006\f\n\u0004\bU\u0010K\u001a\u0004\bV\u0010MR\u0014\u0010[\u001a\u00020X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b¨\u0006i"}, d2 = {"Lcom/tplink/iot/viewmodel/quicksetup/subg/camerainstallguide/SubCameraInstallGuideViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "c0", "", "deviceIdMD5", "b0", "M", "d0", "e0", "B", "Lze0/q;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "Y", ExifInterface.LONGITUDE_EAST, "N", "Lcom/tplink/libtapocameranetwork/model/BatteryCamMultiInfo;", "batteryCamMultiInfo", "C", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "<set-?>", "b", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", ExifInterface.GPS_DIRECTION_TRUE, "()Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "subDeviceModel", "Lsx/b;", "c", "Lsx/b;", "L", "()Lsx/b;", "cameraSetupResources", "Lqx/d;", "d", "Lqx/d;", "K", "()Lqx/d;", "cameraGuideResources", "Lio/reactivex/disposables/a;", "e", "Lio/reactivex/disposables/a;", "mTestSignalDisposable", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "f", "Landroidx/lifecycle/MutableLiveData;", "mToolbarEvent", "Landroidx/lifecycle/LiveData;", "g", "Landroidx/lifecycle/LiveData;", "U", "()Landroidx/lifecycle/LiveData;", "toolbarEvent", "i", "mRssiLiveData", "k", "R", "rssiLiveData", "Landroidx/databinding/ObservableInt;", "o", "Landroidx/databinding/ObservableInt;", "I", "()Landroidx/databinding/ObservableInt;", "batteryStatus", "p", "H", "batteryLevel", "Landroidx/databinding/ObservableField;", "q", "Landroidx/databinding/ObservableField;", "J", "()Landroidx/databinding/ObservableField;", "batteryText", "Landroidx/databinding/ObservableBoolean;", "r", "Landroidx/databinding/ObservableBoolean;", "X", "()Landroidx/databinding/ObservableBoolean;", "isBatteryViewVisible", "s", ExifInterface.LATITUDE_SOUTH, "speedTagValue", "Lcom/tplink/libtapocameraapi/repo/LiveVideoRepository;", "Q", "()Lcom/tplink/libtapocameraapi/repo/LiveVideoRepository;", "mLiveVideoRepository", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "P", "()Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "mCameraSettingRepository", "Lcom/tplink/libtapocameraapi/repo/BatterySettingRepository;", "O", "()Lcom/tplink/libtapocameraapi/repo/BatterySettingRepository;", "mBatterySettingRepository", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "v", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraInstallGuideViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f62036w = 20001;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f62037x = TDPDefine.TDP_SERVER_PORT;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private SubDeviceModel subDeviceModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private sx.b cameraSetupResources;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private qx.d cameraGuideResources;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a mTestSignalDisposable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mToolbarEvent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> toolbarEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mRssiLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> rssiLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt batteryStatus;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt batteryLevel;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> batteryText;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isBatteryViewVisible;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> speedTagValue;

    /* JADX INFO: renamed from: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SubCameraInstallGuideViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/viewmodel/quicksetup/subg/camerainstallguide/SubCameraInstallGuideViewModel$a;", "", "", "TOOLBAR_CANCEL", "I", "b", "()I", "TOOLBAR_BACK", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final int a() {
            return SubCameraInstallGuideViewModel.f62037x;
        }

        public final int b() {
            return SubCameraInstallGuideViewModel.f62036w;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubCameraInstallGuideViewModel(Application application) {
        super(application);
        j.h(application, "application");
        this.mDeviceIdMD5 = "";
        this.subDeviceModel = SubDeviceModel.CAMERA_C420;
        this.cameraSetupResources = b.C0732b.f89462a;
        this.cameraGuideResources = qx.b.f87311a;
        this.mTestSignalDisposable = new io.reactivex.disposables.a();
        MutableLiveData<p20.a<Integer>> mutableLiveData = new MutableLiveData<>();
        this.mToolbarEvent = mutableLiveData;
        this.toolbarEvent = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.mRssiLiveData = mutableLiveData2;
        this.rssiLiveData = mutableLiveData2;
        this.batteryStatus = new ObservableInt();
        this.batteryLevel = new ObservableInt();
        this.batteryText = new ObservableField<>();
        this.isBatteryViewVisible = new ObservableBoolean();
        this.speedTagValue = new ObservableField<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(BatteryCamMultiInfo batteryCamMultiInfo) {
        BatteryStatus batteryStatus = batteryCamMultiInfo.getBatteryStatus();
        BatteryPowerSave batteryPowerSave = batteryCamMultiInfo.getBatteryPowerSave();
        if (batteryStatus == null || batteryPowerSave == null) {
            return;
        }
        boolean zInPowerSaveMode = batteryPowerSave.inPowerSaveMode();
        Integer batteryPercent = batteryStatus.getBatteryPercent();
        if (batteryPercent != null) {
            int iIntValue = batteryPercent.intValue();
            String batteryCharging = batteryStatus.getBatteryCharging();
            if (batteryCharging != null) {
                int iHashCode = batteryCharging.hashCode();
                if (iHashCode != -1986416409) {
                    if (iHashCode == 2497) {
                        if (batteryCharging.equals("NO")) {
                            if (zInPowerSaveMode) {
                                D(this, 5, iIntValue);
                                return;
                            } else {
                                D(this, 1, iIntValue);
                                return;
                            }
                        }
                        return;
                    }
                    if (iHashCode != 77409741 || !batteryCharging.equals("QUICK")) {
                        return;
                    }
                } else if (!batteryCharging.equals("NORMAL")) {
                    return;
                }
                if (iIntValue < 100) {
                    D(this, 2, iIntValue);
                } else {
                    D(this, 3, 100);
                }
            }
        }
    }

    private static final void D(SubCameraInstallGuideViewModel subCameraInstallGuideViewModel, int i11, int i12) {
        subCameraInstallGuideViewModel.batteryStatus.set(i11);
        subCameraInstallGuideViewModel.batteryLevel.set(i12);
        subCameraInstallGuideViewModel.batteryText.set(subCameraInstallGuideViewModel.getApplication().getString(R.string.battery_percent, Integer.valueOf(i12)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final String N() {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.mDeviceIdMD5);
        String deviceModel = baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceModel() : null;
        return deviceModel == null ? "" : deviceModel;
    }

    private final BatterySettingRepository O() {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarE = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.mDeviceIdMD5, BatterySettingRepository.class);
        j.g(bVarE, "createCamera(mDeviceIdMD…ngRepository::class.java)");
        return (BatterySettingRepository) bVarE;
    }

    private final CameraSettingRepository P() {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarE = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.mDeviceIdMD5, CameraSettingRepository.class);
        j.g(bVarE, "createCamera(mDeviceIdMD…ngRepository::class.java)");
        return (CameraSettingRepository) bVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveVideoRepository Q() {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarE = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.mDeviceIdMD5, LiveVideoRepository.class);
        j.g(bVarE, "createCamera(mDeviceIdMD…eoRepository::class.java)");
        return (LiveVideoRepository) bVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String W(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (String) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pf0.j f0(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (pf0.j) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void B() {
        this.mTestSignalDisposable.e();
    }

    public final void E() {
        q<BatteryCamMultiInfo> qVarO0 = O().O().o0(bf0.a.a());
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel$getBatteryInfoAndDisplay$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.getIsBatteryViewVisible().set(false);
            }
        };
        q<BatteryCamMultiInfo> qVarH = qVarO0.H(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.a
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallGuideViewModel.F(lVar, obj);
            }
        });
        final l<BatteryCamMultiInfo, pf0.j> lVar2 = new l<BatteryCamMultiInfo, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel$getBatteryInfoAndDisplay$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BatteryCamMultiInfo batteryCamMultiInfo) {
                invoke2(batteryCamMultiInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BatteryCamMultiInfo it) {
                this.this$0.getIsBatteryViewVisible().set(true);
                SubCameraInstallGuideViewModel subCameraInstallGuideViewModel = this.this$0;
                j.g(it, "it");
                subCameraInstallGuideViewModel.C(it);
            }
        };
        qVarH.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.b
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallGuideViewModel.G(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final ObservableInt getBatteryLevel() {
        return this.batteryLevel;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final ObservableInt getBatteryStatus() {
        return this.batteryStatus;
    }

    public final ObservableField<String> J() {
        return this.batteryText;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final qx.d getCameraGuideResources() {
        return this.cameraGuideResources;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final sx.b getCameraSetupResources() {
        return this.cameraSetupResources;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    public final LiveData<Integer> R() {
        return this.rssiLiveData;
    }

    public final ObservableField<String> S() {
        return this.speedTagValue;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final SubDeviceModel getSubDeviceModel() {
        return this.subDeviceModel;
    }

    public final LiveData<p20.a<Integer>> U() {
        return this.toolbarEvent;
    }

    public final q<String> V() {
        String strS = Q().S();
        if (!(strS == null || strS.length() == 0)) {
            qb0.a.q("SubCameraInstallGuideViewModel", "getVideoResolution use cached video resolution");
            q<String> qVarH0 = q.h0(strS);
            j.g(qVarH0, "{\n            log { \"get…ideoResolution)\n        }");
            return qVarH0;
        }
        qb0.a.q("SubCameraInstallGuideViewModel", "getVideoResolution null video resolution");
        q<Boolean> qVarK0 = Q().k0();
        final l<Boolean, String> lVar = new l<Boolean, String>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel$getVideoResolution$2
            {
                super(1);
            }

            @Override // yf0.l
            public final String invoke(Boolean it) {
                j.h(it, "it");
                return this.this$0.Q().S();
            }
        };
        q qVarI0 = qVarK0.i0(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubCameraInstallGuideViewModel.W(lVar, obj);
            }
        });
        j.g(qVarI0, "fun getVideoResolution()…solution)\n        }\n    }");
        return qVarI0;
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final ObservableBoolean getIsBatteryViewVisible() {
        return this.isBatteryViewVisible;
    }

    public final q<Boolean> Y() {
        q<Boolean> qVarJ1 = P().J1(!P().u0().getImageFlipEnable());
        final l<Boolean, pf0.j> lVar = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel$reversePreview$1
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
                qb0.a.q("SubCameraInstallGuideViewModel", "reversePreview newFlipEnable: " + bool);
            }
        };
        q<Boolean> qVarG = qVarJ1.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.f
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallGuideViewModel.Z(lVar, obj);
            }
        });
        final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel$reversePreview$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.q("SubCameraInstallGuideViewModel", "reversePreview error: " + th2);
            }
        };
        q<Boolean> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.g
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallGuideViewModel.a0(lVar2, obj);
            }
        });
        j.g(qVarE, "fun reversePreview(): Ob…it\" }\n            }\n    }");
        return qVarE;
    }

    public final void b0(String str) {
        if (str == null) {
            str = "";
        }
        this.mDeviceIdMD5 = str;
    }

    public final void c0(int i11) {
        this.mToolbarEvent.setValue(new p20.a<>(Integer.valueOf(i11)));
    }

    public final void d0() {
        SubDeviceModel subDeviceModelFromValue = SubDeviceModel.fromValue(N());
        j.g(subDeviceModelFromValue, "fromValue(getDeviceModel())");
        this.subDeviceModel = subDeviceModelFromValue;
        this.cameraSetupResources = h.a(subDeviceModelFromValue);
        this.cameraGuideResources = qx.e.d(this.subDeviceModel);
    }

    public final void e0() {
        q<CameraInfo> qVarV0 = P().v0();
        final l<CameraInfo, pf0.j> lVar = new l<CameraInfo, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel$testSignalStrength$disposable$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CameraInfo cameraInfo) {
                invoke2(cameraInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CameraInfo it) {
                j.h(it, "it");
                MutableLiveData mutableLiveData = this.this$0.mRssiLiveData;
                BasicInfo basicInfo = it.getBasicInfo();
                mutableLiveData.postValue(basicInfo != null ? basicInfo.getRssi() : null);
            }
        };
        q<R> qVarI0 = qVarV0.i0(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubCameraInstallGuideViewModel.f0(lVar, obj);
            }
        });
        final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel$testSignalStrength$disposable$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.mRssiLiveData.postValue(null);
            }
        };
        this.mTestSignalDisposable.c(qVarI0.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.d
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallGuideViewModel.g0(lVar2, obj);
            }
        }).L0());
    }
}
