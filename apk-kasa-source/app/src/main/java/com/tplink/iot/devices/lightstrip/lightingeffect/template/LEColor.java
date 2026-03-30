package com.tplink.iot.devices.lightstrip.lightingeffect.template;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import v00.HSB;

/* JADX INFO: compiled from: PredefinedEffectsTemplateInput.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0007\u0010\u0006J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\b\u0010\u0006J4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0016\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0006¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "", "Lv00/a;", "toHSB", "", "component1", "()Ljava/lang/Integer;", "component2", "component3", "h", "s", "b", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "", "toString", "hashCode", "other", "", "equals", "Ljava/lang/Integer;", "getH", "getS", "getB", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Companion", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class LEColor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer b;
    private final Integer h;
    private final Integer s;

    /* JADX INFO: compiled from: PredefinedEffectsTemplateInput.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor$Companion;", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "random", "Lv00/a;", "hsb", "fromHSB", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final LEColor fromHSB(HSB hsb) {
            j.h(hsb, "hsb");
            return new LEColor(Integer.valueOf(hsb.getHue()), Integer.valueOf(hsb.getSaturation()), Integer.valueOf(hsb.getBrightness()));
        }

        public final LEColor random() {
            HSB hsbA = HSB.INSTANCE.a();
            return new LEColor(Integer.valueOf(hsbA.getHue()), Integer.valueOf(hsbA.getSaturation()), Integer.valueOf(hsbA.getBrightness()));
        }

        private Companion() {
        }
    }

    public LEColor(Integer num, Integer num2, Integer num3) {
        this.h = num;
        this.s = num2;
        this.b = num3;
    }

    public static /* synthetic */ LEColor copy$default(LEColor lEColor, Integer num, Integer num2, Integer num3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = lEColor.h;
        }
        if ((i11 & 2) != 0) {
            num2 = lEColor.s;
        }
        if ((i11 & 4) != 0) {
            num3 = lEColor.b;
        }
        return lEColor.copy(num, num2, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getH() {
        return this.h;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getS() {
        return this.s;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getB() {
        return this.b;
    }

    public final LEColor copy(Integer h11, Integer s11, Integer b11) {
        return new LEColor(h11, s11, b11);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LEColor)) {
            return false;
        }
        LEColor lEColor = (LEColor) other;
        return j.c(this.h, lEColor.h) && j.c(this.s, lEColor.s) && j.c(this.b, lEColor.b);
    }

    public final Integer getB() {
        return this.b;
    }

    public final Integer getH() {
        return this.h;
    }

    public final Integer getS() {
        return this.s;
    }

    public int hashCode() {
        Integer num = this.h;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.s;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.b;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final HSB toHSB() {
        Integer num = this.h;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = this.s;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Integer num3 = this.b;
        return new HSB(iIntValue, iIntValue2, num3 != null ? num3.intValue() : 100);
    }

    public String toString() {
        return "LEColor(h=" + this.h + ", s=" + this.s + ", b=" + this.b + ')';
    }
}
