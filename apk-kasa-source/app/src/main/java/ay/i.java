package ay;

import com.tplink.iot.view.smart.model.TurnOnSetLightingType;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartActionModels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\u000e"}, d2 = {"Lay/i;", "", "Lcom/tplink/iot/view/smart/model/TurnOnSetLightingType;", "a", "Lcom/tplink/iot/view/smart/model/TurnOnSetLightingType;", "b", "()Lcom/tplink/iot/view/smart/model/TurnOnSetLightingType;", "type", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "()Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightStateBean", "<init>", "(Lcom/tplink/iot/view/smart/model/TurnOnSetLightingType;Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TurnOnSetLightingType type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LightStateBean lightStateBean;

    public i(TurnOnSetLightingType type, LightStateBean lightStateBean) {
        j.h(type, "type");
        j.h(lightStateBean, "lightStateBean");
        this.type = type;
        this.lightStateBean = lightStateBean;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final LightStateBean getLightStateBean() {
        return this.lightStateBean;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TurnOnSetLightingType getType() {
        return this.type;
    }
}
