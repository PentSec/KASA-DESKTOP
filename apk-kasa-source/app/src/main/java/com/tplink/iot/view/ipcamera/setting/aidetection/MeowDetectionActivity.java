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
import com.tplink.iot.databinding.ActivityMeowDetectionBinding;
import com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.MeowDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MeowDetectionActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.a f53898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityMeowDetectionBinding f53901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MeowDetectionViewModel f53902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudVideoViewModel f53903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f53904g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f53905i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckBox f53906k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f53907o;

    class a implements Observer<List<OrderInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            MeowDetectionActivity.this.f53903f.d1().removeObserver(this);
            if (MeowDetectionActivity.this.f53903f.X0(list)) {
                BillingDialogActivity.fh(MeowDetectionActivity.this, com.tplink.libbaseui.base.utils.v.D());
            } else {
                MeowDetectionActivity meowDetectionActivity = MeowDetectionActivity.this;
                BillingDialogActivity.fh(meowDetectionActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(meowDetectionActivity.f53899b), com.tplink.iot.Utils.iot.m.r(MeowDetectionActivity.this.f53899b)));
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
        if (bool.booleanValue() && this.f53900c == 3) {
            com.tplink.iot.Utils.iot.d.j(this, this.f53899b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(int i11) {
        uo.h.p(this.f53899b, "meow_detection", g80.i.j(this.f53902e.f60504i), i11);
        this.f53902e.Y(i11 * 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(Boolean bool) {
        this.f53902e.f60506o.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Gh(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    public static void Hh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) MeowDetectionActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Ih() {
        this.f53903f.d1().observe(this, new a());
    }

    private void initData() {
        this.f53899b = getIntent().getStringExtra("device_id_md5");
        this.f53900c = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53899b;
        if (str == null) {
            str = "";
        }
        this.f53902e = (MeowDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(MeowDetectionViewModel.class);
        this.f53903f = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f53902e.J(this.f53900c);
        this.f53898a = new io.reactivex.disposables.a();
    }

    private void initView() {
        ActivityMeowDetectionBinding activityMeowDetectionBinding = (ActivityMeowDetectionBinding) DataBindingUtil.setContentView(this, R.layout.activity_meow_detection);
        this.f53901d = activityMeowDetectionBinding;
        activityMeowDetectionBinding.e(this.f53902e);
        this.f53901d.d(this);
        this.f53901d.f28306x.setOnStopTouchSeekbar(new TPSeekbar.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.r2
            @Override // com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar.b
            public final void a(int i11) {
                this.f54053a.Ch(i11);
            }
        });
        ActivityMeowDetectionBinding activityMeowDetectionBinding2 = this.f53901d;
        this.f53905i = activityMeowDetectionBinding2.f28304v;
        this.f53904g = activityMeowDetectionBinding2.f28305w;
        this.f53906k = activityMeowDetectionBinding2.f28300p;
        this.f53907o = activityMeowDetectionBinding2.f28295f;
        activityMeowDetectionBinding2.f28307y.setVisibility(com.tplink.iot.Utils.iot.m.N(this.f53899b) ? 0 : 8);
        setSupportActionBar(this.f53905i);
        this.f53905i.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.s2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54058a.Dh(view);
            }
        });
    }

    private void th() {
        this.f53902e.f60504i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.t2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54063a.uh((Boolean) obj);
            }
        });
        this.f53902e.f60506o.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.u2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54067a.vh((Boolean) obj);
            }
        });
        this.f53902e.f60507p.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.v2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54070a.wh((Boolean) obj);
            }
        });
        this.f53902e.f60505k.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.w2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54073a.xh((Integer) obj);
            }
        });
        this.f53902e.f60501e.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.x2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54078a.yh((Boolean) obj);
            }
        }));
        this.f53902e.f60502f.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.m2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54032a.zh((Boolean) obj);
            }
        }));
        this.f53902e.f60503g.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.n2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54036a.Ah((String) obj);
            }
        }));
        this.f53902e.f60510s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.o2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54040a.Bh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(Boolean bool) {
        this.f53906k.setChecked(bool.booleanValue());
        this.f53904g.setVisibility(bool.booleanValue() ? 0 : 8);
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
        this.f53901d.f28306x.setmProgress(num.intValue() / 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Boolean bool) {
        if (bool.booleanValue()) {
            TrialDialogActivity.gh(this, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this.f53899b), com.tplink.iot.Utils.iot.m.r(this.f53899b)));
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
            this.f53898a.c(com.tplink.iot.Utils.iot.m.z(this.f53899b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.l2
                @Override // h80.b
                public final void a(Object obj) {
                    this.f54027a.Eh((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.p2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    MeowDetectionActivity.Fh((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.q2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    MeowDetectionActivity.Gh((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.meow_detection_switch) {
            return;
        }
        uo.h.p(this.f53899b, "meow_detection", !g80.i.j(this.f53902e.f60504i), ((Integer) g80.i.f(this.f53902e.f60505k, 10)).intValue() / 10);
        if (g80.i.j(this.f53902e.f60504i)) {
            this.f53902e.X();
        } else {
            this.f53906k.setChecked(false);
            this.f53902e.G();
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
        this.f53898a.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Fh(Integer num) throws Exception {
    }
}
