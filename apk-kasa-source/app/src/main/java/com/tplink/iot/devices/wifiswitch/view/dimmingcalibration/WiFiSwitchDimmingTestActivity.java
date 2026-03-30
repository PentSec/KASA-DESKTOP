package com.tplink.iot.devices.wifiswitch.view.dimmingcalibration;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityWifiSwitchDimmingTestBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.wifiswitch.utils.WiFiSwitchDialogUtils;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.kasadevicescommon.widget.KasaProgressBarButton;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.TestDimmerCalibrationParams;
import io.reactivex.subjects.PublishSubject;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.libpag.PAGFile;
import org.libpag.PAGView;

/* JADX INFO: compiled from: WiFiSwitchDimmingTestActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b(\u0010)J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0014J\b\u0010\f\u001a\u00020\u0005H\u0016R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006+"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchDimmingTestActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityWifiSwitchDimmingTestBinding;", "", FirebaseAnalytics.Param.SUCCESS, "Lpf0/j;", "qh", "", "getLayoutId", "initData", "initView", "onPause", "onBackPressed", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "a", "Lpf0/f;", "ph", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "b", "Z", "mFromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "c", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "mQuickSetupInfoBean", "Lio/reactivex/disposables/b;", "d", "Lio/reactivex/disposables/b;", "mDisposable0", "e", "mDisposable1", "Lio/reactivex/subjects/PublishSubject;", "f", "Lio/reactivex/subjects/PublishSubject;", "subject", "Landroid/os/CountDownTimer;", "g", "Landroid/os/CountDownTimer;", "timer", "<init>", "()V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchDimmingTestActivity extends IoTMVVMBaseActivity<ActivityWifiSwitchDimmingTestBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean mFromOnboarding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private CommonQuickSetupBean mQuickSetupInfoBean;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mDisposable0;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mDisposable1;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private PublishSubject<Boolean> subject;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f41901i = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<WiFiSwitchSettingsViewModel>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingTestActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final WiFiSwitchSettingsViewModel invoke() {
            WiFiSwitchDimmingTestActivity wiFiSwitchDimmingTestActivity = this.this$0;
            return (WiFiSwitchSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(wiFiSwitchDimmingTestActivity, new IoTViewModelFactory(wiFiSwitchDimmingTestActivity, wiFiSwitchDimmingTestActivity.getMDeviceIdMD5())).get(WiFiSwitchSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final CountDownTimer timer = new b();

    /* JADX INFO: renamed from: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingTestActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WiFiSwitchDimmingTestActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J,\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchDimmingTestActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "fromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "quickSetupInfoBean", "Landroid/content/Intent;", "b", "Lpf0/j;", "a", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ Intent c(Companion companion, Context context, String str, boolean z11, CommonQuickSetupBean commonQuickSetupBean, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            if ((i11 & 8) != 0) {
                commonQuickSetupBean = null;
            }
            return companion.b(context, str, z11, commonQuickSetupBean);
        }

        public final void a(Context context, String deviceIdMD5, boolean z11, CommonQuickSetupBean commonQuickSetupBean) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            context.startActivity(b(context, deviceIdMD5, z11, commonQuickSetupBean));
        }

        public final Intent b(Context context, String deviceIdMD5, boolean fromOnboarding, CommonQuickSetupBean quickSetupInfoBean) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) WiFiSwitchDimmingTestActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("Extra.FromOnboarding", fromOnboarding);
            intent.putExtra("common_quick_setup_bean", quickSetupInfoBean);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: WiFiSwitchDimmingTestActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchDimmingTestActivity$b", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "Lpf0/j;", "onTick", "onFinish", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends CountDownTimer {
        b() {
            super(7000L, 100L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            PublishSubject publishSubject = WiFiSwitchDimmingTestActivity.this.subject;
            if (publishSubject != null) {
                publishSubject.onNext(Boolean.TRUE);
            }
            PublishSubject publishSubject2 = WiFiSwitchDimmingTestActivity.this.subject;
            if (publishSubject2 != null) {
                publishSubject2.onComplete();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            long j12 = ((long) 7000) - j11;
            if (j12 > 0) {
                int iG = com.tplink.iot.devices.wifiswitch.utils.a.g((int) j12, 7000);
                KasaProgressBarButton kasaProgressBarButton = WiFiSwitchDimmingTestActivity.lh(WiFiSwitchDimmingTestActivity.this).f30657a;
                String str = String.format("%s %d%%", Arrays.copyOf(new Object[]{WiFiSwitchDimmingTestActivity.this.getString(R.string.action_testing), Integer.valueOf(iG)}, 2));
                kotlin.jvm.internal.j.g(str, "format(this, *args)");
                kasaProgressBarButton.setProgressModeAndTextParamsWithAnim(iG, str, 100);
            }
        }
    }

    public static final /* synthetic */ ActivityWifiSwitchDimmingTestBinding lh(WiFiSwitchDimmingTestActivity wiFiSwitchDimmingTestActivity) {
        return wiFiSwitchDimmingTestActivity.getMBinding();
    }

    private final WiFiSwitchSettingsViewModel ph() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh(boolean z11) {
        qb0.a.d("WiFiSwitchDimmingTestActivity", "gotoResultPage: " + z11);
        if (this.subject != null) {
            this.subject = null;
        }
        PublishSubject<Boolean> publishSubjectX1 = PublishSubject.x1();
        publishSubjectX1.R0(jf0.a.c()).o0(bf0.a.a()).B(new df0.a() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.m
            @Override // df0.a
            public final void run() {
                WiFiSwitchDimmingTestActivity.sh(this.f41956a);
            }
        }).L0();
        this.subject = publishSubjectX1;
        if (z11) {
            this.timer.start();
            return;
        }
        ze0.q<Long> qVarF1 = ze0.q.f1(7000, TimeUnit.MILLISECONDS);
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingTestActivity$gotoResultPage$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                PublishSubject publishSubject = this.this$0.subject;
                if (publishSubject != null) {
                    publishSubject.onNext(Boolean.TRUE);
                }
                PublishSubject publishSubject2 = this.this$0.subject;
                if (publishSubject2 != null) {
                    publishSubject2.onComplete();
                }
            }
        };
        this.mDisposable1 = qVarF1.M0(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.n
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchDimmingTestActivity.rh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(WiFiSwitchDimmingTestActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.d("WiFiSwitchDimmingTestActivity", "gotoResultPage: gotoResultActivity");
        KasaProgressBarButton kasaProgressBarButton = this$0.getMBinding().f30657a;
        kasaProgressBarButton.setModeAndTextParams(0, this$0.getString(R.string.test));
        kasaProgressBarButton.setEnabled(true);
        WiFiSwitchDimmingTestResultActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5(), this$0.mFromOnboarding, this$0.mQuickSetupInfoBean);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(WiFiSwitchDimmingTestActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(WiFiSwitchDimmingTestActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WiFiSwitchDimmingJudgeFragment wiFiSwitchDimmingJudgeFragment = new WiFiSwitchDimmingJudgeFragment();
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        wiFiSwitchDimmingJudgeFragment.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(final WiFiSwitchDimmingTestActivity this$0, ActivityWifiSwitchDimmingTestBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        this$0.getMBinding().f30659c.play();
        this_run.f30657a.setEnabled(false);
        ze0.a aVarN1 = this$0.ph().n1(new TestDimmerCalibrationParams(3000, 1000));
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.WiFiSwitchDimmingTestActivity$initView$1$3$1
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
                this.this$0.qh(false);
            }
        };
        this$0.mDisposable0 = aVarN1.m(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.k
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchDimmingTestActivity.wh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.l
            @Override // df0.a
            public final void run() {
                WiFiSwitchDimmingTestActivity.xh(this.f41955a);
            }
        }).C();
        uo.v.f(this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(WiFiSwitchDimmingTestActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.qh(true);
    }

    public static final Intent yh(Context context, String str, boolean z11, CommonQuickSetupBean commonQuickSetupBean) {
        return INSTANCE.b(context, str, z11, commonQuickSetupBean);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41901i.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41901i;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_wifi_switch_dimming_test;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        com.tplink.iot.devices.wifiswitch.utils.a aVar = com.tplink.iot.devices.wifiswitch.utils.a.f41855a;
        this.mFromOnboarding = aVar.b(getIntent());
        this.mQuickSetupInfoBean = aVar.a(getIntent());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        final ActivityWifiSwitchDimmingTestBinding mBinding = getMBinding();
        mBinding.f30658b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchDimmingTestActivity.th(this.f41944a, view);
            }
        });
        w0.n(mBinding.f30660d, getString(R.string.how_to_judge_compatibility));
        mBinding.f30660d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchDimmingTestActivity.uh(this.f41947a, view);
            }
        });
        mBinding.f30657a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchDimmingTestActivity.vh(this.f41950a, mBinding, view);
            }
        });
        PAGView pAGView = getMBinding().f30659c;
        pAGView.setComposition(PAGFile.Load(getAssets(), "wifi_switch/wifi_switch_dimming_calibration_smooth.pag"));
        pAGView.setRepeatCount(0);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.mFromOnboarding) {
            WiFiSwitchDialogUtils.f41854a.a(this, this.mQuickSetupInfoBean);
        } else {
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        getMBinding().f30659c.stop();
        io.reactivex.disposables.b bVar = this.mDisposable0;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.mDisposable1;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        this.timer.cancel();
        this.subject = null;
    }
}
