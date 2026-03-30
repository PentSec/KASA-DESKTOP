package com.tplink.hellotp.features.device.detail.light.preset;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: LightPresetSelectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$setPresetLightState$1", f = "LightPresetSelectionPresenter.kt", l = {83, 90}, m = "invokeSuspend")
final class LightPresetSelectionPresenter$setPresetLightState$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ LightState $newPresetLightState;
    int label;
    final /* synthetic */ LightPresetSelectionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightPresetSelectionPresenter$setPresetLightState$1(LightPresetSelectionPresenter lightPresetSelectionPresenter, DeviceContext deviceContext, LightState lightState, kotlin.coroutines.c<? super LightPresetSelectionPresenter$setPresetLightState$1> cVar) {
        super(2, cVar);
        this.this$0 = lightPresetSelectionPresenter;
        this.$deviceContext = deviceContext;
        this.$newPresetLightState = lightState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new LightPresetSelectionPresenter$setPresetLightState$1(this.this$0, this.$deviceContext, this.$newPresetLightState, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0091 A[Catch: all -> 0x00bb, Exception -> 0x00bf, TRY_LEAVE, TryCatch #4 {Exception -> 0x00bf, all -> 0x00bb, blocks: (B:29:0x0072, B:31:0x0091), top: B:63:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3 A[PHI: r0 r8
  0x00b3: PHI (r0v11 java.lang.Integer) = (r0v10 java.lang.Integer), (r0v25 java.lang.Integer) binds: [B:49:0x00ff, B:35:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00b3: PHI (r8v13 com.tplink.hellotp.features.device.detail.light.preset.c) = 
  (r8v11 com.tplink.hellotp.features.device.detail.light.preset.c)
  (r8v34 com.tplink.hellotp.features.device.detail.light.preset.c)
 binds: [B:49:0x00ff, B:35:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$setPresetLightState$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((LightPresetSelectionPresenter$setPresetLightState$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
