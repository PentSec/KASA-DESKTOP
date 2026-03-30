package com.tplink.hellotp.features.home.startup;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: HomeStartupModalPromptRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Landroid/app/Activity;", "activity", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.home.startup.HomeStartupModalPromptRegistry$getRegisteredModals$3", f = "HomeStartupModalPromptRegistry.kt", l = {}, m = "invokeSuspend")
final class HomeStartupModalPromptRegistry$getRegisteredModals$3 extends SuspendLambda implements p<Activity, c<? super j>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeStartupModalPromptRegistry this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeStartupModalPromptRegistry$getRegisteredModals$3(HomeStartupModalPromptRegistry homeStartupModalPromptRegistry, c<? super HomeStartupModalPromptRegistry$getRegisteredModals$3> cVar) {
        super(2, cVar);
        this.this$0 = homeStartupModalPromptRegistry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        HomeStartupModalPromptRegistry$getRegisteredModals$3 homeStartupModalPromptRegistry$getRegisteredModals$3 = new HomeStartupModalPromptRegistry$getRegisteredModals$3(this.this$0, cVar);
        homeStartupModalPromptRegistry$getRegisteredModals$3.L$0 = obj;
        return homeStartupModalPromptRegistry$getRegisteredModals$3;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(Activity activity, c<? super j> cVar) {
        return ((HomeStartupModalPromptRegistry$getRegisteredModals$3) create(activity, cVar)).invokeSuspend(j.f86523a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        this.this$0.V0((Activity) this.L$0);
        return j.f86523a;
    }
}
