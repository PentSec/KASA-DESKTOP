package com.tplink.hellotp.domain.kasacare;

import com.tplink.hellotp.data.kasacare.d;
import com.tplink.hellotp.features.kasacare.c;
import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasacare.model.legacy.DeviceKasaCareInfo;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: KasaCareCameraFreeOfferingEligibilityInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001$B\u001f\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0019\u0012\u0006\u0010 \u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J3\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00120\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Lcom/tplink/hellotp/domain/kasacare/KasaCareCameraFreeOfferingEligibilityInteractorImpl;", "Lv8/a;", "Lcom/tplink/hellotp/domain/kasacare/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/kasacare/model/KasaCareSubscriptionPlan;", "P0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Q0", "kasaCareSubscriptionPlan", "", "R0", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "", "devices", "Lkotlin/Pair;", "J", "(Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/hellotp/data/kasacare/d;", "l", "Lcom/tplink/hellotp/data/kasacare/d;", "kasaCareRepository", "Lcom/tplink/hellotp/features/kasacare/h;", "m", "Lcom/tplink/hellotp/features/kasacare/h;", "legacyKasaCareRepository", "Lcom/tplink/hellotp/features/kasacare/c;", "n", "Lcom/tplink/hellotp/features/kasacare/c;", "kasaCareInfoPersistence", "<init>", "(Lcom/tplink/hellotp/data/kasacare/d;Lcom/tplink/hellotp/features/kasacare/h;Lcom/tplink/hellotp/features/kasacare/c;)V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareCameraFreeOfferingEligibilityInteractorImpl extends v8.a implements a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f11347p = a.class.getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final d kasaCareRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final h legacyKasaCareRepository;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final c kasaCareInfoPersistence;

    public KasaCareCameraFreeOfferingEligibilityInteractorImpl(d kasaCareRepository, h legacyKasaCareRepository, c kasaCareInfoPersistence) {
        j.h(kasaCareRepository, "kasaCareRepository");
        j.h(legacyKasaCareRepository, "legacyKasaCareRepository");
        j.h(kasaCareInfoPersistence, "kasaCareInfoPersistence");
        this.kasaCareRepository = kasaCareRepository;
        this.legacyKasaCareRepository = legacyKasaCareRepository;
        this.kasaCareInfoPersistence = kasaCareInfoPersistence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P0(com.tplinkra.iot.devices.DeviceContext r5, kotlin.coroutines.c<? super com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl$getFreePlanInfoIfApplicable$1
            if (r0 == 0) goto L13
            r0 = r6
            com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl$getFreePlanInfoIfApplicable$1 r0 = (com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl$getFreePlanInfoIfApplicable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl$getFreePlanInfoIfApplicable$1 r0 = new com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl$getFreePlanInfoIfApplicable$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            com.tplinkra.iot.devices.DeviceContext r5 = (com.tplinkra.iot.devices.DeviceContext) r5
            java.lang.Object r0 = r0.L$0
            com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl r0 = (com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl) r0
            pf0.g.b(r6)
            goto L5d
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            pf0.g.b(r6)
            com.tplink.hellotp.features.kasacare.c r6 = r4.kasaCareInfoPersistence
            java.lang.String r6 = r6.i()
            java.lang.String r2 = "v3"
            boolean r6 = kotlin.jvm.internal.j.c(r2, r6)
            if (r6 == 0) goto L9b
            com.tplink.hellotp.data.kasacare.d r6 = r4.kasaCareRepository
            com.tplink.hellotp.util.cache.CachePolicy$Type r2 = com.tplink.hellotp.util.cache.CachePolicy.Type.CACHE_FIRST
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r6.q0(r2, r0)
            if (r6 != r1) goto L5c
            return r1
        L5c:
            r0 = r4
        L5d:
            com.tplink.hellotp.data.kasacare.model.KasaCarePlan r6 = (com.tplink.hellotp.data.kasacare.model.KasaCarePlan) r6
            r1 = 0
            if (r6 == 0) goto L73
            java.util.List r6 = r6.getIncludedDevices()
            if (r6 == 0) goto L73
            java.lang.String r2 = r5.getDeviceId()
            boolean r6 = r6.contains(r2)
            if (r6 != r3) goto L73
            goto L74
        L73:
            r3 = r1
        L74:
            if (r3 != 0) goto Lb5
            java.lang.String r6 = com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl.f11347p
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r5.getDeviceId()
            r1.append(r2)
            java.lang.String r2 = " is not contained in V3 plan"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.tplink.hellotp.util.r.a(r6, r1)
            com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan r5 = r0.Q0(r5)
            boolean r6 = r0.R0(r5)
            if (r6 == 0) goto Lb5
            return r5
        L9b:
            com.tplink.hellotp.features.kasacare.c r6 = r4.kasaCareInfoPersistence
            java.lang.String r6 = r6.i()
            java.lang.String r0 = "v2"
            boolean r6 = kotlin.jvm.internal.j.c(r0, r6)
            if (r6 == 0) goto Lb5
            com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan r5 = r4.Q0(r5)
            boolean r6 = r4.R0(r5)
            if (r6 == 0) goto Lb5
            return r5
        Lb5:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl.P0(com.tplinkra.iot.devices.DeviceContext, kotlin.coroutines.c):java.lang.Object");
    }

    private final KasaCareSubscriptionPlan Q0(DeviceContext deviceContext) {
        DeviceKasaCareInfo deviceKasaCareInfoF = this.legacyKasaCareRepository.f(deviceContext);
        r.a(f11347p, deviceContext.getDeviceId() + " free plan -> " + JsonUtils.p(deviceKasaCareInfoF));
        if (deviceKasaCareInfoF != null) {
            return this.legacyKasaCareRepository.l(deviceKasaCareInfoF.getKasaCareId());
        }
        return null;
    }

    private final boolean R0(KasaCareSubscriptionPlan kasaCareSubscriptionPlan) {
        if (kasaCareSubscriptionPlan != null) {
            return j.c(kasaCareSubscriptionPlan.getKasaCareKey(), "spot") || j.c(kasaCareSubscriptionPlan.getKasaCareKey(), "free");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0086 -> B:20:0x0089). Please report as a decompilation issue!!! */
    @Override // com.tplink.hellotp.domain.kasacare.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object J(java.util.List<? extends com.tplinkra.iot.devices.DeviceContext> r10, kotlin.coroutines.c<? super java.util.List<? extends kotlin.Pair<? extends com.tplinkra.iot.devices.DeviceContext, ? extends com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan>>> r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl$getDevicesOnFreePlan$1
            if (r0 == 0) goto L13
            r0 = r11
            com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl$getDevicesOnFreePlan$1 r0 = (com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl$getDevicesOnFreePlan$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl$getDevicesOnFreePlan$1 r0 = new com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl$getDevicesOnFreePlan$1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r10 = r0.L$3
            com.tplinkra.iot.devices.DeviceContext r10 = (com.tplinkra.iot.devices.DeviceContext) r10
            java.lang.Object r2 = r0.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$1
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r0.L$0
            com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl r5 = (com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl) r5
            pf0.g.b(r11)
            goto L89
        L39:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L41:
            pf0.g.b(r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
            r5 = r9
            r2 = r10
            r4 = r11
        L52:
            boolean r10 = r2.hasNext()
            if (r10 == 0) goto Lb4
            java.lang.Object r10 = r2.next()
            com.tplinkra.iot.devices.DeviceContext r10 = (com.tplinkra.iot.devices.DeviceContext) r10
            java.lang.String r11 = com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl.f11347p
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "checking for "
            r6.append(r7)
            java.lang.String r7 = r10.getDeviceId()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.tplink.hellotp.util.r.a(r11, r6)
            r0.L$0 = r5
            r0.L$1 = r4
            r0.L$2 = r2
            r0.L$3 = r10
            r0.label = r3
            java.lang.Object r11 = r5.P0(r10, r0)
            if (r11 != r1) goto L89
            return r1
        L89:
            com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan r11 = (com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan) r11
            java.lang.String r6 = com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl.f11347p
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "plan is "
            r7.append(r8)
            if (r11 == 0) goto L9e
            java.lang.String r8 = r11.getKasaCareKey()
            goto L9f
        L9e:
            r8 = 0
        L9f:
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.tplink.hellotp.util.r.a(r6, r7)
            if (r11 == 0) goto L52
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r10, r11)
            r4.add(r6)
            goto L52
        Lb4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl.J(java.util.List, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.kasaCareRepository.c(scope);
    }
}
