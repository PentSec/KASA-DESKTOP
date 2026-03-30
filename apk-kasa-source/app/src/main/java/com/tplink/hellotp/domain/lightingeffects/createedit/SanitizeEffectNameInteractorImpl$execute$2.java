package com.tplink.hellotp.domain.lightingeffects.createedit;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j2;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SanitizeEffectNameInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.SanitizeEffectNameInteractorImpl$execute$2", f = "SanitizeEffectNameInteractor.kt", l = {39}, m = "invokeSuspend")
final class SanitizeEffectNameInteractorImpl$execute$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super String>, Object> {
    final /* synthetic */ String $currentName;
    final /* synthetic */ String $desiredName;
    int label;
    final /* synthetic */ SanitizeEffectNameInteractorImpl this$0;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.lightingeffects.createedit.SanitizeEffectNameInteractorImpl$execute$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: SanitizeEffectNameInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.SanitizeEffectNameInteractorImpl$execute$2$1", f = "SanitizeEffectNameInteractor.kt", l = {40}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super String>, Object> {
        final /* synthetic */ String $currentName;
        final /* synthetic */ String $desiredName;
        int label;
        final /* synthetic */ SanitizeEffectNameInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SanitizeEffectNameInteractorImpl sanitizeEffectNameInteractorImpl, String str, String str2, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = sanitizeEffectNameInteractorImpl;
            this.$currentName = str;
            this.$desiredName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.this$0, this.$currentName, this.$desiredName, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i11 = this.label;
            if (i11 == 0) {
                g.b(obj);
                SanitizeEffectNameInteractorImpl sanitizeEffectNameInteractorImpl = this.this$0;
                String str = this.$currentName;
                this.label = 1;
                obj = sanitizeEffectNameInteractorImpl.S0(str, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            return this.this$0.T0(this.$desiredName, (List) obj);
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super String> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SanitizeEffectNameInteractorImpl$execute$2(SanitizeEffectNameInteractorImpl sanitizeEffectNameInteractorImpl, String str, String str2, kotlin.coroutines.c<? super SanitizeEffectNameInteractorImpl$execute$2> cVar) {
        super(2, cVar);
        this.this$0 = sanitizeEffectNameInteractorImpl;
        this.$currentName = str;
        this.$desiredName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SanitizeEffectNameInteractorImpl$execute$2(this.this$0, this.$currentName, this.$desiredName, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$currentName, this.$desiredName, null);
            this.label = 1;
            obj = j2.c(anonymousClass1, this);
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
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super String> cVar) {
        return ((SanitizeEffectNameInteractorImpl$execute$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
