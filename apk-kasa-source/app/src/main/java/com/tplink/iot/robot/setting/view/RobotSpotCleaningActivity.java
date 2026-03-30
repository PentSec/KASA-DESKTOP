package com.tplink.iot.robot.setting.view;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotSpotCleaningBinding;
import com.tplink.iot.robot.detail.model.RobotCleanConfigType;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.robot.widget.RobotMopLevelGuidanceBottomFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotSpotCleaningActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 #2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001$B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0014J\b\u0010\t\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\u0004H\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u001a\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotSpotCleaningActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotSpotCleaningBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "Lpf0/j;", "zh", "", "getLayoutId", "initView", "initDataBinding", "subscribeToViewModel", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "e", "I", "sweepLevel", "f", "mopLevel", "g", "cleanTimes", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "i", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "originalData", "k", "Z", EventConstants.ClientConnection.NAME_CHANGED, "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSpotCleaningActivity extends RobotBaseSettingsActivity<ActivityRobotSpotCleaningBinding, RobotSettingViewModel> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int sweepLevel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mopLevel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int cleanTimes;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RobotCleanConfig originalData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean changed;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f48116o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotSpotCleaningActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotSpotCleaningActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotSpotCleaningActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotSpotCleaningActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotSpotCleaningActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/robot/setting/view/RobotSpotCleaningActivity$b", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "Lcom/tplink/iot/robot/detail/model/RobotCleanConfigType;", "configType", "", "configValue", "Lpf0/j;", "C2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "ba", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RobotMapCleanConfigView.a {

        /* JADX INFO: compiled from: RobotSpotCleaningActivity.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48118a;

            static {
                int[] iArr = new int[RobotCleanConfigType.values().length];
                try {
                    iArr[RobotCleanConfigType.TYPE_SWEEP_LEVEL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RobotCleanConfigType.TYPE_MOP_LEVEL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RobotCleanConfigType.TYPE_CLEAN_TIMES.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f48118a = iArr;
            }
        }

        b() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void C2(RobotCleanConfigType configType, int i11) {
            kotlin.jvm.internal.j.h(configType, "configType");
            int i12 = a.f48118a[configType.ordinal()];
            boolean z11 = true;
            if (i12 == 1) {
                RobotSpotCleaningActivity.this.sweepLevel = i11;
            } else if (i12 == 2) {
                RobotSpotCleaningActivity.this.mopLevel = i11;
            } else if (i12 == 3) {
                RobotSpotCleaningActivity.this.cleanTimes = i11;
            }
            RobotSpotCleaningActivity robotSpotCleaningActivity = RobotSpotCleaningActivity.this;
            RobotCleanConfig robotCleanConfig = robotSpotCleaningActivity.originalData;
            if (robotCleanConfig != null && robotCleanConfig.getCleanTimes() == RobotSpotCleaningActivity.this.cleanTimes) {
                RobotCleanConfig robotCleanConfig2 = RobotSpotCleaningActivity.this.originalData;
                if (robotCleanConfig2 != null && robotCleanConfig2.getMopLevel() == RobotSpotCleaningActivity.this.mopLevel) {
                    RobotCleanConfig robotCleanConfig3 = RobotSpotCleaningActivity.this.originalData;
                    if (robotCleanConfig3 != null && robotCleanConfig3.getSweepLevel() == RobotSpotCleaningActivity.this.sweepLevel) {
                        z11 = false;
                    }
                }
            }
            robotSpotCleaningActivity.changed = z11;
            RobotSpotCleaningActivity.nh(RobotSpotCleaningActivity.this).f29493a.setRightEnabled(RobotSpotCleaningActivity.this.changed);
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void ba(RobotCleanConfig cleanConfig) {
            kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
        }
    }

    /* JADX INFO: compiled from: RobotSpotCleaningActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/robot/setting/view/RobotSpotCleaningActivity$c", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$b;", "Lpf0/j;", "D8", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements RobotMapCleanConfigView.b {
        c() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.b
        public void D8() {
            RobotMopLevelGuidanceBottomFragment robotMopLevelGuidanceBottomFragmentA = RobotMopLevelGuidanceBottomFragment.INSTANCE.a();
            FragmentManager supportFragmentManager = RobotSpotCleaningActivity.this.getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            robotMopLevelGuidanceBottomFragmentA.Zc(supportFragmentManager);
        }
    }

    public RobotSpotCleaningActivity() {
        super(RobotSettingViewModel.class);
        this.sweepLevel = 2;
        this.mopLevel = 2;
        this.cleanTimes = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityRobotSpotCleaningBinding nh(RobotSpotCleaningActivity robotSpotCleaningActivity) {
        return robotSpotCleaningActivity.eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(RobotSpotCleaningActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().W0(new RobotCleanConfig(this$0.cleanTimes, this$0.sweepLevel, this$0.mopLevel, null, 8, null), RobotCleanConfigParams.TYPE_POSE);
    }

    private final void zh() {
        if (this.changed) {
            RobotUtils.x(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSpotCleaningActivity$setBack$1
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
                    this.this$0.finish();
                }
            });
        } else {
            finish();
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_spot_cleaning;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        eh().d(gh());
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        RobotMapCleanConfigView robotMapCleanConfigView = eh().f29495c;
        robotMapCleanConfigView.setRobotCleanConfigChangedListener(new b());
        robotMapCleanConfigView.setCleanTimesSettingTipsVisibility(false);
        robotMapCleanConfigView.setShowMopQuestionIcon(true, new c());
        eh().f29493a.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.t2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotSpotCleaningActivity.yh(this.f48346a, view);
            }
        });
        eh().f29494b.b();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        zh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        zh();
        return true;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<RobotCleanConfig> liveDataC0 = gh().C0();
        final yf0.l<RobotCleanConfig, pf0.j> lVar = new yf0.l<RobotCleanConfig, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSpotCleaningActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotCleanConfig robotCleanConfig) {
                invoke2(robotCleanConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotCleanConfig robotCleanConfig) {
                RobotSpotCleaningActivity.nh(RobotSpotCleaningActivity.this).f29494b.a();
                RobotSpotCleaningActivity.this.cleanTimes = robotCleanConfig.getCleanTimes();
                RobotSpotCleaningActivity.this.sweepLevel = robotCleanConfig.getSweepLevel();
                RobotSpotCleaningActivity.this.mopLevel = robotCleanConfig.getMopLevel();
                RobotSpotCleaningActivity.this.originalData = robotCleanConfig;
                RobotSpotCleaningActivity.nh(RobotSpotCleaningActivity.this).f29495c.setRobotCleanConfig(new RobotCleanConfig(RobotSpotCleaningActivity.this.cleanTimes, RobotSpotCleaningActivity.this.sweepLevel, RobotSpotCleaningActivity.this.mopLevel, null, 8, null));
            }
        };
        liveDataC0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.u2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSpotCleaningActivity.Ah(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataZ0 = gh().z0();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSpotCleaningActivity.subscribeToViewModel.2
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
                if (result.booleanValue()) {
                    RobotSpotCleaningActivity.this.finish();
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(RobotSpotCleaningActivity.this, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataZ0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.v2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSpotCleaningActivity.Bh(lVar2, obj);
            }
        });
        LiveData<RobotComponent> liveDataA0 = gh().A0();
        final yf0.l<RobotComponent, pf0.j> lVar3 = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSpotCleaningActivity.subscribeToViewModel.3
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
                RobotSpotCleaningActivity.nh(RobotSpotCleaningActivity.this).f29495c.setRobotSupportMop(robotComponent.isSupportMopMode());
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.w2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSpotCleaningActivity.Ch(lVar3, obj);
            }
        });
        LiveData<Boolean> liveDataI0 = gh().I0();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotSpotCleaningActivity.subscribeToViewModel.4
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
                RobotMapCleanConfigView robotMapCleanConfigView = RobotSpotCleaningActivity.nh(RobotSpotCleaningActivity.this).f29495c;
                kotlin.jvm.internal.j.g(it, "it");
                robotMapCleanConfigView.setRobotInCleanTask(it.booleanValue());
            }
        };
        liveDataI0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.x2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSpotCleaningActivity.subscribeToViewModel$lambda$5(lVar4, obj);
            }
        });
    }
}
