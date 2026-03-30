package com.tplink.hellotp.data.lightingeffects.predefined;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplink.hellotp.util.cache.c;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.lightingeffects.android.LocalLightingEffects;
import com.tplinkra.lightingeffects.model.LightingEffectMeta;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import eo.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ko.Success;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import pf0.f;
import yf0.l;
import ze0.t;

/* JADX INFO: compiled from: PredefinedEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001\u001cB\u001f\u0012\u0006\u0010\u001f\u001a\u00020\u001d\u0012\u0006\u0010#\u001a\u00020 \u0012\u0006\u0010'\u001a\u00020$¢\u0006\u0004\b8\u00109JQ\u0010\u000e\u001a.\b\u0001\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u00060\u000bj\u0002`\f0\t0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0011\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00100\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0012J5\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u00060\u000bj\u0002`\f0\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u000fJ/\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0012R\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u00101R0\u00107\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n03j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n`48\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006;"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/predefined/PredefinedEffectsRepositoryImpl;", "Ll8/a;", "Lcom/tplink/hellotp/data/lightingeffects/predefined/a;", "", "id", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "Lkotlinx/coroutines/o0;", "Lko/b;", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "X0", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "Y0", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "c1", "a1", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "g", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "l", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lpf0/j;", "a", "Lzd0/a;", "Lzd0/a;", "appConfig", "Lcom/tplinkra/lightingeffects/android/LocalLightingEffects;", "m", "Lcom/tplinkra/lightingeffects/android/LocalLightingEffects;", "client", "Leo/a;", "n", "Leo/a;", "cacheStorage", "Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "o", "Lpf0/f;", "W0", "()Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "cache", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "p", "Z0", "()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "mLightingEffectRepository", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "q", "Ljava/util/HashMap;", "mPredefinedEffectMap", "<init>", "(Lzd0/a;Lcom/tplinkra/lightingeffects/android/LocalLightingEffects;Leo/a;)V", "r", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PredefinedEffectsRepositoryImpl extends l8.a implements a {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f10797s;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LocalLightingEffects client;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final eo.a cacheStorage;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f cache;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f mLightingEffectRepository;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, PredefinedEffect> mPredefinedEffectMap;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PredefinedEffectsRepository.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/predefined/PredefinedEffectsRepositoryImpl$a;", "", "Landroid/content/Context;", "context", "Leo/a;", "a", "", "CACHE_DIRECTORY", "Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final eo.a a(Context context) {
            j.h(context, "context");
            File file = new File(context.getCacheDir(), "lighting_effects/predefined");
            if (!file.exists()) {
                file.mkdir();
            }
            return a.InterfaceC0472a.INSTANCE.a(new a.b.DiskLRU(128000L, file, 1));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            LightingEffectMeta meta = ((PredefinedEffect) t11).getMeta();
            String alias = meta != null ? meta.getAlias() : null;
            LightingEffectMeta meta2 = ((PredefinedEffect) t12).getMeta();
            return rf0.b.a(alias, meta2 != null ? meta2.getAlias() : null);
        }
    }

    static {
        String simpleName = PredefinedEffectsRepositoryImpl.class.getSimpleName();
        j.g(simpleName, "PredefinedEffectsReposit…pl::class.java.simpleName");
        f10797s = simpleName;
    }

    public PredefinedEffectsRepositoryImpl(zd0.a appConfig, LocalLightingEffects client, eo.a cacheStorage) {
        j.h(appConfig, "appConfig");
        j.h(client, "client");
        j.h(cacheStorage, "cacheStorage");
        this.appConfig = appConfig;
        this.client = client;
        this.cacheStorage = cacheStorage;
        this.cache = kotlin.b.b(new yf0.a<CoroutinesCache>() { // from class: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2

            /* JADX INFO: renamed from: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: PredefinedEffectsRepository.kt */
            @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\tH\u0016J\u001d\u0010\u000b\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\bJ3\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"com/tplink/hellotp/data/lightingeffects/predefined/PredefinedEffectsRepositoryImpl$cache$2$1", "Lcom/tplink/hellotp/util/cache/c;", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "result", "Lpf0/j;", "l", "(Ljava/lang/String;Ljava/lang/Object;)V", "", "f", "j", "(Ljava/lang/Object;)V", "c", "", "storedFormat", "Ljava/lang/Class;", "returnDataType", "i", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class AnonymousClass1 extends c {
                AnonymousClass1(eo.a aVar) {
                    super(aVar);
                }

                /* JADX WARN: Multi-variable type inference failed */
                private final <T> void l(final String key, T result) {
                    boolean z11 = result instanceof ko.b;
                    if (!z11) {
                        super.c(key, result);
                        return;
                    }
                    ko.b bVar = z11 ? (ko.b) result : null;
                    if (bVar != null) {
                        bVar.a(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0011: INVOKE 
                              (r3v2 'bVar' ko.b)
                              (wrap:yf0.l<com.tplinkra.lightingeffects.model.PredefinedEffect, pf0.j>:0x000e: CONSTRUCTOR 
                              (r1v0 'this' com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                              (r2v0 'key' java.lang.String A[DONT_INLINE])
                             A[MD:(com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1, java.lang.String):void (m), WRAPPED] (LINE:15) call: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1$writeToCacheForListOfData$1$1.<init>(com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1, java.lang.String):void type: CONSTRUCTOR)
                             VIRTUAL call: ko.b.a(yf0.l):ko.b A[MD:<C>:(yf0.l<? super A, ? extends C>):ko.b<C, B> (m)] (LINE:18) in method: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2.1.l(java.lang.String, T):void, file: classes3.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                            	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:312)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:487)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                            	at jadx.core.ProcessClass.process(ProcessClass.java:88)
                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1$writeToCacheForListOfData$1$1, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 102 more
                            */
                        /*
                            this = this;
                            boolean r0 = r3 instanceof ko.b
                            if (r0 == 0) goto L15
                            if (r0 == 0) goto L9
                            ko.b r3 = (ko.b) r3
                            goto La
                        L9:
                            r3 = 0
                        La:
                            if (r3 == 0) goto L14
                            com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1$writeToCacheForListOfData$1$1 r0 = new com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1$writeToCacheForListOfData$1$1
                            r0.<init>(r1, r2)
                            r3.a(r0)
                        L14:
                            return
                        L15:
                            super.c(r2, r3)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2.AnonymousClass1.l(java.lang.String, java.lang.Object):void");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                    public <T> void c(final String key, T result) {
                        j.h(key, "key");
                        if (j.c(key, com.tplink.hellotp.util.cache.a.INSTANCE.a())) {
                            super.c(key, result);
                            return;
                        }
                        String str = a().get(key);
                        if (str == null || str.length() == 0) {
                            return;
                        }
                        boolean z11 = result instanceof ko.b;
                        if (!z11) {
                            super.c(key, result);
                            return;
                        }
                        ko.b bVar = z11 ? (ko.b) result : null;
                        if (bVar != null) {
                            bVar.a(
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x003d: INVOKE 
                                  (r3v2 'bVar' ko.b)
                                  (wrap:yf0.l<com.tplinkra.lightingeffects.model.PredefinedEffect, pf0.j>:0x003a: CONSTRUCTOR 
                                  (r1v0 'this' com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                                  (r2v0 'key' java.lang.String A[DONT_INLINE])
                                 A[MD:(com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1, java.lang.String):void (m), WRAPPED] (LINE:59) call: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1$writeToCache$1$1.<init>(com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1, java.lang.String):void type: CONSTRUCTOR)
                                 VIRTUAL call: ko.b.a(yf0.l):ko.b A[MD:<C>:(yf0.l<? super A, ? extends C>):ko.b<C, B> (m)] (LINE:62) in method: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2.1.c(java.lang.String, T):void, file: classes3.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:312)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:487)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                	at jadx.core.ProcessClass.process(ProcessClass.java:88)
                                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
                                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1$writeToCache$1$1, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 110 more
                                */
                            /*
                                this = this;
                                java.lang.String r0 = "key"
                                kotlin.jvm.internal.j.h(r2, r0)
                                com.tplink.hellotp.util.cache.a$a r0 = com.tplink.hellotp.util.cache.a.INSTANCE
                                java.lang.String r0 = r0.a()
                                boolean r0 = kotlin.jvm.internal.j.c(r2, r0)
                                if (r0 == 0) goto L15
                                super.c(r2, r3)
                                return
                            L15:
                                eo.a r0 = r1.a()
                                java.lang.String r0 = r0.get(r2)
                                if (r0 == 0) goto L28
                                int r0 = r0.length()
                                if (r0 != 0) goto L26
                                goto L28
                            L26:
                                r0 = 0
                                goto L29
                            L28:
                                r0 = 1
                            L29:
                                if (r0 == 0) goto L2c
                                return
                            L2c:
                                boolean r0 = r3 instanceof ko.b
                                if (r0 == 0) goto L41
                                if (r0 == 0) goto L35
                                ko.b r3 = (ko.b) r3
                                goto L36
                            L35:
                                r3 = 0
                            L36:
                                if (r3 == 0) goto L40
                                com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1$writeToCache$1$1 r0 = new com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2$1$writeToCache$1$1
                                r0.<init>(r1, r2)
                                r3.a(r0)
                            L40:
                                return
                            L41:
                                super.c(r2, r3)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$cache$2.AnonymousClass1.c(java.lang.String, java.lang.Object):void");
                        }

                        @Override // com.tplink.hellotp.util.cache.c
                        public List<?> f() {
                            List<String> all = a().getAll();
                            ArrayList arrayList = null;
                            if (all != null) {
                                if (all.isEmpty()) {
                                    return null;
                                }
                                arrayList = new ArrayList();
                                Iterator<String> it = all.iterator();
                                while (it.hasNext()) {
                                    PredefinedEffect predefinedEffect = (PredefinedEffect) i(it.next(), PredefinedEffect.class);
                                    if (predefinedEffect != null) {
                                        arrayList.add(predefinedEffect);
                                    }
                                }
                            }
                            return arrayList;
                        }

                        @Override // com.tplink.hellotp.util.cache.c
                        public <T> T i(String storedFormat, Class<T> returnDataType) {
                            j.h(returnDataType, "returnDataType");
                            T t11 = (T) ((PredefinedEffect) super.i(storedFormat, PredefinedEffect.class));
                            if (j.c(returnDataType, PredefinedEffect.class)) {
                                j.f(t11, "null cannot be cast to non-null type T of com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl.<no name provided>.invoke.<no name provided>.reconstructDataFromStorage");
                                return t11;
                            }
                            if (!j.c(returnDataType, ko.b.class) || t11 == null) {
                                return null;
                            }
                            return (T) new Success(t11);
                        }

                        @Override // com.tplink.hellotp.util.cache.c
                        public <T> void j(T result) {
                            a().b();
                            List list = result instanceof List ? (List) result : null;
                            if (list != null) {
                                for (Object obj : list) {
                                    PredefinedEffect predefinedEffect = obj instanceof PredefinedEffect ? (PredefinedEffect) obj : null;
                                    if (predefinedEffect != null) {
                                        String id2 = predefinedEffect.getId();
                                        j.g(id2, "e.id");
                                        l(id2, predefinedEffect);
                                    }
                                }
                            }
                        }
                    }

                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // yf0.a
                    public final CoroutinesCache invoke() {
                        return new CoroutinesCache(new AnonymousClass1(this.this$0.cacheStorage), false, 2, null);
                    }
                });
                this.mLightingEffectRepository = kotlin.b.b(new yf0.a<LightingEffectRepository>() { // from class: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$mLightingEffectRepository$2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // yf0.a
                    public final LightingEffectRepository invoke() {
                        return (LightingEffectRepository) s7.b.a(u10.a.g(), LightingEffectRepository.class);
                    }
                });
                this.mPredefinedEffectMap = new HashMap<>();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final CoroutinesCache W0() {
                return (CoroutinesCache) this.cache.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final Object X0(String str, String str2, kotlin.coroutines.c<? super l<? super kotlin.coroutines.c<? super o0<? extends ko.b<PredefinedEffect, Exception>>>, ? extends Object>> cVar) {
                return new PredefinedEffectsRepositoryImpl$getFromSource$2(this, str, str2, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final Object Y0(kotlin.coroutines.c<? super l<? super kotlin.coroutines.c<? super o0<? extends List<? extends PredefinedEffect>>>, ? extends Object>> cVar) {
                return new PredefinedEffectsRepositoryImpl$getListFromSource$2(this, null);
            }

            private final LightingEffectRepository Z0() {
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
            public final java.lang.Object a1(final java.lang.String r7, final java.lang.String r8, kotlin.coroutines.c<? super ko.b<com.tplinkra.lightingeffects.model.PredefinedEffect, java.lang.Exception>> r9) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 276
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl.a1(java.lang.String, java.lang.String, kotlin.coroutines.c):java.lang.Object");
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final t b1(l tmp0, Object obj) {
                j.h(tmp0, "$tmp0");
                return (t) tmp0.invoke(obj);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object c1(kotlin.coroutines.c<? super java.util.List<? extends com.tplinkra.lightingeffects.model.PredefinedEffect>> r6) throws java.lang.Throwable {
                /*
                    r5 = this;
                    boolean r0 = r6 instanceof com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$invokeListPredefinedFromTapo$1
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$invokeListPredefinedFromTapo$1 r0 = (com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$invokeListPredefinedFromTapo$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$invokeListPredefinedFromTapo$1 r0 = new com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$invokeListPredefinedFromTapo$1
                    r0.<init>(r5, r6)
                L18:
                    java.lang.Object r6 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                    int r2 = r0.label
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    pf0.g.b(r6)     // Catch: java.lang.Exception -> L7b
                    goto L45
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L31:
                    pf0.g.b(r6)
                    com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository r6 = r5.Z0()     // Catch: java.lang.Exception -> L7b
                    ze0.q r6 = r6.x0()     // Catch: java.lang.Exception -> L7b
                    r0.label = r3     // Catch: java.lang.Exception -> L7b
                    java.lang.Object r6 = kotlinx.coroutines.rx2.RxAwaitKt.b(r6, r0)     // Catch: java.lang.Exception -> L7b
                    if (r6 != r1) goto L45
                    return r1
                L45:
                    java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Exception -> L7b
                    java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Exception -> L7b
                    r0.<init>()     // Catch: java.lang.Exception -> L7b
                    java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Exception -> L7b
                L50:
                    boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L7b
                    if (r1 == 0) goto L6c
                    java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L7b
                    com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect r1 = (com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect) r1     // Catch: java.lang.Exception -> L7b
                    com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Type r2 = r1.getType()     // Catch: java.lang.Exception -> L7b
                    com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Type r4 = com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Type.PULSE     // Catch: java.lang.Exception -> L7b
                    if (r2 == r4) goto L50
                    com.tplinkra.lightingeffects.model.PredefinedEffect r1 = com.tplink.hellotp.data.lightingeffects.a.d(r1)     // Catch: java.lang.Exception -> L7b
                    r0.add(r1)     // Catch: java.lang.Exception -> L7b
                    goto L50
                L6c:
                    int r6 = r0.size()     // Catch: java.lang.Exception -> L7b
                    if (r6 <= r3) goto L7f
                    com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$b r6 = new com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$b     // Catch: java.lang.Exception -> L7b
                    r6.<init>()     // Catch: java.lang.Exception -> L7b
                    kotlin.collections.p.w(r0, r6)     // Catch: java.lang.Exception -> L7b
                    goto L7f
                L7b:
                    java.util.List r0 = kotlin.collections.p.i()
                L7f:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl.c1(kotlin.coroutines.c):java.lang.Object");
            }

            @Override // com.tplink.hellotp.data.lightingeffects.predefined.a
            public Object a(kotlin.coroutines.c<? super pf0.j> cVar) {
                Object objG = kotlinx.coroutines.j.g(v0.b(), new PredefinedEffectsRepositoryImpl$clearLocalStorage$2(this, null), cVar);
                return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
            }

            @Override // com.tplink.hellotp.data.lightingeffects.predefined.a
            public Object g(String str, String str2, CachePolicy.Type type, kotlin.coroutines.c<? super PredefinedEffect> cVar) {
                return kotlinx.coroutines.j.g(v0.b(), new PredefinedEffectsRepositoryImpl$getPredefined$2(this, str, str2, type, null), cVar);
            }

            @Override // com.tplink.hellotp.data.lightingeffects.predefined.a
            public Object l(CachePolicy.Type type, kotlin.coroutines.c<? super List<? extends PredefinedEffect>> cVar) throws IOTRuntimeException {
                return kotlinx.coroutines.j.g(v0.b(), new PredefinedEffectsRepositoryImpl$listPredefined$2(this, type, null), cVar);
            }
        }
