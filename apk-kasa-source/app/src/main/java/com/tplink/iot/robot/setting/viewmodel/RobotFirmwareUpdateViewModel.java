package com.tplink.iot.robot.setting.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotFirmwareUpdateViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \\2\u00020\u0001:\u0001]B\u0017\u0012\u0006\u0010W\u001a\u00020V\u0012\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J\u0010\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u0004\u0018\u00010\tJ\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\r\u001a\u00020\u0003J\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u0007H\u0007J\u0006\u0010\u0011\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0007J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0019R$\u00100\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010-\u0018\u00010,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010/R\u0016\u00107\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010=\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010;0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010/R\u001f\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001f\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0>8\u0006¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\bE\u0010BR\u001f\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050>8\u0006¢\u0006\f\n\u0004\bG\u0010@\u001a\u0004\bH\u0010BR\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030>8\u0006¢\u0006\f\n\u0004\bJ\u0010@\u001a\u0004\bK\u0010BR%\u0010O\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010;0>8\u0006¢\u0006\f\n\u0004\bM\u0010@\u001a\u0004\bN\u0010BR'\u0010R\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010-\u0018\u00010,0>8\u0006¢\u0006\f\n\u0004\bP\u0010@\u001a\u0004\bQ\u0010BR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00050>8\u0006¢\u0006\f\n\u0004\bS\u0010@\u001a\u0004\bT\u0010B¨\u0006^"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotFirmwareUpdateViewModel;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "Lze0/q;", "", "G1", "", "status", "Lpf0/j;", "a2", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "getBaseALIoTDevice", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "N1", "S1", "Lze0/a;", "Z1", "W1", "D1", "K1", "V1", DefaultStatesBean.KEY_STATE, "C1", "(Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;)Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "Landroidx/lifecycle/MediatorLiveData;", "p0", "Landroidx/lifecycle/MediatorLiveData;", "mFwDownloadStateLiveData", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "b1", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "mSendDownloadCmdEvent", "i1", "mFirmwareUpdateStateEvent", "Landroidx/databinding/ObservableBoolean;", "p1", "Landroidx/databinding/ObservableBoolean;", "U1", "()Landroidx/databinding/ObservableBoolean;", "setSupportAutoUpdate", "(Landroidx/databinding/ObservableBoolean;)V", "isSupportAutoUpdate", "v1", "mAutoUpdateStatusLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/RealTimeBatteryInfoResult;", "x1", "Landroidx/lifecycle/MutableLiveData;", "mRealTimeBatteryInfoLiveData", "y1", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mBaseALIoTDevice", "M1", "_errorCodeLiveData", "Z", "mIsFwCheckedDownloadedByAutoUpgrade", "b2", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "mFirmwareDownloadStateWhenAutoUpgradeDownloaded", "Lp20/a;", "i2", "mIsFwCheckedDownloadedByAutoUpgradeEventLiveData", "Landroidx/lifecycle/LiveData;", "p2", "Landroidx/lifecycle/LiveData;", "R1", "()Landroidx/lifecycle/LiveData;", "sendDownloadCmdEvent", "v2", "P1", "fwDownloadStateLiveData", "x2", "O1", "firmwareUpdateStateEvent", "y2", "I1", "autoUpdateStatusLiveData", "V2", "T1", "isFwCheckedDownloadedByAutoUpgradeEventLiveData", "p3", "Q1", "realTimeBatteryInfoLiveData", "v3", "J1", "errorCodeLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "m4", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotFirmwareUpdateViewModel extends RobotSettingViewModel {

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final MutableLiveData<Integer> _errorCodeLiveData;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private boolean mIsFwCheckedDownloadedByAutoUpgrade;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private final LiveData<p20.a<Boolean>> isFwCheckedDownloadedByAutoUpgradeEventLiveData;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> mSendDownloadCmdEvent;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private FirmwareDownloadState mFirmwareDownloadStateWhenAutoUpgradeDownloaded;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Integer> mFirmwareUpdateStateEvent;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mIsFwCheckedDownloadedByAutoUpgradeEventLiveData;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<FirmwareDownloadState> mFwDownloadStateLiveData;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean isSupportAutoUpdate;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> sendDownloadCmdEvent;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private final LiveData<zy.n<RealTimeBatteryInfoResult>> realTimeBatteryInfoLiveData;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> mAutoUpdateStatusLiveData;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FirmwareDownloadState> fwDownloadStateLiveData;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> errorCodeLiveData;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<RealTimeBatteryInfoResult>> mRealTimeBatteryInfoLiveData;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> firmwareUpdateStateEvent;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> autoUpdateStatusLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotFirmwareUpdateViewModel(Application application, TPRobotDeviceContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        MediatorLiveData<FirmwareDownloadState> mediatorLiveData = new MediatorLiveData<>();
        this.mFwDownloadStateLiveData = mediatorLiveData;
        SingleLiveEvent<Boolean> singleLiveEvent = new SingleLiveEvent<>();
        this.mSendDownloadCmdEvent = singleLiveEvent;
        SingleLiveEvent<Integer> singleLiveEvent2 = new SingleLiveEvent<>();
        this.mFirmwareUpdateStateEvent = singleLiveEvent2;
        this.isSupportAutoUpdate = new ObservableBoolean(false);
        MediatorLiveData<Boolean> mediatorLiveData2 = new MediatorLiveData<>();
        this.mAutoUpdateStatusLiveData = mediatorLiveData2;
        MutableLiveData<zy.n<RealTimeBatteryInfoResult>> mutableLiveData = new MutableLiveData<>();
        this.mRealTimeBatteryInfoLiveData = mutableLiveData;
        this.mBaseALIoTDevice = iotDeviceContext.getIoTDevice();
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this._errorCodeLiveData = mutableLiveData2;
        MutableLiveData<p20.a<Boolean>> mutableLiveData3 = new MutableLiveData<>();
        this.mIsFwCheckedDownloadedByAutoUpgradeEventLiveData = mutableLiveData3;
        LiveData<AutoUpdateBean> autoUpdateInfoLiveData = w0().getAutoUpdateInfoLiveData();
        final yf0.l<AutoUpdateBean, pf0.j> lVar = new yf0.l<AutoUpdateBean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotFirmwareUpdateViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AutoUpdateBean autoUpdateBean) {
                invoke2(autoUpdateBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AutoUpdateBean autoUpdateBean) {
                if (autoUpdateBean != null) {
                    RobotFirmwareUpdateViewModel.this.mAutoUpdateStatusLiveData.postValue(Boolean.valueOf(autoUpdateBean.isEnable()));
                }
            }
        };
        mediatorLiveData2.addSource(autoUpdateInfoLiveData, new Observer() { // from class: com.tplink.iot.robot.setting.viewmodel.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateViewModel.s1(lVar, obj);
            }
        });
        this.sendDownloadCmdEvent = singleLiveEvent;
        this.fwDownloadStateLiveData = mediatorLiveData;
        this.firmwareUpdateStateEvent = singleLiveEvent2;
        this.autoUpdateStatusLiveData = mediatorLiveData2;
        this.isFwCheckedDownloadedByAutoUpgradeEventLiveData = mutableLiveData3;
        this.realTimeBatteryInfoLiveData = mutableLiveData;
        this.errorCodeLiveData = mutableLiveData2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean E1(yf0.p tmp0, Object obj, Object obj2) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.mo6invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ze0.q<Boolean> G1() {
        ze0.q<AutoUpdateBean> thingAutoUpdateInfo = w0().getThingAutoUpdateInfo();
        final RobotFirmwareUpdateViewModel$getAutoUpdateInfo$1 robotFirmwareUpdateViewModel$getAutoUpdateInfo$1 = new yf0.l<AutoUpdateBean, Boolean>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotFirmwareUpdateViewModel$getAutoUpdateInfo$1
            @Override // yf0.l
            public final Boolean invoke(AutoUpdateBean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        return thingAutoUpdateInfo.i0(new df0.l() { // from class: com.tplink.iot.robot.setting.viewmodel.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotFirmwareUpdateViewModel.H1(robotFirmwareUpdateViewModel$getAutoUpdateInfo$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean H1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X1(RobotFirmwareUpdateViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSendDownloadCmdEvent.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a2(int i11) {
        if (i11 == 0) {
            this.mFirmwareUpdateStateEvent.postValue(2);
        }
        if (i11 == 1 || i11 == 2) {
            this.mFirmwareUpdateStateEvent.postValue(3);
            return;
        }
        if (i11 == 3) {
            this.mFirmwareUpdateStateEvent.postValue(5);
            return;
        }
        if (i11 == 4) {
            this.mFirmwareUpdateStateEvent.postValue(8);
            return;
        }
        switch (i11) {
            case FirmwareDownloadState.UPGRADE_STATE_TRANSFER_FAIL /* -1003 */:
                this.mFirmwareUpdateStateEvent.postValue(9);
                break;
            case FirmwareDownloadState.UPGRADE_STATE_CHECK_FAIL /* -1002 */:
                this.mFirmwareUpdateStateEvent.postValue(6);
                break;
            case FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL /* -1001 */:
                this.mFirmwareUpdateStateEvent.postValue(4);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final FirmwareDownloadState C1(FirmwareDownloadState state) {
        kotlin.jvm.internal.j.h(state, "state");
        FirmwareDownloadState firmwareDownloadState = new FirmwareDownloadState();
        firmwareDownloadState.setStatus(state.getStatus());
        firmwareDownloadState.setDownloadProgress(state.getDownloadProgress());
        firmwareDownloadState.setRebootTime(state.getRebootTime());
        firmwareDownloadState.setUpgradeTime(state.getUpgradeTime());
        firmwareDownloadState.setAutoUpgrade(state.isAutoUpgrade());
        return firmwareDownloadState;
    }

    public final void D1() {
        ze0.q<ThingFirmware> firmwareLatestInfo = w0().getFirmwareLatestInfo();
        ze0.q<FirmwareDownloadState> firmwareDownloadState = w0().getFirmwareDownloadState();
        final yf0.p<ThingFirmware, FirmwareDownloadState, Boolean> pVar = new yf0.p<ThingFirmware, FirmwareDownloadState, Boolean>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotFirmwareUpdateViewModel$doInitCheck$1
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Boolean mo6invoke(ThingFirmware result, FirmwareDownloadState downloadStateResult) {
                kotlin.jvm.internal.j.h(result, "result");
                kotlin.jvm.internal.j.h(downloadStateResult, "downloadStateResult");
                qb0.a.q("FirmwareUpdate", "doInitCheck apply: " + result.isNeedToUpgrade() + ' ' + downloadStateResult.getUpgradeTime() + ' ' + result.getFwVer());
                if (result.isNeedToUpgrade()) {
                    int status = downloadStateResult.getStatus();
                    if (status == -1002 || status == -1001) {
                        status = 0;
                        this.this$0.a2(status);
                        this.this$0.mFwDownloadStateLiveData.postValue(downloadStateResult);
                    } else {
                        if (status == 3) {
                            if (this.this$0.getIsSupportAutoUpdate().get() && downloadStateResult.isAutoUpgrade()) {
                                this.this$0.mIsFwCheckedDownloadedByAutoUpgrade = true;
                                RobotFirmwareUpdateViewModel robotFirmwareUpdateViewModel = this.this$0;
                                robotFirmwareUpdateViewModel.mFirmwareDownloadStateWhenAutoUpgradeDownloaded = robotFirmwareUpdateViewModel.C1(downloadStateResult);
                                this.this$0.mIsFwCheckedDownloadedByAutoUpgradeEventLiveData.postValue(new p20.a(Boolean.TRUE));
                            }
                            downloadStateResult.setStatus(0);
                            status = 0;
                        }
                        this.this$0.a2(status);
                        this.this$0.mFwDownloadStateLiveData.postValue(downloadStateResult);
                    }
                } else {
                    this.this$0.mFirmwareUpdateStateEvent.postValue(7);
                }
                return Boolean.TRUE;
            }
        };
        ze0.q qVarO0 = ze0.q.m1(firmwareLatestInfo, firmwareDownloadState, new df0.c() { // from class: com.tplink.iot.robot.setting.viewmodel.t
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return RobotFirmwareUpdateViewModel.E1(pVar, obj, obj2);
            }
        }).c1(30L, TimeUnit.SECONDS).o0(bf0.a.a());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotFirmwareUpdateViewModel$doInitCheck$2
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
                this.this$0._errorCodeLiveData.setValue(Integer.valueOf(g80.u.a(th2)));
                qb0.a.q("FirmwareUpdate", "doInitCheck error");
                this.this$0.mFirmwareUpdateStateEvent.postValue(7);
            }
        };
        qVarO0.E(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.u
            @Override // df0.g
            public final void accept(Object obj) {
                RobotFirmwareUpdateViewModel.F1(lVar, obj);
            }
        }).L0();
        ze0.q<Boolean> qVarG1 = G1();
        kotlin.jvm.internal.j.e(qVarG1);
        qVarG1.L0();
    }

    public final LiveData<Boolean> I1() {
        return this.autoUpdateStatusLiveData;
    }

    public final LiveData<Integer> J1() {
        return this.errorCodeLiveData;
    }

    public final void K1() {
        ze0.q<FirmwareDownloadState> qVarO0 = w0().getFirmwareDownloadState().o0(bf0.a.a());
        final yf0.l<FirmwareDownloadState, pf0.j> lVar = new yf0.l<FirmwareDownloadState, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotFirmwareUpdateViewModel$getFirmwareDownloadProgressState$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FirmwareDownloadState firmwareDownloadState) {
                invoke2(firmwareDownloadState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FirmwareDownloadState firmwareDownloadState) {
                this.this$0.a2(firmwareDownloadState.getStatus());
                this.this$0.mFwDownloadStateLiveData.postValue(firmwareDownloadState);
            }
        };
        ze0.q<FirmwareDownloadState> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.r
            @Override // df0.g
            public final void accept(Object obj) {
                RobotFirmwareUpdateViewModel.L1(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotFirmwareUpdateViewModel$getFirmwareDownloadProgressState$2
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
                this.this$0._errorCodeLiveData.setValue(Integer.valueOf(g80.u.a(th2)));
                this.this$0.a2(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL);
                FirmwareDownloadState firmwareDownloadState = new FirmwareDownloadState();
                firmwareDownloadState.setStatus(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL);
                this.this$0.mFwDownloadStateLiveData.postValue(firmwareDownloadState);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.s
            @Override // df0.g
            public final void accept(Object obj) {
                RobotFirmwareUpdateViewModel.M1(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: renamed from: N1, reason: from getter */
    public final FirmwareDownloadState getMFirmwareDownloadStateWhenAutoUpgradeDownloaded() {
        return this.mFirmwareDownloadStateWhenAutoUpgradeDownloaded;
    }

    public final LiveData<Integer> O1() {
        return this.firmwareUpdateStateEvent;
    }

    public final LiveData<FirmwareDownloadState> P1() {
        return this.fwDownloadStateLiveData;
    }

    public final LiveData<zy.n<RealTimeBatteryInfoResult>> Q1() {
        return this.realTimeBatteryInfoLiveData;
    }

    public final LiveData<Boolean> R1() {
        return this.sendDownloadCmdEvent;
    }

    /* JADX INFO: renamed from: S1, reason: from getter */
    public final boolean getMIsFwCheckedDownloadedByAutoUpgrade() {
        return this.mIsFwCheckedDownloadedByAutoUpgrade;
    }

    public final LiveData<p20.a<Boolean>> T1() {
        return this.isFwCheckedDownloadedByAutoUpgradeEventLiveData;
    }

    /* JADX INFO: renamed from: U1, reason: from getter */
    public final ObservableBoolean getIsSupportAutoUpdate() {
        return this.isSupportAutoUpdate;
    }

    public final void V1() {
        w0().modifyFirmwareLatestInfo(false);
    }

    @SuppressLint({"CheckResult"})
    public final void W1() {
        ze0.a aVarY = w0().upgradeThingFirmware().u(bf0.a.a()).y(1L);
        df0.a aVar = new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.w
            @Override // df0.a
            public final void run() {
                RobotFirmwareUpdateViewModel.X1(this.f48622a);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotFirmwareUpdateViewModel$sendDownloadCmd$2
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
                this.this$0._errorCodeLiveData.setValue(Integer.valueOf(g80.u.a(th2)));
                if (com.tplink.iot.Utils.n0.d(th2)) {
                    com.tplink.iot.Utils.n0.f();
                }
                this.this$0.mSendDownloadCmdEvent.postValue(Boolean.FALSE);
            }
        };
        aVarY.E(aVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.x
            @Override // df0.g
            public final void accept(Object obj) {
                RobotFirmwareUpdateViewModel.Y1(lVar, obj);
            }
        });
    }

    public final ze0.a Z1() {
        ze0.a aVarY = w0().upgradeThingFirmware().y(1L);
        kotlin.jvm.internal.j.g(aVarY, "repository.upgradeThingFirmware().retry(1)");
        return aVarY;
    }

    /* JADX INFO: renamed from: getBaseALIoTDevice, reason: from getter */
    public final BaseALIoTDevice getMBaseALIoTDevice() {
        return this.mBaseALIoTDevice;
    }
}
