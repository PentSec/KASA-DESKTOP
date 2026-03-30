package com.tplink.hellotp.data.lightingeffects.predefined;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: PredefinedEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$getPredefined$2", f = "PredefinedEffectsRepository.kt", l = {BR.sendClickListener, BR.setting}, m = "invokeSuspend")
final class PredefinedEffectsRepositoryImpl$getPredefined$2 extends SuspendLambda implements p<j0, c<? super PredefinedEffect>, Object> {
    final /* synthetic */ CachePolicy.Type $cachePolicyType;
    final /* synthetic */ String $id;
    final /* synthetic */ String $name;
    int label;
    final /* synthetic */ PredefinedEffectsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PredefinedEffectsRepositoryImpl$getPredefined$2(PredefinedEffectsRepositoryImpl predefinedEffectsRepositoryImpl, String str, String str2, CachePolicy.Type type, c<? super PredefinedEffectsRepositoryImpl$getPredefined$2> cVar) {
        super(2, cVar);
        this.this$0 = predefinedEffectsRepositoryImpl;
        this.$id = str;
        this.$name = str2;
        this.$cachePolicyType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new PredefinedEffectsRepositoryImpl$getPredefined$2(this.this$0, this.$id, this.$name, this.$cachePolicyType, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00fc A[Catch: Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:6:0x000f, B:45:0x00f6, B:47:0x00fc, B:10:0x001c, B:18:0x0035, B:21:0x004b, B:23:0x0057, B:25:0x0069, B:28:0x0075, B:42:0x00ed, B:29:0x0085, B:30:0x0091, B:32:0x0095, B:34:0x009e, B:35:0x00b5, B:37:0x00bf, B:38:0x00ce, B:40:0x00d4, B:41:0x00df, B:50:0x0104, B:51:0x0109, B:15:0x0026), top: B:54:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$getPredefined$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super PredefinedEffect> cVar) {
        return ((PredefinedEffectsRepositoryImpl$getPredefined$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
