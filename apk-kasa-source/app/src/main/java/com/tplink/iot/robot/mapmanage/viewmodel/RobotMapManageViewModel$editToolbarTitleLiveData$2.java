package com.tplink.iot.robot.mapmanage.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.kasa_android.R;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapManageViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotMapManageViewModel$editToolbarTitleLiveData$2 extends Lambda implements yf0.a<LiveData<String>> {
    final /* synthetic */ RobotMapManageViewModel this$0;

    /* JADX INFO: compiled from: RobotMapManageViewModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47538a;

        static {
            int[] iArr = new int[RobotMapEditOperation.values().length];
            try {
                iArr[RobotMapEditOperation.OPERATION_SPLIT_ROOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_MERGE_ROOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_ROOM_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_ROTATE_MAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_EXCLUSION_AREA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f47538a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapManageViewModel$editToolbarTitleLiveData$2(RobotMapManageViewModel robotMapManageViewModel) {
        super(0);
        this.this$0 = robotMapManageViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(RobotMapManageViewModel this$0, RobotMapEditOperation robotMapEditOperation) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        switch (robotMapEditOperation == null ? -1 : a.f47538a[robotMapEditOperation.ordinal()]) {
            case 1:
                return this$0.mApplication.getString(R.string.robot_map_edit_room_split_v2);
            case 2:
                return this$0.mApplication.getString(R.string.robot_map_edit_room_merge_v2);
            case 3:
                return this$0.mApplication.getString(R.string.robot_map_edit_room_more_v2);
            case 4:
                return this$0.mApplication.getString(R.string.robot_rotate_map);
            case 5:
                return this$0.mApplication.getString(R.string.robot_map_virtual_wall);
            case 6:
                return this$0.mApplication.getString(R.string.robot_map_exclusion_area);
            default:
                return "";
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<String> invoke() {
        LiveData<RobotMapEditOperation> liveDataE1 = this.this$0.E1();
        final RobotMapManageViewModel robotMapManageViewModel = this.this$0;
        return Transformations.map(liveDataE1, new Function() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.n0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotMapManageViewModel$editToolbarTitleLiveData$2.b(robotMapManageViewModel, (RobotMapEditOperation) obj);
            }
        });
    }
}
