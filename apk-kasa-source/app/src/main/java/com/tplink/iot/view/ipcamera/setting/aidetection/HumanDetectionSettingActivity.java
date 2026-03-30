package com.tplink.iot.view.ipcamera.setting.aidetection;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.ActivityHumanDetectionSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: HumanDetectionSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001!B\u0007¢\u0006\u0004\b9\u00107J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0014J\b\u0010\u0012\u001a\u00020\u0006H\u0014J\"\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0018\u001a\u00020\u0006H\u0002J\u0016\u0010\u001c\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\u0018\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0002R\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00108\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b4\u00105\u0012\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/aidetection/HumanDetectionSettingActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityHumanDetectionSettingBinding;", "Landroid/view/View$OnClickListener;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "initData", "setupDataBinding", "subscribeToViewModel", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "onDestroy", "onResume", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "uh", "Landroidx/lifecycle/MutableLiveData;", "", "curSwitchDetectionEnable", "rh", "position", "allSteps", "Ah", "Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;", "th", "()Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;", "zh", "(Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;)V", "mViewModel", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "b", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "sh", "()Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "yh", "(Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;)V", "mCloudVideoViewModel", "Lio/reactivex/disposables/a;", "c", "Lio/reactivex/disposables/a;", "compositeDisposable", "d", "I", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "<init>", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HumanDetectionSettingActivity extends IoTMVVMBaseActivity<ActivityHumanDetectionSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public AIDetectionViewModel mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public CloudVideoViewModel mCloudVideoViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f53895e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.aidetection.HumanDetectionSettingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HumanDetectionSettingActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/aidetection/HumanDetectionSettingActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String str, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) HumanDetectionSettingActivity.class);
            intent.putExtra("device_id_md5", str);
            intent.putExtra("detection_home_mode", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: HumanDetectionSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/setting/aidetection/HumanDetectionSettingActivity$b", "Lcom/tplink/iot/widget/SmoothSeekbar$b;", "", "visibleProgress", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SmoothSeekbar.b {
        b() {
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void a(int i11) {
            HumanDetectionSettingActivity humanDetectionSettingActivity = HumanDetectionSettingActivity.this;
            humanDetectionSettingActivity.Ah(i11, humanDetectionSettingActivity.th().getThePMDefineSensitivityRange());
            TextView textView = HumanDetectionSettingActivity.oh(HumanDetectionSettingActivity.this).f27138f;
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            textView.setText(str);
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void b(int i11) {
            HumanDetectionSettingActivity.this.th().J0(HumanDetectionSettingActivity.oh(HumanDetectionSettingActivity.this).f27133a.isChecked(), Integer.valueOf((i11 * 100) / HumanDetectionSettingActivity.this.th().getThePMDefineSensitivityRange()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah(int i11, int i12) {
        ViewGroup.LayoutParams layoutParams = getMBinding().f27138f.getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        layoutParams2.setMarginStart(com.tplink.iot.Utils.j.a(this, 20.0f) + (((displayMetrics.widthPixels - com.tplink.iot.Utils.j.a(this, 48.0f)) * (i11 - 1)) / (i12 - 1)));
        getMBinding().f27138f.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(HumanDetectionSettingActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (kotlin.jvm.internal.j.c(bool, Boolean.TRUE)) {
            this$0.uh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(HumanDetectionSettingActivity this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (str != null) {
            TSnackbar.y(this$0, str, -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(HumanDetectionSettingActivity this$0, AIDetectionViewModel this_with, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_with, "$this_with");
        if (kotlin.jvm.internal.j.c(bool, Boolean.TRUE)) {
            TrialDialogActivity.gh(this$0, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this_with.getMDeviceIdMD5()), com.tplink.iot.Utils.iot.m.r(this_with.getMDeviceIdMD5())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityHumanDetectionSettingBinding oh(HumanDetectionSettingActivity humanDetectionSettingActivity) {
        return humanDetectionSettingActivity.getMBinding();
    }

    private final void rh(MutableLiveData<Boolean> mutableLiveData) {
        if (kotlin.jvm.internal.j.c(mutableLiveData.getValue(), Boolean.TRUE)) {
            th().D0(mutableLiveData);
        } else {
            th().Q(mutableLiveData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void uh() {
        sh().d1().observe(this, new Observer<List<? extends OrderInfo>>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.HumanDetectionSettingActivity$observeOrders$1
            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(List<? extends OrderInfo> list) {
                this.f53897a.sh().d1().removeObserver(this);
                if (this.f53897a.sh().X0(list)) {
                    BillingDialogActivity.fh(this.f53897a, com.tplink.libbaseui.base.utils.v.D());
                } else {
                    HumanDetectionSettingActivity humanDetectionSettingActivity = this.f53897a;
                    BillingDialogActivity.fh(humanDetectionSettingActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(humanDetectionSettingActivity.th().getMDeviceIdMD5()), com.tplink.iot.Utils.iot.m.r(this.f53897a.th().getMDeviceIdMD5())));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(HumanDetectionSettingActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.th().y0().setValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f53895e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53895e;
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
        return R.layout.activity_human_detection_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        if (getIntent() != null) {
            this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
            zh((AIDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(AIDetectionViewModel.class));
            yh((CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class));
            th().x0(this.homeAwayStatus);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.tapo_care_person_detection);
        getMBinding().f27137e.setVisibleProgressListener(new b());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            ze0.q<Integer> qVarZ = com.tplink.iot.Utils.iot.m.z(th().getMDeviceIdMD5(), false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.c2
                @Override // h80.b
                public final void a(Object obj) {
                    HumanDetectionSettingActivity.vh(this.f53972a, (Boolean) obj);
                }
            });
            final HumanDetectionSettingActivity$onActivityResult$disposable$2 humanDetectionSettingActivity$onActivityResult$disposable$2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.HumanDetectionSettingActivity$onActivityResult$disposable$2
                public final void invoke(int i13) {
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                    invoke(num.intValue());
                    return pf0.j.f86523a;
                }
            };
            df0.g<? super Integer> gVar = new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.d2
                @Override // df0.g
                public final void accept(Object obj) {
                    HumanDetectionSettingActivity.wh(humanDetectionSettingActivity$onActivityResult$disposable$2, obj);
                }
            };
            final HumanDetectionSettingActivity$onActivityResult$disposable$3 humanDetectionSettingActivity$onActivityResult$disposable$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.HumanDetectionSettingActivity$onActivityResult$disposable$3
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
            this.compositeDisposable.c(qVarZ.N0(gVar, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.e2
                @Override // df0.g
                public final void accept(Object obj) {
                    HumanDetectionSettingActivity.xh(humanDetectionSettingActivity$onActivityResult$disposable$3, obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        if (v11.getId() == R.id.human_recognition_switch) {
            rh(th().g0());
            uo.z.P(th().getMDeviceIdMD5(), kotlin.jvm.internal.j.c(th().g0().getValue(), Boolean.FALSE));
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
        th().x0(this.homeAwayStatus);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(this);
        getMBinding().e(th());
    }

    public final CloudVideoViewModel sh() {
        CloudVideoViewModel cloudVideoViewModel = this.mCloudVideoViewModel;
        if (cloudVideoViewModel != null) {
            return cloudVideoViewModel;
        }
        kotlin.jvm.internal.j.y("mCloudVideoViewModel");
        return null;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        final AIDetectionViewModel aIDetectionViewModelTh = th();
        aIDetectionViewModelTh.n0().observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.f2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HumanDetectionSettingActivity.Bh(this.f53991a, (Boolean) obj);
            }
        }));
        aIDetectionViewModelTh.i0().observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.g2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HumanDetectionSettingActivity.Ch(this.f53996a, (String) obj);
            }
        }));
        aIDetectionViewModelTh.o0().observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.h2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HumanDetectionSettingActivity.Dh(this.f54004a, aIDetectionViewModelTh, (Boolean) obj);
            }
        }));
        MutableLiveData<String> mutableLiveDataF0 = th().f0();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.HumanDetectionSettingActivity.subscribeToViewModel.2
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
                TSnackbar.y(HumanDetectionSettingActivity.this, s11, -1).O();
            }
        };
        mutableLiveDataF0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.i2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HumanDetectionSettingActivity.Eh(lVar, obj);
            }
        });
        MutableLiveData<Integer> mutableLiveDataH0 = th().h0();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.HumanDetectionSettingActivity.subscribeToViewModel.3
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
                if (num != null) {
                    HumanDetectionSettingActivity.oh(HumanDetectionSettingActivity.this).f27137e.setVisibleProgress((num.intValue() * HumanDetectionSettingActivity.this.th().getThePMDefineSensitivityRange()) / 100);
                    HumanDetectionSettingActivity.this.Ah((num.intValue() * HumanDetectionSettingActivity.this.th().getThePMDefineSensitivityRange()) / 100, HumanDetectionSettingActivity.this.th().getThePMDefineSensitivityRange());
                    TextView textView = HumanDetectionSettingActivity.oh(HumanDetectionSettingActivity.this).f27138f;
                    kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                    String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf((num.intValue() * HumanDetectionSettingActivity.this.th().getThePMDefineSensitivityRange()) / 100)}, 1));
                    kotlin.jvm.internal.j.g(str, "format(format, *args)");
                    textView.setText(str);
                }
            }
        };
        mutableLiveDataH0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.j2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HumanDetectionSettingActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataQ0 = th().q0();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.HumanDetectionSettingActivity.subscribeToViewModel.4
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
                if (it.booleanValue() && HumanDetectionSettingActivity.this.homeAwayStatus == 3) {
                    HumanDetectionSettingActivity humanDetectionSettingActivity = HumanDetectionSettingActivity.this;
                    com.tplink.iot.Utils.iot.d.j(humanDetectionSettingActivity, humanDetectionSettingActivity.getMDeviceIdMD5());
                }
            }
        };
        mutableLiveDataQ0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.k2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HumanDetectionSettingActivity.Fh(lVar3, obj);
            }
        });
    }

    public final AIDetectionViewModel th() {
        AIDetectionViewModel aIDetectionViewModel = this.mViewModel;
        if (aIDetectionViewModel != null) {
            return aIDetectionViewModel;
        }
        kotlin.jvm.internal.j.y("mViewModel");
        return null;
    }

    public final void yh(CloudVideoViewModel cloudVideoViewModel) {
        kotlin.jvm.internal.j.h(cloudVideoViewModel, "<set-?>");
        this.mCloudVideoViewModel = cloudVideoViewModel;
    }

    public final void zh(AIDetectionViewModel aIDetectionViewModel) {
        kotlin.jvm.internal.j.h(aIDetectionViewModel, "<set-?>");
        this.mViewModel = aIDetectionViewModel;
    }
}
