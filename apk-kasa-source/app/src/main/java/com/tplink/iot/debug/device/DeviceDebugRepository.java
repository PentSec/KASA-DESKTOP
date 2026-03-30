package com.tplink.iot.debug.device;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDebugRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002J\u001e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0002J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018J\u000e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001bJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0002J\u000e\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001dJ\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00022\u0006\u0010\u0019\u001a\u00020!J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0002R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00062"}, d2 = {"Lcom/tplink/iot/debug/device/DeviceDebugRepository;", "Lcom/tplink/libtapoiotapi/repository/parent/AbstractThingRepository;", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/FwDownloadStatus;", "getFwDownloadStatus", "", "url", "Lze0/a;", "sendDownloadFwCommand", "startFirmwareDownload", "serverType", "setServerInfo", "Lcom/tplink/iot/debug/device/ServerInfo;", "getServerInfo", AppMeasurementSdk.ConditionalUserProperty.NAME, "psd", "keyType", "setWirelessInfo", "Lcom/tplink/iot/debug/device/HomeKitInfo;", "homeKitInfo", "setHomeKitInfo", "getHomeKitInfo", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "getThingModel", "Lcom/tplink/iot/debug/device/Sub1gSetInfoParams;", "params", "setSub1gSetInfo", "Lcom/tplink/iot/debug/device/TempDetectInfo;", "setTempDetectTest", "Lcom/tplink/iot/debug/device/TSSInfo;", "getTSSInfo", "tssInfo", "setTSSInfo", "Lcom/tplink/iot/debug/device/TSSOnboardingParams;", "Lcom/tplink/iot/debug/device/TSSQueryResult;", "getTSSOnboardingQueryInfo", "Lcom/tplink/iot/debug/device/TSSRawDviResult;", "getRawDviInfo", "Landroidx/lifecycle/MutableLiveData;", "mServerTypeLiveData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "serverTypeLiveData", "Landroidx/lifecycle/LiveData;", "getServerTypeLiveData", "()Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceDebugRepository extends AbstractThingRepository {
    private final MutableLiveData<String> mServerTypeLiveData;
    private final LiveData<String> serverTypeLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceDebugRepository(ThingContext thingContext) {
        super(thingContext, LocalIoTBaseDevice.class, DeviceRunningInfoResult.class);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.mServerTypeLiveData = mutableLiveData;
        this.serverTypeLiveData = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<FwDownloadStatus> getFwDownloadStatus() {
        final FwDownloadStatus fwDownloadStatus = new FwDownloadStatus(2);
        ze0.q<FirmwareDownloadState> qVarW0 = getFirmwareDownloadState().q(1L, TimeUnit.SECONDS).w0(new df0.e() { // from class: com.tplink.iot.debug.device.p0
            @Override // df0.e
            public final boolean a() {
                return DeviceDebugRepository.getFwDownloadStatus$lambda$3(fwDownloadStatus);
            }
        });
        final yf0.l<FirmwareDownloadState, FwDownloadStatus> lVar = new yf0.l<FirmwareDownloadState, FwDownloadStatus>() { // from class: com.tplink.iot.debug.device.DeviceDebugRepository.getFwDownloadStatus.2
            {
                super(1);
            }

            @Override // yf0.l
            public final FwDownloadStatus invoke(FirmwareDownloadState it) {
                kotlin.jvm.internal.j.h(it, "it");
                int status = it.getStatus();
                if (status == -1002 || status == -1001) {
                    fwDownloadStatus.setErrorCode(3);
                } else if (status == 1 || status == 2) {
                    fwDownloadStatus.setErrorCode(4);
                    fwDownloadStatus.setDownloadProgress(it.getDownloadProgress());
                } else if (status != 3) {
                    fwDownloadStatus.setErrorCode(0);
                } else {
                    fwDownloadStatus.setErrorCode(5);
                    fwDownloadStatus.setDownloadProgress(100);
                    fwDownloadStatus.setInstallTime(it.getUpgradeTime() + it.getRebootTime());
                }
                return fwDownloadStatus;
            }
        };
        ze0.q qVarI0 = qVarW0.i0(new df0.l() { // from class: com.tplink.iot.debug.device.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return DeviceDebugRepository.getFwDownloadStatus$lambda$4(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "downloadState = FwDownlo…p downloadState\n        }");
        return qVarI0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getFwDownloadStatus$lambda$3(FwDownloadStatus downloadState) {
        kotlin.jvm.internal.j.h(downloadState, "$downloadState");
        return downloadState.getErrorCode() == 3 || downloadState.getErrorCode() == 5 || downloadState.getErrorCode() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FwDownloadStatus getFwDownloadStatus$lambda$4(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (FwDownloadStatus) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getServerInfo$lambda$2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setServerInfo$lambda$1(DeviceDebugRepository this$0, String serverType) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(serverType, "$serverType");
        this$0.mServerTypeLiveData.postValue(serverType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t startFirmwareDownload$lambda$0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    public final ze0.q<HomeKitInfo> getHomeKitInfo() {
        ze0.q<HomeKitInfo> qVarPostRequest = postRequest("get_homekit_info", HomeKitInfo.class);
        kotlin.jvm.internal.j.g(qVarPostRequest, "postRequest(IoTNetworkDe… HomeKitInfo::class.java)");
        return qVarPostRequest;
    }

    public final ze0.q<TSSRawDviResult> getRawDviInfo() {
        ze0.q<TSSRawDviResult> qVarPostRequest = postRequest("get_raw_dvi", TSSRawDviResult.class);
        kotlin.jvm.internal.j.g(qVarPostRequest, "postRequest(IoTNetworkDe…RawDviResult::class.java)");
        return qVarPostRequest;
    }

    public final ze0.q<ServerInfo> getServerInfo() {
        ze0.q qVarPostRequest = postRequest("get_server_info", null, ServerInfo.class);
        final yf0.l<ServerInfo, pf0.j> lVar = new yf0.l<ServerInfo, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugRepository.getServerInfo.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ServerInfo serverInfo) {
                invoke2(serverInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ServerInfo serverInfo) {
                DeviceDebugRepository.this.mServerTypeLiveData.postValue(kotlin.jvm.internal.j.c(serverInfo.getServerType(), "") ? "dist" : serverInfo.getServerType());
            }
        };
        ze0.q<ServerInfo> qVarG = qVarPostRequest.G(new df0.g() { // from class: com.tplink.iot.debug.device.s0
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceDebugRepository.getServerInfo$lambda$2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getServerInfo(): Obs…Type)\n            }\n    }");
        return qVarG;
    }

    public final LiveData<String> getServerTypeLiveData() {
        return this.serverTypeLiveData;
    }

    public final ze0.q<TSSInfo> getTSSInfo() {
        ze0.q<TSSInfo> qVarPostRequest = postRequest("get_tss_info", TSSInfo.class);
        kotlin.jvm.internal.j.g(qVarPostRequest, "postRequest(IoTNetworkDe…NFO, TSSInfo::class.java)");
        return qVarPostRequest;
    }

    public final ze0.q<TSSQueryResult> getTSSOnboardingQueryInfo(TSSOnboardingParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q<TSSQueryResult> qVarPostRequest = postRequest("tss_onboarding", params, TSSQueryResult.class);
        kotlin.jvm.internal.j.g(qVarPostRequest, "postRequest(IoTNetworkDe…SQueryResult::class.java)");
        return qVarPostRequest;
    }

    public final ThingModel getThingModel() {
        return this.mThingCloudRepository.x0(((ThingContext) this.mThingContext).getThingModelId());
    }

    public final ze0.a sendDownloadFwCommand(String url) {
        kotlin.jvm.internal.j.h(url, "url");
        ze0.a aVarB0 = postRequest("fw_download", new FwUpdateParams(url), Boolean.class).b0();
        kotlin.jvm.internal.j.g(aVarB0, "postRequest(IoTNetworkDe…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.a setHomeKitInfo(HomeKitInfo homeKitInfo) {
        kotlin.jvm.internal.j.h(homeKitInfo, "homeKitInfo");
        ze0.a aVarB0 = postRequest("set_homekit_info", homeKitInfo, Boolean.class).b0();
        kotlin.jvm.internal.j.g(aVarB0, "postRequest(IoTNetworkDe…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.a setServerInfo(final String serverType) {
        kotlin.jvm.internal.j.h(serverType, "serverType");
        ze0.a aVarB0 = postRequest("set_server_info", new ServerInfo(serverType), Boolean.class).B(new df0.a() { // from class: com.tplink.iot.debug.device.t0
            @Override // df0.a
            public final void run() {
                DeviceDebugRepository.setServerInfo$lambda$1(this.f38903a, serverType);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "postRequest(IoTNetworkDe…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.a setSub1gSetInfo(Sub1gSetInfoParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.a aVarB0 = postRequest("sub1g_set_info", params, Boolean.class).b0();
        kotlin.jvm.internal.j.g(aVarB0, "postRequest(IoTNetworkDe…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.a setTSSInfo(TSSInfo tssInfo) {
        kotlin.jvm.internal.j.h(tssInfo, "tssInfo");
        ze0.a aVarB0 = postRequest("set_tss_info", tssInfo, Boolean.class).b0();
        kotlin.jvm.internal.j.g(aVarB0, "postRequest(IoTNetworkDe…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.a setTempDetectTest(TempDetectInfo params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.a aVarB0 = postRequest("temp_detect_test", params, Boolean.class).b0();
        kotlin.jvm.internal.j.g(aVarB0, "postRequest(IoTNetworkDe…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.a setWirelessInfo(String name, String psd, String keyType) {
        kotlin.jvm.internal.j.h(name, "name");
        kotlin.jvm.internal.j.h(psd, "psd");
        kotlin.jvm.internal.j.h(keyType, "keyType");
        ze0.a aVarB0 = postRequest("set_wireless_info", new WirelessInfoParams(name, psd, keyType), Boolean.class).b0();
        kotlin.jvm.internal.j.g(aVarB0, "postRequest(IoTNetworkDe…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.q<FwDownloadStatus> startFirmwareDownload() {
        ze0.q<Long> qVarF1 = ze0.q.f1(2L, TimeUnit.SECONDS);
        final yf0.l<Long, ze0.t<? extends FwDownloadStatus>> lVar = new yf0.l<Long, ze0.t<? extends FwDownloadStatus>>() { // from class: com.tplink.iot.debug.device.DeviceDebugRepository.startFirmwareDownload.1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends FwDownloadStatus> invoke(Long it) {
                kotlin.jvm.internal.j.h(it, "it");
                return DeviceDebugRepository.this.getFwDownloadStatus();
            }
        };
        ze0.q qVarP = qVarF1.P(new df0.l() { // from class: com.tplink.iot.debug.device.r0
            @Override // df0.l
            public final Object apply(Object obj) {
                return DeviceDebugRepository.startFirmwareDownload$lambda$0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "fun startFirmwareDownloa…wDownloadStatus() }\n    }");
        return qVarP;
    }
}
