package com.tplink.hellotp.data.colorpreset;

import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.model.ColorPreset;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import l8.b;

/* JADX INFO: compiled from: ColorPresetRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/data/colorpreset/a;", "Ll8/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/model/ColorPreset;", "p0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends b {
    Object p0(DeviceContext deviceContext, c<? super List<ColorPreset>> cVar) throws IOTRuntimeException;
}
