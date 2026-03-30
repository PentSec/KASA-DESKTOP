package com.tplink.hellotp.domain.lightingeffects.createedit;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplinkra.common.color.HSB;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.hellotp.domain.lightingeffects.createedit.a, reason: from toString */
/* JADX INFO: compiled from: CustomEffectViewModelData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0004\b&\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0016JG\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\bHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b%\u0010\u001c¨\u0006("}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "", "", "toString", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "Lcom/tplinkra/common/color/HSB;", "colors", "", "speed", "overallBrightness", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSegment;", "colorSegments", "a", "hashCode", "other", "", "equals", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "setColors", "(Ljava/util/List;)V", "c", "I", "g", "()I", "setSpeed", "(I)V", "f", "setOverallBrightness", "setColorSegments", "<init>", "(Ljava/lang/String;Ljava/util/List;IILjava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CustomEffectViewModelData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends HSB> colors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private int speed;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int overallBrightness;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<ColorPaintingSegment> colorSegments;

    public CustomEffectViewModelData(String name, List<? extends HSB> colors, int i11, int i12, List<ColorPaintingSegment> colorSegments) {
        j.h(name, "name");
        j.h(colors, "colors");
        j.h(colorSegments, "colorSegments");
        this.name = name;
        this.colors = colors;
        this.speed = i11;
        this.overallBrightness = i12;
        this.colorSegments = colorSegments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomEffectViewModelData b(CustomEffectViewModelData customEffectViewModelData, String str, List list, int i11, int i12, List list2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = customEffectViewModelData.name;
        }
        if ((i13 & 2) != 0) {
            list = customEffectViewModelData.colors;
        }
        List list3 = list;
        if ((i13 & 4) != 0) {
            i11 = customEffectViewModelData.speed;
        }
        int i14 = i11;
        if ((i13 & 8) != 0) {
            i12 = customEffectViewModelData.overallBrightness;
        }
        int i15 = i12;
        if ((i13 & 16) != 0) {
            list2 = customEffectViewModelData.colorSegments;
        }
        return customEffectViewModelData.a(str, list3, i14, i15, list2);
    }

    public final CustomEffectViewModelData a(String name, List<? extends HSB> colors, int speed, int overallBrightness, List<ColorPaintingSegment> colorSegments) {
        j.h(name, "name");
        j.h(colors, "colors");
        j.h(colorSegments, "colorSegments");
        return new CustomEffectViewModelData(name, colors, speed, overallBrightness, colorSegments);
    }

    public final List<ColorPaintingSegment> c() {
        return this.colorSegments;
    }

    public final List<HSB> d() {
        return this.colors;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomEffectViewModelData)) {
            return false;
        }
        CustomEffectViewModelData customEffectViewModelData = (CustomEffectViewModelData) other;
        return j.c(this.name, customEffectViewModelData.name) && j.c(this.colors, customEffectViewModelData.colors) && this.speed == customEffectViewModelData.speed && this.overallBrightness == customEffectViewModelData.overallBrightness && j.c(this.colorSegments, customEffectViewModelData.colorSegments);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getOverallBrightness() {
        return this.overallBrightness;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getSpeed() {
        return this.speed;
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + this.colors.hashCode()) * 31) + Integer.hashCode(this.speed)) * 31) + Integer.hashCode(this.overallBrightness)) * 31) + this.colorSegments.hashCode();
    }

    public String toString() {
        return "CustomEffectViewModelData(name='" + this.name + "', colors=" + this.colors + ", speed=" + this.speed + ')';
    }

    public /* synthetic */ CustomEffectViewModelData(String str, List list, int i11, int i12, List list2, int i13, f fVar) {
        this(str, list, i11, (i13 & 8) != 0 ? 100 : i12, (i13 & 16) != 0 ? r.i() : list2);
    }
}
