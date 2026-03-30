package androidx.core.graphics;

import android.graphics.Point;
import android.graphics.PointF;
import kotlin.Metadata;

/* JADX INFO: compiled from: Point.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\n\u001a\r\u0010\u0000\u001a\u00020\u0003*\u00020\u0004H\u0086\n\u001a\r\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0086\n\u001a\r\u0010\u0005\u001a\u00020\u0003*\u00020\u0004H\u0086\n\u001a\u0015\u0010\u0006\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0086\n\u001a\u0015\u0010\u0006\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\b\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0086\n\u001a\u0015\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\b\u001a\u00020\u0003H\u0086\n\u001a\u0015\u0010\t\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0086\n\u001a\u0015\u0010\t\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\b\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0086\n\u001a\u0015\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\b\u001a\u00020\u0003H\u0086\n\u001a\r\u0010\n\u001a\u00020\u0002*\u00020\u0004H\u0086\b\u001a\r\u0010\u000b\u001a\u00020\u0004*\u00020\u0002H\u0086\b\u001a\r\u0010\f\u001a\u00020\u0002*\u00020\u0002H\u0086\n\u001a\r\u0010\f\u001a\u00020\u0004*\u00020\u0004H\u0086\n¨\u0006\r"}, d2 = {"component1", "", "Landroid/graphics/Point;", "", "Landroid/graphics/PointF;", "component2", "minus", "p", "xy", "plus", "toPoint", "toPointF", "unaryMinus", "core-ktx_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PointKt {
    public static final int component1(Point point) {
        kotlin.jvm.internal.j.h(point, "<this>");
        return point.x;
    }

    public static final int component2(Point point) {
        kotlin.jvm.internal.j.h(point, "<this>");
        return point.y;
    }

    public static final Point minus(Point point, Point p11) {
        kotlin.jvm.internal.j.h(point, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        Point point2 = new Point(point.x, point.y);
        point2.offset(-p11.x, -p11.y);
        return point2;
    }

    public static final Point plus(Point point, Point p11) {
        kotlin.jvm.internal.j.h(point, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        Point point2 = new Point(point.x, point.y);
        point2.offset(p11.x, p11.y);
        return point2;
    }

    public static final Point toPoint(PointF pointF) {
        kotlin.jvm.internal.j.h(pointF, "<this>");
        return new Point((int) pointF.x, (int) pointF.y);
    }

    public static final PointF toPointF(Point point) {
        kotlin.jvm.internal.j.h(point, "<this>");
        return new PointF(point);
    }

    public static final Point unaryMinus(Point point) {
        kotlin.jvm.internal.j.h(point, "<this>");
        return new Point(-point.x, -point.y);
    }

    public static final float component1(PointF pointF) {
        kotlin.jvm.internal.j.h(pointF, "<this>");
        return pointF.x;
    }

    public static final float component2(PointF pointF) {
        kotlin.jvm.internal.j.h(pointF, "<this>");
        return pointF.y;
    }

    public static final PointF unaryMinus(PointF pointF) {
        kotlin.jvm.internal.j.h(pointF, "<this>");
        return new PointF(-pointF.x, -pointF.y);
    }

    public static final PointF minus(PointF pointF, PointF p11) {
        kotlin.jvm.internal.j.h(pointF, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        pointF2.offset(-p11.x, -p11.y);
        return pointF2;
    }

    public static final PointF plus(PointF pointF, PointF p11) {
        kotlin.jvm.internal.j.h(pointF, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        pointF2.offset(p11.x, p11.y);
        return pointF2;
    }

    public static final Point minus(Point point, int i11) {
        kotlin.jvm.internal.j.h(point, "<this>");
        Point point2 = new Point(point.x, point.y);
        int i12 = -i11;
        point2.offset(i12, i12);
        return point2;
    }

    public static final Point plus(Point point, int i11) {
        kotlin.jvm.internal.j.h(point, "<this>");
        Point point2 = new Point(point.x, point.y);
        point2.offset(i11, i11);
        return point2;
    }

    public static final PointF minus(PointF pointF, float f11) {
        kotlin.jvm.internal.j.h(pointF, "<this>");
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        float f12 = -f11;
        pointF2.offset(f12, f12);
        return pointF2;
    }

    public static final PointF plus(PointF pointF, float f11) {
        kotlin.jvm.internal.j.h(pointF, "<this>");
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        pointF2.offset(f11, f11);
        return pointF2;
    }
}
