package com.tplink.hellotp.domain.device.psecertification;

import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplinkra.iot.devices.DeviceContext;
import ko.b;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: ProcessPSECertificationResponseInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0001\u0019B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\nJ(\u0010\r\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00050\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/tplink/hellotp/domain/device/psecertification/ProcessPSECertificationResponseInteractorImpl;", "Lv8/a;", "Lcom/tplink/hellotp/domain/device/psecertification/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lko/b;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "R", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "r0", "Ldo/b;", "U", "Lj8/a;", "l", "Lj8/a;", "persistence", "Lcom/tplink/hellotp/features/device/devicedeleter/d;", "m", "Lcom/tplink/hellotp/features/device/devicedeleter/d;", "deviceDeleter", "<init>", "(Lj8/a;Lcom/tplink/hellotp/features/device/devicedeleter/d;)V", "n", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ProcessPSECertificationResponseInteractorImpl extends v8.a implements a {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f11343o = a.class.getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final j8.a persistence;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final d deviceDeleter;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.device.psecertification.ProcessPSECertificationResponseInteractorImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProcessPSECertificationResponseInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/device/psecertification/ProcessPSECertificationResponseInteractorImpl$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return ProcessPSECertificationResponseInteractorImpl.f11343o;
        }

        private Companion() {
        }
    }

    public ProcessPSECertificationResponseInteractorImpl(j8.a persistence, d deviceDeleter) {
        j.h(persistence, "persistence");
        j.h(deviceDeleter, "deviceDeleter");
        this.persistence = persistence;
        this.deviceDeleter = deviceDeleter;
    }

    @Override // com.tplink.hellotp.domain.device.psecertification.a
    public Object R(DeviceContext deviceContext, c<? super b<Boolean, Exception>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new ProcessPSECertificationResponseInteractorImpl$processAccept$2(deviceContext, this, null), cVar);
    }

    @Override // com.tplink.hellotp.domain.device.psecertification.a
    public p000do.b<b<Boolean, Exception>> U(DeviceContext deviceContext) {
        return io.b.b(M0(), null, null, new ProcessPSECertificationResponseInteractorImpl$processAcceptCompat$1(this, deviceContext, null), 3, null);
    }

    @Override // com.tplink.hellotp.domain.device.psecertification.a
    public Object r0(DeviceContext deviceContext, c<? super b<Boolean, Exception>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new ProcessPSECertificationResponseInteractorImpl$processReject$2(deviceContext, this, null), cVar);
    }
}
