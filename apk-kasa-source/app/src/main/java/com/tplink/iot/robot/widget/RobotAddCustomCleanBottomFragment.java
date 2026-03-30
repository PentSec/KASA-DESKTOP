package com.tplink.iot.robot.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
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
import com.tplink.iot.databinding.FragmentRobotAddCustomCleanBinding;
import com.tplink.iot.robot.detail.adapter.RobotRoomCleanOrderAdapter;
import com.tplink.iot.robot.detail.model.RobotCleanConfigType;
import com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment;
import com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment$mCustomCleanConfigListener$2;
import com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment$mRoomSelectedListener$2;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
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

/* JADX INFO: compiled from: RobotAddCustomCleanBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 h2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0003ijkB\u0007¢\u0006\u0004\bf\u0010gJ\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\u0012\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J*\u0010\u001c\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J*\u0010\u001e\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000fH\u0016J\u0012\u0010 \u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u001fH\u0016J\u0016\u0010$\u001a\u00020\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016J\u0018\u0010(\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u000fH\u0016J\u0010\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H\u0016J0\u00106\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\b\u00105\u001a\u0004\u0018\u000104R\u0018\u00109\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020C0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000b0N8\u0006¢\u0006\f\n\u0004\b\u0018\u0010O\u001a\u0004\bP\u0010QR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020\u000b0S8\u0006¢\u0006\f\n\u0004\b\u0013\u0010T\u001a\u0004\bU\u0010VR\u001b\u0010]\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010Z\u001a\u0004\b`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006l"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotAddCustomCleanBinding;", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter$a;", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "Landroid/text/TextWatcher;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "Ed", "Gd", "yd", "Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment$RobotCustomCleanOperation;", "operation", "ud", "Sd", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "", "s", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "", "Lcu/a;", "roomList", "L1", "Lcom/tplink/iot/robot/detail/model/RobotCleanConfigType;", "configType", "configValue", "C2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "ba", "Landroidx/fragment/app/FragmentManager;", "fm", "", "deviceIdMD5", "", "needShowIntroduce", "Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$b;", "showMopLevelGuidanceListener", "Wd", "g", "Ljava/lang/String;", "mDeviceIdMD5", "i", "mSelectedRoomId", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter;", "k", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter;", "mRoomCleanOrderAdapter", "o", "Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment$b;", "mAddCustomCleanListener", "Lsa0/a;", "p", "Ljava/util/List;", "mCleanRoomInfoList", "q", "Z", "mNeedShowIntroduce", "Landroid/view/ViewGroup;", "r", "Landroid/view/ViewGroup;", "mMapViewContainer", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "getMCurOperationLiveData", "()Landroidx/lifecycle/MutableLiveData;", "mCurOperationLiveData", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "Ad", "()Landroidx/lifecycle/LiveData;", "curOperationLiveData", "Lua0/b;", "w", "Lpf0/f;", "Cd", "()Lua0/b;", "mCustomCleanConfigListener", "Lua0/g;", "x", "Dd", "()Lua0/g;", "mRoomSelectedListener", "y", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$b;", "mShowMopLevelGuidanceListener", "<init>", "()V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "a", "b", "RobotCustomCleanOperation", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAddCustomCleanBottomFragment extends BaseBottomSheetFragment<FragmentRobotAddCustomCleanBinding> implements RobotRoomCleanOrderAdapter.a, RobotMapCleanConfigView.a, TextWatcher, View.OnClickListener {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mSelectedRoomId;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private RobotRoomCleanOrderAdapter mRoomCleanOrderAdapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private b mAddCustomCleanListener;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private ViewGroup mMapViewContainer;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<RobotCustomCleanOperation> mCurOperationLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final LiveData<RobotCustomCleanOperation> curOperationLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCustomCleanConfigListener;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRoomSelectedListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private RobotMapCleanConfigView.b mShowMopLevelGuidanceListener;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Map<Integer, View> f48946z = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private List<RobotCleanRoomInfo> mCleanRoomInfoList = kotlin.collections.r.i();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mNeedShowIntroduce = true;

    /* JADX INFO: compiled from: RobotAddCustomCleanBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0002\u001a\u00020\u0000J\u0006\u0010\u0003\u001a\u00020\u0000R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment$RobotCustomCleanOperation;", "", "getNextOperation", "getPreviousOperation", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", "a", "OPERATION_INTRODUCE", "OPERATION_SELECTED_CLEAN_ROOM", "OPERATION_CONFIGURE_CLEAN_ROOM", "OPERATION_NAME_CUSTOM_RULE", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public enum RobotCustomCleanOperation {
        OPERATION_INTRODUCE(0),
        OPERATION_SELECTED_CLEAN_ROOM(1),
        OPERATION_CONFIGURE_CLEAN_ROOM(2),
        OPERATION_NAME_CUSTOM_RULE(3);


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int value;

        /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment$RobotCustomCleanOperation$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: RobotAddCustomCleanBottomFragment.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment$RobotCustomCleanOperation$a;", "", "", "value", "Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment$RobotCustomCleanOperation;", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final RobotCustomCleanOperation b(int value) {
                RobotCustomCleanOperation robotCustomCleanOperation;
                RobotCustomCleanOperation[] robotCustomCleanOperationArrValues = RobotCustomCleanOperation.values();
                int length = robotCustomCleanOperationArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        robotCustomCleanOperation = null;
                        break;
                    }
                    robotCustomCleanOperation = robotCustomCleanOperationArrValues[i11];
                    if (robotCustomCleanOperation.getValue() == value) {
                        break;
                    }
                    i11++;
                }
                if (robotCustomCleanOperation != null) {
                    return robotCustomCleanOperation;
                }
                RobotCustomCleanOperation robotCustomCleanOperation2 = RobotCustomCleanOperation.OPERATION_NAME_CUSTOM_RULE;
                return value > robotCustomCleanOperation2.getValue() ? robotCustomCleanOperation2 : RobotCustomCleanOperation.OPERATION_INTRODUCE;
            }

            private Companion() {
            }
        }

        RobotCustomCleanOperation(int i11) {
            this.value = i11;
        }

        public final RobotCustomCleanOperation getNextOperation() {
            return INSTANCE.b(this.value + 1);
        }

        public final RobotCustomCleanOperation getPreviousOperation() {
            return INSTANCE.b(this.value - 1);
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotAddCustomCleanBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment$a;", "", "Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotAddCustomCleanBottomFragment a() {
            return new RobotAddCustomCleanBottomFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotAddCustomCleanBottomFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¨\u0006\t"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment$b;", "", "", "ruleName", "", "Lsa0/a;", "cleanRoomList", "Lpf0/j;", "fc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void fc(String str, List<RobotCleanRoomInfo> list);
    }

    /* JADX INFO: compiled from: RobotAddCustomCleanBottomFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48947a;

        static {
            int[] iArr = new int[RobotCustomCleanOperation.values().length];
            try {
                iArr[RobotCustomCleanOperation.OPERATION_NAME_CUSTOM_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotCustomCleanOperation.OPERATION_SELECTED_CLEAN_ROOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotCustomCleanOperation.OPERATION_CONFIGURE_CLEAN_ROOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f48947a = iArr;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class d<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f48948a;

        public d(Map map) {
            this.f48948a = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            Integer num = (Integer) this.f48948a.get(((RobotCleanRoomInfo) t11).getRoomId());
            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
            Integer num2 = (Integer) this.f48948a.get(((RobotCleanRoomInfo) t12).getRoomId());
            return rf0.b.a(numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE));
        }
    }

    public RobotAddCustomCleanBottomFragment() {
        MutableLiveData<RobotCustomCleanOperation> mutableLiveData = new MutableLiveData<>();
        this.mCurOperationLiveData = mutableLiveData;
        this.curOperationLiveData = mutableLiveData;
        this.mCustomCleanConfigListener = kotlin.b.b(new yf0.a<RobotAddCustomCleanBottomFragment$mCustomCleanConfigListener$2.a>() { // from class: com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment$mCustomCleanConfigListener$2

            /* JADX INFO: compiled from: RobotAddCustomCleanBottomFragment.kt */
            @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment$mCustomCleanConfigListener$2$a", "Lua0/b;", "", "itemId", "itemName", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "config", "Lpf0/j;", "t4", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a implements ua0.b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ RobotAddCustomCleanBottomFragment f48949a;

                a(RobotAddCustomCleanBottomFragment robotAddCustomCleanBottomFragment) {
                    this.f48949a = robotAddCustomCleanBottomFragment;
                }

                @Override // ua0.b
                public void t4(String str, String str2, RobotCleanConfig robotCleanConfig) {
                    String string;
                    FragmentRobotAddCustomCleanBinding mBinding = this.f48949a.getMBinding();
                    RobotAddCustomCleanBottomFragment robotAddCustomCleanBottomFragment = this.f48949a;
                    RobotMapCleanConfigView robotMapCleanConfigView = mBinding.f33960x;
                    robotAddCustomCleanBottomFragment.mSelectedRoomId = str;
                    if (str == null) {
                        mBinding.f33946c.setVisibility(8);
                        return;
                    }
                    if (robotCleanConfig == null) {
                        robotCleanConfig = new RobotCleanConfig(0, 0, 0, null, 15, null);
                    }
                    robotMapCleanConfigView.setRobotCleanConfig(robotCleanConfig);
                    mBinding.f33946c.setVisibility(0);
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
                    mBinding.f33956r.setText(sb2.toString());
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
        this.mRoomSelectedListener = kotlin.b.b(new yf0.a<RobotAddCustomCleanBottomFragment$mRoomSelectedListener$2.a>() { // from class: com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment$mRoomSelectedListener$2

            /* JADX INFO: compiled from: RobotAddCustomCleanBottomFragment.kt */
            @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment$mRoomSelectedListener$2$a", "Lua0/g;", "", "", "selectedRoomIdList", "Lpf0/j;", "j1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a implements ua0.g {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ RobotAddCustomCleanBottomFragment f48950a;

                a(RobotAddCustomCleanBottomFragment robotAddCustomCleanBottomFragment) {
                    this.f48950a = robotAddCustomCleanBottomFragment;
                }

                @Override // ua0.g
                public void j1(List<String> list) {
                    Object next;
                    ViewGroup viewGroup = this.f48950a.mMapViewContainer;
                    if (viewGroup != null) {
                        if (!(this.f48950a.Ad().getValue() == RobotAddCustomCleanBottomFragment.RobotCustomCleanOperation.OPERATION_SELECTED_CLEAN_ROOM)) {
                            viewGroup = null;
                        }
                        if (viewGroup != null) {
                            RobotAddCustomCleanBottomFragment robotAddCustomCleanBottomFragment = this.f48950a;
                            List<Pair<String, String>> listM = ra0.b.m(robotAddCustomCleanBottomFragment.mDeviceIdMD5, viewGroup);
                            if (listM != null) {
                                ArrayList arrayList = new ArrayList();
                                Iterator<T> it = listM.iterator();
                                while (it.hasNext()) {
                                    Pair pair = (Pair) it.next();
                                    Iterator it2 = robotAddCustomCleanBottomFragment.mCleanRoomInfoList.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            next = null;
                                            break;
                                        } else {
                                            next = it2.next();
                                            if (kotlin.jvm.internal.j.c(((RobotCleanRoomInfo) next).getRoomId(), pair.getFirst())) {
                                                break;
                                            }
                                        }
                                    }
                                    RobotCleanRoomInfo robotCleanRoomInfo = (RobotCleanRoomInfo) next;
                                    if (robotCleanRoomInfo == null) {
                                        Object first = pair.getFirst();
                                        kotlin.jvm.internal.j.g(first, "roomInfo.first");
                                        Object second = pair.getSecond();
                                        kotlin.jvm.internal.j.g(second, "roomInfo.second");
                                        robotCleanRoomInfo = new RobotCleanRoomInfo((String) first, (String) second, new RobotCleanConfig(0, 0, 0, null, 15, null));
                                    }
                                    arrayList.add(robotCleanRoomInfo);
                                }
                                robotAddCustomCleanBottomFragment.mCleanRoomInfoList = arrayList;
                                ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(arrayList, 10));
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    arrayList2.add(RobotCleanRoomItem.INSTANCE.a((RobotCleanRoomInfo) it3.next()));
                                }
                                RobotRoomCleanOrderAdapter robotRoomCleanOrderAdapter = robotAddCustomCleanBottomFragment.mRoomCleanOrderAdapter;
                                if (robotRoomCleanOrderAdapter != null) {
                                    robotRoomCleanOrderAdapter.t(arrayList2);
                                }
                            }
                            robotAddCustomCleanBottomFragment.yd();
                        }
                    }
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

    private final ua0.b Cd() {
        return (ua0.b) this.mCustomCleanConfigListener.getValue();
    }

    private final ua0.g Dd() {
        return (ua0.g) this.mRoomSelectedListener.getValue();
    }

    private final void Ed() {
        pf0.j jVar;
        RobotCustomCleanOperation value = this.curOperationLiveData.getValue();
        if ((!this.mNeedShowIntroduce && value == RobotCustomCleanOperation.OPERATION_SELECTED_CLEAN_ROOM) || value == RobotCustomCleanOperation.OPERATION_INTRODUCE) {
            dismissAllowingStateLoss();
            return;
        }
        if (value != null) {
            ud(value.getPreviousOperation());
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            dismissAllowingStateLoss();
        }
    }

    private final void Gd() {
        RobotCustomCleanOperation value = this.curOperationLiveData.getValue();
        if ((value == null ? -1 : c.f48947a[value.ordinal()]) == 1) {
            Sd();
            return;
        }
        RobotCustomCleanOperation value2 = this.curOperationLiveData.getValue();
        if (value2 != null) {
            ud(value2.getNextOperation());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(RobotAddCustomCleanBottomFragment this$0, FrameLayout container) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(container, "$container");
        ra0.b.N(this$0.mDeviceIdMD5, container, RobotMapEditOperation.OPERATION_UPDATE_ROOM_ORDER);
        ra0.b.a0(this$0.mDeviceIdMD5, container, kotlin.collections.r.i());
        ra0.b.c0(this$0.mDeviceIdMD5, container, kotlin.collections.r.i());
        this$0.yd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Sd() {
        String string = getMBinding().f33945b.getText().toString();
        b bVar = this.mAddCustomCleanListener;
        if (bVar != null) {
            bVar.fc(string, this.mCleanRoomInfoList);
        }
    }

    private final void ud(RobotCustomCleanOperation robotCustomCleanOperation) {
        List listI;
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup != null) {
            int i11 = c.f48947a[robotCustomCleanOperation.ordinal()];
            if (i11 == 2) {
                ra0.b.N(this.mDeviceIdMD5, viewGroup, RobotMapEditOperation.OPERATION_UPDATE_ROOM_ORDER);
                List<RobotCleanRoomInfo> list = this.mCleanRoomInfoList;
                ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RobotCleanRoomInfo) it.next()).getRoomId());
                }
                ra0.b.c0(this.mDeviceIdMD5, viewGroup, arrayList);
            } else if (i11 != 3) {
                ra0.b.N(this.mDeviceIdMD5, viewGroup, RobotMapEditOperation.OPERATION_DISPLAY_CUSTOM_CLEAN);
            } else {
                RobotCleanRoomInfo robotCleanRoomInfo = (RobotCleanRoomInfo) CollectionsKt___CollectionsKt.N(this.mCleanRoomInfoList);
                String roomId = robotCleanRoomInfo != null ? robotCleanRoomInfo.getRoomId() : null;
                ra0.b.N(this.mDeviceIdMD5, viewGroup, RobotMapEditOperation.OPERATION_CUSTOM_ROOM_CLEAN);
                List<RobotCleanRoomInfo> list2 = this.mCleanRoomInfoList;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(list2, 10));
                for (RobotCleanRoomInfo robotCleanRoomInfo2 : list2) {
                    arrayList2.add(new Pair(robotCleanRoomInfo2.getRoomId(), robotCleanRoomInfo2.getRoomCleanConfig()));
                }
                ra0.b.a0(this.mDeviceIdMD5, viewGroup, arrayList2);
                String str = this.mDeviceIdMD5;
                if (roomId == null || (listI = kotlin.collections.q.d(roomId)) == null) {
                    listI = kotlin.collections.r.i();
                }
                ra0.b.c0(str, viewGroup, listI);
            }
            this.mCurOperationLiveData.setValue(robotCustomCleanOperation);
            getMBinding().f33946c.setVisibility(8);
            yd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void yd() {
        /*
            r4 = this;
            android.view.ViewGroup r0 = r4.mMapViewContainer
            if (r0 == 0) goto L4f
            androidx.lifecycle.LiveData<com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment$RobotCustomCleanOperation> r0 = r4.curOperationLiveData
            java.lang.Object r0 = r0.getValue()
            com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment$RobotCustomCleanOperation r0 = (com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment.RobotCustomCleanOperation) r0
            if (r0 != 0) goto L10
            r0 = -1
            goto L18
        L10:
            int[] r1 = com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment.c.f48947a
            int r0 = r0.ordinal()
            r0 = r1[r0]
        L18:
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L2c
            r3 = 2
            if (r0 == r3) goto L21
        L1f:
            r1 = r2
            goto L44
        L21:
            java.util.List<sa0.a> r0 = r4.mCleanRoomInfoList
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L44
            goto L1f
        L2c:
            androidx.databinding.ViewDataBinding r0 = r4.getMBinding()
            com.tplink.iot.databinding.FragmentRobotAddCustomCleanBinding r0 = (com.tplink.iot.databinding.FragmentRobotAddCustomCleanBinding) r0
            com.tplink.libbaseui.base.widget.DrawableEditText r0 = r0.f33945b
            android.text.Editable r0 = r0.getText()
            java.lang.String r3 = "mBinding.etRobotAddCustomCleanName.text"
            kotlin.jvm.internal.j.g(r0, r3)
            int r0 = r0.length()
            if (r0 <= 0) goto L44
            goto L1f
        L44:
            androidx.databinding.ViewDataBinding r0 = r4.getMBinding()
            com.tplink.iot.databinding.FragmentRobotAddCustomCleanBinding r0 = (com.tplink.iot.databinding.FragmentRobotAddCustomCleanBinding) r0
            android.widget.TextView r0 = r0.f33955q
            r0.setEnabled(r1)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment.yd():void");
    }

    public final LiveData<RobotCustomCleanOperation> Ad() {
        return this.curOperationLiveData;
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

    public final void Wd(FragmentManager fm2, String deviceIdMD5, boolean z11, b listener, RobotMapCleanConfigView.b bVar) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mDeviceIdMD5 = deviceIdMD5;
        this.mNeedShowIntroduce = z11;
        this.mAddCustomCleanListener = listener;
        this.mShowMopLevelGuidanceListener = bVar;
        showSingle(fm2);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f48946z.clear();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        yd();
    }

    @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
    public void ba(RobotCleanConfig cleanConfig) {
        String str;
        ViewGroup viewGroup;
        Object next;
        kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
        if (this.curOperationLiveData.getValue() != RobotCustomCleanOperation.OPERATION_CONFIGURE_CLEAN_ROOM || (str = this.mSelectedRoomId) == null || (viewGroup = this.mMapViewContainer) == null) {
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
        return R.layout.fragment_robot_add_custom_clean;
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
        setCancelable(false);
        FragmentRobotAddCustomCleanBinding mBinding = getMBinding();
        mBinding.e(this);
        mBinding.setLifecycleOwner(this);
        mBinding.d(this);
        mBinding.f33945b.f(this);
        final FrameLayout frameLayout = mBinding.f33950g;
        ze0.a aVarL = ra0.b.h(this.mDeviceIdMD5, frameLayout, null, false, kotlin.collections.r.l(Cd(), Dd())).l(new df0.a() { // from class: com.tplink.iot.robot.widget.d
            @Override // df0.a
            public final void run() {
                RobotAddCustomCleanBottomFragment.Ld(this.f49144a, frameLayout);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment$initView$1$1$2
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
        aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.widget.e
            @Override // df0.g
            public final void accept(Object obj) {
                RobotAddCustomCleanBottomFragment.Od(lVar, obj);
            }
        }).C();
        this.mMapViewContainer = frameLayout;
        RecyclerView recyclerView = mBinding.f33952k;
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
        RobotMapCleanConfigView robotMapCleanConfigView = mBinding.f33960x;
        robotMapCleanConfigView.setSettingItemGrayBackground(true);
        robotMapCleanConfigView.setRobotCleanConfigChangedListener(this);
        robotMapCleanConfigView.setShowMopQuestionIcon(true, this.mShowMopLevelGuidanceListener);
        this.mCurOperationLiveData.setValue(this.mNeedShowIntroduce ? RobotCustomCleanOperation.OPERATION_INTRODUCE : RobotCustomCleanOperation.OPERATION_SELECTED_CLEAN_ROOM);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_add_custom_clean_back) {
            Ed();
            return;
        }
        boolean z11 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.tv_robot_add_custom_clean_next) && (numValueOf == null || numValueOf.intValue() != R.id.btn_robot_add_custom_clean_start)) {
            z11 = false;
        }
        if (z11) {
            Gd();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
