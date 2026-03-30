package ae;

import com.tplinkra.iot.devices.common.LightState;
import java.util.Comparator;

/* JADX INFO: compiled from: LightStateComparator.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements Comparator<LightState> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(LightState lightState, LightState lightState2) {
        org.apache.commons.lang.builder.a aVar = new org.apache.commons.lang.builder.a();
        aVar.g(lightState.getBrightness(), lightState2.getBrightness()).g(lightState.getColorTemperature(), lightState2.getColorTemperature()).g(lightState.getHue(), lightState2.getHue()).g(lightState.getSaturation(), lightState2.getSaturation());
        return aVar.t();
    }
}
