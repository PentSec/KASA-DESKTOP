package va0;

import ag0.c;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.util.TypedValue;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CommonMethod.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000\u001a\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u001a\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006\u001a\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b\u001a\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0010\u001a&\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004\u001a&\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t\u001a\u0016\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b\u001a\u0016\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010\u001a&\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t\u001a\u001e\u0010 \u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010\u001a(\u0010%\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u0004\u001a(\u0010&\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00102\b\b\u0002\u0010#\u001a\u00020\t\u001a>\u0010-\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004\u001a>\u0010.\u001a\u00020$2\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t\u001aN\u00103\u001a\u00020$2\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004\u001aN\u00104\u001a\u00020$2\u0006\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t\u001a\u001e\u00109\u001a\u0002082\u0006\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\t\u001a\u001e\u0010>\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u0006\u0010=\u001a\u00020<\u001a\u001e\u0010?\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u00042\u0006\u0010=\u001a\u00020<\u001a\u001e\u0010@\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u0006\u0010=\u001a\u00020<\u001a\u0012\u0010;\u001a\u00020\u0010*\u00020\u00102\u0006\u0010=\u001a\u00020<\u001a\u001e\u0010A\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u0006\u0010=\u001a\u00020<\u001a\u0012\u0010B\u001a\u00020\u000e*\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010\u001a\n\u0010C\u001a\u00020\u0000*\u00020\u000b\u001a\u0016\u0010D\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u0004\u001a(\u0010H\u001a\u00020$*\u00020\u000b2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020F0E2\b\b\u0002\u0010#\u001a\u00020\u0004\u001a4\u0010I\u001a\u00020$2\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020F0E2\b\b\u0002\u0010#\u001a\u00020\u0004\u001a4\u0010J\u001a\u00020$2\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u00042\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020F0E2\b\b\u0002\u0010#\u001a\u00020\u0004\u001a<\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100N0M2\u0006\u0010K\u001a\u00020\u00102\u0006\u0010L\u001a\u00020\u00102\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020F0E¨\u0006O"}, d2 = {"", "accountId", "tag", "v", "", "dpValue", "Landroid/content/Context;", "context", "r", "", "q", "Landroid/graphics/Point;", "point1", "point2", "", "c", "Landroid/graphics/PointF;", "d", "x1", "y1", "x2", "y2", "b", "a", "p1", "p2", "h", "i", "g", "point", "linePointA", "linePointB", "f", "rectPointA", "rectPointB", "precision", "", "m", "n", "px", "py", "rectStartX", "rectStartY", "rectEndX", "rectEndY", "l", "k", "targetRectStartX", "targetRectStartY", "targetRectEndX", "targetRectEndY", "p", "o", "oldPoint", "middlePoint", "scaleRatio", "Lpf0/j;", "j", "x", "y", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "angle", "z", ExifInterface.LONGITUDE_EAST, "F", "u", "e", "t", "s", "", "Lcom/tplink/libtprobotmapcommon/model/a;", "spacePointList", "C", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "linePoint1", "linePoint2", "", "Lkotlin/Pair;", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: va0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CommonMethod.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class C0766a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f91292a;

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
            f91292a = iArr;
        }
    }

    public static final boolean A(float f11, float f12, Map<String, com.tplink.libtprobotmapcommon.model.a> spacePointList, int i11) {
        j.h(spacePointList, "spacePointList");
        return B(c.b(f11), c.b(f12), spacePointList, i11);
    }

    public static final boolean B(int i11, int i12, Map<String, com.tplink.libtprobotmapcommon.model.a> spacePointList, int i13) {
        j.h(spacePointList, "spacePointList");
        ArrayList arrayList = new ArrayList();
        int i14 = i11 - i13;
        int i15 = i11 + i13;
        if (i14 <= i15) {
            while (true) {
                int i16 = i12 - i13;
                int i17 = i12 + i13;
                if (i16 <= i17) {
                    while (true) {
                        arrayList.add(s(i14, i16));
                        if (i16 == i17) {
                            break;
                        }
                        i16++;
                    }
                }
                if (i14 == i15) {
                    break;
                }
                i14++;
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (spacePointList.containsKey((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean C(Point point, Map<String, com.tplink.libtprobotmapcommon.model.a> spacePointList, int i11) {
        j.h(point, "<this>");
        j.h(spacePointList, "spacePointList");
        return B(point.x, point.y, spacePointList, i11);
    }

    public static /* synthetic */ boolean D(float f11, float f12, Map map, int i11, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return A(f11, f12, map, i11);
    }

    public static final Point E(int i11, int i12, RobotMapAngle angle) {
        j.h(angle, "angle");
        PointF pointFF = F(i11, i12, angle);
        return new Point((int) pointFF.x, (int) pointFF.y);
    }

    public static final PointF F(float f11, float f12, RobotMapAngle angle) {
        j.h(angle, "angle");
        return u(f11, f12, angle);
    }

    public static final double a(float f11, float f12, float f13, float f14) {
        float f15 = f13 - f11;
        double degrees = Math.toDegrees(Math.atan((f14 - f12) / f15));
        if (f15 < 0.0f) {
            degrees += (double) 180;
        }
        return degrees < 0.0d ? degrees + ((double) 360) : degrees;
    }

    public static final double b(int i11, int i12, int i13, int i14) {
        return a(i11, i12, i13, i14);
    }

    public static final double c(Point point1, Point point2) {
        j.h(point1, "point1");
        j.h(point2, "point2");
        return b(point1.x, point1.y, point2.x, point2.y);
    }

    public static final double d(PointF point1, PointF point2) {
        j.h(point1, "point1");
        j.h(point2, "point2");
        return a(point1.x, point1.y, point2.x, point2.y);
    }

    public static final double e(PointF pointF, PointF point) {
        j.h(pointF, "<this>");
        j.h(point, "point");
        return i(pointF, point);
    }

    public static final double f(PointF point, PointF linePointA, PointF linePointB) {
        j.h(point, "point");
        j.h(linePointA, "linePointA");
        j.h(linePointB, "linePointB");
        double dI = i(linePointA, linePointB);
        double dI2 = i(point, linePointA);
        double dI3 = i(point, linePointB);
        double d11 = (float) dI;
        double d12 = 2;
        double d13 = (float) dI2;
        double d14 = (float) dI3;
        if (((float) Math.pow(d11, d12)) + ((float) Math.pow(d13, d12)) <= ((float) Math.pow(d14, d12)) || ((float) Math.pow(d11, d12)) + ((float) Math.pow(d14, d12)) <= ((float) Math.pow(d13, d12))) {
            return Math.min(dI2, dI3);
        }
        float f11 = point.x;
        float f12 = linePointA.y;
        float f13 = linePointB.y;
        float f14 = (f11 * f12) - (f11 * f13);
        float f15 = linePointA.x;
        float f16 = point.y;
        float f17 = (f14 + (f13 * f15)) - (f15 * f16);
        float f18 = linePointB.x;
        return ((double) Math.abs((f17 + (f16 * f18)) - (f18 * f12))) / i(linePointA, linePointB);
    }

    public static final double g(float f11, float f12, float f13, float f14) {
        float f15 = f11 - f13;
        float f16 = f12 - f14;
        return Math.sqrt((f15 * f15) + (f16 * f16));
    }

    public static final double h(Point p12, Point p22) {
        j.h(p12, "p1");
        j.h(p22, "p2");
        return g(p12.x, p12.y, p22.x, p22.y);
    }

    public static final double i(PointF p12, PointF p22) {
        j.h(p12, "p1");
        j.h(p22, "p2");
        return g(p12.x, p12.y, p22.x, p22.y);
    }

    public static final void j(PointF oldPoint, PointF middlePoint, float f11) {
        j.h(oldPoint, "oldPoint");
        j.h(middlePoint, "middlePoint");
        float f12 = oldPoint.x;
        float f13 = middlePoint.x;
        float f14 = ((f12 - f13) * f11) + f13;
        float f15 = oldPoint.y;
        float f16 = middlePoint.y;
        float f17 = ((f15 - f16) * f11) + f16;
        b.f91293a.c("CommonMethod", "calculatePointAfterScale: \n oldPoint = " + oldPoint + " \n middlePoint = " + middlePoint + " \n scaleRatio = " + f11 + " \n newX = " + f14 + "  newY = " + f17);
        oldPoint.set(f14, f17);
    }

    public static final boolean k(float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float fAbs = f13 - Math.abs(f17);
        float fAbs2 = f15 + Math.abs(f17);
        float fAbs3 = f14 - Math.abs(f17);
        float fAbs4 = f16 + Math.abs(f17);
        if (fAbs <= f11 && f11 <= fAbs2) {
            if (fAbs3 <= f12 && f12 <= fAbs4) {
                return true;
            }
        }
        return false;
    }

    public static final boolean l(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        return k(i11, i12, i13, i14, i15, i16, i17);
    }

    public static final boolean m(Point point, Point rectPointA, Point rectPointB, int i11) {
        j.h(point, "point");
        j.h(rectPointA, "rectPointA");
        j.h(rectPointB, "rectPointB");
        return n(new PointF(point.x, point.y), new PointF(rectPointA.x, rectPointA.y), new PointF(rectPointB.x, rectPointB.y), i11);
    }

    public static final boolean n(PointF point, PointF rectPointA, PointF rectPointB, float f11) {
        j.h(point, "point");
        j.h(rectPointA, "rectPointA");
        j.h(rectPointB, "rectPointB");
        float fMin = Math.min(rectPointA.x, rectPointB.x) - Math.abs(f11);
        float fMax = Math.max(rectPointA.x, rectPointB.x) + Math.abs(f11);
        float fMin2 = Math.min(rectPointA.y, rectPointB.y) - Math.abs(f11);
        float fMax2 = Math.max(rectPointA.y, rectPointB.y) + Math.abs(f11);
        float f12 = point.x;
        if (fMin <= f12 && f12 <= fMax) {
            float f13 = point.y;
            if (fMin2 <= f13 && f13 <= fMax2) {
                return true;
            }
        }
        return false;
    }

    public static final boolean o(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        return f11 >= f15 - Math.abs(f19) && f12 >= f16 - Math.abs(f19) && f13 <= f17 + Math.abs(f19) && f14 <= f18 + Math.abs(f19);
    }

    public static final boolean p(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        return o(i11, i12, i13, i14, i15, i16, i17, i18, i19);
    }

    public static final float q(float f11, Context context) {
        j.h(context, "context");
        return TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics());
    }

    public static final int r(int i11, Context context) {
        j.h(context, "context");
        return (int) TypedValue.applyDimension(1, i11, context.getResources().getDisplayMetrics());
    }

    public static final String s(int i11, int i12) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11);
        sb2.append(StringUtil.COMMA);
        sb2.append(i12);
        return sb2.toString();
    }

    public static final String t(Point point) {
        j.h(point, "<this>");
        return s(point.x, point.y);
    }

    public static final PointF u(float f11, float f12, RobotMapAngle angle) {
        j.h(angle, "angle");
        int i11 = C0766a.f91292a[angle.ordinal()];
        if (i11 == 1) {
            return new PointF(f11, f12);
        }
        if (i11 == 2) {
            return new PointF(-f12, f11);
        }
        if (i11 == 3) {
            return new PointF(-f11, -f12);
        }
        if (i11 == 4) {
            return new PointF(f12, -f11);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String v(String accountId, String tag) {
        j.h(accountId, "accountId");
        j.h(tag, "tag");
        String str = accountId + '_' + tag + '_' + System.currentTimeMillis() + ((int) (Math.random() * ((double) 1000)));
        j.g(str, "StringBuilder()\n        …nt())\n        .toString()");
        return str;
    }

    public static /* synthetic */ String w(String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "admin";
        }
        if ((i11 & 2) != 0) {
            str2 = "partition";
        }
        return v(str, str2);
    }

    public static final List<Pair<PointF, PointF>> x(PointF linePoint1, PointF linePoint2, Map<String, com.tplink.libtprobotmapcommon.model.a> spacePointList) {
        j.h(linePoint1, "linePoint1");
        j.h(linePoint2, "linePoint2");
        j.h(spacePointList, "spacePointList");
        ArrayList arrayList = new ArrayList();
        float f11 = linePoint1.x;
        float f12 = linePoint1.y;
        float f13 = linePoint2.x;
        float f14 = linePoint2.y;
        float f15 = f13 - f11;
        float f16 = f14 - f12;
        double dG = g(f11, f12, f13, f14);
        double d11 = 0.1d;
        int i11 = (int) (dG / 0.1d);
        if (i11 >= 0) {
            int i12 = 0;
            PointF pointF = null;
            PointF pointF2 = null;
            while (true) {
                PointF pointF3 = pointF;
                double d12 = ((double) i12) * d11;
                PointF pointF4 = pointF2;
                int i13 = i12;
                float f17 = f11;
                float f18 = (float) (((double) f11) + ((((double) f15) * d12) / dG));
                float f19 = (float) (((double) f12) + ((d12 * ((double) f16)) / dG));
                float f21 = f12;
                if (!D(f18, f19, spacePointList, 0, 8, null)) {
                    if (pointF4 != null && pointF3 != null) {
                        arrayList.add(new Pair(pointF4, pointF3));
                    }
                    pointF = pointF3;
                    pointF2 = null;
                } else if (pointF4 == null) {
                    pointF2 = new PointF(f18, f19);
                    pointF = pointF3;
                } else {
                    pointF = new PointF(f18, f19);
                    pointF2 = pointF4;
                }
                if (i13 == i11) {
                    break;
                }
                i12 = i13 + 1;
                f12 = f21;
                f11 = f17;
                d11 = 0.1d;
            }
        }
        return arrayList;
    }

    public static final PointF y(PointF pointF, RobotMapAngle angle) {
        j.h(pointF, "<this>");
        j.h(angle, "angle");
        return u(pointF.x, pointF.y, angle);
    }

    public static final PointF z(float f11, float f12, RobotMapAngle angle) {
        j.h(angle, "angle");
        return F(f11, f12, RobotMapAngle.INSTANCE.a(360 - angle.getMAngle()));
    }
}
