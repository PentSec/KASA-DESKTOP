package com.tplink.iot.view.ipcamera.setting.aidetection;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.ActivityAiDetectionBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AIDetectionActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0001\u0018B\u0007¢\u0006\u0004\b@\u0010>J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010\u000b\u001a\u00020\u0003H\u0014J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\"\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0015\u001a\u00020\u0003H\u0014R\u001f\u0010\u001c\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u0010\u0019R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u001c\u0010?\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b;\u0010<\u0012\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/aidetection/AIDetectionActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "initView", "ph", "uh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStart", "Landroid/view/View;", "v", "onClick", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "onDestroy", "", "kotlin.jvm.PlatformType", "a", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "tag", "Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;", "oh", "()Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;", "zh", "(Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;)V", "mViewModel", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "c", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "nh", "()Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "yh", "(Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;)V", "mVideoCloudViewModel", "Lcom/tplink/iot/databinding/ActivityAiDetectionBinding;", "d", "Lcom/tplink/iot/databinding/ActivityAiDetectionBinding;", "mDataBinding", "Lio/reactivex/disposables/a;", "e", "Lio/reactivex/disposables/a;", "compositeDisposable", "f", "deviceIdMD5", "Lcom/tplink/iot/view/ipcamera/setting/aidetection/AIDetectionFunctionListAdapter;", "g", "Lcom/tplink/iot/view/ipcamera/setting/aidetection/AIDetectionFunctionListAdapter;", "listAdapter", "i", "I", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "<init>", "o", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AIDetectionActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public AIDetectionViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public CloudVideoViewModel mVideoCloudViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ActivityAiDetectionBinding mDataBinding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private AIDetectionFunctionListAdapter listAdapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f53819k = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String tag = AIDetectionActivity.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.aidetection.AIDetectionActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AIDetectionActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/aidetection/AIDetectionActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) AIDetectionActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("detection_home_mode", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        zh((AIDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(AIDetectionViewModel.class));
        yh((CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class));
        oh().x0(this.homeAwayStatus);
    }

    private final void initView() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_ai_detection);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ut.activity_ai_detection)");
        ActivityAiDetectionBinding activityAiDetectionBinding = (ActivityAiDetectionBinding) contentView;
        this.mDataBinding = activityAiDetectionBinding;
        AIDetectionFunctionListAdapter aIDetectionFunctionListAdapter = null;
        if (activityAiDetectionBinding == null) {
            kotlin.jvm.internal.j.y("mDataBinding");
            activityAiDetectionBinding = null;
        }
        activityAiDetectionBinding.e(oh());
        activityAiDetectionBinding.d(this);
        activityAiDetectionBinding.setLifecycleOwner(this);
        int i11 = this.homeAwayStatus;
        String str = this.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        this.listAdapter = new AIDetectionFunctionListAdapter(this, i11, str);
        RecyclerView recyclerView = activityAiDetectionBinding.f25433b;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        AIDetectionFunctionListAdapter aIDetectionFunctionListAdapter2 = this.listAdapter;
        if (aIDetectionFunctionListAdapter2 == null) {
            kotlin.jvm.internal.j.y("listAdapter");
        } else {
            aIDetectionFunctionListAdapter = aIDetectionFunctionListAdapter2;
        }
        recyclerView.setAdapter(aIDetectionFunctionListAdapter);
        recyclerView.setNestedScrollingEnabled(false);
        setTitle(R.string.ai_detection_title);
    }

    private final void ph() {
        final AIDetectionViewModel aIDetectionViewModelOh = oh();
        aIDetectionViewModelOh.n0().observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIDetectionActivity.qh(this.f53974a, (Boolean) obj);
            }
        }));
        aIDetectionViewModelOh.i0().observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIDetectionActivity.rh(this.f53980a, (String) obj);
            }
        }));
        aIDetectionViewModelOh.o0().observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIDetectionActivity.sh(aIDetectionViewModelOh, this, (Boolean) obj);
            }
        }));
        MutableLiveData<Boolean> mutableLiveDataQ0 = oh().q0();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.AIDetectionActivity$initSubscriber$2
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
                if (it.booleanValue() && this.this$0.homeAwayStatus == 3) {
                    AIDetectionActivity aIDetectionActivity = this.this$0;
                    String str = aIDetectionActivity.deviceIdMD5;
                    if (str == null) {
                        kotlin.jvm.internal.j.y("deviceIdMD5");
                        str = null;
                    }
                    com.tplink.iot.Utils.iot.d.j(aIDetectionActivity, str);
                }
            }
        };
        mutableLiveDataQ0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIDetectionActivity.th(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(AIDetectionActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (kotlin.jvm.internal.j.c(bool, Boolean.TRUE)) {
            this$0.uh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(AIDetectionActivity this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (str != null) {
            TSnackbar.y(this$0, str, -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(AIDetectionViewModel this_with, AIDetectionActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this_with, "$this_with");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String strR = com.tplink.iot.Utils.iot.m.r(this_with.getMDeviceIdMD5());
        if (kotlin.jvm.internal.j.c(bool, Boolean.TRUE)) {
            TrialDialogActivity.gh(this$0, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this_with.getMDeviceIdMD5()), strR));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void uh() {
        nh().d1().observe(this, new Observer<List<? extends OrderInfo>>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.AIDetectionActivity$observeOrders$1
            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(List<? extends OrderInfo> list) {
                this.f53820a.nh().d1().removeObserver(this);
                if (this.f53820a.nh().X0(list)) {
                    BillingDialogActivity.fh(this.f53820a, com.tplink.libbaseui.base.utils.v.D());
                    return;
                }
                String strR = com.tplink.iot.Utils.iot.m.r(this.f53820a.oh().getMDeviceIdMD5());
                AIDetectionActivity aIDetectionActivity = this.f53820a;
                BillingDialogActivity.fh(aIDetectionActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(aIDetectionActivity.oh().getMDeviceIdMD5()), strR));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(AIDetectionActivity this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.oh().y0().setValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final CloudVideoViewModel nh() {
        CloudVideoViewModel cloudVideoViewModel = this.mVideoCloudViewModel;
        if (cloudVideoViewModel != null) {
            return cloudVideoViewModel;
        }
        kotlin.jvm.internal.j.y("mVideoCloudViewModel");
        return null;
    }

    public final AIDetectionViewModel oh() {
        AIDetectionViewModel aIDetectionViewModel = this.mViewModel;
        if (aIDetectionViewModel != null) {
            return aIDetectionViewModel;
        }
        kotlin.jvm.internal.j.y("mViewModel");
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            ze0.q<Integer> qVarZ = com.tplink.iot.Utils.iot.m.z(oh().getMDeviceIdMD5(), false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.a
                @Override // h80.b
                public final void a(Object obj) {
                    AIDetectionActivity.wh(this.f53960a, (Boolean) obj);
                }
            });
            final AIDetectionActivity$onActivityResult$disposable$2 aIDetectionActivity$onActivityResult$disposable$2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.AIDetectionActivity$onActivityResult$disposable$2
                public final void invoke(int i13) {
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                    invoke(num.intValue());
                    return pf0.j.f86523a;
                }
            };
            df0.g<? super Integer> gVar = new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.b
                @Override // df0.g
                public final void accept(Object obj) {
                    AIDetectionActivity.xh(aIDetectionActivity$onActivityResult$disposable$2, obj);
                }
            };
            final AIDetectionActivity$onActivityResult$disposable$3 aIDetectionActivity$onActivityResult$disposable$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.AIDetectionActivity$onActivityResult$disposable$3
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
            this.compositeDisposable.c(qVarZ.N0(gVar, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.c
                @Override // df0.g
                public final void accept(Object obj) {
                    AIDetectionActivity.vh(aIDetectionActivity$onActivityResult$disposable$3, obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null) {
            view.getId();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        initData();
        initView();
        ph();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.e();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        AIDetectionFunctionListAdapter aIDetectionFunctionListAdapter = this.listAdapter;
        if (aIDetectionFunctionListAdapter == null) {
            kotlin.jvm.internal.j.y("listAdapter");
            aIDetectionFunctionListAdapter = null;
        }
        aIDetectionFunctionListAdapter.notifyDataSetChanged();
    }

    public final void yh(CloudVideoViewModel cloudVideoViewModel) {
        kotlin.jvm.internal.j.h(cloudVideoViewModel, "<set-?>");
        this.mVideoCloudViewModel = cloudVideoViewModel;
    }

    public final void zh(AIDetectionViewModel aIDetectionViewModel) {
        kotlin.jvm.internal.j.h(aIDetectionViewModel, "<set-?>");
        this.mViewModel = aIDetectionViewModel;
    }
}
