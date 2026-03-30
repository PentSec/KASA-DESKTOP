package com.tplink.hellotp.features.device.detail.camera.pantilt.preset;

import androidx.annotation.DrawableRes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.h;

/* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.pantilt.preset.c, reason: from toString */
/* JADX INFO: compiled from: CameraPresetSelectionItemViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b+\b\u0086\b\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014Bo\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0005\u0012\b\b\u0003\u0010\"\u001a\u00020\u000f\u0012\b\b\u0003\u0010%\u001a\u00020\u000f\u0012\b\b\u0002\u0010(\u001a\u00020\u0005\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u00100\u001a\u00020\u0005\u0012\b\b\u0002\u00103\u001a\u00020\u0005\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b:\u0010;J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\t\u0010\u000e\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003R\u0016\u0010\u0016\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\"\u0010\u001c\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\"\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010%\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\"\u0010(\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR$\u0010.\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00100\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u0014\u0010\u0019\"\u0004\b/\u0010\u001bR\"\u00103\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0015\u001a\u0004\b1\u0010\u0019\"\u0004\b2\u0010\u001bR$\u00109\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/c;", "Lcom/tplink/hellotp/features/device/detail/common/preset/c;", "Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "Lpf0/j;", AbstractSmartDevice.reset, "", "c", "selected", "b", "d", "", "getId", "getName", "k", "toString", "", "hashCode", "", "other", "equals", "a", "Z", "isSelected", "isSelectable", "e", "()Z", "f", "(Z)V", "isEditMode", "I", "h", "()I", "m", "(I)V", "buttonImageRes", "i", "p", "indicatorImageRes", "g", "n", "isEditable", "Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "j", "()Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "r", "(Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;)V", "presetAttribute", "q", "isLoading", "l", "o", "isEnabled", "Ljava/lang/String;", "getRefreshSignature", "()Ljava/lang/String;", "s", "(Ljava/lang/String;)V", "refreshSignature", "<init>", "(ZZZIIZLcom/tplinkra/iot/devices/camera/impl/PresetAttribute;ZZLjava/lang/String;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CameraPresetSelectionItemViewModel implements com.tplink.hellotp.features.device.detail.common.preset.c<PresetAttribute> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isSelected;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isSelectable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isEditMode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private int buttonImageRes;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private int indicatorImageRes;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isEditable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private PresetAttribute presetAttribute;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isLoading;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isEnabled;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private String refreshSignature;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.pantilt.preset.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraPresetSelectionItemViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\r\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\f\u001a\u00020\u0002H\u0002J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002J,\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/c$a;", "", "", "size", "", "isEnabled", "", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/c;", "b", "a", "Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "presetAttributes", FirebaseAnalytics.Param.INDEX, "h", "d", "f", "DEFAULT_PRESET_SIZE", "I", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final CameraPresetSelectionItemViewModel a(boolean isEnabled) {
            return new CameraPresetSelectionItemViewModel(false, false, false, h.ic_preset_add, 0, false, null, false, isEnabled, null, 759, null);
        }

        private final List<CameraPresetSelectionItemViewModel> b(int size, boolean isEnabled) {
            ArrayList arrayList = new ArrayList();
            int i11 = 1;
            if (1 <= size) {
                while (true) {
                    arrayList.add(a(isEnabled));
                    if (i11 == size) {
                        break;
                    }
                    i11++;
                }
            }
            return arrayList;
        }

        static /* synthetic */ List c(Companion companion, int i11, boolean z11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i11 = 4;
            }
            return companion.b(i11, z11);
        }

        public static /* synthetic */ List e(Companion companion, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i11 = 4;
            }
            return companion.d(i11);
        }

        public static /* synthetic */ List g(Companion companion, int i11, List list, boolean z11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i11 = 4;
            }
            return companion.f(i11, list, z11);
        }

        private final PresetAttribute h(List<? extends PresetAttribute> presetAttributes, int index) {
            int i11 = 0;
            for (Object obj : presetAttributes) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.r();
                }
                PresetAttribute presetAttribute = (PresetAttribute) obj;
                Integer index2 = presetAttribute.getIndex();
                if (index2 != null && index2.intValue() == index) {
                    return presetAttribute;
                }
                i11 = i12;
            }
            return null;
        }

        public final List<CameraPresetSelectionItemViewModel> d(int size) {
            ArrayList arrayList = new ArrayList();
            int i11 = 1;
            if (1 <= size) {
                while (true) {
                    arrayList.add(new CameraPresetSelectionItemViewModel(false, false, false, 0, 0, false, null, true, false, null, 895, null));
                    if (i11 == size) {
                        break;
                    }
                    i11++;
                }
            }
            return arrayList;
        }

        public final List<CameraPresetSelectionItemViewModel> f(int size, List<? extends PresetAttribute> presetAttributes, boolean isEnabled) {
            ArrayList arrayList;
            int i11;
            ArrayList arrayList2;
            boolean z11;
            CameraPresetSelectionItemViewModel cameraPresetSelectionItemViewModelA;
            List<? extends PresetAttribute> presetAttributes2 = presetAttributes;
            boolean z12 = isEnabled;
            j.h(presetAttributes2, "presetAttributes");
            if (presetAttributes.isEmpty()) {
                return c(this, 0, z12, 1, null);
            }
            ArrayList arrayList3 = new ArrayList();
            if (1 <= size) {
                int i12 = 1;
                while (true) {
                    PresetAttribute presetAttributeH = h(presetAttributes2, i12);
                    if (presetAttributeH != null) {
                        i11 = i12;
                        arrayList2 = arrayList3;
                        z11 = z12;
                        cameraPresetSelectionItemViewModelA = new CameraPresetSelectionItemViewModel(false, false, false, 0, h.shape_preset_delete, true, presetAttributeH, false, isEnabled, null, 655, null);
                    } else {
                        i11 = i12;
                        arrayList2 = arrayList3;
                        z11 = z12;
                        cameraPresetSelectionItemViewModelA = a(z11);
                    }
                    arrayList = arrayList2;
                    arrayList.add(cameraPresetSelectionItemViewModelA);
                    int i13 = i11;
                    if (i13 == size) {
                        break;
                    }
                    i12 = i13 + 1;
                    z12 = z11;
                    arrayList3 = arrayList;
                    presetAttributes2 = presetAttributes;
                }
            } else {
                arrayList = arrayList3;
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    public CameraPresetSelectionItemViewModel() {
        this(false, false, false, 0, 0, false, null, false, false, null, 1023, null);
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
    public boolean getIsSelected() {
        return this.isSelected;
    }

    @Override // un.b
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsSelectable() {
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
        if (!(other instanceof CameraPresetSelectionItemViewModel)) {
            return false;
        }
        CameraPresetSelectionItemViewModel cameraPresetSelectionItemViewModel = (CameraPresetSelectionItemViewModel) other;
        return this.isSelected == cameraPresetSelectionItemViewModel.isSelected && this.isSelectable == cameraPresetSelectionItemViewModel.isSelectable && getIsEditMode() == cameraPresetSelectionItemViewModel.getIsEditMode() && this.buttonImageRes == cameraPresetSelectionItemViewModel.buttonImageRes && this.indicatorImageRes == cameraPresetSelectionItemViewModel.indicatorImageRes && getIsEditable() == cameraPresetSelectionItemViewModel.getIsEditable() && j.c(this.presetAttribute, cameraPresetSelectionItemViewModel.presetAttribute) && getIsLoading() == cameraPresetSelectionItemViewModel.getIsLoading() && this.isEnabled == cameraPresetSelectionItemViewModel.isEnabled && j.c(this.refreshSignature, cameraPresetSelectionItemViewModel.refreshSignature);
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
        return "";
    }

    @Override // un.b
    public String getName() {
        return "";
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getButtonImageRes() {
        return this.buttonImageRes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public int hashCode() {
        boolean z11 = this.isSelected;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        boolean z12 = this.isSelectable;
        ?? r22 = z12;
        if (z12) {
            r22 = 1;
        }
        int i12 = (i11 + r22) * 31;
        boolean isEditMode = getIsEditMode();
        ?? r23 = isEditMode;
        if (isEditMode) {
            r23 = 1;
        }
        int iHashCode = (((((i12 + r23) * 31) + Integer.hashCode(this.buttonImageRes)) * 31) + Integer.hashCode(this.indicatorImageRes)) * 31;
        boolean isEditable = getIsEditable();
        ?? r24 = isEditable;
        if (isEditable) {
            r24 = 1;
        }
        int i13 = (iHashCode + r24) * 31;
        PresetAttribute presetAttribute = this.presetAttribute;
        int iHashCode2 = (i13 + (presetAttribute == null ? 0 : presetAttribute.hashCode())) * 31;
        boolean isLoading = getIsLoading();
        ?? r25 = isLoading;
        if (isLoading) {
            r25 = 1;
        }
        int i14 = (iHashCode2 + r25) * 31;
        boolean z13 = this.isEnabled;
        int i15 = (i14 + (z13 ? 1 : z13)) * 31;
        String str = this.refreshSignature;
        return i15 + (str != null ? str.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getIndicatorImageRes() {
        return this.indicatorImageRes;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final PresetAttribute getPresetAttribute() {
        return this.presetAttribute;
    }

    public boolean k() {
        return this.presetAttribute == null;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final void m(int i11) {
        this.buttonImageRes = i11;
    }

    public void n(boolean z11) {
        this.isEditable = z11;
    }

    public final void o(boolean z11) {
        this.isEnabled = z11;
    }

    public final void p(int i11) {
        this.indicatorImageRes = i11;
    }

    public void q(boolean z11) {
        this.isLoading = z11;
    }

    public final void r(PresetAttribute presetAttribute) {
        this.presetAttribute = presetAttribute;
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.c
    public void reset() {
        this.isSelected = false;
        f(false);
    }

    public final void s(String str) {
        this.refreshSignature = str;
    }

    public String toString() {
        return "CameraPresetSelectionItemViewModel(isSelected=" + this.isSelected + ", isSelectable=" + this.isSelectable + ", isEditMode=" + getIsEditMode() + ", buttonImageRes=" + this.buttonImageRes + ", indicatorImageRes=" + this.indicatorImageRes + ", isEditable=" + getIsEditable() + ", presetAttribute=" + this.presetAttribute + ", isLoading=" + getIsLoading() + ", isEnabled=" + this.isEnabled + ", refreshSignature=" + this.refreshSignature + ')';
    }

    public CameraPresetSelectionItemViewModel(boolean z11, boolean z12, boolean z13, @DrawableRes int i11, @DrawableRes int i12, boolean z14, PresetAttribute presetAttribute, boolean z15, boolean z16, String str) {
        this.isSelected = z11;
        this.isSelectable = z12;
        this.isEditMode = z13;
        this.buttonImageRes = i11;
        this.indicatorImageRes = i12;
        this.isEditable = z14;
        this.presetAttribute = presetAttribute;
        this.isLoading = z15;
        this.isEnabled = z16;
        this.refreshSignature = str;
    }

    public /* synthetic */ CameraPresetSelectionItemViewModel(boolean z11, boolean z12, boolean z13, int i11, int i12, boolean z14, PresetAttribute presetAttribute, boolean z15, boolean z16, String str, int i13, f fVar) {
        this((i13 & 1) != 0 ? false : z11, (i13 & 2) != 0 ? false : z12, (i13 & 4) != 0 ? false : z13, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) != 0 ? 0 : i12, (i13 & 32) != 0 ? false : z14, (i13 & 64) != 0 ? null : presetAttribute, (i13 & 128) == 0 ? z15 : false, (i13 & 256) != 0 ? true : z16, (i13 & 512) == 0 ? str : null);
    }
}
