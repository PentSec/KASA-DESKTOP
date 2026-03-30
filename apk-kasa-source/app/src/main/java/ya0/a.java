package ya0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import com.tplink.libtprobotmapcommon.enumclass.RobotRoomColor;
import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import com.tplink.libtprobotmapcommon.model.viewitem.AreaDrawableBean;
import com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean;
import com.tplink.libtprobotmapcommon.model.viewitem.d;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import kotlin.text.s;

/* JADX INFO: compiled from: MapViewDrawUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bU\u0010VJN\u0010\u0013\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010JV\u0010\u0017\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010JP\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0010Jì\u0001\u00106\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\f2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010)\u001a\u00020\u00052\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010+\u001a\u00020\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u0010/\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\f2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u00102\u001a\u00020\u00052\b\b\u0002\u00103\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00105\u001a\u000204Jø\u0001\u0010B\u001a\u00020\u00122\f\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u00109\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00072\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u0010/\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\f2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010&2\u0006\u0010=\u001a\u00020\u00102\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010?\u001a\u00020\f2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010A\u001a\u00020\f2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u00102\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00105\u001a\u000204Jl\u0010E\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010C\u001a\u00020\u00102\u0006\u0010D\u001a\u00020\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00105\u001a\u000204JF\u0010J\u001a\u00020\u00122\u0006\u0010G\u001a\u00020F2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00102\u0006\u0010H\u001a\u00020-2\u0006\u0010I\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eJ;\u0010N\u001a\u0004\u0018\u00010-2\u0006\u00105\u001a\u0002042\u0006\u0010\u001e\u001a\u00020\u001d2\u0010\b\u0002\u0010L\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010\u00022\b\u0010M\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bN\u0010OJ0\u0010T\u001a\u0004\u0018\u00010-2\u0006\u00105\u001a\u0002042\u0006\u0010P\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u0005¨\u0006W"}, d2 = {"Lya0/a;", "", "", "Lcom/tplink/libtprobotmapcommon/model/a;", "spaceList", "", "coordinateUnitSize", "Landroid/graphics/Point;", "minPoint", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "mapAngle", "mapMargin", "", "scaleRatio", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/Paint;", "paint", "Lpf0/j;", "g", "barrierList", "barrierWidth", "mapMinPoint", "c", "Lcom/tplink/libtprobotmapcommon/model/viewitem/b;", "robotPath", "pathPaint", "pathRegionPaint", "d", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "drawableBean", "coorUnitSize", "", "editable", PreviewAudio.AUDIO_DISABLE, "originPoint", "wallPaint", "wallWidth", "Landroid/graphics/DashPathEffect;", "wallDashedEffect", "endpointOuterPaint", "endpointOuterRadius", "endpointInnerPaint", "endpointInnerRadius", "bitmapPaint", "Landroid/graphics/Bitmap;", "deleteIconBitmap", "deleteIconRadius", "deleteIconMargin", "textPaint", "textSize", "textMargin", "Landroid/content/Context;", "context", "h", "Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean;", "areaDrawableBeanList", "drawOutlineOnly", "outlinePaint", "outlineWidth", "areaDashedEffect", "innerPaint", "cornerOuterPaint", "cornerPointOuterRadius", "cornerInnerPaint", "cornerPointInnerRadius", "a", "dividerPaint", "dividerWidth", "e", "Lcom/tplink/libtprobotmapcommon/model/viewitem/RoomDrawableBean;", "roomDrawableBean", "iconBitmap", "iconSize", "f", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapViewItem;", "viewItems", "maxBitmapByte", "k", "(Landroid/content/Context;Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;Ljava/util/List;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "resId", "tintColorId", "width", "height", "j", "<init>", "()V", "libtprobotmaprender_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f93186a = new a();

    private a() {
    }

    public static /* synthetic */ void b(a aVar, List list, RobotMapDrawableBean robotMapDrawableBean, int i11, boolean z11, boolean z12, boolean z13, float f11, int i12, Point point, Paint paint, Bitmap bitmap, float f12, Paint paint2, float f13, DashPathEffect dashPathEffect, Paint paint3, Paint paint4, float f14, Paint paint5, float f15, Paint paint6, int i13, Canvas canvas, Context context, int i14, Object obj) {
        aVar.a(list, robotMapDrawableBean, i11, (i14 & 8) != 0 ? false : z11, (i14 & 16) != 0 ? false : z12, (i14 & 32) != 0 ? false : z13, (i14 & 64) != 0 ? 1.0f : f11, (i14 & 128) != 0 ? 0 : i12, (i14 & 256) != 0 ? new Point(0, 0) : point, (i14 & 512) != 0 ? null : paint, (i14 & 1024) != 0 ? null : bitmap, (i14 & 2048) != 0 ? 0.0f : f12, paint2, f13, (i14 & 16384) != 0 ? null : dashPathEffect, paint3, (65536 & i14) != 0 ? null : paint4, (131072 & i14) != 0 ? 0.0f : f14, (262144 & i14) != 0 ? null : paint5, (524288 & i14) != 0 ? 0.0f : f15, (1048576 & i14) != 0 ? null : paint6, (i14 & 2097152) != 0 ? 0 : i13, canvas, context);
    }

    public static /* synthetic */ void i(a aVar, RobotMapDrawableBean robotMapDrawableBean, int i11, boolean z11, boolean z12, float f11, int i12, Point point, Paint paint, float f12, DashPathEffect dashPathEffect, Paint paint2, int i13, Paint paint3, int i14, Paint paint4, Bitmap bitmap, int i15, float f13, Paint paint5, int i16, float f14, Canvas canvas, Context context, int i17, Object obj) {
        aVar.h(robotMapDrawableBean, i11, (i17 & 4) != 0 ? false : z11, (i17 & 8) != 0 ? false : z12, (i17 & 16) != 0 ? 1.0f : f11, (i17 & 32) != 0 ? 0 : i12, (i17 & 64) != 0 ? new Point(0, 0) : point, paint, f12, (i17 & 512) != 0 ? null : dashPathEffect, (i17 & 1024) != 0 ? null : paint2, (i17 & 2048) != 0 ? 0 : i13, (i17 & 4096) != 0 ? null : paint3, (i17 & 8192) != 0 ? 0 : i14, (i17 & 16384) != 0 ? null : paint4, (32768 & i17) != 0 ? null : bitmap, (65536 & i17) != 0 ? 0 : i15, (131072 & i17) != 0 ? 0.0f : f13, (262144 & i17) != 0 ? null : paint5, (524288 & i17) != 0 ? 0 : i16, (i17 & 1048576) != 0 ? 0.0f : f14, canvas, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.util.List<com.tplink.libtprobotmapcommon.model.viewitem.AreaDrawableBean> r25, com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean r26, int r27, boolean r28, boolean r29, boolean r30, float r31, int r32, android.graphics.Point r33, android.graphics.Paint r34, android.graphics.Bitmap r35, float r36, android.graphics.Paint r37, float r38, android.graphics.DashPathEffect r39, android.graphics.Paint r40, android.graphics.Paint r41, float r42, android.graphics.Paint r43, float r44, android.graphics.Paint r45, int r46, android.graphics.Canvas r47, android.content.Context r48) {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ya0.a.a(java.util.List, com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean, int, boolean, boolean, boolean, float, int, android.graphics.Point, android.graphics.Paint, android.graphics.Bitmap, float, android.graphics.Paint, float, android.graphics.DashPathEffect, android.graphics.Paint, android.graphics.Paint, float, android.graphics.Paint, float, android.graphics.Paint, int, android.graphics.Canvas, android.content.Context):void");
    }

    public final void c(List<com.tplink.libtprobotmapcommon.model.a> barrierList, int i11, int i12, Point mapMinPoint, RobotMapAngle mapAngle, int i13, float f11, Canvas canvas, Paint paint) {
        j.h(barrierList, "barrierList");
        j.h(mapMinPoint, "mapMinPoint");
        j.h(mapAngle, "mapAngle");
        j.h(canvas, "canvas");
        j.h(paint, "paint");
        Rect rect = new Rect();
        float f12 = i12 * f11;
        Iterator<com.tplink.libtprobotmapcommon.model.a> it = barrierList.iterator();
        while (it.hasNext()) {
            Point pointB = it.next().b(mapAngle);
            float f13 = i13 * f11;
            float f14 = ((pointB.x - mapMinPoint.x) * f12) + f13;
            float f15 = ((pointB.y - mapMinPoint.y) * f12) + f13;
            float f16 = (i11 * f11) / 2.0f;
            rect.set((int) (f14 - f16), (int) (f15 - f16), (int) (f14 + f16), (int) (f15 + f16));
            canvas.drawRect(rect, paint);
        }
    }

    public final void d(com.tplink.libtprobotmapcommon.model.viewitem.b robotPath, int i11, Point minPoint, RobotMapAngle mapAngle, int i12, float f11, Canvas canvas, Paint pathPaint, Paint pathRegionPaint) {
        j.h(robotPath, "robotPath");
        j.h(minPoint, "minPoint");
        j.h(mapAngle, "mapAngle");
        j.h(canvas, "canvas");
        j.h(pathPaint, "pathPaint");
        j.h(pathRegionPaint, "pathRegionPaint");
        float f12 = i11 * f11;
        Matrix matrix = new Matrix();
        matrix.postTranslate(-minPoint.x, -minPoint.y);
        matrix.postScale(f12, f12);
        float f13 = i12 * f11;
        matrix.postTranslate(f13, f13);
        Path path = new Path();
        path.addPath(robotPath.a(mapAngle), matrix);
        Path path2 = new Path();
        path2.addPath(robotPath.c(mapAngle), matrix);
        canvas.drawPath(path, pathPaint);
        canvas.drawPath(path2, pathRegionPaint);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean r18, int r19, float r20, android.graphics.Paint r21, int r22, android.graphics.DashPathEffect r23, android.graphics.Paint r24, int r25, android.graphics.Paint r26, int r27, android.graphics.Canvas r28, android.content.Context r29) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ya0.a.e(com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean, int, float, android.graphics.Paint, int, android.graphics.DashPathEffect, android.graphics.Paint, int, android.graphics.Paint, int, android.graphics.Canvas, android.content.Context):void");
    }

    public final void f(RoomDrawableBean roomDrawableBean, int i11, RobotMapAngle mapAngle, float f11, Paint bitmapPaint, Bitmap iconBitmap, int i12, Canvas canvas) {
        j.h(roomDrawableBean, "roomDrawableBean");
        j.h(mapAngle, "mapAngle");
        j.h(bitmapPaint, "bitmapPaint");
        j.h(iconBitmap, "iconBitmap");
        j.h(canvas, "canvas");
        Matrix matrix = new Matrix();
        float width = iconBitmap.getWidth() / 2.0f;
        float f12 = i12 * f11;
        float f13 = f12 / (2 * width);
        matrix.postScale(f13, f13, width, width);
        matrix.postTranslate((roomDrawableBean.j(mapAngle).x * i11) - width, ((roomDrawableBean.j(mapAngle).y * i11) - width) - f12);
        canvas.drawBitmap(iconBitmap, matrix, bitmapPaint);
    }

    public final void g(List<com.tplink.libtprobotmapcommon.model.a> spaceList, int i11, Point minPoint, RobotMapAngle mapAngle, int i12, float f11, Canvas canvas, Paint paint) {
        j.h(spaceList, "spaceList");
        j.h(minPoint, "minPoint");
        j.h(mapAngle, "mapAngle");
        j.h(canvas, "canvas");
        j.h(paint, "paint");
        Rect rect = new Rect();
        Iterator<com.tplink.libtprobotmapcommon.model.a> it = spaceList.iterator();
        while (it.hasNext()) {
            Point pointB = it.next().b(mapAngle);
            float f12 = i11 * f11;
            float f13 = i12 * f11;
            float f14 = ((pointB.x - minPoint.x) * f12) + f13;
            float f15 = ((pointB.y - minPoint.y) * f12) + f13;
            float f16 = f12 / 2.0f;
            rect.set((int) (f14 - f16), (int) (f15 - f16), (int) (f14 + f16), (int) (f15 + f16));
            canvas.drawRect(rect, paint);
        }
    }

    public final void h(RobotMapDrawableBean robotMapDrawableBean, int i11, boolean z11, boolean z12, float f11, int i12, Point point, Paint paint, float f12, DashPathEffect dashPathEffect, Paint paint2, int i13, Paint paint3, int i14, Paint paint4, Bitmap bitmap, int i15, float f13, Paint paint5, int i16, float f14, Canvas canvas, Context context) {
        float f15;
        char c11;
        RobotMapDrawableBean drawableBean = robotMapDrawableBean;
        Point originPoint = point;
        Paint wallPaint = paint;
        Paint paint6 = paint2;
        Paint paint7 = paint3;
        j.h(drawableBean, "drawableBean");
        j.h(originPoint, "originPoint");
        j.h(wallPaint, "wallPaint");
        j.h(canvas, "canvas");
        j.h(context, "context");
        List<d> listG = z11 ? robotMapDrawableBean.G() : robotMapDrawableBean.u0();
        if (listG == null) {
            return;
        }
        int mAreaUnit = robotMapDrawableBean.getMAreaUnit();
        String string = mAreaUnit == 0 ? context.getString(com.tplink.libtprobotmaprender.d.unit_meter) : context.getString(com.tplink.libtprobotmaprender.d.unit_feet);
        j.g(string, "if (areaUnit == 0) {\n   …ring.unit_feet)\n        }");
        RobotMapAngle mAngle = robotMapDrawableBean.getMAngle();
        int iT = robotMapDrawableBean.T();
        int size = listG.size() - 1;
        while (-1 < size) {
            d dVar = listG.get(size);
            boolean z13 = z11 && !z12 && drawableBean.D0(dVar);
            int i17 = size;
            float f16 = i11;
            int i18 = iT;
            float f17 = i12;
            float f18 = ((dVar.h(mAngle).x - originPoint.x) * f16) + f17;
            float f19 = ((dVar.h(mAngle).y - originPoint.y) * f16) + f17;
            String str = string;
            float f21 = ((dVar.j(mAngle).x - originPoint.x) * f16) + f17;
            float f22 = f17 + ((dVar.j(mAngle).y - originPoint.y) * f16);
            wallPaint.setStrokeWidth(f12 * f11);
            wallPaint.setPathEffect(z13 ? dashPathEffect : null);
            RobotMapAngle robotMapAngle = mAngle;
            List<d> list = listG;
            canvas.drawLine(f18, f19, f21, f22, paint);
            if (!z11 || z12 || paint6 == null || paint7 == null) {
                f15 = f22;
            } else {
                float f23 = i13 * f11;
                float f24 = i14 * f11;
                canvas.drawCircle(f18, f19, f23, paint6);
                canvas.drawCircle(f18, f19, f24, paint7);
                f15 = f22;
                canvas.drawCircle(f21, f15, f23, paint6);
                canvas.drawCircle(f21, f15, f24, paint7);
            }
            if (z13) {
                double d11 = va0.a.d(new PointF(f18, f19), new PointF(f21, f15));
                Matrix matrix = new Matrix();
                matrix.setRotate((float) d11, f18, f19);
                float fG = ((float) (va0.a.g(f18, f19, f21, f15) / ((double) 2))) + f18;
                float f25 = i15;
                float f26 = i16;
                float[] fArr = {fG, f19 - ((f13 + f25) * f11), fG, f19 + ((f14 + f26) * f11)};
                matrix.mapPoints(fArr);
                if (paint4 == null || bitmap == null) {
                    c11 = 2;
                } else {
                    float f27 = fArr[0];
                    float f28 = fArr[1];
                    float f29 = f25 * f11;
                    canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect((int) (f27 - f29), (int) (f28 - f29), (int) (f27 + f29), (int) (f28 + f29)), paint4);
                    c11 = 2;
                }
                float f31 = fArr[c11];
                float f32 = fArr[3];
                if (paint5 != null) {
                    double d12 = ((dVar.d() * ((double) (mAreaUnit == 0 ? 1.0f : 3.28f))) * ((double) i18)) / ((double) 1000);
                    paint5.setTextSize(f26 * f11);
                    paint5.setTextAlign(Paint.Align.CENTER);
                    p pVar = p.f81172a;
                    String str2 = String.format("%.1f%s", Arrays.copyOf(new Object[]{Double.valueOf(d12), str}, 2));
                    j.g(str2, "format(format, *args)");
                    canvas.drawText(str2, f31, f32, paint5);
                }
            }
            originPoint = point;
            paint6 = paint2;
            paint7 = paint3;
            size = i17 - 1;
            iT = i18;
            string = str;
            mAngle = robotMapAngle;
            listG = list;
            drawableBean = robotMapDrawableBean;
            wallPaint = paint;
        }
    }

    public final Bitmap j(Context context, int resId, int tintColorId, int width, int height) {
        Bitmap bitmapCreateBitmap;
        j.h(context, "context");
        Drawable drawable = ContextCompat.getDrawable(context, resId);
        Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
        if (drawableMutate == null || (bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)) == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableMutate.setTint(ContextCompat.getColor(context, tintColorId));
        drawableMutate.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableMutate.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final Bitmap k(Context context, RobotMapDrawableBean drawableBean, List<? extends RobotMapViewItem> viewItems, Integer maxBitmapByte) {
        Bitmap bitmap;
        Canvas canvas;
        List<AreaDrawableBean> listI;
        j.h(context, "context");
        j.h(drawableBean, "drawableBean");
        int iR = va0.a.r(5, context);
        int iR2 = va0.a.r(40, context);
        int i11 = iR2 * 2;
        int iV0 = (drawableBean.v0() * iR) + i11;
        int iJ = (drawableBean.J() * iR) + i11;
        pf0.j jVar = null;
        if (iV0 <= 0 || iJ <= 0) {
            return null;
        }
        float fSqrt = (iV0 * iJ) * 2 > 10485760 ? (float) Math.sqrt(10485760 / (r4 * 2.0f)) : 1.0f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (iV0 * fSqrt), (int) (iJ * fSqrt), Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        List<RoomDrawableBean> listI0 = drawableBean.i0();
        boolean z11 = false;
        if (listI0 != null) {
            if (!(!listI0.isEmpty())) {
                listI0 = null;
            }
            if (listI0 != null) {
                int iIntValue = 0;
                for (Object obj : listI0) {
                    int i12 = iIntValue + 1;
                    if (iIntValue < 0) {
                        r.r();
                    }
                    RoomDrawableBean roomDrawableBean = (RoomDrawableBean) obj;
                    RobotRoomColor mColor = roomDrawableBean.getMColor();
                    if (mColor == null) {
                        RobotRoomColor[] robotRoomColorArrValues = RobotRoomColor.values();
                        Integer numK = s.k(roomDrawableBean.getMRoomId());
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        }
                        mColor = robotRoomColorArrValues[iIntValue % robotRoomColorArrValues.length];
                    }
                    Paint paint = new Paint();
                    paint.setColor(ContextCompat.getColor(context, mColor.getColorId()));
                    f93186a.g(roomDrawableBean.y(), iR, drawableBean.Y(), drawableBean.getMAngle(), iR2, fSqrt, canvas2, paint);
                    iIntValue = i12;
                }
                Paint paint2 = new Paint();
                paint2.setColor(ContextCompat.getColor(context, com.tplink.libtprobotmaprender.a.robot_map_undefined));
                f93186a.g(drawableBean.t0(), iR, drawableBean.Y(), drawableBean.getMAngle(), iR2, fSqrt, canvas2, paint2);
                jVar = pf0.j.f86523a;
            }
        }
        if (jVar == null) {
            a aVar = f93186a;
            Paint paint3 = new Paint();
            paint3.setColor(ContextCompat.getColor(context, com.tplink.libtprobotmaprender.a.robot_map_space));
            aVar.g(drawableBean.q0(), iR, drawableBean.Y(), drawableBean.getMAngle(), iR2, fSqrt, canvas2, paint3);
        }
        Paint paint4 = new Paint();
        paint4.setColor(ContextCompat.getColor(context, com.tplink.libtprobotmaprender.a.robot_map_barrier));
        a aVar2 = f93186a;
        aVar2.c(drawableBean.x(), va0.a.r(5, context), iR, drawableBean.Y(), drawableBean.getMAngle(), iR2, fSqrt, canvas2, paint4);
        Paint paint5 = new Paint();
        paint5.setColor(ContextCompat.getColor(context, com.tplink.libtprobotmaprender.a.virtual_wall_color));
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setAntiAlias(true);
        if (viewItems != null && viewItems.contains(RobotMapViewItem.VIRTUAL_WALL)) {
            canvas = canvas2;
            bitmap = bitmapCreateBitmap;
            i(aVar2, drawableBean, iR, false, false, fSqrt, iR2, drawableBean.Y(), paint5, va0.a.r(2, context), null, null, 0, null, 0, null, null, 0, 0.0f, null, 0, 0.0f, canvas, context, 2096652, null);
        } else {
            bitmap = bitmapCreateBitmap;
            canvas = canvas2;
        }
        Paint paint6 = new Paint();
        paint6.setColor(ContextCompat.getColor(context, com.tplink.libtprobotmaprender.a.exclusion_area_inner_color));
        paint6.setDither(true);
        paint6.setAntiAlias(true);
        Paint paint7 = new Paint();
        paint7.setStyle(Paint.Style.STROKE);
        paint7.setColor(ContextCompat.getColor(context, com.tplink.libtprobotmaprender.a.exclusion_area_outline_color));
        paint7.setDither(true);
        paint7.setAntiAlias(true);
        int iR3 = va0.a.r(2, context);
        if (viewItems != null && viewItems.contains(RobotMapViewItem.EXCLUSION_AREA)) {
            z11 = true;
        }
        if (z11 && (listI = drawableBean.I()) != null) {
            b(aVar2, listI, drawableBean, iR, false, false, false, fSqrt, iR2, drawableBean.Y(), null, null, 0.0f, paint7, iR3, null, paint6, null, 0.0f, null, 0.0f, null, 0, canvas, context, 4148792, null);
        }
        int byteCount = bitmap.getByteCount() / (maxBitmapByte != null ? maxBitmapByte.intValue() : bitmap.getByteCount());
        return byteCount > 1 ? Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / byteCount, bitmap.getHeight() / byteCount, true) : bitmap;
    }
}
