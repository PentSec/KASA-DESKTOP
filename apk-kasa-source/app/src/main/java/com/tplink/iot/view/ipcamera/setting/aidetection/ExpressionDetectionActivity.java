package com.tplink.iot.view.ipcamera.setting.aidetection;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.ActivityExpressionDetectionBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.ExpressionDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ExpressionDetectionActivity extends AppCompatActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.a f53860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityExpressionDetectionBinding f53863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ExpressionDetectionViewModel f53864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudVideoViewModel f53865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Toolbar f53866g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CheckBox f53867i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f53868k;

    class a implements Observer<List<OrderInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            ExpressionDetectionActivity.this.f53865f.d1().removeObserver(this);
            if (ExpressionDetectionActivity.this.f53865f.X0(list)) {
                BillingDialogActivity.fh(ExpressionDetectionActivity.this, com.tplink.libbaseui.base.utils.v.D());
            } else {
                ExpressionDetectionActivity expressionDetectionActivity = ExpressionDetectionActivity.this;
                BillingDialogActivity.fh(expressionDetectionActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(expressionDetectionActivity.f53861b), com.tplink.iot.Utils.iot.m.r(ExpressionDetectionActivity.this.f53861b)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Ah(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(Boolean bool) {
        this.f53864e.f60455g.postValue(bool);
    }

    public static void Dh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) ExpressionDetectionActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Eh() {
        this.f53865f.d1().observe(this, new a());
    }

    private void initData() {
        this.f53861b = getIntent().getStringExtra("device_id_md5");
        this.f53862c = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53861b;
        if (str == null) {
            str = "";
        }
        this.f53864e = (ExpressionDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(ExpressionDetectionViewModel.class);
        this.f53865f = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f53864e.E(this.f53862c);
        this.f53860a = new io.reactivex.disposables.a();
    }

    private void initView() {
        ActivityExpressionDetectionBinding activityExpressionDetectionBinding = (ActivityExpressionDetectionBinding) DataBindingUtil.setContentView(this, R.layout.activity_expression_detection);
        this.f53863d = activityExpressionDetectionBinding;
        activityExpressionDetectionBinding.e(this.f53864e);
        this.f53863d.d(this);
        ActivityExpressionDetectionBinding activityExpressionDetectionBinding2 = this.f53863d;
        Toolbar toolbar = activityExpressionDetectionBinding2.f26772q;
        this.f53866g = toolbar;
        this.f53867i = activityExpressionDetectionBinding2.f26768i;
        this.f53868k = activityExpressionDetectionBinding2.f26765e;
        setSupportActionBar(toolbar);
        this.f53866g.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54066a.zh(view);
            }
        });
    }

    private void rh() {
        this.f53864e.f60454f.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.x0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54076a.sh((Boolean) obj);
            }
        });
        this.f53864e.f60455g.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.y0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54081a.th((Boolean) obj);
            }
        });
        this.f53864e.f60456i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.z0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54086a.uh((Boolean) obj);
            }
        });
        this.f53864e.f60451c.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.a1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53962a.vh((Boolean) obj);
            }
        }));
        this.f53864e.f60452d.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.b1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53967a.wh((Boolean) obj);
            }
        }));
        this.f53864e.f60453e.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.c1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53971a.xh((String) obj);
            }
        }));
        this.f53864e.f60458o.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.d1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53976a.yh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(Boolean bool) {
        this.f53867i.setChecked(bool.booleanValue());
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
            TrialDialogActivity.gh(this, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this.f53861b), com.tplink.iot.Utils.iot.m.r(this.f53861b)));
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
        if (bool.booleanValue() && this.f53862c == 3) {
            com.tplink.iot.Utils.iot.d.j(this, this.f53861b);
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
            this.f53860a.c(com.tplink.iot.Utils.iot.m.z(this.f53861b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.t0
                @Override // h80.b
                public final void a(Object obj) {
                    this.f54061a.Bh((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.v0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    ExpressionDetectionActivity.Ch((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.w0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    ExpressionDetectionActivity.Ah((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.expression_detection_switch) {
            return;
        }
        if (g80.i.j(this.f53864e.f60454f)) {
            this.f53864e.O();
        } else {
            this.f53867i.setChecked(false);
            this.f53864e.B();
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
        this.f53860a.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Ch(Integer num) throws Exception {
    }
}
