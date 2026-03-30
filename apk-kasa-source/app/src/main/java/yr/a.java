package yr;

import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaLightUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/DesiredStatesBean;", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final boolean a(DesiredStatesBean desiredStatesBean) {
        j.h(desiredStatesBean, "<this>");
        return desiredStatesBean.getBrightness() == 0 && desiredStatesBean.getHue() == 0 && desiredStatesBean.getSaturation() == 0 && desiredStatesBean.getColorTemp() == 0 && desiredStatesBean.getLightingEffectData() == null && !desiredStatesBean.isAuto() && desiredStatesBean.getAutoMode() == null;
    }
}
