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
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.ActivityGlassDetectionBinding;
import com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.GlassDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GlassDetectionActivity extends AppCompatActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.a f53870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityGlassDetectionBinding f53873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GlassDetectionViewModel f53874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudVideoViewModel f53875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f53876g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f53877i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckBox f53878k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f53879o;

    class a implements Observer<List<OrderInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            GlassDetectionActivity.this.f53875f.d1().removeObserver(this);
            if (GlassDetectionActivity.this.f53875f.X0(list)) {
                BillingDialogActivity.fh(GlassDetectionActivity.this, com.tplink.libbaseui.base.utils.v.D());
            } else {
                GlassDetectionActivity glassDetectionActivity = GlassDetectionActivity.this;
                BillingDialogActivity.fh(glassDetectionActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(glassDetectionActivity.f53871b), com.tplink.iot.Utils.iot.m.r(GlassDetectionActivity.this.f53871b)));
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
        if (bool.booleanValue() && this.f53872c == 3) {
            com.tplink.iot.Utils.iot.d.j(this, this.f53871b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(int i11) {
        uo.h.p(this.f53871b, "glass_detection", g80.i.j(this.f53874e.f60470i), i11);
        this.f53874e.Y(i11 * 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(Boolean bool) {
        this.f53874e.f60472o.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Gh(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    public static void Hh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) GlassDetectionActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Ih() {
        this.f53875f.d1().observe(this, new a());
    }

    private void initData() {
        this.f53871b = getIntent().getStringExtra("device_id_md5");
        this.f53872c = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53871b;
        if (str == null) {
            str = "";
        }
        this.f53874e = (GlassDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(GlassDetectionViewModel.class);
        this.f53875f = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f53874e.J(this.f53872c);
        this.f53870a = new io.reactivex.disposables.a();
    }

    private void initView() {
        ActivityGlassDetectionBinding activityGlassDetectionBinding = (ActivityGlassDetectionBinding) DataBindingUtil.setContentView(this, R.layout.activity_glass_detection);
        this.f53873d = activityGlassDetectionBinding;
        activityGlassDetectionBinding.e(this.f53874e);
        this.f53873d.d(this);
        this.f53873d.f26985x.setOnStopTouchSeekbar(new TPSeekbar.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.p1
            @Override // com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar.b
            public final void a(int i11) {
                this.f54044a.Ch(i11);
            }
        });
        ActivityGlassDetectionBinding activityGlassDetectionBinding2 = this.f53873d;
        this.f53877i = activityGlassDetectionBinding2.f26983v;
        this.f53876g = activityGlassDetectionBinding2.f26984w;
        this.f53878k = activityGlassDetectionBinding2.f26979p;
        this.f53879o = activityGlassDetectionBinding2.f26974f;
        activityGlassDetectionBinding2.f26986y.setVisibility(com.tplink.iot.Utils.iot.m.N(this.f53871b) ? 0 : 8);
        setSupportActionBar(this.f53877i);
        this.f53877i.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54048a.Dh(view);
            }
        });
    }

    private void th() {
        this.f53874e.f60470i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.e1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53983a.uh((Boolean) obj);
            }
        });
        this.f53874e.f60472o.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.i1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54010a.vh((Boolean) obj);
            }
        });
        this.f53874e.f60473p.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.j1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54016a.wh((Boolean) obj);
            }
        });
        this.f53874e.f60471k.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.k1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54022a.xh((Integer) obj);
            }
        });
        this.f53874e.f60467e.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.l1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54026a.yh((Boolean) obj);
            }
        }));
        this.f53874e.f60468f.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.m1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54031a.zh((Boolean) obj);
            }
        }));
        this.f53874e.f60469g.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.n1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54035a.Ah((String) obj);
            }
        }));
        this.f53874e.f60476s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.o1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54039a.Bh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(Boolean bool) {
        this.f53878k.setChecked(bool.booleanValue());
        this.f53876g.setVisibility(bool.booleanValue() ? 0 : 8);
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
        this.f53873d.f26985x.setmProgress(num.intValue() / 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Boolean bool) {
        if (bool.booleanValue()) {
            TrialDialogActivity.gh(this, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this.f53871b), com.tplink.iot.Utils.iot.m.r(this.f53871b)));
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
            this.f53870a.c(com.tplink.iot.Utils.iot.m.z(this.f53871b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.f1
                @Override // h80.b
                public final void a(Object obj) {
                    this.f53990a.Eh((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.g1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    GlassDetectionActivity.Fh((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.h1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    GlassDetectionActivity.Gh((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.glass_detection_switch) {
            return;
        }
        uo.h.p(this.f53871b, "glass_detection", !g80.i.j(this.f53874e.f60470i), ((Integer) g80.i.f(this.f53874e.f60471k, 10)).intValue() / 10);
        if (g80.i.j(this.f53874e.f60470i)) {
            this.f53874e.X();
        } else {
            this.f53878k.setChecked(false);
            this.f53874e.G();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        th();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f53870a.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Fh(Integer num) throws Exception {
    }
}
