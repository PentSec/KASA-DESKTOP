package com.tplink.hellotp.features.lightingeffects.createedit.setname;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SetEffectNamePresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter$changeName$1", f = "SetEffectNamePresenter.kt", l = {39, 42}, m = "invokeSuspend")
final class SetEffectNamePresenter$changeName$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ String $currentName;
    final /* synthetic */ CustomEffectViewModelData $data;
    final /* synthetic */ boolean $editMode;
    int label;
    final /* synthetic */ SetEffectNamePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SetEffectNamePresenter$changeName$1(CustomEffectViewModelData customEffectViewModelData, boolean z11, String str, SetEffectNamePresenter setEffectNamePresenter, kotlin.coroutines.c<? super SetEffectNamePresenter$changeName$1> cVar) {
        super(2, cVar);
        this.$data = customEffectViewModelData;
        this.$editMode = z11;
        this.$currentName = str;
        this.this$0 = setEffectNamePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SetEffectNamePresenter$changeName$1(this.$data, this.$editMode, this.$currentName, this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            pf0.g.b(r11)
            goto L6c
        L12:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1a:
            pf0.g.b(r11)
            goto L44
        L1e:
            pf0.g.b(r11)
            com.tplink.hellotp.domain.lightingeffects.createedit.a r11 = r10.$data
            java.lang.String r6 = r11.getName()
            boolean r11 = r10.$editMode
            if (r11 == 0) goto L59
            java.lang.String r11 = r10.$currentName
            boolean r11 = android.text.TextUtils.isEmpty(r11)
            if (r11 != 0) goto L59
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter r11 = r10.this$0
            com.tplink.hellotp.domain.lightingeffects.createedit.c r11 = com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter.E8(r11)
            java.lang.String r1 = r10.$currentName
            r10.label = r3
            java.lang.Object r11 = r11.P(r1, r6, r10)
            if (r11 != r0) goto L44
            return r0
        L44:
            java.lang.String r11 = (java.lang.String) r11
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter r0 = r10.this$0
            com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
            com.tplink.hellotp.features.lightingeffects.createedit.setname.c r0 = (com.tplink.hellotp.features.lightingeffects.createedit.setname.c) r0
            if (r0 == 0) goto L80
            com.tplink.hellotp.features.lightingeffects.createedit.setname.d$a r1 = new com.tplink.hellotp.features.lightingeffects.createedit.setname.d$a
            r1.<init>(r11)
            r0.Xc(r1)
            goto L80
        L59:
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter r11 = r10.this$0
            com.tplink.hellotp.domain.lightingeffects.createedit.c r4 = com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter.E8(r11)
            r5 = 0
            r8 = 1
            r9 = 0
            r10.label = r2
            r7 = r10
            java.lang.Object r11 = com.tplink.hellotp.domain.lightingeffects.createedit.c.a.a(r4, r5, r6, r7, r8, r9)
            if (r11 != r0) goto L6c
            return r0
        L6c:
            java.lang.String r11 = (java.lang.String) r11
            com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter r0 = r10.this$0
            com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
            com.tplink.hellotp.features.lightingeffects.createedit.setname.c r0 = (com.tplink.hellotp.features.lightingeffects.createedit.setname.c) r0
            if (r0 == 0) goto L80
            com.tplink.hellotp.features.lightingeffects.createedit.setname.d$a r1 = new com.tplink.hellotp.features.lightingeffects.createedit.setname.d$a
            r1.<init>(r11)
            r0.Xc(r1)
        L80:
            pf0.j r11 = pf0.j.f86523a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNamePresenter$changeName$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((SetEffectNamePresenter$changeName$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
