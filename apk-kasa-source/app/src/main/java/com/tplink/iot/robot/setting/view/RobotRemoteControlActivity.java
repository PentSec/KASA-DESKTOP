package com.tplink.iot.robot.setting.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.ActivityRobotRemoteControlBinding;
import com.tplink.iot.robot.detail.model.RobotCleanConfigType;
import com.tplink.iot.robot.detail.view.RobotDetailActivity;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.view.RobotRemoteControlActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.robot.widget.RobotCleaningSettingBottomFragment;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.robot.widget.remotecontrol.ButtonsWithoutDownControlView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.AtBaseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CleanState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.PauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotRemoteControlActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 S2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001TB\u0007¢\u0006\u0004\bR\u0010'J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002J\b\u0010\u0016\u001a\u00020\bH\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\u0012\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u001b\u001a\u00020\bH\u0014J\b\u0010\u001c\u001a\u00020\bH\u0014J\b\u0010\u001d\u001a\u00020\bH\u0014J\b\u0010\u001e\u001a\u00020\bH\u0014J\b\u0010\u001f\u001a\u00020\bH\u0014J\b\u0010 \u001a\u00020\bH\u0014J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\u0012\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016J\u000f\u0010&\u001a\u00020\bH\u0000¢\u0006\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010)R\u0016\u00108\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010)R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010)R\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR#\u0010M\u001a\n J*\u0004\u0018\u00010I0I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010E\u001a\u0004\bK\u0010LR\u0016\u0010O\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010)R\u0016\u0010Q\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010)¨\u0006U"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotRemoteControlActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotRemoteControlBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotRemoteControlViewModel;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/robot/widget/remotecontrol/ButtonsWithoutDownControlView$b;", "", "errorCode", "Lpf0/j;", "ii", "ji", "ai", "pi", "", "status", "ci", "", FirebaseAnalytics.Param.CONTENT, "gi", "ki", "di", "li", "oi", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initView", "initDataBinding", "loadData", "onStop", "onDestroy", "subscribeToViewModel", "Y0", "Z1", "Landroid/view/View;", "v", "onClick", "Xh", "()V", "e", "Z", "cleaningInProgress", "f", "showingDialog", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "g", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "currentState", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "i", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "robotCleanConfig", "k", "isSupportMop", "o", "mopEquipped", "Lcom/tplink/iot/robot/widget/RobotCleaningSettingBottomFragment;", "p", "Lcom/tplink/iot/robot/widget/RobotCleaningSettingBottomFragment;", "cleaningSettingBottomFragment", "Lio/reactivex/disposables/b;", "q", "Lio/reactivex/disposables/b;", "mReactiveNetworkDisposable", "r", "startAnimation", "Landroid/animation/AnimatorSet;", "s", "Lpf0/f;", "Yh", "()Landroid/animation/AnimatorSet;", "animatorSet", "Landroid/animation/ObjectAnimator;", "kotlin.jvm.PlatformType", "Zh", "()Landroid/animation/ObjectAnimator;", "leaveDockAnimator", "w", "isInLeaveDockState", "x", "isHttpsTMPAvailable", "<init>", "z", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotRemoteControlActivity extends RobotBaseSettingsActivity<ActivityRobotRemoteControlBinding, RobotRemoteControlViewModel> implements View.OnClickListener, ButtonsWithoutDownControlView.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean cleaningInProgress;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean showingDialog;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private RobotState currentState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RobotCleanConfig robotCleanConfig;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportMop;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mopEquipped;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private RobotCleaningSettingBottomFragment cleaningSettingBottomFragment;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mReactiveNetworkDisposable;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean startAnimation;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f animatorSet;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f leaveDockAnimator;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean isInLeaveDockState;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isHttpsTMPAvailable;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f48102y = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotRemoteControlActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotRemoteControlActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "", "DIRECTION_BOTTOM", "I", "DIRECTION_LEFT", "DIRECTION_RIGHT", "DIRECTION_STOP", "DIRECTION_TOP", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotRemoteControlActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotRemoteControlActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/robot/setting/view/RobotRemoteControlActivity$b", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "Lcom/tplink/iot/robot/detail/model/RobotCleanConfigType;", "configType", "", "configValue", "Lpf0/j;", "C2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "ba", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RobotMapCleanConfigView.a {
        b() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void C2(RobotCleanConfigType configType, int i11) {
            kotlin.jvm.internal.j.h(configType, "configType");
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void ba(RobotCleanConfig cleanConfig) {
            kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
            RobotRemoteControlActivity.Ih(RobotRemoteControlActivity.this).W0(cleanConfig, RobotCleanConfigParams.TYPE_GLOBAL);
        }
    }

    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t¸\u0006\n"}, d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lpf0/j;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release", "androidx/core/animation/AnimatorKt$doOnCancel$$inlined$addListener$default$1"}, k = 1, mv = {1, 7, 1})
    public static final class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
            RobotRemoteControlActivity.Bh(RobotRemoteControlActivity.this).f29330f.setScaleX(1.0f);
            RobotRemoteControlActivity.Bh(RobotRemoteControlActivity.this).f29330f.setScaleY(1.0f);
            RobotRemoteControlActivity.Bh(RobotRemoteControlActivity.this).f29331g.setAlpha(0.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity$subscribeToViewModel$12, reason: invalid class name */
    /* JADX INFO: compiled from: RobotRemoteControlActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Long;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass12 extends Lambda implements yf0.l<Long, pf0.j> {
        AnonymousClass12() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(RobotRemoteControlActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.Zh().cancel();
            this$0.isInLeaveDockState = false;
            this$0.ji();
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
            invoke2(l11);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Long it) {
            if ((it != null && it.longValue() == 0) || RobotRemoteControlActivity.this.isInLeaveDockState) {
                return;
            }
            RobotRemoteControlActivity.this.isInLeaveDockState = true;
            RobotRemoteControlActivity.Bh(RobotRemoteControlActivity.this).d(1);
            RobotRemoteControlActivity.this.Zh().start();
            com.tplink.libbaseui.base.core.r rVar = ((BaseActivity) RobotRemoteControlActivity.this).mHandler;
            final RobotRemoteControlActivity robotRemoteControlActivity = RobotRemoteControlActivity.this;
            Runnable runnable = new Runnable() { // from class: com.tplink.iot.robot.setting.view.f2
                @Override // java.lang.Runnable
                public final void run() {
                    RobotRemoteControlActivity.AnonymousClass12.b(robotRemoteControlActivity);
                }
            };
            kotlin.jvm.internal.j.g(it, "it");
            rVar.postDelayed(runnable, it.longValue());
        }
    }

    public RobotRemoteControlActivity() {
        super(RobotRemoteControlViewModel.class);
        this.cleaningInProgress = true;
        this.robotCleanConfig = new RobotCleanConfig(0, 0, 0, null, 15, null);
        this.isSupportMop = true;
        this.mopEquipped = true;
        this.animatorSet = kotlin.b.b(new yf0.a<AnimatorSet>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity$animatorSet$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final AnimatorSet invoke() {
                return new AnimatorSet();
            }
        });
        this.leaveDockAnimator = kotlin.b.b(new yf0.a<ObjectAnimator>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity$leaveDockAnimator$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ObjectAnimator invoke() {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(RobotRemoteControlActivity.Bh(this.this$0).f29329e, "rotation", 0.0f, 360.0f);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setDuration(1000L);
                return objectAnimatorOfFloat;
            }
        });
        this.isHttpsTMPAvailable = true;
    }

    public static final /* synthetic */ ActivityRobotRemoteControlBinding Bh(RobotRemoteControlActivity robotRemoteControlActivity) {
        return robotRemoteControlActivity.eh();
    }

    public static final /* synthetic */ RobotRemoteControlViewModel Ih(RobotRemoteControlActivity robotRemoteControlActivity) {
        return robotRemoteControlActivity.gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnimatorSet Yh() {
        return (AnimatorSet) this.animatorSet.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ObjectAnimator Zh() {
        return (ObjectAnimator) this.leaveDockAnimator.getValue();
    }

    private final void ai() {
        ze0.q<o1.a> qVarO0 = o1.d.a(AppContext.f64084c).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<o1.a, pf0.j> lVar = new yf0.l<o1.a, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity$initNetworkStateListener$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(o1.a aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(o1.a aVar) {
                RobotRemoteControlActivity.Ih(this.this$0).B2();
            }
        };
        this.mReactiveNetworkDisposable = qVarO0.G(new df0.g() { // from class: com.tplink.iot.robot.setting.view.u1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotRemoteControlActivity.bi(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ci(boolean z11) {
        eh().f29337r.setChecked(z11);
        gh().U2(z11);
    }

    private final void di() {
        new TPLongMaterialDialogV2.Builder(this).setMessage(R.string.robot_confirm_finish_clean_tips).l(R.string.robot_stop_task_to_goto_charge, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.setting.view.n1
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotRemoteControlActivity.ei(this.f48184a, view);
            }
        }).j(R.string.common_cancel, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.setting.view.w1
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotRemoteControlActivity.fi(view);
            }
        }).setCancelable(true).c(true).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ei(RobotRemoteControlActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().N2();
    }

    private final void gi(String str) {
        if (this.showingDialog) {
            return;
        }
        this.showingDialog = true;
        new TPMaterialDialogV3.Builder(this).i(str).o(R.string.common_ok, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.robot.setting.view.v1
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                RobotRemoteControlActivity.hi(this.f48355a, view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hi(RobotRemoteControlActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.showingDialog = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ii(int i11) {
        switch (i11) {
            case -3008:
                String string = getString(R.string.robot_power_switch_turn_off);
                kotlin.jvm.internal.j.g(string, "getString(R.string.robot_power_switch_turn_off)");
                gi(string);
                break;
            case -3007:
                SwitchCompat switchCompat = eh().f29337r;
                if ((switchCompat.isChecked() ? switchCompat : null) != null) {
                    ci(false);
                    String string2 = getString(R.string.robot_something_wrong);
                    kotlin.jvm.internal.j.g(string2, "getString(R.string.robot_something_wrong)");
                    gi(string2);
                }
                break;
            case -3006:
                String string3 = getString(R.string.robot_something_wrong);
                kotlin.jvm.internal.j.g(string3, "getString(R.string.robot_something_wrong)");
                gi(string3);
                break;
            case -3005:
                String string4 = getString(R.string.robot_operation_start_clean_failed_upgrading);
                kotlin.jvm.internal.j.g(string4, "getString(R.string.robot…t_clean_failed_upgrading)");
                gi(string4);
                break;
            case -3004:
            case -3002:
            default:
                com.tplink.iot.Utils.extension.l.F(this, null, 1, null);
                break;
            case -3003:
                String string5 = getString(R.string.robot_operation_start_clean_failed_emptying);
                kotlin.jvm.internal.j.g(string5, "getString(R.string.robot…rt_clean_failed_emptying)");
                ki(string5);
                break;
            case -3001:
                String string6 = getString(R.string.robot_operation_start_clean_failed_low_battery);
                kotlin.jvm.internal.j.g(string6, "getString(R.string.robot…clean_failed_low_battery)");
                ki(string6);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ji() {
        eh().d(this.isInLeaveDockState ? 1 : this.currentState instanceof AtBaseState ? 0 : 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ki(String str) {
        RobotUtils.z(RobotUtils.f48893a, this, str, false, 4, null);
    }

    private final void li() {
        new TPLongMaterialDialogV2.Builder(this).setMessage(R.string.robot_start_spot_cleaning_tips).l(R.string.robot_start_spot_cleaning, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.setting.view.x1
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotRemoteControlActivity.mi(this.f48362a, view);
            }
        }).j(R.string.robot_continue_clean, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.setting.view.y1
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotRemoteControlActivity.ni(view);
            }
        }).setCancelable(true).c(true).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mi(RobotRemoteControlActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().c3();
    }

    private final void oi() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(eh().f29330f, "scaleX", 1.0f, 0.55f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(eh().f29330f, "scaleY", 1.0f, 0.55f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(eh().f29331g, AppEnvironment.ALPHA, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(eh().f29331g, AppEnvironment.ALPHA, 1.0f, 0.4f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat3.setDuration(50L);
        objectAnimatorOfFloat4.setDuration(4000L);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        Yh().play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).before(objectAnimatorOfFloat4);
        Yh().addListener(new c());
        Yh().start();
    }

    private final void pi() {
        io.reactivex.disposables.b bVar = this.mReactiveNetworkDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
        this.mReactiveNetworkDisposable = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ri(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void si(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ti(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ui(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void Xh() {
        int clickedArea = eh().f29326b.getClickedArea();
        gh().d2(clickedArea != 0 ? clickedArea != 1 ? clickedArea != 2 ? clickedArea != 3 ? 4 : 0 : 2 : 1 : 3);
        if (this.startAnimation) {
            return;
        }
        this.startAnimation = true;
        oi();
    }

    @Override // com.tplink.iot.robot.widget.remotecontrol.ButtonsWithoutDownControlView.b
    public void Y0() {
        if (this.isHttpsTMPAvailable) {
            Xh();
        } else {
            com.tplink.libbaseui.base.utils.h0.a(this, 100L);
        }
    }

    @Override // com.tplink.iot.robot.widget.remotecontrol.ButtonsWithoutDownControlView.b
    public void Z1() {
        if (this.isHttpsTMPAvailable) {
            gh().d2(4);
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_remote_control;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        eh().e(this);
        eh().f(gh());
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        eh().f29326b.setOnLongPressListener(this);
        this.isHttpsTMPAvailable = gh().J2();
        eh().d(2);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        super.loadData();
        gh().o2();
        gh().c0(RobotCleanConfigParams.TYPE_GLOBAL);
        gh().S2();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = eh().f29334o.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            if ((this.currentState instanceof AtBaseState) && !gh().K2()) {
                new TPMaterialDialogV3.Builder(this).setMessage(R.string.robot_start_spot_clean_at_base_tips).m(R.string.common_ok).show();
                return;
            }
            RobotState robotState = this.currentState;
            if ((robotState instanceof CleanState) || (robotState instanceof BuildMapState) || (robotState instanceof PauseState)) {
                li();
                return;
            } else {
                gh().c3();
                return;
            }
        }
        int id3 = eh().f29333k.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            RobotState robotState2 = this.currentState;
            if (robotState2 instanceof CleanState ? true : robotState2 instanceof BuildMapState ? true : robotState2 instanceof PauseState) {
                di();
                return;
            }
            if (!(robotState2 instanceof AtBaseState)) {
                gh().N2();
                return;
            }
            RobotUtils robotUtils = RobotUtils.f48893a;
            String string = getString(R.string.robot_already_in_charge_tips);
            kotlin.jvm.internal.j.g(string, "getString(R.string.robot_already_in_charge_tips)");
            RobotUtils.z(robotUtils, this, string, false, 4, null);
            return;
        }
        int id4 = eh().f29328d.getId();
        if (numValueOf != null && numValueOf.intValue() == id4) {
            if (!this.isHttpsTMPAvailable) {
                com.tplink.libbaseui.base.utils.h0.a(this, 100L);
                return;
            }
            RobotCleaningSettingBottomFragment robotCleaningSettingBottomFragmentB = RobotCleaningSettingBottomFragment.Companion.b(RobotCleaningSettingBottomFragment.INSTANCE, this.robotCleanConfig, this.isSupportMop, this.mopEquipped, null, 8, null);
            robotCleaningSettingBottomFragmentB.kd(new b());
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            robotCleaningSettingBottomFragmentB.rd(supportFragmentManager);
            this.cleaningSettingBottomFragment = robotCleaningSettingBottomFragmentB;
            return;
        }
        int id5 = eh().f29332i.getId();
        if (numValueOf != null && numValueOf.intValue() == id5) {
            if (this.isHttpsTMPAvailable) {
                ci(!eh().f29337r.isChecked());
            }
            com.tplink.libbaseui.base.utils.h0.a(this, 100L);
        } else {
            int id6 = eh().f29325a.getId();
            if (numValueOf != null && numValueOf.intValue() == id6) {
                gh().E2();
            }
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ai();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Yh().cancel();
        this.mHandler.removeCallbacksAndMessages(null);
        pi();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        RobotRemoteControlViewModel robotRemoteControlViewModelGh = gh();
        robotRemoteControlViewModelGh.h3();
        robotRemoteControlViewModelGh.m2();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<p20.a<Integer>> liveDataN2 = gh().n2();
        final yf0.l<p20.a<Integer>, pf0.j> lVar = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                Integer numA;
                int iIntValue;
                if (aVar == null || (numA = aVar.a()) == null || (iIntValue = numA.intValue()) == 0) {
                    return;
                }
                RobotRemoteControlActivity.this.ii(iIntValue);
            }
        };
        liveDataN2.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.z1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        LiveData<p20.a<Integer>> liveDataZ2 = gh().z2();
        final yf0.l<p20.a<Integer>, pf0.j> lVar2 = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                Integer numA;
                if (aVar == null || (numA = aVar.a()) == null) {
                    return;
                }
                int iIntValue = numA.intValue();
                if (iIntValue == -3001) {
                    RobotRemoteControlActivity robotRemoteControlActivity = RobotRemoteControlActivity.this;
                    String string = robotRemoteControlActivity.getString(R.string.robot_operation_start_clean_failed_low_battery);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.robot…clean_failed_low_battery)");
                    robotRemoteControlActivity.ki(string);
                    return;
                }
                if (iIntValue != 0) {
                    RobotRemoteControlActivity.this.ii(iIntValue);
                    return;
                }
                RobotDetailActivity.Companion companion = RobotDetailActivity.INSTANCE;
                RobotRemoteControlActivity robotRemoteControlActivity2 = RobotRemoteControlActivity.this;
                RobotDetailActivity.Companion.b(companion, robotRemoteControlActivity2, robotRemoteControlActivity2.getDeviceIdMD5(), false, 4, null);
            }
        };
        liveDataZ2.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.c2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.ti(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataY2 = gh().y2();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean result) {
                kotlin.jvm.internal.j.g(result, "result");
                if (!result.booleanValue()) {
                    com.tplink.iot.Utils.extension.l.F(RobotRemoteControlActivity.this, null, 1, null);
                    return;
                }
                RobotDetailActivity.Companion companion = RobotDetailActivity.INSTANCE;
                RobotRemoteControlActivity robotRemoteControlActivity = RobotRemoteControlActivity.this;
                RobotDetailActivity.Companion.b(companion, robotRemoteControlActivity, robotRemoteControlActivity.getDeviceIdMD5(), false, 4, null);
            }
        };
        liveDataY2.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.d2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.ui(lVar3, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataT2 = gh().t2();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar4 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                Boolean boolA;
                if (aVar == null || (boolA = aVar.a()) == null) {
                    return;
                }
                boolean zBooleanValue = boolA.booleanValue();
                RobotRemoteControlActivity.Bh(RobotRemoteControlActivity.this).f29337r.setChecked(zBooleanValue);
                AppCompatImageView appCompatImageView = RobotRemoteControlActivity.Bh(RobotRemoteControlActivity.this).f29328d;
                kotlin.jvm.internal.j.g(appCompatImageView, "binding.ivCleanSettings");
                appCompatImageView.setVisibility(zBooleanValue ? 0 : 8);
            }
        };
        liveDataT2.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.e2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.vi(lVar4, obj);
            }
        });
        LiveData<RobotState> liveDataD0 = gh().D0();
        final yf0.l<RobotState, pf0.j> lVar5 = new yf0.l<RobotState, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity.subscribeToViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotState robotState) {
                invoke2(robotState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotState robotState) {
                RobotRemoteControlActivity.this.currentState = robotState;
                if ((RobotRemoteControlActivity.this.currentState instanceof AtBaseState) && RobotRemoteControlActivity.this.Yh().isRunning()) {
                    RobotRemoteControlActivity.this.startAnimation = false;
                    RobotRemoteControlActivity.this.Yh().cancel();
                }
                RobotRemoteControlActivity.this.ji();
            }
        };
        liveDataD0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.o1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.subscribeToViewModel$lambda$5(lVar5, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataA2 = gh().A2();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar6 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity.subscribeToViewModel.6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                Boolean boolA;
                if (aVar == null || (boolA = aVar.a()) == null) {
                    return;
                }
                if (!boolA.booleanValue()) {
                    com.tplink.iot.Utils.extension.l.F(RobotRemoteControlActivity.this, null, 1, null);
                } else {
                    RobotRemoteControlActivity.this.cleaningInProgress = false;
                    RobotRemoteControlActivity.this.showingDialog = false;
                }
            }
        };
        liveDataA2.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.p1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.wi(lVar6, obj);
            }
        });
        LiveData<RobotCleanConfig> liveDataU2 = gh().u2();
        final yf0.l<RobotCleanConfig, pf0.j> lVar7 = new yf0.l<RobotCleanConfig, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity.subscribeToViewModel.7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotCleanConfig robotCleanConfig) {
                invoke2(robotCleanConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotCleanConfig it) {
                RobotRemoteControlActivity robotRemoteControlActivity = RobotRemoteControlActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                robotRemoteControlActivity.robotCleanConfig = it;
                RobotCleaningSettingBottomFragment robotCleaningSettingBottomFragment = RobotRemoteControlActivity.this.cleaningSettingBottomFragment;
                if (robotCleaningSettingBottomFragment != null) {
                    robotCleaningSettingBottomFragment.jd(it);
                }
            }
        };
        liveDataU2.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.q1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.xi(lVar7, obj);
            }
        });
        LiveData<Boolean> liveDataZ0 = gh().z0();
        final yf0.l<Boolean, pf0.j> lVar8 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity.subscribeToViewModel.8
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
                if (bool.booleanValue()) {
                    return;
                }
                com.tplink.iot.Utils.extension.l.s(RobotRemoteControlActivity.this, R.string.operation_failed_try_again, null, 2, null);
            }
        };
        liveDataZ0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.r1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.yi(lVar8, obj);
            }
        });
        LiveData<RobotComponent> liveDataA0 = gh().A0();
        final yf0.l<RobotComponent, pf0.j> lVar9 = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity.subscribeToViewModel.9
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
                if (RobotRemoteControlActivity.this.isSupportMop != robotComponent.isSupportMopMode()) {
                    RobotRemoteControlActivity.this.isSupportMop = robotComponent.isSupportMopMode();
                    RobotCleaningSettingBottomFragment robotCleaningSettingBottomFragment = RobotRemoteControlActivity.this.cleaningSettingBottomFragment;
                    if (robotCleaningSettingBottomFragment != null) {
                        robotCleaningSettingBottomFragment.qd(RobotRemoteControlActivity.this.isSupportMop);
                    }
                }
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.s1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.zi(lVar9, obj);
            }
        });
        LiveData<RobotBaseDeviceInfo> liveDataB0 = gh().B0();
        final yf0.l<RobotBaseDeviceInfo, pf0.j> lVar10 = new yf0.l<RobotBaseDeviceInfo, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity.subscribeToViewModel.10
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
                boolean zIsMopEquipped = robotBaseDeviceInfo != null ? robotBaseDeviceInfo.isMopEquipped() : false;
                if (zIsMopEquipped != RobotRemoteControlActivity.this.mopEquipped) {
                    RobotCleaningSettingBottomFragment robotCleaningSettingBottomFragment = RobotRemoteControlActivity.this.cleaningSettingBottomFragment;
                    if (robotCleaningSettingBottomFragment != null) {
                        robotCleaningSettingBottomFragment.pd(zIsMopEquipped);
                    }
                    RobotRemoteControlActivity.this.mopEquipped = zIsMopEquipped;
                }
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.t1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.qi(lVar10, obj);
            }
        });
        LiveData<Boolean> liveDataV2 = gh().v2();
        final yf0.l<Boolean, pf0.j> lVar11 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotRemoteControlActivity.subscribeToViewModel.11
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
                RobotRemoteControlActivity robotRemoteControlActivity = RobotRemoteControlActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                robotRemoteControlActivity.isHttpsTMPAvailable = it.booleanValue();
            }
        };
        liveDataV2.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.a2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.ri(lVar11, obj);
            }
        });
        LiveData<Long> liveDataW2 = gh().w2();
        final AnonymousClass12 anonymousClass12 = new AnonymousClass12();
        liveDataW2.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.b2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRemoteControlActivity.si(anonymousClass12, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fi(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ni(View view) {
    }
}
