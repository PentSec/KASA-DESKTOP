package com.tplink.hellotp.data.kasacare;

import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaCareSubscriptionVersionInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0005R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/KasaCareSubscriptionVersionInteractor;", "Lv8/a;", "Lcom/tplinkra/iot/IOTResponse;", "R0", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "S0", "Lzd0/a;", "l", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/features/kasacare/c;", "m", "Lcom/tplink/hellotp/features/kasacare/c;", "kasaCareInfoPersistence", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/features/kasacare/c;)V", "n", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareSubscriptionVersionInteractor extends v8.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.kasacare.c kasaCareInfoPersistence;

    public KasaCareSubscriptionVersionInteractor(zd0.a appConfig, com.tplink.hellotp.features.kasacare.c kasaCareInfoPersistence) {
        j.h(appConfig, "appConfig");
        j.h(kasaCareInfoPersistence, "kasaCareInfoPersistence");
        this.appConfig = appConfig;
        this.kasaCareInfoPersistence = kasaCareInfoPersistence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object R0(kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<?>> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$1
            if (r0 == 0) goto L13
            r0 = r6
            com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$1 r0 = (com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$1 r0 = new com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            pf0.g.b(r6)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            pf0.g.b(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.v0.b()
            com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$2 r2 = new com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor$invokeAndPersistRetrieveSubscriptionVersion$2
            r4 = 0
            r2.<init>(r5, r4)
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.j.g(r6, r2, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            java.lang.String r0 = "private suspend fun invo…Context iotResponse\n    }"
            kotlin.jvm.internal.j.g(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor.R0(kotlin.coroutines.c):java.lang.Object");
    }

    public final p000do.b<IOTResponse<?>> S0() {
        return io.b.b(M0(), null, null, new KasaCareSubscriptionVersionInteractor$pollAndPersistSubscriptionVersionCompat$1(this, null), 3, null);
    }
}
