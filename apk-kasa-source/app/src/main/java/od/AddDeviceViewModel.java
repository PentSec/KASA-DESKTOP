package od;

import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import kotlin.Metadata;
import u7.p;

/* JADX INFO: renamed from: od.i, reason: from toString */
/* JADX INFO: compiled from: AddDeviceViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016¨\u0006\u001c"}, d2 = {"Lod/i;", "Lld/a;", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "", "a", "b", "g", "f", "e", "d", "c", "", "toString", "hashCode", "", "other", "", "equals", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "Ljava/lang/Boolean;", "isNew", "I", "primaryImageResId", "primaryTextResId", "secondaryTextResId", "<init>", "(Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;Ljava/lang/Boolean;III)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class AddDeviceViewModel implements ld.a<AddDeviceViewType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final AddDeviceViewType addDeviceViewType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean isNew;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int primaryImageResId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int primaryTextResId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int secondaryTextResId;

    public AddDeviceViewModel(AddDeviceViewType addDeviceViewType, Boolean bool, int i11, int i12, int i13) {
        kotlin.jvm.internal.j.h(addDeviceViewType, "addDeviceViewType");
        this.addDeviceViewType = addDeviceViewType;
        this.isNew = bool;
        this.primaryImageResId = i11;
        this.primaryTextResId = i12;
        this.secondaryTextResId = i13;
    }

    @Override // ld.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getPrimaryImageResId() {
        return this.primaryImageResId;
    }

    @Override // ld.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getPrimaryTextResId() {
        return this.primaryTextResId;
    }

    @Override // ld.a
    public int c() {
        return j.INSTANCE.e();
    }

    @Override // ld.a
    /* JADX INFO: renamed from: d, reason: from getter and merged with bridge method [inline-methods] */
    public AddDeviceViewType getData() {
        return this.addDeviceViewType;
    }

    public int e() {
        if (kotlin.jvm.internal.j.c(this.isNew, Boolean.TRUE)) {
            return p.text_new;
        }
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddDeviceViewModel)) {
            return false;
        }
        AddDeviceViewModel addDeviceViewModel = (AddDeviceViewModel) other;
        return this.addDeviceViewType == addDeviceViewModel.addDeviceViewType && kotlin.jvm.internal.j.c(this.isNew, addDeviceViewModel.isNew) && this.primaryImageResId == addDeviceViewModel.primaryImageResId && this.primaryTextResId == addDeviceViewModel.primaryTextResId && this.secondaryTextResId == addDeviceViewModel.secondaryTextResId;
    }

    public int f() {
        return u7.h.ic_add_device_arrow;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public int getSecondaryTextResId() {
        return this.secondaryTextResId;
    }

    public int hashCode() {
        int iHashCode = this.addDeviceViewType.hashCode() * 31;
        Boolean bool = this.isNew;
        return ((((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + Integer.hashCode(this.primaryImageResId)) * 31) + Integer.hashCode(this.primaryTextResId)) * 31) + Integer.hashCode(this.secondaryTextResId);
    }

    public String toString() {
        return "AddDeviceViewModel(addDeviceViewType=" + this.addDeviceViewType + ", isNew=" + this.isNew + ", primaryImageResId=" + this.primaryImageResId + ", primaryTextResId=" + this.primaryTextResId + ", secondaryTextResId=" + this.secondaryTextResId + ')';
    }

    public /* synthetic */ AddDeviceViewModel(AddDeviceViewType addDeviceViewType, Boolean bool, int i11, int i12, int i13, int i14, kotlin.jvm.internal.f fVar) {
        this(addDeviceViewType, (i14 & 2) != 0 ? Boolean.FALSE : bool, (i14 & 4) != 0 ? addDeviceViewType.getPrimaryImageResId() : i11, (i14 & 8) != 0 ? addDeviceViewType.getPrimaryDisplayStringResId() : i12, (i14 & 16) != 0 ? addDeviceViewType.getSecondaryDisplayStringResId() : i13);
    }
}
