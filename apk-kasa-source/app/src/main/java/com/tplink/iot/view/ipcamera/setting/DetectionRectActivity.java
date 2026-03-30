package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityDetectionRectBinding;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.DetectionRectViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class DetectionRectActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityDetectionRectBinding f53328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DetectionRectViewModel f53329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Toolbar f53330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CheckBox f53331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CheckBox f53332g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f53333i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f53334k;

    private void hh() {
        this.f53329d.f59889d.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.f3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54207a.ih((Boolean) obj);
            }
        });
        this.f53329d.f59890e.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.g3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54342a.jh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ih(Boolean bool) {
        boolean zD = org.apache.commons.lang.b.d(bool);
        this.f53331f.setChecked(zD);
        this.f53333i.setVisibility(zD ? 0 : 8);
        this.f53334k.setImageResource(R.mipmap.person_detection_image);
        if (!g80.i.j(this.f53329d.f59889d)) {
            this.f53334k.setImageResource(R.mipmap.detection_rect_off);
        } else if (g80.i.j(this.f53329d.f59890e)) {
            this.f53334k.setImageResource(R.mipmap.detection_rect_with_label);
        } else {
            this.f53334k.setImageResource(R.mipmap.detection_rect_on);
        }
    }

    private void initData() {
        this.f53326a = getIntent().getStringExtra("device_id_md5");
        this.f53327b = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53326a;
        if (str == null) {
            str = "";
        }
        this.f53329d = (DetectionRectViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(DetectionRectViewModel.class);
    }

    private void initView() {
        ActivityDetectionRectBinding activityDetectionRectBinding = (ActivityDetectionRectBinding) DataBindingUtil.setContentView(this, R.layout.activity_detection_rect);
        this.f53328c = activityDetectionRectBinding;
        activityDetectionRectBinding.e(this.f53329d);
        this.f53328c.d(this);
        ActivityDetectionRectBinding activityDetectionRectBinding2 = this.f53328c;
        Toolbar toolbar = activityDetectionRectBinding2.f26351r;
        this.f53330e = toolbar;
        this.f53331f = activityDetectionRectBinding2.f26344f;
        this.f53332g = activityDetectionRectBinding2.f26347k;
        this.f53333i = activityDetectionRectBinding2.f26349p;
        this.f53334k = activityDetectionRectBinding2.f26340b;
        setSupportActionBar(toolbar);
        this.f53330e.setCollapseIcon(2131231869);
        this.f53330e.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.h3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54355a.kh(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(Boolean bool) {
        this.f53332g.setChecked(org.apache.commons.lang.b.d(bool) && g80.i.j(this.f53329d.f59889d));
        if (!g80.i.j(this.f53329d.f59889d)) {
            this.f53334k.setImageResource(R.mipmap.detection_rect_off);
        } else if (g80.i.j(this.f53329d.f59890e)) {
            this.f53334k.setImageResource(R.mipmap.detection_rect_with_label);
        } else {
            this.f53334k.setImageResource(R.mipmap.detection_rect_on);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(View view) {
        finish();
    }

    public static void lh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) DetectionRectActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.detection_rect_info /* 2131363510 */:
                DetectionRectHelpActivity.fh(this, this.f53326a, this.f53327b);
                break;
            case R.id.detection_rect_switch /* 2131363511 */:
                this.f53329d.o();
                break;
            case R.id.detection_rect_text_switch /* 2131363514 */:
                this.f53329d.p();
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        hh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f53329d.q();
    }
}
