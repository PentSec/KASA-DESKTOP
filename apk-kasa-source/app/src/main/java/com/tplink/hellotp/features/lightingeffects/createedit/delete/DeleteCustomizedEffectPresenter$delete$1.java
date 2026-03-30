package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import androidx.databinding.library.baseAdapters.BR;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: DeleteCustomizedEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$delete$1", f = "DeleteCustomizedEffectPresenter.kt", l = {BR.liveTagVisible, BR.macAddress, BR.mainViewModel, BR.maintenanceImgId}, m = "invokeSuspend")
final class DeleteCustomizedEffectPresenter$delete$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ String $deletedEffectId;
    final /* synthetic */ String $replacementEffectId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DeleteCustomizedEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeleteCustomizedEffectPresenter$delete$1(DeleteCustomizedEffectPresenter deleteCustomizedEffectPresenter, String str, String str2, kotlin.coroutines.c<? super DeleteCustomizedEffectPresenter$delete$1> cVar) {
        super(2, cVar);
        this.this$0 = deleteCustomizedEffectPresenter;
        this.$deletedEffectId = str;
        this.$replacementEffectId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DeleteCustomizedEffectPresenter$delete$1(this.this$0, this.$deletedEffectId, this.$replacementEffectId, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00be A[Catch: all -> 0x003b, Exception -> 0x003e, TRY_LEAVE, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x0015, B:41:0x00b2, B:43:0x00be, B:13:0x002a, B:38:0x0098, B:16:0x0033, B:34:0x007d, B:17:0x0037, B:27:0x0059, B:29:0x005d, B:30:0x006b, B:24:0x0044), top: B:60:0x000b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$delete$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((DeleteCustomizedEffectPresenter$delete$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
