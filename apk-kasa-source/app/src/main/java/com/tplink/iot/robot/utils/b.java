package com.tplink.iot.robot.utils;

import android.view.ViewGroup;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotDrawMapUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J$\u0010\u0011\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fJ4\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u001a\u0010\u0015\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0018\u00010\u0004¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/robot/utils/b;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "cleanMode", "", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapViewItem;", "b", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapEditOperation;", "f", "c", "e", "d", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleData;", "customRule", "Lkotlin/Pair;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "a", "deviceIdMD5", "Landroid/view/ViewGroup;", "container", "cleanRooms", "Lpf0/j;", "g", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f48895a = new b();

    private b() {
    }

    public final List<Pair<String, RobotCleanConfig>> a(CustomCleanRuleData customRule) {
        List<RobotCleanItemParams> cleanItemList;
        String string;
        if (customRule == null || (cleanItemList = customRule.getCleanItemList()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (RobotCleanItemParams robotCleanItemParams : cleanItemList) {
            Integer id2 = robotCleanItemParams.getId();
            Pair pair = (id2 == null || (string = id2.toString()) == null) ? null : new Pair(string, new RobotCleanConfig(robotCleanItemParams.getCleanTimes(), robotCleanItemParams.getSweepLevel(), robotCleanItemParams.getMopLevel(), null, 8, null));
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }

    public final List<RobotMapViewItem> b(RobotCleanModeType cleanMode) {
        j.h(cleanMode, "cleanMode");
        ArrayList arrayList = new ArrayList();
        arrayList.add(RobotMapViewItem.ROBOT);
        arrayList.add(RobotMapViewItem.BASE_STATION);
        arrayList.add(RobotMapViewItem.PATH);
        arrayList.add(RobotMapViewItem.VIRTUAL_WALL);
        arrayList.add(RobotMapViewItem.EXCLUSION_AREA);
        arrayList.add(RobotMapViewItem.ROOM);
        if (j.c(cleanMode, RobotCleanModeType.RoomType.INSTANCE)) {
            arrayList.add(RobotMapViewItem.ROOM_CLEAN_ORDER);
        } else if (cleanMode instanceof RobotCleanModeType.CustomType) {
            arrayList.add(RobotMapViewItem.ROOM_CLEAN_CONFIG);
            arrayList.add(RobotMapViewItem.ROOM_CLEAN_ORDER);
        } else if (j.c(cleanMode, RobotCleanModeType.AreaType.INSTANCE)) {
            arrayList.add(RobotMapViewItem.CLEAN_AREA);
        }
        return arrayList;
    }

    public final List<RobotMapViewItem> c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(RobotMapViewItem.ROBOT);
        arrayList.add(RobotMapViewItem.BASE_STATION);
        arrayList.add(RobotMapViewItem.PATH);
        arrayList.add(RobotMapViewItem.VIRTUAL_WALL);
        arrayList.add(RobotMapViewItem.EXCLUSION_AREA);
        arrayList.add(RobotMapViewItem.ROOM);
        return arrayList;
    }

    public final List<RobotMapViewItem> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(RobotMapViewItem.BASE_STATION);
        arrayList.add(RobotMapViewItem.PATH);
        arrayList.add(RobotMapViewItem.VIRTUAL_WALL);
        arrayList.add(RobotMapViewItem.ROOM);
        arrayList.add(RobotMapViewItem.EXCLUSION_AREA);
        return arrayList;
    }

    public final List<RobotMapViewItem> e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(RobotMapViewItem.ROBOT);
        arrayList.add(RobotMapViewItem.BASE_STATION);
        arrayList.add(RobotMapViewItem.VIRTUAL_WALL);
        arrayList.add(RobotMapViewItem.EXCLUSION_AREA);
        arrayList.add(RobotMapViewItem.ROOM);
        return arrayList;
    }

    public final RobotMapEditOperation f(RobotCleanModeType cleanMode) {
        j.h(cleanMode, "cleanMode");
        if (j.c(cleanMode, RobotCleanModeType.StandardType.INSTANCE) ? true : j.c(cleanMode, RobotCleanModeType.PoseType.INSTANCE) ? true : j.c(cleanMode, RobotCleanModeType.WallType.INSTANCE)) {
            return RobotMapEditOperation.OPERATION_NONE;
        }
        if (j.c(cleanMode, RobotCleanModeType.RoomType.INSTANCE)) {
            return RobotMapEditOperation.OPERATION_UPDATE_ROOM_ORDER;
        }
        if (j.c(cleanMode, RobotCleanModeType.AreaType.INSTANCE)) {
            return RobotMapEditOperation.OPERATION_EDIT_CLEAN_AREA;
        }
        if (cleanMode instanceof RobotCleanModeType.CustomType) {
            return RobotMapEditOperation.OPERATION_DISPLAY_CUSTOM_CLEAN;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void g(String deviceIdMD5, ViewGroup viewGroup, List<Pair<String, RobotCleanConfig>> list) {
        ArrayList arrayList;
        j.h(deviceIdMD5, "deviceIdMD5");
        if (viewGroup == null) {
            return;
        }
        ra0.b.a0(deviceIdMD5, viewGroup, list);
        if (list != null) {
            List<Pair<String, RobotCleanConfig>> list2 = list;
            arrayList = new ArrayList(s.s(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).getFirst());
            }
        } else {
            arrayList = null;
        }
        ra0.b.c0(deviceIdMD5, viewGroup, arrayList);
    }
}
