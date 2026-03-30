package com.tplink.iot.robot.onboarding.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.firmware.params.FirmwareInfoParams;
import com.tplink.cloud.bean.firmware.result.FirmwareListResult;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseViewModel;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSetupRepository;
import com.tplinkra.iot.devices.common.DeviceCommonConstant;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: RobotSetupFirmwareViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001e\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0004J\b\u0010\u0016\u001a\u00020\u0004H\u0007J\u0006\u0010\u0017\u001a\u00020\u0004J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018R\u0016\u0010\u001d\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R#\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0)0(8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0(8\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00180(8\u0006¢\u0006\f\n\u0004\b2\u0010+\u001a\u0004\b3\u0010-R!\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0006058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R!\u0010@\u001a\b\u0012\u0004\u0012\u00020<0;8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u00107\u001a\u0004\b>\u0010?¨\u0006E"}, d2 = {"Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupFirmwareViewModel;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseViewModel;", "", "throwable", "Lpf0/j;", ExifInterface.LONGITUDE_EAST, "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "baseDeviceInfo", "Lze0/q;", "Lcom/tplink/libtapoiotnetwork/bean/common/IoTDataWrapper;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "F", "", DeviceCommonConstant.KEY_FW_VER, "R", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/FwDownloadStatus;", "fwDownloadStatus", ExifInterface.LATITUDE_SOUTH, "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupViewModel;", "onBoardingViewModel", "X", "b0", "J", "Y", "", "time", "U", "a", "Ljava/lang/String;", "deviceIdM5", "b", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotSetupRepository;", "d", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotSetupRepository;", "mRobotSetupRepository", "Landroidx/lifecycle/MutableLiveData;", "Lzy/n;", "e", "Landroidx/lifecycle/MutableLiveData;", "O", "()Landroidx/lifecycle/MutableLiveData;", "fwLatestInfoResultEvent", "f", "P", "fwStatusLiveData", "g", "I", "errorCodeLiveData", "Landroidx/lifecycle/MediatorLiveData;", "i", "Lpf0/f;", "Q", "()Landroidx/lifecycle/MediatorLiveData;", "robotBaseDeviceInfo", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "k", "getRobotStateLiveData", "()Landroidx/lifecycle/LiveData;", "robotStateLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSetupFirmwareViewModel extends RobotSetupBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceIdM5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private RobotSetupViewModel onBoardingViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TPIoTClientManager mTPIoTClientManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private RobotSetupRepository mRobotSetupRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<ThingFirmware>> fwLatestInfoResultEvent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<FwDownloadStatus> fwStatusLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> errorCodeLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotBaseDeviceInfo;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotStateLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotSetupFirmwareViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.deviceIdM5 = "";
        this.fwLatestInfoResultEvent = new MutableLiveData<>();
        this.fwStatusLiveData = new MutableLiveData<>();
        this.errorCodeLiveData = new MutableLiveData<>();
        this.robotBaseDeviceInfo = kotlin.b.b(new RobotSetupFirmwareViewModel$robotBaseDeviceInfo$2(this));
        this.robotStateLiveData = kotlin.b.b(new RobotSetupFirmwareViewModel$robotStateLiveData$2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(Throwable th2) {
        int iA = g80.u.a(th2);
        if (iA == -3008 || iA == -3004 || iA == -3001) {
            this.errorCodeLiveData.postValue(Integer.valueOf(iA));
        } else {
            this.fwStatusLiveData.postValue(new FwDownloadStatus(3));
        }
    }

    private final ze0.q<IoTDataWrapper<ThingFirmware>> F(RobotBaseDeviceInfo baseDeviceInfo) {
        FirmwareInfoParams firmwareInfoParams = new FirmwareInfoParams();
        firmwareInfoParams.setDeviceId(baseDeviceInfo.getDeviceId());
        firmwareInfoParams.setFwId(baseDeviceInfo.getFwId());
        firmwareInfoParams.setHwId(baseDeviceInfo.getHwId());
        firmwareInfoParams.setOemId(baseDeviceInfo.getOemId());
        String fwVer = baseDeviceInfo.getFwVer();
        kotlin.jvm.internal.j.g(fwVer, "baseDeviceInfo.fwVer");
        firmwareInfoParams.setDevFwCurrentVer(R(fwVer));
        firmwareInfoParams.setLocale(g80.t.e(Locale.getDefault()));
        TPIoTClientManager tPIoTClientManager = this.mTPIoTClientManager;
        if (tPIoTClientManager == null) {
            kotlin.jvm.internal.j.y("mTPIoTClientManager");
            tPIoTClientManager = null;
        }
        return tPIoTClientManager.g1(firmwareInfoParams).c1(10L, TimeUnit.SECONDS).t0(new FirmwareListResult()).P(new df0.l() { // from class: com.tplink.iot.robot.onboarding.viewmodel.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSetupFirmwareViewModel.G(this.f47870a, (FirmwareListResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t G(RobotSetupFirmwareViewModel this$0, FirmwareListResult it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        if (it.getFwList() != null) {
            kotlin.jvm.internal.j.g(it.getFwList(), "it.fwList");
            if (!r2.isEmpty()) {
                RobotSetupRepository robotSetupRepository = this$0.mRobotSetupRepository;
                if (robotSetupRepository == null) {
                    kotlin.jvm.internal.j.y("mRobotSetupRepository");
                    robotSetupRepository = null;
                }
                ze0.q<ThingFirmware> firmwareLatestInfo = robotSetupRepository.getFirmwareLatestInfo();
                final RobotSetupFirmwareViewModel$getCloudFirmwareLatestInfo$1$1$1 robotSetupFirmwareViewModel$getCloudFirmwareLatestInfo$1$1$1 = new yf0.l<ThingFirmware, ze0.t<? extends IoTDataWrapper<ThingFirmware>>>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel$getCloudFirmwareLatestInfo$1$1$1
                    @Override // yf0.l
                    public final ze0.t<? extends IoTDataWrapper<ThingFirmware>> invoke(ThingFirmware firmware) {
                        kotlin.jvm.internal.j.h(firmware, "firmware");
                        return ze0.q.h0(new IoTDataWrapper(firmware));
                    }
                };
                return firmwareLatestInfo.P(new df0.l() { // from class: com.tplink.iot.robot.onboarding.viewmodel.b
                    @Override // df0.l
                    public final Object apply(Object obj) {
                        return RobotSetupFirmwareViewModel.H(robotSetupFirmwareViewModel$getCloudFirmwareLatestInfo$1$1$1, obj);
                    }
                });
            }
        }
        return ze0.q.h0(new IoTDataWrapper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t H(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t K(RobotSetupFirmwareViewModel this$0, Boolean sync) {
        ALRobotDevice robotDevice;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(sync, "sync");
        RobotSetupRepository robotSetupRepository = this$0.mRobotSetupRepository;
        RobotSetupRepository robotSetupRepository2 = null;
        if (robotSetupRepository == null) {
            kotlin.jvm.internal.j.y("mRobotSetupRepository");
            robotSetupRepository = null;
        }
        TPRobotDeviceContext ioTDeviceContext = robotSetupRepository.getIoTDeviceContext();
        RobotBaseDeviceInfo robotBaseDeviceInfo = (ioTDeviceContext == null || (robotDevice = ioTDeviceContext.getRobotDevice()) == null) ? null : robotDevice.getRobotBaseDeviceInfo();
        if (sync.booleanValue() && robotBaseDeviceInfo != null) {
            RobotSetupRepository robotSetupRepository3 = this$0.mRobotSetupRepository;
            if (robotSetupRepository3 == null) {
                kotlin.jvm.internal.j.y("mRobotSetupRepository");
                robotSetupRepository3 = null;
            }
            TPRobotDeviceContext ioTDeviceContext2 = robotSetupRepository3.getIoTDeviceContext();
            if ((ioTDeviceContext2 != null ? ioTDeviceContext2.getRobotComponent() : null) != null) {
                qb0.a.e("getFirmwareLatestInfoAndDeviceInfo get Device Info成功");
                RobotSetupViewModel robotSetupViewModel = this$0.onBoardingViewModel;
                if (robotSetupViewModel == null) {
                    kotlin.jvm.internal.j.y("onBoardingViewModel");
                    robotSetupViewModel = null;
                }
                if (!robotSetupViewModel.getIsKeepInherit().get()) {
                    RobotSetupViewModel robotSetupViewModel2 = this$0.onBoardingViewModel;
                    if (robotSetupViewModel2 == null) {
                        kotlin.jvm.internal.j.y("onBoardingViewModel");
                        robotSetupViewModel2 = null;
                    }
                    QuickSetupDeviceInfoBean quickSetupDeviceInfoBean = new QuickSetupDeviceInfoBean(robotSetupViewModel2.Y0().get(), null);
                    RobotSetupRepository robotSetupRepository4 = this$0.mRobotSetupRepository;
                    if (robotSetupRepository4 == null) {
                        kotlin.jvm.internal.j.y("mRobotSetupRepository");
                    } else {
                        robotSetupRepository2 = robotSetupRepository4;
                    }
                    robotSetupRepository2.x2(quickSetupDeviceInfoBean).C();
                }
                return this$0.F(robotBaseDeviceInfo);
            }
        }
        qb0.a.e("getFirmwareLatestInfoAndDeviceInfo get Device Info失败");
        return ze0.q.h0(new IoTDataWrapper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(RobotSetupFirmwareViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TPIoTClientManager tPIoTClientManager = this$0.mTPIoTClientManager;
        if (tPIoTClientManager == null) {
            kotlin.jvm.internal.j.y("mTPIoTClientManager");
            tPIoTClientManager = null;
        }
        tPIoTClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final String R(String fwVer) {
        if (TextUtils.isEmpty(fwVer)) {
            return "";
        }
        int iQ = StringsKt__StringsKt.Q(fwVer, SSLClient.WHITE_SPACE, 0, false, 6, null);
        if (iQ <= 0) {
            return fwVer;
        }
        try {
            String strSubstring = fwVer.substring(0, iQ);
            kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        } catch (Exception unused) {
            return fwVer;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final void S(final FwDownloadStatus fwDownloadStatus) {
        this.fwStatusLiveData.postValue(fwDownloadStatus);
        if (fwDownloadStatus == null || fwDownloadStatus.getErrorCode() != 5) {
            return;
        }
        int installTime = fwDownloadStatus.getInstallTime();
        if (installTime <= 0) {
            fwDownloadStatus.setErrorCode(6);
            this.fwStatusLiveData.postValue(fwDownloadStatus);
        } else {
            ze0.q<Long> qVarF1 = ze0.q.f1(installTime, TimeUnit.SECONDS);
            final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel$postDownStatus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                    invoke2(l11);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Long l11) {
                    fwDownloadStatus.setErrorCode(6);
                    this.P().postValue(fwDownloadStatus);
                }
            };
            qVarF1.M0(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.k
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupFirmwareViewModel.T(lVar, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W() {
        qb0.a.d(RobotSetupViewModel.INSTANCE.b(), "saveAutoUpdateConfig success");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Integer> I() {
        return this.errorCodeLiveData;
    }

    @SuppressLint({"CheckResult"})
    public final void J() {
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null) {
            kotlin.jvm.internal.j.y("mRobotSetupRepository");
            robotSetupRepository = null;
        }
        ze0.q qVarA = robotSetupRepository.syncComponentInfoAndDeviceInfo().P(new df0.l() { // from class: com.tplink.iot.robot.onboarding.viewmodel.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSetupFirmwareViewModel.K(this.f47851a, (Boolean) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).A(new df0.a() { // from class: com.tplink.iot.robot.onboarding.viewmodel.c
            @Override // df0.a
            public final void run() {
                RobotSetupFirmwareViewModel.L(this.f47855a);
            }
        });
        final yf0.l<IoTDataWrapper<ThingFirmware>, pf0.j> lVar = new yf0.l<IoTDataWrapper<ThingFirmware>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel$getFirmwareLatestInfoAndDeviceInfo$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTDataWrapper<ThingFirmware> ioTDataWrapper) {
                invoke2(ioTDataWrapper);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTDataWrapper<ThingFirmware> ioTDataWrapper) {
                if (ioTDataWrapper.getData() != null) {
                    this.this$0.O().postValue(new zy.n<>(0, ioTDataWrapper.getData()));
                } else {
                    qb0.a.e("getFirmwareLatestInfoAndDeviceInfo get fw失败或没有新固件");
                    this.this$0.O().postValue(new zy.n<>(1, null));
                }
            }
        };
        df0.g gVar = new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.d
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupFirmwareViewModel.M(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel$getFirmwareLatestInfoAndDeviceInfo$4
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
                this.this$0.O().postValue(new zy.n<>(1, null));
            }
        };
        qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.e
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupFirmwareViewModel.N(lVar2, obj);
            }
        });
    }

    public final MutableLiveData<zy.n<ThingFirmware>> O() {
        return this.fwLatestInfoResultEvent;
    }

    public final MutableLiveData<FwDownloadStatus> P() {
        return this.fwStatusLiveData;
    }

    public final MediatorLiveData<RobotBaseDeviceInfo> Q() {
        return (MediatorLiveData) this.robotBaseDeviceInfo.getValue();
    }

    public final void U(int i11) {
        AutoUpdateBean autoUpdateBean = new AutoUpdateBean(true, i11, 120);
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null) {
            kotlin.jvm.internal.j.y("mRobotSetupRepository");
            robotSetupRepository = null;
        }
        ze0.a thingAutoUpdateInfo = robotSetupRepository.setThingAutoUpdateInfo(autoUpdateBean);
        final RobotSetupFirmwareViewModel$saveAutoUpdateConfig$1 robotSetupFirmwareViewModel$saveAutoUpdateConfig$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel$saveAutoUpdateConfig$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.d(RobotSetupViewModel.INSTANCE.b(), "saveAutoUpdateConfig error:" + th2.getMessage());
            }
        };
        thingAutoUpdateInfo.m(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.f
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupFirmwareViewModel.V(robotSetupFirmwareViewModel$saveAutoUpdateConfig$1, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.robot.onboarding.viewmodel.g
            @Override // df0.a
            public final void run() {
                RobotSetupFirmwareViewModel.W();
            }
        }).C();
    }

    public final void X(RobotSetupViewModel onBoardingViewModel) {
        kotlin.jvm.internal.j.h(onBoardingViewModel, "onBoardingViewModel");
        this.onBoardingViewModel = onBoardingViewModel;
        s7.a aVarA = s7.b.a(u10.a.g(), TPIoTClientManager.class);
        kotlin.jvm.internal.j.g(aVarA, "create(TPAppCloudContext…lientManager::class.java)");
        this.mTPIoTClientManager = (TPIoTClientManager) aVarA;
        String currentDeviceId = onBoardingViewModel.getCurrentDeviceId();
        if (!(currentDeviceId == null || currentDeviceId.length() == 0)) {
            String strH = ac0.a.h(onBoardingViewModel.getCurrentDeviceId());
            kotlin.jvm.internal.j.g(strH, "getMD5String(onBoardingViewModel.currentDeviceId)");
            this.deviceIdM5 = strH;
        }
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarG = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.g(this.deviceIdM5, RobotSetupRepository.class);
        kotlin.jvm.internal.j.g(bVarG, "createRobot(deviceIdM5, …upRepository::class.java)");
        this.mRobotSetupRepository = (RobotSetupRepository) bVarG;
    }

    public final void Y() {
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null) {
            kotlin.jvm.internal.j.y("mRobotSetupRepository");
            robotSetupRepository = null;
        }
        ze0.q<FwDownloadStatus> qVarStartFirmwareDownload = robotSetupRepository.startFirmwareDownload();
        final yf0.l<FwDownloadStatus, pf0.j> lVar = new yf0.l<FwDownloadStatus, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel$startDownload$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FwDownloadStatus fwDownloadStatus) {
                invoke2(fwDownloadStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FwDownloadStatus fwDownloadStatus) {
                this.this$0.S(fwDownloadStatus);
            }
        };
        ze0.q<FwDownloadStatus> qVarG = qVarStartFirmwareDownload.G(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.h
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupFirmwareViewModel.Z(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel$startDownload$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                RobotSetupFirmwareViewModel robotSetupFirmwareViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                robotSetupFirmwareViewModel.E(it);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.i
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupFirmwareViewModel.a0(lVar2, obj);
            }
        }).L0();
    }

    public final void b0() {
        RobotSetupViewModel robotSetupViewModel = this.onBoardingViewModel;
        RobotSetupRepository robotSetupRepository = null;
        if (robotSetupViewModel == null) {
            kotlin.jvm.internal.j.y("onBoardingViewModel");
            robotSetupViewModel = null;
        }
        RobotSetupRepository robotSetupRepository2 = this.mRobotSetupRepository;
        if (robotSetupRepository2 == null) {
            kotlin.jvm.internal.j.y("mRobotSetupRepository");
        } else {
            robotSetupRepository = robotSetupRepository2;
        }
        robotSetupViewModel.n2(robotSetupRepository);
    }
}
