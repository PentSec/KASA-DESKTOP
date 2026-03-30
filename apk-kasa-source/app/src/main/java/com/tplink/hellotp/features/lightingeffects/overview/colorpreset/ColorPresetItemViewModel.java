package com.tplink.hellotp.features.lightingeffects.overview.colorpreset;

import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.model.ColorPreset;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.overview.colorpreset.a, reason: from toString */
/* JADX INFO: compiled from: ColorPresetItemViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0019\u001a\u00020\u0015\u0012\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\u0013\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "Lun/b;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/model/ColorPreset;", "", "getId", "getName", "", "c", "selected", "Lpf0/j;", "b", "d", "", "other", "equals", "", "hashCode", "toString", "a", "Z", "selectable", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplinkra/iot/devices/DeviceContext;", "i", "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/model/ColorPreset;", "h", "()Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/model/ColorPreset;", "colorPreset", "<init>", "(ZZLcom/tplinkra/iot/devices/DeviceContext;Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/model/ColorPreset;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ColorPresetItemViewModel implements un.b<ColorPreset> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean selected;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean selectable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final ColorPreset colorPreset;

    public ColorPresetItemViewModel(boolean z11, boolean z12, DeviceContext deviceContext, ColorPreset colorPreset) {
        j.h(deviceContext, "deviceContext");
        j.h(colorPreset, "colorPreset");
        this.selected = z11;
        this.selectable = z12;
        this.deviceContext = deviceContext;
        this.colorPreset = colorPreset;
    }

    @Override // un.b
    public void b(boolean z11) {
        this.selected = z11;
    }

    @Override // un.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getSelected() {
        return this.selected;
    }

    @Override // un.b
    /* JADX INFO: renamed from: d */
    public boolean getIsSelectable() {
        return getIsSelectable();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!j.c(ColorPresetItemViewModel.class, other != null ? other.getClass() : null)) {
            return false;
        }
        j.f(other, "null cannot be cast to non-null type com.tplink.hellotp.features.lightingeffects.overview.colorpreset.ColorPresetItemViewModel");
        return this.colorPreset.getIndex() == ((ColorPresetItemViewModel) other).colorPreset.getIndex();
    }

    @Override // un.b
    public String getId() {
        return String.valueOf(this.colorPreset.getIndex());
    }

    @Override // un.b
    public String getName() {
        return "Predefined Color # " + this.colorPreset.getIndex();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ColorPreset getColorPreset() {
        return this.colorPreset;
    }

    public int hashCode() {
        return Integer.hashCode(this.colorPreset.getIndex());
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    public String toString() {
        return "ColorPresetItemViewModel(selected=" + this.selected + ", selectable=" + this.selectable + ", deviceContext=" + this.deviceContext + ", colorPreset=" + this.colorPreset + ')';
    }

    public /* synthetic */ ColorPresetItemViewModel(boolean z11, boolean z12, DeviceContext deviceContext, ColorPreset colorPreset, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? true : z12, deviceContext, colorPreset);
    }
}
