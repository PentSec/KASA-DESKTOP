package com.tplink.iot.devices.lightstrip.view.effects;

import com.tplink.iot.devices.lightstrip.lightingeffect.common.KasaLightState;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaLightStripUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J-\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/e0;", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/common/KasaLightState;", "lightState", "", "a", "", "hue", "saturation", DefaultStatesBean.KEY_BRIGHTNESS, "b", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Z", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f40416a = new e0();

    private e0() {
    }

    public static final boolean a(KasaLightState lightState) {
        Integer saturation;
        Integer brightness;
        kotlin.jvm.internal.j.h(lightState, "lightState");
        Integer hue = lightState.getHue();
        return hue != null && hue.intValue() == 0 && (saturation = lightState.getSaturation()) != null && saturation.intValue() == 0 && (brightness = lightState.getBrightness()) != null && brightness.intValue() == 0;
    }

    public static final boolean b(Integer hue, Integer saturation, Integer brightness) {
        return hue != null && hue.intValue() == 0 && saturation != null && saturation.intValue() == 0 && brightness != null && brightness.intValue() == 0;
    }
}
