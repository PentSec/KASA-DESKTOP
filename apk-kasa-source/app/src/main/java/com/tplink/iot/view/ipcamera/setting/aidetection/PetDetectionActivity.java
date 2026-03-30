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
import com.tplink.iot.databinding.ActivityPetDetectionBinding;
import com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.PetDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import com.tplink.libtapocameranetwork.model.ComponentType;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PetDetectionActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.a f53918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityPetDetectionBinding f53921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PetDetectionViewModel f53922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudVideoViewModel f53923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f53924g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f53925i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckBox f53926k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f53927o;

    class a implements Observer<List<OrderInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            PetDetectionActivity.this.f53923f.d1().removeObserver(this);
            if (PetDetectionActivity.this.f53923f.X0(list)) {
                BillingDialogActivity.fh(PetDetectionActivity.this, com.tplink.libbaseui.base.utils.v.D());
            } else {
                PetDetectionActivity petDetectionActivity = PetDetectionActivity.this;
                BillingDialogActivity.fh(petDetectionActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(petDetectionActivity.f53919b), com.tplink.iot.Utils.iot.m.r(PetDetectionActivity.this.f53919b)));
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
        if (bool.booleanValue() && this.f53920c == 3) {
            com.tplink.iot.Utils.iot.d.j(this, this.f53919b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(int i11) {
        uo.h.p(this.f53919b, ComponentType.PET_DETECTION.getComponentName(), g80.i.j(this.f53922e.f60536i), i11);
        this.f53922e.Y(i11 * 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(Boolean bool) {
        this.f53922e.f60538o.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Gh(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    public static void Hh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) PetDetectionActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Ih() {
        this.f53923f.d1().observe(this, new a());
    }

    private void initData() {
        this.f53919b = getIntent().getStringExtra("device_id_md5");
        this.f53920c = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53919b;
        if (str == null) {
            str = "";
        }
        this.f53922e = (PetDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(PetDetectionViewModel.class);
        this.f53923f = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f53922e.J(this.f53920c);
        this.f53918a = new io.reactivex.disposables.a();
    }

    private void initView() {
        ActivityPetDetectionBinding activityPetDetectionBinding = (ActivityPetDetectionBinding) DataBindingUtil.setContentView(this, R.layout.activity_pet_detection);
        this.f53921d = activityPetDetectionBinding;
        activityPetDetectionBinding.e(this.f53922e);
        this.f53921d.d(this);
        this.f53921d.f28700x.setOnStopTouchSeekbar(new TPSeekbar.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.l3
            @Override // com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar.b
            public final void a(int i11) {
                this.f54028a.Ch(i11);
            }
        });
        ActivityPetDetectionBinding activityPetDetectionBinding2 = this.f53921d;
        this.f53927o = activityPetDetectionBinding2.f28686c;
        this.f53925i = activityPetDetectionBinding2.f28694p;
        this.f53924g = activityPetDetectionBinding2.f28698v;
        this.f53926k = activityPetDetectionBinding2.f28699w;
        activityPetDetectionBinding2.f28701y.setVisibility(com.tplink.iot.Utils.iot.m.N(this.f53919b) ? 0 : 8);
        setSupportActionBar(this.f53925i);
        this.f53925i.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.m3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54033a.Dh(view);
            }
        });
        if (vv.c.N(com.tplink.iot.Utils.iot.m.p(this.f53919b))) {
            this.f53921d.f28693o.setText(R.string.ai_detection_animal_detection);
            this.f53921d.f28691i.setText(R.string.ai_detection_animal_detection);
        }
    }

    private void th() {
        this.f53922e.f60536i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.j3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54018a.uh((Boolean) obj);
            }
        });
        this.f53922e.f60538o.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.n3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54037a.vh((Boolean) obj);
            }
        });
        this.f53922e.f60539p.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.o3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54041a.wh((Boolean) obj);
            }
        });
        this.f53922e.f60537k.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.p3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54045a.xh((Integer) obj);
            }
        });
        this.f53922e.f60533e.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.q3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54049a.yh((Boolean) obj);
            }
        }));
        this.f53922e.f60534f.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.r3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54054a.zh((Boolean) obj);
            }
        }));
        this.f53922e.f60535g.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.s3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54059a.Ah((String) obj);
            }
        }));
        this.f53922e.f60542s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.t3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54064a.Bh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(Boolean bool) {
        this.f53926k.setChecked(bool.booleanValue());
        this.f53924g.setVisibility(bool.booleanValue() ? 0 : 8);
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
        this.f53921d.f28700x.setmProgress(num.intValue() / 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Boolean bool) {
        if (bool.booleanValue()) {
            TrialDialogActivity.gh(this, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this.f53919b), com.tplink.iot.Utils.iot.m.r(this.f53919b)));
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
            this.f53918a.c(com.tplink.iot.Utils.iot.m.z(this.f53919b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.u3
                @Override // h80.b
                public final void a(Object obj) {
                    this.f54068a.Eh((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.v3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    PetDetectionActivity.Fh((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.k3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    PetDetectionActivity.Gh((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.pet_detection_switch) {
            return;
        }
        uo.h.p(this.f53919b, ComponentType.PET_DETECTION.getComponentName(), !g80.i.j(this.f53922e.f60536i), ((Integer) g80.i.f(this.f53922e.f60537k, 10)).intValue() / 10);
        if (g80.i.j(this.f53922e.f60536i)) {
            this.f53922e.X();
        } else {
            this.f53926k.setChecked(false);
            this.f53922e.G();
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
        this.f53918a.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Fh(Integer num) throws Exception {
    }
}
