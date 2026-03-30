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
import com.tplink.iot.databinding.ActivityBarkDetectionBinding;
import com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.BarkDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class BarkDetectionActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.a f53849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityBarkDetectionBinding f53852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BarkDetectionViewModel f53853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudVideoViewModel f53854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f53855g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f53856i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckBox f53857k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f53858o;

    class a implements Observer<List<OrderInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            BarkDetectionActivity.this.f53854f.d1().removeObserver(this);
            if (BarkDetectionActivity.this.f53854f.X0(list)) {
                BillingDialogActivity.fh(BarkDetectionActivity.this, com.tplink.libbaseui.base.utils.v.D());
            } else {
                BarkDetectionActivity barkDetectionActivity = BarkDetectionActivity.this;
                BillingDialogActivity.fh(barkDetectionActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(barkDetectionActivity.f53850b), com.tplink.iot.Utils.iot.m.r(BarkDetectionActivity.this.f53850b)));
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
        if (bool.booleanValue() && this.f53851c == 3) {
            com.tplink.iot.Utils.iot.d.j(this, this.f53850b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(int i11) {
        uo.h.p(this.f53850b, "bark_detection", g80.i.j(this.f53853e.f60434i), i11);
        this.f53853e.Y(i11 * 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(Boolean bool) {
        this.f53853e.f60436o.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Gh(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    public static void Hh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) BarkDetectionActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Ih() {
        this.f53854f.d1().observe(this, new a());
    }

    private void initData() {
        this.f53850b = getIntent().getStringExtra("device_id_md5");
        this.f53851c = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53850b;
        if (str == null) {
            str = "";
        }
        this.f53853e = (BarkDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(BarkDetectionViewModel.class);
        this.f53854f = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f53853e.J(this.f53851c);
        this.f53849a = new io.reactivex.disposables.a();
    }

    private void initView() {
        ActivityBarkDetectionBinding activityBarkDetectionBinding = (ActivityBarkDetectionBinding) DataBindingUtil.setContentView(this, R.layout.activity_bark_detection);
        this.f53852d = activityBarkDetectionBinding;
        activityBarkDetectionBinding.e(this.f53853e);
        this.f53852d.d(this);
        this.f53852d.f25723s.setOnStopTouchSeekbar(new TPSeekbar.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.g0
            @Override // com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar.b
            public final void a(int i11) {
                this.f53995a.Ch(i11);
            }
        });
        ActivityBarkDetectionBinding activityBarkDetectionBinding2 = this.f53852d;
        this.f53856i = activityBarkDetectionBinding2.f25721q;
        this.f53855g = activityBarkDetectionBinding2.f25722r;
        this.f53857k = activityBarkDetectionBinding2.f25717i;
        this.f53858o = activityBarkDetectionBinding2.f25712c;
        activityBarkDetectionBinding2.f25727y.setVisibility(com.tplink.iot.Utils.iot.m.N(this.f53850b) ? 0 : 8);
        setSupportActionBar(this.f53856i);
        this.f53856i.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54021a.Dh(view);
            }
        });
    }

    private void th() {
        this.f53853e.f60434i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54025a.uh((Boolean) obj);
            }
        });
        this.f53853e.f60436o.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54030a.vh((Boolean) obj);
            }
        });
        this.f53853e.f60437p.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.n0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54034a.wh((Boolean) obj);
            }
        });
        this.f53853e.f60435k.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.o0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54038a.xh((Integer) obj);
            }
        });
        this.f53853e.f60431e.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.p0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54043a.yh((Boolean) obj);
            }
        }));
        this.f53853e.f60432f.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54047a.zh((Boolean) obj);
            }
        }));
        this.f53853e.f60433g.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.r0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54051a.Ah((String) obj);
            }
        }));
        this.f53853e.f60440s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54056a.Bh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(Boolean bool) {
        this.f53857k.setChecked(bool.booleanValue());
        this.f53855g.setVisibility(bool.booleanValue() ? 0 : 8);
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
        this.f53852d.f25723s.setmProgress(num.intValue() / 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Boolean bool) {
        if (bool.booleanValue()) {
            TrialDialogActivity.gh(this, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this.f53850b), com.tplink.iot.Utils.iot.m.r(this.f53850b)));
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
            this.f53849a.c(com.tplink.iot.Utils.iot.m.z(this.f53850b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.h0
                @Override // h80.b
                public final void a(Object obj) {
                    this.f54003a.Eh((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.i0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    BarkDetectionActivity.Fh((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.j0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    BarkDetectionActivity.Gh((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.bark_detection_switch) {
            return;
        }
        uo.h.p(this.f53850b, "bark_detection", !g80.i.j(this.f53853e.f60434i), ((Integer) g80.i.f(this.f53853e.f60435k, 10)).intValue() / 10);
        if (g80.i.j(this.f53853e.f60434i)) {
            this.f53853e.X();
        } else {
            this.f53857k.setChecked(false);
            this.f53853e.G();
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
        this.f53849a.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Fh(Integer num) throws Exception {
    }
}
