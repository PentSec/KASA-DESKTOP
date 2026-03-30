package com.tplink.iot.aclauth.viewmodel;

import androidx.databinding.library.baseAdapters.BR;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: AclAuthViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.iot.aclauth.viewmodel.AclAuthViewModel", f = "AclAuthViewModel.kt", l = {BR.viewListener}, m = "getOtherBrandThings")
final class AclAuthViewModel$getOtherBrandThings$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AclAuthViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AclAuthViewModel$getOtherBrandThings$1(AclAuthViewModel aclAuthViewModel, c<? super AclAuthViewModel$getOtherBrandThings$1> cVar) {
        super(cVar);
        this.this$0 = aclAuthViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.K(this);
    }
}
