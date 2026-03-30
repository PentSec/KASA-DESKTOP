package xa0;

import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanErrorInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotAreaData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapDataValue;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotMapResolutionUnitType;
import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import com.tplink.libtprobotmapcommon.model.RobotPathInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BoundlessMapDrawableBeanBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002JÆ\u0001\u0010 \u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00132\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00132\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002H\u0016J&\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00132\u0006\u0010!\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J(\u0010%\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00132\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¨\u0006("}, d2 = {"Lxa0/a;", "Lxa0/c;", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "drawableBean", "Lpf0/j;", "d", "", "mapId", "", "mapWidth", "mapHeight", "mapResolution", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotMapResolutionUnitType;", "mapResolutionUnit", "", "mapData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;", "mapDataValueList", "realPathData", "", "realOriginPos", "realChargePos", "realVacPos", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotAreaData;", "realAreaList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanErrorInfo;", "realErrPoints", "mapPathId", "", "needVerticalFlip", "needDisplayBarrier", "oldDrawableBean", "c", "startPos", "Lcom/tplink/libtprobotmapcommon/model/d;", "b", "pathPointList", "a", "<init>", "()V", "libtprobotmapparse_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f92672a = new a();

    private a() {
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void d(com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean r10) {
        /*
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r1 = r10.q0()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L8d
            java.lang.Object r2 = r1.next()
            com.tplink.libtprobotmapcommon.model.a r2 = (com.tplink.libtprobotmapcommon.model.a) r2
            android.graphics.Point r2 = r2.d()
            int r3 = r2.x
            int r4 = r2.y
            android.graphics.Point r5 = new android.graphics.Point
            int r6 = r3 + (-1)
            int r7 = r4 + (-1)
            r5.<init>(r6, r7)
            boolean r5 = r10.C0(r5)
            if (r5 != 0) goto L86
            android.graphics.Point r5 = new android.graphics.Point
            r5.<init>(r3, r7)
            boolean r5 = r10.C0(r5)
            if (r5 != 0) goto L86
            android.graphics.Point r5 = new android.graphics.Point
            int r8 = r3 + 1
            r5.<init>(r8, r7)
            boolean r5 = r10.C0(r5)
            if (r5 != 0) goto L86
            android.graphics.Point r5 = new android.graphics.Point
            r5.<init>(r6, r4)
            boolean r5 = r10.C0(r5)
            if (r5 != 0) goto L86
            android.graphics.Point r5 = new android.graphics.Point
            r5.<init>(r8, r4)
            boolean r5 = r10.C0(r5)
            if (r5 != 0) goto L86
            android.graphics.Point r5 = new android.graphics.Point
            int r4 = r4 + 1
            r5.<init>(r6, r4)
            boolean r5 = r10.C0(r5)
            if (r5 != 0) goto L86
            android.graphics.Point r5 = new android.graphics.Point
            r5.<init>(r3, r4)
            boolean r3 = r10.C0(r5)
            if (r3 != 0) goto L86
            android.graphics.Point r3 = new android.graphics.Point
            r3.<init>(r8, r4)
            boolean r3 = r10.C0(r3)
            if (r3 == 0) goto L84
            goto L86
        L84:
            r3 = 0
            goto L87
        L86:
            r3 = 1
        L87:
            if (r3 != 0) goto Lf
            r0.add(r2)
            goto Lf
        L8d:
            java.util.Iterator r0 = r0.iterator()
        L91:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto La1
            java.lang.Object r1 = r0.next()
            android.graphics.Point r1 = (android.graphics.Point) r1
            r10.R0(r1)
            goto L91
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xa0.a.d(com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean):void");
    }

    @Override // xa0.c
    public void a(RobotMapDrawableBean drawableBean, List<RobotPathInfo> list, boolean z11) {
        j.h(drawableBean, "drawableBean");
        b.f92673a.a(drawableBean, list, z11);
    }

    @Override // xa0.c
    public List<RobotPathInfo> b(int startPos, byte[] realPathData, boolean needVerticalFlip) {
        j.h(realPathData, "realPathData");
        return b.f92673a.b(startPos, realPathData, needVerticalFlip);
    }

    @Override // xa0.c
    public RobotMapDrawableBean c(String mapId, int mapWidth, int mapHeight, int mapResolution, RobotMapResolutionUnitType mapResolutionUnit, byte[] mapData, RobotMapDataValue mapDataValueList, byte[] realPathData, List<Integer> realOriginPos, List<Integer> realChargePos, List<Integer> realVacPos, List<RobotAreaData> realAreaList, List<CleanErrorInfo> realErrPoints, String mapPathId, boolean needVerticalFlip, boolean needDisplayBarrier, RobotMapDrawableBean oldDrawableBean) {
        j.h(mapResolutionUnit, "mapResolutionUnit");
        RobotMapDrawableBean robotMapDrawableBeanC = b.f92673a.c(mapId, mapWidth, mapHeight, mapResolution, mapResolutionUnit, mapData, mapDataValueList, realPathData, realOriginPos, realChargePos, realVacPos, realAreaList, realErrPoints, mapPathId, needVerticalFlip, false, oldDrawableBean);
        if (robotMapDrawableBeanC == null) {
            return null;
        }
        f92672a.d(robotMapDrawableBeanC);
        return robotMapDrawableBeanC;
    }
}
