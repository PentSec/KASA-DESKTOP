package com.tplink.hellotp.data.lightingeffects.predefined;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import java.util.List;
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

/* JADX INFO: compiled from: PredefinedEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/o0;", "", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$getListFromSource$2", f = "PredefinedEffectsRepository.kt", l = {}, m = "invokeSuspend")
final class PredefinedEffectsRepositoryImpl$getListFromSource$2 extends SuspendLambda implements l<c<? super o0<? extends List<? extends PredefinedEffect>>>, Object> {
    int label;
    final /* synthetic */ PredefinedEffectsRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$getListFromSource$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: PredefinedEffectsRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @d(c = "com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl$getListFromSource$2$1", f = "PredefinedEffectsRepository.kt", l = {BR.verifyClickListener}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, c<? super List<? extends PredefinedEffect>>, Object> {
        int label;
        final /* synthetic */ PredefinedEffectsRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PredefinedEffectsRepositoryImpl predefinedEffectsRepositoryImpl, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = predefinedEffectsRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final c<j> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.this$0, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i11 = this.label;
            if (i11 == 0) {
                g.b(obj);
                PredefinedEffectsRepositoryImpl predefinedEffectsRepositoryImpl = this.this$0;
                this.label = 1;
                obj = predefinedEffectsRepositoryImpl.c1(this);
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
        public final Object mo6invoke(j0 j0Var, c<? super List<? extends PredefinedEffect>> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PredefinedEffectsRepositoryImpl$getListFromSource$2(PredefinedEffectsRepositoryImpl predefinedEffectsRepositoryImpl, c<? super PredefinedEffectsRepositoryImpl$getListFromSource$2> cVar) {
        super(1, cVar);
        this.this$0 = predefinedEffectsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(c<?> cVar) {
        return new PredefinedEffectsRepositoryImpl$getListFromSource$2(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        return kotlinx.coroutines.l.b(this.this$0.L0(), v0.b(), null, new AnonymousClass1(this.this$0, null), 2, null);
    }

    @Override // yf0.l
    public final Object invoke(c<? super o0<? extends List<? extends PredefinedEffect>>> cVar) {
        return ((PredefinedEffectsRepositoryImpl$getListFromSource$2) create(cVar)).invokeSuspend(j.f86523a);
    }
}
