package com.tplink.iot.robot.setting.viewmodel;

import android.app.Application;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanAttr;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.GetScheduleRulesParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRuleResult;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository;
import com.tplink.libtprobotmapcommon.model.RobotMapThumbnail;
import cu.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: RobotScheduleViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 t2\u00020\u0001:\u0001uB\u0017\u0012\u0006\u0010$\u001a\u00020!\u0012\u0006\u0010*\u001a\u00020%¢\u0006\u0004\br\u0010sJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007J\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\u0002J\u0010\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0014\u001a\u00020\u0002J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0002J\u0006\u0010\u0018\u001a\u00020\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010 \u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R#\u00101\u001a\n ,*\u0004\u0018\u00010+0+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001c\u00105\u001a\n ,*\u0004\u0018\u000102028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0015068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0015068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0015068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00108R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000b068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00108R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00150@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00150@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010BR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00150\u00078\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00150\u00078\u0006¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010HR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00150\u00078\u0006¢\u0006\f\n\u0004\bM\u0010F\u001a\u0004\bA\u0010HR#\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b0\u00078\u0006¢\u0006\f\n\u0004\bO\u0010F\u001a\u0004\bP\u0010HR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00078\u0006¢\u0006\f\n\u0004\bR\u0010F\u001a\u0004\bS\u0010HR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00150\u00078\u0006¢\u0006\f\n\u0004\bU\u0010F\u001a\u0004\bV\u0010HR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00150\u00078\u0006¢\u0006\f\n\u0004\bX\u0010F\u001a\u0004\bY\u0010HR\u0018\u0010]\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R \u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u00108R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\t0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR'\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020e0d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bf\u0010.\u001a\u0004\bg\u0010hR9\u0010m\u001a \u0012\u0004\u0012\u00020\u0015\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040j0`0d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bk\u0010.\u001a\u0004\bl\u0010hR5\u0010q\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020n ,*\n\u0012\u0004\u0012\u00020n\u0018\u00010\b0\b0\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bo\u0010.\u001a\u0004\bp\u0010H¨\u0006v"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotScheduleViewModel;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "Lpf0/j;", "S1", "", "mapId", "R1", "Landroidx/lifecycle/LiveData;", "", "Lcu/e;", "U1", "", "c2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "params", "B1", "E1", "Z1", "id", "g2", "d2", "", "X1", "f2", "K1", "J1", "ruleId", "O1", "(Ljava/lang/Integer;)Ljava/lang/String;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "cleanAttr", "b2", "I1", "Landroid/app/Application;", "p0", "Landroid/app/Application;", "mApplication", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "b1", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "W1", "()Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "robotDeviceContext", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotScheduleRepository;", "kotlin.jvm.PlatformType", "i1", "Lpf0/f;", "Y1", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotScheduleRepository;", "scheduleRepository", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCustomCleanRepository;", "p1", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCustomCleanRepository;", "customCleanRepository", "Landroidx/lifecycle/MediatorLiveData;", "v1", "Landroidx/lifecycle/MediatorLiveData;", "_scheduleAddResult", "x1", "_scheduleEditResult", "y1", "_scheduleRemoveResult", "M1", "_dismissDialogEvent", "Landroidx/lifecycle/MutableLiveData;", "V1", "Landroidx/lifecycle/MutableLiveData;", "_advancedCleaningResult", "_mapRoomInfoResult", "i2", "Landroidx/lifecycle/LiveData;", "H1", "()Landroidx/lifecycle/LiveData;", "addResultLiveData", "p2", "Q1", "editResultLiveData", "v2", "removeScheduleLiveData", "x2", "a2", "schedulesLiveData", "y2", "P1", "dismissDialogEvent", "V2", "getAdvancedCleaningResult", "advancedCleaningResult", "p3", "getMapRoomInfoResult", "mapRoomInfoResult", "v3", "Ljava/lang/String;", "deviceRegion", "m4", "mapShortcutLiveData", "", "n4", "Ljava/util/List;", "mapShortcutList", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleData;", "o4", "getCacheCustomCleanRuleDataMap", "()Ljava/util/Map;", "cacheCustomCleanRuleDataMap", "Lkotlin/Pair;", "p4", "getCacheMapRoomInfoDataMap", "cacheMapRoomInfoDataMap", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleInfo;", "q4", "N1", "customCleanConfigListLiveData", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "r4", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotScheduleViewModel extends RobotSettingViewModel {

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final MediatorLiveData<Boolean> _dismissDialogEvent;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final MutableLiveData<Integer> _advancedCleaningResult;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private final LiveData<Integer> advancedCleaningResult;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext robotDeviceContext;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> _mapRoomInfoResult;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f scheduleRepository;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> addResultLiveData;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<cu.e>> mapShortcutLiveData;

    /* JADX INFO: renamed from: n4, reason: collision with root package name and from kotlin metadata */
    private final List<cu.e> mapShortcutList;

    /* JADX INFO: renamed from: o4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f cacheCustomCleanRuleDataMap;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final Application mApplication;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final RobotCustomCleanRepository customCleanRepository;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> editResultLiveData;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> mapRoomInfoResult;

    /* JADX INFO: renamed from: p4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f cacheMapRoomInfoDataMap;

    /* JADX INFO: renamed from: q4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f customCleanConfigListLiveData;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Integer> _scheduleAddResult;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> removeScheduleLiveData;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private String deviceRegion;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Integer> _scheduleEditResult;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<ScheduleRule>> schedulesLiveData;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Integer> _scheduleRemoveResult;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> dismissDialogEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotScheduleViewModel(Application mApplication, TPRobotDeviceContext robotDeviceContext) {
        super(mApplication, robotDeviceContext);
        kotlin.jvm.internal.j.h(mApplication, "mApplication");
        kotlin.jvm.internal.j.h(robotDeviceContext, "robotDeviceContext");
        this.mApplication = mApplication;
        this.robotDeviceContext = robotDeviceContext;
        this.scheduleRepository = kotlin.b.b(new yf0.a<RobotScheduleRepository>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel$scheduleRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotScheduleRepository invoke() {
                return (RobotScheduleRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.getRobotDeviceContext(), RobotScheduleRepository.class);
            }
        });
        this.customCleanRepository = (RobotCustomCleanRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(robotDeviceContext, RobotCustomCleanRepository.class);
        MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>();
        this._scheduleAddResult = mediatorLiveData;
        MediatorLiveData<Integer> mediatorLiveData2 = new MediatorLiveData<>();
        this._scheduleEditResult = mediatorLiveData2;
        MediatorLiveData<Integer> mediatorLiveData3 = new MediatorLiveData<>();
        this._scheduleRemoveResult = mediatorLiveData3;
        MediatorLiveData<Boolean> mediatorLiveData4 = new MediatorLiveData<>();
        this._dismissDialogEvent = mediatorLiveData4;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this._advancedCleaningResult = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this._mapRoomInfoResult = mutableLiveData2;
        this.addResultLiveData = mediatorLiveData;
        this.editResultLiveData = mediatorLiveData2;
        this.removeScheduleLiveData = mediatorLiveData3;
        this.schedulesLiveData = Y1().P2();
        this.dismissDialogEvent = mediatorLiveData4;
        this.advancedCleaningResult = mutableLiveData;
        this.mapRoomInfoResult = mutableLiveData2;
        this.mapShortcutLiveData = new MediatorLiveData<>();
        this.mapShortcutList = new ArrayList();
        this.cacheCustomCleanRuleDataMap = kotlin.b.b(new yf0.a<Map<Integer, CustomCleanRuleData>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel$cacheCustomCleanRuleDataMap$2
            @Override // yf0.a
            public final Map<Integer, CustomCleanRuleData> invoke() {
                return new LinkedHashMap();
            }
        });
        this.cacheMapRoomInfoDataMap = kotlin.b.b(new yf0.a<Map<Integer, List<Pair<? extends String, ? extends String>>>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel$cacheMapRoomInfoDataMap$2
            @Override // yf0.a
            public final Map<Integer, List<Pair<? extends String, ? extends String>>> invoke() {
                return new LinkedHashMap();
            }
        });
        this.customCleanConfigListLiveData = kotlin.b.b(new RobotScheduleViewModel$customCleanConfigListLiveData$2(this));
        if (robotDeviceContext.getIoTDevice() == null || robotDeviceContext.getIoTDevice().getLocalIoTDevice() == null) {
            return;
        }
        RobotBaseDeviceInfo localIoTDevice = robotDeviceContext.getIoTDevice().getLocalIoTDevice();
        kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo");
        this.deviceRegion = localIoTDevice.getRegion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M1(RobotScheduleViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    private final String R1(String mapId) {
        for (cu.e eVar : this.mapShortcutList) {
            if (kotlin.jvm.internal.j.c(eVar.getMapId(), mapId)) {
                return eVar.getMapName();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S1() {
        ze0.q<RobotMapThumbnail> qVarX = ra0.b.x(this.robotDeviceContext.getDeviceIdMD5(), getApplication(), com.tplink.iot.robot.utils.b.f48895a.e());
        final yf0.l<RobotMapThumbnail, pf0.j> lVar = new yf0.l<RobotMapThumbnail, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel$getMapShortCut$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotMapThumbnail robotMapThumbnail) {
                invoke2(robotMapThumbnail);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotMapThumbnail robotMapThumbnail) {
                List<cu.e> list = (List) this.this$0.mapShortcutLiveData.getValue();
                if (list == null) {
                    return;
                }
                for (cu.e eVar : list) {
                    if (kotlin.jvm.internal.j.c(eVar.getMapId(), robotMapThumbnail.getMapId())) {
                        Application application = this.this$0.getApplication();
                        kotlin.jvm.internal.j.f(application, "null cannot be cast to non-null type android.app.Application");
                        eVar.i(new BitmapDrawable(application.getResources(), robotMapThumbnail.getMapBitmap()));
                    }
                }
                this.this$0.mapShortcutLiveData.postValue(list);
            }
        };
        io.reactivex.disposables.b bVarM0 = qVarX.M0(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.n3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleViewModel.T1(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarM0, "private fun getMapShortC…ompositeDisposable)\n    }");
        ku.a.a(bVarM0, getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final RobotScheduleRepository Y1() {
        return (RobotScheduleRepository) this.scheduleRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h2(RobotScheduleViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.f2();
        this$0._scheduleRemoveResult.setValue(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void B1(ScheduleRule params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q<ScheduleRuleResult> qVarT2 = Y1().t2(params);
        final yf0.l<ScheduleRuleResult, pf0.j> lVar = new yf0.l<ScheduleRuleResult, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel$addScheduleRule$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ScheduleRuleResult scheduleRuleResult) {
                invoke2(scheduleRuleResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ScheduleRuleResult scheduleRuleResult) {
                this.this$0.f2();
                this.this$0._scheduleAddResult.setValue(TextUtils.isEmpty(scheduleRuleResult.getConflictId()) ? 0 : 10000);
            }
        };
        df0.g<? super ScheduleRuleResult> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.g3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleViewModel.C1(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel$addScheduleRule$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0._scheduleAddResult.setValue(com.tplink.iot.Utils.n0.d(th2) ? -1012 : Integer.valueOf(g80.u.a(th2)));
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarT2.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.h3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleViewModel.D1(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun addScheduleRule(para…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }

    public final void E1(ScheduleRule params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q<ScheduleRuleResult> qVarZ2 = Y1().z2(params);
        final yf0.l<ScheduleRuleResult, pf0.j> lVar = new yf0.l<ScheduleRuleResult, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel$editScheduleRule$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ScheduleRuleResult scheduleRuleResult) {
                invoke2(scheduleRuleResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ScheduleRuleResult scheduleRuleResult) {
                this.this$0.f2();
                this.this$0._scheduleEditResult.setValue(TextUtils.isEmpty(scheduleRuleResult.getConflictId()) ? 0 : 10000);
            }
        };
        df0.g<? super ScheduleRuleResult> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.i3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleViewModel.F1(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel$editScheduleRule$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0._scheduleEditResult.setValue(com.tplink.iot.Utils.n0.d(th2) ? -1012 : Integer.valueOf(g80.u.a(th2)));
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarZ2.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.j3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleViewModel.G1(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun editScheduleRule(par…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }

    public final LiveData<Integer> H1() {
        return this.addResultLiveData;
    }

    public final int I1(CleanAttr cleanAttr) {
        Integer cleanMode = cleanAttr != null ? cleanAttr.getCleanMode() : null;
        if (cleanMode != null && cleanMode.intValue() == 0) {
            return R.drawable.robot_cleaning_whole_house;
        }
        if (cleanMode != null && cleanMode.intValue() == 3) {
            Integer customRuleId = cleanAttr.getCustomRuleId();
            if (customRuleId != null && customRuleId.intValue() == 0) {
                return R.drawable.robot_cleaning_whole_house;
            }
        } else if (cleanMode == null || cleanMode.intValue() != 5) {
            return R.drawable.robot_cleaning_whole_house;
        }
        return R.drawable.robot_cleaning_room;
    }

    public final String J1(String mapId) {
        if (this.mapShortcutList.size() > 1 && mapId != null) {
            return R1(mapId);
        }
        return null;
    }

    public final void K1() {
        ze0.q<List<CustomCleanRuleInfo>> qVarU2 = this.customCleanRepository.u2();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel$getCustomCleanConfigList$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.getIsLoading().set(true);
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarU2.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.k3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleViewModel.L1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.l3
            @Override // df0.a
            public final void run() {
                RobotScheduleViewModel.M1(this.f48571a);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "fun getCustomCleanConfig…ompositeDisposable)\n    }");
        ku.a.a(bVarL0, getCompositeDisposable());
    }

    public final LiveData<List<CustomCleanRuleInfo>> N1() {
        return (LiveData) this.customCleanConfigListLiveData.getValue();
    }

    public final String O1(Integer ruleId) {
        Object next;
        List<CustomCleanRuleInfo> value = N1().getValue();
        if (value == null) {
            return null;
        }
        Iterator<T> it = value.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (ruleId != null && ((CustomCleanRuleInfo) next).getId() == ruleId.intValue()) {
                break;
            }
        }
        CustomCleanRuleInfo customCleanRuleInfo = (CustomCleanRuleInfo) next;
        if (customCleanRuleInfo != null) {
            return customCleanRuleInfo.getRuleName();
        }
        return null;
    }

    public final LiveData<Boolean> P1() {
        return this.dismissDialogEvent;
    }

    public final LiveData<Integer> Q1() {
        return this.editResultLiveData;
    }

    public final LiveData<List<cu.e>> U1() {
        return this.mapShortcutLiveData;
    }

    public final LiveData<Integer> V1() {
        return this.removeScheduleLiveData;
    }

    /* JADX INFO: renamed from: W1, reason: from getter */
    public final TPRobotDeviceContext getRobotDeviceContext() {
        return this.robotDeviceContext;
    }

    public final int X1() {
        return Y1().getScheduleMaxCountLimit();
    }

    public final void Z1() {
        io.reactivex.disposables.b bVarL0 = Y1().G2(new GetScheduleRulesParams(0)).L0();
        kotlin.jvm.internal.j.g(bVarL0, "scheduleRepository.getSc…\n            .subscribe()");
        ku.a.a(bVarL0, getCompositeDisposable());
    }

    public final LiveData<List<ScheduleRule>> a2() {
        return this.schedulesLiveData;
    }

    public final boolean b2(CleanAttr cleanAttr) {
        Integer cleanMode = cleanAttr != null ? cleanAttr.getCleanMode() : null;
        if (cleanMode != null && cleanMode.intValue() == 0) {
            return true;
        }
        if (cleanMode != null && cleanMode.intValue() == 3) {
            Integer customRuleId = cleanAttr.getCustomRuleId();
            if (customRuleId != null && customRuleId.intValue() == 0) {
                return true;
            }
        } else if (cleanMode == null || cleanMode.intValue() != 5) {
            return true;
        }
        return false;
    }

    public final boolean c2() {
        RobotComponent value = A0().getValue();
        if (value != null) {
            return value.isSupportMapManagement();
        }
        return false;
    }

    public final void d2() {
        ze0.q<List<RobotMapInfo>> qVarT = ra0.b.t(this.robotDeviceContext.getDeviceIdMD5(), true);
        final yf0.l<List<RobotMapInfo>, pf0.j> lVar = new yf0.l<List<RobotMapInfo>, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel$loadMapShortcutList$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<RobotMapInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RobotMapInfo> list) {
                this.this$0.mapShortcutList.clear();
                String strA = ra0.b.A(this.this$0.getRobotDeviceContext().getDeviceIdMD5());
                for (RobotMapInfo info : list) {
                    boolean zC = kotlin.jvm.internal.j.c(String.valueOf(info.getMapId()), strA);
                    e.Companion companion = cu.e.INSTANCE;
                    Application application = this.this$0.getApplication();
                    kotlin.jvm.internal.j.g(application, "getApplication()");
                    kotlin.jvm.internal.j.g(info, "info");
                    this.this$0.mapShortcutList.add(companion.a(application, info, zC));
                }
                this.this$0.mapShortcutLiveData.postValue(this.this$0.mapShortcutList);
                this.this$0.S1();
            }
        };
        io.reactivex.disposables.b bVarM0 = qVarT.M0(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.m3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleViewModel.e2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarM0, "fun loadMapShortcutList(…ompositeDisposable)\n    }");
        ku.a.a(bVarM0, getCompositeDisposable());
    }

    public final void f2() {
        Z1();
    }

    public final void g2(String str) {
        ze0.a aVarR2 = Y1().R2(str);
        df0.a aVar = new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.o3
            @Override // df0.a
            public final void run() {
                RobotScheduleViewModel.h2(this.f48589a);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel$removeScheduleRule$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0._scheduleRemoveResult.setValue(com.tplink.iot.Utils.n0.d(th2) ? -1012 : -1);
            }
        };
        io.reactivex.disposables.b bVarE = aVarR2.E(aVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.p3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotScheduleViewModel.i2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarE, "fun removeScheduleRule(i…ompositeDisposable)\n    }");
        ku.a.a(bVarE, getCompositeDisposable());
    }
}
