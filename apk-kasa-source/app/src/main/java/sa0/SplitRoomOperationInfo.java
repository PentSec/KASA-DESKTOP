package sa0;

import android.graphics.Point;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: sa0.b, reason: from toString */
/* JADX INFO: compiled from: SplitRoomOperationInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\tB\u001f\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0017"}, d2 = {"Lsa0/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "()I", "roomId", "Landroid/graphics/Point;", "b", "Landroid/graphics/Point;", "()Landroid/graphics/Point;", "splitPoint1", "c", "splitPoint2", "<init>", "(ILandroid/graphics/Point;Landroid/graphics/Point;)V", "d", "libtprobotmap_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class SplitRoomOperationInfo {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int roomId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Point splitPoint1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Point splitPoint2;

    /* JADX INFO: renamed from: sa0.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SplitRoomOperationInfo.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ$\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¨\u0006\n"}, d2 = {"Lsa0/b$a;", "", "Lkotlin/Triple;", "", "Landroid/graphics/Point;", "triple", "Lsa0/b;", "a", "<init>", "()V", "libtprobotmap_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SplitRoomOperationInfo a(Triple<Integer, ? extends Point, ? extends Point> triple) {
            if (triple != null) {
                return new SplitRoomOperationInfo(triple.getFirst().intValue(), triple.getSecond(), triple.getThird());
            }
            return null;
        }

        private Companion() {
        }
    }

    public SplitRoomOperationInfo(int i11, Point splitPoint1, Point splitPoint2) {
        j.h(splitPoint1, "splitPoint1");
        j.h(splitPoint2, "splitPoint2");
        this.roomId = i11;
        this.splitPoint1 = splitPoint1;
        this.splitPoint2 = splitPoint2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getRoomId() {
        return this.roomId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Point getSplitPoint1() {
        return this.splitPoint1;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Point getSplitPoint2() {
        return this.splitPoint2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitRoomOperationInfo)) {
            return false;
        }
        SplitRoomOperationInfo splitRoomOperationInfo = (SplitRoomOperationInfo) other;
        return this.roomId == splitRoomOperationInfo.roomId && j.c(this.splitPoint1, splitRoomOperationInfo.splitPoint1) && j.c(this.splitPoint2, splitRoomOperationInfo.splitPoint2);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.roomId) * 31) + this.splitPoint1.hashCode()) * 31) + this.splitPoint2.hashCode();
    }

    public String toString() {
        return "SplitRoomOperationInfo(roomId=" + this.roomId + ", splitPoint1=" + this.splitPoint1 + ", splitPoint2=" + this.splitPoint2 + ')';
    }
}
