package com.tplink.iot.aclauth.view;

import com.tplink.iot.aclauth.viewmodel.AclAuthViewModel;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;
import yf0.p;

/* JADX INFO: compiled from: AclAuthConfirmCancelFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.aclauth.view.AclAuthConfirmCancelFragment$setupDeviceListView$1", f = "AclAuthConfirmCancelFragment.kt", l = {59}, m = "invokeSuspend")
final class AclAuthConfirmCancelFragment$setupDeviceListView$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    int label;
    final /* synthetic */ AclAuthConfirmCancelFragment this$0;

    /* JADX INFO: renamed from: com.tplink.iot.aclauth.view.AclAuthConfirmCancelFragment$setupDeviceListView$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AclAuthConfirmCancelFragment.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplink/iot/cloud/bean/common/PageListResult;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.aclauth.view.AclAuthConfirmCancelFragment$setupDeviceListView$1$1", f = "AclAuthConfirmCancelFragment.kt", l = {60}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super PageListResult<ThingInfo>>, Object> {
        int label;
        final /* synthetic */ AclAuthConfirmCancelFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AclAuthConfirmCancelFragment aclAuthConfirmCancelFragment, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = aclAuthConfirmCancelFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.this$0, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i11 = this.label;
            if (i11 == 0) {
                pf0.g.b(obj);
                AclAuthViewModel aclAuthViewModelPd = this.this$0.pd();
                this.label = 1;
                obj = aclAuthViewModelPd.K(this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
            }
            return obj;
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super PageListResult<ThingInfo>> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AclAuthConfirmCancelFragment$setupDeviceListView$1(AclAuthConfirmCancelFragment aclAuthConfirmCancelFragment, kotlin.coroutines.c<? super AclAuthConfirmCancelFragment$setupDeviceListView$1> cVar) {
        super(2, cVar);
        this.this$0 = aclAuthConfirmCancelFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new AclAuthConfirmCancelFragment$setupDeviceListView$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            pf0.g.b(obj);
            this.this$0.getMBinding().f31107c.b();
            CoroutineDispatcher coroutineDispatcherB = v0.b();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (kotlinx.coroutines.j.g(coroutineDispatcherB, anonymousClass1, this) == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pf0.g.b(obj);
        }
        this.this$0.getMBinding().f31107c.a();
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((AclAuthConfirmCancelFragment$setupDeviceListView$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
