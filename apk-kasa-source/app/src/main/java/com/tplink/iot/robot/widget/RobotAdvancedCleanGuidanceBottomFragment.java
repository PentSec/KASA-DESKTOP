package com.tplink.iot.robot.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.FragmentRobotAdvancedCleanGuidanceBinding;
import com.tplink.iot.robot.detail.adapter.RobotRoomCleanOrderAdapter;
import com.tplink.iot.robot.detail.model.RobotCleanConfigType;
import com.tplink.iot.robot.widget.RobotAdvancedCleanGuidanceBottomFragment$mCustomCleanConfigListener$2;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.model.RobotRoomInfo;
import cu.RobotCleanRoomItem;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import sa0.RobotCleanRoomInfo;

/* JADX INFO: compiled from: RobotAdvancedCleanGuidanceBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0003TUVB\u0007¢\u0006\u0004\bQ\u0010RJ\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\u0012\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u0016\u0010\u0018\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u0018\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\rH\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J&\u0010(\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\t0/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020A0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010IR\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O¨\u0006W"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotAdvancedCleanGuidanceBinding;", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter$a;", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "rd", "sd", "Lcom/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment$RobotAdvancedCleanOperation;", "operation", "kd", "yd", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "", "Lcu/a;", "roomList", "L1", "Lcom/tplink/iot/robot/detail/model/RobotCleanConfigType;", "configType", "configValue", "C2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "ba", "Landroidx/fragment/app/FragmentManager;", "fm", "", "deviceIdMD5", "", "needShowIntroduce", "Lcom/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Ad", "Landroidx/lifecycle/MutableLiveData;", "g", "Landroidx/lifecycle/MutableLiveData;", "getMCurOperationLiveData", "()Landroidx/lifecycle/MutableLiveData;", "mCurOperationLiveData", "Landroidx/lifecycle/LiveData;", "i", "Landroidx/lifecycle/LiveData;", "pd", "()Landroidx/lifecycle/LiveData;", "curOperationLiveData", "k", "Ljava/lang/String;", "mDeviceIdMD5", "o", "mSelectedRoomId", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter;", "p", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter;", "mRoomCleanOrderAdapter", "q", "Lcom/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment$b;", "mAddAdvancedCleanListener", "Lsa0/a;", "r", "Ljava/util/List;", "mCleanRoomInfoList", "s", "Z", "mNeedShowIntroduce", "Landroid/view/ViewGroup;", "Landroid/view/ViewGroup;", "mMapViewContainer", "Lua0/b;", "w", "Lpf0/f;", "qd", "()Lua0/b;", "mCustomCleanConfigListener", "<init>", "()V", "y", "a", "b", "RobotAdvancedCleanOperation", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAdvancedCleanGuidanceBottomFragment extends BaseBottomSheetFragment<FragmentRobotAdvancedCleanGuidanceBinding> implements RobotRoomCleanOrderAdapter.a, RobotMapCleanConfigView.a, View.OnClickListener {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<RobotAdvancedCleanOperation> mCurOperationLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<RobotAdvancedCleanOperation> curOperationLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String mSelectedRoomId;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private RobotRoomCleanOrderAdapter mRoomCleanOrderAdapter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private b mAddAdvancedCleanListener;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private List<RobotCleanRoomInfo> mCleanRoomInfoList;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean mNeedShowIntroduce;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private ViewGroup mMapViewContainer;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCustomCleanConfigListener;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f48962x = new LinkedHashMap();

    /* JADX INFO: compiled from: RobotAdvancedCleanGuidanceBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0002\u001a\u00020\u0000J\u0006\u0010\u0003\u001a\u00020\u0000R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment$RobotAdvancedCleanOperation;", "", "getNextOperation", "getPreviousOperation", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", "a", "OPERATION_INTRODUCE", "OPERATION_ORDER_CLEAN_ROOM", "OPERATION_CONFIGURE_CLEAN_ROOM", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public enum RobotAdvancedCleanOperation {
        OPERATION_INTRODUCE(0),
        OPERATION_ORDER_CLEAN_ROOM(1),
        OPERATION_CONFIGURE_CLEAN_ROOM(2);


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int value;

        /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotAdvancedCleanGuidanceBottomFragment$RobotAdvancedCleanOperation$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: RobotAdvancedCleanGuidanceBottomFragment.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment$RobotAdvancedCleanOperation$a;", "", "", "value", "Lcom/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment$RobotAdvancedCleanOperation;", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final RobotAdvancedCleanOperation b(int value) {
                RobotAdvancedCleanOperation robotAdvancedCleanOperation;
                RobotAdvancedCleanOperation[] robotAdvancedCleanOperationArrValues = RobotAdvancedCleanOperation.values();
                int length = robotAdvancedCleanOperationArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        robotAdvancedCleanOperation = null;
                        break;
                    }
                    robotAdvancedCleanOperation = robotAdvancedCleanOperationArrValues[i11];
                    if (robotAdvancedCleanOperation.getValue() == value) {
                        break;
                    }
                    i11++;
                }
                if (robotAdvancedCleanOperation != null) {
                    return robotAdvancedCleanOperation;
                }
                RobotAdvancedCleanOperation robotAdvancedCleanOperation2 = RobotAdvancedCleanOperation.OPERATION_CONFIGURE_CLEAN_ROOM;
                return value > robotAdvancedCleanOperation2.getValue() ? robotAdvancedCleanOperation2 : RobotAdvancedCleanOperation.OPERATION_INTRODUCE;
            }

            private Companion() {
            }
        }

        RobotAdvancedCleanOperation(int i11) {
            this.value = i11;
        }

        public final RobotAdvancedCleanOperation getNextOperation() {
            return INSTANCE.b(this.value + 1);
        }

        public final RobotAdvancedCleanOperation getPreviousOperation() {
            return INSTANCE.b(this.value - 1);
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotAdvancedCleanGuidanceBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotAdvancedCleanGuidanceBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment$a;", "", "Lcom/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotAdvancedCleanGuidanceBottomFragment a() {
            return new RobotAdvancedCleanGuidanceBottomFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotAdvancedCleanGuidanceBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment$b;", "", "", "Lsa0/a;", "cleanRoomList", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(List<RobotCleanRoomInfo> list);
    }

    /* JADX INFO: compiled from: RobotAdvancedCleanGuidanceBottomFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48963a;

        static {
            int[] iArr = new int[RobotAdvancedCleanOperation.values().length];
            try {
                iArr[RobotAdvancedCleanOperation.OPERATION_CONFIGURE_CLEAN_ROOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotAdvancedCleanOperation.OPERATION_ORDER_CLEAN_ROOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f48963a = iArr;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class d<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f48964a;

        public d(Map map) {
            this.f48964a = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            Integer num = (Integer) this.f48964a.get(((RobotCleanRoomInfo) t11).getRoomId());
            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
            Integer num2 = (Integer) this.f48964a.get(((RobotCleanRoomInfo) t12).getRoomId());
            return rf0.b.a(numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE));
        }
    }

    public RobotAdvancedCleanGuidanceBottomFragment() {
        MutableLiveData<RobotAdvancedCleanOperation> mutableLiveData = new MutableLiveData<>();
        this.mCurOperationLiveData = mutableLiveData;
        this.curOperationLiveData = mutableLiveData;
        this.mCleanRoomInfoList = kotlin.collections.r.i();
        this.mNeedShowIntroduce = true;
        this.mCustomCleanConfigListener = kotlin.b.b(new yf0.a<RobotAdvancedCleanGuidanceBottomFragment$mCustomCleanConfigListener$2.a>() { // from class: com.tplink.iot.robot.widget.RobotAdvancedCleanGuidanceBottomFragment$mCustomCleanConfigListener$2

            /* JADX INFO: compiled from: RobotAdvancedCleanGuidanceBottomFragment.kt */
            @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment$mCustomCleanConfigListener$2$a", "Lua0/b;", "", "itemId", "itemName", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "config", "Lpf0/j;", "t4", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a implements ua0.b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ RobotAdvancedCleanGuidanceBottomFragment f48965a;

                a(RobotAdvancedCleanGuidanceBottomFragment robotAdvancedCleanGuidanceBottomFragment) {
                    this.f48965a = robotAdvancedCleanGuidanceBottomFragment;
                }

                @Override // ua0.b
                public void t4(String str, String str2, RobotCleanConfig robotCleanConfig) {
                    String string;
                    FragmentRobotAdvancedCleanGuidanceBinding mBinding = this.f48965a.getMBinding();
                    RobotAdvancedCleanGuidanceBottomFragment robotAdvancedCleanGuidanceBottomFragment = this.f48965a;
                    RobotMapCleanConfigView robotMapCleanConfigView = mBinding.f33987w;
                    robotAdvancedCleanGuidanceBottomFragment.mSelectedRoomId = str;
                    if (str == null) {
                        mBinding.f33973b.setVisibility(8);
                        return;
                    }
                    if (robotCleanConfig == null) {
                        robotCleanConfig = new RobotCleanConfig(0, 0, 0, null, 15, null);
                    }
                    robotMapCleanConfigView.setRobotCleanConfig(robotCleanConfig);
                    mBinding.f33973b.setVisibility(0);
                    StringBuilder sb2 = new StringBuilder();
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb2.append(str2);
                    sb2.append(' ');
                    Context context = robotMapCleanConfigView.getContext();
                    if (context != null && (string = context.getString(R.string.robot_cleaning_preferences)) != null) {
                        str3 = string;
                    }
                    sb2.append(str3);
                    mBinding.f33982p.setText(sb2.toString());
                }
            }

            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final a invoke() {
                return new a(this.this$0);
            }
        });
    }

    private final void kd(RobotAdvancedCleanOperation robotAdvancedCleanOperation) {
        List listI;
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup != null) {
            int i11 = c.f48963a[robotAdvancedCleanOperation.ordinal()];
            if (i11 == 1) {
                RobotCleanRoomInfo robotCleanRoomInfo = (RobotCleanRoomInfo) CollectionsKt___CollectionsKt.N(this.mCleanRoomInfoList);
                String roomId = robotCleanRoomInfo != null ? robotCleanRoomInfo.getRoomId() : null;
                ra0.b.N(this.mDeviceIdMD5, viewGroup, RobotMapEditOperation.OPERATION_CUSTOM_ROOM_CLEAN);
                List<RobotCleanRoomInfo> list = this.mCleanRoomInfoList;
                ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
                for (RobotCleanRoomInfo robotCleanRoomInfo2 : list) {
                    arrayList.add(new Pair(robotCleanRoomInfo2.getRoomId(), robotCleanRoomInfo2.getRoomCleanConfig()));
                }
                ra0.b.a0(this.mDeviceIdMD5, viewGroup, arrayList);
                String str = this.mDeviceIdMD5;
                if (roomId == null || (listI = kotlin.collections.q.d(roomId)) == null) {
                    listI = kotlin.collections.r.i();
                }
                ra0.b.c0(str, viewGroup, listI);
            } else if (i11 != 2) {
                ra0.b.N(this.mDeviceIdMD5, viewGroup, RobotMapEditOperation.OPERATION_DISPLAY_CUSTOM_CLEAN);
            } else {
                ra0.b.N(this.mDeviceIdMD5, viewGroup, RobotMapEditOperation.OPERATION_DISPLAY_ROOM_ORDER);
                List<RobotCleanRoomInfo> list2 = this.mCleanRoomInfoList;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((RobotCleanRoomInfo) it.next()).getRoomId());
                }
                ra0.b.c0(this.mDeviceIdMD5, viewGroup, arrayList2);
            }
            getMBinding().f33973b.setVisibility(8);
            this.mCurOperationLiveData.setValue(robotAdvancedCleanOperation);
        }
    }

    private final ua0.b qd() {
        return (ua0.b) this.mCustomCleanConfigListener.getValue();
    }

    private final void rd() {
        pf0.j jVar;
        RobotAdvancedCleanOperation value = this.curOperationLiveData.getValue();
        if ((!this.mNeedShowIntroduce && value == RobotAdvancedCleanOperation.OPERATION_ORDER_CLEAN_ROOM) || value == RobotAdvancedCleanOperation.OPERATION_INTRODUCE) {
            dismissAllowingStateLoss();
            return;
        }
        if (value != null) {
            kd(value.getPreviousOperation());
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            dismissAllowingStateLoss();
        }
    }

    private final void sd() {
        RobotAdvancedCleanOperation value = this.curOperationLiveData.getValue();
        if ((value == null ? -1 : c.f48963a[value.ordinal()]) == 1) {
            yd();
            return;
        }
        RobotAdvancedCleanOperation value2 = this.curOperationLiveData.getValue();
        if (value2 != null) {
            kd(value2.getNextOperation());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(RobotAdvancedCleanGuidanceBottomFragment this$0, FrameLayout container) {
        String roomName;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(container, "$container");
        ra0.b.N(this$0.mDeviceIdMD5, container, RobotMapEditOperation.OPERATION_DISPLAY_ROOM_ORDER);
        List<RobotRoomInfo> listW = ra0.b.w(this$0.mDeviceIdMD5, container, false);
        if (listW != null) {
            ArrayList<RobotCleanRoomInfo> arrayList = new ArrayList();
            for (RobotRoomInfo robotRoomInfo : listW) {
                String roomId = robotRoomInfo.getRoomId();
                RobotCleanRoomInfo robotCleanRoomInfo = null;
                if (roomId != null && (roomName = robotRoomInfo.getRoomName()) != null) {
                    robotCleanRoomInfo = new RobotCleanRoomInfo(roomId, roomName, new RobotCleanConfig(0, 0, 0, null, 15, null));
                }
                if (robotCleanRoomInfo != null) {
                    arrayList.add(robotCleanRoomInfo);
                }
            }
            this$0.mCleanRoomInfoList = arrayList;
            String str = this$0.mDeviceIdMD5;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((RobotCleanRoomInfo) it.next()).getRoomId());
            }
            ra0.b.c0(str, container, arrayList2);
            RobotRoomCleanOrderAdapter robotRoomCleanOrderAdapter = this$0.mRoomCleanOrderAdapter;
            if (robotRoomCleanOrderAdapter != null) {
                ArrayList arrayList3 = new ArrayList(kotlin.collections.s.s(arrayList, 10));
                for (RobotCleanRoomInfo robotCleanRoomInfo2 : arrayList) {
                    arrayList3.add(new RobotCleanRoomItem(robotCleanRoomInfo2.getRoomId(), robotCleanRoomInfo2.getRoomName()));
                }
                robotRoomCleanOrderAdapter.t(arrayList3);
            }
        }
    }

    private final void yd() {
        b bVar = this.mAddAdvancedCleanListener;
        if (bVar != null) {
            bVar.a(this.mCleanRoomInfoList);
        }
        dismissAllowingStateLoss();
    }

    public final void Ad(FragmentManager fm2, String deviceIdMD5, boolean z11, b listener) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mDeviceIdMD5 = deviceIdMD5;
        this.mNeedShowIntroduce = z11;
        this.mAddAdvancedCleanListener = listener;
        showSingle(fm2);
    }

    @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
    public void C2(RobotCleanConfigType configType, int i11) {
        kotlin.jvm.internal.j.h(configType, "configType");
    }

    @Override // com.tplink.iot.robot.detail.adapter.RobotRoomCleanOrderAdapter.a
    public void L1(List<RobotCleanRoomItem> roomList) {
        kotlin.jvm.internal.j.h(roomList, "roomList");
        List<RobotCleanRoomItem> list = roomList;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RobotCleanRoomItem) it.next()).getRoomId());
        }
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup != null) {
            ra0.b.c0(this.mDeviceIdMD5, viewGroup, arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            linkedHashMap.put(((RobotCleanRoomItem) obj).getRoomId(), Integer.valueOf(i11));
            i11 = i12;
        }
        List<RobotCleanRoomInfo> listQ0 = CollectionsKt___CollectionsKt.q0(this.mCleanRoomInfoList);
        if (listQ0.size() > 1) {
            kotlin.collections.v.w(listQ0, new d(linkedHashMap));
        }
        this.mCleanRoomInfoList = listQ0;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f48962x.clear();
    }

    @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
    public void ba(RobotCleanConfig cleanConfig) {
        String str;
        ViewGroup viewGroup;
        Object next;
        kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
        if (this.curOperationLiveData.getValue() != RobotAdvancedCleanOperation.OPERATION_CONFIGURE_CLEAN_ROOM || (str = this.mSelectedRoomId) == null || (viewGroup = this.mMapViewContainer) == null) {
            return;
        }
        Iterator<T> it = this.mCleanRoomInfoList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.j.c(((RobotCleanRoomInfo) next).getRoomId(), str)) {
                    break;
                }
            }
        }
        RobotCleanRoomInfo robotCleanRoomInfo = (RobotCleanRoomInfo) next;
        if (robotCleanRoomInfo != null) {
            robotCleanRoomInfo.d(cleanConfig);
        }
        ra0.b.e0(this.mDeviceIdMD5, viewGroup, str, cleanConfig);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_advanced_clean_guidance;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true).cancelable(false).hideable(false).draggable(false);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentRobotAdvancedCleanGuidanceBinding mBinding = getMBinding();
        mBinding.e(this);
        mBinding.setLifecycleOwner(this);
        mBinding.d(this);
        RecyclerView recyclerView = mBinding.f33979i;
        Context context = recyclerView.getContext();
        if (context != null) {
            kotlin.jvm.internal.j.g(context, "context");
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            RobotRoomCleanOrderAdapter robotRoomCleanOrderAdapter = new RobotRoomCleanOrderAdapter(fragmentActivityRequireActivity);
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new RobotRoomCleanOrderAdapter.SortTouchHelperCallback(robotRoomCleanOrderAdapter));
            itemTouchHelper.attachToRecyclerView(recyclerView);
            robotRoomCleanOrderAdapter.s(itemTouchHelper);
            robotRoomCleanOrderAdapter.r(this);
            this.mRoomCleanOrderAdapter = robotRoomCleanOrderAdapter;
            recyclerView.setAdapter(robotRoomCleanOrderAdapter);
        }
        final FrameLayout frameLayout = mBinding.f33978g;
        ze0.a aVarL = ra0.b.h(this.mDeviceIdMD5, frameLayout, null, false, kotlin.collections.q.d(qd())).l(new df0.a() { // from class: com.tplink.iot.robot.widget.f
            @Override // df0.a
            public final void run() {
                RobotAdvancedCleanGuidanceBottomFragment.ud(this.f49148a, frameLayout);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.widget.RobotAdvancedCleanGuidanceBottomFragment$initView$1$2$2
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
                f0.A(this.this$0.requireActivity(), R.string.common_operation_failed);
                this.this$0.dismissAllowingStateLoss();
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.widget.g
            @Override // df0.g
            public final void accept(Object obj) {
                RobotAdvancedCleanGuidanceBottomFragment.td(lVar, obj);
            }
        }).C();
        this.mMapViewContainer = frameLayout;
        RobotMapCleanConfigView robotMapCleanConfigView = mBinding.f33987w;
        robotMapCleanConfigView.setSettingItemGrayBackground(true);
        robotMapCleanConfigView.setRobotCleanConfigChangedListener(this);
        this.mCurOperationLiveData.setValue(this.mNeedShowIntroduce ? RobotAdvancedCleanOperation.OPERATION_INTRODUCE : RobotAdvancedCleanOperation.OPERATION_ORDER_CLEAN_ROOM);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_advanced_clean_guidance_back) {
            rd();
            return;
        }
        boolean z11 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.tv_robot_advanced_clean_guidance_next) && (numValueOf == null || numValueOf.intValue() != R.id.btn_robot_advanced_clean_guidance_start)) {
            z11 = false;
        }
        if (z11) {
            sd();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final LiveData<RobotAdvancedCleanOperation> pd() {
        return this.curOperationLiveData;
    }
}
