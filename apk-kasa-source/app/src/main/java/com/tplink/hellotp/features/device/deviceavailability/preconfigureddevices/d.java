package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d;", "Llo/b;", "<init>", "()V", "a", "b", "c", "d", "e", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d$a;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d$b;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d$c;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d$d;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d$e;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class d implements lo.b {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.d$a, reason: from toString */
    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d$a;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "deviceId", "<init>", "(Ljava/lang/String;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class AcceptPSECertificationForJP extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String deviceId;

        public AcceptPSECertificationForJP(String str) {
            super(null);
            this.deviceId = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDeviceId() {
            return this.deviceId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AcceptPSECertificationForJP) && j.c(this.deviceId, ((AcceptPSECertificationForJP) other).deviceId);
        }

        public int hashCode() {
            String str = this.deviceId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "AcceptPSECertificationForJP(deviceId=" + this.deviceId + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.d$b, reason: from toString */
    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d$b;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplinkra/iot/devices/DeviceContext;", "a", "Lcom/tplinkra/iot/devices/DeviceContext;", "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class AddPreconfiguredDevice extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final DeviceContext deviceContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddPreconfiguredDevice(DeviceContext deviceContext) {
            super(null);
            j.h(deviceContext, "deviceContext");
            this.deviceContext = deviceContext;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DeviceContext getDeviceContext() {
            return this.deviceContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddPreconfiguredDevice) && j.c(this.deviceContext, ((AddPreconfiguredDevice) other).deviceContext);
        }

        public int hashCode() {
            return this.deviceContext.hashCode();
        }

        public String toString() {
            return "AddPreconfiguredDevice(deviceContext=" + this.deviceContext + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.d$c, reason: from toString */
    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d$c;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplinkra/iot/devices/DeviceContext;", "a", "Lcom/tplinkra/iot/devices/DeviceContext;", "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class AddValidPreconfiguredDevice extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final DeviceContext deviceContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddValidPreconfiguredDevice(DeviceContext deviceContext) {
            super(null);
            j.h(deviceContext, "deviceContext");
            this.deviceContext = deviceContext;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DeviceContext getDeviceContext() {
            return this.deviceContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddValidPreconfiguredDevice) && j.c(this.deviceContext, ((AddValidPreconfiguredDevice) other).deviceContext);
        }

        public int hashCode() {
            return this.deviceContext.hashCode();
        }

        public String toString() {
            return "AddValidPreconfiguredDevice(deviceContext=" + this.deviceContext + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.d$d, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d$d;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "showFilteredDevices", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class InitData extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean showFilteredDevices;

        public InitData(boolean z11) {
            super(null);
            this.showFilteredDevices = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getShowFilteredDevices() {
            return this.showFilteredDevices;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InitData) && this.showFilteredDevices == ((InitData) other).showFilteredDevices;
        }

        public int hashCode() {
            boolean z11 = this.showFilteredDevices;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        public String toString() {
            return "InitData(showFilteredDevices=" + this.showFilteredDevices + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.d$e, reason: from toString */
    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d$e;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/d;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "deviceId", "<init>", "(Ljava/lang/String;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class RejectPSECertificationForJP extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String deviceId;

        public RejectPSECertificationForJP(String str) {
            super(null);
            this.deviceId = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDeviceId() {
            return this.deviceId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RejectPSECertificationForJP) && j.c(this.deviceId, ((RejectPSECertificationForJP) other).deviceId);
        }

        public int hashCode() {
            String str = this.deviceId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "RejectPSECertificationForJP(deviceId=" + this.deviceId + ')';
        }
    }

    public /* synthetic */ d(kotlin.jvm.internal.f fVar) {
        this();
    }

    private d() {
    }
}
