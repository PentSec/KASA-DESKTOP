package com.tplink.hellotp.data.lightingeffects.custom;

import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.lightingeffects.impl.CreateCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.DeleteCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.UpdateCustomizedEffectResponse;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import java.util.List;
import kotlin.Metadata;
import pf0.j;
import w8.e;

/* JADX INFO: compiled from: CustomizedEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f2\u0006\u0010\u000e\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0012J!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u000b\u001a\u00020\nH¦@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0018H¦@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/custom/c;", "Ll8/b;", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "Lw8/e;", "filter", "", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "i", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lw8/e;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "id", "h", "(Ljava/lang/String;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "effect", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/lightingeffects/impl/CreateCustomizedEffectResponse;", "C0", "(Lcom/tplinkra/lightingeffects/model/CustomizedEffect;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/lightingeffects/impl/UpdateCustomizedEffectResponse;", "K", "Lcom/tplinkra/lightingeffects/impl/DeleteCustomizedEffectResponse;", "H", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lpf0/j;", "a", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends l8.b {
    Object C0(CustomizedEffect customizedEffect, kotlin.coroutines.c<? super IOTResponse<CreateCustomizedEffectResponse>> cVar);

    Object H(String str, kotlin.coroutines.c<? super IOTResponse<DeleteCustomizedEffectResponse>> cVar);

    Object K(CustomizedEffect customizedEffect, kotlin.coroutines.c<? super IOTResponse<UpdateCustomizedEffectResponse>> cVar);

    Object a(kotlin.coroutines.c<? super j> cVar);

    Object h(String str, CachePolicy.Type type, kotlin.coroutines.c<? super CustomizedEffect> cVar);

    Object i(CachePolicy.Type type, e eVar, kotlin.coroutines.c<? super List<? extends CustomizedEffect>> cVar);
}
