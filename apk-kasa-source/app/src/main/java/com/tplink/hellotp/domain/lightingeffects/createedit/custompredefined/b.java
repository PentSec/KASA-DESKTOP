package com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;

/* JADX INFO: compiled from: SaveCustomPredefinedEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/custompredefined/b;", "Lv8/b;", "", "effectId", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "inputData", "", "editMode", "Lcom/tplinkra/iot/IOTResponse;", "d", "(Ljava/lang/String;Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends v8.b {
    Object d(String str, CustomEffectViewModelData customEffectViewModelData, boolean z11, c<? super IOTResponse<?>> cVar);
}
