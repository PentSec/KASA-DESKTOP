package com.tplink.hellotp.domain.lightingeffects;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectResponse;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ApplyLightingEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/lightingeffects/impl/ExecuteLightingEffectResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.lightingeffects.ApplyLightingEffectInteractorImpl$execute$4", f = "ApplyLightingEffectInteractor.kt", l = {116, BR.mainViewModel}, m = "invokeSuspend")
final class ApplyLightingEffectInteractorImpl$execute$4 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<ExecuteLightingEffectResponse>>, Object> {
    final /* synthetic */ String $context;
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ AbstractLightingEffect $lightingEffect;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ApplyLightingEffectInteractorImpl this$0;

    /* JADX INFO: compiled from: ApplyLightingEffectInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/lightingeffects/ApplyLightingEffectInteractorImpl$execute$4$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ApplyLightingEffectInteractorImpl$execute$4(DeviceContext deviceContext, ApplyLightingEffectInteractorImpl applyLightingEffectInteractorImpl, AbstractLightingEffect abstractLightingEffect, String str, kotlin.coroutines.c<? super ApplyLightingEffectInteractorImpl$execute$4> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.this$0 = applyLightingEffectInteractorImpl;
        this.$lightingEffect = abstractLightingEffect;
        this.$context = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ApplyLightingEffectInteractorImpl$execute$4(this.$deviceContext, this.this$0, this.$lightingEffect, this.$context, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0119  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.ApplyLightingEffectInteractorImpl$execute$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<ExecuteLightingEffectResponse>> cVar) {
        return ((ApplyLightingEffectInteractorImpl$execute$4) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
