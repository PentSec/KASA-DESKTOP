package com.tplink.iot.devices.lightstrip.lightingeffect.fromkasa;

import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.lightingeffects.impl.ExpandLightingEffectRequest;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightingEffectType.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/lightingeffect/fromkasa/LightingEffectType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PREDEFINED", "CUSTOM", EventConstants.Device.NAME_UNKNOWN, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum LightingEffectType {
    PREDEFINED(ExpandLightingEffectRequest.PREDEFINED),
    CUSTOM("custom"),
    UNKNOWN("unknown");

    private final String value;

    LightingEffectType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
