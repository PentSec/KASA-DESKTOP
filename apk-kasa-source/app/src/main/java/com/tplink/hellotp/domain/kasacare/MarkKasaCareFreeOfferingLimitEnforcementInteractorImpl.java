package com.tplink.hellotp.domain.kasacare;

import com.tplink.hellotp.data.appsetting.KasaCareFreeOfferingPopup;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.util.IOTUtils;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: MarkKasaCareFreeOfferingLimitEnforcementInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001!B'\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0013\u0010\f\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0007J\b\u0010\r\u001a\u00020\nH\u0016R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"Lcom/tplink/hellotp/domain/kasacare/MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl;", "Lv8/a;", "Lcom/tplink/hellotp/domain/kasacare/b;", "", "T0", "()Ljava/lang/Boolean;", "U0", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "V0", "b0", "Lcom/tplink/hellotp/data/kasacare/a;", "l", "Lcom/tplink/hellotp/data/kasacare/a;", "kasaCareFreeOfferingPopupSettingRepository", "Lcom/tplink/hellotp/data/kasacare/b;", "m", "Lcom/tplink/hellotp/data/kasacare/b;", "kasaCareFreeStorageInfoRepository", "Lcom/tplink/hellotp/domain/kasacare/a;", "n", "Lcom/tplink/hellotp/domain/kasacare/a;", "kasaCareCameraFreeOfferingEligibilityInteractor", "Lcom/tplink/hellotp/model/AppManager;", "o", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "<init>", "(Lcom/tplink/hellotp/data/kasacare/a;Lcom/tplink/hellotp/data/kasacare/b;Lcom/tplink/hellotp/domain/kasacare/a;Lcom/tplink/hellotp/model/AppManager;)V", "p", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl extends v8.a implements b {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f11352q = MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl.class.getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.a kasaCareFreeOfferingPopupSettingRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.b kasaCareFreeStorageInfoRepository;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final a kasaCareCameraFreeOfferingEligibilityInteractor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.kasacare.MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MarkKasaCareFreeOfferingLimitEnforcementInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/kasacare/MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl.f11352q;
        }

        private Companion() {
        }
    }

    public MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl(com.tplink.hellotp.data.kasacare.a kasaCareFreeOfferingPopupSettingRepository, com.tplink.hellotp.data.kasacare.b kasaCareFreeStorageInfoRepository, a kasaCareCameraFreeOfferingEligibilityInteractor, AppManager appManager) {
        j.h(kasaCareFreeOfferingPopupSettingRepository, "kasaCareFreeOfferingPopupSettingRepository");
        j.h(kasaCareFreeStorageInfoRepository, "kasaCareFreeStorageInfoRepository");
        j.h(kasaCareCameraFreeOfferingEligibilityInteractor, "kasaCareCameraFreeOfferingEligibilityInteractor");
        j.h(appManager, "appManager");
        this.kasaCareFreeOfferingPopupSettingRepository = kasaCareFreeOfferingPopupSettingRepository;
        this.kasaCareFreeStorageInfoRepository = kasaCareFreeStorageInfoRepository;
        this.kasaCareCameraFreeOfferingEligibilityInteractor = kasaCareCameraFreeOfferingEligibilityInteractor;
        this.appManager = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean T0() throws ExecutionException, InterruptedException {
        IOTResponse<?> appSettingResponse = this.kasaCareFreeOfferingPopupSettingRepository.N0(CachePolicy.Type.NETWORK_ONLY).get();
        String str = f11352q;
        r.a(str, JsonUtils.p(appSettingResponse));
        if (!IOTUtils.Q(appSettingResponse)) {
            return null;
        }
        j.g(appSettingResponse, "appSettingResponse");
        KasaCareFreeOfferingPopup kasaCareFreeOfferingPopup = (KasaCareFreeOfferingPopup) com.tplink.hellotp.data.appsetting.b.b(appSettingResponse, KasaCareFreeOfferingPopup.class);
        r.a(str, JsonUtils.p(kasaCareFreeOfferingPopup));
        if (kasaCareFreeOfferingPopup != null) {
            return Boolean.valueOf(kasaCareFreeOfferingPopup.isShown());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object U0(kotlin.coroutines.c<? super java.lang.Boolean> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.tplink.hellotp.domain.kasacare.MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$isAnyCameraUnderFreeOffering$1
            if (r0 == 0) goto L13
            r0 = r6
            com.tplink.hellotp.domain.kasacare.MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$isAnyCameraUnderFreeOffering$1 r0 = (com.tplink.hellotp.domain.kasacare.MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$isAnyCameraUnderFreeOffering$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.kasacare.MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$isAnyCameraUnderFreeOffering$1 r0 = new com.tplink.hellotp.domain.kasacare.MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$isAnyCameraUnderFreeOffering$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            pf0.g.b(r6)
            goto L4a
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            pf0.g.b(r6)
            com.tplink.hellotp.model.AppManager r6 = r5.appManager
            java.util.List r6 = r6.getCameraDevices()
            com.tplink.hellotp.domain.kasacare.a r2 = r5.kasaCareCameraFreeOfferingEligibilityInteractor
            java.lang.String r4 = "kasaCareDevices"
            kotlin.jvm.internal.j.g(r6, r4)
            r0.label = r3
            java.lang.Object r6 = r2.J(r6, r0)
            if (r6 != r1) goto L4a
            return r1
        L4a:
            java.util.List r6 = (java.util.List) r6
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            r6 = r6 ^ r3
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.a.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.kasacare.MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl.U0(kotlin.coroutines.c):java.lang.Object");
    }

    public Object V0(c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(v0.b(), new MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$markFreeOfferingLimitEnforcement$2(this, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    @Override // com.tplink.hellotp.domain.kasacare.b
    public void b0() {
        l.b(M0(), null, null, new MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$markFreeOfferingLimitEnforcementCompat$1(this, null), 3, null);
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.kasaCareFreeOfferingPopupSettingRepository.c(scope);
        this.kasaCareFreeStorageInfoRepository.c(scope);
        this.kasaCareCameraFreeOfferingEligibilityInteractor.c(scope);
    }
}
