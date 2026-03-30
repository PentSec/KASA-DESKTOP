package com.tplink.hellotp.domain.templating.input;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PredefinedEffectsTemplateInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ2\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/domain/templating/input/Color;", "", "h", "", "s", "b", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getB", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getH", "getS", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/hellotp/domain/templating/input/Color;", "equals", "", "other", "hashCode", "toString", "", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Color {
    private final Integer b;
    private final Integer h;
    private final Integer s;

    public Color(Integer num, Integer num2, Integer num3) {
        this.h = num;
        this.s = num2;
        this.b = num3;
    }

    public static /* synthetic */ Color copy$default(Color color, Integer num, Integer num2, Integer num3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = color.h;
        }
        if ((i11 & 2) != 0) {
            num2 = color.s;
        }
        if ((i11 & 4) != 0) {
            num3 = color.b;
        }
        return color.copy(num, num2, num3);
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

    public final Color copy(Integer h11, Integer s11, Integer b11) {
        return new Color(h11, s11, b11);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Color)) {
            return false;
        }
        Color color = (Color) other;
        return j.c(this.h, color.h) && j.c(this.s, color.s) && j.c(this.b, color.b);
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

    public String toString() {
        return "Color(h=" + this.h + ", s=" + this.s + ", b=" + this.b + ')';
    }
}
