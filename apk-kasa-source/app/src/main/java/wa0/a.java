package wa0;

import android.graphics.Point;
import android.graphics.PointF;
import android.util.Base64;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPathData;
import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import com.tplink.libtprobotmapcommon.model.RobotPathInfo;
import com.tplink.libtprobotmapcommon.model.viewitem.AreaDrawableBean;
import com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean;
import com.tplink.libtprobotmapcommon.model.viewitem.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import kotlin.text.d;
import net.jpountz.lz4.LZ4Factory;
import va0.b;

/* JADX INFO: compiled from: TPRobotMapParse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b6\u00107J4\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J \u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\tH\u0002J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J*\u0010 \u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002J\"\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\b\u001a\u00020\u0007J*\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00042\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\b\u001a\u00020\u0007J:\u0010,\u001a\u00020+2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010(2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\b\u001a\u00020\u0007J6\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010-\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007J6\u00102\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u0001012\u0006\u0010\u0003\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u0010\b\u001a\u00020\u0007J(\u00103\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007J(\u00104\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007J(\u00105\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007¨\u00068"}, d2 = {"Lwa0/a;", "", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "drawableBean", "", "Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean;", "areaList", "", "needVerticalFlip", "Landroid/graphics/Point;", "i", "Landroid/graphics/PointF;", "pointF", "h", "", "x", "y", "g", "point", "", "mapResolution", "realOriginPoint", "e", "", "data", "destLen", "a", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapData;", "mapData", "Lxa0/c;", "builder", "oldDrawableBean", "j", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecordData;", "recordData", "m", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPathData;", "pathData", "Lcom/tplink/libtprobotmapcommon/model/d;", "l", "", "pathId", "pathPointList", "Lpf0/j;", "k", "vertexes", "n", "Lcom/tplink/libtprobotmapcommon/model/viewitem/RoomDrawableBean;", "room", "Lkotlin/Triple;", "f", "d", "c", "b", "<init>", "()V", "libtprobotmapparse_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f92047a = new a();

    private a() {
    }

    private final byte[] a(byte[] data, int destLen) {
        try {
            return LZ4Factory.fastestInstance().fastDecompressor().decompress(data, destLen);
        } catch (Exception e11) {
            b.f91293a.e("TPRobotMapParse", "decompress failed", e11);
            e11.printStackTrace();
            return null;
        }
    }

    private final Point e(PointF point, int mapResolution, Point realOriginPoint) {
        float f11 = mapResolution;
        PointF pointF = new PointF((point.x * f11) + realOriginPoint.x, (point.y * f11) + realOriginPoint.y);
        return new Point((int) pointF.x, (int) pointF.y);
    }

    private final PointF g(float x11, float y11) {
        return new PointF(x11, -y11);
    }

    private final PointF h(PointF pointF) {
        return g(pointF.x, pointF.y);
    }

    private final List<List<Point>> i(RobotMapDrawableBean drawableBean, List<AreaDrawableBean> areaList, boolean needVerticalFlip) {
        List<AreaDrawableBean> list = areaList;
        ArrayList<List> arrayList = new ArrayList(s.s(list, 10));
        for (AreaDrawableBean areaDrawableBean : list) {
            arrayList.add(r.l(new PointF(areaDrawableBean.getMStartX(), areaDrawableBean.getMStartY()), new PointF(areaDrawableBean.getMEndX(), areaDrawableBean.getMStartY()), new PointF(areaDrawableBean.getMEndX(), areaDrawableBean.getMEndY()), new PointF(areaDrawableBean.getMStartX(), areaDrawableBean.getMEndY())));
        }
        ArrayList arrayList2 = new ArrayList(s.s(arrayList, 10));
        for (List<PointF> list2 : arrayList) {
            ArrayList arrayList3 = new ArrayList(s.s(list2, 10));
            for (PointF pointFH : list2) {
                if (needVerticalFlip) {
                    pointFH = f92047a.h(pointFH);
                }
                arrayList3.add(pointFH);
            }
            ArrayList arrayList4 = new ArrayList(s.s(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(f92047a.e((PointF) it.next(), drawableBean.T(), drawableBean.b0()));
            }
            arrayList2.add(arrayList4);
        }
        return arrayList2;
    }

    public final List<List<Point>> b(RobotMapDrawableBean drawableBean, boolean needVerticalFlip) {
        if (drawableBean != null) {
            return i(drawableBean, drawableBean.C(), needVerticalFlip);
        }
        b.f(b.f91293a, "TPRobotMapParse", "getEditForbidAreaList failed: \n drawableBean is NULL", null, 4, null);
        return null;
    }

    public final List<List<Point>> c(RobotMapDrawableBean drawableBean, boolean needVerticalFlip) {
        if (drawableBean != null) {
            return i(drawableBean, drawableBean.E(), needVerticalFlip);
        }
        b.f(b.f91293a, "TPRobotMapParse", "getEditForbidAreaList failed: \n drawableBean is NULL", null, 4, null);
        return null;
    }

    public final List<List<Point>> d(RobotMapDrawableBean drawableBean, boolean needVerticalFlip) {
        if (drawableBean == null) {
            b.f(b.f91293a, "TPRobotMapParse", "getEditVirtualWallList failed: \n drawableBean is NULL", null, 4, null);
            return null;
        }
        List<List<PointF>> listH = drawableBean.H();
        ArrayList arrayList = new ArrayList(s.s(listH, 10));
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            List<PointF> list = (List) it.next();
            ArrayList arrayList2 = new ArrayList(s.s(list, 10));
            for (PointF pointFH : list) {
                if (needVerticalFlip) {
                    pointFH = f92047a.h(pointFH);
                }
                arrayList2.add(pointFH);
            }
            ArrayList arrayList3 = new ArrayList(s.s(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(f92047a.e((PointF) it2.next(), drawableBean.T(), drawableBean.b0()));
            }
            arrayList.add(arrayList3);
        }
        return arrayList;
    }

    public final Triple<Integer, Point, Point> f(RobotMapDrawableBean drawableBean, RoomDrawableBean room, boolean needVerticalFlip) {
        j.h(drawableBean, "drawableBean");
        if (room == null) {
            b.f(b.f91293a, "TPRobotMapParse", "getSplitRoomOperationInfo failed: \n room is NULL", null, 4, null);
            return null;
        }
        Integer numK = kotlin.text.s.k(room.getMRoomId());
        if (numK == null) {
            b.f(b.f91293a, "TPRobotMapParse", "getSplitRoomOperationInfo failed: \n room id = " + room.getMRoomId() + " is NOT a INT", null, 4, null);
            return null;
        }
        int iIntValue = numK.intValue();
        c mDivider = room.getMDivider();
        if (mDivider == null) {
            b.f(b.f91293a, "TPRobotMapParse", "getSplitRoomOperationInfo failed: \n room divider is NULL", null, 4, null);
            return null;
        }
        PointF pointFA = mDivider.a();
        if (needVerticalFlip) {
            pointFA = f92047a.h(pointFA);
        }
        a aVar = f92047a;
        Point pointE = aVar.e(pointFA, drawableBean.T(), drawableBean.b0());
        PointF pointFC = mDivider.c();
        if (needVerticalFlip) {
            pointFC = aVar.h(pointFC);
        }
        return new Triple<>(Integer.valueOf(iIntValue), pointE, aVar.e(pointFC, drawableBean.T(), drawableBean.b0()));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean j(com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapData r22, xa0.c r23, boolean r24, com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean r25) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wa0.a.j(com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapData, xa0.c, boolean, com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean):com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean");
    }

    public final void k(RobotMapDrawableBean drawableBean, String str, List<RobotPathInfo> list, xa0.c builder, boolean z11) {
        j.h(drawableBean, "drawableBean");
        j.h(builder, "builder");
        if (!(j.c(str, drawableBean.getMTargetPathId()) || drawableBean.getMTargetPathId() == null)) {
            builder = null;
        }
        if (builder != null) {
            builder.a(drawableBean, list, z11);
        }
    }

    public final List<RobotPathInfo> l(RobotPathData pathData, xa0.c builder, boolean needVerticalFlip) {
        String posArray;
        Integer posLen;
        j.h(builder, "builder");
        if (pathData == null || (posArray = pathData.getPosArray()) == null || (posLen = pathData.getPosLen()) == null) {
            return null;
        }
        int iIntValue = posLen.intValue();
        byte[] bytes = posArray.getBytes(d.UTF_8);
        j.g(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] decodeBase64Data = Base64.decode(bytes, 2);
        j.g(decodeBase64Data, "decodeBase64Data");
        byte[] bArrA = a(decodeBase64Data, iIntValue);
        if (bArrA == null) {
            return null;
        }
        b.f91293a.c("TPRobotMapParse", "decompress path data done -> " + bArrA);
        return builder.b(pathData.getStartPos(), bArrA, needVerticalFlip);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean m(com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecordData r23, xa0.c r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wa0.a.m(com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecordData, xa0.c, boolean):com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean");
    }

    public final List<AreaDrawableBean> n(RobotMapDrawableBean drawableBean, List<? extends List<Integer>> vertexes, boolean needVerticalFlip) {
        j.h(drawableBean, "drawableBean");
        int i11 = 1;
        int i12 = needVerticalFlip ? -1 : 1;
        int iT = drawableBean.T();
        int i13 = drawableBean.b0().x;
        int i14 = drawableBean.b0().y;
        if (vertexes == null) {
            return null;
        }
        ArrayList<List> arrayList = new ArrayList();
        Iterator<T> it = vertexes.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((List) next).size() > 3) {
                arrayList.add(next);
            }
        }
        int i15 = 10;
        ArrayList arrayList2 = new ArrayList(s.s(arrayList, 10));
        for (List list : arrayList) {
            ArrayList arrayList3 = new ArrayList(s.s(list, i15));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Float.valueOf(((Number) it2.next()).intValue()));
            }
            float f11 = i13;
            float f12 = iT;
            float fFloatValue = (((Number) arrayList3.get(0)).floatValue() - f11) / f12;
            float f13 = i12;
            float fFloatValue2 = ((Number) arrayList3.get(i11)).floatValue();
            float f14 = i14;
            float f15 = ((fFloatValue2 - f14) * f13) / f12;
            float fFloatValue3 = (((Number) arrayList3.get(2)).floatValue() - f11) / f12;
            float fFloatValue4 = (f13 * (((Number) arrayList3.get(3)).floatValue() - f14)) / f12;
            arrayList2.add(new AreaDrawableBean((String) null, AreaDrawableBean.Companion.RobotAreaCategory.CLEAN_AREA, Math.min(fFloatValue, fFloatValue3), Math.min(f15, fFloatValue4), Math.max(fFloatValue, fFloatValue3), Math.max(f15, fFloatValue4)));
            i11 = 1;
            i15 = 10;
        }
        return arrayList2;
    }
}
