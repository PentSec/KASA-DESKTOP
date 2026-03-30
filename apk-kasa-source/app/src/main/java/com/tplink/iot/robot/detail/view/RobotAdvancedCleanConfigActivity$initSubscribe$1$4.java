package com.tplink.iot.robot.detail.view;

import android.view.ViewGroup;
import com.tplink.iot.robot.detail.adapter.RobotRoomCleanOrderAdapter;
import com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.model.RobotRoomInfo;
import cu.RobotCleanRoomItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Lambda;
import sa0.RobotCleanRoomInfo;

/* JADX INFO: compiled from: RobotAdvancedCleanConfigActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleData;", "kotlin.jvm.PlatformType", "customRule", "Lpf0/j;", "invoke", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleData;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotAdvancedCleanConfigActivity$initSubscribe$1$4 extends Lambda implements yf0.l<CustomCleanRuleData, pf0.j> {
    final /* synthetic */ RobotAdvancedCleanConfigViewModel $this_run;
    final /* synthetic */ RobotAdvancedCleanConfigActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotAdvancedCleanConfigActivity$initSubscribe$1$4(RobotAdvancedCleanConfigActivity robotAdvancedCleanConfigActivity, RobotAdvancedCleanConfigViewModel robotAdvancedCleanConfigViewModel) {
        super(1);
        this.this$0 = robotAdvancedCleanConfigActivity;
        this.$this_run = robotAdvancedCleanConfigViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(CustomCleanRuleData customCleanRuleData, RobotAdvancedCleanConfigViewModel this_run, RobotAdvancedCleanConfigActivity this$0, ViewGroup container) {
        List listI;
        Pair pair;
        String str;
        ArrayList arrayList;
        List<RobotCleanItemParams> cleanItemList;
        String roomName;
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(container, "$container");
        com.tplink.iot.robot.utils.b bVar = com.tplink.iot.robot.utils.b.f48895a;
        List<Pair<String, RobotCleanConfig>> listA = bVar.a(customCleanRuleData);
        ra0.b.M(this$0.mDeviceIdMD5, container, bVar.b(RobotCleanModeType.CustomType.INSTANCE));
        Integer value = this_run.Z().getValue();
        if (value == null || value.intValue() != 1) {
            ra0.b.N(this$0.mDeviceIdMD5, container, RobotMapEditOperation.OPERATION_CUSTOM_ROOM_CLEAN);
            ra0.b.a0(this$0.mDeviceIdMD5, container, listA);
            String str2 = this$0.mDeviceIdMD5;
            if (listA == null || (pair = (Pair) CollectionsKt___CollectionsKt.N(listA)) == null || (str = (String) pair.getFirst()) == null || (listI = kotlin.collections.q.d(str)) == null) {
                listI = kotlin.collections.r.i();
            }
            ra0.b.c0(str2, container, listI);
            return;
        }
        ra0.b.N(this$0.mDeviceIdMD5, container, RobotMapEditOperation.OPERATION_DISPLAY_ROOM_ORDER);
        String str3 = this$0.mDeviceIdMD5;
        if (listA != null) {
            List<Pair<String, RobotCleanConfig>> list = listA;
            arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).getFirst());
            }
        } else {
            arrayList = null;
        }
        ra0.b.c0(str3, container, arrayList);
        if (customCleanRuleData == null || (cleanItemList = customCleanRuleData.getCleanItemList()) == null) {
            return;
        }
        List<RobotCleanItemParams> list2 = cleanItemList;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            String strValueOf = String.valueOf(((RobotCleanItemParams) it2.next()).getId());
            RobotRoomInfo robotRoomInfoV = ra0.b.v(this$0.mDeviceIdMD5, container, strValueOf, false);
            if (robotRoomInfoV == null || (roomName = robotRoomInfoV.getRoomName()) == null) {
                roomName = "";
            }
            arrayList2.add(new RobotCleanRoomItem(strValueOf, roomName));
        }
        RobotRoomCleanOrderAdapter robotRoomCleanOrderAdapter = this$0.mAdvancedRoomCleanOrderAdapter;
        if (robotRoomCleanOrderAdapter != null) {
            robotRoomCleanOrderAdapter.t(arrayList2);
        }
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(CustomCleanRuleData customCleanRuleData) {
        invoke2(customCleanRuleData);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final CustomCleanRuleData customCleanRuleData) {
        RobotCleanRoomInfo robotCleanRoomInfo;
        String string;
        String roomName;
        final ViewGroup viewGroup = this.this$0.mAdvancedCleanMapViewContainer;
        if (viewGroup != null) {
            final RobotAdvancedCleanConfigActivity robotAdvancedCleanConfigActivity = this.this$0;
            final RobotAdvancedCleanConfigViewModel robotAdvancedCleanConfigViewModel = this.$this_run;
            List<RobotCleanItemParams> cleanItemList = customCleanRuleData.getCleanItemList();
            boolean z11 = false;
            if (cleanItemList != null) {
                ArrayList arrayList = new ArrayList();
                for (RobotCleanItemParams robotCleanItemParams : cleanItemList) {
                    Integer id2 = robotCleanItemParams.getId();
                    if (id2 == null || (string = id2.toString()) == null) {
                        robotCleanRoomInfo = null;
                    } else {
                        RobotRoomInfo robotRoomInfoV = ra0.b.v(robotAdvancedCleanConfigActivity.mDeviceIdMD5, viewGroup, string, z11);
                        if (robotRoomInfoV == null || (roomName = robotRoomInfoV.getRoomName()) == null) {
                            roomName = "";
                        }
                        robotCleanRoomInfo = new RobotCleanRoomInfo(string, roomName, new RobotCleanConfig(robotCleanItemParams.getCleanTimes(), robotCleanItemParams.getSweepLevel(), robotCleanItemParams.getMopLevel(), null, 8, null));
                    }
                    if (robotCleanRoomInfo != null) {
                        arrayList.add(robotCleanRoomInfo);
                    }
                    z11 = false;
                }
                List listSh = robotAdvancedCleanConfigActivity.sh();
                listSh.clear();
                listSh.addAll(arrayList);
            }
            ra0.b.h(robotAdvancedCleanConfigActivity.mDeviceIdMD5, viewGroup, null, false, kotlin.collections.q.d(robotAdvancedCleanConfigActivity.th())).l(new df0.a() { // from class: com.tplink.iot.robot.detail.view.e
                @Override // df0.a
                public final void run() {
                    RobotAdvancedCleanConfigActivity$initSubscribe$1$4.b(customCleanRuleData, robotAdvancedCleanConfigViewModel, robotAdvancedCleanConfigActivity, viewGroup);
                }
            }).C();
        }
    }
}
