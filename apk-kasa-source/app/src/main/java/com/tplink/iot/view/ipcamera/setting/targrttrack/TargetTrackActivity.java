package com.tplink.iot.view.ipcamera.setting.targrttrack;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.ActivityTargetTrackBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.targettrack.TargetTrackViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.r;
import com.tplink.libbaseui.base.utils.v;
import g80.i;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import uo.z;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: TargetTrackActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 82\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b7\u00105J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0019\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0002H\u0002J\u0012\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\u000e\u001a\u00020\u0002H\u0014J\"\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0015\u001a\u00020\u0002H\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u00106\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b2\u00103\u0012\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/targrttrack/TargetTrackActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initData", "initView", "vh", "", "curSwitchDetectionEnable", "lh", "(Ljava/lang/Boolean;)V", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStart", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "onDestroy", "", "a", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "Lcom/tplink/iot/viewmodel/ipcamera/setting/targettrack/TargetTrackViewModel;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/setting/targettrack/TargetTrackViewModel;", "nh", "()Lcom/tplink/iot/viewmodel/ipcamera/setting/targettrack/TargetTrackViewModel;", "uh", "(Lcom/tplink/iot/viewmodel/ipcamera/setting/targettrack/TargetTrackViewModel;)V", "mViewModel", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "c", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "mh", "()Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "th", "(Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;)V", "mCloudVideoViewModel", "Lio/reactivex/disposables/a;", "d", "Lio/reactivex/disposables/a;", "compositeDisposable", "e", "I", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "<init>", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TargetTrackActivity extends BaseActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public String mDeviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public TargetTrackViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public CloudVideoViewModel mCloudVideoViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f54733f = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.targrttrack.TargetTrackActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TargetTrackActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/targrttrack/TargetTrackActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, int i11) {
            j.h(context, "context");
            j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) TargetTrackActivity.class);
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
        setMDeviceIdMD5(stringExtra);
        this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
        uh((TargetTrackViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(TargetTrackViewModel.class));
        th((CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class));
        nh().Y(this.homeAwayStatus);
        nh().b0(this);
    }

    private final void initView() {
        ActivityTargetTrackBinding activityTargetTrackBinding = (ActivityTargetTrackBinding) DataBindingUtil.setContentView(this, R.layout.activity_target_track);
        activityTargetTrackBinding.setLifecycleOwner(this);
        activityTargetTrackBinding.d(nh());
        activityTargetTrackBinding.f30153d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.targrttrack.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TargetTrackActivity.oh(this.f54735a, view);
            }
        });
        if (vv.c.Q(m.p(getMDeviceIdMD5()))) {
            activityTargetTrackBinding.f30154e.setText(R.string.target_track_introduction_c500);
        }
        setTitle(R.string.target_track_title);
    }

    private final void lh(Boolean curSwitchDetectionEnable) {
        if (j.c(curSwitchDetectionEnable, Boolean.TRUE)) {
            nh().d0(false);
        } else {
            nh().E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(TargetTrackActivity this$0, View view) {
        j.h(this$0, "this$0");
        z.U(this$0.getMDeviceIdMD5(), j.c(this$0.nh().U().getValue(), Boolean.FALSE));
        this$0.lh(this$0.nh().U().getValue());
    }

    private final void ph() {
        mh().d1().observe(this, new Observer<List<? extends OrderInfo>>() { // from class: com.tplink.iot.view.ipcamera.setting.targrttrack.TargetTrackActivity$observeOrders$1
            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(List<? extends OrderInfo> list) {
                this.f54734a.mh().d1().removeObserver(this);
                if (this.f54734a.mh().X0(list)) {
                    BillingDialogActivity.fh(this.f54734a, v.D());
                    return;
                }
                String strR = m.r(this.f54734a.getMDeviceIdMD5());
                TargetTrackActivity targetTrackActivity = this.f54734a;
                BillingDialogActivity.fh(targetTrackActivity, v.t(m.o(targetTrackActivity.getMDeviceIdMD5()), strR));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void vh() {
        i.d(nh().V(), this, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.targrttrack.e
            @Override // h80.b
            public final void a(Object obj) {
                TargetTrackActivity.wh(this.f54738a, (String) obj);
            }
        });
        i.d(nh().S(), this, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.targrttrack.f
            @Override // h80.b
            public final void a(Object obj) {
                TargetTrackActivity.xh(this.f54739a, (Boolean) obj);
            }
        });
        i.d(nh().T(), this, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.targrttrack.g
            @Override // h80.b
            public final void a(Object obj) {
                TargetTrackActivity.yh(this.f54740a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(TargetTrackActivity this$0, String str) {
        j.h(this$0, "this$0");
        TSnackbar.y(this$0, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(TargetTrackActivity this$0, Boolean it) {
        j.h(this$0, "this$0");
        j.g(it, "it");
        if (it.booleanValue()) {
            this$0.ph();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(TargetTrackActivity this$0, Boolean it) {
        j.h(this$0, "this$0");
        String strR = m.r(this$0.getMDeviceIdMD5());
        j.g(it, "it");
        if (it.booleanValue()) {
            TrialDialogActivity.gh(this$0, v.u(m.o(this$0.getMDeviceIdMD5()), strR));
        }
    }

    public final String getMDeviceIdMD5() {
        String str = this.mDeviceIdMD5;
        if (str != null) {
            return str;
        }
        j.y("mDeviceIdMD5");
        return null;
    }

    public final CloudVideoViewModel mh() {
        CloudVideoViewModel cloudVideoViewModel = this.mCloudVideoViewModel;
        if (cloudVideoViewModel != null) {
            return cloudVideoViewModel;
        }
        j.y("mCloudVideoViewModel");
        return null;
    }

    public final TargetTrackViewModel nh() {
        TargetTrackViewModel targetTrackViewModel = this.mViewModel;
        if (targetTrackViewModel != null) {
            return targetTrackViewModel;
        }
        j.y("mViewModel");
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            q<Integer> qVarZ = m.z(getMDeviceIdMD5(), false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.targrttrack.b
                @Override // h80.b
                public final void a(Object obj) {
                    TargetTrackActivity.qh((Boolean) obj);
                }
            });
            final TargetTrackActivity$onActivityResult$disposable$2 targetTrackActivity$onActivityResult$disposable$2 = new l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.targrttrack.TargetTrackActivity$onActivityResult$disposable$2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Integer num) {
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                    invoke2(num);
                    return pf0.j.f86523a;
                }
            };
            df0.g<? super Integer> gVar = new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.targrttrack.c
                @Override // df0.g
                public final void accept(Object obj) {
                    TargetTrackActivity.rh(targetTrackActivity$onActivityResult$disposable$2, obj);
                }
            };
            final TargetTrackActivity$onActivityResult$disposable$3 targetTrackActivity$onActivityResult$disposable$3 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.targrttrack.TargetTrackActivity$onActivityResult$disposable$3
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
            this.compositeDisposable.c(qVarZ.N0(gVar, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.targrttrack.d
                @Override // df0.g
                public final void accept(Object obj) {
                    TargetTrackActivity.sh(targetTrackActivity$onActivityResult$disposable$3, obj);
                }
            }));
            r.a().b();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        vh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.e();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        nh().N();
    }

    public final void setMDeviceIdMD5(String str) {
        j.h(str, "<set-?>");
        this.mDeviceIdMD5 = str;
    }

    public final void th(CloudVideoViewModel cloudVideoViewModel) {
        j.h(cloudVideoViewModel, "<set-?>");
        this.mCloudVideoViewModel = cloudVideoViewModel;
    }

    public final void uh(TargetTrackViewModel targetTrackViewModel) {
        j.h(targetTrackViewModel, "<set-?>");
        this.mViewModel = targetTrackViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(Boolean bool) {
    }
}
