package com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.domain.templating.input.PredefinedEffectsTemplateInput;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import com.tplinkra.lightingeffects.model.LightingEffectMeta;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: SaveCustomPredefinedEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001&B\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b#\u0010$J)\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\nJ \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J/\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/custompredefined/SaveCustomPredefinedEffectInteractorImpl;", "Lv8/a;", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/custompredefined/b;", "", "effectId", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/lightingeffects/impl/UpdateCustomizedEffectResponse;", "S0", "(Ljava/lang/String;Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/lightingeffects/impl/CreateCustomizedEffectResponse;", "Q0", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "effect", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lcom/tplink/hellotp/domain/templating/input/PredefinedEffectsTemplateInput;", "inputData", "Lpf0/j;", "R0", "Lkotlinx/coroutines/j0;", "scope", "c", "", "editMode", "d", "(Ljava/lang/String;Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/hellotp/data/lightingeffects/b;", "l", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lx8/a;", "m", "Lx8/a;", "templateProcessor", "<init>", "(Lcom/tplink/hellotp/data/lightingeffects/b;Lx8/a;)V", "n", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SaveCustomPredefinedEffectInteractorImpl extends v8.a implements b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f11391o;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final x8.a templateProcessor;

    static {
        String simpleName = SaveCustomPredefinedEffectInteractorImpl.class.getSimpleName();
        j.g(simpleName, "SaveCustomPredefinedEffe…pl::class.java.simpleName");
        f11391o = simpleName;
    }

    public SaveCustomPredefinedEffectInteractorImpl(com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, x8.a templateProcessor) {
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(templateProcessor, "templateProcessor");
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.templateProcessor = templateProcessor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Q0(java.lang.String r7, com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData r8, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<com.tplinkra.lightingeffects.impl.CreateCustomizedEffectResponse>> r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl$createEffect$1
            if (r0 == 0) goto L13
            r0 = r9
            com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl$createEffect$1 r0 = (com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl$createEffect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl$createEffect$1 r0 = new com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl$createEffect$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            pf0.g.b(r9)
            goto L88
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$2
            r8 = r7
            com.tplink.hellotp.domain.lightingeffects.createedit.a r8 = (com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData) r8
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl r2 = (com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl) r2
            pf0.g.b(r9)
            goto L5c
        L45:
            pf0.g.b(r9)
            com.tplink.hellotp.data.lightingeffects.b r9 = r6.lightingEffectsRepository
            com.tplink.hellotp.util.cache.CachePolicy$Type r2 = com.tplink.hellotp.util.cache.CachePolicy.Type.CACHE_FIRST
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r9 = r9.f(r7, r2, r0)
            if (r9 != r1) goto L5b
            return r1
        L5b:
            r2 = r6
        L5c:
            com.tplinkra.lightingeffects.model.PredefinedEffectTemplate r9 = (com.tplinkra.lightingeffects.model.PredefinedEffectTemplate) r9
            com.tplink.hellotp.domain.templating.input.PredefinedEffectsTemplateInput r4 = com.tplink.hellotp.domain.lightingeffects.createedit.b.b(r8)
            if (r9 == 0) goto L89
            x8.a r5 = r2.templateProcessor
            com.tplinkra.lightingeffects.model.CustomizedEffect r9 = r5.a(r9, r4)
            if (r9 == 0) goto L89
            java.lang.String r8 = r8.getName()
            r2.R0(r9, r8, r4)
            r9.setPredefinedEffectId(r7)
            com.tplink.hellotp.data.lightingeffects.b r7 = r2.lightingEffectsRepository
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r9 = r7.m(r9, r0)
            if (r9 != r1) goto L88
            return r1
        L88:
            return r9
        L89:
            com.tplinkra.lightingeffects.impl.CreateCustomizedEffectRequest r7 = new com.tplinkra.lightingeffects.impl.CreateCustomizedEffectRequest
            r7.<init>()
            com.tplinkra.iot.IOTRequest$RequestBuilder r8 = com.tplinkra.iot.IOTRequest.builder()
            com.tplinkra.iot.IOTRequest$RequestBuilder r7 = r8.request(r7)
            com.tplinkra.iot.IOTRequest r7 = r7.build()
            com.tplinkra.iot.exceptions.InvalidRequestException r8 = new com.tplinkra.iot.exceptions.InvalidRequestException
            java.lang.String r9 = "Could not compile effect"
            r8.<init>(r9)
            com.tplinkra.iot.IOTResponse r7 = r7.clone(r8)
            java.lang.String r8 = "iotRequest.clone(Invalid…uld not compile effect\"))"
            kotlin.jvm.internal.j.g(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl.Q0(java.lang.String, com.tplink.hellotp.domain.lightingeffects.createedit.a, kotlin.coroutines.c):java.lang.Object");
    }

    private final void R0(CustomizedEffect customizedEffect, String str, PredefinedEffectsTemplateInput predefinedEffectsTemplateInput) {
        customizedEffect.setMeta(LightingEffectMeta.builder().alias(str).build());
        customizedEffect.setTemplateInput(JsonUtils.q(predefinedEffectsTemplateInput));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object S0(java.lang.String r12, com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData r13, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<com.tplinkra.lightingeffects.impl.UpdateCustomizedEffectResponse>> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl.S0(java.lang.String, com.tplink.hellotp.domain.lightingeffects.createedit.a, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.lightingEffectsRepository.c(scope);
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.b
    public Object d(String str, CustomEffectViewModelData customEffectViewModelData, boolean z11, c<? super IOTResponse<?>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SaveCustomPredefinedEffectInteractorImpl$execute$2(z11, this, str, customEffectViewModelData, null), cVar);
    }
}
