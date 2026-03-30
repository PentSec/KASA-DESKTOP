package com.tplink.hellotp.data.kasacare;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplinkra.iot.UserContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import pf0.g;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: KasaCareRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/o0;", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$fromSource$2", f = "KasaCareRepository.kt", l = {}, m = "invokeSuspend")
final class KasaCareRepositoryImpl$fromSource$2 extends SuspendLambda implements l<kotlin.coroutines.c<? super o0<? extends KasaCarePlan>>, Object> {
    final /* synthetic */ UserContext $userContext;
    int label;
    final /* synthetic */ KasaCareRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$fromSource$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: KasaCareRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl$fromSource$2$1", f = "KasaCareRepository.kt", l = {BR.nightModeSetting}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super KasaCarePlan>, Object> {
        final /* synthetic */ UserContext $userContext;
        int label;
        final /* synthetic */ KasaCareRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(KasaCareRepositoryImpl kasaCareRepositoryImpl, UserContext userContext, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = kasaCareRepositoryImpl;
            this.$userContext = userContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.this$0, this.$userContext, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i11 = this.label;
            if (i11 == 0) {
                g.b(obj);
                KasaCareRepositoryImpl kasaCareRepositoryImpl = this.this$0;
                UserContext userContext = this.$userContext;
                this.label = 1;
                obj = kasaCareRepositoryImpl.e1(userContext, this);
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
        public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super KasaCarePlan> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareRepositoryImpl$fromSource$2(KasaCareRepositoryImpl kasaCareRepositoryImpl, UserContext userContext, kotlin.coroutines.c<? super KasaCareRepositoryImpl$fromSource$2> cVar) {
        super(1, cVar);
        this.this$0 = kasaCareRepositoryImpl;
        this.$userContext = userContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(kotlin.coroutines.c<?> cVar) {
        return new KasaCareRepositoryImpl$fromSource$2(this.this$0, this.$userContext, cVar);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ Object invoke(kotlin.coroutines.c<? super o0<? extends KasaCarePlan>> cVar) {
        return invoke2((kotlin.coroutines.c<? super o0<KasaCarePlan>>) cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        return kotlinx.coroutines.l.b(this.this$0.L0(), v0.b(), null, new AnonymousClass1(this.this$0, this.$userContext, null), 2, null);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(kotlin.coroutines.c<? super o0<KasaCarePlan>> cVar) {
        return ((KasaCareRepositoryImpl$fromSource$2) create(cVar)).invokeSuspend(j.f86523a);
    }
}
