package com.tplink.hellotp.features.kasacare.freestoragepopup;

import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareFreeOfferingLimitPopupPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.kasacare.freestoragepopup.KasaCareFreeOfferingLimitPopupPresenter$loadFreeOfferingInfo$1", f = "KasaCareFreeOfferingLimitPopupPresenter.kt", l = {49, 53}, m = "invokeSuspend")
final class KasaCareFreeOfferingLimitPopupPresenter$loadFreeOfferingInfo$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ List<DeviceContext> $devices;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ KasaCareFreeOfferingLimitPopupPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    KasaCareFreeOfferingLimitPopupPresenter$loadFreeOfferingInfo$1(KasaCareFreeOfferingLimitPopupPresenter kasaCareFreeOfferingLimitPopupPresenter, List<? extends DeviceContext> list, kotlin.coroutines.c<? super KasaCareFreeOfferingLimitPopupPresenter$loadFreeOfferingInfo$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaCareFreeOfferingLimitPopupPresenter;
        this.$devices = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareFreeOfferingLimitPopupPresenter$loadFreeOfferingInfo$1(this.this$0, this.$devices, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0152  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0095 -> B:20:0x009a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.kasacare.freestoragepopup.KasaCareFreeOfferingLimitPopupPresenter$loadFreeOfferingInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((KasaCareFreeOfferingLimitPopupPresenter$loadFreeOfferingInfo$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
