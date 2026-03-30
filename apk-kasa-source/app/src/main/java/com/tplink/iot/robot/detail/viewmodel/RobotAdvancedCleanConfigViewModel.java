package com.tplink.iot.robot.detail.viewmodel;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import sa0.RobotCleanRoomInfo;

/* JADX INFO: compiled from: RobotAdvancedCleanConfigViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000 S2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u001a\u0012\u0006\u0010#\u001a\u00020\u001e¢\u0006\u0004\bQ\u0010RJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002J(\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\t0\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002J\u0012\u0010\u0015\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0007J\u0006\u0010\u0016\u001a\u00020\u0012J\u0014\u0010\u0019\u001a\u00020\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\tR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R#\u0010*\u001a\n %*\u0004\u0018\u00010$0$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R!\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010.R!\u00104\u001a\b\u0012\u0004\u0012\u00020\u0002008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u00103R#\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010'\u001a\u0004\b6\u0010.R#\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010'\u001a\u0004\b9\u00103R!\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010'\u001a\u0004\b<\u0010.R!\u0010@\u001a\b\u0012\u0004\u0012\u00020\u0006008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010'\u001a\u0004\b?\u00103R!\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000f008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010'\u001a\u0004\bB\u00103R!\u0010G\u001a\b\u0012\u0004\u0012\u00020D0+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010'\u001a\u0004\bF\u0010.R!\u0010J\u001a\b\u0012\u0004\u0012\u00020D008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010'\u001a\u0004\bI\u00103R!\u0010M\u001a\b\u0012\u0004\u0012\u00020D0+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010'\u001a\u0004\bL\u0010.R!\u0010P\u001a\b\u0012\u0004\u0012\u00020D008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010'\u001a\u0004\bO\u00103¨\u0006T"}, d2 = {"Lcom/tplink/iot/robot/detail/viewmodel/RobotAdvancedCleanConfigViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "mapId", "Lze0/a;", "L", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleData;", "ruleData", "J", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "cleanRoomList", "Lze0/q;", "G", "Lkotlin/Pair;", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "showType", "Lpf0/j;", "k0", "mAdvancedCleanSelectedRoomId", "j0", "b0", "Lsa0/a;", "cleanRooms", "d0", "Landroid/app/Application;", "a", "Landroid/app/Application;", "mApplication", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "b", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "O", "()Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "deviceContext", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCustomCleanRepository;", "kotlin.jvm.PlatformType", "c", "Lpf0/f;", "R", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCustomCleanRepository;", "mRobotCustomCleanRepository", "Landroidx/lifecycle/MutableLiveData;", "d", "U", "()Landroidx/lifecycle/MutableLiveData;", "mShowTypeLiveData", "Landroidx/lifecycle/LiveData;", "e", "Z", "()Landroidx/lifecycle/LiveData;", "showTypeLiveData", "f", "Q", "mAdvancedCleanSelectedRoomIdLiveData", "g", "X", "selectedRoomIdLiveData", "i", "P", "mAdvancedCleanRuleLiveData", "k", "N", "advancedCleanRuleLiveData", "o", "a0", "usingMapIdLiveData", "", "p", ExifInterface.LATITUDE_SOUTH, "mSaveDoneLiveData", "q", ExifInterface.LONGITUDE_WEST, "saveDoneLiveData", "r", ExifInterface.GPS_DIRECTION_TRUE, "mShowLoadingLiveData", "s", "Y", "showLoadingLiveData", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "v", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAdvancedCleanConfigViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application mApplication;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext deviceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRobotCustomCleanRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mShowTypeLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showTypeLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mAdvancedCleanSelectedRoomIdLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f selectedRoomIdLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mAdvancedCleanRuleLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f advancedCleanRuleLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f usingMapIdLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSaveDoneLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f saveDoneLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mShowLoadingLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showLoadingLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotAdvancedCleanConfigViewModel(Application mApplication, TPRobotDeviceContext deviceContext) {
        super(mApplication);
        kotlin.jvm.internal.j.h(mApplication, "mApplication");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.mApplication = mApplication;
        this.deviceContext = deviceContext;
        this.mRobotCustomCleanRepository = kotlin.b.b(new yf0.a<RobotCustomCleanRepository>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$mRobotCustomCleanRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotCustomCleanRepository invoke() {
                return (RobotCustomCleanRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.getDeviceContext(), RobotCustomCleanRepository.class);
            }
        });
        this.mShowTypeLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Integer>>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$mShowTypeLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Integer> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.showTypeLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Integer>>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$showTypeLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Integer> invoke() {
                return this.this$0.U();
            }
        });
        this.mAdvancedCleanSelectedRoomIdLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$mAdvancedCleanSelectedRoomIdLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.selectedRoomIdLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$selectedRoomIdLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return this.this$0.Q();
            }
        });
        this.mAdvancedCleanRuleLiveData = kotlin.b.b(new yf0.a<MutableLiveData<CustomCleanRuleData>>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$mAdvancedCleanRuleLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<CustomCleanRuleData> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.advancedCleanRuleLiveData = kotlin.b.b(new yf0.a<MutableLiveData<CustomCleanRuleData>>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$advancedCleanRuleLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<CustomCleanRuleData> invoke() {
                return this.this$0.P();
            }
        });
        this.usingMapIdLiveData = kotlin.b.b(new yf0.a<LiveData<String>>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$usingMapIdLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LiveData<String> invoke() {
                return ra0.b.B(this.this$0.getDeviceContext().getDeviceIdMD5());
            }
        });
        this.mSaveDoneLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$mSaveDoneLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.saveDoneLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$saveDoneLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.S();
            }
        });
        this.mShowLoadingLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$mShowLoadingLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.showLoadingLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$showLoadingLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.T();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<CustomCleanRuleData> G(final int mapId, final List<RobotCleanItemParams> cleanRoomList) {
        ze0.q<List<Pair<String, String>>> qVarV = V(mapId);
        final yf0.l<List<? extends Pair<? extends String, ? extends String>>, CustomCleanRuleData> lVar = new yf0.l<List<? extends Pair<? extends String, ? extends String>>, CustomCleanRuleData>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$buildAdvancedCleanRule$1

            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            public static final class a<T> implements Comparator {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ List f47135a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ List f47136b;

                public a(List list, List list2) {
                    this.f47135a = list;
                    this.f47136b = list2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t11, T t12) {
                    Integer numValueOf;
                    Pair pair = (Pair) t11;
                    List list = this.f47135a;
                    int i11 = -1;
                    int i12 = 0;
                    Integer numValueOf2 = null;
                    if (list != null) {
                        Iterator it = list.iterator();
                        int i13 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i13 = -1;
                                break;
                            }
                            RobotCleanItemParams robotCleanItemParams = (RobotCleanItemParams) it.next();
                            Object first = pair.getFirst();
                            Integer id2 = robotCleanItemParams.getId();
                            if (kotlin.jvm.internal.j.c(first, id2 != null ? id2.toString() : null)) {
                                break;
                            }
                            i13++;
                        }
                        numValueOf = Integer.valueOf(i13);
                    } else {
                        numValueOf = null;
                    }
                    Integer numValueOf3 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : this.f47136b.size());
                    Pair pair2 = (Pair) t12;
                    List list2 = this.f47135a;
                    if (list2 != null) {
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            RobotCleanItemParams robotCleanItemParams2 = (RobotCleanItemParams) it2.next();
                            Object first2 = pair2.getFirst();
                            Integer id3 = robotCleanItemParams2.getId();
                            if (kotlin.jvm.internal.j.c(first2, id3 != null ? id3.toString() : null)) {
                                i11 = i12;
                                break;
                            }
                            i12++;
                        }
                        numValueOf2 = Integer.valueOf(i11);
                    }
                    return rf0.b.a(numValueOf3, Integer.valueOf(numValueOf2 != null ? numValueOf2.intValue() : this.f47136b.size()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ CustomCleanRuleData invoke(List<? extends Pair<? extends String, ? extends String>> list) {
                return invoke2((List<Pair<String, String>>) list);
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData invoke2(java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r23) {
                /*
                    r22 = this;
                    r0 = r22
                    r1 = r23
                    java.lang.String r2 = "roomList"
                    kotlin.jvm.internal.j.h(r1, r2)
                    r2 = r1
                    java.util.Collection r2 = (java.util.Collection) r2
                    java.util.List r2 = kotlin.collections.p.q0(r2)
                    java.util.List<com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams> r3 = r1
                    int r4 = r2.size()
                    r5 = 1
                    if (r4 <= r5) goto L21
                    com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$buildAdvancedCleanRule$1$a r4 = new com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$buildAdvancedCleanRule$1$a
                    r4.<init>(r3, r1)
                    kotlin.collections.p.w(r2, r4)
                L21:
                    java.lang.Iterable r2 = (java.lang.Iterable) r2
                    java.util.List<com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams> r1 = r1
                    java.util.ArrayList r12 = new java.util.ArrayList
                    r12.<init>()
                    java.util.Iterator r2 = r2.iterator()
                L2e:
                    boolean r3 = r2.hasNext()
                    r4 = 0
                    if (r3 == 0) goto L97
                    java.lang.Object r3 = r2.next()
                    kotlin.Pair r3 = (kotlin.Pair) r3
                    java.lang.Object r3 = r3.getFirst()
                    java.lang.String r3 = (java.lang.String) r3
                    java.lang.Integer r3 = kotlin.text.l.k(r3)
                    r6 = 0
                    if (r3 == 0) goto L91
                    int r3 = r3.intValue()
                    if (r1 == 0) goto L79
                    r7 = r1
                    java.lang.Iterable r7 = (java.lang.Iterable) r7
                    java.util.Iterator r7 = r7.iterator()
                L55:
                    boolean r8 = r7.hasNext()
                    if (r8 == 0) goto L75
                    java.lang.Object r8 = r7.next()
                    r9 = r8
                    com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams r9 = (com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams) r9
                    java.lang.Integer r9 = r9.getId()
                    if (r9 != 0) goto L69
                    goto L71
                L69:
                    int r9 = r9.intValue()
                    if (r9 != r3) goto L71
                    r9 = r5
                    goto L72
                L71:
                    r9 = r4
                L72:
                    if (r9 == 0) goto L55
                    r6 = r8
                L75:
                    com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams r6 = (com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams) r6
                    if (r6 != 0) goto L91
                L79:
                    com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams r4 = new com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams
                    java.lang.Integer r14 = java.lang.Integer.valueOf(r3)
                    r15 = 0
                    r16 = 0
                    r17 = 0
                    r18 = 0
                    r19 = 0
                    r20 = 62
                    r21 = 0
                    r13 = r4
                    r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21)
                    r6 = r4
                L91:
                    if (r6 == 0) goto L2e
                    r12.add(r6)
                    goto L2e
                L97:
                    int r1 = r2
                    com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel r2 = r3
                    com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData r3 = new com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData
                    java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
                    java.lang.String r8 = ""
                    r9 = 0
                    java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
                    r11 = 0
                    r13 = 20
                    r14 = 0
                    r6 = r3
                    r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
                    androidx.lifecycle.MutableLiveData r1 = com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel.B(r2)
                    r1.postValue(r3)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$buildAdvancedCleanRule$1.invoke2(java.util.List):com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData");
            }
        };
        ze0.q qVarI0 = qVarV.i0(new df0.l() { // from class: com.tplink.iot.robot.detail.viewmodel.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotAdvancedCleanConfigViewModel.I(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "private fun buildAdvance…    }\n            }\n    }");
        return qVarI0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ ze0.q H(RobotAdvancedCleanConfigViewModel robotAdvancedCleanConfigViewModel, int i11, List list, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            list = null;
        }
        return robotAdvancedCleanConfigViewModel.G(i11, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomCleanRuleData I(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (CustomCleanRuleData) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.a J(CustomCleanRuleData ruleData) {
        ze0.a aVarJ2 = R().j2(ruleData, false);
        final RobotAdvancedCleanConfigViewModel$editCustomCleanRule$1 robotAdvancedCleanConfigViewModel$editCustomCleanRule$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$editCustomCleanRule$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotAdvancedCleanConfigViewModel", th2, "editCustomCleanRule()", new Object[0]);
            }
        };
        ze0.a aVarM = aVarJ2.m(new df0.g() { // from class: com.tplink.iot.robot.detail.viewmodel.g
            @Override // df0.g
            public final void accept(Object obj) {
                RobotAdvancedCleanConfigViewModel.K(robotAdvancedCleanConfigViewModel$editCustomCleanRule$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "mRobotCustomCleanReposit…eanRule()\")\n            }");
        return aVarM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.a L(final int mapId) {
        ze0.q<CustomCleanRuleData> qVarQ2 = R().q2(mapId, 0);
        final yf0.l<CustomCleanRuleData, ze0.e> lVar = new yf0.l<CustomCleanRuleData, ze0.e>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$getAdvancedCleanRuleData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(CustomCleanRuleData ruleData) {
                kotlin.jvm.internal.j.h(ruleData, "ruleData");
                return this.this$0.G(mapId, ruleData.getCleanItemList()).b0();
            }
        };
        ze0.a aVarT = qVarQ2.T(new df0.l() { // from class: com.tplink.iot.robot.detail.viewmodel.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotAdvancedCleanConfigViewModel.M(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarT, "private fun getAdvancedC…nts()\n            }\n    }");
        return aVarT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e M(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<CustomCleanRuleData> P() {
        return (MutableLiveData) this.mAdvancedCleanRuleLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<String> Q() {
        return (MutableLiveData) this.mAdvancedCleanSelectedRoomIdLiveData.getValue();
    }

    private final RobotCustomCleanRepository R() {
        return (RobotCustomCleanRepository) this.mRobotCustomCleanRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> S() {
        return (MutableLiveData) this.mSaveDoneLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> T() {
        return (MutableLiveData) this.mShowLoadingLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Integer> U() {
        return (MutableLiveData) this.mShowTypeLiveData.getValue();
    }

    private final ze0.q<List<Pair<String, String>>> V(int mapId) {
        ze0.q<List<Pair<String, String>>> qVarR = ra0.b.r(this.deviceContext.getDeviceIdMD5(), this.mApplication, String.valueOf(mapId));
        kotlin.jvm.internal.j.g(qVarR, "getMapAllRoomInfoList(\n …apId.toString()\n        )");
        return qVarR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e c0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(RobotAdvancedCleanConfigViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.S().postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(RobotAdvancedCleanConfigViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.T().postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e i0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    public final LiveData<CustomCleanRuleData> N() {
        return (LiveData) this.advancedCleanRuleLiveData.getValue();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final TPRobotDeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    public final LiveData<Boolean> W() {
        return (LiveData) this.saveDoneLiveData.getValue();
    }

    public final LiveData<String> X() {
        return (LiveData) this.selectedRoomIdLiveData.getValue();
    }

    public final LiveData<Boolean> Y() {
        return (LiveData) this.showLoadingLiveData.getValue();
    }

    public final LiveData<Integer> Z() {
        return (LiveData) this.showTypeLiveData.getValue();
    }

    public final LiveData<String> a0() {
        Object value = this.usingMapIdLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-usingMapIdLiveData>(...)");
        return (LiveData) value;
    }

    public final void b0() {
        Integer numK;
        String value = a0().getValue();
        if (value == null || (numK = kotlin.text.s.k(value)) == null) {
            return;
        }
        final int iIntValue = numK.intValue();
        CustomCleanRuleData value2 = N().getValue();
        if (value2 == null) {
            value2 = R().t2(iIntValue, 0);
        }
        if (value2 == null || G(iIntValue, value2.getCleanItemList()).L0() == null) {
            ze0.q qVarH = H(this, iIntValue, null, 2, null);
            final yf0.l<CustomCleanRuleData, ze0.e> lVar = new yf0.l<CustomCleanRuleData, ze0.e>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$refreshAdvancedCleanRule$1$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final ze0.e invoke(CustomCleanRuleData it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    return this.$this_run.L(iIntValue);
                }
            };
            qVarH.T(new df0.l() { // from class: com.tplink.iot.robot.detail.viewmodel.f
                @Override // df0.l
                public final Object apply(Object obj) {
                    return RobotAdvancedCleanConfigViewModel.c0(lVar, obj);
                }
            }).C();
        }
    }

    public final void d0(List<RobotCleanRoomInfo> cleanRooms) {
        Integer numK;
        kotlin.jvm.internal.j.h(cleanRooms, "cleanRooms");
        String value = a0().getValue();
        if (value == null || (numK = kotlin.text.s.k(value)) == null) {
            return;
        }
        int iIntValue = numK.intValue();
        ArrayList arrayList = new ArrayList();
        for (RobotCleanRoomInfo robotCleanRoomInfo : cleanRooms) {
            RobotCleanConfig roomCleanConfig = robotCleanRoomInfo.getRoomCleanConfig();
            Integer numK2 = kotlin.text.s.k(robotCleanRoomInfo.getRoomId());
            RobotCleanItemParams robotCleanItemParams = numK2 != null ? new RobotCleanItemParams(Integer.valueOf(numK2.intValue()), null, null, roomCleanConfig.getCleanTimes(), roomCleanConfig.getSweepLevel(), roomCleanConfig.getMopLevel(), 6, null) : null;
            if (robotCleanItemParams != null) {
                arrayList.add(robotCleanItemParams);
            }
        }
        ze0.q<CustomCleanRuleData> qVarG = G(iIntValue, arrayList);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$saveAdvancedCleanRule$1$3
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
                this.this$0.T().postValue(Boolean.TRUE);
            }
        };
        ze0.q<CustomCleanRuleData> qVarH = qVarG.H(new df0.g() { // from class: com.tplink.iot.robot.detail.viewmodel.a
            @Override // df0.g
            public final void accept(Object obj) {
                RobotAdvancedCleanConfigViewModel.h0(lVar, obj);
            }
        });
        final yf0.l<CustomCleanRuleData, ze0.e> lVar2 = new yf0.l<CustomCleanRuleData, ze0.e>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$saveAdvancedCleanRule$1$4
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(CustomCleanRuleData it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.J(it);
            }
        };
        ze0.a aVarL = qVarH.T(new df0.l() { // from class: com.tplink.iot.robot.detail.viewmodel.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotAdvancedCleanConfigViewModel.i0(lVar2, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.robot.detail.viewmodel.c
            @Override // df0.a
            public final void run() {
                RobotAdvancedCleanConfigViewModel.e0(this.f47258a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel$saveAdvancedCleanRule$1$6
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
                qb0.a.g("RobotAdvancedCleanConfigViewModel", th2, "saveAdvancedCleanRule failed", new Object[0]);
                this.this$0.S().postValue(Boolean.FALSE);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.detail.viewmodel.d
            @Override // df0.g
            public final void accept(Object obj) {
                RobotAdvancedCleanConfigViewModel.f0(lVar3, obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.robot.detail.viewmodel.e
            @Override // df0.a
            public final void run() {
                RobotAdvancedCleanConfigViewModel.g0(this.f47273a);
            }
        }).C();
    }

    @MainThread
    public final void j0(String str) {
        Q().setValue(str);
    }

    public final void k0(int i11) {
        U().postValue(Integer.valueOf(i11));
    }
}
