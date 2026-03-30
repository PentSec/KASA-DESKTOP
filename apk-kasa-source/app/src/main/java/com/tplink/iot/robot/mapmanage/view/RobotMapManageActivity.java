package com.tplink.iot.robot.mapmanage.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.ActivityRobotMapManageBinding;
import com.tplink.iot.robot.factory.RobotViewModelFactory;
import com.tplink.iot.robot.mapmanage.adapter.RobotMapManageListAdapter;
import com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$mMapDrawingListener$2;
import com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$mMapEditOperationListener$2;
import com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$mRoomSelectedListener$2;
import com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.robot.widget.CommonRenameBottomFragment;
import com.tplink.iot.robot.widget.RobotAboutMapManagementBottomFragment;
import com.tplink.iot.robot.widget.RobotEditRoomInfoBottomFragment;
import com.tplink.iot.robot.widget.RobotMapExceptionBottomFragment;
import com.tplink.iot.robot.widget.RobotMapIntroduceDialogFragment;
import com.tplink.iot.robot.widget.RobotMappingGuidanceBottomFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import com.tplink.libtprobotmapcommon.model.RobotMapViewLayoutParams;
import com.tplink.libtprobotmapcommon.model.RobotRoomInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: RobotMapManageActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 q2\u00020\u00012\u00020\u00022\u00020\u0003:\u00011B\u0007¢\u0006\u0004\bo\u0010pJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0003J\b\u0010\u000f\u001a\u00020\u0006H\u0002J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0002J\b\u0010\u0014\u001a\u00020\u0006H\u0002J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0006H\u0002J\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0006H\u0002J\b\u0010\u001d\u001a\u00020\u0006H\u0002J\b\u0010\u001e\u001a\u00020\u0006H\u0002J\b\u0010\u001f\u001a\u00020\u0006H\u0002J\b\u0010 \u001a\u00020\u0006H\u0002J\b\u0010!\u001a\u00020\u0006H\u0002J\b\u0010\"\u001a\u00020\u0006H\u0002J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0019H\u0002J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0012\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%H\u0002J\u0012\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(H\u0014J\b\u0010+\u001a\u00020\u0006H\u0016J\u0012\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010\fH\u0016J\u0006\u0010.\u001a\u00020\u0006J\u0010\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0019H\u0016R\u0016\u00103\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010T\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001e\u0010X\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010:\u001a\u0004\b^\u0010_R\u001b\u0010e\u001a\u00020a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010:\u001a\u0004\bc\u0010dR\u001b\u0010j\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010:\u001a\u0004\bh\u0010iR\u001b\u0010n\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010:\u001a\u0004\bl\u0010m¨\u0006r"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/view/RobotMapManageActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment$b;", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapEditOperation;", "operation", "Lpf0/j;", "oi", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "angle", "ni", "Ii", "Landroid/view/View;", "view", "Di", "Nh", "", "mapId", "vi", "pi", "ti", "", "show", "Ai", "Gi", "", "mapName", "xi", "ri", "Ci", "initData", "initView", "mi", "Vh", "Wh", "Ph", "zi", "Lcom/tplink/libtprobotmapcommon/model/e;", "editingRoomInfo", "Bi", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onBackPressed", "v", "onClick", "Oh", "saveName", "L8", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/databinding/ActivityRobotMapManageBinding;", "b", "Lcom/tplink/iot/databinding/ActivityRobotMapManageBinding;", "mBinding", "Lcom/tplink/iot/robot/mapmanage/viewmodel/RobotMapManageViewModel;", "c", "Lpf0/f;", "Uh", "()Lcom/tplink/iot/robot/mapmanage/viewmodel/RobotMapManageViewModel;", "mViewModel", "Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment;", "d", "Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment;", "mRenameBottomFragment", "Lcom/tplink/iot/robot/widget/RobotEditRoomInfoBottomFragment;", "e", "Lcom/tplink/iot/robot/widget/RobotEditRoomInfoBottomFragment;", "mEditRoomBottomFragment", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotMapManageListAdapter;", "f", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotMapManageListAdapter;", "mMapAdapter", "Landroid/widget/PopupWindow;", "g", "Landroid/widget/PopupWindow;", "mMorePopupMenu", "Landroid/view/ViewGroup;", "i", "Landroid/view/ViewGroup;", "mMapViewContainer", "k", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "mRecordMapAngle", "", "o", "Ljava/util/List;", "mRecordRoomInfoList", "p", "Z", "mMapEdited", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "q", "Qh", "()Landroid/widget/CompoundButton$OnCheckedChangeListener;", "mAutoChangeMapSwitchListener", "Lua0/f;", "r", "Sh", "()Lua0/f;", "mMapEditOperationListener", "Lua0/g;", "s", "Th", "()Lua0/g;", "mRoomSelectedListener", "Lua0/e;", "Rh", "()Lua0/e;", "mMapDrawingListener", "<init>", "()V", "x", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMapManageActivity extends BaseActivity implements View.OnClickListener, CommonRenameBottomFragment.b {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivityRobotMapManageBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private CommonRenameBottomFragment mRenameBottomFragment;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private RobotEditRoomInfoBottomFragment mEditRoomBottomFragment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private RobotMapManageListAdapter mMapAdapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private PopupWindow mMorePopupMenu;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ViewGroup mMapViewContainer;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private RobotMapAngle mRecordMapAngle;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private List<RobotRoomInfo> mRecordRoomInfoList;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean mMapEdited;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f47454w = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<RobotMapManageViewModel>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RobotMapManageViewModel invoke() {
            RobotMapManageActivity robotMapManageActivity = this.this$0;
            RobotMapManageActivity robotMapManageActivity2 = this.this$0;
            return (RobotMapManageViewModel) new ViewModelProvider(robotMapManageActivity, new RobotViewModelFactory(robotMapManageActivity2, robotMapManageActivity2.mDeviceIdMD5)).get(RobotMapManageViewModel.class);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mAutoChangeMapSwitchListener = kotlin.b.b(new RobotMapManageActivity$mAutoChangeMapSwitchListener$2(this));

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMapEditOperationListener = kotlin.b.b(new yf0.a<RobotMapManageActivity$mMapEditOperationListener$2.a>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$mMapEditOperationListener$2

        /* JADX INFO: compiled from: RobotMapManageActivity.kt */
        @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/robot/mapmanage/view/RobotMapManageActivity$mMapEditOperationListener$2$a", "Lua0/f;", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapEditOperation;", "operation", "", "status", "Lpf0/j;", "J7", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ua0.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RobotMapManageActivity f47460a;

            a(RobotMapManageActivity robotMapManageActivity) {
                this.f47460a = robotMapManageActivity;
            }

            @Override // ua0.f
            public void J7(RobotMapEditOperation robotMapEditOperation, int i11) {
                this.f47460a.mMapEdited = true;
                this.f47460a.Uh().k2(robotMapEditOperation, i11);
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

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRoomSelectedListener = kotlin.b.b(new yf0.a<RobotMapManageActivity$mRoomSelectedListener$2.a>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$mRoomSelectedListener$2

        /* JADX INFO: compiled from: RobotMapManageActivity.kt */
        @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/mapmanage/view/RobotMapManageActivity$mRoomSelectedListener$2$a", "Lua0/g;", "", "", "selectedRoomIdList", "Lpf0/j;", "j1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ua0.g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RobotMapManageActivity f47461a;

            a(RobotMapManageActivity robotMapManageActivity) {
                this.f47461a = robotMapManageActivity;
            }

            @Override // ua0.g
            public void j1(List<String> list) {
                String str;
                RobotRoomInfo robotRoomInfoV;
                this.f47461a.mMapEdited = true;
                ViewGroup viewGroup = this.f47461a.mMapViewContainer;
                if (viewGroup != null) {
                    RobotMapManageActivity robotMapManageActivity = this.f47461a;
                    if (list == null || (str = (String) CollectionsKt___CollectionsKt.W(list)) == null || (robotRoomInfoV = ra0.b.v(robotMapManageActivity.mDeviceIdMD5, viewGroup, str, true)) == null) {
                        return;
                    }
                    robotMapManageActivity.Uh().D2(robotRoomInfoV);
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

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMapDrawingListener = kotlin.b.b(new yf0.a<RobotMapManageActivity$mMapDrawingListener$2.a>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$mMapDrawingListener$2

        /* JADX INFO: compiled from: RobotMapManageActivity.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/mapmanage/view/RobotMapManageActivity$mMapDrawingListener$2$a", "Lua0/e;", "", "mapNotEmpty", "mapRoomFlag", "Lpf0/j;", "v3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ua0.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RobotMapManageActivity f47459a;

            a(RobotMapManageActivity robotMapManageActivity) {
                this.f47459a = robotMapManageActivity;
            }

            @Override // ua0.e
            public void v3(boolean z11, boolean z12) {
                this.f47459a.Uh().F2(z11 && z12);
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

    /* JADX INFO: renamed from: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotMapManageActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/view/RobotMapManageActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotMapManageActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotMapManageActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47455a;

        static {
            int[] iArr = new int[RobotMapEditOperation.values().length];
            try {
                iArr[RobotMapEditOperation.OPERATION_ROTATE_MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_ROOM_INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f47455a = iArr;
        }
    }

    /* JADX INFO: compiled from: RobotMapManageActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/robot/mapmanage/view/RobotMapManageActivity$c", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotMapManageListAdapter$a;", "", "selectedMapId", "Lpf0/j;", "b", "mapId", "mapName", "a", "deletedMapId", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements RobotMapManageListAdapter.a {
        c() {
        }

        @Override // com.tplink.iot.robot.mapmanage.adapter.RobotMapManageListAdapter.a
        public void a(String mapId, String mapName) {
            kotlin.jvm.internal.j.h(mapId, "mapId");
            kotlin.jvm.internal.j.h(mapName, "mapName");
            Integer numK = kotlin.text.s.k(mapId);
            if (numK != null) {
                RobotMapManageActivity.this.xi(numK.intValue(), mapName);
            }
        }

        @Override // com.tplink.iot.robot.mapmanage.adapter.RobotMapManageListAdapter.a
        public void b(String selectedMapId) {
            kotlin.jvm.internal.j.h(selectedMapId, "selectedMapId");
            ViewGroup viewGroup = RobotMapManageActivity.this.mMapViewContainer;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            RobotMapManageActivity.this.Uh().P2(selectedMapId);
            ActivityRobotMapManageBinding activityRobotMapManageBinding = RobotMapManageActivity.this.mBinding;
            if (activityRobotMapManageBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityRobotMapManageBinding = null;
            }
            activityRobotMapManageBinding.Q.setVisibility(8);
        }

        @Override // com.tplink.iot.robot.mapmanage.adapter.RobotMapManageListAdapter.a
        public void c(String deletedMapId) {
            kotlin.jvm.internal.j.h(deletedMapId, "deletedMapId");
            Integer numK = kotlin.text.s.k(deletedMapId);
            if (numK != null) {
                RobotMapManageActivity.this.vi(numK.intValue());
            }
        }
    }

    /* JADX INFO: compiled from: RobotMapManageActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/robot/mapmanage/view/RobotMapManageActivity$d", "Lcom/tplink/iot/robot/widget/RobotEditRoomInfoBottomFragment$b;", "Lcom/tplink/libtprobotmapcommon/model/e;", "roomInfo", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements RobotEditRoomInfoBottomFragment.b {
        d() {
        }

        @Override // com.tplink.iot.robot.widget.RobotEditRoomInfoBottomFragment.b
        public void a(RobotRoomInfo roomInfo) {
            kotlin.jvm.internal.j.h(roomInfo, "roomInfo");
            ViewGroup viewGroup = RobotMapManageActivity.this.mMapViewContainer;
            if (viewGroup != null) {
                RobotMapManageActivity robotMapManageActivity = RobotMapManageActivity.this;
                ra0.b.b0(robotMapManageActivity.mDeviceIdMD5, viewGroup, kotlin.collections.q.d(roomInfo));
                robotMapManageActivity.Uh().D2(null);
            }
        }
    }

    /* JADX INFO: compiled from: RobotMapManageActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/robot/mapmanage/view/RobotMapManageActivity$e", "Lcom/tplink/iot/robot/widget/RobotMappingGuidanceBottomFragment$b;", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements RobotMappingGuidanceBottomFragment.b {
        e() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMappingGuidanceBottomFragment.b
        public void a() {
            RobotMapManageActivity.this.Uh().U2();
        }
    }

    private final void Ai(boolean z11) {
        Uh().J0(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bi(RobotRoomInfo robotRoomInfo) {
        if (robotRoomInfo == null) {
            RobotEditRoomInfoBottomFragment robotEditRoomInfoBottomFragment = this.mEditRoomBottomFragment;
            if (robotEditRoomInfoBottomFragment != null) {
                robotEditRoomInfoBottomFragment.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        RobotEditRoomInfoBottomFragment robotEditRoomInfoBottomFragmentA = RobotEditRoomInfoBottomFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        robotEditRoomInfoBottomFragmentA.ud(supportFragmentManager, robotRoomInfo, new d());
        this.mEditRoomBottomFragment = robotEditRoomInfoBottomFragmentA;
    }

    private final void Ci() {
        RobotMappingGuidanceBottomFragment robotMappingGuidanceBottomFragmentA = RobotMappingGuidanceBottomFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        robotMappingGuidanceBottomFragmentA.Zc(supportFragmentManager, new e());
    }

    @SuppressLint({"InflateParams"})
    private final void Di(View view) {
        PopupWindow popupWindow = this.mMorePopupMenu;
        boolean z11 = false;
        if (popupWindow != null && popupWindow.isShowing()) {
            z11 = true;
        }
        if (z11) {
            return;
        }
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_robot_map_manage_popup, (ViewGroup) null);
        PopupWindow popupWindow2 = new PopupWindow(viewInflate, va0.a.r(BR.specialFunctionVisiable, this), va0.a.r(120, this), true);
        popupWindow2.setContentView(viewInflate);
        popupWindow2.setElevation(va0.a.r(4, this));
        popupWindow2.setOutsideTouchable(true);
        popupWindow2.setAnimationStyle(R.style.popupAnim);
        this.mMorePopupMenu = popupWindow2;
        viewInflate.findViewById(R.id.layout_robot_manage_popup_rename).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.mapmanage.view.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RobotMapManageActivity.Ei(this.f47469a, view2);
            }
        });
        viewInflate.findViewById(R.id.layout_robot_manage_popup_rotate).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.mapmanage.view.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RobotMapManageActivity.Fi(this.f47470a, view2);
            }
        });
        PopupWindow popupWindow3 = this.mMorePopupMenu;
        if (popupWindow3 != null) {
            popupWindow3.showAsDropDown(view, va0.a.r(-8, this), va0.a.r(6, this), GravityCompat.END);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ei(RobotMapManageActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ai(true);
        PopupWindow popupWindow = this$0.mMorePopupMenu;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fi(RobotMapManageActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PopupWindow popupWindow = this$0.mMorePopupMenu;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this$0.oi(RobotMapEditOperation.OPERATION_ROTATE_MAP);
    }

    private final void Gi() {
        new TPLongMaterialDialogV2.Builder(this).setMessage(R.string.robot_in_clean_task_tips).m(R.string.common_ok, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.mapmanage.view.i
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotMapManageActivity.Hi(view);
            }
        }).show();
    }

    private final void Ii() {
        h0.a(this, 100L);
        ActivityRobotMapManageBinding activityRobotMapManageBinding = this.mBinding;
        if (activityRobotMapManageBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotMapManageBinding = null;
        }
        activityRobotMapManageBinding.Q.startAnimation(AnimationUtils.loadAnimation(this, R.anim.anim_shake));
    }

    private final void Nh() {
        RobotMapManageViewModel robotMapManageViewModelUh = Uh();
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup != null) {
            RobotMapEditOperation value = robotMapManageViewModelUh.E1().getValue();
            int i11 = value == null ? -1 : b.f47455a[value.ordinal()];
            if (i11 == 1) {
                String str = this.mDeviceIdMD5;
                RobotMapAngle robotMapAngle = this.mRecordMapAngle;
                if (robotMapAngle == null) {
                    robotMapAngle = RobotMapAngle.ANGLE_0;
                }
                ra0.b.J(str, viewGroup, robotMapAngle);
            } else if (i11 == 2) {
                ra0.b.b0(this.mDeviceIdMD5, viewGroup, this.mRecordRoomInfoList);
            }
            robotMapManageViewModelUh.O0(viewGroup, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ph(String str) {
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup != null) {
            ra0.b.P(this.mDeviceIdMD5, viewGroup, new RobotMapViewLayoutParams(new Rect(va0.a.r(20, this), va0.a.r(100, this), va0.a.r(20, this), va0.a.r(200, this)), new Rect(va0.a.r(50, this), va0.a.r(BR.onBoardingViewModel, this), va0.a.r(50, this), va0.a.r(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, this))));
            ra0.b.g(this.mDeviceIdMD5, viewGroup, str, com.tplink.iot.robot.utils.b.f48895a.c(), false, kotlin.collections.r.l(Th(), Sh(), Rh())).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CompoundButton.OnCheckedChangeListener Qh() {
        return (CompoundButton.OnCheckedChangeListener) this.mAutoChangeMapSwitchListener.getValue();
    }

    private final ua0.e Rh() {
        return (ua0.e) this.mMapDrawingListener.getValue();
    }

    private final ua0.f Sh() {
        return (ua0.f) this.mMapEditOperationListener.getValue();
    }

    private final ua0.g Th() {
        return (ua0.g) this.mRoomSelectedListener.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotMapManageViewModel Uh() {
        return (RobotMapManageViewModel) this.mViewModel.getValue();
    }

    private final void Vh() {
        RobotMapManageListAdapter robotMapManageListAdapter = this.mMapAdapter;
        if (robotMapManageListAdapter != null) {
            robotMapManageListAdapter.w(new c());
        }
        ActivityRobotMapManageBinding activityRobotMapManageBinding = this.mBinding;
        if (activityRobotMapManageBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotMapManageBinding = null;
        }
        activityRobotMapManageBinding.X.setOnCheckedChangeListener(Qh());
    }

    private final void Wh() {
        RobotMapManageViewModel robotMapManageViewModelUh = Uh();
        LiveData<RobotState> liveDataO1 = robotMapManageViewModelUh.O1();
        final RobotMapManageActivity$initSubscribe$1$1 robotMapManageActivity$initSubscribe$1$1 = new yf0.l<RobotState, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotState robotState) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotState robotState) {
                invoke2(robotState);
                return pf0.j.f86523a;
            }
        };
        liveDataO1.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.Xh(robotMapManageActivity$initSubscribe$1$1, obj);
            }
        });
        LiveData<List<cu.e>> liveDataF1 = robotMapManageViewModelUh.F1();
        final yf0.l<List<? extends cu.e>, pf0.j> lVar = new yf0.l<List<? extends cu.e>, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends cu.e> list) {
                invoke2((List<cu.e>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<cu.e> it) {
                RobotMapManageListAdapter robotMapManageListAdapter = this.this$0.mMapAdapter;
                if (robotMapManageListAdapter != null) {
                    kotlin.jvm.internal.j.g(it, "it");
                    robotMapManageListAdapter.v(it);
                }
            }
        };
        liveDataF1.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.Yh(lVar, obj);
            }
        });
        LiveData<String> liveDataR0 = robotMapManageViewModelUh.R0();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                RobotMapManageActivity robotMapManageActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                robotMapManageActivity.Ph(it);
            }
        };
        liveDataR0.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.Zh(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataP1 = robotMapManageViewModelUh.P1();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                RobotMapManageActivity robotMapManageActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                robotMapManageActivity.zi(it.booleanValue());
            }
        };
        liveDataP1.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.ai(lVar3, obj);
            }
        });
        LiveData<RobotRoomInfo> liveDataQ1 = robotMapManageViewModelUh.Q1();
        final yf0.l<RobotRoomInfo, pf0.j> lVar4 = new yf0.l<RobotRoomInfo, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotRoomInfo robotRoomInfo) {
                invoke2(robotRoomInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotRoomInfo robotRoomInfo) {
                this.this$0.Bi(robotRoomInfo);
            }
        };
        liveDataQ1.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.bi(lVar4, obj);
            }
        });
        LiveData<Boolean> liveDataX1 = robotMapManageViewModelUh.X1();
        final yf0.l<Boolean, pf0.j> lVar5 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    f0.x(this.this$0, R.string.robot_updating_map_tips);
                } else {
                    f0.j();
                }
            }
        };
        liveDataX1.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.ci(lVar5, obj);
            }
        });
        LiveData<Boolean> liveDataV1 = robotMapManageViewModelUh.V1();
        final yf0.l<Boolean, pf0.j> lVar6 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    f0.A(this.this$0, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataV1.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.di(lVar6, obj);
            }
        });
        LiveData<Boolean> liveDataH1 = robotMapManageViewModelUh.H1();
        final yf0.l<Boolean, pf0.j> lVar7 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$8
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                ActivityRobotMapManageBinding activityRobotMapManageBinding = this.this$0.mBinding;
                if (activityRobotMapManageBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityRobotMapManageBinding = null;
                }
                SwitchCompat switchCompat = activityRobotMapManageBinding.X;
                RobotMapManageActivity robotMapManageActivity = this.this$0;
                switchCompat.setOnCheckedChangeListener(null);
                kotlin.jvm.internal.j.g(it, "it");
                switchCompat.setChecked(it.booleanValue());
                switchCompat.setOnCheckedChangeListener(robotMapManageActivity.Qh());
            }
        };
        liveDataH1.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.ei(lVar7, obj);
            }
        });
        LiveData<Boolean> liveDataU0 = robotMapManageViewModelUh.U0();
        final yf0.l<Boolean, pf0.j> lVar8 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$9
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                ViewGroup viewGroup = this.this$0.mMapViewContainer;
                if (viewGroup != null) {
                    String str = this.this$0.mDeviceIdMD5;
                    kotlin.jvm.internal.j.g(it, "it");
                    ra0.b.I(str, viewGroup, it.booleanValue());
                }
            }
        };
        liveDataU0.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.fi(lVar8, obj);
            }
        });
        LiveData<String> liveDataZ1 = robotMapManageViewModelUh.Z1();
        final yf0.l<String, pf0.j> lVar9 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$10
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                RobotUtils robotUtils = RobotUtils.f48893a;
                RobotMapManageActivity robotMapManageActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                RobotUtils.z(robotUtils, robotMapManageActivity, it, false, 4, null);
            }
        };
        liveDataZ1.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.gi(lVar9, obj);
            }
        });
        LiveData<String> liveDataZ0 = robotMapManageViewModelUh.Z0();
        final RobotMapManageActivity$initSubscribe$1$11 robotMapManageActivity$initSubscribe$1$11 = new RobotMapManageActivity$initSubscribe$1$11(this);
        liveDataZ0.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.hi(robotMapManageActivity$initSubscribe$1$11, obj);
            }
        });
        LiveData<Boolean> liveDataP0 = robotMapManageViewModelUh.P0();
        final yf0.l<Boolean, pf0.j> lVar10 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$12
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    this.this$0.finish();
                }
            }
        };
        liveDataP0.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.ii(lVar10, obj);
            }
        });
        LiveData<RobotMapEditOperation> liveDataE1 = robotMapManageViewModelUh.E1();
        final RobotMapManageActivity$initSubscribe$1$13 robotMapManageActivity$initSubscribe$1$13 = new RobotMapManageActivity$initSubscribe$1$13(this);
        liveDataE1.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.ji(robotMapManageActivity$initSubscribe$1$13, obj);
            }
        });
        LiveData<Boolean> liveDataY1 = robotMapManageViewModelUh.Y1();
        final yf0.l<Boolean, pf0.j> lVar11 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$14
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (!it.booleanValue() || r10.d.H0().u0()) {
                    return;
                }
                ActivityRobotMapManageBinding activityRobotMapManageBinding = this.this$0.mBinding;
                if (activityRobotMapManageBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityRobotMapManageBinding = null;
                }
                ConstraintLayout constraintLayout = activityRobotMapManageBinding.M;
                RobotMapIntroduceDialogFragment.f49041f.a(0).show(this.this$0.getSupportFragmentManager(), "");
                r10.d.H0().b1();
            }
        };
        liveDataY1.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.ki(lVar11, obj);
            }
        });
        LiveData<RobotMapViewItem> liveDataS0 = robotMapManageViewModelUh.S0();
        final yf0.l<RobotMapViewItem, pf0.j> lVar12 = new yf0.l<RobotMapViewItem, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity$initSubscribe$1$15
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotMapViewItem robotMapViewItem) {
                invoke2(robotMapViewItem);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotMapViewItem robotMapViewItem) {
                if (robotMapViewItem == RobotMapViewItem.EXCLUSION_AREA || robotMapViewItem == RobotMapViewItem.VIRTUAL_WALL) {
                    if (r10.d.H0().t0()) {
                        this.this$0.Uh().E0(RobotMapViewItem.VIRTUAL_WALL);
                    } else {
                        RobotMapIntroduceDialogFragment.f49041f.a(1).show(this.this$0.getSupportFragmentManager(), "");
                        r10.d.H0().a1();
                    }
                }
            }
        };
        liveDataS0.observe(this, new Observer() { // from class: com.tplink.iot.robot.mapmanage.view.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageActivity.li(lVar12, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ai(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ci(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void di(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ei(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ii(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
    }

    private final void initView() {
        ActivityRobotMapManageBinding activityRobotMapManageBinding = this.mBinding;
        if (activityRobotMapManageBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotMapManageBinding = null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(this, activityRobotMapManageBinding.P);
        RecyclerView recyclerView = activityRobotMapManageBinding.W;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        RobotMapManageListAdapter robotMapManageListAdapter = new RobotMapManageListAdapter(this);
        this.mMapAdapter = robotMapManageListAdapter;
        recyclerView.setAdapter(robotMapManageListAdapter);
        this.mMapViewContainer = activityRobotMapManageBinding.L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ji(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ki(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void li(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void mi() {
        RobotMapManageViewModel.J1(Uh(), false, 1, null);
    }

    private final void ni(RobotMapAngle robotMapAngle) {
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup != null) {
            ra0.b.F(this.mDeviceIdMD5, viewGroup, robotMapAngle);
        }
    }

    private final void oi(RobotMapEditOperation robotMapEditOperation) {
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup != null) {
            int i11 = b.f47455a[robotMapEditOperation.ordinal()];
            if (i11 == 1) {
                this.mRecordMapAngle = ra0.b.j(this.mDeviceIdMD5, viewGroup);
            } else if (i11 == 2) {
                this.mRecordRoomInfoList = ra0.b.w(this.mDeviceIdMD5, viewGroup, true);
            }
            Uh().E2(viewGroup, robotMapEditOperation);
        }
    }

    private final void pi() {
        new TPLongMaterialDialogV2.Builder(this).setMessage(R.string.robot_disable_for_cleaning_tips).m(R.string.common_ok, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.mapmanage.view.g
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotMapManageActivity.qi(view);
            }
        }).create().show();
    }

    private final void ri() {
        new TPMaterialDialogV3.Builder(this).setMessage(R.string.robot_add_map_will_cover_tips).n(R.string.common_continue, R.color.common_iot_main_blue, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.robot.mapmanage.view.h
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                RobotMapManageActivity.si(this.f47468a, view);
            }
        }).k(R.string.common_cancel, R.color.common_iot_main_blue, null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void si(RobotMapManageActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ci();
    }

    private final void ti() {
        if (this.mMapEdited) {
            new TPMaterialDialogV3.Builder(this).setMessage(R.string.not_save_tip).n(R.string.common_leave, R.color.common_iot_red, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.robot.mapmanage.view.m
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
                public final void onClick(View view) {
                    RobotMapManageActivity.ui(this.f47472a, view);
                }
            }).k(R.string.common_cancel, R.color.common_iot_main_blue, null).show();
        } else {
            Nh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ui(RobotMapManageActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Nh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vi(final int i11) {
        new TPLongMaterialDialogV2.Builder(this).setMessage(R.string.robot_map_confirm_delete_map_content).l(R.string.common_delete, R.color.common_iot_red, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.mapmanage.view.n
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotMapManageActivity.wi(this.f47473a, i11, view);
            }
        }).i(R.string.common_cancel, R.color.common_iot_main_blue, null).d(0, 8).setCancelable(true).c(true).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wi(RobotMapManageActivity this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Uh().K0(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void xi(final int r6, java.lang.String r7) {
        /*
            r5 = this;
            com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel r0 = r5.Uh()
            androidx.lifecycle.LiveData r0 = r0.F1()
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L36
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L2c
            java.lang.Object r3 = r0.next()
            r4 = r3
            cu.e r4 = (cu.e) r4
            boolean r4 = r4.getMapSelected()
            if (r4 == 0) goto L18
            goto L2d
        L2c:
            r3 = r1
        L2d:
            cu.e r3 = (cu.e) r3
            if (r3 == 0) goto L36
            boolean r0 = r3.getMapSaved()
            goto L37
        L36:
            r0 = r2
        L37:
            if (r0 == 0) goto L46
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r2] = r7
            r7 = 2131960025(0x7f1320d9, float:1.9556707E38)
            java.lang.String r7 = r5.getString(r7, r0)
            goto L4d
        L46:
            r7 = 2131960027(0x7f1320db, float:1.9556711E38)
            java.lang.String r7 = r5.getString(r7)
        L4d:
            java.lang.String r0 = "if (mapSaved) {\n        …saved_map_tips)\n        }"
            kotlin.jvm.internal.j.g(r7, r0)
            com.tplink.libbaseui.base.utils.TPMaterialDialogV3$Builder r0 = new com.tplink.libbaseui.base.utils.TPMaterialDialogV3$Builder
            r0.<init>(r5)
            com.tplink.libbaseui.base.utils.TPMaterialDialogV3$Builder r7 = r0.i(r7)
            com.tplink.iot.robot.mapmanage.view.o r0 = new com.tplink.iot.robot.mapmanage.view.o
            r0.<init>()
            r6 = 2131960531(0x7f1322d3, float:1.9557733E38)
            r2 = 2131100098(0x7f0601c2, float:1.7812568E38)
            com.tplink.libbaseui.base.utils.TPMaterialDialogV3$Builder r6 = r7.n(r6, r2, r0)
            r7 = 2131953833(0x7f1308a9, float:1.9544148E38)
            com.tplink.libbaseui.base.utils.TPMaterialDialogV3$Builder r6 = r6.k(r7, r2, r1)
            r6.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity.xi(int, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yi(RobotMapManageActivity this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Uh().F0(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zi(boolean z11) {
        if (!z11) {
            CommonRenameBottomFragment commonRenameBottomFragment = this.mRenameBottomFragment;
            if (commonRenameBottomFragment != null) {
                commonRenameBottomFragment.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        CommonRenameBottomFragment commonRenameBottomFragmentB = CommonRenameBottomFragment.Companion.b(CommonRenameBottomFragment.INSTANCE, 0, 1, null);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        commonRenameBottomFragmentB.cd(supportFragmentManager, this, Uh().X0().getValue());
        this.mRenameBottomFragment = commonRenameBottomFragmentB;
    }

    @Override // com.tplink.iot.robot.widget.CommonRenameBottomFragment.b
    public void L8(String saveName) {
        kotlin.jvm.internal.j.h(saveName, "saveName");
        Uh().w2(saveName);
    }

    public final void Oh() {
        if (Uh().e2()) {
            Gi();
        } else if (Uh().d2()) {
            Ci();
        } else {
            ri();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        RobotMapManageViewModel robotMapManageViewModelUh = Uh();
        if (robotMapManageViewModelUh.Q1().getValue() != null) {
            robotMapManageViewModelUh.D2(null);
            return;
        }
        Boolean value = robotMapManageViewModelUh.S1().getValue();
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.j.c(value, bool)) {
            ti();
            return;
        }
        if (kotlin.jvm.internal.j.c(robotMapManageViewModelUh.P1().getValue(), bool)) {
            Ai(false);
        } else if (kotlin.jvm.internal.j.c(robotMapManageViewModelUh.Y1().getValue(), bool)) {
            robotMapManageViewModelUh.P2(null);
        } else {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_map_manage_back) {
            RobotMapManageViewModel robotMapManageViewModelUh = Uh();
            if (kotlin.jvm.internal.j.c(robotMapManageViewModelUh.Y1().getValue(), Boolean.TRUE)) {
                robotMapManageViewModelUh.P2(null);
                return;
            } else {
                finish();
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_map_edit_item_room) {
            Uh().E0(RobotMapViewItem.ROOM);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_map_edit_item_exclusion_area) {
            Uh().E0(RobotMapViewItem.VIRTUAL_WALL);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_map_manage_more) {
            if (kotlin.jvm.internal.j.c(Uh().Y1().getValue(), Boolean.TRUE)) {
                Di(view);
                return;
            } else {
                Oh();
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_map_manage_question) {
            RobotAboutMapManagementBottomFragment robotAboutMapManagementBottomFragment = new RobotAboutMapManagementBottomFragment();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            robotAboutMapManagementBottomFragment.cd(supportFragmentManager);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_map_edit_room_split) {
            if (!kotlin.jvm.internal.j.c(Uh().G1().getValue(), Boolean.TRUE)) {
                Ii();
                return;
            } else if (Uh().e2()) {
                pi();
                return;
            } else {
                oi(RobotMapEditOperation.OPERATION_SPLIT_ROOM);
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_map_edit_room_merge) {
            if (!kotlin.jvm.internal.j.c(Uh().G1().getValue(), Boolean.TRUE)) {
                Ii();
                return;
            } else if (Uh().e2()) {
                pi();
                return;
            } else {
                oi(RobotMapEditOperation.OPERATION_MERGE_ROOM);
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_map_edit_room_more) {
            if (kotlin.jvm.internal.j.c(Uh().G1().getValue(), Boolean.TRUE)) {
                oi(RobotMapEditOperation.OPERATION_EDIT_ROOM_INFO);
                return;
            } else {
                Ii();
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_map_edit_virtual_wall) {
            oi(RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_map_edit_exclusion_area) {
            oi(RobotMapEditOperation.OPERATION_EDIT_EXCLUSION_AREA);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_edit_robot_map_cancel) {
            ti();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_edit_robot_map_save) {
            Uh().O0(this.mMapViewContainer, true);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_reverse_robot_map) {
            ni(RobotMapAngle.ANGLE_180);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_anticlockwise_rotate_robot_map) {
            ni(RobotMapAngle.ANGLE_270);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_clockwise_rotate_robot_map) {
            ni(RobotMapAngle.ANGLE_90);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_edit_robot_map_float_btn) {
            Uh().j2(this.mMapViewContainer);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_display_robot_path_switch) {
            Uh().b3();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_map_require_room_tips) {
            RobotMapExceptionBottomFragment robotMapExceptionBottomFragmentA = RobotMapExceptionBottomFragment.INSTANCE.a();
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager2, "supportFragmentManager");
            robotMapExceptionBottomFragmentA.kd(supportFragmentManager2);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_robot_map_manage);
        ActivityRobotMapManageBinding activityRobotMapManageBinding = (ActivityRobotMapManageBinding) contentView;
        activityRobotMapManageBinding.setLifecycleOwner(this);
        activityRobotMapManageBinding.d(this);
        activityRobotMapManageBinding.e(Uh());
        kotlin.jvm.internal.j.g(contentView, "setContentView<ActivityR…el = mViewModel\n        }");
        this.mBinding = activityRobotMapManageBinding;
        initView();
        mi();
        Vh();
        Wh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hi(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qi(View view) {
    }
}
