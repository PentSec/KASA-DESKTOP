package cu;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import sa0.RobotCleanRoomInfo;

/* JADX INFO: renamed from: cu.a, reason: from toString */
/* JADX INFO: compiled from: RobotCleanRoomItem.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\r\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcu/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "roomId", "b", "roomName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotCleanRoomItem {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String roomId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String roomName;

    /* JADX INFO: renamed from: cu.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: RobotCleanRoomItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcu/a$a;", "", "Lsa0/a;", "info", "Lcu/a;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotCleanRoomItem a(RobotCleanRoomInfo info) {
            j.h(info, "info");
            return new RobotCleanRoomItem(info.getRoomId(), info.getRoomName());
        }

        private Companion() {
        }
    }

    public RobotCleanRoomItem(String roomId, String roomName) {
        j.h(roomId, "roomId");
        j.h(roomName, "roomName");
        this.roomId = roomId;
        this.roomName = roomName;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getRoomId() {
        return this.roomId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRoomName() {
        return this.roomName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotCleanRoomItem)) {
            return false;
        }
        RobotCleanRoomItem robotCleanRoomItem = (RobotCleanRoomItem) other;
        return j.c(this.roomId, robotCleanRoomItem.roomId) && j.c(this.roomName, robotCleanRoomItem.roomName);
    }

    public int hashCode() {
        return (this.roomId.hashCode() * 31) + this.roomName.hashCode();
    }

    public String toString() {
        return "RobotCleanRoomItem(roomId=" + this.roomId + ", roomName=" + this.roomName + ')';
    }
}
