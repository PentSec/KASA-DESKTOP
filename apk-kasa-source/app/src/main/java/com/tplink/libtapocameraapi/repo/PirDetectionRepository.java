package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.PirDetCapability;
import com.tplink.libtapocameranetwork.model.PirDetectionConfig;
import io.netty.handler.ssl.ApplicationProtocolNames;
import kotlin.Metadata;

/* JADX INFO: compiled from: PirDetectionRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/PirDetectionRepository;", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "Lze0/q;", "Lcom/tplink/libtapocameranetwork/model/PirDetCapability;", "a2", "Lcom/tplink/libtapocameranetwork/model/PirDetectionConfig;", "d2", "pirDetectionConfig", "Lze0/a;", "i2", "g2", "", "g", "Ljava/lang/String;", "TAG", "h", "Lcom/tplink/libtapocameranetwork/model/PirDetectionConfig;", "Z1", "()Lcom/tplink/libtapocameranetwork/model/PirDetectionConfig;", ApplicationProtocolNames.HTTP_2, "(Lcom/tplink/libtapocameranetwork/model/PirDetectionConfig;)V", "mPirDetectionConfigCache", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "tpCameraDeviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PirDetectionRepository extends CameraSettingRepository {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private PirDetectionConfig mPirDetectionConfigCache;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PirDetectionRepository(TPCameraDeviceContext tpCameraDeviceContext) {
        super(tpCameraDeviceContext);
        kotlin.jvm.internal.j.h(tpCameraDeviceContext, "tpCameraDeviceContext");
        this.TAG = "PirDetectionRepository";
        this.mPirDetectionConfigCache = new PirDetectionConfig(null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j2(PirDetectionRepository this$0, PirDetectionConfig pirDetectionConfig, Object obj) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(pirDetectionConfig, "$pirDetectionConfig");
        this$0.mPirDetectionConfigCache = pirDetectionConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: Z1, reason: from getter */
    public final PirDetectionConfig getMPirDetectionConfigCache() {
        return this.mPirDetectionConfigCache;
    }

    public final ze0.q<PirDetCapability> a2() {
        ze0.q qVarO0 = t().Q3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirDetectionRepository$getPirDetectionCapability$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                String str = this.this$0.TAG;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getPirDetectionCapability error:");
                th2.printStackTrace();
                sb2.append(pf0.j.f86523a);
                qb0.a.f(str, sb2.toString());
            }
        };
        ze0.q qVarE = qVarO0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.zc
            @Override // df0.g
            public final void accept(Object obj) {
                PirDetectionRepository.b2(lVar, obj);
            }
        });
        final PirDetectionRepository$getPirDetectionCapability$2 pirDetectionRepository$getPirDetectionCapability$2 = new yf0.l<PirDetCapability, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirDetectionRepository$getPirDetectionCapability$2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PirDetCapability pirDetCapability) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(PirDetCapability pirDetCapability) {
                invoke2(pirDetCapability);
                return pf0.j.f86523a;
            }
        };
        ze0.q<PirDetCapability> qVarG = qVarE.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ad
            @Override // df0.g
            public final void accept(Object obj) {
                PirDetectionRepository.c2(pirDetectionRepository$getPirDetectionCapability$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getPirDetectionCapab…{\n                }\n    }");
        return qVarG;
    }

    public final ze0.q<PirDetectionConfig> d2() {
        ze0.q qVarO0 = t().R3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirDetectionRepository$getPirDetectionConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                String str = this.this$0.TAG;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getPirDetectionConfig error:");
                th2.printStackTrace();
                sb2.append(pf0.j.f86523a);
                qb0.a.f(str, sb2.toString());
            }
        };
        ze0.q qVarE = qVarO0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.bd
            @Override // df0.g
            public final void accept(Object obj) {
                PirDetectionRepository.e2(lVar, obj);
            }
        });
        final yf0.l<PirDetectionConfig, pf0.j> lVar2 = new yf0.l<PirDetectionConfig, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirDetectionRepository$getPirDetectionConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(PirDetectionConfig pirDetectionConfig) {
                invoke2(pirDetectionConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PirDetectionConfig it) {
                PirDetectionRepository pirDetectionRepository = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                pirDetectionRepository.h2(it);
            }
        };
        ze0.q<PirDetectionConfig> qVarG = qVarE.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.cd
            @Override // df0.g
            public final void accept(Object obj) {
                PirDetectionRepository.f2(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getPirDetectionConfi…t\n                }\n    }");
        return qVarG;
    }

    public final PirDetectionConfig g2() {
        return this.mPirDetectionConfigCache;
    }

    public final void h2(PirDetectionConfig pirDetectionConfig) {
        kotlin.jvm.internal.j.h(pirDetectionConfig, "<set-?>");
        this.mPirDetectionConfigCache = pirDetectionConfig;
    }

    public final ze0.a i2(final PirDetectionConfig pirDetectionConfig) {
        kotlin.jvm.internal.j.h(pirDetectionConfig, "pirDetectionConfig");
        ze0.q qVarG = t().I8(pirDetectionConfig).k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.dd
            @Override // df0.g
            public final void accept(Object obj) {
                PirDetectionRepository.j2(this.f66333a, pirDetectionConfig, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirDetectionRepository$setPirDetectionConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                String str = this.this$0.TAG;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("setPirDetectionConfig error:");
                th2.printStackTrace();
                sb2.append(pf0.j.f86523a);
                qb0.a.f(str, sb2.toString());
            }
        };
        ze0.a aVarB0 = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ed
            @Override // df0.g
            public final void accept(Object obj) {
                PirDetectionRepository.k2(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setPirDetectionConfi…  .ignoreElements()\n    }");
        return aVarB0;
    }
}
