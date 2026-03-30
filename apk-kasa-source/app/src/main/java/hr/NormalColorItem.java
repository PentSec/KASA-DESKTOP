package hr;

import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplinkra.iot.devices.light.AbstractLight;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: hr.d, reason: from toString */
/* JADX INFO: compiled from: NormalColorItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0004\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007HÖ\u0003R\"\u0010\u0011\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lhr/d;", "Lir/a;", "", "c", "toString", "", "hashCode", "", "other", "", "equals", "b", "I", "d", "()I", AbstractLight.setColor, "(I)V", "color", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "e", "()Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "setLightStateBean", "(Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;)V", "lightStateBean", "<init>", "(ILcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class NormalColorItem extends ir.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private int color;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private LightStateBean lightStateBean;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalColorItem(int i11, LightStateBean lightStateBean) {
        super(false);
        j.h(lightStateBean, "lightStateBean");
        this.color = i11;
        this.lightStateBean = lightStateBean;
    }

    public final String c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.lightStateBean.getHue());
        sb2.append('-');
        sb2.append(this.lightStateBean.getSaturation());
        sb2.append('-');
        sb2.append(this.lightStateBean.getBrightness());
        sb2.append('-');
        sb2.append(this.lightStateBean.getColorTemp());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final LightStateBean getLightStateBean() {
        return this.lightStateBean;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NormalColorItem)) {
            return false;
        }
        NormalColorItem normalColorItem = (NormalColorItem) other;
        return this.color == normalColorItem.color && j.c(this.lightStateBean, normalColorItem.lightStateBean);
    }

    public int hashCode() {
        return (Integer.hashCode(this.color) * 31) + this.lightStateBean.hashCode();
    }

    public String toString() {
        return "NormalColorItem(color=" + this.color + ", lightStateBean=" + this.lightStateBean + ')';
    }
}
