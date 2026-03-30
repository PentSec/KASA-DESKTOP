package com.tplink.hellotp.data.lightingeffects.predefined;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import pf0.j;

/* JADX INFO: compiled from: PredefinedEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\rH¦@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/predefined/a;", "Ll8/b;", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "l", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "id", AppMeasurementSdk.ConditionalUserProperty.NAME, "g", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lpf0/j;", "a", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends l8.b {
    Object a(c<? super j> cVar);

    Object g(String str, String str2, CachePolicy.Type type, c<? super PredefinedEffect> cVar);

    Object l(CachePolicy.Type type, c<? super List<? extends PredefinedEffect>> cVar) throws IOTRuntimeException;
}
