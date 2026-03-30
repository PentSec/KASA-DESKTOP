package com.tplink.iot.robot.tab;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.FragmentRobotDetailBinding;
import com.tplink.iot.databinding.LayoutRobotCustomTaskBinding;
import com.tplink.iot.databinding.LayoutRobotWholeHomeCleanBinding;
import com.tplink.iot.robot.detail.adapter.RobotErrorStatusListAdapter;
import com.tplink.iot.robot.detail.model.RobotErrorInfo;
import com.tplink.iot.robot.detail.view.RobotDetailActivity;
import com.tplink.iot.robot.setting.view.RobotDoNotDisturbModeActivity;
import com.tplink.iot.robot.setting.view.RobotMaintenanceActivity;
import com.tplink.iot.robot.tab.RobotCloudConnectStateActivity;
import com.tplink.iot.robot.tab.RobotErrorStatusBottomFragment;
import com.tplink.iot.robot.tab.adapter.RobotCustomTaskAdapter;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.robot.widget.RobotFAQBottomFragment;
import com.tplink.iot.robot.widget.RobotIgnorableConfirmDialog;
import com.tplink.iot.robot.widget.RobotMapExceptionBottomFragment;
import com.tplink.iot.view.home.dialog.HomeItemRemoveFragment;
import com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.widget.actionsheet.BottomActionSheet;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.AtBaseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapDoneState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CleanState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CollectDustState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.GotoChargeState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.PauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.StandbyState;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import cu.RobotPromptInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: RobotDetailFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 D2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001EB\u0007¢\u0006\u0004\bC\u0010 J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0002J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0007H\u0014J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\u0006\u0010\u0017\u001a\u00020\u0007J\u0006\u0010\u0018\u001a\u00020\u0007J\b\u0010\u0019\u001a\u00020\u0007H\u0014J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\u0012\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\u000f\u0010\u001f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b#\u0010$J\u0018\u0010'\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0016R\u0018\u0010*\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010,R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010=R\u0016\u0010@\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010,R\u0016\u0010B\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010,¨\u0006F"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotDetailFragment;", "Lcom/tplink/iot/robot/tab/RobotBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotDetailBinding;", "Lcom/tplink/iot/robot/tab/RobotTabDetailViewModel;", "Lua0/e;", "", "pause", "Lpf0/j;", "jh", "Pf", "cg", "If", "ag", "Wf", "lg", "sg", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "oldState", "newState", "Ff", "cd", "onResume", "onPause", "wf", "Bf", "kd", "", "getLayoutId", "Landroid/view/View;", "v", "onClick", "Vf", "()V", "Lcom/tplink/iot/robot/detail/model/RobotErrorInfo;", "errorInfo", "dg", "(Lcom/tplink/iot/robot/detail/model/RobotErrorInfo;)V", "mapNotEmpty", "mapRoomFlag", "v3", "i", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "mCurRobotState", "k", "Z", "isShow", "o", "I", "lastBackgroundResId", "Landroid/animation/ObjectAnimator;", "p", "Landroid/animation/ObjectAnimator;", "stateAnimator", "q", "buildMapAnimator", "r", "curMapRoomFlag", "Lcom/tplink/iot/robot/tab/adapter/RobotCustomTaskAdapter;", "s", "Lcom/tplink/iot/robot/tab/adapter/RobotCustomTaskAdapter;", "customTaskAdapter", "Landroid/view/View;", "viewOffline", "w", "isSupportMap", "x", "firstRequestMap", "<init>", "z", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotDetailFragment extends RobotBaseFragment<FragmentRobotDetailBinding, RobotTabDetailViewModel> implements ua0.e {

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RobotState mCurRobotState;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isShow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int lastBackgroundResId;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private ObjectAnimator stateAnimator;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ObjectAnimator buildMapAnimator;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean curMapRoomFlag;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private RobotCustomTaskAdapter customTaskAdapter;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private View viewOffline;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportMap;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean firstRequestMap;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f48684y = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.tab.RobotDetailFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotDetailFragment$a;", "", "", "deviceId", "deviceIdMD5", "Lcom/tplink/iot/robot/tab/RobotDetailFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotDetailFragment a(String deviceId, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceId, "deviceId");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            RobotDetailFragment robotDetailFragment = new RobotDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putString("device_id", deviceId);
            robotDetailFragment.setArguments(bundle);
            return robotDetailFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/robot/tab/RobotDetailFragment$b", "Lcom/tplink/iot/view/home/dialog/HomeOfflineDeviceActionSheet$a;", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements HomeOfflineDeviceActionSheet.a {
        b() {
        }

        @Override // com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet.a
        public void a() {
            HomeItemRemoveFragment.INSTANCE.a(RobotDetailFragment.this.getDeviceId(), false);
        }
    }

    /* JADX INFO: compiled from: RobotDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/robot/tab/RobotDetailFragment$c", "Lcom/tplink/iot/robot/widget/RobotIgnorableConfirmDialog$b;", "Lpf0/j;", "b", "a", AbstractAuthentication.cancel, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements RobotIgnorableConfirmDialog.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotIgnorableConfirmDialog f48687b;

        c(RobotIgnorableConfirmDialog robotIgnorableConfirmDialog) {
            this.f48687b = robotIgnorableConfirmDialog;
        }

        @Override // com.tplink.iot.robot.widget.RobotIgnorableConfirmDialog.b
        public void a() {
            RobotDetailFragment.this.Vf();
            RobotDetailFragment.this.Yc().p8(true).C();
            this.f48687b.dismiss();
        }

        @Override // com.tplink.iot.robot.widget.RobotIgnorableConfirmDialog.b
        public void b() {
            RobotDetailFragment.this.Yc().p8(true).C();
            this.f48687b.dismiss();
        }

        @Override // com.tplink.iot.robot.widget.RobotIgnorableConfirmDialog.b
        public void cancel() {
            this.f48687b.dismiss();
        }
    }

    public RobotDetailFragment() {
        super(RobotTabDetailViewModel.class);
        this.lastBackgroundResId = -1;
        this.firstRequestMap = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ff(RobotState robotState, RobotState robotState2) {
        if ((robotState instanceof CleanState) && (robotState2 instanceof GotoChargeState)) {
            Yc().j9(5L);
        } else if ((robotState instanceof GotoChargeState) && (robotState2 instanceof AtBaseState)) {
            Yc().j9(2L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void If() {
        RobotTabDetailViewModel robotTabDetailViewModelYc = Yc();
        if (kotlin.jvm.internal.j.c(robotTabDetailViewModelYc.D6().getValue(), Boolean.TRUE)) {
            robotTabDetailViewModelYc.u7(true);
            return;
        }
        List<RobotErrorInfo> value = robotTabDetailViewModelYc.i5().getValue();
        if (value != null) {
            kotlin.jvm.internal.j.g(value, "value");
            RobotErrorInfo robotErrorInfo = (RobotErrorInfo) CollectionsKt___CollectionsKt.N(value);
            if (robotErrorInfo != null) {
                dg(robotErrorInfo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ig(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lf(RobotDetailFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Yc().W9(RobotCleanModeType.StandardType.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean Pf() {
        return r10.d.H0().M0(getDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sf(RobotDetailFragment this$0, View view) {
        ScheduleRule scheduleRule;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        List<ScheduleRule> value = this$0.Yc().H5().getValue();
        if (value == null || (scheduleRule = value.get(0)) == null) {
            return;
        }
        scheduleRule.setCancel(Boolean.TRUE);
        this$0.Yc().u2(scheduleRule);
    }

    private final void Wf() {
        new TPMaterialDialogV3.Builder(getContext()).setMessage(R.string.robot_confirm_start_collect_dust_tips).o(R.string.robot_start_now, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.robot.tab.i0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                RobotDetailFragment.Xf(this.f48836a, view);
            }
        }).k(R.string.common_cancel, R.color.common_iot_light_black, null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xf(RobotDetailFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Yc().z7();
    }

    private final void ag() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        BottomActionSheet.a aVar = new BottomActionSheet.a(contextRequireContext);
        String string = getString(R.string.robot_confirm_finish_clean_tips);
        kotlin.jvm.internal.j.g(string, "getString(R.string.robot…onfirm_finish_clean_tips)");
        BottomActionSheet bottomActionSheetC = aVar.h(string).a(new fz.a(R.string.robot_stop_task_to_goto_charge, R.color.common_iot_main_blue, new View.OnClickListener() { // from class: com.tplink.iot.robot.tab.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotDetailFragment.bg(this.f48840a, view);
            }
        })).d(new fz.a(R.string.common_cancel, R.color.common_iot_main_blue, null)).e(true).c();
        FragmentManager childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.g(childFragmentManager, "childFragmentManager");
        bottomActionSheetC.showSingle(childFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bg(RobotDetailFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Yc().n6().C();
    }

    private final void cg() {
        String string = getString(R.string.robot_pause_cleaning);
        String string2 = getString(R.string.robot_pause_cleaning_tips, 10);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.robot…BOT_MAX_PAUSE_CLEAN_TIME)");
        RobotIgnorableConfirmDialog robotIgnorableConfirmDialog = new RobotIgnorableConfirmDialog(string, string2, getString(R.string.robot_pause_task), null, getString(R.string.robot_pause_cleaning_confirm_and_ignore));
        robotIgnorableConfirmDialog.Jc(new c(robotIgnorableConfirmDialog));
        robotIgnorableConfirmDialog.show(getChildFragmentManager(), "RobotIgnorableConfirmDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void jh(boolean z11) {
        if (!z11) {
            Yc().p8(false).C();
        } else if (Pf()) {
            Yc().p8(true).C();
        } else {
            cg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lg() {
        new TPLongMaterialDialogV2.Builder(requireContext()).setMessage(R.string.robot_map_schedule_require_room_tips).m(R.string.view_details, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.tab.g0
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotDetailFragment.ng(this.f48828a, view);
            }
        }).i(R.string.common_ok, R.color.common_iot_main_blue, null).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ng(RobotDetailFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.sg();
    }

    private final void sg() {
        RobotMapExceptionBottomFragment robotMapExceptionBottomFragmentA = RobotMapExceptionBottomFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "requireActivity().supportFragmentManager");
        robotMapExceptionBottomFragmentA.kd(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void Bf() {
        Yc().c8();
        Yc().d8();
        boolean z11 = false;
        this.isShow = false;
        ObjectAnimator objectAnimator = this.stateAnimator;
        if (objectAnimator == null) {
            kotlin.jvm.internal.j.y("stateAnimator");
            objectAnimator = null;
        }
        objectAnimator.cancel();
        ObjectAnimator objectAnimator2 = this.buildMapAnimator;
        if (!(objectAnimator2 != null && objectAnimator2.isRunning())) {
            ObjectAnimator objectAnimator3 = this.buildMapAnimator;
            if (objectAnimator3 != null && objectAnimator3.isStarted()) {
                z11 = true;
            }
            if (!z11) {
                return;
            }
        }
        ObjectAnimator objectAnimator4 = this.buildMapAnimator;
        if (objectAnimator4 != null) {
            objectAnimator4.cancel();
        }
    }

    public final void Vf() {
        r10.d.H0().c1(getDeviceIdMD5());
    }

    @Override // com.tplink.iot.robot.tab.RobotBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f48684y.clear();
    }

    @Override // com.tplink.iot.robot.tab.RobotBaseFragment
    protected void cd() {
        super.cd();
        FragmentRobotDetailBinding fragmentRobotDetailBindingUc = Uc();
        fragmentRobotDetailBindingUc.setLifecycleOwner(this);
        fragmentRobotDetailBindingUc.d(this);
        fragmentRobotDetailBindingUc.e(Yc());
        LayoutRobotCustomTaskBinding layoutRobotCustomTaskBinding = fragmentRobotDetailBindingUc.Y;
        layoutRobotCustomTaskBinding.setLifecycleOwner(this);
        layoutRobotCustomTaskBinding.d(this);
        layoutRobotCustomTaskBinding.e(Yc());
        LayoutRobotWholeHomeCleanBinding layoutRobotWholeHomeCleanBinding = fragmentRobotDetailBindingUc.V1;
        layoutRobotWholeHomeCleanBinding.setLifecycleOwner(this);
        layoutRobotWholeHomeCleanBinding.d(this);
        layoutRobotWholeHomeCleanBinding.e(Yc());
        layoutRobotWholeHomeCleanBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.tab.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotDetailFragment.Lf(this.f48824a, view);
            }
        });
        fragmentRobotDetailBindingUc.f34185x2.getPaint().setFlags(8);
        fragmentRobotDetailBindingUc.f34174t4.setMovementMethod(LinkMovementMethod.getInstance());
        fragmentRobotDetailBindingUc.f34184x1.d(this);
        fragmentRobotDetailBindingUc.f34184x1.e(Yc());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(fragmentRobotDetailBindingUc.H, AppEnvironment.ALPHA, 1.0f, 0.1f, 1.0f);
        kotlin.jvm.internal.j.g(objectAnimatorOfFloat, "ofFloat(ivRobotState, \"alpha\", 1f, 0.1f, 1f)");
        this.stateAnimator = objectAnimatorOfFloat;
        RobotCustomTaskAdapter robotCustomTaskAdapter = null;
        if (objectAnimatorOfFloat == null) {
            kotlin.jvm.internal.j.y("stateAnimator");
            objectAnimatorOfFloat = null;
        }
        objectAnimatorOfFloat.setDuration(3000L);
        ObjectAnimator objectAnimator = this.stateAnimator;
        if (objectAnimator == null) {
            kotlin.jvm.internal.j.y("stateAnimator");
            objectAnimator = null;
        }
        objectAnimator.setRepeatCount(-1);
        NestedRecyclerView nestedRecyclerView = fragmentRobotDetailBindingUc.f34156i2;
        nestedRecyclerView.setLayoutManager(new LinearLayoutManager(nestedRecyclerView.getContext(), 0, false));
        RobotCustomTaskAdapter robotCustomTaskAdapter2 = new RobotCustomTaskAdapter();
        this.customTaskAdapter = robotCustomTaskAdapter2;
        robotCustomTaskAdapter2.t(new yf0.p<Integer, Integer, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$initViews$1$3$1
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(Integer num, Integer num2) {
                invoke(num.intValue(), num2.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11, int i12) {
                this.this$0.Yc().W9(new RobotCleanModeType.CustomType(i12, i11));
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$initViews$1$3$2
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.Yc().W9(RobotCleanModeType.StandardType.INSTANCE);
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$initViews$1$3$3
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (!this.this$0.curMapRoomFlag) {
                    this.this$0.lg();
                    ra0.b.W(this.this$0.getDeviceIdMD5(), this.this$0);
                } else {
                    if (kotlin.jvm.internal.j.c(this.this$0.Yc().z5().getValue(), Boolean.TRUE)) {
                        this.this$0.lg();
                        return;
                    }
                    RobotDetailActivity.Companion companion = RobotDetailActivity.INSTANCE;
                    Context contextRequireContext = this.this$0.requireContext();
                    kotlin.jvm.internal.j.g(contextRequireContext, "this@RobotDetailFragment.requireContext()");
                    companion.c(contextRequireContext, this.this$0.getDeviceIdMD5(), 0);
                }
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$initViews$1$3$4
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (!this.this$0.curMapRoomFlag) {
                    this.this$0.lg();
                    ra0.b.W(this.this$0.getDeviceIdMD5(), this.this$0);
                } else {
                    if (kotlin.jvm.internal.j.c(this.this$0.Yc().z5().getValue(), Boolean.TRUE)) {
                        this.this$0.lg();
                        return;
                    }
                    RobotDetailActivity.Companion companion = RobotDetailActivity.INSTANCE;
                    Context contextRequireContext = this.this$0.requireContext();
                    kotlin.jvm.internal.j.g(contextRequireContext, "this@RobotDetailFragment.requireContext()");
                    companion.c(contextRequireContext, this.this$0.getDeviceIdMD5(), 1);
                }
            }
        });
        RobotCustomTaskAdapter robotCustomTaskAdapter3 = this.customTaskAdapter;
        if (robotCustomTaskAdapter3 == null) {
            kotlin.jvm.internal.j.y("customTaskAdapter");
        } else {
            robotCustomTaskAdapter = robotCustomTaskAdapter3;
        }
        nestedRecyclerView.setAdapter(robotCustomTaskAdapter);
    }

    public final void dg(RobotErrorInfo errorInfo) {
        kotlin.jvm.internal.j.h(errorInfo, "errorInfo");
        String strH = RobotUtils.f48893a.h(errorInfo.getErrorCode());
        if (strH != null) {
            RobotFAQBottomFragment robotFAQBottomFragmentA = RobotFAQBottomFragment.INSTANCE.a();
            FragmentManager childFragmentManager = getChildFragmentManager();
            kotlin.jvm.internal.j.g(childFragmentManager, "childFragmentManager");
            robotFAQBottomFragmentA.qd(childFragmentManager, strH);
        }
    }

    @Override // com.tplink.iot.robot.tab.RobotBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_detail;
    }

    @Override // com.tplink.iot.robot.tab.RobotBaseFragment
    protected void kd() {
        LiveData<BaseALIoTDevice> liveDataU2 = Yc().U2();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                this.this$0.Uc().f34182w4.setText(com.tplink.iot.Utils.iot.q.f(this.this$0.requireContext(), baseALIoTDevice));
            }
        };
        liveDataU2.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.fh(lVar, obj);
            }
        });
        LiveData<RobotComponent> liveDataZ4 = Yc().Z4();
        final yf0.l<RobotComponent, pf0.j> lVar2 = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent) {
                invoke2(robotComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent robotComponent) {
                if (robotComponent.isSupportMapManagement()) {
                    this.this$0.Yc().l9();
                }
                if (this.this$0.isSupportMap != robotComponent.isSupportMapManagement() && this.this$0.firstRequestMap) {
                    ra0.b.W(this.this$0.getDeviceIdMD5(), this.this$0);
                    this.this$0.firstRequestMap = false;
                }
                this.this$0.isSupportMap = robotComponent.isSupportMapManagement();
            }
        };
        liveDataZ4.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.r0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.gh(lVar2, obj);
            }
        });
        LiveData<RobotState> liveDataB5 = Yc().B5();
        final yf0.l<RobotState, pf0.j> lVar3 = new yf0.l<RobotState, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotState robotState) {
                invoke2(robotState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotState it) {
                RobotDetailFragment robotDetailFragment = this.this$0;
                RobotState robotState = robotDetailFragment.mCurRobotState;
                kotlin.jvm.internal.j.g(it, "it");
                robotDetailFragment.Ff(robotState, it);
                this.this$0.mCurRobotState = it;
                if (!(it instanceof BuildMapState)) {
                    ObjectAnimator objectAnimator = this.this$0.buildMapAnimator;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                        return;
                    }
                    return;
                }
                if (this.this$0.buildMapAnimator == null) {
                    RobotDetailFragment robotDetailFragment2 = this.this$0;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(robotDetailFragment2.Uc().f34160o, AppEnvironment.ALPHA, 1.0f, 0.1f, 1.0f);
                    objectAnimatorOfFloat.setDuration(3000L);
                    objectAnimatorOfFloat.setRepeatCount(-1);
                    robotDetailFragment2.buildMapAnimator = objectAnimatorOfFloat;
                }
                ObjectAnimator objectAnimator2 = this.this$0.buildMapAnimator;
                if (objectAnimator2 != null) {
                    objectAnimator2.start();
                }
            }
        };
        liveDataB5.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.hh(lVar3, obj);
            }
        });
        LiveData<Boolean> liveDataX6 = Yc().x6();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$4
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
                this.this$0.Yc().g7();
            }
        };
        liveDataX6.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.ih(lVar4, obj);
            }
        });
        LiveData<Pair<Integer, Boolean>> liveDataX2 = Yc().X2();
        final yf0.l<Pair<? extends Integer, ? extends Boolean>, pf0.j> lVar5 = new yf0.l<Pair<? extends Integer, ? extends Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Pair<? extends Integer, ? extends Boolean> pair) {
                invoke2((Pair<Integer, Boolean>) pair);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Pair<Integer, Boolean> pair) {
                FragmentRobotDetailBinding fragmentRobotDetailBindingUc = this.this$0.Uc();
                if (!(pair.getFirst().intValue() >= 0)) {
                    fragmentRobotDetailBindingUc = null;
                }
                FragmentRobotDetailBinding fragmentRobotDetailBinding = fragmentRobotDetailBindingUc;
                if (fragmentRobotDetailBinding != null) {
                    fragmentRobotDetailBinding.C4.setBatteryStatus(pair.getFirst().intValue(), pair.getSecond().booleanValue());
                    Log.d("Battery", "subscribeToViewModel: " + pair.getFirst().intValue() + ", " + pair.getSecond().booleanValue());
                }
            }
        };
        liveDataX2.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.tg(lVar5, obj);
            }
        });
        LiveData<RobotPromptInfo> liveDataO3 = Yc().o3();
        final yf0.l<RobotPromptInfo, pf0.j> lVar6 = new yf0.l<RobotPromptInfo, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotPromptInfo robotPromptInfo) {
                invoke2(robotPromptInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotPromptInfo robotPromptInfo) {
                com.tplink.libbaseui.base.utils.f0.I(this.this$0.requireActivity(), robotPromptInfo.getPromptInfo());
            }
        };
        liveDataO3.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.vg(lVar6, obj);
            }
        });
        LiveData<RobotBaseDeviceInfo> liveDataN4 = Yc().N4();
        final yf0.l<RobotBaseDeviceInfo, pf0.j> lVar7 = new yf0.l<RobotBaseDeviceInfo, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                invoke2(robotBaseDeviceInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                if (robotBaseDeviceInfo == null || !this.this$0.isShow) {
                    return;
                }
                robotBaseDeviceInfo.addCheckedErrorStatus(robotBaseDeviceInfo.getErrorStatusList());
            }
        };
        liveDataN4.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.yg(lVar7, obj);
            }
        });
        LiveData<String> liveDataI4 = Yc().I4();
        final yf0.l<String, pf0.j> lVar8 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$8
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
                FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
                kotlin.jvm.internal.j.g(it, "it");
                RobotUtils.z(robotUtils, fragmentActivityRequireActivity, it, false, 4, null);
            }
        };
        liveDataI4.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.zg(lVar8, obj);
            }
        });
        LiveData<String> liveDataH4 = Yc().H4();
        final yf0.l<String, pf0.j> lVar9 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$9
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
                FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
                kotlin.jvm.internal.j.g(it, "it");
                robotUtils.w(fragmentActivityRequireActivity, it);
            }
        };
        liveDataH4.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.Hg(lVar9, obj);
            }
        });
        LiveData<Boolean> liveDataA6 = Yc().a6();
        final yf0.l<Boolean, pf0.j> lVar10 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$10

            /* JADX INFO: compiled from: RobotDetailFragment.kt */
            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/tab/RobotDetailFragment$subscribeToViewModel$10$a", "Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter$a;", "", FirebaseAnalytics.Param.INDEX, "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a implements RobotErrorStatusListAdapter.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ RobotDetailFragment f48688a;

                a(RobotDetailFragment robotDetailFragment) {
                    this.f48688a = robotDetailFragment;
                }

                @Override // com.tplink.iot.robot.detail.adapter.RobotErrorStatusListAdapter.a
                public void a(int i11) {
                    RobotErrorInfo robotErrorInfo;
                    List<RobotErrorInfo> value = this.f48688a.Yc().i5().getValue();
                    if (value == null || (robotErrorInfo = (RobotErrorInfo) CollectionsKt___CollectionsKt.O(value, i11)) == null) {
                        return;
                    }
                    this.f48688a.dg(robotErrorInfo);
                }

                @Override // com.tplink.iot.robot.detail.adapter.RobotErrorStatusListAdapter.a
                public void b(int i11) {
                    this.f48688a.Yc().K2(i11);
                }
            }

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
                    ArrayList<RobotErrorInfo> arrayList = new ArrayList<>();
                    List<RobotErrorInfo> value = this.this$0.Yc().i5().getValue();
                    if (!(value == null || value.isEmpty())) {
                        List<RobotErrorInfo> value2 = this.this$0.Yc().i5().getValue();
                        kotlin.jvm.internal.j.e(value2);
                        arrayList.addAll(value2);
                    }
                    RobotErrorStatusBottomFragment.a aVar = RobotErrorStatusBottomFragment.f48689q;
                    String string = this.this$0.getString(R.string.robot_error_status_alert, Integer.valueOf(arrayList.size()));
                    a aVar2 = new a(this.this$0);
                    final RobotDetailFragment robotDetailFragment = this.this$0;
                    RobotErrorStatusBottomFragment robotErrorStatusBottomFragmentA = aVar.a(string, arrayList, aVar2, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$10.2
                        {
                            super(0);
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            robotDetailFragment.Yc().u7(false);
                        }
                    });
                    FragmentManager supportFragmentManager = this.this$0.requireActivity().getSupportFragmentManager();
                    kotlin.jvm.internal.j.g(supportFragmentManager, "this@RobotDetailFragment…().supportFragmentManager");
                    robotErrorStatusBottomFragmentA.sd(supportFragmentManager);
                }
            }
        };
        liveDataA6.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.Ig(lVar10, obj);
            }
        });
        LiveData<Integer> liveDataJ4 = Yc().J4();
        final yf0.l<Integer, pf0.j> lVar11 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$11
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                com.tplink.libbaseui.base.utils.f0.C(this.this$0.requireActivity(), "Operation Failed: " + num);
            }
        };
        liveDataJ4.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.Jg(lVar11, obj);
            }
        });
        LiveData<Integer> liveDataI9 = Yc().i9();
        final yf0.l<Integer, pf0.j> lVar12 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$12
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                int i11 = this.this$0.lastBackgroundResId;
                if (it == null || i11 != it.intValue()) {
                    FragmentActivity activity = this.this$0.getActivity();
                    kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.view.main.MainActivity");
                    kotlin.jvm.internal.j.g(it, "it");
                    ((MainActivity) activity).Wh(it.intValue());
                }
                this.this$0.lastBackgroundResId = it.intValue();
            }
        };
        liveDataI9.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.Lg(lVar12, obj);
            }
        });
        LiveData<Boolean> liveDataJ6 = Yc().j6();
        final RobotDetailFragment$subscribeToViewModel$13 robotDetailFragment$subscribeToViewModel$13 = new RobotDetailFragment$subscribeToViewModel$13(this);
        liveDataJ6.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.Pg(robotDetailFragment$subscribeToViewModel$13, obj);
            }
        });
        MediatorLiveData<Drawable> mediatorLiveDataP9 = Yc().p9();
        final yf0.l<Drawable, pf0.j> lVar13 = new yf0.l<Drawable, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$14
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Drawable drawable) {
                invoke2(drawable);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Drawable drawable) {
                this.this$0.Uc().Y.f37886a.setImageDrawable(drawable);
            }
        };
        mediatorLiveDataP9.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.n0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.ah(lVar13, obj);
            }
        });
        MediatorLiveData<String> mediatorLiveDataR9 = Yc().r9();
        final yf0.l<String, pf0.j> lVar14 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$15
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                this.this$0.Uc().Y.f37888c.setText(str);
            }
        };
        mediatorLiveDataR9.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.o0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.ch(lVar14, obj);
            }
        });
        LiveData<List<CustomCleanRuleInfo>> liveDataJ3 = Yc().j3();
        final yf0.l<List<? extends CustomCleanRuleInfo>, pf0.j> lVar15 = new yf0.l<List<? extends CustomCleanRuleInfo>, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$16
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends CustomCleanRuleInfo> list) {
                invoke2((List<CustomCleanRuleInfo>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CustomCleanRuleInfo> list) {
                RobotCustomTaskAdapter robotCustomTaskAdapter = this.this$0.customTaskAdapter;
                if (robotCustomTaskAdapter == null) {
                    kotlin.jvm.internal.j.y("customTaskAdapter");
                    robotCustomTaskAdapter = null;
                }
                robotCustomTaskAdapter.s(list);
            }
        };
        liveDataJ3.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.p0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.dh(lVar15, obj);
            }
        });
        LiveData<Boolean> liveDataS9 = Yc().s9();
        final yf0.l<Boolean, pf0.j> lVar16 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment$subscribeToViewModel$17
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
                TextView textView;
                if (!this.this$0.Uc().D4.isInflated()) {
                    RobotDetailFragment robotDetailFragment = this.this$0;
                    ViewStub viewStub = robotDetailFragment.Uc().D4.getViewStub();
                    robotDetailFragment.viewOffline = viewStub != null ? viewStub.inflate() : null;
                    View view = this.this$0.viewOffline;
                    if (view != null && (textView = (TextView) view.findViewById(R.id.tv_view_detail)) != null) {
                        textView.setOnClickListener(this.this$0);
                    }
                }
                View view2 = this.this$0.viewOffline;
                if (view2 == null) {
                    return;
                }
                kotlin.jvm.internal.j.g(it, "it");
                view2.setVisibility(it.booleanValue() ? 0 : 8);
            }
        };
        liveDataS9.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailFragment.eh(lVar16, obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = Uc().X.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            RobotDetailActivity.Companion companion = RobotDetailActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
            RobotDetailActivity.Companion.b(companion, contextRequireContext, getDeviceIdMD5(), false, 4, null);
            return;
        }
        int id3 = Uc().V1.f38012b.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            Yc().W9(RobotCleanModeType.StandardType.INSTANCE);
            return;
        }
        int id4 = Uc().Y.getRoot().getId();
        if (numValueOf != null && numValueOf.intValue() == id4) {
            RobotState robotState = this.mCurRobotState;
            if (robotState instanceof StandbyState) {
                Yc().n6().C();
                return;
            }
            if (!(robotState instanceof AtBaseState)) {
                if (robotState instanceof CollectDustState) {
                    Yc().X7();
                    return;
                }
                return;
            } else {
                if (kotlin.jvm.internal.j.c(Yc().E6().getValue(), Boolean.TRUE)) {
                    Wf();
                    return;
                }
                RobotUtils robotUtils = RobotUtils.f48893a;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
                String string = getString(R.string.robot_already_in_charge_tips);
                kotlin.jvm.internal.j.g(string, "getString(R.string.robot_already_in_charge_tips)");
                RobotUtils.z(robotUtils, fragmentActivityRequireActivity, string, false, 4, null);
                return;
            }
        }
        int id5 = Uc().f34154i.getId();
        if (numValueOf != null && numValueOf.intValue() == id5) {
            RobotState robotState2 = this.mCurRobotState;
            if (robotState2 instanceof CleanState ? true : robotState2 instanceof BuildMapState) {
                jh(true);
                return;
            }
            if (robotState2 instanceof StandbyState ? true : robotState2 instanceof BuildMapDoneState) {
                Yc().W9(RobotCleanModeType.StandardType.INSTANCE);
                return;
            }
            if (robotState2 instanceof GotoChargeState ? true : robotState2 instanceof AtBaseState) {
                if (Yc().w6() && Yc().H6()) {
                    jh(false);
                    return;
                } else {
                    Yc().W9(RobotCleanModeType.StandardType.INSTANCE);
                    return;
                }
            }
            if (robotState2 instanceof PauseState) {
                jh(false);
                return;
            } else {
                if (robotState2 instanceof CollectDustState) {
                    com.tplink.libbaseui.base.utils.f0.I(getActivity(), getString(R.string.robot_clean_after_collect_dust_done_tips));
                    return;
                }
                return;
            }
        }
        int id6 = Uc().f34185x2.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            ag();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_view_detail) {
            HomeOfflineDeviceActionSheet homeOfflineDeviceActionSheetA = HomeOfflineDeviceActionSheet.INSTANCE.a(getDeviceIdMD5());
            homeOfflineDeviceActionSheetA.sd(new b());
            FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "requireActivity().supportFragmentManager");
            homeOfflineDeviceActionSheetA.showSingle(supportFragmentManager);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_error_info) {
            If();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_error_status_close) {
            Yc().K2(0);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_local_only) {
            RobotCloudConnectStateActivity.Companion companion2 = RobotCloudConnectStateActivity.INSTANCE;
            Context contextRequireContext2 = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext2, "requireContext()");
            companion2.a(contextRequireContext2, getDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_do_not_disturb_info) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                RobotDoNotDisturbModeActivity.INSTANCE.a(activity, getDeviceIdMD5());
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_do_not_disturb_status_close) {
            Yc().J2();
            r10.d.H0().d2(getDeviceIdMD5(), false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_cancel_cleaning) {
            Context contextRequireContext3 = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext3, "requireContext()");
            BottomActionSheet.a aVar = new BottomActionSheet.a(contextRequireContext3);
            String string2 = getString(R.string.robot_schedule_cancel_confirm);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.robot_schedule_cancel_confirm)");
            BottomActionSheet bottomActionSheetC = aVar.h(string2).a(new fz.a(R.string.action_yes, R.color.common_iot_main_blue, new View.OnClickListener() { // from class: com.tplink.iot.robot.tab.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RobotDetailFragment.Sf(this.f48883a, view2);
                }
            })).d(new fz.a(R.string.action_no, R.color.common_iot_main_blue, null)).e(false).f(false).c();
            FragmentManager childFragmentManager = getChildFragmentManager();
            kotlin.jvm.internal.j.g(childFragmentManager, "childFragmentManager");
            bottomActionSheetC.showSingle(childFragmentManager);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_maintenance_info) {
            RobotMaintenanceActivity.Companion companion3 = RobotMaintenanceActivity.INSTANCE;
            Context contextRequireContext4 = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext4, "requireContext()");
            companion3.a(contextRequireContext4, getDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_maintenance_close) {
            Yc().L2();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_pause_mapping) {
            final boolean z11 = Yc().B5().getValue() instanceof BuildMapState;
            if (!z11) {
                Yc().l8(z11);
                return;
            }
            Context contextRequireContext5 = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext5, "requireContext()");
            RobotUtils.t(contextRequireContext5, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment.onClick.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    RobotDetailFragment.this.Yc().l8(z11);
                }
            });
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_stop_mapping) {
            RobotUtils robotUtils2 = RobotUtils.f48893a;
            Context contextRequireContext6 = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext6, "requireContext()");
            robotUtils2.r(contextRequireContext6, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotDetailFragment.onClick.4
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    RobotDetailFragment.this.Yc().M7();
                }
            });
        }
    }

    @Override // com.tplink.iot.robot.tab.RobotBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Bf();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        wf();
    }

    @Override // ua0.e
    public void v3(boolean z11, boolean z12) {
        Yc().q7(Boolean.valueOf(z11));
        this.curMapRoomFlag = z12;
    }

    public final void wf() {
        MainActivity mainActivity = (MainActivity) getActivity();
        ObjectAnimator objectAnimator = null;
        RobotFragment robotFragmentWh = mainActivity != null ? mainActivity.wh() : null;
        if (robotFragmentWh == null || robotFragmentWh.isHidden()) {
            return;
        }
        RobotTabDetailViewModel robotTabDetailViewModelYc = Yc();
        robotTabDetailViewModelYc.T9();
        robotTabDetailViewModelYc.I7();
        robotTabDetailViewModelYc.K7();
        robotTabDetailViewModelYc.F7();
        robotTabDetailViewModelYc.k7(false);
        ra0.b.W(getDeviceIdMD5(), this);
        this.isShow = true;
        ObjectAnimator objectAnimator2 = this.stateAnimator;
        if (objectAnimator2 == null) {
            kotlin.jvm.internal.j.y("stateAnimator");
        } else {
            objectAnimator = objectAnimator2;
        }
        objectAnimator.start();
    }
}
