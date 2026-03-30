package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import androidx.core.view.InputDeviceCompat;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter$loadEffectForEdit$1", f = "CreateEditColorPaintingEffectPresenter.kt", l = {252, InputDeviceCompat.SOURCE_KEYBOARD}, m = "invokeSuspend")
final class CreateEditColorPaintingEffectPresenter$loadEffectForEdit$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ String $effectId;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CreateEditColorPaintingEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditColorPaintingEffectPresenter$loadEffectForEdit$1(CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter, String str, kotlin.coroutines.c<? super CreateEditColorPaintingEffectPresenter$loadEffectForEdit$1> cVar) {
        super(2, cVar);
        this.this$0 = createEditColorPaintingEffectPresenter;
        this.$effectId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CreateEditColorPaintingEffectPresenter$loadEffectForEdit$1(this.this$0, this.$effectId, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0090 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0019, B:28:0x007a, B:30:0x0090, B:32:0x009e, B:11:0x0027, B:19:0x0046, B:21:0x004a, B:24:0x0052, B:16:0x0031), top: B:37:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e A[Catch: Exception -> 0x002b, TRY_LEAVE, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0019, B:28:0x007a, B:30:0x0090, B:32:0x009e, B:11:0x0027, B:19:0x0046, B:21:0x004a, B:24:0x0052, B:16:0x0031), top: B:37:0x0009 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter$loadEffectForEdit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CreateEditColorPaintingEffectPresenter$loadEffectForEdit$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
