package com.tplink.iot.aclauth.view;

import com.tplink.iot.aclauth.utils.AclAuthUtilsKt;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;
import yf0.p;

/* JADX INFO: compiled from: AclAuthSuccessFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.aclauth.view.AclAuthSuccessFragment$setupDeviceListView$1", f = "AclAuthSuccessFragment.kt", l = {43}, m = "invokeSuspend")
final class AclAuthSuccessFragment$setupDeviceListView$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    int label;
    final /* synthetic */ AclAuthSuccessFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AclAuthSuccessFragment$setupDeviceListView$1(AclAuthSuccessFragment aclAuthSuccessFragment, kotlin.coroutines.c<? super AclAuthSuccessFragment$setupDeviceListView$1> cVar) {
        super(2, cVar);
        this.this$0 = aclAuthSuccessFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new AclAuthSuccessFragment$setupDeviceListView$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            pf0.g.b(obj);
            TPCircleProgressBar invokeSuspend$lambda$0 = AclAuthSuccessFragment.pd(this.this$0).f31137b;
            kotlin.jvm.internal.j.g(invokeSuspend$lambda$0, "invokeSuspend$lambda$0");
            invokeSuspend$lambda$0.setVisibility(0);
            invokeSuspend$lambda$0.h();
            CoroutineDispatcher coroutineDispatcherB = v0.b();
            AclAuthSuccessFragment$setupDeviceListView$1$pageListResult$1 aclAuthSuccessFragment$setupDeviceListView$1$pageListResult$1 = new AclAuthSuccessFragment$setupDeviceListView$1$pageListResult$1(this.this$0, null);
            this.label = 1;
            obj = kotlinx.coroutines.j.g(coroutineDispatcherB, aclAuthSuccessFragment$setupDeviceListView$1$pageListResult$1, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pf0.g.b(obj);
        }
        TPCircleProgressBar invokeSuspend$lambda$1 = AclAuthSuccessFragment.pd(this.this$0).f31137b;
        kotlin.jvm.internal.j.g(invokeSuspend$lambda$1, "invokeSuspend$lambda$1");
        invokeSuspend$lambda$1.setVisibility(8);
        invokeSuspend$lambda$1.i();
        List data = ((PageListResult) obj).getData();
        if (data == null) {
            data = r.i();
        }
        this.this$0.sd().q(AclAuthUtilsKt.g(data));
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((AclAuthSuccessFragment$setupDeviceListView$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
