package com.tplink.iot.devices.dimmerplug.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityWifiSwitchDimmingTestBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.dimmerplug.view.DimmerPlugDimmingTestResultActivity;
import com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugSettingsViewModel;
import com.tplink.iot.kasadevicescommon.widget.KasaProgressBarButton;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.firmware.AutoUpdateHintActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.TestDimmerCalibrationParams;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import wq.c;

/* JADX INFO: compiled from: DimmerPlugDimmingTestActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b*\u0010+J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\fH\u0002R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugDimmingTestActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityWifiSwitchDimmingTestBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "onPause", "onBackPressed", "initData", "wh", "vh", "", "Fh", "uh", "th", "Eh", "Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel;", "a", "Lpf0/f;", "sh", "()Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel;", "mViewModel", "b", "Z", "mFromOnboarding", "Lio/reactivex/disposables/b;", "c", "Lio/reactivex/disposables/b;", "mDisposable0", "d", "mDisposable1", "e", "mDisposable3", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "f", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "commonQuickSetupBean", "Lcom/tplink/iot/viewmodel/quicksetup/QsFirmwareViewModel;", "g", "Lcom/tplink/iot/viewmodel/quicksetup/QsFirmwareViewModel;", "mQsFirmwareViewModel", "<init>", "()V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerPlugDimmingTestActivity extends IoTMVVMBaseActivity<ActivityWifiSwitchDimmingTestBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean mFromOnboarding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mDisposable0;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mDisposable1;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mDisposable3;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private CommonQuickSetupBean commonQuickSetupBean;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private QsFirmwareViewModel mQsFirmwareViewModel;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f39821i = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<DimmerPlugSettingsViewModel>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDimmingTestActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final DimmerPlugSettingsViewModel invoke() {
            DimmerPlugDimmingTestActivity dimmerPlugDimmingTestActivity = this.this$0;
            return (DimmerPlugSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(dimmerPlugDimmingTestActivity, new IoTViewModelFactory(dimmerPlugDimmingTestActivity, dimmerPlugDimmingTestActivity.getMDeviceIdMD5())).get(DimmerPlugSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDimmingTestActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DimmerPlugDimmingTestActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugDimmingTestActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "fromOnboarding", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "quickSetupInfoBean", "Landroid/content/Intent;", "a", "EXTRA_FROM_ONBOARDING", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Intent a(Context context, String deviceIdMD5, boolean fromOnboarding, CommonQuickSetupBean quickSetupInfoBean) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) DimmerPlugDimmingTestActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("Extra.FromOnboarding", fromOnboarding);
            Bundle bundle = new Bundle();
            bundle.putSerializable("common_quick_setup_bean", quickSetupInfoBean);
            intent.putExtras(bundle);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DimmerPlugDimmingTestActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/devices/dimmerplug/view/DimmerPlugDimmingTestActivity$b", "Lwq/c$a;", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements c.a {
        b() {
        }

        @Override // wq.c.a
        public void a() {
            DimmerPlugDimmingTestActivity.this.vh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(final DimmerPlugDimmingTestActivity this$0, final ActivityWifiSwitchDimmingTestBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        this$0.getMBinding().f30659c.play();
        ze0.q<Long> qVarO0 = ze0.q.c0(0L, 1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDimmingTestActivity$initView$1$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                KasaProgressBarButton kasaProgressBarButton = this_run.f30657a;
                long j11 = 100;
                long j12 = 7;
                int iLongValue = (int) (((l11.longValue() * j11) / j12) % j11);
                kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                String string = this$0.getString(R.string.dimming_test_progress);
                kotlin.jvm.internal.j.g(string, "getString(R.string.dimming_test_progress)");
                StringBuilder sb2 = new StringBuilder();
                sb2.append((int) (((l11.longValue() * j11) / j12) % j11));
                sb2.append('%');
                String str = String.format(string, Arrays.copyOf(new Object[]{sb2.toString()}, 1));
                kotlin.jvm.internal.j.g(str, "format(format, *args)");
                kasaProgressBarButton.setProgressModeAndTextParams(iLongValue, str);
            }
        };
        this$0.mDisposable3 = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devices.dimmerplug.view.p
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugDimmingTestActivity.Bh(lVar, obj);
            }
        }).L0();
        ze0.a aVarO0 = this$0.sh().O0(new TestDimmerCalibrationParams(3000, 1000));
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDimmingTestActivity$initView$1$3$2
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
                this.this$0.wh();
            }
        };
        this$0.mDisposable0 = aVarO0.m(new df0.g() { // from class: com.tplink.iot.devices.dimmerplug.view.q
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugDimmingTestActivity.Ch(lVar2, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.dimmerplug.view.r
            @Override // df0.a
            public final void run() {
                DimmerPlugDimmingTestActivity.Dh(this.f39883a);
            }
        }).C();
        uo.v.f(this$0.getMDeviceIdMD5());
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(DimmerPlugDimmingTestActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.wh();
    }

    private final boolean Eh() {
        CommonQuickSetupBean commonQuickSetupBean = this.commonQuickSetupBean;
        if (commonQuickSetupBean != null) {
            kotlin.jvm.internal.j.e(commonQuickSetupBean);
            if (commonQuickSetupBean.isKeepInherit()) {
                return true;
            }
        }
        return false;
    }

    private final boolean Fh() {
        QsFirmwareViewModel qsFirmwareViewModel = this.mQsFirmwareViewModel;
        Integer numValueOf = qsFirmwareViewModel != null ? Integer.valueOf(qsFirmwareViewModel.C(this.commonQuickSetupBean)) : null;
        return (numValueOf == null || numValueOf.intValue() < 2 || Eh()) ? false : true;
    }

    private final DimmerPlugSettingsViewModel sh() {
        return (DimmerPlugSettingsViewModel) this.mViewModel.getValue();
    }

    private final void th() {
        CommonQuickSetupBean commonQuickSetupBean = this.commonQuickSetupBean;
        if (commonQuickSetupBean != null) {
            AutoUpdateHintActivity.Companion aVar = AutoUpdateHintActivity.INSTANCE;
            kotlin.jvm.internal.j.e(commonQuickSetupBean);
            aVar.a(this, commonQuickSetupBean);
            finish();
        }
    }

    private final void uh() {
        CommonQuickSetupBean commonQuickSetupBean = this.commonQuickSetupBean;
        if (commonQuickSetupBean != null) {
            ix.a.d(this, commonQuickSetupBean.isFromQuickDiscovery());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh() {
        if (Fh()) {
            th();
        } else {
            uh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wh() {
        ze0.q<Long> qVarO0 = ze0.q.f1(7L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDimmingTestActivity$gotoResultPage$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                KasaProgressBarButton kasaProgressBarButton = this.this$0.getMBinding().f30657a;
                io.reactivex.disposables.b bVar = this.this$0.mDisposable3;
                if (bVar != null) {
                    bVar.dispose();
                }
                DimmerPlugDimmingTestResultActivity.Companion companion = DimmerPlugDimmingTestResultActivity.INSTANCE;
                DimmerPlugDimmingTestActivity dimmerPlugDimmingTestActivity = this.this$0;
                this.this$0.startActivity(companion.a(dimmerPlugDimmingTestActivity, dimmerPlugDimmingTestActivity.getMDeviceIdMD5(), this.this$0.mFromOnboarding, this.this$0.commonQuickSetupBean));
                this.this$0.finish();
            }
        };
        this.mDisposable1 = qVarO0.M0(new df0.g() { // from class: com.tplink.iot.devices.dimmerplug.view.s
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugDimmingTestActivity.xh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(DimmerPlugDimmingTestActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.mFromOnboarding) {
            wq.c.f92253a.f(this$0, this$0.new b());
        } else {
            this$0.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(DimmerPlugDimmingTestActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        DimmerPlugDimmingJudgeFragment dimmerPlugDimmingJudgeFragment = new DimmerPlugDimmingJudgeFragment();
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        dimmerPlugDimmingJudgeFragment.showSingle(supportFragmentManager);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f39821i.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f39821i;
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
        Intent intent = getIntent();
        this.mFromOnboarding = intent != null ? intent.getBooleanExtra("Extra.FromOnboarding", false) : false;
        this.mQsFirmwareViewModel = (QsFirmwareViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, getMDeviceIdMD5())).get(QsFirmwareViewModel.class);
        if (getIntent() != null) {
            Bundle extras = getIntent().getExtras();
            CommonQuickSetupBean commonQuickSetupBean = null;
            if ((extras != null ? extras.getSerializable("common_quick_setup_bean") : null) != null) {
                Serializable serializable = extras.getSerializable("common_quick_setup_bean");
                kotlin.jvm.internal.j.f(serializable, "null cannot be cast to non-null type com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean");
                commonQuickSetupBean = (CommonQuickSetupBean) serializable;
            }
            this.commonQuickSetupBean = commonQuickSetupBean;
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        final ActivityWifiSwitchDimmingTestBinding mBinding = getMBinding();
        mBinding.f30658b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugDimmingTestActivity.yh(this.f39872a, view);
            }
        });
        com.tplink.iot.Utils.w0.n(mBinding.f30660d, getString(R.string.how_to_judge_compatibility));
        mBinding.f30660d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugDimmingTestActivity.zh(this.f39874a, view);
            }
        });
        mBinding.f30657a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugDimmingTestActivity.Ah(this.f39876a, mBinding, view);
            }
        });
        PAGView pAGView = getMBinding().f30659c;
        pAGView.setComposition(PAGFile.Load(getAssets(), "dimmer_plug/p135_slow.pag"));
        pAGView.setRepeatCount(0);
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
        io.reactivex.disposables.b bVar3 = this.mDisposable3;
        if (bVar3 != null) {
            bVar3.dispose();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
