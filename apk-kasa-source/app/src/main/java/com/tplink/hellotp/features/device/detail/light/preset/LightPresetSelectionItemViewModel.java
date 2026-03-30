package com.tplink.hellotp.features.device.detail.light.preset;

import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.h;

/* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.light.preset.f, reason: from toString */
/* JADX INFO: compiled from: LightPresetSelectionItemViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b0\b\u0086\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014Bm\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u001c\u001a\u00020\t\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0003\u0010*\u001a\u00020\u000f\u0012\b\b\u0003\u0010.\u001a\u00020\u000f\u0012\b\b\u0002\u00100\u001a\u00020\u0003\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u00109\u001a\u00020\u0003¢\u0006\u0004\b?\u0010@J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\t\u0010\u000e\u001a\u00020\tHÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003R$\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\"\u0010$\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010*\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R\"\u00100\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b+\u0010!\"\u0004\b/\u0010#R$\u00106\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00109\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001d\u001a\u0004\b\u0014\u0010!\"\u0004\b8\u0010#R$\u0010<\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00101\u001a\u0004\b:\u00103\"\u0004\b;\u00105R$\u0010>\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0015\u001a\u0004\b7\u0010\u0017\"\u0004\b=\u0010\u0019¨\u0006A"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "Lcom/tplink/hellotp/features/device/detail/common/preset/c;", "Lcom/tplinkra/iot/devices/common/LightState;", "", "c", "selected", "Lpf0/j;", "b", "d", "", "getId", "getName", AbstractSmartDevice.reset, "n", "toString", "", "hashCode", "", "other", "equals", "a", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "setButtonColor", "(Ljava/lang/Integer;)V", "buttonColor", "Ljava/lang/String;", "id", "Z", "isSelected", "isSelectable", "e", "()Z", "f", "(Z)V", "isEditMode", "I", "i", "()I", "setButtonImageRes", "(I)V", "buttonImageRes", "g", "l", "r", "indicatorImageRes", "q", "isEditable", "Lcom/tplinkra/iot/devices/common/LightState;", "m", "()Lcom/tplinkra/iot/devices/common/LightState;", "setLightState", "(Lcom/tplinkra/iot/devices/common/LightState;)V", "lightState", "j", "s", "isLoading", "k", "p", "editLightState", "o", "editButtonColor", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;ZZZIIZLcom/tplinkra/iot/devices/common/LightState;Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class LightPresetSelectionItemViewModel implements com.tplink.hellotp.features.device.detail.common.preset.c<LightState> {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private Integer buttonColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String id;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isSelected;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isSelectable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isEditMode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private int buttonImageRes;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private int indicatorImageRes;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isEditable;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private LightState lightState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isLoading;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private LightState editLightState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private Integer editButtonColor;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.light.preset.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightPresetSelectionItemViewModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/f$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final int a(DeviceContext deviceContext, LightState lightState) {
            j.h(lightState, "lightState");
            return ae.a.g(deviceContext, lightState);
        }

        private Companion() {
        }
    }

    public LightPresetSelectionItemViewModel(@ColorInt Integer num, String id2, boolean z11, boolean z12, boolean z13, @DrawableRes int i11, @DrawableRes int i12, boolean z14, LightState lightState, boolean z15) {
        j.h(id2, "id");
        this.buttonColor = num;
        this.id = id2;
        this.isSelected = z11;
        this.isSelectable = z12;
        this.isEditMode = z13;
        this.buttonImageRes = i11;
        this.indicatorImageRes = i12;
        this.isEditable = z14;
        this.lightState = lightState;
        this.isLoading = z15;
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.c
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getIsLoading() {
        return this.isLoading;
    }

    @Override // un.b
    public void b(boolean z11) {
        this.isSelected = z11;
    }

    @Override // un.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsRowSelected() {
        return this.isSelected;
    }

    @Override // un.b
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsRowSelectable() {
        return this.isSelectable;
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.c
    /* JADX INFO: renamed from: e, reason: from getter */
    public boolean getIsEditMode() {
        return this.isEditMode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightPresetSelectionItemViewModel)) {
            return false;
        }
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel = (LightPresetSelectionItemViewModel) other;
        return j.c(this.buttonColor, lightPresetSelectionItemViewModel.buttonColor) && j.c(this.id, lightPresetSelectionItemViewModel.id) && this.isSelected == lightPresetSelectionItemViewModel.isSelected && this.isSelectable == lightPresetSelectionItemViewModel.isSelectable && getIsEditMode() == lightPresetSelectionItemViewModel.getIsEditMode() && this.buttonImageRes == lightPresetSelectionItemViewModel.buttonImageRes && this.indicatorImageRes == lightPresetSelectionItemViewModel.indicatorImageRes && getIsEditable() == lightPresetSelectionItemViewModel.getIsEditable() && j.c(this.lightState, lightPresetSelectionItemViewModel.lightState) && getIsLoading() == lightPresetSelectionItemViewModel.getIsLoading();
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.c
    public void f(boolean z11) {
        this.isEditMode = z11;
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.c
    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getIsEditable() {
        return this.isEditable;
    }

    @Override // un.b
    public String getId() {
        return this.id;
    }

    @Override // un.b
    public String getName() {
        return "";
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getButtonColor() {
        return this.buttonColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        Integer num = this.buttonColor;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.id.hashCode()) * 31;
        boolean z11 = this.isSelected;
        ?? r22 = z11;
        if (z11) {
            r22 = 1;
        }
        int i11 = (iHashCode + r22) * 31;
        boolean z12 = this.isSelectable;
        ?? r23 = z12;
        if (z12) {
            r23 = 1;
        }
        int i12 = (i11 + r23) * 31;
        boolean isEditMode = getIsEditMode();
        ?? r24 = isEditMode;
        if (isEditMode) {
            r24 = 1;
        }
        int iHashCode2 = (((((i12 + r24) * 31) + Integer.hashCode(this.buttonImageRes)) * 31) + Integer.hashCode(this.indicatorImageRes)) * 31;
        boolean isEditable = getIsEditable();
        ?? r25 = isEditable;
        if (isEditable) {
            r25 = 1;
        }
        int i13 = (iHashCode2 + r25) * 31;
        LightState lightState = this.lightState;
        int iHashCode3 = (i13 + (lightState != null ? lightState.hashCode() : 0)) * 31;
        boolean isLoading = getIsLoading();
        return iHashCode3 + (isLoading ? 1 : isLoading);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getButtonImageRes() {
        return this.buttonImageRes;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Integer getEditButtonColor() {
        return this.editButtonColor;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final LightState getEditLightState() {
        return this.editLightState;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getIndicatorImageRes() {
        return this.indicatorImageRes;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final LightState getLightState() {
        return this.lightState;
    }

    public boolean n() {
        return this.lightState == null;
    }

    public final void o(Integer num) {
        this.editButtonColor = num;
    }

    public final void p(LightState lightState) {
        this.editLightState = lightState;
    }

    public void q(boolean z11) {
        this.isEditable = z11;
    }

    public final void r(int i11) {
        this.indicatorImageRes = i11;
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.c
    public void reset() {
        LightState lightState;
        this.isSelected = false;
        f(false);
        if (getIsEditable()) {
            this.editButtonColor = this.buttonColor;
            if (this.editLightState == null) {
                this.editLightState = new LightState();
            }
            LightState lightState2 = this.lightState;
            if (lightState2 == null || (lightState = this.editLightState) == null) {
                return;
            }
            lightState.merge(lightState2);
        }
    }

    public void s(boolean z11) {
        this.isLoading = z11;
    }

    public String toString() {
        return "LightPresetSelectionItemViewModel(buttonColor=" + this.buttonColor + ", id=" + this.id + ", isSelected=" + this.isSelected + ", isSelectable=" + this.isSelectable + ", isEditMode=" + getIsEditMode() + ", buttonImageRes=" + this.buttonImageRes + ", indicatorImageRes=" + this.indicatorImageRes + ", isEditable=" + getIsEditable() + ", lightState=" + this.lightState + ", isLoading=" + getIsLoading() + ')';
    }

    public /* synthetic */ LightPresetSelectionItemViewModel(Integer num, String str, boolean z11, boolean z12, boolean z13, int i11, int i12, boolean z14, LightState lightState, boolean z15, int i13, kotlin.jvm.internal.f fVar) {
        this((i13 & 1) != 0 ? null : num, str, (i13 & 4) != 0 ? false : z11, (i13 & 8) != 0 ? false : z12, (i13 & 16) != 0 ? false : z13, (i13 & 32) != 0 ? h.shape_preset_circle : i11, (i13 & 64) != 0 ? h.ic_preset_edit_button : i12, (i13 & 128) != 0 ? true : z14, (i13 & 256) != 0 ? null : lightState, (i13 & 512) != 0 ? false : z15);
    }
}
