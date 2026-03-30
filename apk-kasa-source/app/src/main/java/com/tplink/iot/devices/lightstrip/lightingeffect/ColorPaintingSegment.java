package com.tplink.iot.devices.lightstrip.lightingeffect;

import androidx.recyclerview.widget.DiffUtil;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.devices.lightstrip.lightingeffect.common.KasaLightState;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ColorPaintingSegment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B!\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0006\u0010\u0007\u001a\u00020\u0003J'\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/iot/devices/lightstrip/lightingeffect/ColorPaintingSegment;", "", "other", "", "equals", "", "hashCode", "f", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/common/KasaLightState;", "lightState", FirebaseAnalytics.Param.INDEX, EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "a", "", "toString", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/common/KasaLightState;", "e", "()Lcom/tplink/iot/devices/lightstrip/lightingeffect/common/KasaLightState;", "setLightState", "(Lcom/tplink/iot/devices/lightstrip/lightingeffect/common/KasaLightState;)V", "b", "I", "d", "()I", "setIndex", "(I)V", "c", "Z", "()Z", "setEnabled", "(Z)V", "<init>", "(Lcom/tplink/iot/devices/lightstrip/lightingeffect/common/KasaLightState;IZ)V", "DiffCallback", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ColorPaintingSegment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private KasaLightState lightState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private int index;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean enabled;

    /* JADX INFO: compiled from: ColorPaintingSegment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/lightingeffect/ColorPaintingSegment$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/ColorPaintingSegment;", "oldItem", "newItem", "", "b", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class DiffCallback extends DiffUtil.ItemCallback<ColorPaintingSegment> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean areContentsTheSame(ColorPaintingSegment oldItem, ColorPaintingSegment newItem) {
            j.h(oldItem, "oldItem");
            j.h(newItem, "newItem");
            return j.c(oldItem.getLightState().getHue(), newItem.getLightState().getHue()) && j.c(oldItem.getLightState().getSaturation(), newItem.getLightState().getSaturation()) && j.c(oldItem.getLightState().getBrightness(), newItem.getLightState().getBrightness()) && j.c(oldItem.getLightState().getRelayState(), newItem.getLightState().getRelayState()) && oldItem.getEnabled() == newItem.getEnabled();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean areItemsTheSame(ColorPaintingSegment oldItem, ColorPaintingSegment newItem) {
            j.h(oldItem, "oldItem");
            j.h(newItem, "newItem");
            return oldItem.getIndex() == newItem.getIndex();
        }
    }

    public ColorPaintingSegment(KasaLightState lightState, int i11, boolean z11) {
        j.h(lightState, "lightState");
        this.lightState = lightState;
        this.index = i11;
        this.enabled = z11;
    }

    public static /* synthetic */ ColorPaintingSegment b(ColorPaintingSegment colorPaintingSegment, KasaLightState kasaLightState, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            kasaLightState = colorPaintingSegment.lightState;
        }
        if ((i12 & 2) != 0) {
            i11 = colorPaintingSegment.index;
        }
        if ((i12 & 4) != 0) {
            z11 = colorPaintingSegment.enabled;
        }
        return colorPaintingSegment.a(kasaLightState, i11, z11);
    }

    public final ColorPaintingSegment a(KasaLightState lightState, int index, boolean enabled) {
        j.h(lightState, "lightState");
        return new ColorPaintingSegment(lightState, index, enabled);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final KasaLightState getLightState() {
        return this.lightState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!j.c(ColorPaintingSegment.class, other != null ? other.getClass() : null)) {
            return false;
        }
        j.f(other, "null cannot be cast to non-null type com.tplink.iot.devices.lightstrip.lightingeffect.ColorPaintingSegment");
        return this.index == ((ColorPaintingSegment) other).index;
    }

    public final boolean f() {
        Integer saturation;
        Integer hue;
        Integer brightness = this.lightState.getBrightness();
        return brightness != null && brightness.intValue() == 0 && (saturation = this.lightState.getSaturation()) != null && saturation.intValue() == 0 && (hue = this.lightState.getHue()) != null && hue.intValue() == 0;
    }

    public int hashCode() {
        return this.index;
    }

    public String toString() {
        return "ColorPaintingSegment(lightState=" + this.lightState + ", index=" + this.index + ", enabled=" + this.enabled + ')';
    }
}
