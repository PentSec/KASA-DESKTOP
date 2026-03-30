package com.tplink.libtprobotmapcommon.model.viewitem;

import android.graphics.Point;
import android.graphics.PointF;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: VirtualWallDrawableBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u001f\u001a\u00020\f\u0012\b\b\u0002\u0010 \u001a\u00020\f\u0012\b\b\u0002\u0010!\u001a\u00020\f\u0012\b\b\u0002\u0010\"\u001a\u00020\f¢\u0006\u0004\b#\u0010$B)\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u0019\u0012\u0006\u0010 \u001a\u00020\u0019\u0012\u0006\u0010!\u001a\u00020\u0019\u0012\u0006\u0010\"\u001a\u00020\u0019¢\u0006\u0004\b#\u0010%J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\u0002J\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0000J\u0006\u0010\u0016\u001a\u00020\u000fJ\u0016\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001d\u001a\u00020\u0000R\u0016\u0010\u001f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0016\u0010 \u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0016\u0010\"\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001e¨\u0006&"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/viewitem/d;", "", "Landroid/graphics/PointF;", "g", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "angle", "h", "i", "j", "", "d", "c", "", "dx", "dy", "Lpf0/j;", "l", "e", "m", "f", "wall", "n", "k", "Landroid/graphics/Point;", "point", "", "minDistance", "", "a", "b", "F", "mXA", "mYA", "mXB", "mYB", "<init>", "(FFFF)V", "(IIII)V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float mXA;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float mYA;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float mXB;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float mYB;

    /* JADX INFO: compiled from: VirtualWallDrawableBean.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f71262a;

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
            f71262a = iArr;
        }
    }

    public d() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public final boolean a(Point point, int minDistance) {
        j.h(point, "point");
        PointF pointF = new PointF(this.mXA, this.mYA);
        PointF pointF2 = new PointF(this.mXB, this.mYB);
        PointF pointF3 = new PointF(point.x, point.y);
        double dI = va0.a.i(pointF, pointF2);
        double dI2 = va0.a.i(pointF3, pointF);
        double dI3 = va0.a.i(pointF3, pointF2);
        double d11 = minDistance;
        if (dI2 < d11 || dI3 < d11) {
            return true;
        }
        if (va0.a.f(pointF3, pointF, pointF2) < 1.0d) {
            return dI2 + dI3 <= dI;
        }
        if (va0.a.f(pointF3, pointF, pointF2) < d11) {
            double d12 = (float) dI;
            double d13 = 2;
            double d14 = (float) dI2;
            double d15 = (float) dI3;
            if (((float) Math.pow(d12, d13)) + ((float) Math.pow(d14, d13)) > ((float) Math.pow(d15, d13)) && ((float) Math.pow(d12, d13)) + ((float) Math.pow(d15, d13)) > ((float) Math.pow(d14, d13))) {
                return true;
            }
        }
        return false;
    }

    public final d b() {
        return new d(this.mXA, this.mYA, this.mXB, this.mYB);
    }

    public final PointF c() {
        float f11 = 2;
        return new PointF((this.mXA + this.mXB) / f11, (this.mYA + this.mYB) / f11);
    }

    public final double d() {
        return va0.a.g(this.mXA, this.mYA, this.mXB, this.mYB);
    }

    public final double e(float dx2, float dy2, RobotMapAngle angle) {
        PointF pointF;
        j.h(angle, "angle");
        int i11 = a.f71262a[angle.ordinal()];
        if (i11 == 1) {
            pointF = new PointF(this.mXA + dx2, this.mYA + dy2);
        } else if (i11 == 2) {
            pointF = new PointF(this.mXA + dy2, this.mYA - dx2);
        } else if (i11 == 3) {
            pointF = new PointF(this.mXA - dx2, this.mYA - dy2);
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            pointF = new PointF(this.mXA - dy2, this.mYA + dx2);
        }
        return va0.a.i(pointF, i());
    }

    public final double f(float dx2, float dy2, RobotMapAngle angle) {
        PointF pointF;
        j.h(angle, "angle");
        int i11 = a.f71262a[angle.ordinal()];
        if (i11 == 1) {
            pointF = new PointF(this.mXB + dx2, this.mYB + dy2);
        } else if (i11 == 2) {
            pointF = new PointF(this.mXB + dy2, this.mYB - dx2);
        } else if (i11 == 3) {
            pointF = new PointF(this.mXB - dx2, this.mYB - dy2);
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            pointF = new PointF(this.mXB - dy2, this.mYB + dx2);
        }
        return va0.a.i(pointF, g());
    }

    public final PointF g() {
        return new PointF(this.mXA, this.mYA);
    }

    public final PointF h(RobotMapAngle angle) {
        j.h(angle, "angle");
        return va0.a.F(this.mXA, this.mYA, angle);
    }

    public final PointF i() {
        return new PointF(this.mXB, this.mYB);
    }

    public final PointF j(RobotMapAngle angle) {
        j.h(angle, "angle");
        return va0.a.F(this.mXB, this.mYB, angle);
    }

    public final void k() {
        this.mXA = (int) this.mXA;
        this.mYA = (int) this.mYA;
        this.mXB = (int) this.mXB;
        this.mYB = (int) this.mYB;
    }

    public final void l(float f11, float f12, RobotMapAngle angle) {
        j.h(angle, "angle");
        int i11 = a.f71262a[angle.ordinal()];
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

    public final void m(float f11, float f12, RobotMapAngle angle) {
        j.h(angle, "angle");
        int i11 = a.f71262a[angle.ordinal()];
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

    public final void n(d wall) {
        j.h(wall, "wall");
        this.mXA = wall.mXA;
        this.mYA = wall.mYA;
        this.mXB = wall.mXB;
        this.mYB = wall.mYB;
    }

    public d(float f11, float f12, float f13, float f14) {
        this.mXA = f11;
        this.mYA = f12;
        this.mXB = f13;
        this.mYB = f14;
    }

    public /* synthetic */ d(float f11, float f12, float f13, float f14, int i11, f fVar) {
        this((i11 & 1) != 0 ? 0.0f : f11, (i11 & 2) != 0 ? 0.0f : f12, (i11 & 4) != 0 ? 0.0f : f13, (i11 & 8) != 0 ? 0.0f : f14);
    }

    public d(int i11, int i12, int i13, int i14) {
        this(i11, i12, i13, i14);
    }
}
