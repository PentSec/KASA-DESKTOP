package com.tplink.libtprobotmapcommon.model;

import android.graphics.Point;
import android.graphics.PointF;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: MapPosition.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014B\u0015\b\u0016\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0016J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005J \u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\rR\u0016\u0010\u0012\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/a;", "", "", "x", "y", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "angle", "Lpf0/j;", "f", "", "e", "Landroid/graphics/Point;", "b", "Landroid/graphics/PointF;", "a", "d", "c", "Landroid/graphics/PointF;", "mPosition", "<init>", "(Landroid/graphics/PointF;)V", "point", "(Landroid/graphics/Point;)V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private PointF mPosition;

    /* JADX INFO: renamed from: com.tplink.libtprobotmapcommon.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapPosition.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class C0426a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f71218a;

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
            f71218a = iArr;
        }
    }

    public a(PointF mPosition) {
        j.h(mPosition, "mPosition");
        this.mPosition = mPosition;
    }

    public static /* synthetic */ void g(a aVar, float f11, float f12, RobotMapAngle robotMapAngle, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            robotMapAngle = RobotMapAngle.ANGLE_0;
        }
        aVar.e(f11, f12, robotMapAngle);
    }

    public final PointF a(RobotMapAngle angle) {
        j.h(angle, "angle");
        PointF pointF = this.mPosition;
        return va0.a.F(pointF.x, pointF.y, angle);
    }

    public final Point b(RobotMapAngle angle) {
        j.h(angle, "angle");
        PointF pointF = this.mPosition;
        return va0.a.E((int) pointF.x, (int) pointF.y, angle);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PointF getMPosition() {
        return this.mPosition;
    }

    public final Point d() {
        PointF pointF = this.mPosition;
        return new Point((int) pointF.x, (int) pointF.y);
    }

    public final void e(float f11, float f12, RobotMapAngle angle) {
        j.h(angle, "angle");
        int i11 = C0426a.f71218a[angle.ordinal()];
        if (i11 == 1) {
            this.mPosition.set(f11, f12);
            return;
        }
        if (i11 == 2) {
            this.mPosition.set(f12, -f11);
        } else if (i11 == 3) {
            this.mPosition.set(-f11, -f12);
        } else {
            if (i11 != 4) {
                return;
            }
            this.mPosition.set(-f12, f11);
        }
    }

    public final void f(int i11, int i12, RobotMapAngle angle) {
        j.h(angle, "angle");
        e(i11, i12, angle);
    }

    public /* synthetic */ a(Point point, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : point);
    }

    public a(Point point) {
        this(new PointF(point != null ? point.x : 0.0f, point != null ? point.y : 0.0f));
    }
}
