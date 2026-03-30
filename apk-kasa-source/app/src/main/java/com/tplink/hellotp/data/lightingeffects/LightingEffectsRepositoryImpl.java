package com.tplink.hellotp.data.lightingeffects;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.data.lightingeffects.custom.c;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.lightingeffects.impl.CreateCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.DeleteCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.UpdateCustomizedEffectResponse;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import com.tplinkra.lightingeffects.model.PredefinedEffectTemplate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;
import w8.e;

/* JADX INFO: compiled from: LightingEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010*\u001a\u00020(\u0012\u0006\u0010-\u001a\u00020+\u0012\u0006\u00100\u001a\u00020.¢\u0006\u0004\b1\u00102J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J/\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u0004\u0018\u00010\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0011J%\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001aJ!\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0096@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0096@ø\u0001\u0000¢\u0006\u0004\b$\u0010\"J!\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001f2\u0006\u0010\b\u001a\u00020\u0007H\u0096@ø\u0001\u0000¢\u0006\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010/\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/LightingEffectsRepositoryImpl;", "Ll8/a;", "Lcom/tplink/hellotp/data/lightingeffects/b;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "", "id", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "g", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "l", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "a", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lw8/e;", "filter", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "i", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lw8/e;Lkotlin/coroutines/c;)Ljava/lang/Object;", "h", "(Ljava/lang/String;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/lightingeffects/model/PredefinedEffectTemplate;", "k", "f", "effect", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/lightingeffects/impl/CreateCustomizedEffectResponse;", "m", "(Lcom/tplinkra/lightingeffects/model/CustomizedEffect;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/lightingeffects/impl/UpdateCustomizedEffectResponse;", "n", "Lcom/tplinkra/lightingeffects/impl/DeleteCustomizedEffectResponse;", "f0", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/hellotp/data/lightingeffects/predefined/a;", "Lcom/tplink/hellotp/data/lightingeffects/predefined/a;", "predefinedEffectsRepository", "Lcom/tplink/hellotp/data/lightingeffects/custom/c;", "Lcom/tplink/hellotp/data/lightingeffects/custom/c;", "customizedEffectRepository", "Lcom/tplink/hellotp/data/lightingeffects/predefined/template/a;", "Lcom/tplink/hellotp/data/lightingeffects/predefined/template/a;", "predefinedEffectsTemplateRepository", "<init>", "(Lcom/tplink/hellotp/data/lightingeffects/predefined/a;Lcom/tplink/hellotp/data/lightingeffects/custom/c;Lcom/tplink/hellotp/data/lightingeffects/predefined/template/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectsRepositoryImpl extends l8.a implements b {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.predefined.a predefinedEffectsRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final c customizedEffectRepository;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.predefined.template.a predefinedEffectsTemplateRepository;

    public LightingEffectsRepositoryImpl(com.tplink.hellotp.data.lightingeffects.predefined.a predefinedEffectsRepository, c customizedEffectRepository, com.tplink.hellotp.data.lightingeffects.predefined.template.a predefinedEffectsTemplateRepository) {
        j.h(predefinedEffectsRepository, "predefinedEffectsRepository");
        j.h(customizedEffectRepository, "customizedEffectRepository");
        j.h(predefinedEffectsTemplateRepository, "predefinedEffectsTemplateRepository");
        this.predefinedEffectsRepository = predefinedEffectsRepository;
        this.customizedEffectRepository = customizedEffectRepository;
        this.predefinedEffectsTemplateRepository = predefinedEffectsTemplateRepository;
    }

    @Override // com.tplink.hellotp.data.lightingeffects.b
    public Object a(kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(v0.b(), new LightingEffectsRepositoryImpl$clearLocalStorage$2(this, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    @Override // l8.a, l8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.predefinedEffectsRepository.c(scope);
        this.customizedEffectRepository.c(scope);
        this.predefinedEffectsTemplateRepository.c(scope);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.b
    public Object f(String str, CachePolicy.Type type, kotlin.coroutines.c<? super PredefinedEffectTemplate> cVar) {
        return this.predefinedEffectsTemplateRepository.f(str, type, cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.b
    public Object f0(String str, kotlin.coroutines.c<? super IOTResponse<DeleteCustomizedEffectResponse>> cVar) {
        return this.customizedEffectRepository.H(str, cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.b
    public Object g(String str, String str2, CachePolicy.Type type, kotlin.coroutines.c<? super PredefinedEffect> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new LightingEffectsRepositoryImpl$getPredefined$2(this, str, str2, type, null), cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.b
    public Object h(String str, CachePolicy.Type type, kotlin.coroutines.c<? super CustomizedEffect> cVar) {
        return this.customizedEffectRepository.h(str, type, cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.b
    public Object i(CachePolicy.Type type, e eVar, kotlin.coroutines.c<? super List<? extends CustomizedEffect>> cVar) throws IOTRuntimeException {
        return kotlinx.coroutines.j.g(v0.b(), new LightingEffectsRepositoryImpl$listCustomized$2(this, type, eVar, null), cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.b
    public Object k(CachePolicy.Type type, kotlin.coroutines.c<? super List<? extends PredefinedEffectTemplate>> cVar) {
        return this.predefinedEffectsTemplateRepository.k(type, cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.b
    public Object l(CachePolicy.Type type, kotlin.coroutines.c<? super List<? extends PredefinedEffect>> cVar) throws IOTRuntimeException {
        return kotlinx.coroutines.j.g(v0.b(), new LightingEffectsRepositoryImpl$listPredefined$2(this, type, null), cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.b
    public Object m(CustomizedEffect customizedEffect, kotlin.coroutines.c<? super IOTResponse<CreateCustomizedEffectResponse>> cVar) {
        return this.customizedEffectRepository.C0(customizedEffect, cVar);
    }

    @Override // com.tplink.hellotp.data.lightingeffects.b
    public Object n(CustomizedEffect customizedEffect, kotlin.coroutines.c<? super IOTResponse<UpdateCustomizedEffectResponse>> cVar) {
        return this.customizedEffectRepository.K(customizedEffect, cVar);
    }
}
