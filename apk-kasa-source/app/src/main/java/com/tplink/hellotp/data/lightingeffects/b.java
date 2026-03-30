package com.tplink.hellotp.data.lightingeffects;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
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
import kotlin.coroutines.c;
import pf0.j;
import w8.e;

/* JADX INFO: compiled from: LightingEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH¦@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0007J'\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0013J!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0017\u001a\u00020\u000fH¦@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\u0006\u0010\u0017\u001a\u00020\u000fH¦@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001bJ!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00182\u0006\u0010\t\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\u00020!H¦@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/b;", "Ll8/b;", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "l", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "id", AppMeasurementSdk.ConditionalUserProperty.NAME, "g", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lw8/e;", "filter", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "i", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lw8/e;Lkotlin/coroutines/c;)Ljava/lang/Object;", "h", "(Ljava/lang/String;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/lightingeffects/model/PredefinedEffectTemplate;", "k", "f", "effect", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/lightingeffects/impl/CreateCustomizedEffectResponse;", "m", "(Lcom/tplinkra/lightingeffects/model/CustomizedEffect;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/lightingeffects/impl/UpdateCustomizedEffectResponse;", "n", "Lcom/tplinkra/lightingeffects/impl/DeleteCustomizedEffectResponse;", "f0", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lpf0/j;", "a", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends l8.b {

    /* JADX INFO: compiled from: LightingEffectsRepository.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(b bVar, String str, CachePolicy.Type type, c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCustomized");
            }
            if ((i11 & 2) != 0) {
                type = CachePolicy.Type.CACHE_FIRST;
            }
            return bVar.h(str, type, cVar);
        }

        public static /* synthetic */ Object b(b bVar, String str, String str2, CachePolicy.Type type, c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPredefined");
            }
            if ((i11 & 4) != 0) {
                type = CachePolicy.Type.CACHE_FIRST;
            }
            return bVar.g(str, str2, type, cVar);
        }

        public static /* synthetic */ Object c(b bVar, CachePolicy.Type type, e eVar, c cVar, int i11, Object obj) throws IOTRuntimeException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listCustomized");
            }
            if ((i11 & 1) != 0) {
                type = CachePolicy.Type.CACHE_FIRST;
            }
            if ((i11 & 2) != 0) {
                eVar = null;
            }
            return bVar.i(type, eVar, cVar);
        }

        public static /* synthetic */ Object d(b bVar, CachePolicy.Type type, c cVar, int i11, Object obj) throws IOTRuntimeException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listPredefined");
            }
            if ((i11 & 1) != 0) {
                type = CachePolicy.Type.CACHE_FIRST;
            }
            return bVar.l(type, cVar);
        }
    }

    Object a(c<? super j> cVar);

    Object f(String str, CachePolicy.Type type, c<? super PredefinedEffectTemplate> cVar);

    Object f0(String str, c<? super IOTResponse<DeleteCustomizedEffectResponse>> cVar);

    Object g(String str, String str2, CachePolicy.Type type, c<? super PredefinedEffect> cVar);

    Object h(String str, CachePolicy.Type type, c<? super CustomizedEffect> cVar);

    Object i(CachePolicy.Type type, e eVar, c<? super List<? extends CustomizedEffect>> cVar) throws IOTRuntimeException;

    Object k(CachePolicy.Type type, c<? super List<? extends PredefinedEffectTemplate>> cVar) throws IOTRuntimeException;

    Object l(CachePolicy.Type type, c<? super List<? extends PredefinedEffect>> cVar) throws IOTRuntimeException;

    Object m(CustomizedEffect customizedEffect, c<? super IOTResponse<CreateCustomizedEffectResponse>> cVar);

    Object n(CustomizedEffect customizedEffect, c<? super IOTResponse<UpdateCustomizedEffectResponse>> cVar);
}
