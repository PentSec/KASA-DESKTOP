package cr;

import com.tplink.iot.devices.lightstrip.lightingeffect.common.KasaLightState;
import java.util.Comparator;

/* JADX INFO: compiled from: KasaLightStateComparator.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Comparator<KasaLightState> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(KasaLightState kasaLightState, KasaLightState kasaLightState2) {
        org.apache.commons.lang.builder.a aVar = new org.apache.commons.lang.builder.a();
        aVar.g(kasaLightState.getBrightness(), kasaLightState2.getBrightness()).g(kasaLightState.getColorTemperature(), kasaLightState2.getColorTemperature()).g(kasaLightState.getHue(), kasaLightState2.getHue()).g(kasaLightState.getSaturation(), kasaLightState2.getSaturation());
        return aVar.t();
    }
}
