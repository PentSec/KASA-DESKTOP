package com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting;

import com.tplinkra.iot.devices.common.LightState;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CompareColorPaintingSegmentsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JU\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u00060\rj\u0002`\u000e0\f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH¦@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/a;", "Lv8/b;", "", "lengthToCompare", "", "Lcom/tplinkra/iot/devices/common/LightState;", "userSelections", "", "effectId", "defaultPaintValue", "", "editMode", "Lko/b;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "y", "(ILjava/util/List;Ljava/lang/String;Lcom/tplinkra/iot/devices/common/LightState;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends v8.b {
    Object y(int i11, List<? extends LightState> list, String str, LightState lightState, boolean z11, kotlin.coroutines.c<? super ko.b<Boolean, Exception>> cVar);
}
