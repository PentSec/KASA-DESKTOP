package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J2\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&J*\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u000bH&¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "effectId", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "Lcom/tplinkra/iot/devices/common/LightState;", "defaultPaintValue", "", "editMode", "Lpf0/j;", "b3", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSegment;", "colorPaintingSegment", "paintToolValue", "force", "s1", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends com.tplink.hellotp.features.lightingeffects.createedit.base.a<b> {
    void b3(DeviceContext deviceContext, String str, CustomEffectViewModelData customEffectViewModelData, LightState lightState, boolean z11);

    void s1(DeviceContext deviceContext, ColorPaintingSegment colorPaintingSegment, LightState lightState, boolean z11);
}
