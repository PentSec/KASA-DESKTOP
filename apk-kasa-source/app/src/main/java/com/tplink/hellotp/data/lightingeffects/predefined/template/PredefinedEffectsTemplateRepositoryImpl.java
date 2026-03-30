package com.tplink.hellotp.data.lightingeffects.predefined.template;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplink.hellotp.util.cache.c;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.lightingeffects.android.LocalLightingEffects;
import com.tplinkra.lightingeffects.model.PredefinedEffectTemplate;
import eo.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ko.Success;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import pf0.f;
import yf0.l;

/* JADX INFO: compiled from: PredefinedEffectsTemplateRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001!B\u001f\u0012\u0006\u0010%\u001a\u00020\"\u0012\u0006\u0010)\u001a\u00020&\u0012\u0006\u0010-\u001a\u00020*¢\u0006\u0004\b9\u0010:J5\u0010\t\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJG\u0010\u0010\u001a.\b\u0001\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u00060\u000ej\u0002`\u000f0\r0\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\nJ+\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u00060\u000ej\u0002`\u000f0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0011J)\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020 H\u0096@ø\u0001\u0000¢\u0006\u0004\b!\u0010\nR\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006<"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/predefined/template/PredefinedEffectsTemplateRepositoryImpl;", "Ll8/a;", "Lcom/tplink/hellotp/data/lightingeffects/predefined/template/a;", "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "Lkotlinx/coroutines/o0;", "", "Lcom/tplinkra/lightingeffects/model/PredefinedEffectTemplate;", "", "a1", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "id", "Lko/b;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Z0", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "e1", "d1", "Lcom/tplinkra/iot/common/Request;", ExifInterface.GPS_DIRECTION_TRUE, StreamControlType.REQUEST, "Lcom/tplinkra/iot/IOTResponse;", "c1", "(Lcom/tplinkra/iot/common/Request;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "k", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "f", "(Ljava/lang/String;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lpf0/j;", "a", "Lzd0/a;", "l", "Lzd0/a;", "appConfig", "Lcom/tplinkra/lightingeffects/android/LocalLightingEffects;", "m", "Lcom/tplinkra/lightingeffects/android/LocalLightingEffects;", "client", "Leo/a;", "n", "Leo/a;", "cacheStorage", "Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "o", "Lpf0/f;", "Y0", "()Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "cache", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "p", "b1", "()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "mLightingEffectRepository", "<init>", "(Lzd0/a;Lcom/tplinkra/lightingeffects/android/LocalLightingEffects;Leo/a;)V", "q", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PredefinedEffectsTemplateRepositoryImpl extends l8.a implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f10806r;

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

    /* JADX INFO: renamed from: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PredefinedEffectsTemplateRepository.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/predefined/template/PredefinedEffectsTemplateRepositoryImpl$a;", "", "Landroid/content/Context;", "context", "Leo/a;", "a", "", "CACHE_DIRECTORY", "Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final eo.a a(Context context) {
            j.h(context, "context");
            File file = new File(context.getCacheDir(), "lighting_effects/predefined_template");
            if (!file.exists()) {
                file.mkdir();
            }
            return a.InterfaceC0472a.INSTANCE.a(new a.b.DiskLRU(128000L, file, 1));
        }

        private Companion() {
        }
    }

    static {
        String simpleName = PredefinedEffectsTemplateRepositoryImpl.class.getSimpleName();
        j.g(simpleName, "PredefinedEffectsTemplat…pl::class.java.simpleName");
        f10806r = simpleName;
    }

    public PredefinedEffectsTemplateRepositoryImpl(zd0.a appConfig, LocalLightingEffects client, eo.a cacheStorage) {
        j.h(appConfig, "appConfig");
        j.h(client, "client");
        j.h(cacheStorage, "cacheStorage");
        this.appConfig = appConfig;
        this.client = client;
        this.cacheStorage = cacheStorage;
        this.cache = b.b(new yf0.a<CoroutinesCache>() { // from class: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$cache$2

            /* JADX INFO: renamed from: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$cache$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: PredefinedEffectsTemplateRepository.kt */
            @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u001d\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0004*\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"com/tplink/hellotp/data/lightingeffects/predefined/template/PredefinedEffectsTemplateRepositoryImpl$cache$2$1", "Lcom/tplink/hellotp/util/cache/c;", "", "f", ExifInterface.GPS_DIRECTION_TRUE, "result", "Lpf0/j;", "j", "(Ljava/lang/Object;)V", "", "key", "c", "(Ljava/lang/String;Ljava/lang/Object;)V", "", "storedFormat", "Ljava/lang/Class;", "returnDataType", "i", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class AnonymousClass1 extends c {
                AnonymousClass1(eo.a aVar) {
                    super(aVar);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                public <T> void c(final String key, T result) {
                    j.h(key, "key");
                    boolean z11 = result instanceof ko.b;
                    if (!z11) {
                        super.c(key, result);
                        return;
                    }
                    ko.b bVar = z11 ? (ko.b) result : null;
                    if (bVar != null) {
                        bVar.a(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0016: INVOKE 
                              (r3v2 'bVar' ko.b)
                              (wrap:yf0.l<com.tplinkra.lightingeffects.model.PredefinedEffectTemplate, pf0.j>:0x0013: CONSTRUCTOR 
                              (r1v0 'this' com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$cache$2$1 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                              (r2v0 'key' java.lang.String A[DONT_INLINE])
                             A[MD:(com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$cache$2$1, java.lang.String):void (m), WRAPPED] (LINE:20) call: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$cache$2$1$writeToCache$1$1.<init>(com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$cache$2$1, java.lang.String):void type: CONSTRUCTOR)
                             VIRTUAL call: ko.b.a(yf0.l):ko.b A[MD:<C>:(yf0.l<? super A, ? extends C>):ko.b<C, B> (m)] (LINE:23) in method: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$cache$2.1.c(java.lang.String, T):void, file: classes3.dex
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$cache$2$1$writeToCache$1$1, state: NOT_LOADED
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
                            java.lang.String r0 = "key"
                            kotlin.jvm.internal.j.h(r2, r0)
                            boolean r0 = r3 instanceof ko.b
                            if (r0 == 0) goto L1a
                            if (r0 == 0) goto Le
                            ko.b r3 = (ko.b) r3
                            goto Lf
                        Le:
                            r3 = 0
                        Lf:
                            if (r3 == 0) goto L1d
                            com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$cache$2$1$writeToCache$1$1 r0 = new com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$cache$2$1$writeToCache$1$1
                            r0.<init>(r1, r2)
                            r3.a(r0)
                            goto L1d
                        L1a:
                            super.c(r2, r3)
                        L1d:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$cache$2.AnonymousClass1.c(java.lang.String, java.lang.Object):void");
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
                                PredefinedEffectTemplate predefinedEffectTemplate = (PredefinedEffectTemplate) i(it.next(), PredefinedEffectTemplate.class);
                                if (predefinedEffectTemplate != null) {
                                    arrayList.add(predefinedEffectTemplate);
                                }
                            }
                        }
                        return arrayList;
                    }

                    @Override // com.tplink.hellotp.util.cache.c
                    public <T> T i(String storedFormat, Class<T> returnDataType) {
                        j.h(returnDataType, "returnDataType");
                        T t11 = (T) ((PredefinedEffectTemplate) super.i(storedFormat, PredefinedEffectTemplate.class));
                        if (j.c(returnDataType, PredefinedEffectTemplate.class)) {
                            j.f(t11, "null cannot be cast to non-null type T of com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl.<no name provided>.invoke.<no name provided>.reconstructDataFromStorage");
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
                                PredefinedEffectTemplate predefinedEffectTemplate = obj instanceof PredefinedEffectTemplate ? (PredefinedEffectTemplate) obj : null;
                                if (predefinedEffectTemplate != null) {
                                    String predefinedEffectId = predefinedEffectTemplate.getPredefinedEffectId();
                                    j.g(predefinedEffectId, "e.predefinedEffectId");
                                    c(predefinedEffectId, predefinedEffectTemplate);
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
            this.mLightingEffectRepository = b.b(new yf0.a<LightingEffectRepository>() { // from class: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$mLightingEffectRepository$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // yf0.a
                public final LightingEffectRepository invoke() {
                    return (LightingEffectRepository) s7.b.a(u10.a.g(), LightingEffectRepository.class);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final CoroutinesCache Y0() {
            return (CoroutinesCache) this.cache.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object Z0(String str, kotlin.coroutines.c<? super l<? super kotlin.coroutines.c<? super o0<? extends ko.b<PredefinedEffectTemplate, Exception>>>, ? extends Object>> cVar) {
            return new PredefinedEffectsTemplateRepositoryImpl$getFromSource$2(this, str, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object a1(kotlin.coroutines.c<? super l<? super kotlin.coroutines.c<? super o0<? extends List<? extends PredefinedEffectTemplate>>>, ? extends Object>> cVar) {
            return new PredefinedEffectsTemplateRepositoryImpl$getListFromSource$2(this, null);
        }

        private final LightingEffectRepository b1() {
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
        public final <T extends com.tplinkra.iot.common.Request> java.lang.Object c1(T r6, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<?>> r7) throws java.lang.Throwable {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invoke$1
                if (r0 == 0) goto L13
                r0 = r7
                com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invoke$1 r0 = (com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invoke$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invoke$1 r0 = new com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invoke$1
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                pf0.g.b(r7)
                goto L47
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                pf0.g.b(r7)
                kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.v0.b()
                com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invoke$2 r2 = new com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invoke$2
                r4 = 0
                r2.<init>(r5, r6, r4)
                r0.label = r3
                java.lang.Object r7 = kotlinx.coroutines.j.g(r7, r2, r0)
                if (r7 != r1) goto L47
                return r1
            L47:
                java.lang.String r6 = "private suspend fun <T :…        iotResponse\n    }"
                kotlin.jvm.internal.j.g(r7, r6)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl.c1(com.tplinkra.iot.common.Request, kotlin.coroutines.c):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object d1(java.lang.String r5, kotlin.coroutines.c<? super ko.b<com.tplinkra.lightingeffects.model.PredefinedEffectTemplate, java.lang.Exception>> r6) throws java.lang.Throwable {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invokeGetPredefinedTemplateFromTapo$1
                if (r0 == 0) goto L13
                r0 = r6
                com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invokeGetPredefinedTemplateFromTapo$1 r0 = (com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invokeGetPredefinedTemplateFromTapo$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invokeGetPredefinedTemplateFromTapo$1 r0 = new com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invokeGetPredefinedTemplateFromTapo$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                pf0.g.b(r6)
                goto L45
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                pf0.g.b(r6)
                com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository r6 = r4.b1()
                ze0.q r5 = r6.A0(r5)
                r0.label = r3
                java.lang.Object r6 = kotlinx.coroutines.rx2.RxAwaitKt.b(r5, r0)
                if (r6 != r1) goto L45
                return r1
            L45:
                com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate r6 = (com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate) r6
                boolean r5 = r6 instanceof java.lang.Throwable
                if (r5 == 0) goto L58
                ko.a r5 = new ko.a
                java.lang.Exception r0 = new java.lang.Exception
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                r0.<init>(r6)
                r5.<init>(r0)
                return r5
            L58:
                ko.c r5 = new ko.c
                java.lang.String r0 = "it"
                kotlin.jvm.internal.j.g(r6, r0)
                com.tplinkra.lightingeffects.model.PredefinedEffectTemplate r6 = com.tplink.hellotp.data.lightingeffects.a.c(r6)
                r5.<init>(r6)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl.d1(java.lang.String, kotlin.coroutines.c):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object e1(kotlin.coroutines.c<? super java.util.List<? extends com.tplinkra.lightingeffects.model.PredefinedEffectTemplate>> r7) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r7 instanceof com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invokeListPredefinedTemplates$1
                if (r0 == 0) goto L13
                r0 = r7
                com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invokeListPredefinedTemplates$1 r0 = (com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invokeListPredefinedTemplates$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invokeListPredefinedTemplates$1 r0 = new com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$invokeListPredefinedTemplates$1
                r0.<init>(r6, r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                pf0.g.b(r7)
                goto L61
            L29:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L31:
                pf0.g.b(r7)
                com.tplinkra.lightingeffects.impl.ListPredefinedEffectTemplatesRequest r7 = new com.tplinkra.lightingeffects.impl.ListPredefinedEffectTemplatesRequest
                r7.<init>()
                com.tplinkra.common.listing.Paginator$PaginatorBuilder r2 = com.tplinkra.common.listing.Paginator.builder()
                r4 = 0
                java.lang.Long r4 = kotlin.coroutines.jvm.internal.a.c(r4)
                com.tplinkra.common.listing.Paginator$PaginatorBuilder r2 = r2.from(r4)
                r4 = 100
                java.lang.Long r4 = kotlin.coroutines.jvm.internal.a.c(r4)
                com.tplinkra.common.listing.Paginator$PaginatorBuilder r2 = r2.pageSize(r4)
                com.tplinkra.common.listing.Paginator r2 = r2.build()
                r7.setPaginator(r2)
                r0.label = r3
                java.lang.Object r7 = r6.c1(r7, r0)
                if (r7 != r1) goto L61
                return r1
            L61:
                com.tplinkra.iot.IOTResponse r7 = (com.tplinkra.iot.IOTResponse) r7
                boolean r0 = td0.c.q(r7)
                if (r0 != 0) goto L6c
                td0.c.b(r7)
            L6c:
                java.lang.Object r7 = r7.getData()
                boolean r0 = r7 instanceof com.tplinkra.lightingeffects.impl.ListPredefinedEffectTemplatesResponse
                r1 = 0
                if (r0 == 0) goto L78
                com.tplinkra.lightingeffects.impl.ListPredefinedEffectTemplatesResponse r7 = (com.tplinkra.lightingeffects.impl.ListPredefinedEffectTemplatesResponse) r7
                goto L79
            L78:
                r7 = r1
            L79:
                if (r7 == 0) goto L7f
                java.util.List r1 = r7.getListing()
            L7f:
                if (r1 != 0) goto L8a
                java.util.List r1 = java.util.Collections.emptyList()
                java.lang.String r7 = "emptyList()"
                kotlin.jvm.internal.j.g(r1, r7)
            L8a:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl.e1(kotlin.coroutines.c):java.lang.Object");
        }

        @Override // com.tplink.hellotp.data.lightingeffects.predefined.template.a
        public Object a(kotlin.coroutines.c<? super pf0.j> cVar) {
            Object objG = kotlinx.coroutines.j.g(v0.b(), new PredefinedEffectsTemplateRepositoryImpl$clearLocalStorage$2(this, null), cVar);
            return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
        }

        @Override // com.tplink.hellotp.data.lightingeffects.predefined.template.a
        public Object f(String str, CachePolicy.Type type, kotlin.coroutines.c<? super PredefinedEffectTemplate> cVar) {
            return kotlinx.coroutines.j.g(v0.b(), new PredefinedEffectsTemplateRepositoryImpl$getPredefinedTemplate$2(this, str, type, null), cVar);
        }

        @Override // com.tplink.hellotp.data.lightingeffects.predefined.template.a
        public Object k(CachePolicy.Type type, kotlin.coroutines.c<? super List<? extends PredefinedEffectTemplate>> cVar) throws IOTRuntimeException {
            return kotlinx.coroutines.j.g(v0.b(), new PredefinedEffectsTemplateRepositoryImpl$listPredefinedTemplates$2(this, type, null), cVar);
        }
    }
