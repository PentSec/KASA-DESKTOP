package com.tplink.iot.robot.customclean.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: RobotCustomCleanDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b8\u0018\u0000 w2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010(\u001a\u00020#¢\u0006\u0004\bu\u0010vJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0014J!\u0010\u000e\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0002J\u0014\u0010\u0018\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016J\u0016\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019J\u0010\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u001e\u001a\u00020\u0005R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0017\u0010(\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R#\u0010/\u001a\n **\u0004\u0018\u00010)0)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R!\u0010?\u001a\b\u0012\u0004\u0012\u00020;0:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010,\u001a\u0004\b=\u0010>R!\u0010D\u001a\b\u0012\u0004\u0012\u00020;0@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010,\u001a\u0004\bB\u0010CR!\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00070:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010,\u001a\u0004\bF\u0010>R!\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00070@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010,\u001a\u0004\bI\u0010CR#\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010,\u001a\u0004\bL\u0010CR)\u0010P\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010\u00020\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010,\u001a\u0004\bO\u0010>R!\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00020@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010,\u001a\u0004\bR\u0010CR#\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010,\u001a\u0004\bU\u0010>R#\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010,\u001a\u0004\bX\u0010CR)\u0010\\\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010;0;0@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010,\u001a\u0004\b[\u0010CR!\u0010_\u001a\b\u0012\u0004\u0012\u00020;0:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010,\u001a\u0004\b^\u0010>R!\u0010b\u001a\b\u0012\u0004\u0012\u00020;0@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b`\u0010,\u001a\u0004\ba\u0010CR!\u0010e\u001a\b\u0012\u0004\u0012\u00020;0:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010,\u001a\u0004\bd\u0010>R!\u0010h\u001a\b\u0012\u0004\u0012\u00020;0@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bf\u0010,\u001a\u0004\bg\u0010CR!\u0010k\u001a\b\u0012\u0004\u0012\u00020;0:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010,\u001a\u0004\bj\u0010>R!\u0010n\u001a\b\u0012\u0004\u0012\u00020;0@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bl\u0010,\u001a\u0004\bm\u0010CR!\u0010q\u001a\b\u0012\u0004\u0012\u00020;0:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010,\u001a\u0004\bp\u0010>R!\u0010t\u001a\b\u0012\u0004\u0012\u00020;0@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\br\u0010,\u001a\u0004\bs\u0010C¨\u0006x"}, d2 = {"Lcom/tplink/iot/robot/customclean/viewmodel/RobotCustomCleanDetailViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "mapId", "ruleId", "Lpf0/j;", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleData;", "ruleData", "Lze0/a;", "O", "K", "onCleared", "customCleanRuleId", "r0", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "roomId", "v0", "J", "showType", "w0", "", "newCleanRoomIdList", "y0", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "x0", AppMeasurementSdk.ConditionalUserProperty.NAME, ExifInterface.LATITUDE_SOUTH, "s0", "Landroid/app/Application;", "a", "Landroid/app/Application;", "mApplication", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "b", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "b0", "()Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "deviceContext", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCustomCleanRepository;", "kotlin.jvm.PlatformType", "c", "Lpf0/f;", "h0", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCustomCleanRepository;", "mRobotCustomCleanRepository", "Lio/reactivex/disposables/a;", "d", "d0", "()Lio/reactivex/disposables/a;", "mCompositeDisposable", "e", "Ljava/lang/Integer;", "mCurEditRuleId", "f", "mCurMapId", "Landroidx/lifecycle/MutableLiveData;", "", "g", "e0", "()Landroidx/lifecycle/MutableLiveData;", "mCreateNewCustomCleanLiveData", "Landroidx/lifecycle/LiveData;", "i", "getCreateNewCustomCleanLiveData", "()Landroidx/lifecycle/LiveData;", "createNewCustomCleanLiveData", "k", "f0", "mCurCustomCleanRuleDataLiveData", "o", "U", "curCustomCleanRuleDataLiveData", "p", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "curCustomCleanRuleNameLiveData", "q", "c0", "mCleanConfigShowTypeLiveData", "r", ExifInterface.GPS_DIRECTION_TRUE, "cleanConfigShowTypeLiveData", "s", "j0", "mSelectedRoomIdLiveData", "v", "o0", "selectedRoomIdLiveData", "w", "m0", "saveBtnEnableLiveData", "x", "i0", "mSaveDoneLiveData", "y", "n0", "saveDoneLiveData", "z", "g0", "mDeleteCustomCleanRuleDoneLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "a0", "deleteCustomCleanRuleDoneLiveData", "B", "l0", "mShowLoadingLiveData", "H", "q0", "showLoadingLiveData", "I", "k0", "mShowErrorLiveData", "L", "p0", "showErrorLiveData", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "M", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCustomCleanDetailViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final pf0.f deleteCustomCleanRuleDoneLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final pf0.f mShowLoadingLiveData;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final pf0.f showLoadingLiveData;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final pf0.f mShowErrorLiveData;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final pf0.f showErrorLiveData;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application mApplication;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext deviceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRobotCustomCleanRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCompositeDisposable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Integer mCurEditRuleId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Integer mCurMapId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCreateNewCustomCleanLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f createNewCustomCleanLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCurCustomCleanRuleDataLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f curCustomCleanRuleDataLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f curCustomCleanRuleNameLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCleanConfigShowTypeLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f cleanConfigShowTypeLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSelectedRoomIdLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f selectedRoomIdLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f saveBtnEnableLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSaveDoneLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f saveDoneLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mDeleteCustomCleanRuleDoneLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotCustomCleanDetailViewModel(Application mApplication, TPRobotDeviceContext deviceContext) {
        super(mApplication);
        kotlin.jvm.internal.j.h(mApplication, "mApplication");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.mApplication = mApplication;
        this.deviceContext = deviceContext;
        this.mRobotCustomCleanRepository = kotlin.b.b(new yf0.a<RobotCustomCleanRepository>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$mRobotCustomCleanRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotCustomCleanRepository invoke() {
                return (RobotCustomCleanRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.getDeviceContext(), RobotCustomCleanRepository.class);
            }
        });
        this.mCompositeDisposable = kotlin.b.b(new yf0.a<io.reactivex.disposables.a>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$mCompositeDisposable$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final io.reactivex.disposables.a invoke() {
                return new io.reactivex.disposables.a();
            }
        });
        this.mCreateNewCustomCleanLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$mCreateNewCustomCleanLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.createNewCustomCleanLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$createNewCustomCleanLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.e0();
            }
        });
        this.mCurCustomCleanRuleDataLiveData = kotlin.b.b(new yf0.a<MutableLiveData<CustomCleanRuleData>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$mCurCustomCleanRuleDataLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<CustomCleanRuleData> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.curCustomCleanRuleDataLiveData = kotlin.b.b(new yf0.a<MutableLiveData<CustomCleanRuleData>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$curCustomCleanRuleDataLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<CustomCleanRuleData> invoke() {
                return this.this$0.f0();
            }
        });
        this.curCustomCleanRuleNameLiveData = kotlin.b.b(new RobotCustomCleanDetailViewModel$curCustomCleanRuleNameLiveData$2(this));
        this.mCleanConfigShowTypeLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Integer>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$mCleanConfigShowTypeLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Integer> invoke() {
                return new MutableLiveData<>(0);
            }
        });
        this.cleanConfigShowTypeLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Integer>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$cleanConfigShowTypeLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Integer> invoke() {
                return this.this$0.c0();
            }
        });
        this.mSelectedRoomIdLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$mSelectedRoomIdLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.selectedRoomIdLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$selectedRoomIdLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return this.this$0.j0();
            }
        });
        this.saveBtnEnableLiveData = kotlin.b.b(new RobotCustomCleanDetailViewModel$saveBtnEnableLiveData$2(this));
        this.mSaveDoneLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$mSaveDoneLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.saveDoneLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$saveDoneLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.i0();
            }
        });
        this.mDeleteCustomCleanRuleDoneLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$mDeleteCustomCleanRuleDoneLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.deleteCustomCleanRuleDoneLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$deleteCustomCleanRuleDoneLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.g0();
            }
        });
        this.mShowLoadingLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$mShowLoadingLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.showLoadingLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$showLoadingLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.l0();
            }
        });
        this.mShowErrorLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$mShowErrorLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.showErrorLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$showErrorLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.k0();
            }
        });
    }

    private final void K(int i11, int i12) {
        ze0.a aVarM2 = h0().m2(i11, i12);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$deleteCustomCleanRule$2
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
                this.this$0.l0().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarL = aVarM2.o(new df0.g() { // from class: com.tplink.iot.robot.customclean.viewmodel.g
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCustomCleanDetailViewModel.L(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.robot.customclean.viewmodel.h
            @Override // df0.a
            public final void run() {
                RobotCustomCleanDetailViewModel.M(this.f46932a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$deleteCustomCleanRule$4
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
                this.this$0.k0().postValue(Boolean.TRUE);
            }
        };
        io.reactivex.disposables.b bVarC = aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.customclean.viewmodel.i
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCustomCleanDetailViewModel.N(lVar2, obj);
            }
        }).C();
        kotlin.jvm.internal.j.g(bVarC, "private fun deleteCustom…ompositeDisposable)\n    }");
        ku.a.a(bVarC, d0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(RobotCustomCleanDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.l0().postValue(Boolean.FALSE);
        this$0.g0().postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ze0.a O(final CustomCleanRuleData ruleData) {
        ze0.a aVarJ2 = h0().j2(ruleData, false);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$editCustomCleanRule$1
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
                this.this$0.l0().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarL = aVarJ2.o(new df0.g() { // from class: com.tplink.iot.robot.customclean.viewmodel.j
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCustomCleanDetailViewModel.P(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.robot.customclean.viewmodel.k
            @Override // df0.a
            public final void run() {
                RobotCustomCleanDetailViewModel.Q(this.f46935a, ruleData);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$editCustomCleanRule$3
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
                this.this$0.k0().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarM = aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.customclean.viewmodel.b
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCustomCleanDetailViewModel.R(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "private fun editCustomCl…true)\n            }\n    }");
        return aVarM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(RobotCustomCleanDetailViewModel this$0, CustomCleanRuleData ruleData) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(ruleData, "$ruleData");
        this$0.f0().postValue(ruleData);
        this$0.l0().postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void W(final int i11, final int i12) {
        q<CustomCleanRuleData> qVarQ2 = h0().q2(i11, i12);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$getCustomCleanRuleData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                pf0.j jVar;
                CustomCleanRuleData customCleanRuleDataT2 = this.this$0.h0().t2(i11, i12);
                if (customCleanRuleDataT2 != null) {
                    this.this$0.f0().postValue(customCleanRuleDataT2);
                    jVar = pf0.j.f86523a;
                } else {
                    jVar = null;
                }
                if (jVar == null) {
                    this.this$0.l0().postValue(Boolean.TRUE);
                }
            }
        };
        q<CustomCleanRuleData> qVarH = qVarQ2.H(new df0.g() { // from class: com.tplink.iot.robot.customclean.viewmodel.a
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCustomCleanDetailViewModel.X(lVar, obj);
            }
        });
        final yf0.l<CustomCleanRuleData, pf0.j> lVar2 = new yf0.l<CustomCleanRuleData, pf0.j>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$getCustomCleanRuleData$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CustomCleanRuleData customCleanRuleData) {
                invoke2(customCleanRuleData);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CustomCleanRuleData customCleanRuleData) {
                this.this$0.l0().postValue(Boolean.FALSE);
                this.this$0.f0().postValue(customCleanRuleData);
            }
        };
        q<CustomCleanRuleData> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.robot.customclean.viewmodel.c
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCustomCleanDetailViewModel.Y(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$getCustomCleanRuleData$3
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
                this.this$0.k0().postValue(Boolean.TRUE);
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.customclean.viewmodel.d
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCustomCleanDetailViewModel.Z(lVar3, obj);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "private fun getCustomCle…ompositeDisposable)\n    }");
        ku.a.a(bVarL0, d0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Integer> c0() {
        return (MutableLiveData) this.mCleanConfigShowTypeLiveData.getValue();
    }

    private final io.reactivex.disposables.a d0() {
        return (io.reactivex.disposables.a) this.mCompositeDisposable.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> e0() {
        return (MutableLiveData) this.mCreateNewCustomCleanLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<CustomCleanRuleData> f0() {
        return (MutableLiveData) this.mCurCustomCleanRuleDataLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> g0() {
        return (MutableLiveData) this.mDeleteCustomCleanRuleDoneLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotCustomCleanRepository h0() {
        return (RobotCustomCleanRepository) this.mRobotCustomCleanRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> i0() {
        return (MutableLiveData) this.mSaveDoneLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<String> j0() {
        return (MutableLiveData) this.mSelectedRoomIdLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> k0() {
        return (MutableLiveData) this.mShowErrorLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> l0() {
        return (MutableLiveData) this.mShowLoadingLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(RobotCustomCleanDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.i0().postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void J() {
        Integer num = this.mCurMapId;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = this.mCurEditRuleId;
            if (num2 != null) {
                K(iIntValue, num2.intValue());
            }
        }
    }

    public final void S(String str) {
        if (TextUtils.isEmpty(str)) {
            i0().postValue(Boolean.FALSE);
            return;
        }
        CustomCleanRuleData value = U().getValue();
        if (value != null) {
            value.setRuleName(str);
            f0().postValue(value);
        }
    }

    public final LiveData<Integer> T() {
        return (LiveData) this.cleanConfigShowTypeLiveData.getValue();
    }

    public final LiveData<CustomCleanRuleData> U() {
        return (LiveData) this.curCustomCleanRuleDataLiveData.getValue();
    }

    public final LiveData<String> V() {
        return (LiveData) this.curCustomCleanRuleNameLiveData.getValue();
    }

    public final LiveData<Boolean> a0() {
        return (LiveData) this.deleteCustomCleanRuleDoneLiveData.getValue();
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final TPRobotDeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    public final LiveData<Boolean> m0() {
        return (LiveData) this.saveBtnEnableLiveData.getValue();
    }

    public final LiveData<Boolean> n0() {
        return (LiveData) this.saveDoneLiveData.getValue();
    }

    public final LiveData<String> o0() {
        return (LiveData) this.selectedRoomIdLiveData.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        d0().dispose();
    }

    public final LiveData<Boolean> p0() {
        return (LiveData) this.showErrorLiveData.getValue();
    }

    public final LiveData<Boolean> q0() {
        return (LiveData) this.showLoadingLiveData.getValue();
    }

    public final void r0(Integer mapId, Integer customCleanRuleId) {
        this.mCurMapId = mapId;
        this.mCurEditRuleId = customCleanRuleId;
        if (mapId == null || customCleanRuleId == null) {
            return;
        }
        W(mapId.intValue(), customCleanRuleId.intValue());
    }

    public final void s0() {
        CustomCleanRuleData value = U().getValue();
        if (value != null) {
            ze0.a aVarL = O(value).l(new df0.a() { // from class: com.tplink.iot.robot.customclean.viewmodel.e
                @Override // df0.a
                public final void run() {
                    RobotCustomCleanDetailViewModel.t0(this.f46929a);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel$saveCustomCleanRuleData$1$2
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
                    this.this$0.i0().postValue(Boolean.FALSE);
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.customclean.viewmodel.f
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotCustomCleanDetailViewModel.u0(lVar, obj);
                }
            }).C();
        }
    }

    public final void v0(String str) {
        j0().postValue(str);
    }

    public final void w0(int i11) {
        c0().postValue(Integer.valueOf(i11));
    }

    public final void x0(String roomId, RobotCleanConfig cleanConfig) {
        List<RobotCleanItemParams> cleanItemList;
        Object obj;
        kotlin.jvm.internal.j.h(roomId, "roomId");
        kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
        CustomCleanRuleData value = U().getValue();
        if (value == null || (cleanItemList = value.getCleanItemList()) == null) {
            return;
        }
        Iterator<T> it = cleanItemList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Integer id2 = ((RobotCleanItemParams) next).getId();
            if (kotlin.jvm.internal.j.c(id2 != null ? id2.toString() : null, roomId)) {
                obj = next;
                break;
            }
        }
        RobotCleanItemParams robotCleanItemParams = (RobotCleanItemParams) obj;
        if (robotCleanItemParams != null) {
            robotCleanItemParams.setCleanTimes(cleanConfig.getCleanTimes());
            robotCleanItemParams.setSweepLevel(cleanConfig.getSweepLevel());
            robotCleanItemParams.setMopLevel(cleanConfig.getMopLevel());
            pf0.j jVar = pf0.j.f86523a;
            f0().postValue(value);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y0(java.util.List<java.lang.String> r15) {
        /*
            r14 = this;
            java.lang.String r0 = "newCleanRoomIdList"
            kotlin.jvm.internal.j.h(r15, r0)
            androidx.lifecycle.LiveData r0 = r14.U()
            java.lang.Object r0 = r0.getValue()
            com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData r0 = (com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData) r0
            if (r0 == 0) goto La2
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r15 = r15.iterator()
        L1c:
            boolean r2 = r15.hasNext()
            if (r2 == 0) goto L32
            java.lang.Object r2 = r15.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Integer r2 = kotlin.text.l.k(r2)
            if (r2 == 0) goto L1c
            r1.add(r2)
            goto L1c
        L32:
            java.util.ArrayList r15 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.p.s(r1, r2)
            r15.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L41:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L98
            java.lang.Object r2 = r1.next()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.util.List r3 = r0.getCleanItemList()
            if (r3 == 0) goto L82
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L5d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L7d
            java.lang.Object r4 = r3.next()
            r5 = r4
            com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams r5 = (com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams) r5
            java.lang.Integer r5 = r5.getId()
            if (r5 != 0) goto L71
            goto L79
        L71:
            int r5 = r5.intValue()
            if (r5 != r2) goto L79
            r5 = 1
            goto L7a
        L79:
            r5 = 0
        L7a:
            if (r5 == 0) goto L5d
            goto L7e
        L7d:
            r4 = 0
        L7e:
            com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams r4 = (com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams) r4
            if (r4 != 0) goto L94
        L82:
            com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams r4 = new com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 62
            r13 = 0
            r5 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
        L94:
            r15.add(r4)
            goto L41
        L98:
            r0.setCleanItemList(r15)
            androidx.lifecycle.MutableLiveData r15 = r14.f0()
            r15.postValue(r0)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel.y0(java.util.List):void");
    }
}
