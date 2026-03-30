package md;

import com.tplink.hellotp.features.device.deviceavailability.category.AddDeviceCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;

/* JADX INFO: renamed from: md.h, reason: from toString */
/* JADX INFO: compiled from: AddDeviceCategoryViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016¨\u0006\u001a"}, d2 = {"Lmd/h;", "Lld/a;", "Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategory;", "", "a", "b", "d", "c", "f", "e", "", "toString", "hashCode", "", "other", "", "equals", "Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategory;", "addDeviceCategory", "Ljava/lang/Boolean;", "isNew", "isInstalled", "I", "primaryImageResId", "<init>", "(Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategory;Ljava/lang/Boolean;Ljava/lang/Boolean;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class AddDeviceCategoryViewModel implements ld.a<AddDeviceCategory> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final AddDeviceCategory addDeviceCategory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean isNew;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean isInstalled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int primaryImageResId;

    public AddDeviceCategoryViewModel(AddDeviceCategory addDeviceCategory, Boolean bool, Boolean bool2, int i11) {
        j.h(addDeviceCategory, "addDeviceCategory");
        this.addDeviceCategory = addDeviceCategory;
        this.isNew = bool;
        this.isInstalled = bool2;
        this.primaryImageResId = i11;
    }

    @Override // ld.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getPrimaryImageResId() {
        return this.primaryImageResId;
    }

    @Override // ld.a
    public int b() {
        return this.addDeviceCategory.getPrimaryDisplayStringResId();
    }

    @Override // ld.a
    public int c() {
        Boolean bool = this.isInstalled;
        if (j.c(bool, Boolean.TRUE)) {
            return od.j.INSTANCE.g();
        }
        if (j.c(bool, Boolean.FALSE)) {
            return od.j.INSTANCE.f();
        }
        return 0;
    }

    @Override // ld.a
    /* JADX INFO: renamed from: d, reason: from getter and merged with bridge method [inline-methods] */
    public AddDeviceCategory getData() {
        return this.addDeviceCategory;
    }

    public int e() {
        Boolean bool = this.isNew;
        if (j.c(bool, Boolean.TRUE)) {
            return u7.h.ic_add_device_arrow_with_hint;
        }
        if (j.c(bool, Boolean.FALSE)) {
            return u7.h.ic_add_device_arrow;
        }
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddDeviceCategoryViewModel)) {
            return false;
        }
        AddDeviceCategoryViewModel addDeviceCategoryViewModel = (AddDeviceCategoryViewModel) other;
        return this.addDeviceCategory == addDeviceCategoryViewModel.addDeviceCategory && j.c(this.isNew, addDeviceCategoryViewModel.isNew) && j.c(this.isInstalled, addDeviceCategoryViewModel.isInstalled) && this.primaryImageResId == addDeviceCategoryViewModel.primaryImageResId;
    }

    public int f() {
        if (j.c(this.isInstalled, Boolean.TRUE)) {
            return p.add_device_installed_lowercase;
        }
        return 0;
    }

    public int hashCode() {
        int iHashCode = this.addDeviceCategory.hashCode() * 31;
        Boolean bool = this.isNew;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isInstalled;
        return ((iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + Integer.hashCode(this.primaryImageResId);
    }

    public String toString() {
        return "AddDeviceCategoryViewModel(addDeviceCategory=" + this.addDeviceCategory + ", isNew=" + this.isNew + ", isInstalled=" + this.isInstalled + ", primaryImageResId=" + this.primaryImageResId + ')';
    }

    public /* synthetic */ AddDeviceCategoryViewModel(AddDeviceCategory addDeviceCategory, Boolean bool, Boolean bool2, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(addDeviceCategory, (i12 & 2) != 0 ? Boolean.FALSE : bool, (i12 & 4) != 0 ? Boolean.FALSE : bool2, (i12 & 8) != 0 ? addDeviceCategory.getPrimaryImageResId() : i11);
    }
}
