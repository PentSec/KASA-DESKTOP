package xa0;

import android.graphics.Point;
import android.graphics.PointF;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanErrorInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotAreaData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapDataValue;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotMapResolutionUnitType;
import com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType;
import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import com.tplink.libtprobotmapcommon.model.RobotPathInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DefaultMapDrawableBeanBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b-\u0010.J\\\u0010\u0013\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\u0090\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\t2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00172\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00172\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00172\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J \u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000fH\u0002JÆ\u0001\u0010'\u001a\u0004\u0018\u00010\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\t2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00172\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00172\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00172\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u0012H\u0016J&\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0\u00172\u0006\u0010(\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016J(\u0010,\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020\u00122\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¨\u0006/"}, d2 = {"Lxa0/b;", "Lxa0/c;", "", "mapId", "", "mapWidth", "mapResolution", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotMapResolutionUnitType;", "mapResolutionUnit", "", "mapData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;", "mapDataValueList", "realOriginX", "realOriginY", "", "needDisplayBarrier", "needVerticalFlip", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "d", "drawableBean", "mapAngle", "realPathData", "", "realChargePos", "realVacPos", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotAreaData;", "realAreaList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanErrorInfo;", "realErrPoints", "mapPathId", "e", "tmpX", "tmpY", "Lcom/tplink/libtprobotmapcommon/model/d;", "f", "mapHeight", "realOriginPos", "oldDrawableBean", "c", "startPos", "b", "pathPointList", "Lpf0/j;", "a", "<init>", "()V", "libtprobotmapparse_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f92673a = new b();

    private b() {
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean d(java.lang.String r24, int r25, int r26, com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotMapResolutionUnitType r27, byte[] r28, com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapDataValue r29, int r30, int r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instruction units count: 607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xa0.b.d(java.lang.String, int, int, com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotMapResolutionUnitType, byte[], com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapDataValue, int, int, boolean, boolean):com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean e(com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean r26, int r27, int r28, int r29, int r30, byte[] r31, java.util.List<java.lang.Integer> r32, java.util.List<java.lang.Integer> r33, java.util.List<com.tplink.libtpnetwork.robotnetwork.datamodel.RobotAreaData> r34, java.util.List<com.tplink.libtpnetwork.robotnetwork.datamodel.CleanErrorInfo> r35, java.lang.String r36, boolean r37) {
        /*
            Method dump skipped, instruction units count: 915
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xa0.b.e(com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean, int, int, int, int, byte[], java.util.List, java.util.List, java.util.List, java.util.List, java.lang.String, boolean):com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean");
    }

    private final RobotPathInfo f(int tmpX, int tmpY, boolean needVerticalFlip) {
        int i11 = needVerticalFlip ? -1 : 1;
        return new RobotPathInfo(new Point(tmpX < 32767 ? tmpX : tmpX - 65536, i11 * (tmpY < 32767 ? tmpY : tmpY - 65536)), RobotPathPointType.INSTANCE.a(((tmpX & 3) << 2) | (tmpY & 3)));
    }

    @Override // xa0.c
    public void a(RobotMapDrawableBean drawableBean, List<RobotPathInfo> list, boolean z11) {
        j.h(drawableBean, "drawableBean");
        int i11 = z11 ? -1 : 1;
        int iT = drawableBean.T();
        int i12 = drawableBean.b0().x;
        int i13 = i11 * drawableBean.b0().y;
        if (list != null) {
            synchronized (list) {
                List<RobotPathInfo> list2 = list;
                ArrayList arrayList = new ArrayList(s.s(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    float f11 = iT;
                    arrayList.add(new Pair(new PointF((r4.getPoint().x - i12) / f11, (r4.getPoint().y - i13) / f11), ((RobotPathInfo) it.next()).getType()));
                }
                drawableBean.c1(arrayList);
                pf0.j jVar = pf0.j.f86523a;
            }
        }
    }

    @Override // xa0.c
    public List<RobotPathInfo> b(int startPos, byte[] realPathData, boolean needVerticalFlip) {
        int i11;
        List listI;
        j.h(realPathData, "realPathData");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Robot path BYTE VALUE: \n ");
        synchronized (realPathData) {
            ArrayList arrayList2 = new ArrayList(realPathData.length);
            i11 = 0;
            for (byte b11 : realPathData) {
                arrayList2.add(Integer.valueOf(b11 & 255));
            }
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            for (Object obj : arrayList2) {
                int i15 = i12 + 1;
                if (i12 < 0) {
                    r.r();
                }
                int iIntValue = ((Number) obj).intValue();
                int i16 = i12 % 4;
                if (i16 == 0) {
                    i13 = iIntValue << 8;
                } else if (i16 == 1) {
                    i13 += iIntValue;
                } else if (i16 == 2) {
                    i14 = iIntValue << 8;
                } else if (i16 == 3) {
                    i14 += iIntValue;
                    RobotPathInfo robotPathInfoF = f92673a.f(i13, i14, needVerticalFlip);
                    sb2.append('[' + (i12 / 4) + ", " + robotPathInfoF.getType() + ']');
                    sb2.append('(' + robotPathInfoF.getPoint().x + ", " + robotPathInfoF.getPoint().y + ") ");
                    arrayList.add(robotPathInfoF);
                }
                i12 = i15;
            }
            pf0.j jVar = pf0.j.f86523a;
        }
        sb2.append("\n--------------------------------------------------\n");
        sb2.append("Distance of path point: \n ");
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            ArrayList arrayList3 = new ArrayList();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                arrayList3.add(Double.valueOf(va0.a.h(((RobotPathInfo) next).getPoint(), ((RobotPathInfo) next2).getPoint())));
                next = next2;
            }
            listI = arrayList3;
        } else {
            listI = r.i();
        }
        for (Object obj2 : listI) {
            int i17 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            double dDoubleValue = ((Number) obj2).doubleValue();
            StringBuilder sb3 = new StringBuilder();
            sb3.append('[');
            sb3.append(i11);
            sb3.append(']');
            sb3.append((int) dDoubleValue);
            sb3.append(' ');
            sb2.append(sb3.toString());
            i11 = i17;
        }
        va0.b.f91293a.c("buildMapPathRealPointList", String.valueOf(sb2));
        return arrayList;
    }

    @Override // xa0.c
    public RobotMapDrawableBean c(String mapId, int mapWidth, int mapHeight, int mapResolution, RobotMapResolutionUnitType mapResolutionUnit, byte[] mapData, RobotMapDataValue mapDataValueList, byte[] realPathData, List<Integer> realOriginPos, List<Integer> realChargePos, List<Integer> realVacPos, List<RobotAreaData> realAreaList, List<CleanErrorInfo> realErrPoints, String mapPathId, boolean needVerticalFlip, boolean needDisplayBarrier, RobotMapDrawableBean oldDrawableBean) {
        Integer num;
        Integer num2;
        Integer num3;
        j.h(mapResolutionUnit, "mapResolutionUnit");
        int iIntValue = 0;
        int iIntValue2 = (realOriginPos == null || (num3 = (Integer) CollectionsKt___CollectionsKt.O(realOriginPos, 0)) == null) ? 0 : num3.intValue();
        int iIntValue3 = (realOriginPos == null || (num2 = (Integer) CollectionsKt___CollectionsKt.O(realOriginPos, 1)) == null) ? 0 : num2.intValue();
        RobotMapDrawableBean robotMapDrawableBeanD = (mapWidth == 0 || mapData == null) ? oldDrawableBean : d(mapId, mapWidth, mapResolution, mapResolutionUnit, mapData, mapDataValueList, iIntValue2, iIntValue3, needDisplayBarrier, needVerticalFlip);
        if (realOriginPos != null && (num = (Integer) CollectionsKt___CollectionsKt.O(realOriginPos, 2)) != null) {
            iIntValue = num.intValue();
        }
        return e(robotMapDrawableBeanD, mapResolution, iIntValue2, iIntValue3, iIntValue, realPathData, realChargePos, realVacPos, realAreaList, realErrPoints, mapPathId, needVerticalFlip);
    }
}
