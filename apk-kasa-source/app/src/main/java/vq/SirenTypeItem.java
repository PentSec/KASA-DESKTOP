package vq;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: vq.a, reason: from toString */
/* JADX INFO: compiled from: SirenTypeItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019B\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\rJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0017\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012\"\u0004\b\u0016\u0010\u0014¨\u0006\u001a"}, d2 = {"Lvq/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "setTypeName", "(Ljava/lang/String;)V", "typeName", "b", "Z", "c", "()Z", "e", "(Z)V", "isSelected", "d", "isPlaying", "<init>", "(Ljava/lang/String;ZZ)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class SirenTypeItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String typeName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isSelected;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isPlaying;

    public SirenTypeItem(String typeName, boolean z11, boolean z12) {
        j.h(typeName, "typeName");
        this.typeName = typeName;
        this.isSelected = z11;
        this.isPlaying = z12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTypeName() {
        return this.typeName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsPlaying() {
        return this.isPlaying;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void d(boolean z11) {
        this.isPlaying = z11;
    }

    public final void e(boolean z11) {
        this.isSelected = z11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SirenTypeItem)) {
            return false;
        }
        SirenTypeItem sirenTypeItem = (SirenTypeItem) other;
        return j.c(this.typeName, sirenTypeItem.typeName) && this.isSelected == sirenTypeItem.isSelected && this.isPlaying == sirenTypeItem.isPlaying;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = this.typeName.hashCode() * 31;
        boolean z11 = this.isSelected;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int i11 = (iHashCode + r12) * 31;
        boolean z12 = this.isPlaying;
        return i11 + (z12 ? 1 : z12);
    }

    public String toString() {
        return "SirenTypeItem(typeName=" + this.typeName + ", isSelected=" + this.isSelected + ", isPlaying=" + this.isPlaying + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SirenTypeItem(String typeName) {
        this(typeName, false, false);
        j.h(typeName, "typeName");
    }
}
