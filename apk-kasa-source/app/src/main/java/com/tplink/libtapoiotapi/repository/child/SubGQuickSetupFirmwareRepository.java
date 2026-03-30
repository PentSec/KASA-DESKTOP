package com.tplink.libtapoiotapi.repository.child;

import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingComponent;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.result.ThingComponentResult;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.bean.sub.result.SubDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubGQuickSetupFirmwareRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0016\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0002J\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u0007J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/child/SubGQuickSetupFirmwareRepository;", "Lcom/tplink/libtapoiotapi/repository/child/AbstractSubThingRepository;", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingComponent;", "componentList", "Lcom/tplink/libtapoiotnetwork/bean/common/result/ComponentBean;", "buildComponentList", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/FwDownloadStatus;", "U3", "W3", "Lze0/r;", "emitter", "Lpf0/j;", "Q3", "M3", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/RealTimeBatteryInfoResult;", "L3", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Y3", "a4", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGQuickSetupFirmwareRepository extends AbstractSubThingRepository {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubGQuickSetupFirmwareRepository(ThingContext thingContext) {
        super(thingContext, IoTSubDevice.class, SubDeviceRunningInfoResult.class);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t N3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List O3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Q3(final ze0.r<FwDownloadStatus> rVar) {
        final FwDownloadStatus fwDownloadStatus = new FwDownloadStatus(2);
        rVar.onNext(fwDownloadStatus);
        ze0.q<FirmwareDownloadState> firmwareDownloadState = getFirmwareDownloadState();
        final yf0.l<FirmwareDownloadState, pf0.j> lVar = new yf0.l<FirmwareDownloadState, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SubGQuickSetupFirmwareRepository$getFirmwareDownloadState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FirmwareDownloadState firmwareDownloadState2) {
                invoke2(firmwareDownloadState2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FirmwareDownloadState firmwareDownloadState2) {
                int status = firmwareDownloadState2.getStatus();
                if (status == -1003) {
                    fwDownloadStatus.setErrorCode(8);
                } else if (status == 1 || status == 2) {
                    FwDownloadStatus fwDownloadStatus2 = fwDownloadStatus;
                    fwDownloadStatus2.setErrorCode(4);
                    fwDownloadStatus2.setDownloadProgress(firmwareDownloadState2.getDownloadProgress());
                } else if (status == 3) {
                    FwDownloadStatus fwDownloadStatus3 = fwDownloadStatus;
                    fwDownloadStatus3.setErrorCode(5);
                    fwDownloadStatus3.setDownloadProgress(100);
                    fwDownloadStatus3.setInstallTime(firmwareDownloadState2.getUpgradeTime() + firmwareDownloadState2.getRebootTime());
                } else if (status != 4) {
                    fwDownloadStatus.setErrorCode(3);
                } else {
                    FwDownloadStatus fwDownloadStatus4 = fwDownloadStatus;
                    fwDownloadStatus4.setErrorCode(7);
                    fwDownloadStatus4.setDownloadProgress(100);
                }
                rVar.onNext(fwDownloadStatus);
            }
        };
        ze0.q<FirmwareDownloadState> qVarW0 = firmwareDownloadState.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.v4
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQuickSetupFirmwareRepository.R3(lVar, obj);
            }
        }).q(1L, TimeUnit.SECONDS).w0(new df0.e() { // from class: com.tplink.libtapoiotapi.repository.child.w4
            @Override // df0.e
            public final boolean a() {
                return SubGQuickSetupFirmwareRepository.S3(fwDownloadStatus, rVar);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SubGQuickSetupFirmwareRepository$getFirmwareDownloadState$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                rVar.onError(th2);
            }
        };
        qVarW0.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.x4
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQuickSetupFirmwareRepository.T3(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S3(FwDownloadStatus downloadStatus, ze0.r emitter) {
        kotlin.jvm.internal.j.h(downloadStatus, "$downloadStatus");
        kotlin.jvm.internal.j.h(emitter, "$emitter");
        boolean z11 = downloadStatus.getErrorCode() == 3 || downloadStatus.getErrorCode() == 5 || downloadStatus.getErrorCode() == 7;
        if (z11) {
            emitter.onComplete();
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ze0.q<FwDownloadStatus> U3() {
        ze0.q<Long> qVarF1 = ze0.q.f1(2L, TimeUnit.SECONDS);
        final yf0.l<Long, ze0.t<? extends FwDownloadStatus>> lVar = new yf0.l<Long, ze0.t<? extends FwDownloadStatus>>() { // from class: com.tplink.libtapoiotapi.repository.child.SubGQuickSetupFirmwareRepository$getFirmwareDownloadStateDelay$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends FwDownloadStatus> invoke(Long it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.W3();
            }
        };
        ze0.q qVarP = qVarF1.P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.p4
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGQuickSetupFirmwareRepository.V3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "private fun getFirmwareD…ter()\n            }\n    }");
        return qVarP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t V3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<FwDownloadStatus> W3() {
        ze0.q<FwDownloadStatus> qVarO = ze0.q.o(new ze0.s() { // from class: com.tplink.libtapoiotapi.repository.child.u4
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) {
                SubGQuickSetupFirmwareRepository.X3(this.f67386a, rVar);
            }
        });
        kotlin.jvm.internal.j.g(qVarO, "create {\n            get…wnloadState(it)\n        }");
        return qVarO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X3(SubGQuickSetupFirmwareRepository this$0, ze0.r it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        this$0.Q3(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Z3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ComponentBean> buildComponentList(List<? extends ThingComponent> componentList) {
        if (componentList == null) {
            return kotlin.collections.r.i();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<? extends ThingComponent> it = componentList.iterator();
        while (it.hasNext()) {
            arrayList.add(new ComponentBean(it.next()));
        }
        return arrayList;
    }

    public final ze0.q<RealTimeBatteryInfoResult> L3() {
        LocalIoTBaseDevice localIoTDevice;
        ALIoTDevice ioTDevice = ((ThingContext) this.mThingContext).getIoTDevice();
        boolean z11 = false;
        if (ioTDevice != null && (localIoTDevice = ioTDevice.getLocalIoTDevice()) != null && localIoTDevice.isSupportComponent(EnumIoTComponent.BATTERY_DETECT)) {
            z11 = true;
        }
        if (z11) {
            ze0.q<RealTimeBatteryInfoResult> qVarH1 = super.H1();
            kotlin.jvm.internal.j.g(qVarH1, "{\n            super.getR…meBatteryInfo()\n        }");
            return qVarH1;
        }
        ze0.q<RealTimeBatteryInfoResult> qVarK = ze0.q.K();
        kotlin.jvm.internal.j.g(qVarK, "{\n            Observable.empty()\n        }");
        return qVarK;
    }

    public final ze0.q<List<ComponentBean>> M3() {
        ze0.q qVarPostRequest = postRequest("component_nego", ThingComponentResult.class);
        final yf0.l<Throwable, ze0.t<? extends ThingComponentResult>> lVar = new yf0.l<Throwable, ze0.t<? extends ThingComponentResult>>() { // from class: com.tplink.libtapoiotapi.repository.child.SubGQuickSetupFirmwareRepository$getComponentList$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends ThingComponentResult> invoke(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                return this.this$0.tryRemote(throwable) ? ((ThingBaseRepository) this.this$0).mThingCloudRepository.o0(((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingUrl(), ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingName()) : ze0.q.L(throwable);
            }
        };
        ze0.q qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.q4
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGQuickSetupFirmwareRepository.N3(lVar, obj);
            }
        });
        final yf0.l<ThingComponentResult, List<? extends ComponentBean>> lVar2 = new yf0.l<ThingComponentResult, List<? extends ComponentBean>>() { // from class: com.tplink.libtapoiotapi.repository.child.SubGQuickSetupFirmwareRepository$getComponentList$2
            {
                super(1);
            }

            @Override // yf0.l
            public final List<ComponentBean> invoke(ThingComponentResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.buildComponentList(it.getComponentList());
            }
        };
        ze0.q qVarI0 = qVarQ0.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.r4
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGQuickSetupFirmwareRepository.O3(lVar2, obj);
            }
        });
        final yf0.l<List<? extends ComponentBean>, pf0.j> lVar3 = new yf0.l<List<? extends ComponentBean>, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.child.SubGQuickSetupFirmwareRepository$getComponentList$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ComponentBean> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends ComponentBean> list) {
                ALIoTDevice ioTDevice = ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getIoTDevice();
                LocalIoTBaseDevice localIoTDevice = ioTDevice != null ? ioTDevice.getLocalIoTDevice() : null;
                if (localIoTDevice == null) {
                    return;
                }
                localIoTDevice.setComponents(list);
            }
        };
        ze0.q<List<ComponentBean>> qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.child.s4
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQuickSetupFirmwareRepository.P3(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getComponentList(): … = it\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<ThingFirmware> Y3() {
        ze0.q qVarPostRequest = postRequest("get_latest_fw", ThingFirmware.class);
        final yf0.l<Throwable, ze0.t<? extends ThingFirmware>> lVar = new yf0.l<Throwable, ze0.t<? extends ThingFirmware>>() { // from class: com.tplink.libtapoiotapi.repository.child.SubGQuickSetupFirmwareRepository$getLatestFirmwareInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends ThingFirmware> invoke(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                return this.this$0.tryRemote(throwable) ? ((ThingBaseRepository) this.this$0).mThingCloudRepository.u0(((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingUrl(), ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingName()) : ze0.q.L(throwable);
            }
        };
        ze0.q<ThingFirmware> qVarQ0 = qVarPostRequest.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.t4
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGQuickSetupFirmwareRepository.Z3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarQ0, "fun getLatestFirmwareInf…able)\n            }\n    }");
        return qVarQ0;
    }

    public final ze0.q<FwDownloadStatus> a4() {
        ze0.q<FwDownloadStatus> qVarD = upgradeThingFirmware().d(U3());
        kotlin.jvm.internal.j.g(qVarD, "upgradeThingFirmware()\n …wareDownloadStateDelay())");
        return qVarD;
    }
}
