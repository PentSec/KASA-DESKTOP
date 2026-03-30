package com.tplink.iot.view.ipcamera.setting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityMotionRegionSettingBinding;
import com.tplink.iot.view.ipcamera.widget.ChangeableAreaView;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.MotionDetectionViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MotionRegionSettingActivity extends BaseActivity implements ChangeableAreaView.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f53494o = a30.d.a(32, AppContext.f64084c);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ChangeableAreaView f53496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MotionDetectionViewModel f53497c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f53500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ActivityMotionRegionSettingBinding f53501g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f53502i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f53495a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<ChangeableAreaView> f53498d = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f53503k = 3;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah() {
        this.f53499e = this.f53501g.f28365x.getWidth();
        this.f53500f = this.f53501g.f28365x.getHeight();
        this.f53497c.I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh() {
        this.f53496b.k();
        this.f53496b.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(List list) {
        if (list != null) {
            Mh();
            wh(list);
            this.f53497c.f60139o.set(list.size() != 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(Boolean bool) {
        if (bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(Boolean bool) {
        if (bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.j();
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(com.tplink.libtpmediaother.database.model.c cVar) {
        if (cVar == null || TextUtils.isEmpty(cVar.j())) {
            return;
        }
        String strA = vv.d.a(cVar.j());
        new com.bumptech.glide.request.g().g0(R.drawable.ic_launcher_background).n(R.drawable.ic_launcher_background);
        com.bumptech.glide.c.u(getApplication()).v(strA).I0(this.f53501g.f28367z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh(List list) {
        this.f53499e = this.f53501g.f28365x.getWidth();
        this.f53500f = this.f53501g.f28365x.getHeight();
        Mh();
        Kh();
        this.f53497c.f60132c.setValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ih(View view) {
        onBackPressed();
    }

    public static void Jh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) MotionRegionSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Kh() {
        z70.o.p(this.f53497c.J(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.b8
            @Override // h80.b
            public final void a(Object obj) {
                this.f54099a.Gh((com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L9() {
        ArrayList arrayList = new ArrayList();
        n20.e eVar = new n20.e();
        eVar.g(0);
        eVar.h(0);
        eVar.e(10000);
        eVar.f(10000);
        arrayList.add(eVar);
        this.f53497c.k0(arrayList);
    }

    private void Lh() {
        if (this.f53498d.isEmpty()) {
            new UniversalDialog.a().r(getString(R.string.no_zones_alert)).t(getString(R.string.action_cancel)).s(null).v(getString(R.string.common_save)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.y7
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f54829a.L9();
                }
            }).n(true).m().show(getSupportFragmentManager(), "REGION");
        } else {
            this.f53497c.k0(sh());
        }
    }

    private void Mh() {
        this.f53497c.f60138k.set(true);
        for (ChangeableAreaView changeableAreaView : this.f53498d) {
            if (changeableAreaView != null) {
                this.f53501g.f28365x.removeView(changeableAreaView);
            }
        }
        this.f53497c.f60139o.set(false);
        this.f53497c.f60140p.set(false);
        this.f53498d.clear();
        this.f53495a = 0;
    }

    public static void Nh(Activity activity, boolean z11) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(android.R.id.content);
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt instanceof ViewGroup) {
                childAt.setFitsSystemWindows(z11);
                ((ViewGroup) childAt).setClipToPadding(z11);
            }
        }
    }

    private void Oh() {
        Toolbar toolbar = this.f53501g.H;
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.t7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f54699a.Ih(view);
                }
            });
        }
    }

    private void Ph() {
        float f11;
        float f12;
        float f13;
        float f14;
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f53502i).getCameraDevice();
        if (zh()) {
            getWindow().getDecorView().setSystemUiVisibility(0);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags &= -1025;
            getWindow().setAttributes(attributes);
            getWindow().clearFlags(512);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f53501g.f28365x.getLayoutParams();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            int iA = z70.t.a(this, 150.0f);
            int iA2 = z70.t.a(this, 64.0f);
            marginLayoutParams.height = displayMetrics.heightPixels - iA2;
            if (cameraDevice == null || !TextUtils.equals(cameraDevice.getViewRatio(), VideoRatio.WIDTH_HEIGHT_4_3.getValue())) {
                f11 = displayMetrics.heightPixels - iA2;
                f12 = 0.5625f;
            } else {
                f11 = displayMetrics.heightPixels - iA2;
                f12 = 0.75f;
            }
            marginLayoutParams.width = Math.max(iA, (int) (f11 / f12));
            return;
        }
        getWindow().getDecorView().setSystemUiVisibility(0);
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        attributes2.flags &= -1025;
        getWindow().setAttributes(attributes2);
        getWindow().clearFlags(512);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f53501g.f28365x.getLayoutParams();
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics2);
        marginLayoutParams2.width = displayMetrics2.widthPixels;
        int iA3 = z70.t.a(this, 216.0f);
        int iA4 = z70.t.a(this, 30.0f);
        if (cameraDevice == null || !TextUtils.equals(cameraDevice.getViewRatio(), VideoRatio.WIDTH_HEIGHT_4_3.getValue())) {
            f13 = displayMetrics2.widthPixels - iA4;
            f14 = 1.7777778f;
        } else {
            f13 = displayMetrics2.widthPixels - iA4;
            f14 = 1.3333334f;
        }
        marginLayoutParams2.height = Math.max(iA3, ((int) (f13 / f14)) + iA4);
    }

    private void Qh() {
        int i11 = this.f53495a;
        if (i11 < 0 || i11 >= 14) {
            this.f53497c.f60138k.set(false);
        } else {
            this.f53497c.f60138k.set(true);
        }
    }

    private void Rh(ChangeableAreaView changeableAreaView) {
        ChangeableAreaView changeableAreaView2 = this.f53496b;
        if (changeableAreaView2 != null) {
            changeableAreaView2.i(false);
        }
        this.f53496b = changeableAreaView;
        changeableAreaView.i(true);
    }

    private void initData() {
        this.f53502i = getIntent().getStringExtra("device_id_md5");
        this.f53503k = getIntent().getIntExtra("detection_home_mode", 3);
        this.f53501g = (ActivityMotionRegionSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_motion_region_setting);
        MotionDetectionViewModel motionDetectionViewModel = (MotionDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f53502i)).get(MotionDetectionViewModel.class);
        this.f53497c = motionDetectionViewModel;
        motionDetectionViewModel.K(this.f53503k);
    }

    private void initView() {
        this.f53501g.e(this.f53497c);
        this.f53501g.d(new z7(this));
        th(zh());
        Ph();
        Oh();
        uh();
        Kh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.add_region /* 2131362025 */:
            case R.id.add_region_lan /* 2131362026 */:
                ph();
                break;
            case R.id.change_orientation /* 2131362958 */:
                setRequestedOrientation(0);
                break;
            case R.id.change_orientation_lan /* 2131362960 */:
                setRequestedOrientation(1);
                break;
            case R.id.close_lan /* 2131363118 */:
                onBackPressed();
                break;
            case R.id.delete_region /* 2131363467 */:
            case R.id.delete_region_lan /* 2131363468 */:
                Mh();
                break;
            case R.id.done_lan /* 2131363746 */:
            case R.id.ok_btn /* 2131366772 */:
                Lh();
                break;
        }
    }

    private void ph() {
        int i11 = this.f53495a;
        if (i11 >= 14) {
            Qh();
            return;
        }
        this.f53495a = i11 + 1;
        ChangeableAreaView changeableAreaView = new ChangeableAreaView(this);
        changeableAreaView.setAreaViewListener(this);
        int i12 = this.f53499e;
        int i13 = this.f53500f;
        vh(changeableAreaView, new n20.e(2500, (int) ((((double) i12) * 2500.0d) / ((double) i13)), 3750, (10000 - ((int) ((((double) i12) * 2500.0d) / ((double) i13)))) / 2));
        this.f53498d.add(changeableAreaView);
        this.f53501g.f28365x.addView(changeableAreaView);
        Rh(changeableAreaView);
        Qh();
        this.f53497c.f60139o.set(true);
    }

    private void qh(ChangeableAreaView changeableAreaView) {
        n20.e eVarRh = rh(changeableAreaView);
        this.f53498d.remove(changeableAreaView);
        this.f53498d.add(changeableAreaView);
        this.f53501g.f28365x.removeView(changeableAreaView);
        vh(changeableAreaView, eVarRh);
        this.f53501g.f28365x.addView(changeableAreaView, this.f53498d.size());
    }

    private n20.e rh(ChangeableAreaView changeableAreaView) {
        n20.e eVar = new n20.e();
        double left = ((double) (changeableAreaView.getLeft() * 10000)) * 1.0d;
        int i11 = this.f53499e;
        int i12 = f53494o;
        eVar.g((int) (left / ((double) (i11 - i12))));
        eVar.h((int) ((((double) (changeableAreaView.getTop() * 10000)) * 1.0d) / ((double) (this.f53500f - i12))));
        eVar.f((int) ((((double) ((changeableAreaView.getWidth() - i12) * 10000)) * 1.0d) / ((double) (this.f53499e - i12))));
        eVar.e((int) ((((double) ((changeableAreaView.getHeight() - i12) * 10000)) * 1.0d) / ((double) (this.f53500f - i12))));
        return eVar;
    }

    private List<n20.e> sh() {
        ArrayList arrayList = new ArrayList();
        Iterator<ChangeableAreaView> it = this.f53498d.iterator();
        while (it.hasNext()) {
            arrayList.add(rh(it.next()));
        }
        qb0.a.f("DetectionRegionActivity", "stash region size" + arrayList.size());
        return arrayList;
    }

    private void th(boolean z11) {
        if (z11) {
            Nh(this, false);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 1024;
            getWindow().setAttributes(attributes);
            return;
        }
        Nh(this, true);
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        attributes2.flags &= -1025;
        getWindow().setAttributes(attributes2);
    }

    private void uh() {
        this.f53501g.getRoot().post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.c8
            @Override // java.lang.Runnable
            public final void run() {
                this.f54162a.Ah();
            }
        });
    }

    private void vh(ChangeableAreaView changeableAreaView, n20.e eVar) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 51;
        double dC = (((double) eVar.c()) * 1.0d) / 10000.0d;
        int i11 = this.f53499e;
        int i12 = f53494o;
        layoutParams.leftMargin = (int) (dC * ((double) (i11 - i12)));
        layoutParams.topMargin = (int) (((((double) eVar.d()) * 1.0d) / 10000.0d) * ((double) (this.f53500f - i12)));
        layoutParams.width = (int) ((((((double) eVar.b()) * 1.0d) / 10000.0d) * ((double) (this.f53499e - i12))) + ((double) i12));
        layoutParams.height = (int) ((((((double) eVar.a()) * 1.0d) / 10000.0d) * ((double) (this.f53500f - i12))) + ((double) i12));
        changeableAreaView.setLayoutParams(layoutParams);
    }

    private void wh(List<n20.e> list) {
        this.f53498d.clear();
        this.f53495a = list.size();
        Qh();
        qb0.a.f("DetectionRegionActivity", "load region size = " + list.size());
        int i11 = 0;
        while (i11 < list.size()) {
            ChangeableAreaView changeableAreaView = new ChangeableAreaView(this);
            this.f53498d.add(changeableAreaView);
            changeableAreaView.setAreaViewListener(this);
            vh(changeableAreaView, list.get(i11));
            int i12 = i11 + 1;
            this.f53501g.f28365x.addView(changeableAreaView, i12);
            if (i11 == list.size() - 1) {
                Rh(changeableAreaView);
                this.f53496b.post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.a8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53805a.Bh();
                    }
                });
            }
            n20.e eVar = list.get(i11);
            if (eVar.c() == 0 && eVar.d() == 0 && eVar.a() == 10000 && eVar.b() == 10000) {
                this.f53497c.f60140p.set(true);
            }
            i11 = i12;
        }
    }

    private void xh() {
        ActivityMotionRegionSettingBinding activityMotionRegionSettingBinding = (ActivityMotionRegionSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_motion_region_setting);
        this.f53501g = activityMotionRegionSettingBinding;
        activityMotionRegionSettingBinding.e(this.f53497c);
        this.f53501g.d(new z7(this));
    }

    private void yh() {
        this.f53497c.f60132c.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.s7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54683a.Ch((List) obj);
            }
        });
        this.f53497c.f60135f.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.u7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54751a.Dh((Boolean) obj);
            }
        });
        this.f53497c.f60136g.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.v7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54767a.Eh((Boolean) obj);
            }
        });
        this.f53497c.f60137i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.w7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54797a.Fh((Boolean) obj);
            }
        });
    }

    @Override // com.tplink.iot.view.ipcamera.widget.ChangeableAreaView.a
    public void H4(ChangeableAreaView changeableAreaView) {
        if (this.f53496b != changeableAreaView) {
            qh(changeableAreaView);
        }
        Rh(changeableAreaView);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.ChangeableAreaView.a
    public void Zc(ChangeableAreaView changeableAreaView) {
        this.f53498d.remove(changeableAreaView);
        this.f53501g.f28365x.removeView(changeableAreaView);
        List<ChangeableAreaView> list = this.f53498d;
        if (list != null && list.size() > 0) {
            List<ChangeableAreaView> list2 = this.f53498d;
            ChangeableAreaView changeableAreaView2 = list2.get(list2.size() - 1);
            this.f53496b = changeableAreaView2;
            changeableAreaView2.i(true);
        }
        this.f53495a--;
        this.f53497c.f60138k.set(true);
        this.f53497c.f60139o.set(this.f53495a != 0);
        n20.e eVarRh = rh(changeableAreaView);
        if (eVarRh.c() == 0 && eVarRh.d() == 0 && eVarRh.a() == 10000 && eVarRh.b() == 10000) {
            this.f53497c.f60140p.set(false);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.ChangeableAreaView.a
    public void ce(ChangeableAreaView changeableAreaView) {
        this.f53497c.G(sh());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (zh()) {
            setRequestedOrientation(1);
        } else {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        final List<n20.e> listSh = sh();
        xh();
        th(zh());
        Ph();
        if (!zh()) {
            Oh();
        }
        this.f53501g.getRoot().post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.x7
            @Override // java.lang.Runnable
            public final void run() {
                this.f54813a.Hh(listSh);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        yh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_edit_done) {
            Lh();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        Qh();
    }

    protected boolean zh() {
        return getResources().getConfiguration().orientation == 2;
    }
}
