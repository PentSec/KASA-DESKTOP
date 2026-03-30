package com.tplink.iot.kasadevices.kasatrv.view;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity", f = "KasaTRVKe110DetailActivity.kt", l = {800}, m = "processSubDeviceStates")
final class KasaTRVKe110DetailActivity$processSubDeviceStates$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ KasaTRVKe110DetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTRVKe110DetailActivity$processSubDeviceStates$1(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, kotlin.coroutines.c<? super KasaTRVKe110DetailActivity$processSubDeviceStates$1> cVar) {
        super(cVar);
        this.this$0 = kasaTRVKe110DetailActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Rj(null, false, false, false, this);
    }
}
