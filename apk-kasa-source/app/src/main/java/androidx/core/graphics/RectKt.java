package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import com.tplinkra.common.listing.OrFilter;
import kotlin.Metadata;

/* JADX INFO: compiled from: Rect.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\f\u001a\u0015\u0010\u0000\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0087\f\u001a\r\u0010\u0004\u001a\u00020\u0005*\u00020\u0001H\u0086\n\u001a\r\u0010\u0004\u001a\u00020\u0006*\u00020\u0003H\u0086\n\u001a\r\u0010\u0007\u001a\u00020\u0005*\u00020\u0001H\u0086\n\u001a\r\u0010\u0007\u001a\u00020\u0006*\u00020\u0003H\u0086\n\u001a\r\u0010\b\u001a\u00020\u0005*\u00020\u0001H\u0086\n\u001a\r\u0010\b\u001a\u00020\u0006*\u00020\u0003H\u0086\n\u001a\r\u0010\t\u001a\u00020\u0005*\u00020\u0001H\u0086\n\u001a\r\u0010\t\u001a\u00020\u0006*\u00020\u0003H\u0086\n\u001a\u0015\u0010\n\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0086\n\u001a\u0015\u0010\n\u001a\u00020\u000b*\u00020\u00032\u0006\u0010\f\u001a\u00020\u000eH\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\rH\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0011*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0005H\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000eH\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0006H\u0086\n\u001a\u0015\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\f\u001a\u0015\u0010\u0012\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\f\u001a\u0015\u0010\u0013\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\rH\u0086\n\u001a\u0015\u0010\u0013\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\u0013\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0005H\u0086\n\u001a\u0015\u0010\u0013\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000eH\u0086\n\u001a\u0015\u0010\u0013\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\n\u001a\u0015\u0010\u0013\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0006H\u0086\n\u001a\u0015\u0010\u0014\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0005H\u0086\n\u001a\u0015\u0010\u0014\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0006H\u0086\n\u001a\u0015\u0010\u0014\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0005H\u0086\n\u001a\r\u0010\u0016\u001a\u00020\u0001*\u00020\u0003H\u0086\b\u001a\r\u0010\u0017\u001a\u00020\u0003*\u00020\u0001H\u0086\b\u001a\r\u0010\u0018\u001a\u00020\u0011*\u00020\u0001H\u0086\b\u001a\r\u0010\u0018\u001a\u00020\u0011*\u00020\u0003H\u0086\b\u001a\u0015\u0010\u0019\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u0086\b\u001a\u0015\u0010\u001c\u001a\u00020\u0011*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\f\u001a\u0015\u0010\u001c\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\f¨\u0006\u001d"}, d2 = {"and", "Landroid/graphics/Rect;", "r", "Landroid/graphics/RectF;", "component1", "", "", "component2", "component3", "component4", "contains", "", "p", "Landroid/graphics/Point;", "Landroid/graphics/PointF;", "minus", "xy", "Landroid/graphics/Region;", OrFilter.FILTER_TYPE, "plus", "times", "factor", "toRect", "toRectF", "toRegion", "transform", "m", "Landroid/graphics/Matrix;", "xor", "core-ktx_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class RectKt {
    @SuppressLint({"CheckResult"})
    public static final Rect and(Rect rect, Rect r11) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        kotlin.jvm.internal.j.h(r11, "r");
        Rect rect2 = new Rect(rect);
        rect2.intersect(r11);
        return rect2;
    }

    public static final int component1(Rect rect) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        return rect.left;
    }

    public static final int component2(Rect rect) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        return rect.top;
    }

    public static final int component3(Rect rect) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        return rect.right;
    }

    public static final int component4(Rect rect) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        return rect.bottom;
    }

    public static final boolean contains(Rect rect, Point p11) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        return rect.contains(p11.x, p11.y);
    }

    public static final Region minus(Rect rect, Rect r11) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        kotlin.jvm.internal.j.h(r11, "r");
        Region region = new Region(rect);
        region.op(r11, Region.Op.DIFFERENCE);
        return region;
    }

    public static final Rect or(Rect rect, Rect r11) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        kotlin.jvm.internal.j.h(r11, "r");
        Rect rect2 = new Rect(rect);
        rect2.union(r11);
        return rect2;
    }

    public static final Rect plus(Rect rect, Rect r11) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        kotlin.jvm.internal.j.h(r11, "r");
        Rect rect2 = new Rect(rect);
        rect2.union(r11);
        return rect2;
    }

    public static final Rect times(Rect rect, int i11) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        Rect rect2 = new Rect(rect);
        rect2.top *= i11;
        rect2.left *= i11;
        rect2.right *= i11;
        rect2.bottom *= i11;
        return rect2;
    }

    public static final Rect toRect(RectF rectF) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        Rect rect = new Rect();
        rectF.roundOut(rect);
        return rect;
    }

    public static final RectF toRectF(Rect rect) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        return new RectF(rect);
    }

    public static final Region toRegion(Rect rect) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        return new Region(rect);
    }

    public static final RectF transform(RectF rectF, Matrix m11) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        kotlin.jvm.internal.j.h(m11, "m");
        m11.mapRect(rectF);
        return rectF;
    }

    public static final Region xor(Rect rect, Rect r11) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        kotlin.jvm.internal.j.h(r11, "r");
        Region region = new Region(rect);
        region.op(r11, Region.Op.XOR);
        return region;
    }

    public static final float component1(RectF rectF) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        return rectF.left;
    }

    public static final float component2(RectF rectF) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        return rectF.top;
    }

    public static final float component3(RectF rectF) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        return rectF.right;
    }

    public static final float component4(RectF rectF) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        return rectF.bottom;
    }

    public static final boolean contains(RectF rectF, PointF p11) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        return rectF.contains(p11.x, p11.y);
    }

    public static final Region toRegion(RectF rectF) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        Rect rect = new Rect();
        rectF.roundOut(rect);
        return new Region(rect);
    }

    @SuppressLint({"CheckResult"})
    public static final RectF and(RectF rectF, RectF r11) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        kotlin.jvm.internal.j.h(r11, "r");
        RectF rectF2 = new RectF(rectF);
        rectF2.intersect(r11);
        return rectF2;
    }

    public static final Region minus(RectF rectF, RectF r11) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        kotlin.jvm.internal.j.h(r11, "r");
        Rect rect = new Rect();
        rectF.roundOut(rect);
        Region region = new Region(rect);
        Rect rect2 = new Rect();
        r11.roundOut(rect2);
        region.op(rect2, Region.Op.DIFFERENCE);
        return region;
    }

    public static final RectF or(RectF rectF, RectF r11) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        kotlin.jvm.internal.j.h(r11, "r");
        RectF rectF2 = new RectF(rectF);
        rectF2.union(r11);
        return rectF2;
    }

    public static final RectF plus(RectF rectF, RectF r11) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        kotlin.jvm.internal.j.h(r11, "r");
        RectF rectF2 = new RectF(rectF);
        rectF2.union(r11);
        return rectF2;
    }

    public static final Region xor(RectF rectF, RectF r11) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        kotlin.jvm.internal.j.h(r11, "r");
        Rect rect = new Rect();
        rectF.roundOut(rect);
        Region region = new Region(rect);
        Rect rect2 = new Rect();
        r11.roundOut(rect2);
        region.op(rect2, Region.Op.XOR);
        return region;
    }

    public static final Rect plus(Rect rect, int i11) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        Rect rect2 = new Rect(rect);
        rect2.offset(i11, i11);
        return rect2;
    }

    public static final RectF times(RectF rectF, float f11) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        RectF rectF2 = new RectF(rectF);
        rectF2.top *= f11;
        rectF2.left *= f11;
        rectF2.right *= f11;
        rectF2.bottom *= f11;
        return rectF2;
    }

    public static final RectF plus(RectF rectF, float f11) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(f11, f11);
        return rectF2;
    }

    public static final Rect plus(Rect rect, Point xy2) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        kotlin.jvm.internal.j.h(xy2, "xy");
        Rect rect2 = new Rect(rect);
        rect2.offset(xy2.x, xy2.y);
        return rect2;
    }

    public static final Rect minus(Rect rect, int i11) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        Rect rect2 = new Rect(rect);
        int i12 = -i11;
        rect2.offset(i12, i12);
        return rect2;
    }

    public static final RectF plus(RectF rectF, PointF xy2) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        kotlin.jvm.internal.j.h(xy2, "xy");
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(xy2.x, xy2.y);
        return rectF2;
    }

    public static final RectF times(RectF rectF, int i11) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        float f11 = i11;
        RectF rectF2 = new RectF(rectF);
        rectF2.top *= f11;
        rectF2.left *= f11;
        rectF2.right *= f11;
        rectF2.bottom *= f11;
        return rectF2;
    }

    public static final RectF minus(RectF rectF, float f11) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        RectF rectF2 = new RectF(rectF);
        float f12 = -f11;
        rectF2.offset(f12, f12);
        return rectF2;
    }

    public static final Rect minus(Rect rect, Point xy2) {
        kotlin.jvm.internal.j.h(rect, "<this>");
        kotlin.jvm.internal.j.h(xy2, "xy");
        Rect rect2 = new Rect(rect);
        rect2.offset(-xy2.x, -xy2.y);
        return rect2;
    }

    public static final RectF minus(RectF rectF, PointF xy2) {
        kotlin.jvm.internal.j.h(rectF, "<this>");
        kotlin.jvm.internal.j.h(xy2, "xy");
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(-xy2.x, -xy2.y);
        return rectF2;
    }
}
