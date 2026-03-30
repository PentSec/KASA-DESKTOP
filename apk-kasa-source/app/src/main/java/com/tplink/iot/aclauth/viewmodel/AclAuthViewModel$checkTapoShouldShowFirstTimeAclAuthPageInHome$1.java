package com.tplink.iot.aclauth.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: AclAuthViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.iot.aclauth.viewmodel.AclAuthViewModel$checkTapoShouldShowFirstTimeAclAuthPageInHome$1", f = "AclAuthViewModel.kt", l = {116, 122}, m = "invokeSuspend")
final class AclAuthViewModel$checkTapoShouldShowFirstTimeAclAuthPageInHome$1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    int label;
    final /* synthetic */ AclAuthViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AclAuthViewModel$checkTapoShouldShowFirstTimeAclAuthPageInHome$1(AclAuthViewModel aclAuthViewModel, c<? super AclAuthViewModel$checkTapoShouldShowFirstTimeAclAuthPageInHome$1> cVar) {
        super(2, cVar);
        this.this$0 = aclAuthViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new AclAuthViewModel$checkTapoShouldShowFirstTimeAclAuthPageInHome$1(this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008a A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:6:0x0011, B:23:0x0082, B:25:0x008a, B:26:0x008e, B:28:0x00b8, B:10:0x001d, B:18:0x0045, B:20:0x006a, B:29:0x00cb, B:31:0x00d1, B:15:0x0027), top: B:36:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:6:0x0011, B:23:0x0082, B:25:0x008a, B:26:0x008e, B:28:0x00b8, B:10:0x001d, B:18:0x0045, B:20:0x006a, B:29:0x00cb, B:31:0x00d1, B:15:0x0027), top: B:36:0x000b }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.aclauth.viewmodel.AclAuthViewModel$checkTapoShouldShowFirstTimeAclAuthPageInHome$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((AclAuthViewModel$checkTapoShouldShowFirstTimeAclAuthPageInHome$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
