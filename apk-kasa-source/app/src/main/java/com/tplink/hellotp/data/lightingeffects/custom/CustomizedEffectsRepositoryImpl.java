package com.tplink.hellotp.data.lightingeffects.custom;

import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplink.hellotp.util.cache.CustomizedEffectDatabaseIOHandler;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.lightingeffects.android.LocalLightingEffects;
import com.tplinkra.lightingeffects.impl.CreateCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.DeleteCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.UpdateCustomizedEffectResponse;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import pf0.f;
import w8.e;
import yf0.l;

/* JADX INFO: compiled from: CustomizedEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001*B\u001f\u0012\u0006\u0010.\u001a\u00020+\u0012\u0006\u00102\u001a\u00020/\u0012\u0006\u00106\u001a\u000203¢\u0006\u0004\bB\u0010CJ?\u0010\u000b\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0014\u001a.\b\u0001\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u00060\u0012j\u0002`\u00130\u00110\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u00060\u0012j\u0002`\u00130\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0017\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\u0006\u0010\u0017\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001bJ!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00182\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0015J+\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010!\u001a\u00020 2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0096@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0017\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b&\u0010\u001bJ!\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\u0006\u0010\u0017\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b'\u0010\u001bJ!\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00182\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0004\b(\u0010\u0015J\u0013\u0010*\u001a\u00020)H\u0096@ø\u0001\u0000¢\u0006\u0004\b*\u0010\u000eR\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010@\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006E"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/custom/CustomizedEffectsRepositoryImpl;", "Ll8/a;", "Lcom/tplink/hellotp/data/lightingeffects/custom/c;", "Lw8/e;", "filter", "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "Lkotlinx/coroutines/o0;", "", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "", "d1", "(Lw8/e;Lkotlin/coroutines/c;)Ljava/lang/Object;", "g1", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "id", "Lko/b;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "c1", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "f1", "effect", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/lightingeffects/impl/CreateCustomizedEffectResponse;", "Z0", "(Lcom/tplinkra/lightingeffects/model/CustomizedEffect;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/lightingeffects/impl/UpdateCustomizedEffectResponse;", "h1", "Lcom/tplinkra/lightingeffects/impl/DeleteCustomizedEffectResponse;", "a1", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "i", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lw8/e;Lkotlin/coroutines/c;)Ljava/lang/Object;", "h", "(Ljava/lang/String;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "C0", "K", "H", "Lpf0/j;", "a", "Lzd0/a;", "l", "Lzd0/a;", "appConfig", "Lcom/tplinkra/lightingeffects/android/LocalLightingEffects;", "m", "Lcom/tplinkra/lightingeffects/android/LocalLightingEffects;", "client", "Lcom/tplink/hellotp/data/lightingeffects/custom/a;", "n", "Lcom/tplink/hellotp/data/lightingeffects/custom/a;", "customizedEffectDatabaseStorage", "Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "o", "Lpf0/f;", "b1", "()Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "cache", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "p", "e1", "()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "mLightingEffectRepository", "<init>", "(Lzd0/a;Lcom/tplinkra/lightingeffects/android/LocalLightingEffects;Lcom/tplink/hellotp/data/lightingeffects/custom/a;)V", "q", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CustomizedEffectsRepositoryImpl extends l8.a implements c {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f10789r;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LocalLightingEffects client;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final a customizedEffectDatabaseStorage;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f cache;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f mLightingEffectRepository;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CustomizedEffectsRepository.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/custom/CustomizedEffectsRepositoryImpl$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return CustomizedEffectsRepositoryImpl.f10789r;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = CustomizedEffectsRepositoryImpl.class.getSimpleName();
        j.g(simpleName, "CustomizedEffectsReposit…pl::class.java.simpleName");
        f10789r = simpleName;
    }

    public CustomizedEffectsRepositoryImpl(zd0.a appConfig, LocalLightingEffects client, a customizedEffectDatabaseStorage) {
        j.h(appConfig, "appConfig");
        j.h(client, "client");
        j.h(customizedEffectDatabaseStorage, "customizedEffectDatabaseStorage");
        this.appConfig = appConfig;
        this.client = client;
        this.customizedEffectDatabaseStorage = customizedEffectDatabaseStorage;
        this.cache = kotlin.b.b(new yf0.a<CoroutinesCache>() { // from class: com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$cache$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CoroutinesCache invoke() {
                return new CoroutinesCache(new CustomizedEffectDatabaseIOHandler(this.this$0.customizedEffectDatabaseStorage), false, 2, null);
            }
        });
        this.mLightingEffectRepository = kotlin.b.b(new yf0.a<LightingEffectRepository>() { // from class: com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$mLightingEffectRepository$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LightingEffectRepository invoke() {
                return (LightingEffectRepository) s7.b.a(u10.a.g(), LightingEffectRepository.class);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Z0(CustomizedEffect customizedEffect, kotlin.coroutines.c<? super IOTResponse<CreateCustomizedEffectResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CustomizedEffectsRepositoryImpl$createByTapo$2(this, customizedEffect, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a1(String str, kotlin.coroutines.c<? super IOTResponse<DeleteCustomizedEffectResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CustomizedEffectsRepositoryImpl$deleteByTapo$2(this, str, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutinesCache b1() {
        return (CoroutinesCache) this.cache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object c1(String str, kotlin.coroutines.c<? super l<? super kotlin.coroutines.c<? super o0<? extends ko.b<CustomizedEffect, Exception>>>, ? extends Object>> cVar) {
        return new CustomizedEffectsRepositoryImpl$getFromSource$2(this, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object d1(e eVar, kotlin.coroutines.c<? super l<? super kotlin.coroutines.c<? super o0<? extends List<? extends CustomizedEffect>>>, ? extends Object>> cVar) {
        return new CustomizedEffectsRepositoryImpl$getListFromSource$2(this, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LightingEffectRepository e1() {
        Object value = this.mLightingEffectRepository.getValue();
        j.g(value, "<get-mLightingEffectRepository>(...)");
        return (LightingEffectRepository) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f1(java.lang.String r6, kotlin.coroutines.c<? super ko.b<com.tplinkra.lightingeffects.model.CustomizedEffect, java.lang.Exception>> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$invokeGetCustomizedFromTapo$1
            if (r0 == 0) goto L13
            r0 = r7
            com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$invokeGetCustomizedFromTapo$1 r0 = (com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$invokeGetCustomizedFromTapo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$invokeGetCustomizedFromTapo$1 r0 = new com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$invokeGetCustomizedFromTapo$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            pf0.g.b(r7)     // Catch: java.lang.Throwable -> L96
            goto L6b
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            pf0.g.b(r7)
            java.lang.String r7 = com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl.f10789r
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "invokeGetCustomizedFromTapo() : "
            r2.append(r4)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            com.tplink.hellotp.util.r.a(r7, r2)
            com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository r7 = r5.e1()     // Catch: java.lang.Throwable -> L96
            com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect r7 = r7.n0(r6)     // Catch: java.lang.Throwable -> L96
            if (r7 != 0) goto L6d
            com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository r7 = r5.e1()     // Catch: java.lang.Throwable -> L96
            ze0.q r7 = r7.j0(r6)     // Catch: java.lang.Throwable -> L96
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L96
            r0.label = r3     // Catch: java.lang.Throwable -> L96
            java.lang.Object r7 = kotlinx.coroutines.rx2.RxAwaitKt.b(r7, r0)     // Catch: java.lang.Throwable -> L96
            if (r7 != r1) goto L6b
            return r1
        L6b:
            com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect r7 = (com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect) r7     // Catch: java.lang.Throwable -> L96
        L6d:
            java.lang.String r0 = "customizedEffectFromTapo"
            kotlin.jvm.internal.j.g(r7, r0)     // Catch: java.lang.Throwable -> L96
            com.tplinkra.lightingeffects.model.CustomizedEffect r7 = com.tplink.hellotp.data.lightingeffects.a.a(r7)     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl.f10789r     // Catch: java.lang.Throwable -> L96
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L96
            r1.<init>()     // Catch: java.lang.Throwable -> L96
            java.lang.String r2 = "Kasa CustomizedEffect: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L96
            java.lang.String r2 = g80.l.k(r7)     // Catch: java.lang.Throwable -> L96
            r1.append(r2)     // Catch: java.lang.Throwable -> L96
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L96
            com.tplink.hellotp.util.r.a(r0, r1)     // Catch: java.lang.Throwable -> L96
            ko.c r0 = new ko.c     // Catch: java.lang.Throwable -> L96
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L96
            goto Lbe
        L96:
            r7 = move-exception
            java.lang.String r0 = com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl.f10789r
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            java.lang.String r6 = ": "
            r1.append(r6)
            java.lang.String r6 = com.tplink.hellotp.util.r.d(r7)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            com.tplink.hellotp.util.r.b(r0, r6)
            ko.a r0 = new ko.a
            java.lang.Exception r6 = new java.lang.Exception
            r6.<init>(r7)
            r0.<init>(r6)
        Lbe:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl.f1(java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g1(kotlin.coroutines.c<? super java.util.List<? extends com.tplinkra.lightingeffects.model.CustomizedEffect>> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$invokeListCustomizedFromTapo$1
            if (r0 == 0) goto L13
            r0 = r5
            com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$invokeListCustomizedFromTapo$1 r0 = (com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$invokeListCustomizedFromTapo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$invokeListCustomizedFromTapo$1 r0 = new com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$invokeListCustomizedFromTapo$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            pf0.g.b(r5)     // Catch: java.lang.Exception -> L29
            goto L47
        L29:
            r5 = move-exception
            goto L66
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            pf0.g.b(r5)
            com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository r5 = r4.e1()     // Catch: java.lang.Exception -> L29
            ze0.q r5 = r5.o0()     // Catch: java.lang.Exception -> L29
            r0.label = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r5 = kotlinx.coroutines.rx2.RxAwaitKt.b(r5, r0)     // Catch: java.lang.Exception -> L29
            if (r5 != r1) goto L47
            return r1
        L47:
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Exception -> L29
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Exception -> L29
            r0.<init>()     // Catch: java.lang.Exception -> L29
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Exception -> L29
        L52:
            boolean r1 = r5.hasNext()     // Catch: java.lang.Exception -> L29
            if (r1 == 0) goto L73
            java.lang.Object r1 = r5.next()     // Catch: java.lang.Exception -> L29
            com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect r1 = (com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect) r1     // Catch: java.lang.Exception -> L29
            com.tplinkra.lightingeffects.model.CustomizedEffect r1 = com.tplink.hellotp.data.lightingeffects.a.a(r1)     // Catch: java.lang.Exception -> L29
            r0.add(r1)     // Catch: java.lang.Exception -> L29
            goto L52
        L66:
            java.lang.String r0 = com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl.f10789r
            java.lang.String r5 = com.tplink.hellotp.util.r.d(r5)
            com.tplink.hellotp.util.r.b(r0, r5)
            java.util.List r0 = kotlin.collections.p.i()
        L73:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl.g1(kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object h1(CustomizedEffect customizedEffect, kotlin.coroutines.c<? super IOTResponse<UpdateCustomizedEffectResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CustomizedEffectsRepositoryImpl$updateByTapo$2(this, customizedEffect, null), cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.custom.c
    public Object C0(CustomizedEffect customizedEffect, kotlin.coroutines.c<? super IOTResponse<CreateCustomizedEffectResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CustomizedEffectsRepositoryImpl$create$2(this, customizedEffect, null), cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.custom.c
    public Object H(String str, kotlin.coroutines.c<? super IOTResponse<DeleteCustomizedEffectResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CustomizedEffectsRepositoryImpl$delete$2(this, str, null), cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.custom.c
    public Object K(CustomizedEffect customizedEffect, kotlin.coroutines.c<? super IOTResponse<UpdateCustomizedEffectResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CustomizedEffectsRepositoryImpl$update$2(this, customizedEffect, null), cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.custom.c
    public Object a(kotlin.coroutines.c<? super pf0.j> cVar) {
        this.customizedEffectDatabaseStorage.b();
        return pf0.j.f86523a;
    }

    @Override // com.tplink.hellotp.data.lightingeffects.custom.c
    public Object h(String str, CachePolicy.Type type, kotlin.coroutines.c<? super CustomizedEffect> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CustomizedEffectsRepositoryImpl$getCustomized$2(this, str, type, null), cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.custom.c
    public Object i(CachePolicy.Type type, e eVar, kotlin.coroutines.c<? super List<? extends CustomizedEffect>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CustomizedEffectsRepositoryImpl$listCustomized$2(this, eVar, type, null), cVar);
    }
}
