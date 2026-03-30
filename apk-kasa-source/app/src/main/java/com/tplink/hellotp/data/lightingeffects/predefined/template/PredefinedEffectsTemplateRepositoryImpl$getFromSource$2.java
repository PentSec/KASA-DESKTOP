package com.tplink.hellotp.data.lightingeffects.predefined.template;

import com.tplinkra.lightingeffects.model.PredefinedEffectTemplate;
import ko.b;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import pf0.g;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: PredefinedEffectsTemplateRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u00010\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/o0;", "Lko/b;", "Lcom/tplinkra/lightingeffects/model/PredefinedEffectTemplate;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$getFromSource$2", f = "PredefinedEffectsTemplateRepository.kt", l = {}, m = "invokeSuspend")
final class PredefinedEffectsTemplateRepositoryImpl$getFromSource$2 extends SuspendLambda implements l<c<? super o0<? extends b<PredefinedEffectTemplate, Exception>>>, Object> {
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ PredefinedEffectsTemplateRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$getFromSource$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: PredefinedEffectsTemplateRepository.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lko/b;", "Lcom/tplinkra/lightingeffects/model/PredefinedEffectTemplate;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @d(c = "com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$getFromSource$2$1", f = "PredefinedEffectsTemplateRepository.kt", l = {180}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, c<? super b<PredefinedEffectTemplate, Exception>>, Object> {
        final /* synthetic */ String $id;
        int label;
        final /* synthetic */ PredefinedEffectsTemplateRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PredefinedEffectsTemplateRepositoryImpl predefinedEffectsTemplateRepositoryImpl, String str, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = predefinedEffectsTemplateRepositoryImpl;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final c<j> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.this$0, this.$id, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i11 = this.label;
            if (i11 == 0) {
                g.b(obj);
                PredefinedEffectsTemplateRepositoryImpl predefinedEffectsTemplateRepositoryImpl = this.this$0;
                String str = this.$id;
                this.label = 1;
                obj = predefinedEffectsTemplateRepositoryImpl.d1(str, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            return obj;
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, c<? super b<PredefinedEffectTemplate, Exception>> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PredefinedEffectsTemplateRepositoryImpl$getFromSource$2(PredefinedEffectsTemplateRepositoryImpl predefinedEffectsTemplateRepositoryImpl, String str, c<? super PredefinedEffectsTemplateRepositoryImpl$getFromSource$2> cVar) {
        super(1, cVar);
        this.this$0 = predefinedEffectsTemplateRepositoryImpl;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(c<?> cVar) {
        return new PredefinedEffectsTemplateRepositoryImpl$getFromSource$2(this.this$0, this.$id, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        return kotlinx.coroutines.l.b(this.this$0.L0(), v0.b(), null, new AnonymousClass1(this.this$0, this.$id, null), 2, null);
    }

    @Override // yf0.l
    public final Object invoke(c<? super o0<? extends b<PredefinedEffectTemplate, Exception>>> cVar) {
        return ((PredefinedEffectsTemplateRepositoryImpl$getFromSource$2) create(cVar)).invokeSuspend(j.f86523a);
    }
}
