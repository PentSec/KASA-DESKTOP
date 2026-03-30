package com.tplink.hellotp.features.lightingeffects.overview.customized;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: CustomizedEffectsSectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter$loadCustomizedEffects$1", f = "CustomizedEffectsSectionPresenter.kt", l = {50, 55}, m = "invokeSuspend")
final class CustomizedEffectsSectionPresenter$loadCustomizedEffects$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ List<LightingEffectItemViewModel> $existingModels;
    final /* synthetic */ w8.e $filter;
    final /* synthetic */ boolean $pickerMode;
    int label;
    final /* synthetic */ CustomizedEffectsSectionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomizedEffectsSectionPresenter$loadCustomizedEffects$1(CustomizedEffectsSectionPresenter customizedEffectsSectionPresenter, List<LightingEffectItemViewModel> list, boolean z11, w8.e eVar, kotlin.coroutines.c<? super CustomizedEffectsSectionPresenter$loadCustomizedEffects$1> cVar) {
        super(2, cVar);
        this.this$0 = customizedEffectsSectionPresenter;
        this.$existingModels = list;
        this.$pickerMode = z11;
        this.$filter = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CustomizedEffectsSectionPresenter$loadCustomizedEffects$1(this.this$0, this.$existingModels, this.$pickerMode, this.$filter, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b A[Catch: Exception -> 0x001e, TRY_LEAVE, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x000e, B:24:0x005f, B:26:0x006b, B:10:0x001a, B:18:0x0038, B:20:0x0045, B:21:0x004d, B:15:0x0023), top: B:33:0x0008 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            pf0.g.b(r10)     // Catch: java.lang.Exception -> L1e
            goto L5f
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1a:
            pf0.g.b(r10)     // Catch: java.lang.Exception -> L1e
            goto L38
        L1e:
            r10 = move-exception
            goto L74
        L20:
            pf0.g.b(r10)
            com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter r10 = r9.this$0     // Catch: java.lang.Exception -> L1e
            java.util.List<yh.a> r4 = r9.$existingModels     // Catch: java.lang.Exception -> L1e
            com.tplink.hellotp.util.cache.CachePolicy$Type r5 = com.tplink.hellotp.util.cache.CachePolicy.Type.CACHE_ONLY     // Catch: java.lang.Exception -> L1e
            boolean r6 = r9.$pickerMode     // Catch: java.lang.Exception -> L1e
            w8.e r7 = r9.$filter     // Catch: java.lang.Exception -> L1e
            r9.label = r3     // Catch: java.lang.Exception -> L1e
            r3 = r10
            r8 = r9
            java.lang.Object r10 = com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter.G8(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L1e
            if (r10 != r0) goto L38
            return r0
        L38:
            r4 = r10
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Exception -> L1e
            com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter r10 = r9.this$0     // Catch: java.lang.Exception -> L1e
            com.tplink.hellotp.ui.mvp.c r10 = r10.B8()     // Catch: java.lang.Exception -> L1e
            com.tplink.hellotp.features.lightingeffects.overview.customized.b r10 = (com.tplink.hellotp.features.lightingeffects.overview.customized.b) r10     // Catch: java.lang.Exception -> L1e
            if (r10 == 0) goto L4d
            com.tplink.hellotp.features.lightingeffects.overview.customized.d$b r1 = new com.tplink.hellotp.features.lightingeffects.overview.customized.d$b     // Catch: java.lang.Exception -> L1e
            r1.<init>(r4)     // Catch: java.lang.Exception -> L1e
            r10.rf(r1)     // Catch: java.lang.Exception -> L1e
        L4d:
            com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter r3 = r9.this$0     // Catch: java.lang.Exception -> L1e
            com.tplink.hellotp.util.cache.CachePolicy$Type r5 = com.tplink.hellotp.util.cache.CachePolicy.Type.NETWORK_FIRST     // Catch: java.lang.Exception -> L1e
            boolean r6 = r9.$pickerMode     // Catch: java.lang.Exception -> L1e
            w8.e r7 = r9.$filter     // Catch: java.lang.Exception -> L1e
            r9.label = r2     // Catch: java.lang.Exception -> L1e
            r8 = r9
            java.lang.Object r10 = com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter.G8(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L1e
            if (r10 != r0) goto L5f
            return r0
        L5f:
            java.util.List r10 = (java.util.List) r10     // Catch: java.lang.Exception -> L1e
            com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter r0 = r9.this$0     // Catch: java.lang.Exception -> L1e
            com.tplink.hellotp.ui.mvp.c r0 = r0.B8()     // Catch: java.lang.Exception -> L1e
            com.tplink.hellotp.features.lightingeffects.overview.customized.b r0 = (com.tplink.hellotp.features.lightingeffects.overview.customized.b) r0     // Catch: java.lang.Exception -> L1e
            if (r0 == 0) goto L93
            com.tplink.hellotp.features.lightingeffects.overview.customized.d$b r1 = new com.tplink.hellotp.features.lightingeffects.overview.customized.d$b     // Catch: java.lang.Exception -> L1e
            r1.<init>(r10)     // Catch: java.lang.Exception -> L1e
            r0.rf(r1)     // Catch: java.lang.Exception -> L1e
            goto L93
        L74:
            com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter$a r0 = com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter.INSTANCE
            java.lang.String r0 = r0.a()
            java.lang.String r1 = com.tplink.hellotp.util.r.d(r10)
            com.tplink.hellotp.util.r.b(r0, r1)
            com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter r0 = r9.this$0
            com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
            com.tplink.hellotp.features.lightingeffects.overview.customized.b r0 = (com.tplink.hellotp.features.lightingeffects.overview.customized.b) r0
            if (r0 == 0) goto L93
            com.tplink.hellotp.features.lightingeffects.overview.customized.d$f r1 = new com.tplink.hellotp.features.lightingeffects.overview.customized.d$f
            r1.<init>(r10)
            r0.rf(r1)
        L93:
            pf0.j r10 = pf0.j.f86523a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter$loadCustomizedEffects$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CustomizedEffectsSectionPresenter$loadCustomizedEffects$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
