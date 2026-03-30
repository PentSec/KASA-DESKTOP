package com.tplink.libtprobotmaprender;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.messaging.Constants;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtprobotmapcommon.enumclass.RobotIconState;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import com.tplink.libtprobotmapcommon.model.RobotMapViewLayoutParams;
import com.tplink.libtprobotmapcommon.model.RobotRoomInfo;
import com.tplink.libtprobotmapcommon.model.viewitem.AreaDrawableBean;
import com.tplink.libtprobotmaprender.widget.TPRobotMapView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import pf0.f;
import ua0.h;

/* JADX INFO: compiled from: TPRobotMapRender.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 M2\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\\\u0010]J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002J4\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u001a\u0010\u0010\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0018\u00010\fH\u0002J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0006\u0010\u0013\u001a\u00020\bJ \u0010\u0016\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\fJ\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u000e\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aJ,\u0010\u001f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001d\u001a\u00020\n2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH\u0007J\u0016\u0010!\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0006J\u001e\u0010%\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0006J\u0016\u0010(\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&J\u000e\u0010)\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010+\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0006J\u001e\u0010,\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fJ\u0016\u0010.\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0006J\u0018\u00100\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0018\u00101\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u001e\u00103\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fJ\u000e\u00104\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002J\u001e\u00107\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000fJ\u001e\u0010:\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u00109\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\fJ\u001e\u0010=\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010\fJ*\u0010>\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u001a\u0010\u0010\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0018\u00010\fJ;\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010@\u001a\u00020?2\u0006\u0010\u001d\u001a\u00020\n2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\b\u0010A\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bC\u0010DJ\u0016\u0010G\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010F\u001a\u00020EJ\u0016\u0010H\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010F\u001a\u00020EJ\u0018\u0010I\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u000e\u0010J\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010K\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002J,\u0010L\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH\u0007J\u0012\u0010M\u001a\u0004\u0018\u00010\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0016\u0010P\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010O\u001a\u00020NJ\u0016\u0010R\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010Q\u001a\u00020\u0006R'\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020T0S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010U\u001a\u0004\bV\u0010WR\u0016\u0010Y\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00104R'\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020&0S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010U\u001a\u0004\bZ\u0010W¨\u0006^"}, d2 = {"Lcom/tplink/libtprobotmaprender/TPRobotMapRender;", "", "Landroid/view/ViewGroup;", "container", "", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapViewItem;", "", "drawableViewItemMap", "Lpf0/j;", "l", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "drawableBean", "", "Lkotlin/Pair;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanRooms", "G", "m", "c", "Lua0/c;", "listeners", "a", "Lua0/h;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "mapAreaUnit", "u", "robotMapDrawableBean", "viewItems", "j", "gray", "B", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapEditOperation;", "operation", "needRefreshData", "v", "Lcom/tplink/libtprobotmapcommon/model/c;", "layoutParams", "w", "n", "interactive", "r", "t", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "s", "item", "e", "b", "roomIdList", "H", "I", "roomId", "config", "J", "Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean;", "areaList", "D", "Lcom/tplink/libtprobotmapcommon/model/e;", "roomInfoList", "F", ExifInterface.LONGITUDE_EAST, "Landroid/content/Context;", "context", "maxBitmapByte", "Landroid/graphics/Bitmap;", "h", "(Landroid/content/Context;Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;Ljava/util/List;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "angle", "p", "z", "q", "C", "i", "o", "d", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotIconState;", "robotIconState", "y", "atBase", "x", "", "Lcom/tplink/libtprobotmaprender/widget/TPRobotMapView;", "Lpf0/f;", "g", "()Ljava/util/Map;", "mMapViews", "mMapAreaUnit", "f", "mMapViewLayoutParams", "<init>", "()V", "libtprobotmaprender_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TPRobotMapRender {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mMapAreaUnit;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f mMapViews = kotlin.b.b(new yf0.a<Map<ViewGroup, TPRobotMapView>>() { // from class: com.tplink.libtprobotmaprender.TPRobotMapRender$mMapViews$2
        @Override // yf0.a
        public final Map<ViewGroup, TPRobotMapView> invoke() {
            return new LinkedHashMap();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f mMapViewLayoutParams = kotlin.b.b(new yf0.a<Map<ViewGroup, RobotMapViewLayoutParams>>() { // from class: com.tplink.libtprobotmaprender.TPRobotMapRender$mMapViewLayoutParams$2
        @Override // yf0.a
        public final Map<ViewGroup, RobotMapViewLayoutParams> invoke() {
            return new LinkedHashMap();
        }
    });

    /* JADX INFO: compiled from: TPRobotMapRender.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f71267a;

        static {
            int[] iArr = new int[RobotMapViewItem.values().length];
            try {
                iArr[RobotMapViewItem.VIRTUAL_WALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotMapViewItem.EXCLUSION_AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotMapViewItem.CLEAN_AREA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RobotMapViewItem.DRY_AREA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f71267a = iArr;
        }
    }

    private final void G(ViewGroup viewGroup, RobotMapDrawableBean robotMapDrawableBean, List<Pair<String, RobotCleanConfig>> list) {
        robotMapDrawableBean.u1(list);
        m(viewGroup, robotMapDrawableBean);
    }

    private final Map<ViewGroup, RobotMapViewLayoutParams> f() {
        return (Map) this.mMapViewLayoutParams.getValue();
    }

    private final Map<ViewGroup, TPRobotMapView> g() {
        return (Map) this.mMapViews.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k(TPRobotMapRender tPRobotMapRender, ViewGroup viewGroup, RobotMapDrawableBean robotMapDrawableBean, List list, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            list = null;
        }
        tPRobotMapRender.j(viewGroup, robotMapDrawableBean, list);
    }

    private final void l(ViewGroup viewGroup, Map<RobotMapViewItem, Boolean> map) {
        TPRobotMapView tPRobotMapView = g().get(viewGroup);
        if (tPRobotMapView != null) {
            tPRobotMapView.setViewItemDrawable(map);
        }
    }

    private final void m(ViewGroup viewGroup, RobotMapDrawableBean robotMapDrawableBean) {
        TPRobotMapView tPRobotMapView = g().get(viewGroup);
        if (tPRobotMapView != null) {
            tPRobotMapView.v0(robotMapDrawableBean);
        }
    }

    public final void A(ViewGroup viewGroup, h hVar) {
        TPRobotMapView tPRobotMapView = g().get(viewGroup);
        if (tPRobotMapView != null) {
            tPRobotMapView.setShowErrorPointListener(hVar);
        }
    }

    public final void B(ViewGroup container, boolean z11) {
        j.h(container, "container");
        TPRobotMapView tPRobotMapView = g().get(container);
        if (tPRobotMapView != null) {
            tPRobotMapView.setUnselectedRoomColorGray(z11);
        }
    }

    public final boolean C(ViewGroup container) {
        j.h(container, "container");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD == null) {
            return false;
        }
        boolean zO1 = robotMapDrawableBeanD.o1();
        if (!zO1) {
            return zO1;
        }
        v(container, RobotMapEditOperation.OPERATION_SPLIT_ROOM, true);
        j(container, robotMapDrawableBeanD, null);
        return zO1;
    }

    public final void D(ViewGroup container, List<AreaDrawableBean> list) {
        j.h(container, "container");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD != null) {
            robotMapDrawableBeanD.t1(list);
            m(container, robotMapDrawableBeanD);
        }
    }

    public final void E(ViewGroup container, List<Pair<String, RobotCleanConfig>> list) {
        j.h(container, "container");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD != null) {
            G(container, robotMapDrawableBeanD, list);
            k(this, container, robotMapDrawableBeanD, null, 4, null);
        }
    }

    public final void F(ViewGroup container, List<RobotRoomInfo> list) {
        j.h(container, "container");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD != null) {
            robotMapDrawableBeanD.v1(list);
            k(this, container, robotMapDrawableBeanD, null, 4, null);
        }
    }

    public final void H(ViewGroup container, List<String> list) {
        j.h(container, "container");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD != null) {
            robotMapDrawableBeanD.w1(list);
            k(this, container, robotMapDrawableBeanD, null, 4, null);
        }
    }

    public final void I(ViewGroup container) {
        j.h(container, "container");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD != null) {
            robotMapDrawableBeanD.x1();
            k(this, container, robotMapDrawableBeanD, null, 4, null);
        }
    }

    public final void J(ViewGroup container, String roomId, RobotCleanConfig config) {
        j.h(container, "container");
        j.h(roomId, "roomId");
        j.h(config, "config");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD != null) {
            robotMapDrawableBeanD.y1(roomId, config);
            m(container, robotMapDrawableBeanD);
        }
    }

    public final void a(ViewGroup viewGroup, List<? extends ua0.c> list) {
        TPRobotMapView tPRobotMapView = g().get(viewGroup);
        if (tPRobotMapView != null) {
            tPRobotMapView.D(list);
        }
    }

    public final void b(ViewGroup container, RobotMapViewItem robotMapViewItem) {
        j.h(container, "container");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD != null) {
            robotMapDrawableBeanD.d(robotMapViewItem);
            j(container, robotMapDrawableBeanD, null);
        }
    }

    public final void c() {
        g().clear();
    }

    public final RobotMapDrawableBean d(ViewGroup container) {
        TPRobotMapView tPRobotMapView = g().get(container);
        if (tPRobotMapView != null) {
            return tPRobotMapView.getMMapDrawableBean();
        }
        return null;
    }

    public final int e(ViewGroup container, RobotMapViewItem item) {
        int size;
        j.h(container, "container");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD == null) {
            return 0;
        }
        int i11 = item == null ? -1 : b.f71267a[item.ordinal()];
        if (i11 == 1) {
            size = robotMapDrawableBeanD.G().size();
        } else if (i11 == 2) {
            size = robotMapDrawableBeanD.E().size();
        } else {
            if (i11 != 3) {
                return 0;
            }
            size = robotMapDrawableBeanD.C().size();
        }
        return size;
    }

    public final Bitmap h(Context context, RobotMapDrawableBean robotMapDrawableBean, List<? extends RobotMapViewItem> viewItems, Integer maxBitmapByte) {
        j.h(context, "context");
        j.h(robotMapDrawableBean, "robotMapDrawableBean");
        return ya0.a.f93186a.k(context, robotMapDrawableBean, viewItems, maxBitmapByte);
    }

    public final void i(ViewGroup container) {
        j.h(container, "container");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD != null) {
            robotMapDrawableBeanD.t();
            j(container, robotMapDrawableBeanD, null);
        }
    }

    @MainThread
    public final void j(ViewGroup viewGroup, RobotMapDrawableBean robotMapDrawableBean, List<? extends RobotMapViewItem> list) {
        pf0.j jVar;
        j.h(robotMapDrawableBean, "robotMapDrawableBean");
        if (viewGroup == null) {
            return;
        }
        va0.b bVar = va0.b.f91293a;
        bVar.c("TPRobotMapRender", "refreshMap... \n ");
        TPRobotMapView tPRobotMapView = g().get(viewGroup);
        if (tPRobotMapView != null) {
            tPRobotMapView.setRobotMap(robotMapDrawableBean);
            if (list != null) {
                t(viewGroup, list);
            }
            bVar.c("TPRobotMapRender", "refreshMap done \n ");
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            o(viewGroup, robotMapDrawableBean, list);
        }
    }

    public final void n(ViewGroup container) {
        j.h(container, "container");
        TPRobotMapView tPRobotMapView = g().get(container);
        if (tPRobotMapView != null) {
            tPRobotMapView.C(true);
            tPRobotMapView.invalidate();
        }
    }

    @MainThread
    public final void o(ViewGroup viewGroup, RobotMapDrawableBean drawableBean, List<? extends RobotMapViewItem> list) {
        TPRobotMapView tPRobotMapView;
        j.h(drawableBean, "drawableBean");
        if (viewGroup == null) {
            return;
        }
        RobotMapDrawableBean robotMapDrawableBeanS = drawableBean.s();
        va0.b bVar = va0.b.f91293a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("renderMap: \n container = ");
        sb2.append(viewGroup);
        sb2.append(" \n drawableBean = ");
        sb2.append(drawableBean);
        sb2.append(" \n cloneDrawableBean = ");
        sb2.append(robotMapDrawableBeanS);
        sb2.append(" \n mapView.isAttachedToWindow = ");
        TPRobotMapView tPRobotMapView2 = g().get(viewGroup);
        pf0.j jVar = null;
        sb2.append(tPRobotMapView2 != null ? Boolean.valueOf(tPRobotMapView2.isAttachedToWindow()) : null);
        sb2.append(" \n mapView.container = ");
        TPRobotMapView tPRobotMapView3 = g().get(viewGroup);
        sb2.append(tPRobotMapView3 != null ? tPRobotMapView3.getContainer() : null);
        sb2.append(" \n mapView.parent = ");
        TPRobotMapView tPRobotMapView4 = g().get(viewGroup);
        sb2.append(tPRobotMapView4 != null ? tPRobotMapView4.getParent() : null);
        sb2.append(" \n mapView.measuredWidth = ");
        TPRobotMapView tPRobotMapView5 = g().get(viewGroup);
        sb2.append(tPRobotMapView5 != null ? Integer.valueOf(tPRobotMapView5.getMeasuredWidth()) : null);
        sb2.append(" \n mapView.measuredHeight = ");
        TPRobotMapView tPRobotMapView6 = g().get(viewGroup);
        sb2.append(tPRobotMapView6 != null ? Integer.valueOf(tPRobotMapView6.getMeasuredHeight()) : null);
        sb2.append(" \n mapView.visibility = ");
        TPRobotMapView tPRobotMapView7 = g().get(viewGroup);
        sb2.append(tPRobotMapView7 != null ? Integer.valueOf(tPRobotMapView7.getVisibility()) : null);
        sb2.append(" \n container.measuredWidth = ");
        sb2.append(viewGroup.getMeasuredWidth());
        sb2.append(" \n container.measuredHeight = ");
        sb2.append(viewGroup.getMeasuredHeight());
        sb2.append(" \n container.childCount = ");
        sb2.append(viewGroup.getChildCount());
        sb2.append(" \n container.visibility =  ");
        sb2.append(viewGroup.getVisibility());
        bVar.c("TPRobotMapRender", sb2.toString());
        robotMapDrawableBeanS.X0(this.mMapAreaUnit);
        TPRobotMapView tPRobotMapView8 = g().get(viewGroup);
        if (tPRobotMapView8 != null) {
            if (!j.c(tPRobotMapView8.getParent(), viewGroup)) {
                tPRobotMapView8 = null;
            }
            if (tPRobotMapView8 != null) {
                tPRobotMapView8.setRobotMap(robotMapDrawableBeanS);
                jVar = pf0.j.f86523a;
            }
        }
        if (jVar == null) {
            viewGroup.removeAllViews();
            TPRobotMapView tPRobotMapView9 = new TPRobotMapView(viewGroup, null, 0, 6, null);
            viewGroup.addView(tPRobotMapView9);
            RobotMapViewLayoutParams robotMapViewLayoutParams = f().get(viewGroup);
            if (robotMapViewLayoutParams != null) {
                tPRobotMapView9.setMapLayoutParams(robotMapViewLayoutParams);
            }
            tPRobotMapView9.setRobotMap(robotMapDrawableBeanS);
            g().put(viewGroup, tPRobotMapView9);
        }
        if (viewGroup.getVisibility() == 0 && (tPRobotMapView = g().get(viewGroup)) != null) {
            tPRobotMapView.setVisibility(0);
            tPRobotMapView.requestFocus();
            if (tPRobotMapView.getMeasuredWidth() * tPRobotMapView.getMeasuredHeight() == 0 || tPRobotMapView.getMeasuredWidth() != viewGroup.getMeasuredWidth() || tPRobotMapView.getMeasuredHeight() != viewGroup.getMeasuredHeight()) {
                tPRobotMapView.requestLayout();
            }
        }
        if (list != null) {
            t(viewGroup, list);
        }
    }

    public final void p(ViewGroup container, RobotMapAngle angle) {
        j.h(container, "container");
        j.h(angle, "angle");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD != null) {
            robotMapDrawableBeanD.S0(angle);
            k(this, container, robotMapDrawableBeanD, null, 4, null);
            n(container);
        }
    }

    public final void q(ViewGroup container, RobotMapViewItem robotMapViewItem) {
        j.h(container, "container");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD != null) {
            robotMapDrawableBeanD.T0(robotMapViewItem);
            v(container, RobotMapEditOperation.OPERATION_NONE, true);
        }
    }

    public final void r(ViewGroup container, boolean z11) {
        j.h(container, "container");
        TPRobotMapView tPRobotMapView = g().get(container);
        if (tPRobotMapView != null) {
            tPRobotMapView.setDisplayMapViewInteractive(z11);
        }
    }

    public final void s(ViewGroup container, boolean z11) {
        j.h(container, "container");
        TPRobotMapView tPRobotMapView = g().get(container);
        if (tPRobotMapView != null) {
            tPRobotMapView.setDisplayRobotPath(z11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(android.view.ViewGroup r10, java.util.List<? extends com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem> r11) {
        /*
            r9 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.j.h(r10, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem[] r1 = com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem.values()
            int r2 = r1.length
            r3 = 0
            r4 = r3
        L11:
            if (r4 >= r2) goto L49
            r5 = r1[r4]
            if (r11 == 0) goto L3e
            r6 = r11
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L1e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L33
            java.lang.Object r7 = r6.next()
            r8 = r7
            com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem r8 = (com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem) r8
            if (r8 != r5) goto L2f
            r8 = 1
            goto L30
        L2f:
            r8 = r3
        L30:
            if (r8 == 0) goto L1e
            goto L34
        L33:
            r7 = 0
        L34:
            com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem r7 = (com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem) r7
            if (r7 == 0) goto L3e
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r0.put(r7, r5)
            goto L46
        L3e:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.Object r5 = r0.put(r5, r6)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
        L46:
            int r4 = r4 + 1
            goto L11
        L49:
            r9.l(r10, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtprobotmaprender.TPRobotMapRender.t(android.view.ViewGroup, java.util.List):void");
    }

    public final void u(int i11) {
        this.mMapAreaUnit = i11;
    }

    public final void v(ViewGroup container, RobotMapEditOperation operation, boolean z11) {
        j.h(container, "container");
        j.h(operation, "operation");
        TPRobotMapView tPRobotMapView = g().get(container);
        if (tPRobotMapView != null) {
            tPRobotMapView.u0(operation, z11);
        }
    }

    public final void w(ViewGroup container, RobotMapViewLayoutParams layoutParams) {
        j.h(container, "container");
        j.h(layoutParams, "layoutParams");
        f().put(container, layoutParams);
        TPRobotMapView tPRobotMapView = g().get(container);
        if (tPRobotMapView != null) {
            tPRobotMapView.setMapLayoutParams(layoutParams);
            tPRobotMapView.invalidate();
        }
    }

    public final void x(ViewGroup container, boolean z11) {
        j.h(container, "container");
        TPRobotMapView tPRobotMapView = g().get(container);
        if (tPRobotMapView != null) {
            tPRobotMapView.setCurRobotAtBase(z11);
        }
    }

    public final void y(ViewGroup container, RobotIconState robotIconState) {
        j.h(container, "container");
        j.h(robotIconState, "robotIconState");
        TPRobotMapView tPRobotMapView = g().get(container);
        if (tPRobotMapView != null) {
            tPRobotMapView.setCurRobotIconState(robotIconState);
        }
    }

    public final void z(ViewGroup container, RobotMapAngle angle) {
        j.h(container, "container");
        j.h(angle, "angle");
        RobotMapDrawableBean robotMapDrawableBeanD = d(container);
        if (robotMapDrawableBeanD != null) {
            robotMapDrawableBeanD.W0(angle);
            k(this, container, robotMapDrawableBeanD, null, 4, null);
            n(container);
        }
    }
}
