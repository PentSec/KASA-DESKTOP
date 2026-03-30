package com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: PreviewCustomPredefinedEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u001c\u001a\u00020\u0019\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\u0006\u0010$\u001a\u00020!¢\u0006\u0004\b%\u0010&J-\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J9\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/custompredefined/PreviewCustomPredefinedEffectInteractorImpl;", "Lv8/a;", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/custompredefined/a;", "", "effectId", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "", "editMode", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "R0", "(Ljava/lang/String;Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/lightingeffects/model/PredefinedEffectTemplate;", "S0", "(Ljava/lang/String;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/lightingeffects/impl/ExecuteLightingEffectResponse;", "B0", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/String;Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/hellotp/data/lightingeffects/b;", "l", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lx8/a;", "m", "Lx8/a;", "templateProcessor", "Lcom/tplink/hellotp/domain/lightingeffects/a;", "n", "Lcom/tplink/hellotp/domain/lightingeffects/a;", "applyLightingEffectInteractor", "<init>", "(Lcom/tplink/hellotp/data/lightingeffects/b;Lx8/a;Lcom/tplink/hellotp/domain/lightingeffects/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PreviewCustomPredefinedEffectInteractorImpl extends v8.a implements a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final x8.a templateProcessor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.a applyLightingEffectInteractor;

    public PreviewCustomPredefinedEffectInteractorImpl(com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, x8.a templateProcessor, com.tplink.hellotp.domain.lightingeffects.a applyLightingEffectInteractor) {
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(templateProcessor, "templateProcessor");
        j.h(applyLightingEffectInteractor, "applyLightingEffectInteractor");
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.templateProcessor = templateProcessor;
        this.applyLightingEffectInteractor = applyLightingEffectInteractor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object R0(java.lang.String r5, com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData r6, boolean r7, kotlin.coroutines.c<? super com.tplinkra.lightingeffects.model.CustomizedEffect> r8) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl$compileEffect$1
            if (r0 == 0) goto L13
            r0 = r8
            com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl$compileEffect$1 r0 = (com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl$compileEffect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl$compileEffect$1 r0 = new com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl$compileEffect$1
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r5 = r0.L$2
            r6 = r5
            com.tplink.hellotp.domain.lightingeffects.createedit.a r6 = (com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData) r6
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r7 = r0.L$0
            com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl r7 = (com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl) r7
            pf0.g.b(r8)
            goto L51
        L36:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3e:
            pf0.g.b(r8)
            r0.L$0 = r4
            r0.L$1 = r5
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r8 = r4.S0(r5, r7, r0)
            if (r8 != r1) goto L50
            return r1
        L50:
            r7 = r4
        L51:
            com.tplinkra.lightingeffects.model.PredefinedEffectTemplate r8 = (com.tplinkra.lightingeffects.model.PredefinedEffectTemplate) r8
            com.tplink.hellotp.domain.templating.input.PredefinedEffectsTemplateInput r6 = com.tplink.hellotp.domain.lightingeffects.createedit.b.b(r6)
            if (r8 == 0) goto L65
            x8.a r7 = r7.templateProcessor
            com.tplinkra.lightingeffects.model.CustomizedEffect r6 = r7.a(r8, r6)
            if (r6 == 0) goto L64
            r6.setPredefinedEffectId(r5)
        L64:
            return r6
        L65:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl.R0(java.lang.String, com.tplink.hellotp.domain.lightingeffects.createedit.a, boolean, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object S0(java.lang.String r7, boolean r8, kotlin.coroutines.c<? super com.tplinkra.lightingeffects.model.PredefinedEffectTemplate> r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl$resolveTemplate$1
            if (r0 == 0) goto L13
            r0 = r9
            com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl$resolveTemplate$1 r0 = (com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl$resolveTemplate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl$resolveTemplate$1 r0 = new com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl$resolveTemplate$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            pf0.g.b(r9)
            goto L84
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            pf0.g.b(r9)
            goto L75
        L3b:
            java.lang.Object r7 = r0.L$0
            com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl r7 = (com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl) r7
            pf0.g.b(r9)
            goto L58
        L43:
            pf0.g.b(r9)
            if (r8 == 0) goto L77
            com.tplink.hellotp.data.lightingeffects.b r8 = r6.lightingEffectsRepository
            com.tplink.hellotp.util.cache.CachePolicy$Type r9 = com.tplink.hellotp.util.cache.CachePolicy.Type.CACHE_FIRST
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r9 = r8.h(r7, r9, r0)
            if (r9 != r1) goto L57
            return r1
        L57:
            r7 = r6
        L58:
            com.tplinkra.lightingeffects.model.CustomizedEffect r9 = (com.tplinkra.lightingeffects.model.CustomizedEffect) r9
            r8 = 0
            if (r9 == 0) goto L76
            com.tplink.hellotp.data.lightingeffects.b r7 = r7.lightingEffectsRepository
            java.lang.String r9 = r9.getPredefinedEffectId()
            java.lang.String r2 = "it.predefinedEffectId"
            kotlin.jvm.internal.j.g(r9, r2)
            com.tplink.hellotp.util.cache.CachePolicy$Type r2 = com.tplink.hellotp.util.cache.CachePolicy.Type.CACHE_FIRST
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r7.f(r9, r2, r0)
            if (r9 != r1) goto L75
            return r1
        L75:
            return r9
        L76:
            return r8
        L77:
            com.tplink.hellotp.data.lightingeffects.b r8 = r6.lightingEffectsRepository
            com.tplink.hellotp.util.cache.CachePolicy$Type r9 = com.tplink.hellotp.util.cache.CachePolicy.Type.CACHE_FIRST
            r0.label = r3
            java.lang.Object r9 = r8.f(r7, r9, r0)
            if (r9 != r1) goto L84
            return r1
        L84:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl.S0(java.lang.String, boolean, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.a
    public Object B0(DeviceContext deviceContext, String str, CustomEffectViewModelData customEffectViewModelData, boolean z11, c<? super IOTResponse<ExecuteLightingEffectResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new PreviewCustomPredefinedEffectInteractorImpl$execute$2(this, str, customEffectViewModelData, z11, deviceContext, null), cVar);
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.lightingEffectsRepository.c(scope);
        this.applyLightingEffectInteractor.c(scope);
    }
}
