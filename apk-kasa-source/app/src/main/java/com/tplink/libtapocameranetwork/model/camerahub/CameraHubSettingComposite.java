package com.tplink.libtapocameranetwork.model.camerahub;

import com.tplink.libtapocameranetwork.model.BasicInfo;
import com.tplink.libtapocameranetwork.model.HardDiskInfo;
import com.tplink.libtapocameranetwork.model.HardDiskLoop;
import com.tplink.libtapocameranetwork.model.LedStatus;
import com.tplink.libtapocameranetwork.model.Method;
import com.tplink.libtapocameranetwork.model.Model;
import com.tplink.libtapocameranetwork.model.Module;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.RebootInfo;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Section;
import com.tplink.libtapocameranetwork.model.Timezone;
import com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.db.android.model.Location;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraHubModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007\b\u0016¢\u0006\u0002\u0010\u0002BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\u000b\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0010HÆ\u0003J]\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020<HÖ\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006>"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/CameraHubSettingComposite;", "", "()V", "basicInfo", "Lcom/tplink/libtapocameranetwork/model/BasicInfo;", "rebootInfo", "Lcom/tplink/libtapocameranetwork/model/RebootInfo;", "hardDiskLoop", "Lcom/tplink/libtapocameranetwork/model/HardDiskLoop;", "hardDiskInfo", "Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;", "ledStatus", "Lcom/tplink/libtapocameranetwork/model/LedStatus;", "deviceLoadInfo", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", Location.TIMEZONE, "Lcom/tplink/libtapocameranetwork/model/Timezone;", "(Lcom/tplink/libtapocameranetwork/model/BasicInfo;Lcom/tplink/libtapocameranetwork/model/RebootInfo;Lcom/tplink/libtapocameranetwork/model/HardDiskLoop;Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;Lcom/tplink/libtapocameranetwork/model/LedStatus;Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;Lcom/tplink/libtapocameranetwork/model/Timezone;)V", "getBasicInfo", "()Lcom/tplink/libtapocameranetwork/model/BasicInfo;", "setBasicInfo", "(Lcom/tplink/libtapocameranetwork/model/BasicInfo;)V", "getDeviceLoadInfo", "()Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "setDeviceLoadInfo", "(Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;)V", "getHardDiskInfo", "()Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;", "setHardDiskInfo", "(Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;)V", "getHardDiskLoop", "()Lcom/tplink/libtapocameranetwork/model/HardDiskLoop;", "setHardDiskLoop", "(Lcom/tplink/libtapocameranetwork/model/HardDiskLoop;)V", "getLedStatus", "()Lcom/tplink/libtapocameranetwork/model/LedStatus;", "setLedStatus", "(Lcom/tplink/libtapocameranetwork/model/LedStatus;)V", "getRebootInfo", "()Lcom/tplink/libtapocameranetwork/model/RebootInfo;", "setRebootInfo", "(Lcom/tplink/libtapocameranetwork/model/RebootInfo;)V", "getTimezone", "()Lcom/tplink/libtapocameranetwork/model/Timezone;", "setTimezone", "(Lcom/tplink/libtapocameranetwork/model/Timezone;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CameraHubSettingComposite {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private BasicInfo basicInfo;
    private DeviceLoadInfo deviceLoadInfo;
    private HardDiskInfo hardDiskInfo;
    private HardDiskLoop hardDiskLoop;
    private LedStatus ledStatus;
    private RebootInfo rebootInfo;
    private Timezone timezone;

    /* JADX INFO: compiled from: CameraHubModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/CameraHubSettingComposite$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/camerahub/CameraHubSettingComposite;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<CameraHubSettingComposite> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public CameraHubSettingComposite fromMultipleResponse(MultipleResponse response) {
            HardDiskInfo hardDiskInfo;
            j.h(response, "response");
            CameraHubSettingComposite cameraHubSettingComposite = new CameraHubSettingComposite();
            for (Response<Wrappers> response2 : response.getResponses()) {
                Wrappers result = response2.getResult();
                String method = response2.getMethod();
                if (j.c(method, Method.GET_DEVICE_INFO.getValue())) {
                    cameraHubSettingComposite.setBasicInfo((BasicInfo) Model.typeCast(result, BasicInfo.class));
                } else if (j.c(method, Method.GET_REBOOT.getValue())) {
                    cameraHubSettingComposite.setRebootInfo((RebootInfo) Model.typeCast(result, Module.TIMING_REBOOT, Section.REBOOT));
                } else if (j.c(method, Method.GET_LED_STATUS.getValue())) {
                    cameraHubSettingComposite.setLedStatus((LedStatus) Model.typeCast(result, LedStatus.class));
                } else if (j.c(method, Method.GET_DEVICE_LOAD_INFO.getValue())) {
                    cameraHubSettingComposite.setDeviceLoadInfo((DeviceLoadInfo) Model.typeCastJson(result, DeviceLoadInfo.class));
                } else if (j.c(method, Method.GET_SD_CARD_STATUS.getValue())) {
                    List list = (List) Model.typeCast(result, Module.HARD_DISK_MANAGE, Section.HARD_DISK_INFO);
                    if (list != null) {
                        List list2 = list;
                        ArrayList arrayList = new ArrayList(s.s(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add((HardDiskInfo) CollectionsKt___CollectionsKt.K(((Map) it.next()).values()));
                        }
                        hardDiskInfo = (HardDiskInfo) CollectionsKt___CollectionsKt.L(arrayList);
                    } else {
                        hardDiskInfo = null;
                    }
                    cameraHubSettingComposite.setHardDiskInfo(hardDiskInfo);
                } else if (j.c(method, Method.GET_CIRCULAR_RECORDING_CONFIG.getValue())) {
                    cameraHubSettingComposite.setHardDiskLoop((HardDiskLoop) Model.typeCast(result, HardDiskLoop.class));
                } else if (j.c(method, Method.GET_TIMEZONE.getValue())) {
                    cameraHubSettingComposite.setTimezone((Timezone) Model.typeCast(result, Module.SYSTEM, Section.BASIC));
                }
            }
            return cameraHubSettingComposite;
        }
    }

    public CameraHubSettingComposite(BasicInfo basicInfo, RebootInfo rebootInfo, HardDiskLoop hardDiskLoop, HardDiskInfo hardDiskInfo, LedStatus ledStatus, DeviceLoadInfo deviceLoadInfo, Timezone timezone) {
        this.basicInfo = basicInfo;
        this.rebootInfo = rebootInfo;
        this.hardDiskLoop = hardDiskLoop;
        this.hardDiskInfo = hardDiskInfo;
        this.ledStatus = ledStatus;
        this.deviceLoadInfo = deviceLoadInfo;
        this.timezone = timezone;
    }

    public static /* synthetic */ CameraHubSettingComposite copy$default(CameraHubSettingComposite cameraHubSettingComposite, BasicInfo basicInfo, RebootInfo rebootInfo, HardDiskLoop hardDiskLoop, HardDiskInfo hardDiskInfo, LedStatus ledStatus, DeviceLoadInfo deviceLoadInfo, Timezone timezone, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            basicInfo = cameraHubSettingComposite.basicInfo;
        }
        if ((i11 & 2) != 0) {
            rebootInfo = cameraHubSettingComposite.rebootInfo;
        }
        RebootInfo rebootInfo2 = rebootInfo;
        if ((i11 & 4) != 0) {
            hardDiskLoop = cameraHubSettingComposite.hardDiskLoop;
        }
        HardDiskLoop hardDiskLoop2 = hardDiskLoop;
        if ((i11 & 8) != 0) {
            hardDiskInfo = cameraHubSettingComposite.hardDiskInfo;
        }
        HardDiskInfo hardDiskInfo2 = hardDiskInfo;
        if ((i11 & 16) != 0) {
            ledStatus = cameraHubSettingComposite.ledStatus;
        }
        LedStatus ledStatus2 = ledStatus;
        if ((i11 & 32) != 0) {
            deviceLoadInfo = cameraHubSettingComposite.deviceLoadInfo;
        }
        DeviceLoadInfo deviceLoadInfo2 = deviceLoadInfo;
        if ((i11 & 64) != 0) {
            timezone = cameraHubSettingComposite.timezone;
        }
        return cameraHubSettingComposite.copy(basicInfo, rebootInfo2, hardDiskLoop2, hardDiskInfo2, ledStatus2, deviceLoadInfo2, timezone);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BasicInfo getBasicInfo() {
        return this.basicInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RebootInfo getRebootInfo() {
        return this.rebootInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final HardDiskLoop getHardDiskLoop() {
        return this.hardDiskLoop;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HardDiskInfo getHardDiskInfo() {
        return this.hardDiskInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LedStatus getLedStatus() {
        return this.ledStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DeviceLoadInfo getDeviceLoadInfo() {
        return this.deviceLoadInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Timezone getTimezone() {
        return this.timezone;
    }

    public final CameraHubSettingComposite copy(BasicInfo basicInfo, RebootInfo rebootInfo, HardDiskLoop hardDiskLoop, HardDiskInfo hardDiskInfo, LedStatus ledStatus, DeviceLoadInfo deviceLoadInfo, Timezone timezone) {
        return new CameraHubSettingComposite(basicInfo, rebootInfo, hardDiskLoop, hardDiskInfo, ledStatus, deviceLoadInfo, timezone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraHubSettingComposite)) {
            return false;
        }
        CameraHubSettingComposite cameraHubSettingComposite = (CameraHubSettingComposite) other;
        return j.c(this.basicInfo, cameraHubSettingComposite.basicInfo) && j.c(this.rebootInfo, cameraHubSettingComposite.rebootInfo) && j.c(this.hardDiskLoop, cameraHubSettingComposite.hardDiskLoop) && j.c(this.hardDiskInfo, cameraHubSettingComposite.hardDiskInfo) && j.c(this.ledStatus, cameraHubSettingComposite.ledStatus) && j.c(this.deviceLoadInfo, cameraHubSettingComposite.deviceLoadInfo) && j.c(this.timezone, cameraHubSettingComposite.timezone);
    }

    public final BasicInfo getBasicInfo() {
        return this.basicInfo;
    }

    public final DeviceLoadInfo getDeviceLoadInfo() {
        return this.deviceLoadInfo;
    }

    public final HardDiskInfo getHardDiskInfo() {
        return this.hardDiskInfo;
    }

    public final HardDiskLoop getHardDiskLoop() {
        return this.hardDiskLoop;
    }

    public final LedStatus getLedStatus() {
        return this.ledStatus;
    }

    public final RebootInfo getRebootInfo() {
        return this.rebootInfo;
    }

    public final Timezone getTimezone() {
        return this.timezone;
    }

    public int hashCode() {
        BasicInfo basicInfo = this.basicInfo;
        int iHashCode = (basicInfo == null ? 0 : basicInfo.hashCode()) * 31;
        RebootInfo rebootInfo = this.rebootInfo;
        int iHashCode2 = (iHashCode + (rebootInfo == null ? 0 : rebootInfo.hashCode())) * 31;
        HardDiskLoop hardDiskLoop = this.hardDiskLoop;
        int iHashCode3 = (iHashCode2 + (hardDiskLoop == null ? 0 : hardDiskLoop.hashCode())) * 31;
        HardDiskInfo hardDiskInfo = this.hardDiskInfo;
        int iHashCode4 = (iHashCode3 + (hardDiskInfo == null ? 0 : hardDiskInfo.hashCode())) * 31;
        LedStatus ledStatus = this.ledStatus;
        int iHashCode5 = (iHashCode4 + (ledStatus == null ? 0 : ledStatus.hashCode())) * 31;
        DeviceLoadInfo deviceLoadInfo = this.deviceLoadInfo;
        int iHashCode6 = (iHashCode5 + (deviceLoadInfo == null ? 0 : deviceLoadInfo.hashCode())) * 31;
        Timezone timezone = this.timezone;
        return iHashCode6 + (timezone != null ? timezone.hashCode() : 0);
    }

    public final void setBasicInfo(BasicInfo basicInfo) {
        this.basicInfo = basicInfo;
    }

    public final void setDeviceLoadInfo(DeviceLoadInfo deviceLoadInfo) {
        this.deviceLoadInfo = deviceLoadInfo;
    }

    public final void setHardDiskInfo(HardDiskInfo hardDiskInfo) {
        this.hardDiskInfo = hardDiskInfo;
    }

    public final void setHardDiskLoop(HardDiskLoop hardDiskLoop) {
        this.hardDiskLoop = hardDiskLoop;
    }

    public final void setLedStatus(LedStatus ledStatus) {
        this.ledStatus = ledStatus;
    }

    public final void setRebootInfo(RebootInfo rebootInfo) {
        this.rebootInfo = rebootInfo;
    }

    public final void setTimezone(Timezone timezone) {
        this.timezone = timezone;
    }

    public String toString() {
        return "CameraHubSettingComposite(basicInfo=" + this.basicInfo + ", rebootInfo=" + this.rebootInfo + ", hardDiskLoop=" + this.hardDiskLoop + ", hardDiskInfo=" + this.hardDiskInfo + ", ledStatus=" + this.ledStatus + ", deviceLoadInfo=" + this.deviceLoadInfo + ", timezone=" + this.timezone + ')';
    }

    public CameraHubSettingComposite() {
        this(null, null, null, null, null, null, null);
    }
}
