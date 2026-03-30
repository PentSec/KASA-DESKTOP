package sa0;

import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: sa0.a, reason: from toString */
/* JADX INFO: compiled from: RobotCleanRoomInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u000e\u0010\fR\"\u0010\u0015\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\t\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lsa0/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "roomId", "c", "roomName", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "d", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;)V", "roomCleanConfig", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;)V", "libtprobotmap_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotCleanRoomInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String roomId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String roomName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private RobotCleanConfig roomCleanConfig;

    public RobotCleanRoomInfo(String roomId, String roomName, RobotCleanConfig roomCleanConfig) {
        j.h(roomId, "roomId");
        j.h(roomName, "roomName");
        j.h(roomCleanConfig, "roomCleanConfig");
        this.roomId = roomId;
        this.roomName = roomName;
        this.roomCleanConfig = roomCleanConfig;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RobotCleanConfig getRoomCleanConfig() {
        return this.roomCleanConfig;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRoomId() {
        return this.roomId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRoomName() {
        return this.roomName;
    }

    public final void d(RobotCleanConfig robotCleanConfig) {
        j.h(robotCleanConfig, "<set-?>");
        this.roomCleanConfig = robotCleanConfig;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotCleanRoomInfo)) {
            return false;
        }
        RobotCleanRoomInfo robotCleanRoomInfo = (RobotCleanRoomInfo) other;
        return j.c(this.roomId, robotCleanRoomInfo.roomId) && j.c(this.roomName, robotCleanRoomInfo.roomName) && j.c(this.roomCleanConfig, robotCleanRoomInfo.roomCleanConfig);
    }

    public int hashCode() {
        return (((this.roomId.hashCode() * 31) + this.roomName.hashCode()) * 31) + this.roomCleanConfig.hashCode();
    }

    public String toString() {
        return "RobotCleanRoomInfo(roomId=" + this.roomId + ", roomName=" + this.roomName + ", roomCleanConfig=" + this.roomCleanConfig + ')';
    }
}
