package com.tplink.iot.view.ipcamera.setting.aidetection;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.SeekBar;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.ActivityBabyCryDetectionSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BabyCryDetectionSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\"B\u0007¢\u0006\u0004\b:\u00108J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\"\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0007H\u0014J\b\u0010\u001b\u001a\u00020\u0007H\u0014J\u0016\u0010\u001f\u001a\u00020\u00072\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J\b\u0010 \u001a\u00020\u0007H\u0002R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001c\u00109\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b5\u00106\u0012\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/aidetection/BabyCryDetectionSettingActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityBabyCryDetectionSettingBinding;", "Landroid/view/View$OnClickListener;", "Landroidx/databinding/adapters/SeekBarBindingAdapter$OnStopTrackingTouch;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "setupDataBinding", "initData", "subscribeToViewModel", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Landroid/widget/SeekBar;", "seekBar", "onStopTrackingTouch", "onDestroy", "onResume", "Landroidx/lifecycle/MutableLiveData;", "", "curSwitchDetectionEnable", "oh", "rh", "Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;", "qh", "()Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;", "wh", "(Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;)V", "mViewModel", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "b", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "ph", "()Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "vh", "(Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;)V", "mCloudVideoViewModel", "Lio/reactivex/disposables/a;", "c", "Lio/reactivex/disposables/a;", "compositeDisposable", "d", "I", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "<init>", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BabyCryDetectionSettingActivity extends IoTMVVMBaseActivity<ActivityBabyCryDetectionSettingBinding> implements View.OnClickListener, SeekBarBindingAdapter.OnStopTrackingTouch {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public AIDetectionViewModel mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public CloudVideoViewModel mCloudVideoViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f53847e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.aidetection.BabyCryDetectionSettingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BabyCryDetectionSettingActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/aidetection/BabyCryDetectionSettingActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String str, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) BabyCryDetectionSettingActivity.class);
            intent.putExtra("device_id_md5", str);
            intent.putExtra("detection_home_mode", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(BabyCryDetectionSettingActivity this$0, AIDetectionViewModel this_with, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_with, "$this_with");
        if (kotlin.jvm.internal.j.c(bool, Boolean.TRUE)) {
            TrialDialogActivity.gh(this$0, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this_with.getMDeviceIdMD5()), com.tplink.iot.Utils.iot.m.r(this_with.getMDeviceIdMD5())));
        }
    }

    private final void oh(MutableLiveData<Boolean> mutableLiveData) {
        if (kotlin.jvm.internal.j.c(mutableLiveData.getValue(), Boolean.TRUE)) {
            qh().D0(mutableLiveData);
        } else {
            qh().Q(mutableLiveData);
        }
    }

    private final void rh() {
        ph().d1().observe(this, new Observer<List<? extends OrderInfo>>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.BabyCryDetectionSettingActivity$observeOrders$1
            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(List<? extends OrderInfo> list) {
                this.f53848a.ph().d1().removeObserver(this);
                if (this.f53848a.ph().X0(list)) {
                    BillingDialogActivity.fh(this.f53848a, com.tplink.libbaseui.base.utils.v.D());
                } else {
                    BabyCryDetectionSettingActivity babyCryDetectionSettingActivity = this.f53848a;
                    BillingDialogActivity.fh(babyCryDetectionSettingActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(babyCryDetectionSettingActivity.qh().getMDeviceIdMD5()), com.tplink.iot.Utils.iot.m.r(this.f53848a.qh().getMDeviceIdMD5())));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(BabyCryDetectionSettingActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.qh().y0().setValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(BabyCryDetectionSettingActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (kotlin.jvm.internal.j.c(bool, Boolean.TRUE)) {
            this$0.rh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(BabyCryDetectionSettingActivity this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (str != null) {
            TSnackbar.y(this$0, str, -1).O();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f53847e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53847e;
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
        return R.layout.activity_baby_cry_detection_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        if (getIntent() != null) {
            this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
            wh((AIDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(AIDetectionViewModel.class));
            vh((CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class));
            qh().x0(this.homeAwayStatus);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.ai_detection_baby_crying_detection);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            ze0.q<Integer> qVarZ = com.tplink.iot.Utils.iot.m.z(qh().getMDeviceIdMD5(), false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.y
                @Override // h80.b
                public final void a(Object obj) {
                    BabyCryDetectionSettingActivity.sh(this.f54080a, (Boolean) obj);
                }
            });
            final BabyCryDetectionSettingActivity$onActivityResult$disposable$2 babyCryDetectionSettingActivity$onActivityResult$disposable$2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.BabyCryDetectionSettingActivity$onActivityResult$disposable$2
                public final void invoke(int i13) {
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                    invoke(num.intValue());
                    return pf0.j.f86523a;
                }
            };
            df0.g<? super Integer> gVar = new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.z
                @Override // df0.g
                public final void accept(Object obj) {
                    BabyCryDetectionSettingActivity.th(babyCryDetectionSettingActivity$onActivityResult$disposable$2, obj);
                }
            };
            final BabyCryDetectionSettingActivity$onActivityResult$disposable$3 babyCryDetectionSettingActivity$onActivityResult$disposable$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.BabyCryDetectionSettingActivity$onActivityResult$disposable$3
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    qb0.a.f("CameraSettingsActivity", Log.getStackTraceString(th2));
                }
            };
            this.compositeDisposable.c(qVarZ.N0(gVar, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.a0
                @Override // df0.g
                public final void accept(Object obj) {
                    BabyCryDetectionSettingActivity.uh(babyCryDetectionSettingActivity$onActivityResult$disposable$3, obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        if (view != null) {
            switch (view.getId()) {
                case R.id.baby_crying_detection_switch /* 2131362175 */:
                    Integer value = qh().a0().getValue();
                    int progress_high = qh().getPROGRESS_HIGH();
                    if (value != null && value.intValue() == progress_high) {
                        str = "high";
                    } else {
                        Integer value2 = qh().a0().getValue();
                        str = (value2 != null && value2.intValue() == qh().getPROGRESS_MID()) ? "medium" : "low";
                    }
                    uo.z.f(qh().getMDeviceIdMD5(), kotlin.jvm.internal.j.c(qh().Z().getValue(), Boolean.FALSE), str);
                    oh(qh().Z());
                    break;
                case R.id.sensitivity_high_btn /* 2131367988 */:
                    qh().a0().setValue(100);
                    qh().u0();
                    break;
                case R.id.sensitivity_low_btn /* 2131367991 */:
                    qh().a0().setValue(0);
                    qh().u0();
                    break;
                case R.id.sensitivity_normal_btn /* 2131367992 */:
                    qh().a0().setValue(50);
                    qh().u0();
                    break;
            }
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tplink.libbaseui.base.core.k.a();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.e();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        qh().x0(this.homeAwayStatus);
    }

    @Override // androidx.databinding.adapters.SeekBarBindingAdapter.OnStopTrackingTouch
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (seekBar != null) {
            int progress = seekBar.getProgress();
            MutableLiveData<Integer> mutableLiveDataA0 = qh().a0();
            int max = seekBar.getMax();
            double d11 = max;
            int i11 = (int) (0.75d * d11);
            eg0.d dVar = new eg0.d(i11, max);
            eg0.d dVar2 = new eg0.d((int) (d11 * 0.25d), i11);
            if (!(progress <= dVar.getLast() && dVar.getFirst() <= progress) || g80.i.c(mutableLiveDataA0, Integer.valueOf(progress))) {
                if ((progress <= dVar2.getLast() && dVar2.getFirst() <= progress) && !g80.i.c(mutableLiveDataA0, Integer.valueOf(progress))) {
                    mutableLiveDataA0.setValue(Integer.valueOf(max / 2));
                } else if (!g80.i.c(mutableLiveDataA0, Integer.valueOf(progress))) {
                    mutableLiveDataA0.setValue(0);
                }
            } else {
                mutableLiveDataA0.setValue(Integer.valueOf(max));
            }
            qh().u0();
        }
    }

    public final CloudVideoViewModel ph() {
        CloudVideoViewModel cloudVideoViewModel = this.mCloudVideoViewModel;
        if (cloudVideoViewModel != null) {
            return cloudVideoViewModel;
        }
        kotlin.jvm.internal.j.y("mCloudVideoViewModel");
        return null;
    }

    public final AIDetectionViewModel qh() {
        AIDetectionViewModel aIDetectionViewModel = this.mViewModel;
        if (aIDetectionViewModel != null) {
            return aIDetectionViewModel;
        }
        kotlin.jvm.internal.j.y("mViewModel");
        return null;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(this);
        getMBinding().f(qh());
        getMBinding().e(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MutableLiveData<String> mutableLiveDataF0 = qh().f0();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.BabyCryDetectionSettingActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String s11) {
                kotlin.jvm.internal.j.h(s11, "s");
                TSnackbar.y(BabyCryDetectionSettingActivity.this, s11, -1).O();
            }
        };
        mutableLiveDataF0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BabyCryDetectionSettingActivity.xh(lVar, obj);
            }
        });
        final AIDetectionViewModel aIDetectionViewModelQh = qh();
        aIDetectionViewModelQh.n0().observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BabyCryDetectionSettingActivity.yh(this.f53970a, (Boolean) obj);
            }
        }));
        aIDetectionViewModelQh.i0().observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BabyCryDetectionSettingActivity.zh(this.f53975a, (String) obj);
            }
        }));
        aIDetectionViewModelQh.o0().observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BabyCryDetectionSettingActivity.Ah(this.f53981a, aIDetectionViewModelQh, (Boolean) obj);
            }
        }));
        MutableLiveData<Boolean> mutableLiveDataQ0 = qh().q0();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.BabyCryDetectionSettingActivity.subscribeToViewModel.3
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
                if (it.booleanValue() && BabyCryDetectionSettingActivity.this.homeAwayStatus == 3) {
                    BabyCryDetectionSettingActivity babyCryDetectionSettingActivity = BabyCryDetectionSettingActivity.this;
                    com.tplink.iot.Utils.iot.d.j(babyCryDetectionSettingActivity, babyCryDetectionSettingActivity.getMDeviceIdMD5());
                }
            }
        };
        mutableLiveDataQ0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BabyCryDetectionSettingActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
    }

    public final void vh(CloudVideoViewModel cloudVideoViewModel) {
        kotlin.jvm.internal.j.h(cloudVideoViewModel, "<set-?>");
        this.mCloudVideoViewModel = cloudVideoViewModel;
    }

    public final void wh(AIDetectionViewModel aIDetectionViewModel) {
        kotlin.jvm.internal.j.h(aIDetectionViewModel, "<set-?>");
        this.mViewModel = aIDetectionViewModel;
    }
}
