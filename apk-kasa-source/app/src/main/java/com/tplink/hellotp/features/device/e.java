package com.tplink.hellotp.features.device;

import cn.n;
import com.tplink.hellotp.util.r;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.j;
import pf0.h;

/* JADX INFO: compiled from: DeviceRateLimiter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\rB/\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/features/device/e;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "e", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "f", "b", "", "d", "", "a", "D", "numRequests", "c", "()D", "period", "remotePeriod", "errorPeriod", "Lcn/n;", "Lcn/n;", "rateLimiter", "errorRateLimiter", "<init>", "(DDDD)V", "g", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final HashMap<String, Double> f15283h;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final double numRequests;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final double period;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final double remotePeriod;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final double errorPeriod;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final n rateLimiter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final n errorRateLimiter;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceRateLimiter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002R0\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/device/e$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "b", "Lcom/tplink/hellotp/features/device/e;", "a", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "DEVICE_RATE_LIMIT_PERIOD_MAP", "Ljava/util/HashMap;", "ERROR_RATE_LIMIT_PERIOD", "D", "RATE_LIMIT_NUM_REQUESTS", "RATE_LIMIT_PERIOD", "RATE_LIMIT_REMOTE_PERIOD", "TAPO_DIMMER_RATE_LIMIT_PERIOD", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final double b(DeviceContext deviceContext) {
            Double d11;
            if (!e.f15283h.containsKey(deviceContext.getModel()) || (d11 = (Double) e.f15283h.get(deviceContext.getModel())) == null) {
                return 30.0d;
            }
            return d11.doubleValue();
        }

        public final e a(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            return new e(0.0d, b(deviceContext), 0.0d, 0.0d, 13, null);
        }

        private Companion() {
        }
    }

    static {
        Double dValueOf = Double.valueOf(100.0d);
        f15283h = i0.g(h.a(DeviceRegistry.Light.KL430, dValueOf), h.a(DeviceRegistry.Light.KL400L5, dValueOf), h.a(DeviceRegistry.Light.KL400L10, dValueOf), h.a(DeviceRegistry.Light.KL420L5, dValueOf));
    }

    public e() {
        this(0.0d, 0.0d, 0.0d, 0.0d, 15, null);
    }

    public final void b() {
        this.errorRateLimiter.a();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final double getPeriod() {
        return this.period;
    }

    public final boolean d() {
        boolean z11 = this.rateLimiter.c() || !this.errorRateLimiter.b();
        r.f(e.class.getSimpleName(), "isRateLimited: " + z11);
        return z11;
    }

    public final void e(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        if (org.apache.commons.lang.b.d(deviceContext.isLocal())) {
            this.rateLimiter.e(this.period);
        } else {
            this.rateLimiter.e(this.remotePeriod);
        }
    }

    public final void f(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "baseALIoTDevice");
        if (baseALIoTDevice.isTapoRemodelKasaSwitch()) {
            this.rateLimiter.e(500.0d);
        }
    }

    public e(double d11, double d12, double d13, double d14) {
        this.numRequests = d11;
        this.period = d12;
        this.remotePeriod = d13;
        this.errorPeriod = d14;
        this.rateLimiter = new n(d11, d12);
        this.errorRateLimiter = new n(d11, d14);
    }

    public /* synthetic */ e(double d11, double d12, double d13, double d14, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? 1.0d : d11, (i11 & 2) != 0 ? 30.0d : d12, (i11 & 4) != 0 ? 1000.0d : d13, (i11 & 8) != 0 ? 3000.0d : d14);
    }
}
