package com.tplink.libtprobotmapcommon.enumclass;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: RobotMapAngle.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0000J\u0006\u0010\u0005\u001a\u00020\u0000J\u0006\u0010\u0006\u001a\u00020\u0000R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "", "", "value", "clockwiseRotate", "anticlockwiseRotate", "reverseRotate", "mAngle", "I", "<init>", "(Ljava/lang/String;II)V", "Companion", "a", "ANGLE_0", "ANGLE_90", "ANGLE_180", "ANGLE_270", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum RobotMapAngle {
    ANGLE_0(0),
    ANGLE_90(90),
    ANGLE_180(180),
    ANGLE_270(SubsamplingScaleImageView.ORIENTATION_270);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int mAngle;

    /* JADX INFO: renamed from: com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotMapAngle.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle$a;", "", "", "angle", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "a", "<init>", "()V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotMapAngle a(int angle) {
            int i11 = (angle / 90) % 4;
            return i11 != 0 ? i11 != 1 ? i11 != 2 ? RobotMapAngle.ANGLE_270 : RobotMapAngle.ANGLE_180 : RobotMapAngle.ANGLE_90 : RobotMapAngle.ANGLE_0;
        }

        private Companion() {
        }
    }

    RobotMapAngle(int i11) {
        this.mAngle = i11;
    }

    public final RobotMapAngle anticlockwiseRotate() {
        int i11 = this.mAngle;
        return INSTANCE.a(i11 + (-90) < 0 ? i11 + SubsamplingScaleImageView.ORIENTATION_270 : i11 - 90);
    }

    public final RobotMapAngle clockwiseRotate() {
        int i11 = this.mAngle;
        return INSTANCE.a(i11 + 90 > 360 ? i11 - 270 : i11 + 90);
    }

    public final RobotMapAngle reverseRotate() {
        int i11 = this.mAngle;
        return INSTANCE.a(i11 + 180 > 360 ? i11 - 180 : i11 + 180);
    }

    /* JADX INFO: renamed from: value, reason: from getter */
    public final int getMAngle() {
        return this.mAngle;
    }
}
