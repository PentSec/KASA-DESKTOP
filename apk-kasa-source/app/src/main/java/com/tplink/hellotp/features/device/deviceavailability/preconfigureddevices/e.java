package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e;", "", "<init>", "()V", "a", "b", "c", "d", "e", "f", "g", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$a;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$b;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$c;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$d;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$e;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$f;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$g;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class e {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.e$a, reason: from toString */
    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$a;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplinkra/iot/devices/DeviceContext;", "a", "Lcom/tplinkra/iot/devices/DeviceContext;", "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class AuthenticateDeviceState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final DeviceContext deviceContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AuthenticateDeviceState(DeviceContext deviceContext) {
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
            return (other instanceof AuthenticateDeviceState) && j.c(this.deviceContext, ((AuthenticateDeviceState) other).deviceContext);
        }

        public int hashCode() {
            return this.deviceContext.hashCode();
        }

        public String toString() {
            return "AuthenticateDeviceState(deviceContext=" + this.deviceContext + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.e$b, reason: from toString */
    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\f\u0010\u000fR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$b;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "tpDevices", "b", "ffsDevices", "gssDevices", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class DataState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<DeviceContext> tpDevices;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<DeviceContext> ffsDevices;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<DeviceContext> gssDevices;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public DataState(List<? extends DeviceContext> tpDevices, List<? extends DeviceContext> ffsDevices, List<? extends DeviceContext> gssDevices) {
            super(null);
            j.h(tpDevices, "tpDevices");
            j.h(ffsDevices, "ffsDevices");
            j.h(gssDevices, "gssDevices");
            this.tpDevices = tpDevices;
            this.ffsDevices = ffsDevices;
            this.gssDevices = gssDevices;
        }

        public final List<DeviceContext> a() {
            return this.ffsDevices;
        }

        public final List<DeviceContext> b() {
            return this.gssDevices;
        }

        public final List<DeviceContext> c() {
            return this.tpDevices;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataState)) {
                return false;
            }
            DataState dataState = (DataState) other;
            return j.c(this.tpDevices, dataState.tpDevices) && j.c(this.ffsDevices, dataState.ffsDevices) && j.c(this.gssDevices, dataState.gssDevices);
        }

        public int hashCode() {
            return (((this.tpDevices.hashCode() * 31) + this.ffsDevices.hashCode()) * 31) + this.gssDevices.hashCode();
        }

        public String toString() {
            return "DataState(tpDevices=" + this.tpDevices + ", ffsDevices=" + this.ffsDevices + ", gssDevices=" + this.gssDevices + ')';
        }
    }

    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$c;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f14826a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.e$d, reason: from toString */
    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$d;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "show", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class LoadingState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean show;

        public LoadingState(boolean z11) {
            super(null);
            this.show = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getShow() {
            return this.show;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadingState) && this.show == ((LoadingState) other).show;
        }

        public int hashCode() {
            boolean z11 = this.show;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        public String toString() {
            return "LoadingState(show=" + this.show + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.e$e, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$e;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplinkra/iot/devices/DeviceContext;", "a", "Lcom/tplinkra/iot/devices/DeviceContext;", "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class PreconfigureGSSDevice extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final DeviceContext deviceContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PreconfigureGSSDevice(DeviceContext deviceContext) {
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
            return (other instanceof PreconfigureGSSDevice) && j.c(this.deviceContext, ((PreconfigureGSSDevice) other).deviceContext);
        }

        public int hashCode() {
            return this.deviceContext.hashCode();
        }

        public String toString() {
            return "PreconfigureGSSDevice(deviceContext=" + this.deviceContext + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.e$f, reason: from toString */
    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$f;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplinkra/iot/devices/DeviceContext;", "a", "Lcom/tplinkra/iot/devices/DeviceContext;", "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class PromptPSECertificationForJPState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final DeviceContext deviceContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PromptPSECertificationForJPState(DeviceContext deviceContext) {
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
            return (other instanceof PromptPSECertificationForJPState) && j.c(this.deviceContext, ((PromptPSECertificationForJPState) other).deviceContext);
        }

        public int hashCode() {
            return this.deviceContext.hashCode();
        }

        public String toString() {
            return "PromptPSECertificationForJPState(deviceContext=" + this.deviceContext + ')';
        }
    }

    /* JADX INFO: compiled from: PreconfiguredDevicesContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e$g;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/e;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f14830a = new g();

        private g() {
            super(null);
        }
    }

    public /* synthetic */ e(kotlin.jvm.internal.f fVar) {
        this();
    }

    private e() {
    }
}
