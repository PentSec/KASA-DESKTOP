package com.tplink.iot.view.ipcamera.setting.aidetection;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.ActivityHprDetectionBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.HprDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class HprDetectionActivity extends AppCompatActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.a f53881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityHprDetectionBinding f53884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HprDetectionViewModel f53885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudVideoViewModel f53886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Toolbar f53887g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CheckBox f53888i;

    class a implements Observer<List<OrderInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            HprDetectionActivity.this.f53886f.d1().removeObserver(this);
            if (HprDetectionActivity.this.f53886f.X0(list)) {
                BillingDialogActivity.fh(HprDetectionActivity.this, com.tplink.libbaseui.base.utils.v.D());
            } else {
                HprDetectionActivity hprDetectionActivity = HprDetectionActivity.this;
                BillingDialogActivity.fh(hprDetectionActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(hprDetectionActivity.f53882b), com.tplink.iot.Utils.iot.m.r(HprDetectionActivity.this.f53882b)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Ah(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(Boolean bool) {
        this.f53885e.f60489g.postValue(bool);
    }

    public static void Dh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) HprDetectionActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Eh() {
        this.f53886f.d1().observe(this, new a());
    }

    private void initData() {
        this.f53882b = getIntent().getStringExtra("device_id_md5");
        this.f53883c = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53882b;
        if (str == null) {
            str = "";
        }
        this.f53885e = (HprDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(HprDetectionViewModel.class);
        this.f53886f = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f53885e.E(this.f53883c);
        this.f53881a = new io.reactivex.disposables.a();
    }

    private void initView() {
        ActivityHprDetectionBinding activityHprDetectionBinding = (ActivityHprDetectionBinding) DataBindingUtil.setContentView(this, R.layout.activity_hpr_detection);
        this.f53884d = activityHprDetectionBinding;
        activityHprDetectionBinding.e(this.f53885e);
        this.f53884d.d(this);
        ActivityHprDetectionBinding activityHprDetectionBinding2 = this.f53884d;
        Toolbar toolbar = activityHprDetectionBinding2.f27081q;
        this.f53887g = toolbar;
        this.f53888i = activityHprDetectionBinding2.f27077i;
        setSupportActionBar(toolbar);
        this.f53887g.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54052a.zh(view);
            }
        });
    }

    private void rh() {
        this.f53885e.f60488f.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.w1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54072a.sh((Boolean) obj);
            }
        });
        this.f53885e.f60489g.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.x1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54077a.th((Boolean) obj);
            }
        });
        this.f53885e.f60490i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.y1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54082a.uh((Boolean) obj);
            }
        });
        this.f53885e.f60485c.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.z1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54087a.vh((Boolean) obj);
            }
        }));
        this.f53885e.f60486d.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.a2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53963a.wh((Boolean) obj);
            }
        }));
        this.f53885e.f60487e.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.b2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53968a.xh((String) obj);
            }
        }));
        this.f53885e.f60492o.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.s1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54057a.yh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(Boolean bool) {
        this.f53888i.setChecked(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th(Boolean bool) {
        if (bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(Boolean bool) {
        if (bool.booleanValue()) {
            TrialDialogActivity.gh(this, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this.f53882b), com.tplink.iot.Utils.iot.m.r(this.f53882b)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(Boolean bool) {
        if (bool.booleanValue()) {
            Eh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(String str) {
        if (str != null) {
            TSnackbar.y(this, str, -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Boolean bool) {
        if (bool.booleanValue() && this.f53883c == 3) {
            com.tplink.iot.Utils.iot.d.j(this, this.f53882b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(View view) {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            this.f53881a.c(com.tplink.iot.Utils.iot.m.z(this.f53882b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.t1
                @Override // h80.b
                public final void a(Object obj) {
                    this.f54062a.Bh((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.u1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    HprDetectionActivity.Ch((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.v1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    HprDetectionActivity.Ah((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.hpr_detection_switch) {
            return;
        }
        if (g80.i.j(this.f53885e.f60488f)) {
            this.f53885e.O();
        } else {
            this.f53888i.setChecked(false);
            this.f53885e.B();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        rh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f53881a.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Ch(Integer num) throws Exception {
    }
}
