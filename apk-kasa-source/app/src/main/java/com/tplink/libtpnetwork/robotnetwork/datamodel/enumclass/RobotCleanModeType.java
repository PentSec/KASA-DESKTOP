package com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass;

import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotCleanModeType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \n2\u00020\u0001:\u0007\t\n\u000b\f\r\u000e\u000fB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0006\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "", "value", "", "(I)V", "getValue", "()I", "getTypeString", "", "AreaType", "Companion", "CustomType", "PoseType", "RoomType", "StandardType", "WallType", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$AreaType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$CustomType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$PoseType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$RoomType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$StandardType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$WallType;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class RobotCleanModeType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    /* JADX INFO: compiled from: RobotCleanModeType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$AreaType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AreaType extends RobotCleanModeType {
        public static final AreaType INSTANCE = new AreaType();

        private AreaType() {
            super(4, null);
        }
    }

    /* JADX INFO: compiled from: RobotCleanModeType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J/\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$Companion;", "", "()V", "fromValue", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "value", "", "mapId", "customRuleId", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public static /* synthetic */ RobotCleanModeType fromValue$default(Companion companion, Integer num, Integer num2, Integer num3, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                num2 = null;
            }
            if ((i11 & 4) != 0) {
                num3 = null;
            }
            return companion.fromValue(num, num2, num3);
        }

        public final RobotCleanModeType fromValue(Integer value, Integer mapId, Integer customRuleId) {
            StandardType standardType = StandardType.INSTANCE;
            int value2 = standardType.getValue();
            if (value != null && value.intValue() == value2) {
                return standardType;
            }
            PoseType poseType = PoseType.INSTANCE;
            int value3 = poseType.getValue();
            if (value != null && value.intValue() == value3) {
                return poseType;
            }
            RoomType roomType = RoomType.INSTANCE;
            int value4 = roomType.getValue();
            if (value != null && value.intValue() == value4) {
                if (mapId == null) {
                    return roomType;
                }
                mapId.intValue();
                Integer num = customRuleId != null && customRuleId.intValue() == 0 ? mapId : null;
                if (num == null) {
                    return roomType;
                }
                num.intValue();
                int iIntValue = mapId.intValue();
                j.e(customRuleId);
                return new CustomType(iIntValue, customRuleId.intValue());
            }
            AreaType areaType = AreaType.INSTANCE;
            int value5 = areaType.getValue();
            if (value != null && value.intValue() == value5) {
                return areaType;
            }
            if (value == null || value.intValue() != 5) {
                return null;
            }
            if (mapId != null) {
                mapId.intValue();
                if (customRuleId != null) {
                    customRuleId.intValue();
                    return new CustomType(mapId.intValue(), customRuleId.intValue());
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotCleanModeType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$CustomType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "", "getMapId", "getCustomRuleId", "customRuleId", "Lpf0/j;", "setCustomRuleId", "mMapId", "I", "mCustomRuleId", "<init>", "(II)V", "CustomType", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static class CustomType extends RobotCleanModeType {

        /* JADX INFO: renamed from: CustomType, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int VALUE = 5;
        private int mCustomRuleId;
        private final int mMapId;

        /* JADX INFO: renamed from: com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType$CustomType$CustomType, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: RobotCleanModeType.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$CustomType$CustomType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$CustomType;", "()V", "VALUE", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion extends CustomType {
            public /* synthetic */ Companion(f fVar) {
                this();
            }

            private Companion() {
                super(Integer.MIN_VALUE, Integer.MIN_VALUE);
            }
        }

        public CustomType(int i11, int i12) {
            super(5, null);
            this.mMapId = i11;
            this.mCustomRuleId = i12;
        }

        /* JADX INFO: renamed from: getCustomRuleId, reason: from getter */
        public final int getMCustomRuleId() {
            return this.mCustomRuleId;
        }

        /* JADX INFO: renamed from: getMapId, reason: from getter */
        public final int getMMapId() {
            return this.mMapId;
        }

        public final void setCustomRuleId(int i11) {
            this.mCustomRuleId = i11;
        }
    }

    /* JADX INFO: compiled from: RobotCleanModeType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$PoseType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PoseType extends RobotCleanModeType {
        public static final PoseType INSTANCE = new PoseType();

        private PoseType() {
            super(2, null);
        }
    }

    /* JADX INFO: compiled from: RobotCleanModeType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$RoomType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class RoomType extends RobotCleanModeType {
        public static final RoomType INSTANCE = new RoomType();

        private RoomType() {
            super(3, null);
        }
    }

    /* JADX INFO: compiled from: RobotCleanModeType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$StandardType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class StandardType extends RobotCleanModeType {
        public static final StandardType INSTANCE = new StandardType();

        private StandardType() {
            super(0, null);
        }
    }

    /* JADX INFO: compiled from: RobotCleanModeType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType$WallType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class WallType extends RobotCleanModeType {
        public static final WallType INSTANCE = new WallType();

        private WallType() {
            super(1, null);
        }
    }

    public /* synthetic */ RobotCleanModeType(int i11, f fVar) {
        this(i11);
    }

    public final String getTypeString() {
        return this instanceof PoseType ? RobotCleanConfigParams.TYPE_POSE : RobotCleanConfigParams.TYPE_GLOBAL;
    }

    public final int getValue() {
        return this.value;
    }

    private RobotCleanModeType(int i11) {
        this.value = i11;
    }
}
