package com.tplink.libtprobotmapstore;

import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import com.tplink.libtprobotmapcommon.model.RobotPathInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import pf0.f;
import yf0.l;
import za0.RobotMapDrawableStoreBean;
import ze0.q;

/* JADX INFO: compiled from: TPRobotMapStore.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b7\u00108J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\t\u001a\u00020\u0006J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0006\u0010\u0003\u001a\u00020\u0002J\"\u0010\u0011\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002J&\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u0010\u0019\u001a\u00020\u0016J\u0006\u0010\u001b\u001a\u00020\u0016J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001c\u001a\u00020\u0016J\u0016\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\nR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R7\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040%j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010)R'\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010/R\u0016\u00102\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00101R!\u00106\u001a\b\u0012\u0004\u0012\u00020\u0013038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/tplink/libtprobotmapstore/TPRobotMapStore;", "", "", "mapId", "Lza0/a;", "drawableStoreBeanRobot", "Lpf0/j;", "q", "d", "c", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "e", "f", "Lze0/q;", "l", "drawableBean", "mapHash", "s", "", "Lcom/tplink/libtprobotmapcommon/model/d;", "p", "o", "", "pathId", "pathPointList", "startPos", "t", "n", "recordId", "g", "r", "Ljava/lang/Object;", "a", "Lpf0/f;", "j", "()Ljava/lang/Object;", "mLock", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "b", "i", "()Ljava/util/HashMap;", "mDrawableBeanCacheMap", "", "h", "()Ljava/util/Map;", "mCleanRecordMapDrawableBeans", "Ljava/lang/Integer;", "mCurMapPathId", "I", "mCurMapPathEndPos", "", "k", "()Ljava/util/List;", "mMapPathPointList", "<init>", "()V", "libtprobotmapstore_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TPRobotMapStore {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Integer mCurMapPathId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mCurMapPathEndPos;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f mLock = b.b(new yf0.a<Object>() { // from class: com.tplink.libtprobotmapstore.TPRobotMapStore$mLock$2
        @Override // yf0.a
        public final Object invoke() {
            return new Object();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f mDrawableBeanCacheMap = b.b(new yf0.a<HashMap<String, RobotMapDrawableStoreBean>>() { // from class: com.tplink.libtprobotmapstore.TPRobotMapStore$mDrawableBeanCacheMap$2
        @Override // yf0.a
        public final HashMap<String, RobotMapDrawableStoreBean> invoke() {
            return new HashMap<>();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f mCleanRecordMapDrawableBeans = b.b(new yf0.a<Map<Integer, RobotMapDrawableBean>>() { // from class: com.tplink.libtprobotmapstore.TPRobotMapStore$mCleanRecordMapDrawableBeans$2
        @Override // yf0.a
        public final Map<Integer, RobotMapDrawableBean> invoke() {
            return new LinkedHashMap();
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final f mMapPathPointList = b.b(new yf0.a<List<RobotPathInfo>>() { // from class: com.tplink.libtprobotmapstore.TPRobotMapStore$mMapPathPointList$2
        @Override // yf0.a
        public final List<RobotPathInfo> invoke() {
            return new ArrayList();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotMapDrawableStoreBean d(String mapId) {
        RobotMapDrawableStoreBean robotMapDrawableStoreBean;
        synchronized (j()) {
            robotMapDrawableStoreBean = i().get(mapId);
            while (robotMapDrawableStoreBean == null) {
                va0.b.f91293a.c("TPRobotMapStore", "consumeMapDrawableBean: \n Target map id = " + mapId + " \n drawableBean is NULL and wait...");
                j().wait();
                robotMapDrawableStoreBean = i().get(mapId);
            }
            j().notifyAll();
            va0.b.f91293a.c("TPRobotMapStore", "consumeMapDrawableBean: \n Target map id = " + mapId + " \n Real map id = " + robotMapDrawableStoreBean.getDrawableBean().getMMapId() + " \n RobotMapDrawableStoreBean = " + robotMapDrawableStoreBean);
        }
        return robotMapDrawableStoreBean;
    }

    private final Map<Integer, RobotMapDrawableBean> h() {
        return (Map) this.mCleanRecordMapDrawableBeans.getValue();
    }

    private final HashMap<String, RobotMapDrawableStoreBean> i() {
        return (HashMap) this.mDrawableBeanCacheMap.getValue();
    }

    private final Object j() {
        return this.mLock.getValue();
    }

    private final List<RobotPathInfo> k() {
        return (List) this.mMapPathPointList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RobotMapDrawableStoreBean m(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (RobotMapDrawableStoreBean) tmp0.invoke(obj);
    }

    private final void q(String str, RobotMapDrawableStoreBean robotMapDrawableStoreBean) {
        synchronized (j()) {
            i().put(str, robotMapDrawableStoreBean);
            va0.b.f91293a.c("TPRobotMapStore", "produceMapDrawableBean: \n Target map id = " + str + " \n Real map id = " + robotMapDrawableStoreBean.getDrawableBean().getMMapId() + " \n RobotMapDrawableStoreBean = " + robotMapDrawableStoreBean);
            j().notifyAll();
            pf0.j jVar = pf0.j.f86523a;
        }
    }

    public final void c() {
        i().clear();
    }

    public final RobotMapDrawableBean e(String mapId) {
        RobotMapDrawableStoreBean robotMapDrawableStoreBean = i().get(mapId);
        if (robotMapDrawableStoreBean != null) {
            return robotMapDrawableStoreBean.getDrawableBean();
        }
        return null;
    }

    public final String f(String mapId) {
        RobotMapDrawableStoreBean robotMapDrawableStoreBean = i().get(mapId);
        if (robotMapDrawableStoreBean != null) {
            return robotMapDrawableStoreBean.getMapHash();
        }
        return null;
    }

    public final RobotMapDrawableBean g(int recordId) {
        return h().get(Integer.valueOf(recordId));
    }

    public final q<RobotMapDrawableStoreBean> l(final String mapId) {
        j.h(mapId, "mapId");
        q qVarR0 = q.h0(Boolean.TRUE).R0(jf0.a.c());
        final l<Boolean, RobotMapDrawableStoreBean> lVar = new l<Boolean, RobotMapDrawableStoreBean>() { // from class: com.tplink.libtprobotmapstore.TPRobotMapStore$getMapDrawableBean$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final RobotMapDrawableStoreBean invoke(Boolean it) {
                j.h(it, "it");
                return this.this$0.d(mapId);
            }
        };
        q<RobotMapDrawableStoreBean> qVarI0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtprobotmapstore.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return TPRobotMapStore.m(lVar, obj);
            }
        });
        j.g(qVarI0, "fun getMapDrawableBean(m…apId)\n            }\n    }");
        return qVarI0;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getMCurMapPathEndPos() {
        return this.mCurMapPathEndPos;
    }

    public final String o() {
        Integer num = this.mCurMapPathId;
        if (num != null) {
            return num.toString();
        }
        return null;
    }

    public final List<RobotPathInfo> p() {
        return k();
    }

    public final void r(int i11, RobotMapDrawableBean drawableBean) {
        j.h(drawableBean, "drawableBean");
        h().put(Integer.valueOf(i11), drawableBean);
    }

    public final void s(String str, RobotMapDrawableBean drawableBean, String str2) {
        j.h(drawableBean, "drawableBean");
        if (str == null) {
            str = "";
        }
        q(str, new RobotMapDrawableStoreBean(drawableBean, str2));
    }

    public final void t(int i11, List<RobotPathInfo> list, int i12) {
        va0.b bVar = va0.b.f91293a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("storeMapPathPointList: \n mCurMapPathId = ");
        sb2.append(this.mCurMapPathId);
        sb2.append("  newPathId = ");
        sb2.append(i11);
        sb2.append(" \n startPos = ");
        sb2.append(i12);
        sb2.append("  mCurMapPathEndPos = ");
        sb2.append(this.mCurMapPathEndPos);
        sb2.append(" \n oldPathPointList.size = ");
        sb2.append(k().size());
        sb2.append(" \n newPathPointList.size = ");
        sb2.append(list != null ? Integer.valueOf(list.size()) : null);
        bVar.c("TPRobotMapStore", sb2.toString());
        Integer num = this.mCurMapPathId;
        if (num == null || i11 != num.intValue()) {
            this.mCurMapPathId = Integer.valueOf(i11);
            this.mCurMapPathEndPos = 0;
            k().clear();
            if (list != null) {
                k().addAll(list);
                this.mCurMapPathEndPos = list.size();
            }
        } else if (list != null) {
            k().addAll(list.subList(Math.max(this.mCurMapPathEndPos - i12, 0), list.size()));
            this.mCurMapPathEndPos = i12 + list.size();
        }
        bVar.c("TPRobotMapStore", "storeMapPathPointList done: \n mCurMapPathEndPos = " + this.mCurMapPathEndPos + " \n mMapPathPointList.size = " + k().size());
    }
}
