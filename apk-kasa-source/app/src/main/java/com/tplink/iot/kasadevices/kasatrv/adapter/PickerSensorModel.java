package com.tplink.iot.kasadevices.kasatrv.adapter;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.adapter.q, reason: from toString */
/* JADX INFO: compiled from: PickerSensorModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\"\u001a\u00020\u0007\u0012\b\b\u0002\u0010$\u001a\u00020\u0007\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010)\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\n\u0010\u0013\"\u0004\b\u0018\u0010\u0015R$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u001a\u0010\u0015R\"\u0010\"\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0017\u0010$\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b\u001c\u0010\u001fR\u0019\u0010'\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b#\u0010&R\u0017\u0010)\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b(\u0010\u001f¨\u0006,"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/q;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "a", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "b", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "setBaseALIoTDevice", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "baseALIoTDevice", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "c", "setAddNew", "addNew", "setDescription", "description", "e", "Z", "g", "()Z", "i", "(Z)V", "isSelected", "f", "useful", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isBound", "h", "isSummerMode", "<init>", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Boolean;Z)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class PickerSensorModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private BaseALIoTDevice baseALIoTDevice;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private String addNew;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private String description;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isSelected;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean useful;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean isBound;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSummerMode;

    public PickerSensorModel() {
        this(null, null, null, null, false, false, null, false, 255, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddNew() {
        return this.addNew;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final BaseALIoTDevice getBaseALIoTDevice() {
        return this.baseALIoTDevice;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getUseful() {
        return this.useful;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickerSensorModel)) {
            return false;
        }
        PickerSensorModel pickerSensorModel = (PickerSensorModel) other;
        return kotlin.jvm.internal.j.c(this.baseALIoTDevice, pickerSensorModel.baseALIoTDevice) && kotlin.jvm.internal.j.c(this.title, pickerSensorModel.title) && kotlin.jvm.internal.j.c(this.addNew, pickerSensorModel.addNew) && kotlin.jvm.internal.j.c(this.description, pickerSensorModel.description) && this.isSelected == pickerSensorModel.isSelected && this.useful == pickerSensorModel.useful && kotlin.jvm.internal.j.c(this.isBound, pickerSensorModel.isBound) && this.isSummerMode == pickerSensorModel.isSummerMode;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getIsBound() {
        return this.isBound;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsSummerMode() {
        return this.isSummerMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        BaseALIoTDevice baseALIoTDevice = this.baseALIoTDevice;
        int iHashCode = (baseALIoTDevice == null ? 0 : baseALIoTDevice.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.addNew;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        boolean z11 = this.isSelected;
        ?? r22 = z11;
        if (z11) {
            r22 = 1;
        }
        int i11 = (iHashCode4 + r22) * 31;
        boolean z12 = this.useful;
        ?? r23 = z12;
        if (z12) {
            r23 = 1;
        }
        int i12 = (i11 + r23) * 31;
        Boolean bool = this.isBound;
        int iHashCode5 = (i12 + (bool != null ? bool.hashCode() : 0)) * 31;
        boolean z13 = this.isSummerMode;
        return iHashCode5 + (z13 ? 1 : z13);
    }

    public final void i(boolean z11) {
        this.isSelected = z11;
    }

    public String toString() {
        return "PickerSensorModel(baseALIoTDevice=" + this.baseALIoTDevice + ", title=" + this.title + ", addNew=" + this.addNew + ", description=" + this.description + ", isSelected=" + this.isSelected + ", useful=" + this.useful + ", isBound=" + this.isBound + ", isSummerMode=" + this.isSummerMode + ')';
    }

    public PickerSensorModel(BaseALIoTDevice baseALIoTDevice, String str, String str2, String str3, boolean z11, boolean z12, Boolean bool, boolean z13) {
        this.baseALIoTDevice = baseALIoTDevice;
        this.title = str;
        this.addNew = str2;
        this.description = str3;
        this.isSelected = z11;
        this.useful = z12;
        this.isBound = bool;
        this.isSummerMode = z13;
    }

    public /* synthetic */ PickerSensorModel(BaseALIoTDevice baseALIoTDevice, String str, String str2, String str3, boolean z11, boolean z12, Boolean bool, boolean z13, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? null : baseALIoTDevice, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? false : z11, (i11 & 32) != 0 ? false : z12, (i11 & 64) == 0 ? bool : null, (i11 & 128) == 0 ? z13 : false);
    }
}
