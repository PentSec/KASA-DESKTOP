package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter", f = "CreateEditColorPaintingEffectPresenter.kt", l = {353, 302, StatusLine.HTTP_TEMP_REDIRECT}, m = "previewSegment")
final class CreateEditColorPaintingEffectPresenter$previewSegment$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CreateEditColorPaintingEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditColorPaintingEffectPresenter$previewSegment$1(CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter, kotlin.coroutines.c<? super CreateEditColorPaintingEffectPresenter$previewSegment$1> cVar) {
        super(cVar);
        this.this$0 = createEditColorPaintingEffectPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f9(null, null, this);
    }
}
