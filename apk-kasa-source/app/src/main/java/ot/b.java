package ot;

import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import com.tplinkra.iot.devices.hub.AbstractHub;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SubGSetupHubCandidateBean.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002\u0016\u0007B)\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010$¢\u0006\u0004\b*\u0010+B)\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b*\u0010,B)\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b*\u0010-J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0014\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010)\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010%\u001a\u0004\b\u0016\u0010&\"\u0004\b'\u0010(¨\u0006."}, d2 = {"Lot/b;", "", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo$LoadType;", "loadType", "", "e", "", "b", "", "f", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/LoadInfoBean;", "loadInfo", "Lpf0/j;", "k", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "j", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "firmware", "g", "Lcom/tplink/libtapocameranetwork/model/LatestFirmwareInfo;", "h", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "a", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "c", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "i", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", AbstractHub.MODULE, "Lot/b$b;", "Lot/b$b;", "d", "()Lot/b$b;", "setIotHubInfo", "(Lot/b$b;)V", "iotHubInfo", "Lot/b$a;", "Lot/b$a;", "()Lot/b$a;", "setCameraHubInfo", "(Lot/b$a;)V", "cameraHubInfo", "<init>", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;Lot/b$b;Lot/b$a;)V", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/LoadInfoBean;Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;)V", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;Lcom/tplink/libtapocameranetwork/model/LatestFirmwareInfo;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice hub;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private C0667b iotHubInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a cameraHubInfo;

    /* JADX INFO: compiled from: SubGSetupHubCandidateBean.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u0003\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lot/b$a;", "", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "a", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "b", "()Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "d", "(Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;)V", "loadInfo", "Lcom/tplink/libtapocameranetwork/model/LatestFirmwareInfo;", "Lcom/tplink/libtapocameranetwork/model/LatestFirmwareInfo;", "()Lcom/tplink/libtapocameranetwork/model/LatestFirmwareInfo;", "c", "(Lcom/tplink/libtapocameranetwork/model/LatestFirmwareInfo;)V", "firmware", "<init>", "(Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;Lcom/tplink/libtapocameranetwork/model/LatestFirmwareInfo;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private DeviceLoadInfo loadInfo;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private LatestFirmwareInfo firmware;

        public a(DeviceLoadInfo deviceLoadInfo, LatestFirmwareInfo latestFirmwareInfo) {
            this.loadInfo = deviceLoadInfo;
            this.firmware = latestFirmwareInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final LatestFirmwareInfo getFirmware() {
            return this.firmware;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final DeviceLoadInfo getLoadInfo() {
            return this.loadInfo;
        }

        public final void c(LatestFirmwareInfo latestFirmwareInfo) {
            this.firmware = latestFirmwareInfo;
        }

        public final void d(DeviceLoadInfo deviceLoadInfo) {
            this.loadInfo = deviceLoadInfo;
        }

        public /* synthetic */ a(DeviceLoadInfo deviceLoadInfo, LatestFirmwareInfo latestFirmwareInfo, int i11, f fVar) {
            this((i11 & 1) != 0 ? null : deviceLoadInfo, (i11 & 2) != 0 ? null : latestFirmwareInfo);
        }
    }

    /* JADX INFO: renamed from: ot.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SubGSetupHubCandidateBean.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u0003\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lot/b$b;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/LoadInfoBean;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/LoadInfoBean;", "b", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/LoadInfoBean;", "d", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/LoadInfoBean;)V", "loadInfo", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "()Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "c", "(Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;)V", "firmware", "<init>", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/LoadInfoBean;Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0667b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private LoadInfoBean loadInfo;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private ThingFirmware firmware;

        public C0667b(LoadInfoBean loadInfoBean, ThingFirmware thingFirmware) {
            this.loadInfo = loadInfoBean;
            this.firmware = thingFirmware;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ThingFirmware getFirmware() {
            return this.firmware;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final LoadInfoBean getLoadInfo() {
            return this.loadInfo;
        }

        public final void c(ThingFirmware thingFirmware) {
            this.firmware = thingFirmware;
        }

        public final void d(LoadInfoBean loadInfoBean) {
            this.loadInfo = loadInfoBean;
        }

        public /* synthetic */ C0667b(LoadInfoBean loadInfoBean, ThingFirmware thingFirmware, int i11, f fVar) {
            this((i11 & 1) != 0 ? null : loadInfoBean, (i11 & 2) != 0 ? null : thingFirmware);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(BaseALIoTDevice hub) {
        this(hub, null, null, 6, null);
        j.h(hub, "hub");
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getCameraHubInfo() {
        return this.cameraHubInfo;
    }

    public final int b(DeviceLoadInfo.LoadType loadType) {
        LoadInfoBean loadInfo;
        DeviceLoadInfo loadInfo2;
        Integer numE;
        j.h(loadType, "loadType");
        if (!this.hub.isCameraHub()) {
            C0667b c0667b = this.iotHubInfo;
            if (c0667b == null || (loadInfo = c0667b.getLoadInfo()) == null) {
                return 0;
            }
            return loadInfo.getCurLoadNum();
        }
        a aVar = this.cameraHubInfo;
        if (aVar == null || (loadInfo2 = aVar.getLoadInfo()) == null || (numE = com.tplink.iot.devices.camerahub.utils.a.f39635a.e(loadInfo2, loadType)) == null) {
            return 0;
        }
        return numE.intValue();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final BaseALIoTDevice getHub() {
        return this.hub;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final C0667b getIotHubInfo() {
        return this.iotHubInfo;
    }

    public final String e(DeviceLoadInfo.LoadType loadType) {
        LoadInfoBean loadInfo;
        DeviceLoadInfo loadInfo2;
        j.h(loadType, "loadType");
        if (this.hub.isCameraHub()) {
            a aVar = this.cameraHubInfo;
            if (aVar == null || (loadInfo2 = aVar.getLoadInfo()) == null) {
                return null;
            }
            return com.tplink.iot.devices.camerahub.utils.a.f39635a.f(loadInfo2, loadType);
        }
        C0667b c0667b = this.iotHubInfo;
        if (c0667b == null || (loadInfo = c0667b.getLoadInfo()) == null) {
            return null;
        }
        return loadInfo.getLoadLevel();
    }

    public final boolean f() {
        ThingFirmware firmware;
        LatestFirmwareInfo firmware2;
        if (this.hub.isCameraHub()) {
            a aVar = this.cameraHubInfo;
            if (aVar == null || (firmware2 = aVar.getFirmware()) == null) {
                return false;
            }
            return firmware2.needToUpgrade();
        }
        C0667b c0667b = this.iotHubInfo;
        if (c0667b == null || (firmware = c0667b.getFirmware()) == null) {
            return false;
        }
        return firmware.isNeedToUpgrade();
    }

    public final void g(ThingFirmware thingFirmware) {
        C0667b c0667b = this.iotHubInfo;
        if (c0667b == null) {
            c0667b = new C0667b(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
        this.iotHubInfo = c0667b;
        c0667b.c(thingFirmware);
    }

    public final void h(LatestFirmwareInfo latestFirmwareInfo) {
        a aVar = this.cameraHubInfo;
        if (aVar == null) {
            aVar = new a(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
        this.cameraHubInfo = aVar;
        aVar.c(latestFirmwareInfo);
    }

    public final void i(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "<set-?>");
        this.hub = baseALIoTDevice;
    }

    public final void j(DeviceLoadInfo deviceLoadInfo) {
        a aVar = this.cameraHubInfo;
        if (aVar == null) {
            aVar = new a(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
        this.cameraHubInfo = aVar;
        aVar.d(deviceLoadInfo);
    }

    public final void k(LoadInfoBean loadInfoBean) {
        C0667b c0667b = this.iotHubInfo;
        if (c0667b == null) {
            c0667b = new C0667b(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
        this.iotHubInfo = c0667b;
        c0667b.d(loadInfoBean);
    }

    public b(BaseALIoTDevice hub, C0667b c0667b, a aVar) {
        j.h(hub, "hub");
        this.hub = hub;
        this.iotHubInfo = c0667b;
        this.cameraHubInfo = aVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ b(BaseALIoTDevice baseALIoTDevice, C0667b c0667b, a aVar, int i11, f fVar) {
        int i12 = 3;
        this(baseALIoTDevice, (i11 & 2) != 0 ? new C0667b(null, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0) : c0667b, (i11 & 4) != 0 ? new a(0 == true ? 1 : 0, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0) : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(BaseALIoTDevice hub, LoadInfoBean loadInfoBean, ThingFirmware thingFirmware) {
        this(hub, new C0667b(loadInfoBean, thingFirmware), null, 4, null);
        j.h(hub, "hub");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(BaseALIoTDevice hub, DeviceLoadInfo deviceLoadInfo, LatestFirmwareInfo latestFirmwareInfo) {
        this(hub, null, new a(deviceLoadInfo, latestFirmwareInfo), 2, null);
        j.h(hub, "hub");
    }
}
