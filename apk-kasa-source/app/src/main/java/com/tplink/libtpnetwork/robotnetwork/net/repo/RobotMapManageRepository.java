package com.tplink.libtpnetwork.robotnetwork.net.repo;

import android.graphics.Point;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.EditRoomDataExtraParam;
import com.tplink.libtpnetwork.robotnetwork.datamodel.EditRoomDataParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotAreaData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapIdParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RoomIdParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.SetAreaInfoParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.SetRobotMapInfoParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.SetSingleRobotMapInfoParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotMapManageRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 &2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010#\u001a\u00020 ¢\u0006\u0004\b$\u0010%J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006J&\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014J\"\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00180\u0018J\"\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00180\u0018J\u001c\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapManageRepository;", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotRepository;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SetAreaInfoParams;", "params", "Lze0/a;", "q2", "", "mapId", "", "newName", "u2", "mapAngle", "n2", "i2", "roomId1", "roomId2", "Lze0/q;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RoomIdParams;", "l2", "roomId", "Landroid/graphics/Point;", "splitPoint1", "splitPoint2", "z2", "", "forbidAreaList", "t2", "virtualWallList", "x2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotAreaData;", "roomInfoList", "y2", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "o", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "mDeviceContext", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "p", "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMapManageRepository extends RobotRepository {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext mDeviceContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotMapManageRepository(TPRobotDeviceContext mDeviceContext) {
        super(mDeviceContext);
        kotlin.jvm.internal.j.h(mDeviceContext, "mDeviceContext");
        this.mDeviceContext = mDeviceContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e A2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e j2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e o2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ze0.a q2(SetAreaInfoParams params) {
        ze0.q qVarK = p0(new Request(Method.SET_AREA_INFO, params), Void.class).k(e90.g.j());
        final RobotMapManageRepository$setRobotMapArea$1 robotMapManageRepository$setRobotMapArea$1 = new yf0.l<Response<Void>, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository$setRobotMapArea$1
            @Override // yf0.l
            public final ze0.e invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return ze0.a.e();
            }
        };
        ze0.a aVarT = qVarK.T(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.h2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapManageRepository.r2(robotMapManageRepository$setRobotMapArea$1, obj);
            }
        });
        final RobotMapManageRepository$setRobotMapArea$2 robotMapManageRepository$setRobotMapArea$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository$setRobotMapArea$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotMapManageRepository", th2, "setRobotMapArea() failed", new Object[0]);
            }
        };
        ze0.a aVarM = aVarT.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.i2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageRepository.s2(robotMapManageRepository$setRobotMapArea$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "postSingle(request, Void…() failed\")\n            }");
        return aVarM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e r2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e v2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final ze0.a i2(int mapId) {
        ze0.q qVarK = p0(new Request(Method.DELETE_MAP, new RobotMapIdParams(Integer.valueOf(mapId))), Void.class).k(e90.g.j());
        final RobotMapManageRepository$deleteRobotMap$1 robotMapManageRepository$deleteRobotMap$1 = new yf0.l<Response<Void>, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository$deleteRobotMap$1
            @Override // yf0.l
            public final ze0.e invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return ze0.a.e();
            }
        };
        ze0.a aVarT = qVarK.T(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.n2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapManageRepository.j2(robotMapManageRepository$deleteRobotMap$1, obj);
            }
        });
        final RobotMapManageRepository$deleteRobotMap$2 robotMapManageRepository$deleteRobotMap$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository$deleteRobotMap$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotMapManageRepository", th2, "deleteRobotMap() failed", new Object[0]);
            }
        };
        ze0.a aVarM = aVarT.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.e2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageRepository.k2(robotMapManageRepository$deleteRobotMap$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "postSingle(request, Void…() failed\")\n            }");
        return aVarM;
    }

    public final ze0.q<RoomIdParams> l2(int mapId, int roomId1, int roomId2) {
        ze0.q qVarK = p0(new Request(Method.SET_AUTO_AREA_DATA, new EditRoomDataParams(mapId, EditRoomDataParams.OPERATION_MERGE_ROOM, new EditRoomDataExtraParam(null, null, null, Integer.valueOf(roomId1), Integer.valueOf(roomId2), 7, null), 0, 8, null)), RoomIdParams.class).k(e90.g.g());
        final RobotMapManageRepository$mergeRobotMapRoom$1 robotMapManageRepository$mergeRobotMapRoom$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository$mergeRobotMapRoom$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotMapManageRepository", th2, "mergeRobotMapRoom() failed", new Object[0]);
            }
        };
        ze0.q<RoomIdParams> qVarE = qVarK.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.d2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageRepository.m2(robotMapManageRepository$mergeRobotMapRoom$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "postSingle(request, Room…() failed\")\n            }");
        return qVarE;
    }

    public final ze0.a n2(int mapId, int mapAngle) {
        ze0.q qVarK = p0(new Request(Method.SET_MAP_INFO, new SetRobotMapInfoParams(null, null, kotlin.collections.q.d(new SetSingleRobotMapInfoParams(mapId, null, Integer.valueOf(mapAngle), 2, null)), 3, null)), Void.class).k(e90.g.j());
        final RobotMapManageRepository$rotateRobotMap$1 robotMapManageRepository$rotateRobotMap$1 = new yf0.l<Response<Void>, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository$rotateRobotMap$1
            @Override // yf0.l
            public final ze0.e invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return ze0.a.e();
            }
        };
        ze0.a aVarT = qVarK.T(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.f2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapManageRepository.o2(robotMapManageRepository$rotateRobotMap$1, obj);
            }
        });
        final RobotMapManageRepository$rotateRobotMap$2 robotMapManageRepository$rotateRobotMap$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository$rotateRobotMap$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotMapManageRepository", th2, "rotateRobotMap() failed", new Object[0]);
            }
        };
        ze0.a aVarM = aVarT.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.g2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageRepository.p2(robotMapManageRepository$rotateRobotMap$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "postSingle(request, Void…() failed\")\n            }");
        return aVarM;
    }

    public final ze0.a t2(int mapId, List<? extends List<? extends Point>> forbidAreaList) {
        kotlin.jvm.internal.j.h(forbidAreaList, "forbidAreaList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = forbidAreaList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            RobotAreaData robotAreaData = null;
            if (!(list.size() > 3)) {
                list = null;
            }
            if (list != null) {
                List<Point> list2 = list;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(list2, 10));
                for (Point point : list2) {
                    arrayList2.add(kotlin.collections.r.l(Integer.valueOf(point.x), Integer.valueOf(point.y)));
                }
                robotAreaData = new RobotAreaData(null, null, arrayList2, RobotAreaData.AREA_TYPE_FORBID, null, 19, null);
            }
            if (robotAreaData != null) {
                arrayList.add(robotAreaData);
            }
        }
        return q2(new SetAreaInfoParams(mapId, kotlin.collections.q.d(RobotAreaData.AREA_TYPE_FORBID), arrayList));
    }

    public final ze0.a u2(int mapId, String newName) {
        kotlin.jvm.internal.j.h(newName, "newName");
        ze0.q qVarK = p0(new Request(Method.SET_MAP_INFO, new SetRobotMapInfoParams(null, null, kotlin.collections.q.d(new SetSingleRobotMapInfoParams(mapId, ac0.a.c(newName), null, 4, null)), 3, null)), Void.class).k(e90.g.j());
        final RobotMapManageRepository$setRobotMapName$1 robotMapManageRepository$setRobotMapName$1 = new yf0.l<Response<Void>, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository$setRobotMapName$1
            @Override // yf0.l
            public final ze0.e invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return ze0.a.e();
            }
        };
        ze0.a aVarT = qVarK.T(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.l2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapManageRepository.v2(robotMapManageRepository$setRobotMapName$1, obj);
            }
        });
        final RobotMapManageRepository$setRobotMapName$2 robotMapManageRepository$setRobotMapName$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository$setRobotMapName$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotMapManageRepository", th2, "setRobotMapName() failed", new Object[0]);
            }
        };
        ze0.a aVarM = aVarT.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.m2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageRepository.w2(robotMapManageRepository$setRobotMapName$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "postSingle(request, Void…() failed\")\n            }");
        return aVarM;
    }

    public final ze0.a x2(int mapId, List<? extends List<? extends Point>> virtualWallList) {
        kotlin.jvm.internal.j.h(virtualWallList, "virtualWallList");
        List<? extends List<? extends Point>> list = virtualWallList;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<Point> list2 = (List) it.next();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(list2, 10));
            for (Point point : list2) {
                arrayList2.add(kotlin.collections.r.l(Integer.valueOf(point.x), Integer.valueOf(point.y)));
            }
            arrayList.add(new RobotAreaData(null, null, arrayList2, RobotAreaData.AREA_TYPE_VIRTUAL_WALL, null, 19, null));
        }
        return q2(new SetAreaInfoParams(mapId, kotlin.collections.q.d(RobotAreaData.AREA_TYPE_VIRTUAL_WALL), arrayList));
    }

    public final ze0.a y2(int mapId, List<RobotAreaData> roomInfoList) {
        kotlin.jvm.internal.j.h(roomInfoList, "roomInfoList");
        return q2(new SetAreaInfoParams(mapId, kotlin.collections.q.d("room"), roomInfoList));
    }

    public final ze0.a z2(int mapId, int roomId, Point splitPoint1, Point splitPoint2) {
        kotlin.jvm.internal.j.h(splitPoint1, "splitPoint1");
        kotlin.jvm.internal.j.h(splitPoint2, "splitPoint2");
        ze0.q qVarK = p0(new Request(Method.SET_AUTO_AREA_DATA, new EditRoomDataParams(mapId, EditRoomDataParams.OPERATION_SPLIT_ROOM, new EditRoomDataExtraParam(Integer.valueOf(roomId), kotlin.collections.r.l(Integer.valueOf(splitPoint1.x), Integer.valueOf(splitPoint1.y)), kotlin.collections.r.l(Integer.valueOf(splitPoint2.x), Integer.valueOf(splitPoint2.y)), null, null, 24, null), 0, 8, null)), RoomIdParams.class).k(e90.g.g());
        final RobotMapManageRepository$splitRobotMapRoom$1 robotMapManageRepository$splitRobotMapRoom$1 = new yf0.l<RoomIdParams, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository$splitRobotMapRoom$1
            @Override // yf0.l
            public final ze0.e invoke(RoomIdParams it) {
                kotlin.jvm.internal.j.h(it, "it");
                return ze0.a.e();
            }
        };
        ze0.a aVarT = qVarK.T(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.j2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapManageRepository.A2(robotMapManageRepository$splitRobotMapRoom$1, obj);
            }
        });
        final RobotMapManageRepository$splitRobotMapRoom$2 robotMapManageRepository$splitRobotMapRoom$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository$splitRobotMapRoom$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotMapManageRepository", th2, "splitRobotMapRoom() failed", new Object[0]);
            }
        };
        ze0.a aVarM = aVarT.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.k2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageRepository.B2(robotMapManageRepository$splitRobotMapRoom$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "postSingle(request, Room…() failed\")\n            }");
        return aVarM;
    }
}
