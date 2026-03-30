package com.tplink.iot.devices.lightstrip.lightingeffect.template;

import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PredefinedEffectsTemplateInput.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\bHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/PredefinedEffectsTemplateInput;", "", "colors", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "speed", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/Speed;", LocalDBAbstractLightingEffect.VERSION, "", "(Ljava/util/List;Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/Speed;I)V", "getColors", "()Ljava/util/List;", "getSpeed", "()Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/Speed;", "getVersion", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PredefinedEffectsTemplateInput {
    private final List<LEColor> colors;
    private final Speed speed;
    private final int version;

    public PredefinedEffectsTemplateInput(List<LEColor> colors, Speed speed, int i11) {
        j.h(colors, "colors");
        j.h(speed, "speed");
        this.colors = colors;
        this.speed = speed;
        this.version = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PredefinedEffectsTemplateInput copy$default(PredefinedEffectsTemplateInput predefinedEffectsTemplateInput, List list, Speed speed, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            list = predefinedEffectsTemplateInput.colors;
        }
        if ((i12 & 2) != 0) {
            speed = predefinedEffectsTemplateInput.speed;
        }
        if ((i12 & 4) != 0) {
            i11 = predefinedEffectsTemplateInput.version;
        }
        return predefinedEffectsTemplateInput.copy(list, speed, i11);
    }

    public final List<LEColor> component1() {
        return this.colors;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Speed getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    public final PredefinedEffectsTemplateInput copy(List<LEColor> colors, Speed speed, int version) {
        j.h(colors, "colors");
        j.h(speed, "speed");
        return new PredefinedEffectsTemplateInput(colors, speed, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PredefinedEffectsTemplateInput)) {
            return false;
        }
        PredefinedEffectsTemplateInput predefinedEffectsTemplateInput = (PredefinedEffectsTemplateInput) other;
        return j.c(this.colors, predefinedEffectsTemplateInput.colors) && j.c(this.speed, predefinedEffectsTemplateInput.speed) && this.version == predefinedEffectsTemplateInput.version;
    }

    public final List<LEColor> getColors() {
        return this.colors;
    }

    public final Speed getSpeed() {
        return this.speed;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((this.colors.hashCode() * 31) + this.speed.hashCode()) * 31) + Integer.hashCode(this.version);
    }

    public String toString() {
        return "PredefinedEffectsTemplateInput(colors=" + this.colors + ", speed=" + this.speed + ", version=" + this.version + ')';
    }

    public /* synthetic */ PredefinedEffectsTemplateInput(List list, Speed speed, int i11, int i12, f fVar) {
        this(list, speed, (i12 & 4) != 0 ? 1 : i11);
    }
}
