package com.tplink.libtprobotmapcommon.model.viewitem;

import android.graphics.PointF;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RoomDivider.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0000R\u0016\u0010\u0016\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/viewitem/c;", "", "Landroid/graphics/PointF;", "a", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "angle", "b", "", "x", "y", "Lpf0/j;", "f", "h", "c", "d", "dx", "dy", "g", "i", "divider", "e", "F", "mXA", "mYA", "mXB", "mYB", "<init>", "()V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float mXA;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float mYA;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float mXB;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float mYB;

    /* JADX INFO: compiled from: RoomDivider.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f71257a;

        static {
            int[] iArr = new int[RobotMapAngle.values().length];
            try {
                iArr[RobotMapAngle.ANGLE_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotMapAngle.ANGLE_90.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotMapAngle.ANGLE_180.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RobotMapAngle.ANGLE_270.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f71257a = iArr;
        }
    }

    public final PointF a() {
        return new PointF(this.mXA, this.mYA);
    }

    public final PointF b(RobotMapAngle angle) {
        j.h(angle, "angle");
        return va0.a.F(this.mXA, this.mYA, angle);
    }

    public final PointF c() {
        return new PointF(this.mXB, this.mYB);
    }

    public final PointF d(RobotMapAngle angle) {
        j.h(angle, "angle");
        return va0.a.F(this.mXB, this.mYB, angle);
    }

    public final void e(c divider) {
        j.h(divider, "divider");
        this.mXA = divider.mXA;
        this.mYA = divider.mYA;
        this.mXB = divider.mXB;
        this.mYB = divider.mYB;
    }

    public final void f(float f11, float f12) {
        this.mXA = f11;
        this.mYA = f12;
    }

    public final void g(float f11, float f12, RobotMapAngle angle) {
        j.h(angle, "angle");
        int i11 = a.f71257a[angle.ordinal()];
        if (i11 == 1) {
            this.mXA += f11;
            this.mYA += f12;
            return;
        }
        if (i11 == 2) {
            this.mXA += f12;
            this.mYA -= f11;
        } else if (i11 == 3) {
            this.mXA -= f11;
            this.mYA -= f12;
        } else {
            if (i11 != 4) {
                return;
            }
            this.mXA -= f12;
            this.mYA += f11;
        }
    }

    public final void h(float f11, float f12) {
        this.mXB = f11;
        this.mYB = f12;
    }

    public final void i(float f11, float f12, RobotMapAngle angle) {
        j.h(angle, "angle");
        int i11 = a.f71257a[angle.ordinal()];
        if (i11 == 1) {
            this.mXB += f11;
            this.mYB += f12;
            return;
        }
        if (i11 == 2) {
            this.mXB += f12;
            this.mYB -= f11;
        } else if (i11 == 3) {
            this.mXB -= f11;
            this.mYB -= f12;
        } else {
            if (i11 != 4) {
                return;
            }
            this.mXB -= f12;
            this.mYB += f11;
        }
    }
}
