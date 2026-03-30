package com.tplink.libtprobotmapcommon.model;

import android.content.Context;
import com.tplink.libtprobotmapcommon.enumclass.RobotRoomColor;
import com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.libtprobotmapcommon.model.e, reason: from toString */
/* JADX INFO: compiled from: RobotRoomInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\tB+\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\t\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/e;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "roomId", "c", "f", "roomName", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;", "()Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;", "d", "(Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;)V", "roomColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;)V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotRoomInfo {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String roomId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String roomName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private RobotRoomColor roomColor;

    /* JADX INFO: renamed from: com.tplink.libtprobotmapcommon.model.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotRoomInfo.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/e$a;", "", "Lcom/tplink/libtprobotmapcommon/model/viewitem/RoomDrawableBean;", "room", "", "useRealName", "Landroid/content/Context;", "context", "Lcom/tplink/libtprobotmapcommon/model/e;", "a", "<init>", "()V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotRoomInfo a(RoomDrawableBean room, boolean useRealName, Context context) {
            j.h(room, "room");
            return new RobotRoomInfo(room.getMRoomId(), useRealName ? room.getMName() : room.u(context), room.getMColor());
        }

        private Companion() {
        }
    }

    public RobotRoomInfo() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RobotRoomColor getRoomColor() {
        return this.roomColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRoomId() {
        return this.roomId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRoomName() {
        return this.roomName;
    }

    public final void d(RobotRoomColor robotRoomColor) {
        this.roomColor = robotRoomColor;
    }

    public final void e(String str) {
        this.roomId = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotRoomInfo)) {
            return false;
        }
        RobotRoomInfo robotRoomInfo = (RobotRoomInfo) other;
        return j.c(this.roomId, robotRoomInfo.roomId) && j.c(this.roomName, robotRoomInfo.roomName) && this.roomColor == robotRoomInfo.roomColor;
    }

    public final void f(String str) {
        this.roomName = str;
    }

    public int hashCode() {
        String str = this.roomId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.roomName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RobotRoomColor robotRoomColor = this.roomColor;
        return iHashCode2 + (robotRoomColor != null ? robotRoomColor.hashCode() : 0);
    }

    public String toString() {
        return "RobotRoomInfo(roomId=" + this.roomId + ", roomName=" + this.roomName + ", roomColor=" + this.roomColor + ')';
    }

    public RobotRoomInfo(String str, String str2, RobotRoomColor robotRoomColor) {
        this.roomId = str;
        this.roomName = str2;
        this.roomColor = robotRoomColor;
    }

    public /* synthetic */ RobotRoomInfo(String str, String str2, RobotRoomColor robotRoomColor, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? RobotRoomColor.ROOM_COLOR_1 : robotRoomColor);
    }
}
