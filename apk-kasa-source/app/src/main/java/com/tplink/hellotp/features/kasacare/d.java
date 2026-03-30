package com.tplink.hellotp.features.kasacare;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: KasaCareInformationDownloader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001\u000eB?\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001a\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\u0006\u0010$\u001a\u00020!¢\u0006\u0004\b%\u0010&J\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\u000b\u001a\u00020\u0006J\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/tplink/hellotp/features/kasacare/d;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/kasacare/e;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "e", "Lkotlinx/coroutines/j0;", "scope", "b", "d", "c", "Lcom/tplink/hellotp/features/kasacare/h;", "a", "Lcom/tplink/hellotp/features/kasacare/h;", "kasaCareRepositoryV2", "Lcom/tplink/hellotp/data/kasacare/d;", "Lcom/tplink/hellotp/data/kasacare/d;", "kasaCareRepositoryV3", "Lcom/tplink/hellotp/data/kasacare/KasaCareSubscriptionVersionInteractor;", "Lcom/tplink/hellotp/data/kasacare/KasaCareSubscriptionVersionInteractor;", "kasacareVersionInteractor", "Lcom/tplink/hellotp/features/kasacare/c;", "Lcom/tplink/hellotp/features/kasacare/c;", "kasaCareInfoPersistence", "Lcom/tplink/hellotp/features/kasacare/f;", "Lcom/tplink/hellotp/features/kasacare/f;", "kasaCarePlanInfoDownloaderV2", "Lcom/tplink/hellotp/data/kasacare/b;", "f", "Lcom/tplink/hellotp/data/kasacare/b;", "kasaCareFreeStorageInfoRepository", "Lcom/tplink/hellotp/domain/kasacare/b;", "g", "Lcom/tplink/hellotp/domain/kasacare/b;", "freeOfferingLimitEnforcementInteractor", "<init>", "(Lcom/tplink/hellotp/features/kasacare/h;Lcom/tplink/hellotp/data/kasacare/d;Lcom/tplink/hellotp/data/kasacare/KasaCareSubscriptionVersionInteractor;Lcom/tplink/hellotp/features/kasacare/c;Lcom/tplink/hellotp/features/kasacare/f;Lcom/tplink/hellotp/data/kasacare/b;Lcom/tplink/hellotp/domain/kasacare/b;)V", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f17819h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    private static final String f17820i = "javaClass";

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h kasaCareRepositoryV2;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.d kasaCareRepositoryV3;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final KasaCareSubscriptionVersionInteractor kasacareVersionInteractor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.kasacare.c kasaCareInfoPersistence;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f kasaCarePlanInfoDownloaderV2;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.b kasaCareFreeStorageInfoRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.kasacare.b freeOfferingLimitEnforcementInteractor;

    /* JADX INFO: compiled from: KasaCareInformationDownloader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/d$a;", "", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: KasaCareInformationDownloader.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/kasacare/d$b", "Ldo/c;", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "result", "Lpf0/j;", "b", "", "t", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements p000do.c<KasaCarePlan> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceContext f17829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f17830c;

        b(DeviceContext deviceContext, e eVar) {
            this.f17829b = deviceContext;
            this.f17830c = eVar;
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            d.this.e(this.f17829b, this.f17830c);
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(KasaCarePlan kasaCarePlan) {
            d.this.e(this.f17829b, this.f17830c);
        }
    }

    /* JADX INFO: compiled from: KasaCareInformationDownloader.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/kasacare/d$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "p0", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f17831c;

        c(e eVar) {
            this.f17831c = eVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            e eVar = this.f17831c;
            if (eVar != null) {
                eVar.a();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            e eVar = this.f17831c;
            if (eVar != null) {
                eVar.a();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            e eVar = this.f17831c;
            if (eVar != null) {
                eVar.a();
            }
        }
    }

    public d(h kasaCareRepositoryV2, com.tplink.hellotp.data.kasacare.d kasaCareRepositoryV3, KasaCareSubscriptionVersionInteractor kasacareVersionInteractor, com.tplink.hellotp.features.kasacare.c kasaCareInfoPersistence, f kasaCarePlanInfoDownloaderV2, com.tplink.hellotp.data.kasacare.b kasaCareFreeStorageInfoRepository, com.tplink.hellotp.domain.kasacare.b freeOfferingLimitEnforcementInteractor) {
        j.h(kasaCareRepositoryV2, "kasaCareRepositoryV2");
        j.h(kasaCareRepositoryV3, "kasaCareRepositoryV3");
        j.h(kasacareVersionInteractor, "kasacareVersionInteractor");
        j.h(kasaCareInfoPersistence, "kasaCareInfoPersistence");
        j.h(kasaCarePlanInfoDownloaderV2, "kasaCarePlanInfoDownloaderV2");
        j.h(kasaCareFreeStorageInfoRepository, "kasaCareFreeStorageInfoRepository");
        j.h(freeOfferingLimitEnforcementInteractor, "freeOfferingLimitEnforcementInteractor");
        this.kasaCareRepositoryV2 = kasaCareRepositoryV2;
        this.kasaCareRepositoryV3 = kasaCareRepositoryV3;
        this.kasacareVersionInteractor = kasacareVersionInteractor;
        this.kasaCareInfoPersistence = kasaCareInfoPersistence;
        this.kasaCarePlanInfoDownloaderV2 = kasaCarePlanInfoDownloaderV2;
        this.kasaCareFreeStorageInfoRepository = kasaCareFreeStorageInfoRepository;
        this.freeOfferingLimitEnforcementInteractor = freeOfferingLimitEnforcementInteractor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(DeviceContext deviceContext, e eVar) {
        this.kasaCareRepositoryV2.h(deviceContext, new c(eVar));
    }

    public final void b(j0 scope) {
        j.h(scope, "scope");
        this.kasaCareRepositoryV3.c(scope);
        this.kasacareVersionInteractor.c(scope);
        this.kasaCareFreeStorageInfoRepository.c(scope);
        this.freeOfferingLimitEnforcementInteractor.c(scope);
    }

    public final void c(DeviceContext deviceContext, e eVar) {
        j.h(deviceContext, "deviceContext");
        this.kasaCareRepositoryV3.x(CachePolicy.Type.NETWORK_ONLY).c(new b(deviceContext, eVar));
    }

    public final void d() {
        try {
            this.kasaCareRepositoryV2.u();
            this.kasacareVersionInteractor.S0();
            com.tplink.hellotp.data.kasacare.d dVar = this.kasaCareRepositoryV3;
            CachePolicy.Type type = CachePolicy.Type.NETWORK_ONLY;
            dVar.x(type);
            this.kasaCareRepositoryV3.v();
            this.kasaCarePlanInfoDownloaderV2.j();
            this.kasaCareFreeStorageInfoRepository.h0(type);
            this.freeOfferingLimitEnforcementInteractor.b0();
        } catch (Exception e11) {
            r.b(f17820i, r.d(e11));
        }
    }
}
