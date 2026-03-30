package com.tplink.hellotp.features.home.startup;

import android.app.Activity;
import com.tplink.hellotp.util.r;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: HomeStartupModalPromptExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.home.startup.HomeStartupModalPromptExecutor$execute$1", f = "HomeStartupModalPromptExecutor.kt", l = {42}, m = "invokeSuspend")
final class HomeStartupModalPromptExecutor$execute$1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ j0 $scope;
    Object L$0;
    int label;
    final /* synthetic */ HomeStartupModalPromptExecutor this$0;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.home.startup.HomeStartupModalPromptExecutor$execute$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: HomeStartupModalPromptExecutor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @d(c = "com.tplink.hellotp.features.home.startup.HomeStartupModalPromptExecutor$execute$1$1", f = "HomeStartupModalPromptExecutor.kt", l = {43}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ p<Activity, c<? super j>, Object> $prompt;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(p<? super Activity, ? super c<? super j>, ? extends Object> pVar, Activity activity, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$prompt = pVar;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final c<j> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.$prompt, this.$activity, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = b.d();
            int i11 = this.label;
            if (i11 == 0) {
                g.b(obj);
                p<Activity, c<? super j>, Object> pVar = this.$prompt;
                Activity activity = this.$activity;
                this.label = 1;
                if (pVar.mo6invoke(activity, this) == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            return j.f86523a;
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeStartupModalPromptExecutor$execute$1(HomeStartupModalPromptExecutor homeStartupModalPromptExecutor, j0 j0Var, Activity activity, c<? super HomeStartupModalPromptExecutor$execute$1> cVar) {
        super(2, cVar);
        this.this$0 = homeStartupModalPromptExecutor;
        this.$scope = j0Var;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new HomeStartupModalPromptExecutor$execute$1(this.this$0, this.$scope, this.$activity, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Iterator<p<Activity, c<? super j>, Object>> it;
        HomeStartupModalPromptExecutor$execute$1 homeStartupModalPromptExecutor$execute$1;
        CoroutineDispatcher coroutineDispatcherB;
        AnonymousClass1 anonymousClass1;
        Object objD = b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            this.this$0.P0().c(this.$scope);
            it = this.this$0.P0().Q0().iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$0;
            try {
                g.b(obj);
            } catch (Exception e11) {
                r.b(HomeStartupModalPromptExecutor.f17787n, r.d(e11));
                homeStartupModalPromptExecutor$execute$1 = this;
                objD = objD;
                it = it;
            }
        }
        homeStartupModalPromptExecutor$execute$1 = this;
        while (it.hasNext()) {
            p<Activity, c<? super j>, Object> next = it.next();
            try {
                coroutineDispatcherB = v0.b();
                anonymousClass1 = new AnonymousClass1(next, homeStartupModalPromptExecutor$execute$1.$activity, null);
                homeStartupModalPromptExecutor$execute$1.L$0 = it;
                homeStartupModalPromptExecutor$execute$1.label = 1;
            } catch (Exception e12) {
                Object obj2 = objD;
                HomeStartupModalPromptExecutor$execute$1 homeStartupModalPromptExecutor$execute$12 = homeStartupModalPromptExecutor$execute$1;
                Iterator<p<Activity, c<? super j>, Object>> it2 = it;
                r.b(HomeStartupModalPromptExecutor.f17787n, r.d(e12));
                homeStartupModalPromptExecutor$execute$1 = homeStartupModalPromptExecutor$execute$12;
                objD = obj2;
                it = it2;
            }
            if (kotlinx.coroutines.j.g(coroutineDispatcherB, anonymousClass1, homeStartupModalPromptExecutor$execute$1) == objD) {
                return objD;
            }
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((HomeStartupModalPromptExecutor$execute$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
