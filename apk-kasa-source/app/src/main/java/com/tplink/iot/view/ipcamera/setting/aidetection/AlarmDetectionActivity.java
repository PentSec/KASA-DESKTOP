package com.tplink.iot.view.ipcamera.setting.aidetection;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.ActivityAlarmDetectionBinding;
import com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AlarmDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AlarmDetectionActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.a f53831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityAlarmDetectionBinding f53834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AlarmDetectionViewModel f53835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudVideoViewModel f53836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f53837g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f53838i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckBox f53839k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f53840o;

    class a implements Observer<List<OrderInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            AlarmDetectionActivity.this.f53836f.d1().removeObserver(this);
            if (AlarmDetectionActivity.this.f53836f.X0(list)) {
                BillingDialogActivity.fh(AlarmDetectionActivity.this, com.tplink.libbaseui.base.utils.v.D());
            } else {
                AlarmDetectionActivity alarmDetectionActivity = AlarmDetectionActivity.this;
                BillingDialogActivity.fh(alarmDetectionActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(alarmDetectionActivity.f53832b), com.tplink.iot.Utils.iot.m.r(AlarmDetectionActivity.this.f53832b)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah(String str) {
        if (str != null) {
            TSnackbar.y(this, str, -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(Boolean bool) {
        if (bool.booleanValue() && this.f53833c == 3) {
            com.tplink.iot.Utils.iot.d.j(this, this.f53832b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(int i11) {
        uo.h.p(this.f53832b, "smokealarm_detection", g80.i.j(this.f53835e.f60414i), i11);
        this.f53835e.Y(i11 * 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(Boolean bool) {
        this.f53835e.f60416o.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Gh(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    public static void Hh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) AlarmDetectionActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Ih() {
        this.f53836f.d1().observe(this, new a());
    }

    private void initData() {
        this.f53832b = getIntent().getStringExtra("device_id_md5");
        this.f53833c = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53832b;
        if (str == null) {
            str = "";
        }
        this.f53835e = (AlarmDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(AlarmDetectionViewModel.class);
        this.f53836f = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f53835e.J(this.f53833c);
        this.f53831a = new io.reactivex.disposables.a();
    }

    private void initView() {
        ActivityAlarmDetectionBinding activityAlarmDetectionBinding = (ActivityAlarmDetectionBinding) DataBindingUtil.setContentView(this, R.layout.activity_alarm_detection);
        this.f53834d = activityAlarmDetectionBinding;
        activityAlarmDetectionBinding.e(this.f53835e);
        this.f53834d.d(this);
        this.f53834d.f25453s.setOnStopTouchSeekbar(new TPSeekbar.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.l
            @Override // com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar.b
            public final void a(int i11) {
                this.f54024a.Ch(i11);
            }
        });
        ActivityAlarmDetectionBinding activityAlarmDetectionBinding2 = this.f53834d;
        this.f53838i = activityAlarmDetectionBinding2.f25451q;
        this.f53837g = activityAlarmDetectionBinding2.f25452r;
        this.f53839k = activityAlarmDetectionBinding2.f25447i;
        this.f53840o = activityAlarmDetectionBinding2.f25442c;
        activityAlarmDetectionBinding2.f25457y.setVisibility(com.tplink.iot.Utils.iot.m.N(this.f53832b) ? 0 : 8);
        setSupportActionBar(this.f53838i);
        this.f53838i.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54042a.Dh(view);
            }
        });
    }

    private void th() {
        this.f53835e.f60414i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54046a.uh((Boolean) obj);
            }
        });
        this.f53835e.f60416o.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54050a.vh((Boolean) obj);
            }
        });
        this.f53835e.f60417p.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54055a.wh((Boolean) obj);
            }
        });
        this.f53835e.f60415k.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54060a.xh((Integer) obj);
            }
        });
        this.f53835e.f60411e.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54065a.yh((Boolean) obj);
            }
        }));
        this.f53835e.f60412f.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54069a.zh((Boolean) obj);
            }
        }));
        this.f53835e.f60413g.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54071a.Ah((String) obj);
            }
        }));
        this.f53835e.f60420s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54075a.Bh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(Boolean bool) {
        this.f53839k.setChecked(bool.booleanValue());
        this.f53837g.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(Boolean bool) {
        if (bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(Integer num) {
        this.f53834d.f25453s.setmProgress(num.intValue() / 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Boolean bool) {
        if (bool.booleanValue()) {
            TrialDialogActivity.gh(this, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this.f53832b), com.tplink.iot.Utils.iot.m.r(this.f53832b)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(Boolean bool) {
        if (bool.booleanValue()) {
            Ih();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            this.f53831a.c(com.tplink.iot.Utils.iot.m.z(this.f53832b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.m
                @Override // h80.b
                public final void a(Object obj) {
                    this.f54029a.Eh((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.n
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    AlarmDetectionActivity.Fh((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.o
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    AlarmDetectionActivity.Gh((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.alarm_detection_switch) {
            return;
        }
        uo.h.p(this.f53832b, "smokealarm_detection", !g80.i.j(this.f53835e.f60414i), ((Integer) g80.i.f(this.f53835e.f60415k, 10)).intValue() / 10);
        if (g80.i.j(this.f53835e.f60414i)) {
            this.f53835e.X();
        } else {
            this.f53839k.setChecked(false);
            this.f53835e.G();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        th();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f53831a.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Fh(Integer num) throws Exception {
    }
}
