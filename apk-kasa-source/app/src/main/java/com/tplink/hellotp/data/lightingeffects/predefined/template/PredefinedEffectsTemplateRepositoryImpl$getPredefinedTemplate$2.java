package com.tplink.hellotp.data.lightingeffects.predefined.template;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.lightingeffects.model.PredefinedEffectTemplate;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: PredefinedEffectsTemplateRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/lightingeffects/model/PredefinedEffectTemplate;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$getPredefinedTemplate$2", f = "PredefinedEffectsTemplateRepository.kt", l = {BR.previewCoverVisibility, BR.privacyPolicyChecked}, m = "invokeSuspend")
final class PredefinedEffectsTemplateRepositoryImpl$getPredefinedTemplate$2 extends SuspendLambda implements p<j0, c<? super PredefinedEffectTemplate>, Object> {
    final /* synthetic */ CachePolicy.Type $cachePolicyType;
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ PredefinedEffectsTemplateRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PredefinedEffectsTemplateRepositoryImpl$getPredefinedTemplate$2(PredefinedEffectsTemplateRepositoryImpl predefinedEffectsTemplateRepositoryImpl, String str, CachePolicy.Type type, c<? super PredefinedEffectsTemplateRepositoryImpl$getPredefinedTemplate$2> cVar) {
        super(2, cVar);
        this.this$0 = predefinedEffectsTemplateRepositoryImpl;
        this.$id = str;
        this.$cachePolicyType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new PredefinedEffectsTemplateRepositoryImpl$getPredefinedTemplate$2(this.this$0, this.$id, this.$cachePolicyType, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00fa A[Catch: Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:6:0x000f, B:45:0x00f4, B:47:0x00fa, B:10:0x001c, B:18:0x0033, B:21:0x0049, B:23:0x0055, B:25:0x0067, B:28:0x0073, B:42:0x00eb, B:29:0x0083, B:30:0x008f, B:32:0x0093, B:34:0x009c, B:35:0x00b3, B:37:0x00bd, B:38:0x00cc, B:40:0x00d2, B:41:0x00dd, B:50:0x0102, B:51:0x0107, B:15:0x0026), top: B:54:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0101 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$getPredefinedTemplate$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super PredefinedEffectTemplate> cVar) {
        return ((PredefinedEffectsTemplateRepositoryImpl$getPredefinedTemplate$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
