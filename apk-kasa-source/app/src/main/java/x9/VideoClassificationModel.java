package x9;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: x9.b, reason: from toString */
/* JADX INFO: compiled from: VideoClassificationModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0013\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012¨\u0006\u0017"}, d2 = {"Lx9/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "displayString", "b", "eventName", "c", "Z", "d", "()Z", "isVideoClassification", "isAvailableToUser", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class VideoClassificationModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String displayString;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String eventName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isVideoClassification;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isAvailableToUser;

    public VideoClassificationModel(String displayString, String eventName, boolean z11, boolean z12) {
        j.h(displayString, "displayString");
        j.h(eventName, "eventName");
        this.displayString = displayString;
        this.eventName = eventName;
        this.isVideoClassification = z11;
        this.isAvailableToUser = z12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDisplayString() {
        return this.displayString;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsAvailableToUser() {
        return this.isAvailableToUser;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsVideoClassification() {
        return this.isVideoClassification;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoClassificationModel)) {
            return false;
        }
        VideoClassificationModel videoClassificationModel = (VideoClassificationModel) other;
        return j.c(this.displayString, videoClassificationModel.displayString) && j.c(this.eventName, videoClassificationModel.eventName) && this.isVideoClassification == videoClassificationModel.isVideoClassification && this.isAvailableToUser == videoClassificationModel.isAvailableToUser;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((this.displayString.hashCode() * 31) + this.eventName.hashCode()) * 31;
        boolean z11 = this.isVideoClassification;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int i11 = (iHashCode + r12) * 31;
        boolean z12 = this.isAvailableToUser;
        return i11 + (z12 ? 1 : z12);
    }

    public String toString() {
        return "VideoClassificationModel(displayString=" + this.displayString + ", eventName=" + this.eventName + ", isVideoClassification=" + this.isVideoClassification + ", isAvailableToUser=" + this.isAvailableToUser + ')';
    }
}
