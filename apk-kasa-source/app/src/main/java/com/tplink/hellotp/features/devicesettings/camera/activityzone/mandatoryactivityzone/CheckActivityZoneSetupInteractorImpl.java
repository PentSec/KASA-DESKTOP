package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: CheckActivityZoneSetupInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001$B\u001f\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0019\u0012\u0006\u0010 \u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/CheckActivityZoneSetupInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "T0", "", "presetIndex", "", "Lcom/tplinkra/iot/devices/camera/impl/DetectArea;", "Q0", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/Integer;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "S0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "n", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "getCameraPresetsInteractor", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/f;", "o", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/f;", "mandatoryActivityZoneSetupPersistence", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/domain/device/camera/preset/a;Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/f;)V", "p", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CheckActivityZoneSetupInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f15992q = CheckActivityZoneSetupInteractorImpl.class.getSimpleName();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f mandatoryActivityZoneSetupPersistence;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckActivityZoneSetupInteractorImpl(zd0.a appConfig, com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor, f mandatoryActivityZoneSetupPersistence) {
        super(null, 1, 0 == true ? 1 : 0);
        j.h(appConfig, "appConfig");
        j.h(getCameraPresetsInteractor, "getCameraPresetsInteractor");
        j.h(mandatoryActivityZoneSetupPersistence, "mandatoryActivityZoneSetupPersistence");
        this.appConfig = appConfig;
        this.getCameraPresetsInteractor = getCameraPresetsInteractor;
        this.mandatoryActivityZoneSetupPersistence = mandatoryActivityZoneSetupPersistence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Q0(com.tplinkra.iot.devices.DeviceContext r8, java.lang.Integer r9, kotlin.coroutines.c<? super java.util.List<? extends com.tplinkra.iot.devices.camera.impl.DetectArea>> r10) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.CheckActivityZoneSetupInteractorImpl$getActivityZones$1
            if (r0 == 0) goto L13
            r0 = r10
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.CheckActivityZoneSetupInteractorImpl$getActivityZones$1 r0 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.CheckActivityZoneSetupInteractorImpl$getActivityZones$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.CheckActivityZoneSetupInteractorImpl$getActivityZones$1 r0 = new com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.CheckActivityZoneSetupInteractorImpl$getActivityZones$1
            r0.<init>(r7, r10)
        L18:
            r4 = r0
            java.lang.Object r10 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            pf0.g.b(r10)
            goto L6b
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            pf0.g.b(r10)
            zd0.a r10 = r7.appConfig
            com.tplinkra.iot.IOTContext r8 = td0.c.i(r10, r8)
            com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaRequest r10 = new com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaRequest
            r10.<init>()
            if (r9 == 0) goto L48
            r9.intValue()
            r10.setViewPointIndex(r9)
        L48:
            com.tplinkra.iot.IOTRequest$RequestBuilder r9 = com.tplinkra.iot.IOTRequest.builder()
            com.tplinkra.iot.IOTRequest$RequestBuilder r8 = r9.iotContext(r8)
            com.tplinkra.iot.IOTRequest$RequestBuilder r8 = r8.request(r10)
            com.tplinkra.iot.IOTRequest r8 = r8.build()
            java.lang.String r9 = "iotRequest"
            kotlin.jvm.internal.j.g(r8, r9)
            r3 = 0
            r5 = 2
            r6 = 0
            r4.label = r2
            r1 = r7
            r2 = r8
            java.lang.Object r10 = com.tplink.hellotp.domain.device.common.c.a.a(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto L6b
            return r0
        L6b:
            com.tplinkra.iot.IOTResponse r10 = (com.tplinkra.iot.IOTResponse) r10
            java.lang.Class<com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse> r8 = com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse.class
            boolean r8 = td0.c.c(r10, r8)
            if (r8 == 0) goto L85
            java.lang.Object r8 = r10.getData()
            com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse r8 = (com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse) r8
            java.util.List r8 = r8.getDetectAreaList()
            java.lang.String r9 = "response.detectAreaList"
            kotlin.jvm.internal.j.g(r8, r9)
            return r8
        L85:
            java.util.List r8 = kotlin.collections.p.i()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.CheckActivityZoneSetupInteractorImpl.Q0(com.tplinkra.iot.devices.DeviceContext, java.lang.Integer, kotlin.coroutines.c):java.lang.Object");
    }

    static /* synthetic */ Object R0(CheckActivityZoneSetupInteractorImpl checkActivityZoneSetupInteractorImpl, DeviceContext deviceContext, Integer num, kotlin.coroutines.c cVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            num = null;
        }
        return checkActivityZoneSetupInteractorImpl.Q0(deviceContext, num, cVar);
    }

    private final boolean T0(DeviceContext deviceContext) {
        return td0.b.m(deviceContext, "traits.devices.PatrolMode");
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a
    public p000do.b<Boolean> A(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        return io.b.b(M0(), null, null, new CheckActivityZoneSetupInteractorImpl$isActivityZoneSetupNeededCompat$1(this, deviceContext, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c4 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:13:0x0030, B:60:0x00fe, B:62:0x0106, B:64:0x010b, B:20:0x004c, B:50:0x00dd, B:45:0x00be, B:47:0x00c4, B:54:0x00ea, B:52:0x00e5, B:23:0x0059, B:36:0x0097, B:38:0x00a4, B:40:0x00aa, B:42:0x00b0, B:44:0x00b5, B:26:0x0060, B:28:0x006f, B:30:0x0081, B:32:0x0087, B:57:0x00f0), top: B:68:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:13:0x0030, B:60:0x00fe, B:62:0x0106, B:64:0x010b, B:20:0x004c, B:50:0x00dd, B:45:0x00be, B:47:0x00c4, B:54:0x00ea, B:52:0x00e5, B:23:0x0059, B:36:0x0097, B:38:0x00a4, B:40:0x00aa, B:42:0x00b0, B:44:0x00b5, B:26:0x0060, B:28:0x006f, B:30:0x0081, B:32:0x0087, B:57:0x00f0), top: B:68:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ea A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:13:0x0030, B:60:0x00fe, B:62:0x0106, B:64:0x010b, B:20:0x004c, B:50:0x00dd, B:45:0x00be, B:47:0x00c4, B:54:0x00ea, B:52:0x00e5, B:23:0x0059, B:36:0x0097, B:38:0x00a4, B:40:0x00aa, B:42:0x00b0, B:44:0x00b5, B:26:0x0060, B:28:0x006f, B:30:0x0081, B:32:0x0087, B:57:0x00f0), top: B:68:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0106 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:13:0x0030, B:60:0x00fe, B:62:0x0106, B:64:0x010b, B:20:0x004c, B:50:0x00dd, B:45:0x00be, B:47:0x00c4, B:54:0x00ea, B:52:0x00e5, B:23:0x0059, B:36:0x0097, B:38:0x00a4, B:40:0x00aa, B:42:0x00b0, B:44:0x00b5, B:26:0x0060, B:28:0x006f, B:30:0x0081, B:32:0x0087, B:57:0x00f0), top: B:68:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010b A[Catch: Exception -> 0x0035, TRY_LEAVE, TryCatch #0 {Exception -> 0x0035, blocks: (B:13:0x0030, B:60:0x00fe, B:62:0x0106, B:64:0x010b, B:20:0x004c, B:50:0x00dd, B:45:0x00be, B:47:0x00c4, B:54:0x00ea, B:52:0x00e5, B:23:0x0059, B:36:0x0097, B:38:0x00a4, B:40:0x00aa, B:42:0x00b0, B:44:0x00b5, B:26:0x0060, B:28:0x006f, B:30:0x0081, B:32:0x0087, B:57:0x00f0), top: B:68:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00da -> B:50:0x00dd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object S0(com.tplinkra.iot.devices.DeviceContext r12, kotlin.coroutines.c<? super java.lang.Boolean> r13) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.CheckActivityZoneSetupInteractorImpl.S0(com.tplinkra.iot.devices.DeviceContext, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.domain.device.common.a, v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.getCameraPresetsInteractor.c(scope);
    }
}
