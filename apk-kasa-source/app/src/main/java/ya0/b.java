package ya0;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Log;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import com.tplink.libtprobotmapcommon.model.viewitem.AreaDrawableBean;
import com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean;
import com.tplink.libtprobotmapcommon.model.viewitem.c;
import com.tplink.libtprobotmapcommon.model.viewitem.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: MapViewOperationUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b1\u00102JG\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ9\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001bJA\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#J?\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011¢\u0006\u0004\b$\u0010#J@\u0010(\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011J&\u0010*\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u0012\u0010,\u001a\u0004\u0018\u00010+2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002J\u0006\u0010-\u001a\u00020\u0006R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010.R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010.¨\u00063"}, d2 = {"Lya0/b;", "", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "drawableBean", "Landroid/graphics/Matrix;", "mapMatrix", "", "coordinateUnitSize", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "endPointRadius", "deleteIconRadius", "deleteIconMargin", "d", "(Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;Landroid/graphics/Matrix;ILandroid/view/MotionEvent;III)Ljava/lang/Integer;", "Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean$Companion$RobotAreaCategory;", "areaCategory", "", "areaDeletePointRadius", "areaCornerPointRadius", "b", "(Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean$Companion$RobotAreaCategory;Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;Landroid/graphics/Matrix;ILandroid/view/MotionEvent;FF)Ljava/lang/Integer;", "robotMapDrawableBean", "c", "(Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;Landroid/graphics/Matrix;ILandroid/view/MotionEvent;)Ljava/lang/Integer;", "endpointRadius", "a", "(Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;Landroid/graphics/Matrix;ILandroid/view/MotionEvent;I)Ljava/lang/Integer;", "pointSize", "e", "curScaleRatio", "curOperationMode", "dx", "dy", "i", "(Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;IFIFF)Ljava/lang/Integer;", "h", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapViewItem;", "curSelectedItem", "", "g", "Lpf0/j;", "k", "Lcom/tplink/libtprobotmapcommon/model/viewitem/a;", "j", "f", "I", "mTouchingPartitionIndex", "mTouchingErrorPointIndex", "<init>", "()V", "libtprobotmaprender_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f93187a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static int mTouchingPartitionIndex = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static int mTouchingErrorPointIndex = -1;

    /* JADX INFO: compiled from: MapViewOperationUtil.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f93190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f93191b;

        static {
            int[] iArr = new int[AreaDrawableBean.Companion.RobotAreaCategory.values().length];
            try {
                iArr[AreaDrawableBean.Companion.RobotAreaCategory.EXCLUSION_AREA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AreaDrawableBean.Companion.RobotAreaCategory.DRY_AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AreaDrawableBean.Companion.RobotAreaCategory.CLEAN_AREA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f93190a = iArr;
            int[] iArr2 = new int[RobotMapViewItem.values().length];
            try {
                iArr2[RobotMapViewItem.EXCLUSION_AREA.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RobotMapViewItem.CLEAN_AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f93191b = iArr2;
        }
    }

    private b() {
    }

    public final Integer a(RobotMapDrawableBean drawableBean, Matrix mapMatrix, int coordinateUnitSize, MotionEvent event, int endpointRadius) {
        RoomDrawableBean roomDrawableBeanK;
        c mDivider;
        int i11;
        j.h(mapMatrix, "mapMatrix");
        j.h(event, "event");
        if (drawableBean == null || (roomDrawableBeanK = drawableBean.K()) == null || (mDivider = roomDrawableBeanK.getMDivider()) == null) {
            return null;
        }
        float f11 = coordinateUnitSize;
        float[] fArr = {mDivider.b(drawableBean.getMAngle()).x * f11, mDivider.b(drawableBean.getMAngle()).y * f11, mDivider.d(drawableBean.getMAngle()).x * f11, mDivider.d(drawableBean.getMAngle()).y * f11};
        mapMatrix.mapPoints(fArr);
        PointF pointF = new PointF(fArr[0], fArr[1]);
        PointF pointF2 = new PointF(fArr[2], fArr[3]);
        PointF pointF3 = new PointF(event.getX(), event.getY());
        double d11 = ((double) endpointRadius) * 3.5d;
        if (va0.a.i(pointF, pointF3) < d11) {
            i11 = 16;
        } else if (va0.a.i(pointF2, pointF3) < d11) {
            i11 = 17;
        } else {
            float f12 = endpointRadius * 3.5f;
            if (!va0.a.n(pointF3, pointF, pointF2, f12) || va0.a.f(pointF3, pointF, pointF2) >= f12) {
                return null;
            }
            i11 = 15;
        }
        return i11;
    }

    public final Integer b(AreaDrawableBean.Companion.RobotAreaCategory areaCategory, RobotMapDrawableBean drawableBean, Matrix mapMatrix, int coordinateUnitSize, MotionEvent event, float areaDeletePointRadius, float areaCornerPointRadius) {
        List<AreaDrawableBean> listE;
        Matrix mapMatrix2 = mapMatrix;
        j.h(areaCategory, "areaCategory");
        j.h(drawableBean, "drawableBean");
        j.h(mapMatrix2, "mapMatrix");
        j.h(event, "event");
        mTouchingPartitionIndex = -1;
        int i11 = a.f93190a[areaCategory.ordinal()];
        int i12 = 2;
        char c11 = 1;
        if (i11 == 1) {
            listE = drawableBean.E();
        } else if (i11 == 2) {
            listE = drawableBean.D();
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            listE = drawableBean.C();
        }
        int size = listE.size();
        char c12 = 0;
        int i13 = 0;
        Integer num = null;
        while (i13 < size) {
            AreaDrawableBean areaDrawableBean = listE.get(i13);
            float[] fArr = new float[4];
            float f11 = coordinateUnitSize;
            fArr[c12] = areaDrawableBean.n(drawableBean.getMAngle()) * f11;
            fArr[c11] = areaDrawableBean.p(drawableBean.getMAngle()) * f11;
            fArr[i12] = areaDrawableBean.i(drawableBean.getMAngle()) * f11;
            fArr[3] = areaDrawableBean.k(drawableBean.getMAngle()) * f11;
            mapMatrix2.mapPoints(fArr);
            float f12 = fArr[c12];
            float f13 = fArr[c11];
            float f14 = fArr[i12];
            float f15 = fArr[3];
            if (va0.a.g(event.getX(), event.getY(), f12, f13) < i12 * areaDeletePointRadius) {
                num = 22;
            } else {
                double d11 = ((double) areaCornerPointRadius) * 3.5d;
                if (va0.a.g(event.getX(), event.getY(), f14, f13) < d11) {
                    num = 7;
                } else if (va0.a.g(event.getX(), event.getY(), f12, f15) < d11) {
                    num = 8;
                } else if (va0.a.g(event.getX(), event.getY(), f14, f15) < d11) {
                    num = 9;
                } else {
                    float f16 = 3.5f * areaCornerPointRadius;
                    if (va0.a.k(event.getX(), event.getY(), f12, f13, f12, f15, f16)) {
                        num = 10;
                    } else if (va0.a.k(event.getX(), event.getY(), f12, f13, f14, f13, f16)) {
                        num = 11;
                    } else if (va0.a.k(event.getX(), event.getY(), f14, f13, f14, f15, f16)) {
                        num = 12;
                    } else if (va0.a.k(event.getX(), event.getY(), f12, f15, f14, f15, f16)) {
                        num = 13;
                    } else if (va0.a.k(event.getX(), event.getY(), f12, f13, f14, f15, f16)) {
                        num = 5;
                    }
                }
            }
            if (num != null) {
                int iIntValue = num.intValue();
                if (i13 != 0) {
                    listE.remove(i13);
                    listE.add(0, areaDrawableBean);
                }
                drawableBean.h1(areaDrawableBean);
                return Integer.valueOf(iIntValue);
            }
            i13++;
            mapMatrix2 = mapMatrix;
            c12 = 0;
            i12 = 2;
            c11 = 1;
        }
        drawableBean.h1(null);
        return null;
    }

    public final Integer c(RobotMapDrawableBean robotMapDrawableBean, Matrix mapMatrix, int coordinateUnitSize, MotionEvent event) {
        j.h(robotMapDrawableBean, "robotMapDrawableBean");
        j.h(mapMatrix, "mapMatrix");
        j.h(event, "event");
        List<RoomDrawableBean> listI0 = robotMapDrawableBean.i0();
        if (listI0 == null) {
            return null;
        }
        int size = listI0.size();
        char c11 = 0;
        int i11 = 0;
        Integer num = null;
        while (i11 < size) {
            RoomDrawableBean roomDrawableBean = listI0.get(i11);
            Matrix matrix = new Matrix();
            if (mapMatrix.invert(matrix)) {
                float[] fArr = new float[2];
                fArr[c11] = event.getX();
                fArr[1] = event.getY();
                matrix.mapPoints(fArr);
                float f11 = coordinateUnitSize;
                if (roomDrawableBean.B(new PointF(fArr[c11] / f11, fArr[1] / f11), robotMapDrawableBean.getMAngle(), 2)) {
                    num = 14;
                }
            } else {
                for (com.tplink.libtprobotmapcommon.model.a aVar : roomDrawableBean.y()) {
                    float f12 = coordinateUnitSize;
                    float[] fArr2 = {aVar.d().x * f12, aVar.d().y * f12};
                    mapMatrix.mapPoints(fArr2);
                    PointF pointFF = va0.a.F(fArr2[0], fArr2[1], robotMapDrawableBean.getMAngle());
                    float x11 = event.getX();
                    float y11 = event.getY();
                    float f13 = pointFF.x;
                    float f14 = pointFF.y;
                    if (va0.a.k(x11, y11, f13, f14, f13, f14, f12)) {
                        num = 14;
                    }
                }
            }
            if (num != null) {
                int iIntValue = num.intValue();
                mTouchingPartitionIndex = i11;
                return Integer.valueOf(iIntValue);
            }
            i11++;
            c11 = 0;
        }
        return null;
    }

    public final Integer d(RobotMapDrawableBean drawableBean, Matrix mapMatrix, int coordinateUnitSize, MotionEvent event, int endPointRadius, int deleteIconRadius, int deleteIconMargin) {
        Matrix mapMatrix2 = mapMatrix;
        int i11 = deleteIconRadius;
        j.h(drawableBean, "drawableBean");
        j.h(mapMatrix2, "mapMatrix");
        j.h(event, "event");
        List<d> listG = drawableBean.G();
        int size = listG.size();
        char c11 = 0;
        int i12 = 0;
        Integer num = null;
        while (i12 < size) {
            d dVar = listG.get(i12);
            float[] fArr = new float[4];
            float f11 = coordinateUnitSize;
            fArr[c11] = dVar.h(drawableBean.getMAngle()).x * f11;
            fArr[1] = dVar.h(drawableBean.getMAngle()).y * f11;
            fArr[2] = dVar.j(drawableBean.getMAngle()).x * f11;
            fArr[3] = dVar.j(drawableBean.getMAngle()).y * f11;
            mapMatrix2.mapPoints(fArr);
            PointF pointF = new PointF(event.getX(), event.getY());
            PointF pointF2 = new PointF(fArr[c11], fArr[1]);
            PointF pointF3 = new PointF(fArr[2], fArr[3]);
            int i13 = size;
            double d11 = va0.a.d(pointF2, pointF3);
            Matrix matrix = new Matrix();
            matrix.setRotate((float) d11, pointF2.x, pointF2.y);
            Integer num2 = num;
            float[] fArr2 = {pointF2.x + (((float) va0.a.g(pointF2.x, pointF2.y, pointF3.x, pointF3.y)) / 2), (pointF2.y - deleteIconMargin) - i11};
            matrix.mapPoints(fArr2);
            if (va0.a.i(new PointF(fArr2[0], fArr2[1]), pointF) < i11 * 2) {
                num = 21;
            } else {
                double d12 = ((double) endPointRadius) * 3.5d;
                num = va0.a.i(pointF2, pointF) < d12 ? 3 : va0.a.i(pointF3, pointF) < d12 ? 4 : va0.a.f(pointF, pointF2, pointF3) < d12 ? 2 : num2;
            }
            if (num != null) {
                int iIntValue = num.intValue();
                if (i12 != 0) {
                    listG.remove(i12);
                    listG.add(0, dVar);
                }
                drawableBean.i1(dVar);
                return Integer.valueOf(iIntValue);
            }
            i12++;
            mapMatrix2 = mapMatrix;
            c11 = 0;
            size = i13;
            i11 = deleteIconRadius;
        }
        drawableBean.i1(null);
        return null;
    }

    public final Integer e(RobotMapDrawableBean robotMapDrawableBean, Matrix mapMatrix, int coordinateUnitSize, MotionEvent event, int pointSize) {
        j.h(mapMatrix, "mapMatrix");
        j.h(event, "event");
        if (robotMapDrawableBean == null) {
            return null;
        }
        int i11 = 0;
        for (com.tplink.libtprobotmapcommon.model.viewitem.a aVar : robotMapDrawableBean.A()) {
            int i12 = i11 + 1;
            float f11 = coordinateUnitSize;
            float[] fArr = {aVar.b(robotMapDrawableBean.getMAngle()).x * f11, aVar.b(robotMapDrawableBean.getMAngle()).y * f11};
            mapMatrix.mapPoints(fArr);
            if (va0.a.i(new PointF(fArr[0], fArr[1]), new PointF(event.getX(), event.getY())) < ((double) pointSize) * 1.5d) {
                mTouchingErrorPointIndex = i11;
                return 19;
            }
            i11 = i12;
        }
        return null;
    }

    public final int f() {
        return mTouchingPartitionIndex;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean g(RobotMapDrawableBean drawableBean, RobotMapViewItem curSelectedItem, int coordinateUnitSize, float curScaleRatio, int curOperationMode, float dx2, float dy2) {
        j.h(drawableBean, "drawableBean");
        AreaDrawableBean mSelectedArea = drawableBean.getMSelectedArea();
        if (mSelectedArea != null) {
            int i11 = curSelectedItem == null ? -1 : a.f93191b[curSelectedItem.ordinal()];
            if (!(i11 == 1 ? mSelectedArea.getMCategory() == AreaDrawableBean.Companion.RobotAreaCategory.EXCLUSION_AREA : i11 == 2 && mSelectedArea.getMCategory() == AreaDrawableBean.Companion.RobotAreaCategory.CLEAN_AREA)) {
                mSelectedArea = null;
            }
            if (mSelectedArea != null) {
                float f11 = coordinateUnitSize * curScaleRatio;
                float f12 = dx2 / f11;
                float f13 = dy2 / f11;
                int iT = 300 / drawableBean.T();
                int iT2 = 10000 / drawableBean.T();
                Log.w("TPRobotMapView", "handleEditExclusionArea(" + dx2 + ", " + dy2 + "): \n mCurrentOperationMode = " + curOperationMode + " \n dxInRobotMap = " + f12 + "  dyInRobotMap = " + f13 + " \n ");
                switch (curOperationMode) {
                    case 5:
                        mSelectedArea.s(f12, f13, drawableBean.getMAngle());
                        return true;
                    case 6:
                        if (mSelectedArea.b(f12, f13, 0.0f, 0.0f, iT, iT2, drawableBean.getMAngle())) {
                            mSelectedArea.r(f12, f13, 0.0f, 0.0f, drawableBean.getMAngle());
                        }
                        return true;
                    case 7:
                        if (mSelectedArea.b(0.0f, f13, f12, 0.0f, iT, iT2, drawableBean.getMAngle())) {
                            mSelectedArea.r(0.0f, f13, f12, 0.0f, drawableBean.getMAngle());
                        }
                        return true;
                    case 8:
                        if (mSelectedArea.b(f12, 0.0f, 0.0f, f13, iT, iT2, drawableBean.getMAngle())) {
                            mSelectedArea.r(f12, 0.0f, 0.0f, f13, drawableBean.getMAngle());
                        }
                        return true;
                    case 9:
                        if (mSelectedArea.b(0.0f, 0.0f, f12, f13, iT, iT2, drawableBean.getMAngle())) {
                            mSelectedArea.r(0.0f, 0.0f, f12, f13, drawableBean.getMAngle());
                        }
                        return true;
                    case 10:
                        if (mSelectedArea.b(f12, 0.0f, 0.0f, 0.0f, iT, iT2, drawableBean.getMAngle())) {
                            mSelectedArea.r(f12, 0.0f, 0.0f, 0.0f, drawableBean.getMAngle());
                        }
                        return true;
                    case 11:
                        if (mSelectedArea.b(0.0f, f13, 0.0f, 0.0f, iT, iT2, drawableBean.getMAngle())) {
                            mSelectedArea.r(0.0f, f13, 0.0f, 0.0f, drawableBean.getMAngle());
                        }
                        return true;
                    case 12:
                        if (mSelectedArea.b(0.0f, 0.0f, f12, 0.0f, iT, iT2, drawableBean.getMAngle())) {
                            mSelectedArea.r(0.0f, 0.0f, f12, 0.0f, drawableBean.getMAngle());
                        }
                        return true;
                    case 13:
                        if (mSelectedArea.b(0.0f, 0.0f, 0.0f, f13, iT, iT2, drawableBean.getMAngle())) {
                            mSelectedArea.r(0.0f, 0.0f, 0.0f, f13, drawableBean.getMAngle());
                        }
                        return true;
                    default:
                        return true;
                }
            }
        }
        return false;
    }

    public final Integer h(RobotMapDrawableBean drawableBean, int coordinateUnitSize, float curScaleRatio, int curOperationMode, float dx2, float dy2) {
        c mDivider;
        j.h(drawableBean, "drawableBean");
        RoomDrawableBean roomDrawableBeanK = drawableBean.K();
        if (roomDrawableBeanK == null || (mDivider = roomDrawableBeanK.getMDivider()) == null) {
            return null;
        }
        float f11 = coordinateUnitSize * curScaleRatio;
        float f12 = dx2 / f11;
        float f13 = dy2 / f11;
        RobotMapAngle mAngle = drawableBean.getMAngle();
        Log.w("MapViewOperationUtil", "handleEditVirtualWall(" + dx2 + ", " + dy2 + "): \n mCurrentOperationMode = " + curOperationMode + " \n dxInRobotMap = " + f12 + "  dyInRobotMap = " + f13 + " \n ");
        switch (curOperationMode) {
            case 15:
                mDivider.g(f12, f13, mAngle);
                mDivider.i(f12, f13, mAngle);
                return 15;
            case 16:
                if (va0.a.g(mDivider.b(mAngle).x + f12, mDivider.b(mAngle).y + f13, mDivider.d(mAngle).x, mDivider.d(mAngle).y) > 5.0d) {
                    mDivider.g(f12, f13, mAngle);
                    return 16;
                }
                if (va0.a.g(mDivider.d(mAngle).x + f12, mDivider.d(mAngle).y + f13, mDivider.b(mAngle).x, mDivider.b(mAngle).y) <= 5.0d) {
                    return null;
                }
                mDivider.i(f12, f13, mAngle);
                return 17;
            case 17:
                if (va0.a.g(mDivider.d(mAngle).x + f12, mDivider.d(mAngle).y + f13, mDivider.b(mAngle).x, mDivider.b(mAngle).y) > 5.0d) {
                    mDivider.i(f12, f13, mAngle);
                    return 17;
                }
                if (va0.a.g(mDivider.b(mAngle).x + f12, mDivider.b(mAngle).y + f13, mDivider.d(mAngle).x, mDivider.d(mAngle).y) <= 5.0d) {
                    return null;
                }
                mDivider.g(f12, f13, mAngle);
                return 16;
            default:
                return null;
        }
    }

    public final Integer i(RobotMapDrawableBean drawableBean, int coordinateUnitSize, float curScaleRatio, int curOperationMode, float dx2, float dy2) {
        if (drawableBean != null) {
            List<d> listG = drawableBean.G();
            synchronized (listG) {
                if (listG.size() > 0) {
                    float f11 = coordinateUnitSize * curScaleRatio;
                    float f12 = dx2 / f11;
                    float f13 = dy2 / f11;
                    d mSelectedVirtualWall = drawableBean.getMSelectedVirtualWall();
                    if (mSelectedVirtualWall == null) {
                        return null;
                    }
                    int iT = 300 / drawableBean.T();
                    int iT2 = 10000 / drawableBean.T();
                    Log.e("MapViewOperationUtil", "handleEditVirtualWall(" + dx2 + ", " + dy2 + "): \n return " + curOperationMode + " \n dxInRobotMap = " + f12 + "  dyInRobotMap = " + f13 + " \n ");
                    if (curOperationMode == 2) {
                        mSelectedVirtualWall.l(f12, f13, drawableBean.getMAngle());
                        mSelectedVirtualWall.m(f12, f13, drawableBean.getMAngle());
                    } else if (curOperationMode == 3) {
                        double dE = mSelectedVirtualWall.e(f12, f13, drawableBean.getMAngle());
                        if (dE > iT && dE < iT2) {
                            mSelectedVirtualWall.l(f12, f13, drawableBean.getMAngle());
                        }
                    } else if (curOperationMode == 4) {
                        double dF = mSelectedVirtualWall.f(f12, f13, drawableBean.getMAngle());
                        if (dF > iT && dF < iT2) {
                            mSelectedVirtualWall.m(f12, f13, drawableBean.getMAngle());
                        }
                    }
                }
                pf0.j jVar = pf0.j.f86523a;
            }
        }
        return null;
    }

    public final com.tplink.libtprobotmapcommon.model.viewitem.a j(RobotMapDrawableBean robotMapDrawableBean) {
        if (robotMapDrawableBean == null) {
            return null;
        }
        int i11 = mTouchingErrorPointIndex;
        mTouchingErrorPointIndex = -1;
        return (com.tplink.libtprobotmapcommon.model.viewitem.a) CollectionsKt___CollectionsKt.O(robotMapDrawableBean.A(), i11);
    }

    public final void k(RobotMapDrawableBean robotMapDrawableBean, int i11, Matrix mapMatrix, MotionEvent event) {
        j.h(robotMapDrawableBean, "robotMapDrawableBean");
        j.h(mapMatrix, "mapMatrix");
        j.h(event, "event");
        Matrix matrix = new Matrix();
        mapMatrix.invert(matrix);
        float[] fArr = {event.getX(), event.getY()};
        matrix.mapPoints(fArr);
        float f11 = i11;
        robotMapDrawableBean.l1((int) (fArr[0] / f11), (int) (fArr[1] / f11));
    }
}
