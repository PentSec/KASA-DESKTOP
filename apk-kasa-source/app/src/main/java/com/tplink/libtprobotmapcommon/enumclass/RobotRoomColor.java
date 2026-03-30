package com.tplink.libtprobotmapcommon.enumclass;

import androidx.annotation.ColorRes;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import ta0.a;

/* JADX INFO: compiled from: RobotRoomColor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB%\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006j\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;", "", "", "colorId", "I", "getColorId", "()I", "lightColorId", "getLightColorId", "value", "getValue", "<init>", "(Ljava/lang/String;IIII)V", "Companion", "a", "ROOM_COLOR_1", "ROOM_COLOR_2", "ROOM_COLOR_3", "ROOM_COLOR_4", "ROOM_COLOR_5", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum RobotRoomColor {
    ROOM_COLOR_1(a.robot_map_room_space_1, a.robot_map_room_space_1_light, 1),
    ROOM_COLOR_2(a.robot_map_room_space_2, a.robot_map_room_space_2_light, 2),
    ROOM_COLOR_3(a.robot_map_room_space_3, a.robot_map_room_space_3_light, 3),
    ROOM_COLOR_4(a.robot_map_room_space_4, a.robot_map_room_space_4_light, 4),
    ROOM_COLOR_5(a.robot_map_room_space_5, a.robot_map_room_space_5_light, 5);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int colorId;
    private final int lightColorId;
    private final int value;

    /* JADX INFO: renamed from: com.tplink.libtprobotmapcommon.enumclass.RobotRoomColor$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotRoomColor.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor$a;", "", "", "value", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;", "a", "(Ljava/lang/Integer;)Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;", "<init>", "()V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotRoomColor a(Integer value) {
            for (RobotRoomColor robotRoomColor : RobotRoomColor.values()) {
                if (value != null && robotRoomColor.getValue() == value.intValue()) {
                    return robotRoomColor;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    RobotRoomColor(@ColorRes int i11, @ColorRes int i12, int i13) {
        this.colorId = i11;
        this.lightColorId = i12;
        this.value = i13;
    }

    public final int getColorId() {
        return this.colorId;
    }

    public final int getLightColorId() {
        return this.lightColorId;
    }

    public final int getValue() {
        return this.value;
    }
}
