package com.tplink.hellotp.features.lightingeffects.createedit.base;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CreateEditCustomEffectCommonPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/b;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter$deleteEffect$1", f = "CreateEditCustomEffectCommonPresenter.kt", l = {60, 63}, m = "invokeSuspend")
final class CreateEditCustomEffectCommonPresenter$deleteEffect$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ String $effectId;
    int label;
    final /* synthetic */ CreateEditCustomEffectCommonPresenter<V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditCustomEffectCommonPresenter$deleteEffect$1(CreateEditCustomEffectCommonPresenter<V> createEditCustomEffectCommonPresenter, DeviceContext deviceContext, String str, kotlin.coroutines.c<? super CreateEditCustomEffectCommonPresenter$deleteEffect$1> cVar) {
        super(2, cVar);
        this.this$0 = createEditCustomEffectCommonPresenter;
        this.$deviceContext = deviceContext;
        this.$effectId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CreateEditCustomEffectCommonPresenter$deleteEffect$1(this.this$0, this.$deviceContext, this.$effectId, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0071 A[Catch: all -> 0x001f, Exception -> 0x0022, TRY_LEAVE, TryCatch #0 {Exception -> 0x0022, blocks: (B:6:0x000f, B:28:0x0062, B:30:0x0071, B:10:0x001b, B:20:0x0036, B:22:0x003e, B:24:0x0048, B:25:0x0051, B:17:0x0027), top: B:47:0x0009, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter$deleteEffect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CreateEditCustomEffectCommonPresenter$deleteEffect$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
