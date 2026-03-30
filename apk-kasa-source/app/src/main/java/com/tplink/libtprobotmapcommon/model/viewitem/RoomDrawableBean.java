package com.tplink.libtprobotmapcommon.model.viewitem;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import com.tplink.libtprobotmapcommon.enumclass.RobotRoomColor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kotlin.text.s;
import pf0.f;

/* JADX INFO: compiled from: RoomDrawableBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00162\u00020\u0001:\u00010B\u000f\u0012\u0006\u00102\u001a\u00020\u0017¢\u0006\u0004\bN\u0010OJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0014\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\tJ\"\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0004J\u0018\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0004J\u001a\u0010\u0016\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0015\u0018\u00010\u0007J\u0006\u0010\u0018\u001a\u00020\u0017J\u0010\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u001d\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\b\u0010\u001e\u001a\u0004\u0018\u00010\u0017J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0007J\u0006\u0010!\u001a\u00020\u0002J\u0006\u0010\"\u001a\u00020\u0002J\u0006\u0010#\u001a\u00020\u0004J\u0006\u0010$\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fJ\b\u0010'\u001a\u0004\u0018\u00010&J\u0010\u0010*\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010(J\b\u0010+\u001a\u0004\u0018\u00010(J\u0010\u0010.\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,J\b\u0010/\u001a\u0004\u0018\u00010,R\u0016\u00102\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00107\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010;\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u0016\u0010=\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00106R\u0018\u0010@\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001b\u0010D\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bB\u0010CR7\u0010I\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001f0Ej\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001f`F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010A\u001a\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010L¨\u0006P"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/viewitem/RoomDrawableBean;", "", "Landroid/graphics/Point;", "r", "", "z", "m", "", "spacePointList", "Lpf0/j;", "H", "h", "D", "Landroid/graphics/PointF;", "point", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "angle", "precision", "", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lkotlin/Pair;", "l", "", "x", AppMeasurementSdk.ConditionalUserProperty.NAME, "F", "Landroid/content/Context;", "context", "u", "v", "Lcom/tplink/libtprobotmapcommon/model/a;", "y", "s", "p", "t", "q", "j", "Lcom/tplink/libtprobotmapcommon/model/viewitem/c;", "k", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", ExifInterface.LONGITUDE_EAST, "i", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;", "color", "G", "w", "a", "Ljava/lang/String;", "mRoomId", "b", "mName", "c", "I", "mMinX", "d", "mMinY", "e", "mMaxX", "f", "mMaxY", "g", "Lcom/tplink/libtprobotmapcommon/model/viewitem/c;", "mDivider", "Lpf0/f;", "n", "()Landroid/graphics/Point;", "mCorePoint", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "o", "()Ljava/util/HashMap;", "mSpacePoints", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "mCleanConfig", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;", "mColor", "<init>", "(Ljava/lang/String;)V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RoomDrawableBean {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mRoomId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mMinX;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mMinY;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mMaxX;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mMaxY;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private c mDivider;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final f mCorePoint;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mSpacePoints;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private RobotCleanConfig mCleanConfig;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private RobotRoomColor mColor;

    /* JADX INFO: renamed from: com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RoomDrawableBean.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/viewitem/RoomDrawableBean$a;", "", "Lcom/tplink/libtprobotmapcommon/model/viewitem/RoomDrawableBean;", "a", "b", "", "ROOM_MIN_SIZE", "I", "<init>", "()V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RoomDrawableBean a(RoomDrawableBean a11, RoomDrawableBean b11) {
            j.h(a11, "a");
            j.h(b11, "b");
            if ((a11.mMinX > b11.mMaxX + 1 && b11.mMinX > a11.mMaxX + 1) || (a11.mMinY > b11.mMaxY + 1 && b11.mMinY > a11.mMaxY + 1)) {
                return null;
            }
            HashMap map = new HashMap();
            List<com.tplink.libtprobotmapcommon.model.a> listY = a11.y();
            List<com.tplink.libtprobotmapcommon.model.a> listY2 = b11.y();
            Iterator<com.tplink.libtprobotmapcommon.model.a> it = listY.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                Point pointD = it.next().d();
                if (va0.a.m(pointD, b11.s(), b11.p(), 1) && b11.A(pointD, 2)) {
                    i11++;
                    HashSet hashSet = (HashSet) map.get(Integer.valueOf(pointD.x));
                    if (hashSet != null) {
                        hashSet.add(Integer.valueOf(pointD.y));
                    } else {
                        Integer numValueOf = Integer.valueOf(pointD.x);
                        HashSet hashSet2 = new HashSet();
                        hashSet2.add(Integer.valueOf(pointD.y));
                        map.put(numValueOf, hashSet2);
                    }
                }
            }
            if (i11 == 0) {
                return null;
            }
            RoomDrawableBean roomDrawableBean = new RoomDrawableBean(va0.a.w(null, null, 3, null));
            roomDrawableBean.mMinX = Math.min(a11.mMinX, b11.mMinX);
            roomDrawableBean.mMinY = Math.min(a11.mMinY, b11.mMinY);
            roomDrawableBean.mMaxX = Math.max(a11.mMaxX, b11.mMaxX);
            roomDrawableBean.mMinY = Math.max(a11.mMaxY, b11.mMaxY);
            ArrayList arrayList = new ArrayList();
            Iterator<com.tplink.libtprobotmapcommon.model.a> it2 = listY.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().d());
            }
            Iterator<com.tplink.libtprobotmapcommon.model.a> it3 = listY2.iterator();
            while (it3.hasNext()) {
                Point pointD2 = it3.next().d();
                HashSet hashSet3 = (HashSet) map.get(Integer.valueOf(pointD2.x));
                if (!(hashSet3 != null && hashSet3.contains(Integer.valueOf(pointD2.y)))) {
                    arrayList.add(pointD2);
                }
            }
            roomDrawableBean.H(arrayList);
            return roomDrawableBean;
        }

        private Companion() {
        }
    }

    public RoomDrawableBean(String mRoomId) {
        j.h(mRoomId, "mRoomId");
        this.mRoomId = mRoomId;
        this.mCorePoint = kotlin.b.b(new yf0.a<Point>() { // from class: com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean$mCorePoint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Point invoke() {
                return new Point();
            }
        });
        this.mSpacePoints = kotlin.b.b(new yf0.a<HashMap<String, com.tplink.libtprobotmapcommon.model.a>>() { // from class: com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean$mSpacePoints$2
            @Override // yf0.a
            public final HashMap<String, com.tplink.libtprobotmapcommon.model.a> invoke() {
                return new HashMap<>();
            }
        });
    }

    public static /* synthetic */ boolean C(RoomDrawableBean roomDrawableBean, PointF pointF, RobotMapAngle robotMapAngle, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            robotMapAngle = RobotMapAngle.ANGLE_0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return roomDrawableBean.B(pointF, robotMapAngle, i11);
    }

    private final Point n() {
        return (Point) this.mCorePoint.getValue();
    }

    private final HashMap<String, com.tplink.libtprobotmapcommon.model.a> o() {
        return (HashMap) this.mSpacePoints.getValue();
    }

    public final boolean A(Point point, int precision) {
        j.h(point, "point");
        return va0.a.C(point, o(), precision);
    }

    public final boolean B(PointF point, RobotMapAngle angle, int precision) {
        j.h(point, "point");
        j.h(angle, "angle");
        PointF pointFZ = va0.a.z(point.x, point.y, angle);
        return A(new Point((int) pointFZ.x, (int) pointFZ.y), precision);
    }

    public final void D() {
        this.mDivider = null;
    }

    public final void E(RobotCleanConfig robotCleanConfig) {
        this.mCleanConfig = robotCleanConfig;
    }

    public final void F(String str) {
        this.mName = str;
    }

    public final void G(RobotRoomColor robotRoomColor) {
        this.mColor = robotRoomColor;
    }

    public final void H(List<? extends Point> spacePointList) {
        j.h(spacePointList, "spacePointList");
        if (spacePointList.isEmpty()) {
            return;
        }
        int i11 = 0;
        Point point = spacePointList.get(0);
        int i12 = point.x;
        this.mMaxX = i12;
        this.mMinX = i12;
        int i13 = point.y;
        this.mMaxY = i13;
        this.mMinY = i13;
        for (Point point2 : spacePointList) {
            int i14 = point2.x;
            if (i14 > this.mMaxX) {
                this.mMaxX = i14;
            }
            int i15 = point2.y;
            if (i15 > this.mMaxY) {
                this.mMaxY = i15;
            }
            if (i14 < this.mMinX) {
                this.mMinX = i14;
            }
            if (i15 < this.mMinY) {
                this.mMinY = i15;
            }
        }
        o().clear();
        for (Point point3 : spacePointList) {
            o().put(va0.a.t(point3), new com.tplink.libtprobotmapcommon.model.a(point3));
        }
        int i16 = 0;
        for (Point point4 : spacePointList) {
            i11 += point4.x;
            i16 += point4.y;
        }
        n().set(i11 / spacePointList.size(), i16 / spacePointList.size());
    }

    public final void h() {
        if (this.mDivider == null) {
            c cVar = new c();
            float f11 = 10;
            cVar.f(r().x, getMMinY() - f11);
            cVar.h(r().x, getMMaxY() + f11);
            this.mDivider = cVar;
        }
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final RobotCleanConfig getMCleanConfig() {
        return this.mCleanConfig;
    }

    public final Point j(RobotMapAngle angle) {
        j.h(angle, "angle");
        return va0.a.E(n().x, n().y, angle);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final c getMDivider() {
        return this.mDivider;
    }

    public final List<Pair<PointF, PointF>> l() {
        c cVar = this.mDivider;
        if (cVar == null) {
            return null;
        }
        if (!((va0.a.D(cVar.a().x, cVar.a().y, o(), 0, 8, null) || va0.a.D(cVar.c().x, cVar.c().y, o(), 0, 8, null)) ? false : true)) {
            cVar = null;
        }
        if (cVar != null) {
            return va0.a.x(cVar.a(), cVar.c(), o());
        }
        return null;
    }

    public final int m() {
        return this.mMaxY - this.mMinY;
    }

    public final Point p() {
        return new Point(this.mMaxX, this.mMaxY);
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getMMaxY() {
        return this.mMaxY;
    }

    public final Point r() {
        return new Point((this.mMinX + this.mMaxX) / 2, (this.mMinY + this.mMaxY) / 2);
    }

    public final Point s() {
        return new Point(this.mMinX, this.mMinY);
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getMMinY() {
        return this.mMinY;
    }

    public final String u(Context context) {
        String string;
        String str = this.mName;
        if (str != null) {
            return str;
        }
        if (context == null || (string = context.getString(ta0.b.default_room_name)) == null) {
            string = "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        Integer numK = s.k(this.mRoomId);
        sb2.append(numK != null ? numK : "");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getMName() {
        return this.mName;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final RobotRoomColor getMColor() {
        return this.mColor;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getMRoomId() {
        return this.mRoomId;
    }

    public final List<com.tplink.libtprobotmapcommon.model.a> y() {
        Collection<com.tplink.libtprobotmapcommon.model.a> collectionValues = o().values();
        j.g(collectionValues, "mSpacePoints.values");
        return CollectionsKt___CollectionsKt.o0(collectionValues);
    }

    public final int z() {
        return this.mMaxX - this.mMinX;
    }
}
