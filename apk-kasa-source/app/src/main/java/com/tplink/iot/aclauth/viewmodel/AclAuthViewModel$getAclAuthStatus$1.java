package com.tplink.iot.aclauth.viewmodel;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthStatusResult;
import g80.l;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.rx2.RxAwaitKt;
import pf0.g;
import pf0.j;
import yf0.p;
import ze0.q;

/* JADX INFO: compiled from: AclAuthViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.iot.aclauth.viewmodel.AclAuthViewModel$getAclAuthStatus$1", f = "AclAuthViewModel.kt", l = {BR.onBoardingViewModel}, m = "invokeSuspend")
final class AclAuthViewModel$getAclAuthStatus$1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    int label;
    final /* synthetic */ AclAuthViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AclAuthViewModel$getAclAuthStatus$1(AclAuthViewModel aclAuthViewModel, c<? super AclAuthViewModel$getAclAuthStatus$1> cVar) {
        super(2, cVar);
        this.this$0 = aclAuthViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new AclAuthViewModel$getAclAuthStatus$1(this.this$0, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                g.b(obj);
                this.this$0.mAclAuthLoadingLiveData.setValue(kotlin.coroutines.jvm.internal.a.a(true));
                q<AclAuthStatusResult> qVarS = this.this$0.G().s();
                kotlin.jvm.internal.j.g(qVarS, "mAclAuthRepository.aclAuthStatus");
                this.label = 1;
                obj = RxAwaitKt.b(qVarS, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            qb0.a.d("AclAuthLog", "getAclAuthStatus status: " + l.h((AclAuthStatusResult) obj));
        } finally {
            try {
            } catch (Throwable th2) {
            }
        }
        this.this$0.mAclAuthLoadingLiveData.setValue(kotlin.coroutines.jvm.internal.a.a(false));
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((AclAuthViewModel$getAclAuthStatus$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
