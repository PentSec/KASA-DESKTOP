package com.tplink.iot.robot.setting.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessScanInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedList;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedStatus;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: RobotNetworkViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 g2\u00020\u0001:\u0001hB\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010d\u001a\u00020c¢\u0006\u0004\be\u0010fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\u0004R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R#\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0019R#\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00160\u001b8\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001fR$\u0010,\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0019\u00101\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001f\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u001b8\u0006¢\u0006\f\n\u0004\b3\u0010\u001d\u001a\u0004\b4\u0010\u001fR%\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000202\u0018\u0001060\u001b8\u0006¢\u0006\f\n\u0004\b7\u0010\u001d\u001a\u0004\b8\u0010\u001fR\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R#\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00158\u0006¢\u0006\f\n\u0004\b@\u0010\u0019\u001a\u0004\bA\u0010BR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n E*\u0004\u0018\u00010\u00060\u00060D8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010M\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR%\u0010Q\u001a\u0010\u0012\f\u0012\n E*\u0004\u0018\u00010\u00060\u00060D8\u0006¢\u0006\f\n\u0004\bO\u0010G\u001a\u0004\bP\u0010IR#\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b/\u0010\u0019\u001a\u0004\bR\u0010BR%\u0010V\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u0001060\u001b8\u0006¢\u0006\f\n\u0004\bT\u0010\u001d\u001a\u0004\bU\u0010\u001fR#\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010W0\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010X\u001a\u0004\bY\u0010\u001fR#\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\\\u001a\u0004\b]\u0010\u001fR!\u0010b\u001a\b\u0012\u0004\u0012\u00020_0\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b`\u0010\\\u001a\u0004\ba\u0010\u001f¨\u0006i"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotNetworkViewModel;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotGeneralSettingViewModel;", "", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "U1", "", "ssid", "h1", "E1", "B1", "t1", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", ResetParams.WIFI, "m1", "O1", "J1", "Landroid/app/Application;", "B", "Landroid/app/Application;", "myApplication", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "H", "Landroidx/lifecycle/MutableLiveData;", "_deleteEvent", "Landroidx/lifecycle/LiveData;", "I", "Landroidx/lifecycle/LiveData;", "o1", "()Landroidx/lifecycle/LiveData;", "deleteWirelessEvent", "L", "_goOnBoardingEvent", "M", "q1", "goOnBoardingEvent", "P", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", "getChooseWifi", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", "T1", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;)V", "chooseWifi", "Q", "Ljava/lang/String;", "p1", "()Ljava/lang/String;", Device.DEVICE_MODEL, "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessConnectedStatus;", ExifInterface.LONGITUDE_WEST, "I1", "wirelessLiveData", "", "X", "H1", "wirelessListLiveData", "Landroidx/databinding/ObservableList;", "Y", "Landroidx/databinding/ObservableList;", "z1", "()Landroidx/databinding/ObservableList;", "wifiList", "Z", "w1", "()Landroidx/lifecycle/MutableLiveData;", "scanApListEvent", "Landroidx/databinding/ObservableField;", "kotlin.jvm.PlatformType", "p0", "Landroidx/databinding/ObservableField;", "x1", "()Landroidx/databinding/ObservableField;", "Landroidx/databinding/ObservableBoolean;", "b1", "Landroidx/databinding/ObservableBoolean;", "isSavePwd", "()Landroidx/databinding/ObservableBoolean;", "i1", "r1", "password", "y1", "toolbarEvent", "v1", "A1", "wifiListLiveData", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Lbg0/d;", "n1", "alIoTDeviceLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "Lpf0/f;", "s1", "robotBaseDeviceInfo", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "M1", "getRobotStateLiveData", "robotStateLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "V1", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotNetworkViewModel extends RobotGeneralSettingViewModel {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Application myApplication;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> _deleteEvent;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final LiveData<p20.a<Boolean>> deleteWirelessEvent;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> _goOnBoardingEvent;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final LiveData<p20.a<Integer>> goOnBoardingEvent;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final pf0.f robotStateLiveData;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private WirelessScanInfoBean chooseWifi;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final String deviceModel;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<WirelessConnectedStatus> wirelessLiveData;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<List<WirelessConnectedStatus>> wirelessListLiveData;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final ObservableList<WirelessScanInfoBean> wifiList;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> scanApListEvent;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSavePwd;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> password;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> ssid;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> toolbarEvent;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<WirelessScanInfoBean>> wifiListLiveData;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotBaseDeviceInfo;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f48420b2 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(RobotNetworkViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private static final int f48421i2 = 20001;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final int f48422p2 = TDPDefine.TDP_SERVER_PORT;

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotNetworkViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotNetworkViewModel$a;", "", "", "TOOLBAR_CANCEL", "I", "b", "()I", "getTOOLBAR_CANCEL$annotations", "()V", "TOOLBAR_BACK", "a", "getTOOLBAR_BACK$annotations", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final int a() {
            return RobotNetworkViewModel.f48422p2;
        }

        public final int b() {
            return RobotNetworkViewModel.f48421i2;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotNetworkViewModel(Application myApplication, TPRobotDeviceContext iotDeviceContext) {
        super(myApplication, iotDeviceContext);
        kotlin.jvm.internal.j.h(myApplication, "myApplication");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.myApplication = myApplication;
        MutableLiveData<p20.a<Boolean>> mutableLiveData = new MutableLiveData<>();
        this._deleteEvent = mutableLiveData;
        this.deleteWirelessEvent = mutableLiveData;
        MutableLiveData<p20.a<Integer>> mutableLiveData2 = new MutableLiveData<>();
        this._goOnBoardingEvent = mutableLiveData2;
        this.goOnBoardingEvent = mutableLiveData2;
        this.deviceModel = iotDeviceContext.getIoTDevice().getDeviceModel();
        this.wirelessLiveData = W().A3();
        this.wirelessListLiveData = W().z3();
        this.wifiList = new ObservableArrayList();
        this.scanApListEvent = new MutableLiveData<>();
        this.ssid = new ObservableField<>("");
        this.isSavePwd = new ObservableBoolean(true);
        this.password = new ObservableField<>("");
        this.toolbarEvent = new MutableLiveData<>();
        this.wifiListLiveData = W().P2();
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(iotDeviceContext);
        this.robotBaseDeviceInfo = kotlin.b.b(new RobotNetworkViewModel$robotBaseDeviceInfo$2(this));
        this.robotStateLiveData = kotlin.b.b(new RobotNetworkViewModel$robotStateLiveData$2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D1(RobotNetworkViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G1(RobotNetworkViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L1(RobotNetworkViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q1(RobotNetworkViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j1(RobotNetworkViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<List<WirelessScanInfoBean>> A1() {
        return this.wifiListLiveData;
    }

    public final void B1() {
        ze0.q<WirelessConnectedList> qVarV3 = W().v3();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$getWirelessConnectedList$1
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
        io.reactivex.disposables.b bVarL0 = qVarV3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.l1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.C1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.m1
            @Override // df0.a
            public final void run() {
                RobotNetworkViewModel.D1(this.f48575a);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "fun getWirelessConnected…ompositeDisposable)\n    }");
        ku.a.a(bVarL0, getCompositeDisposable());
    }

    public final void E1() {
        ze0.q<WirelessConnectedStatus> qVarX3 = W().x3();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$getWirelessConnectedStatus$1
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
        io.reactivex.disposables.b bVarL0 = qVarX3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.n1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.F1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.o1
            @Override // df0.a
            public final void run() {
                RobotNetworkViewModel.G1(this.f48587a);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "fun getWirelessConnected…ompositeDisposable)\n    }");
        ku.a.a(bVarL0, getCompositeDisposable());
    }

    public final LiveData<List<WirelessConnectedStatus>> H1() {
        return this.wirelessListLiveData;
    }

    public final LiveData<WirelessConnectedStatus> I1() {
        return this.wirelessLiveData;
    }

    public final void J1() {
        ze0.q<Boolean> qVarH3 = W().H3();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$goOnBoarding$1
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
        ze0.q<Boolean> qVarA = qVarH3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.p1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.K1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.q1
            @Override // df0.a
            public final void run() {
                RobotNetworkViewModel.L1(this.f48596a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$goOnBoarding$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0._goOnBoardingEvent.setValue(new p20.a(0));
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.a1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.M1(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$goOnBoarding$4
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
                this.this$0._goOnBoardingEvent.setValue(new p20.a(Integer.valueOf(g80.u.a(th2))));
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.b1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.N1(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun goOnBoarding() {\n   …ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }

    public final void O1() {
        ze0.q<Boolean> qVarJ3 = W().J3();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$resetNetwork$1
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
        ze0.q<Boolean> qVarA = qVarJ3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.z0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.P1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.i1
            @Override // df0.a
            public final void run() {
                RobotNetworkViewModel.Q1(this.f48551a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$resetNetwork$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0._goOnBoardingEvent.setValue(new p20.a(0));
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.j1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.R1(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$resetNetwork$4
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
                this.this$0._goOnBoardingEvent.setValue(new p20.a(Integer.valueOf(g80.u.a(th2))));
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.k1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.S1(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun resetNetwork() {\n   …ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }

    public final void T1(WirelessScanInfoBean wirelessScanInfoBean) {
        this.chooseWifi = wirelessScanInfoBean;
    }

    public final void U1(int i11) {
        this.toolbarEvent.setValue(new p20.a<>(Integer.valueOf(i11)));
    }

    public final void h1(String ssid) {
        kotlin.jvm.internal.j.h(ssid, "ssid");
        ze0.q<Boolean> qVarN2 = W().N2(ssid);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$delWirelessConnectedItem$1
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
        ze0.q<Boolean> qVarA = qVarN2.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.e1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.i1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.f1
            @Override // df0.a
            public final void run() {
                RobotNetworkViewModel.j1(this.f48533a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$delWirelessConnectedItem$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0._deleteEvent.setValue(new p20.a(Boolean.TRUE));
                this.this$0.B1();
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.g1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.k1(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$delWirelessConnectedItem$4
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
                this.this$0._deleteEvent.setValue(new p20.a(Boolean.FALSE));
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.h1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.l1(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun delWirelessConnected…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }

    public final void m1(WirelessScanInfoBean wifi) {
        kotlin.jvm.internal.j.h(wifi, "wifi");
        this.ssid.set(!TextUtils.isEmpty(wifi.getSsid()) ? wifi.getSsid() : "");
        String strC = g80.m.c(wifi.getSsid());
        if (kotlin.jvm.internal.j.c(wifi.getKeyType(), "none") && !TextUtils.isEmpty(strC)) {
            g80.m.d(new WirelessInfoParams(this.ssid.get(), "", ""));
            strC = "";
        }
        if (TextUtils.isEmpty(strC)) {
            this.isSavePwd.set(false);
            this.password.set("");
        } else {
            this.isSavePwd.set(true);
            this.password.set(strC);
        }
    }

    public final LiveData<BaseALIoTDevice> n1() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, f48420b2[0]);
    }

    public final LiveData<p20.a<Boolean>> o1() {
        return this.deleteWirelessEvent;
    }

    /* JADX INFO: renamed from: p1, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final LiveData<p20.a<Integer>> q1() {
        return this.goOnBoardingEvent;
    }

    public final ObservableField<String> r1() {
        return this.password;
    }

    public final LiveData<RobotBaseDeviceInfo> s1() {
        return (LiveData) this.robotBaseDeviceInfo.getValue();
    }

    public final void t1() {
        ze0.q<List<WirelessScanInfoBean>> qVarB3 = W().B3(new WirelessScanInfoParams(0));
        final yf0.l<List<? extends WirelessScanInfoBean>, pf0.j> lVar = new yf0.l<List<? extends WirelessScanInfoBean>, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$getScanAPList$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends WirelessScanInfoBean> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends WirelessScanInfoBean> list) {
                this.this$0.z1().clear();
                if (list != null) {
                    this.this$0.z1().addAll(list);
                }
                this.this$0.w1().setValue(new p20.a<>(Boolean.TRUE));
            }
        };
        df0.g<? super List<WirelessScanInfoBean>> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.c1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.u1(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$getScanAPList$2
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
                this.this$0.w1().setValue(new p20.a<>(Boolean.FALSE));
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarB3.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.d1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotNetworkViewModel.v1(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun getScanAPList() {\n  …ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }

    public final MutableLiveData<p20.a<Boolean>> w1() {
        return this.scanApListEvent;
    }

    public final ObservableField<String> x1() {
        return this.ssid;
    }

    public final MutableLiveData<p20.a<Integer>> y1() {
        return this.toolbarEvent;
    }

    public final ObservableList<WirelessScanInfoBean> z1() {
        return this.wifiList;
    }
}
