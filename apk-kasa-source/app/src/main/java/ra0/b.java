package ra0;

import android.content.Context;
import android.graphics.Point;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapInfo;
import com.tplink.libtprobotmap.TPRobotMapManager;
import com.tplink.libtprobotmapcommon.enumclass.RobotIconState;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import com.tplink.libtprobotmapcommon.model.RobotMapThumbnail;
import com.tplink.libtprobotmapcommon.model.RobotMapViewLayoutParams;
import com.tplink.libtprobotmapcommon.model.RobotRoomInfo;
import java.util.List;
import kotlin.Pair;
import sa0.RobotCleanRoomInfo;
import sa0.SplitRoomOperationInfo;

/* JADX INFO: compiled from: TPRobotMapAPI.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    @Nullable
    public static String A(@Nullable String str) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).g0();
    }

    @NonNull
    public static LiveData<String> B(@Nullable String str) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).h0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C() throws Exception {
        va0.b.f91293a.c("TPRobotMapAPI", "displayRobotMapView done");
    }

    public static void D(@Nullable String str, @NonNull ViewGroup viewGroup) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).K0(viewGroup);
    }

    public static ze0.a E(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable String str2) {
        va0.b.f91293a.c("TPRobotMapAPI", "refreshDisplayRobotMapView");
        return y(str).R0(viewGroup, str2);
    }

    public static void F(@Nullable String str, @NonNull ViewGroup viewGroup, @NonNull RobotMapAngle robotMapAngle) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).V0(viewGroup, robotMapAngle);
    }

    public static void G(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable RobotMapViewItem robotMapViewItem) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).W0(viewGroup, robotMapViewItem);
    }

    public static void H(@Nullable String str, @NonNull ViewGroup viewGroup, boolean z11) {
        va0.b.f91293a.c("TPRobotMapAPI", "setDisplayMapViewInteractive(" + z11 + ")");
        y(str).X0(viewGroup, z11);
    }

    public static void I(@Nullable String str, @NonNull ViewGroup viewGroup, boolean z11) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).Y0(viewGroup, z11);
    }

    public static void J(@Nullable String str, @NonNull ViewGroup viewGroup, @NonNull RobotMapAngle robotMapAngle) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).Z0(viewGroup, robotMapAngle);
    }

    public static void K(@Nullable String str, int i11) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).a1(i11);
    }

    public static void L(@Nullable String str, boolean z11) {
        va0.b.f91293a.c("TPRobotMapAPI", "setMapDrawableNeedOptimize(" + z11 + ")");
        y(str).b1(z11);
    }

    public static void M(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable List<RobotMapViewItem> list) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).c1(viewGroup, list);
    }

    public static void N(@Nullable String str, @NonNull ViewGroup viewGroup, @NonNull RobotMapEditOperation robotMapEditOperation) {
        va0.b.f91293a.c("TPRobotMapAPI", "setMapEditOperationMode(" + robotMapEditOperation + ")");
        y(str).d1(viewGroup, robotMapEditOperation);
    }

    public static void O(@Nullable String str, @NonNull ViewGroup viewGroup, @NonNull RobotMapEditOperation robotMapEditOperation, boolean z11) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).e1(viewGroup, robotMapEditOperation, z11);
    }

    public static void P(@Nullable String str, @NonNull ViewGroup viewGroup, @NonNull RobotMapViewLayoutParams robotMapViewLayoutParams) {
        va0.b.f91293a.c("TPRobotMapAPI", "setMapLayoutParams()");
        y(str).f1(viewGroup, robotMapViewLayoutParams);
    }

    public static void Q(@Nullable String str, boolean z11) {
        va0.b.f91293a.c("TPRobotMapAPI", "setMapNeedVerticalFlip(" + z11 + ")");
        y(str).g1(z11);
    }

    public static void R(@Nullable String str, @NonNull ViewGroup viewGroup, boolean z11) {
        va0.b.f91293a.c("TPRobotMapAPI", "setRobotAtBase(" + z11 + ")");
        y(str).h1(viewGroup, z11);
    }

    public static void S(@Nullable String str, @NonNull ViewGroup viewGroup, @NonNull RobotIconState robotIconState) {
        va0.b.f91293a.c("TPRobotMapAPI", "setRobotIconState(" + robotIconState + ")");
        y(str).i1(viewGroup, robotIconState);
    }

    public static void T(@Nullable String str, @NonNull ViewGroup viewGroup, boolean z11) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).j1(viewGroup, z11);
    }

    public static void U(@Nullable String str, @NonNull ViewGroup viewGroup) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).k1(viewGroup);
    }

    public static void V(@Nullable String str, @NonNull ViewGroup viewGroup, @NonNull ua0.d dVar) {
        va0.b.f91293a.c("TPRobotMapAPI", "startDrawRobotMap");
        y(str).l1(viewGroup, dVar);
    }

    public static void W(@Nullable String str, @Nullable ua0.e eVar) {
        va0.b.f91293a.c("TPRobotMapAPI", "startGetMapDrawableBean");
        y(str).m1(eVar);
    }

    public static void X(@Nullable String str) {
        va0.b.f91293a.c("TPRobotMapAPI", "stopDrawRobotMap");
        y(str).n1();
    }

    public static void Y(@Nullable String str) {
        va0.b.f91293a.c("TPRobotMapAPI", "stopGetMapDrawableBean");
        y(str).o1();
    }

    public static void Z(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable List<List<Integer>> list) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).q1(viewGroup, list);
    }

    public static void a0(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable List<Pair<String, RobotCleanConfig>> list) {
        va0.b bVar = va0.b.f91293a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("updateDisplayingRoomCleanConfig() \n cleanRooms.size = ");
        sb2.append(list != null ? Integer.valueOf(list.size()) : "NULL");
        bVar.c("TPRobotMapAPI", sb2.toString());
        y(str).r1(viewGroup, list);
    }

    public static void b(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable List<ua0.c> list) {
        y(str).F(viewGroup, list);
    }

    public static void b0(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable List<RobotRoomInfo> list) {
        va0.b.f91293a.c("TPRobotMapAPI", "updateDisplayingRoomInfo");
        y(str).s1(viewGroup, list);
    }

    public static void c(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable RobotMapViewItem robotMapViewItem) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        y(str).G(viewGroup, robotMapViewItem);
    }

    public static void c0(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable List<String> list) {
        va0.b bVar = va0.b.f91293a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("updateDisplayingRoomSelectOrder() \n roomIdList.size = ");
        sb2.append(list != null ? Integer.valueOf(list.size()) : "NULL");
        bVar.c("TPRobotMapAPI", sb2.toString());
        y(str).t1(viewGroup, list);
    }

    public static ze0.a d(@Nullable String str, @Nullable String str2) {
        return y(str).H(str2);
    }

    public static void d0(@Nullable String str, @NonNull ViewGroup viewGroup) {
        va0.b.f91293a.c("TPRobotMapAPI", "updateDisplayingRoomSelectOrderByCleanOrder()");
        y(str).u1(viewGroup);
    }

    public static void e(@Nullable String str) {
        TPRobotMapManager.getInstance().deleteDevice(str);
    }

    public static void e0(@Nullable String str, @NonNull ViewGroup viewGroup, @NonNull String str2, @NonNull RobotCleanConfig robotCleanConfig) {
        va0.b.f91293a.c("TPRobotMapAPI", "updateDisplayingSingleRoomCleanConfig() \n roomId = " + str2);
        y(str).v1(viewGroup, str2, robotCleanConfig);
    }

    public static ze0.a f(@Nullable String str, @NonNull ViewGroup viewGroup, int i11, @Nullable List<RobotMapViewItem> list, @Nullable ua0.h hVar, @Nullable ua0.e eVar) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).J(viewGroup, i11, list, hVar, eVar);
    }

    public static ze0.a g(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable String str2, @Nullable List<RobotMapViewItem> list, boolean z11, @Nullable List<ua0.c> list2) {
        va0.b.f91293a.c("TPRobotMapAPI", "displayRobotMapView");
        return y(str).K(viewGroup, str2, list, z11, list2).l(new df0.a() { // from class: ra0.a
            @Override // df0.a
            public final void run() throws Exception {
                b.C();
            }
        });
    }

    public static ze0.a h(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable String str2, boolean z11, @Nullable List<ua0.c> list) {
        return g(str, viewGroup, str2, null, z11, list);
    }

    public static ze0.a i(@Nullable String str, @NonNull ViewGroup viewGroup, boolean z11) {
        return g(str, viewGroup, null, null, z11, null);
    }

    @Nullable
    public static RobotMapAngle j(@Nullable String str, @NonNull ViewGroup viewGroup) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).P(viewGroup);
    }

    @Nullable
    public static List<RobotCleanRoomInfo> k(@Nullable String str, @NonNull ViewGroup viewGroup) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).Q(viewGroup);
    }

    @Nullable
    public static List<String> l(@Nullable String str, @NonNull ViewGroup viewGroup) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).S(viewGroup);
    }

    @Nullable
    public static List<Pair<String, String>> m(@Nullable String str, @NonNull ViewGroup viewGroup) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).T(viewGroup);
    }

    public static int n(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable RobotMapViewItem robotMapViewItem) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).U(viewGroup, robotMapViewItem);
    }

    @Nullable
    public static List<List<Point>> o(@Nullable String str, @NonNull ViewGroup viewGroup) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).V(viewGroup);
    }

    @Nullable
    public static List<List<Point>> p(@Nullable String str, @NonNull ViewGroup viewGroup) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).W(viewGroup);
    }

    @Nullable
    public static List<List<Point>> q(@Nullable String str, @NonNull ViewGroup viewGroup) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).X(viewGroup);
    }

    @NonNull
    public static ze0.q<List<Pair<String, String>>> r(@Nullable String str, @NonNull Context context, @NonNull String str2) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).Y(context, str2);
    }

    public static ze0.q<List<RobotMapInfo>> s(@Nullable String str) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return t(str, false);
    }

    public static ze0.q<List<RobotMapInfo>> t(@Nullable String str, boolean z11) {
        return u(str, z11, false);
    }

    public static ze0.q<List<RobotMapInfo>> u(@Nullable String str, boolean z11, boolean z12) {
        va0.b.f91293a.c("TPRobotMapAPI", "getMapListInfo() \n deviceIdMd5 = " + str + " \n useCache = " + z11 + " \n bySerial = " + z12);
        return y(str).b0(z11, z12);
    }

    @Nullable
    public static RobotRoomInfo v(@Nullable String str, @NonNull ViewGroup viewGroup, @Nullable String str2, boolean z11) {
        va0.b.f91293a.c("TPRobotMapAPI", "getMapRoomInfo()");
        return y(str).c0(viewGroup, str2, z11);
    }

    @Nullable
    public static List<RobotRoomInfo> w(@Nullable String str, @NonNull ViewGroup viewGroup, boolean z11) {
        va0.b.f91293a.c("TPRobotMapAPI", "getMapRoomInfoList()");
        return y(str).d0(viewGroup, z11);
    }

    public static ze0.q<RobotMapThumbnail> x(@Nullable String str, @NonNull Context context, @Nullable List<RobotMapViewItem> list) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).e0(context, list);
    }

    private static f0 y(@Nullable String str) {
        return TPRobotMapManager.getInstance().getRobotMapUtil(str);
    }

    @Nullable
    public static SplitRoomOperationInfo z(@Nullable String str, @NonNull ViewGroup viewGroup) {
        va0.b.f91293a.c("TPRobotMapAPI", null);
        return y(str).f0(viewGroup);
    }
}
