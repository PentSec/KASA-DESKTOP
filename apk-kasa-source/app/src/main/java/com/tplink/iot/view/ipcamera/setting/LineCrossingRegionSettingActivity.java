package com.tplink.iot.view.ipcamera.setting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityLineCrossingRegionSettingBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.LineCrossingViewModel;
import com.tplink.iot.widget.FlexibleLine;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionRegion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class LineCrossingRegionSettingActivity extends BaseActivity implements FlexibleLine.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static List<Double> f53432i = Arrays.asList(Double.valueOf(5000.0d), Double.valueOf(6666.666666666667d), Double.valueOf(3333.3333333333335d), Double.valueOf(8333.333333333334d));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FlexibleLine f53433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LineCrossingViewModel f53434b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53437e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ActivityLineCrossingRegionSettingBinding f53439g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<FlexibleLine> f53435c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f53438f = 3;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah(Boolean bool) {
        if (bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.j();
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(Boolean bool) {
        if (bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(List list) {
        if (list != null) {
            Kh();
            wh(list);
            this.f53434b.f60118p.set(list.size() != 0);
            this.f53434b.f60117o.set(list.size() < 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.x(this, R.string.general_failed, 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(com.tplink.libtpmediaother.database.model.c cVar) {
        if (cVar == null || TextUtils.isEmpty(cVar.j())) {
            return;
        }
        String strA = vv.d.a(cVar.j());
        new com.bumptech.glide.request.g().g0(R.drawable.ic_launcher_background).n(R.drawable.ic_launcher_background);
        com.bumptech.glide.c.u(getApplication()).v(strA).I0(this.f53439g.L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(List list) {
        this.f53436d = this.f53439g.I.getWidth();
        this.f53437e = this.f53439g.I.getHeight();
        Kh();
        Ih();
        this.f53434b.L().setValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(View view) {
        onBackPressed();
    }

    public static void Hh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) LineCrossingRegionSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Ih() {
        z70.o.p(this.f53434b.E(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.y6
            @Override // h80.b
            public final void a(Object obj) {
                this.f54828a.Eh((com.tplink.libtpmediaother.database.model.c) obj);
            }
        });
    }

    private void Jh() {
        this.f53434b.i0(sh());
    }

    private void Kh() {
        for (FlexibleLine flexibleLine : this.f53435c) {
            if (flexibleLine != null) {
                this.f53439g.I.removeView(flexibleLine);
            }
        }
        this.f53433a = null;
    }

    public static void Lh(Activity activity, boolean z11) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(android.R.id.content);
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt instanceof ViewGroup) {
                childAt.setFitsSystemWindows(z11);
                ((ViewGroup) childAt).setClipToPadding(z11);
            }
        }
    }

    private void Mh() {
        Toolbar toolbar = this.f53439g.P;
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.x6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f54812a.Gh(view);
                }
            });
        }
    }

    private void Nh() {
        FlexibleLine flexibleLine = this.f53433a;
        if (flexibleLine == null) {
            TSnackbar.y(this, getString(R.string.setting_delete_lines_tip), 3000).O();
            return;
        }
        int arrowDirection = flexibleLine.getArrowDirection();
        if (arrowDirection == 0) {
            this.f53433a.setArrowDirection(1);
        } else if (arrowDirection == 1) {
            this.f53433a.setArrowDirection(2);
        } else {
            if (arrowDirection != 2) {
                return;
            }
            this.f53433a.setArrowDirection(0);
        }
    }

    private void Oh() {
        if (yh()) {
            return;
        }
        getWindow().getDecorView().setSystemUiVisibility(0);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.flags &= -1025;
        getWindow().setAttributes(attributes);
        getWindow().clearFlags(512);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f53439g.I.getLayoutParams();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        marginLayoutParams.width = displayMetrics.widthPixels;
        int iA = z70.t.a(this, 216.0f);
        int iA2 = ((int) ((displayMetrics.widthPixels - r3) / 1.7777778f)) + z70.t.a(this, 30.0f);
        if (iA < iA2) {
            iA = iA2;
        }
        marginLayoutParams.height = iA;
    }

    private void Ph(FlexibleLine flexibleLine) {
        FlexibleLine flexibleLine2 = this.f53433a;
        if (flexibleLine2 != null) {
            flexibleLine2.setActive(false);
        }
        this.f53433a = flexibleLine;
        flexibleLine.setActive(true);
    }

    private void Qh() {
        if (this.f53435c.size() < 4) {
            this.f53434b.f60117o.set(true);
        } else {
            this.f53434b.f60117o.set(false);
        }
        if (this.f53435c.size() == 0) {
            this.f53434b.f60118p.set(false);
        } else {
            this.f53434b.f60118p.set(true);
        }
    }

    private void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53438f = getIntent().getIntExtra("detection_home_mode", 3);
        this.f53439g = (ActivityLineCrossingRegionSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_line_crossing_region_setting);
        LineCrossingViewModel lineCrossingViewModel = (LineCrossingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(LineCrossingViewModel.class);
        this.f53434b = lineCrossingViewModel;
        lineCrossingViewModel.M(this.f53438f);
    }

    private void initView() {
        this.f53439g.e(this.f53434b);
        this.f53439g.d(new u6(this));
        rh(yh());
        Oh();
        Mh();
        Ih();
        uh();
    }

    private void nh() {
        if (this.f53435c.size() >= 4) {
            return;
        }
        FlexibleLine flexibleLine = new FlexibleLine(this);
        flexibleLine.setOnLineSelectListener(this);
        flexibleLine.setEditable(true);
        LineCrossingDetectionRegion lineCrossingDetectionRegion = new LineCrossingDetectionRegion(String.valueOf(1666), String.valueOf(th()), String.valueOf(8333), String.valueOf(th()), "50", "both");
        flexibleLine.setPositionFromDevice(Integer.parseInt(lineCrossingDetectionRegion.getPoint1X()), Integer.parseInt(lineCrossingDetectionRegion.getPoint1Y()), Integer.parseInt(lineCrossingDetectionRegion.getPoint2X()), Integer.parseInt(lineCrossingDetectionRegion.getPoint2Y()), this.f53436d, this.f53437e);
        flexibleLine.setArrowDirection(this.f53434b.F(lineCrossingDetectionRegion));
        this.f53435c.add(flexibleLine);
        this.f53439g.I.addView(flexibleLine);
        Ph(flexibleLine);
        Qh();
    }

    private boolean oh(double d11) {
        for (FlexibleLine flexibleLine : this.f53435c) {
            if (flexibleLine.getY1ForDevice() == flexibleLine.getY2ForDevice() && ((int) d11) == flexibleLine.getOriginalY1()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.add_mask /* 2131362022 */:
            case R.id.add_mask_lan /* 2131362023 */:
                TSnackbar.y(this, String.format(getString(R.string.setting_add_lines_tip), 4), 3000).O();
                break;
            case R.id.add_region /* 2131362025 */:
            case R.id.add_region_lan /* 2131362026 */:
                nh();
                break;
            case R.id.change_direction /* 2131362950 */:
            case R.id.change_direction_lan /* 2131362951 */:
                Nh();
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
            case R.id.delete /* 2131363457 */:
            case R.id.delete_lan /* 2131363465 */:
                qh();
                break;
            case R.id.delete_region /* 2131363467 */:
            case R.id.delete_region_lan /* 2131363468 */:
                Kh();
                this.f53435c.clear();
                this.f53434b.f60117o.set(true);
                this.f53434b.f60118p.set(false);
                break;
            case R.id.done_lan /* 2131363746 */:
            case R.id.ok_btn /* 2131366772 */:
                Jh();
                break;
        }
    }

    private LineCrossingDetectionRegion ph(FlexibleLine flexibleLine) {
        return new LineCrossingDetectionRegion(String.valueOf(flexibleLine.getX1ForDevice()), String.valueOf(flexibleLine.getY1ForDevice()), String.valueOf(flexibleLine.getX2ForDevice()), String.valueOf(flexibleLine.getY2ForDevice()), "50", this.f53434b.G(flexibleLine.getArrowDirection()));
    }

    private void qh() {
        if (this.f53435c.isEmpty()) {
            TSnackbar.y(this, getString(R.string.setting_delete_lines_tip), 3000).O();
            return;
        }
        this.f53439g.I.removeView(this.f53433a);
        this.f53435c.remove(this.f53433a);
        if (this.f53435c.isEmpty()) {
            this.f53433a = null;
        } else {
            Ph(this.f53435c.get(r0.size() - 1));
        }
        Qh();
    }

    private void rh(boolean z11) {
        if (z11) {
            Lh(this, false);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 1024;
            getWindow().setAttributes(attributes);
            return;
        }
        Lh(this, true);
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        attributes2.flags &= -1025;
        getWindow().setAttributes(attributes2);
    }

    private List<LineCrossingDetectionRegion> sh() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f53435c.size(); i11++) {
            arrayList.add(ph(this.f53435c.get(i11)));
        }
        return arrayList;
    }

    private int th() {
        double dDoubleValue;
        Iterator<Double> it = f53432i.iterator();
        while (true) {
            if (!it.hasNext()) {
                dDoubleValue = 0.0d;
                break;
            }
            dDoubleValue = it.next().doubleValue();
            if (!oh(dDoubleValue)) {
                break;
            }
        }
        return (int) dDoubleValue;
    }

    private void uh() {
        this.f53439g.getRoot().post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.w6
            @Override // java.lang.Runnable
            public final void run() {
                this.f54796a.zh();
            }
        });
    }

    private void vh() {
        ActivityLineCrossingRegionSettingBinding activityLineCrossingRegionSettingBinding = (ActivityLineCrossingRegionSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_line_crossing_region_setting);
        this.f53439g = activityLineCrossingRegionSettingBinding;
        activityLineCrossingRegionSettingBinding.e(this.f53434b);
        this.f53439g.d(new u6(this));
    }

    private void wh(List<LineCrossingDetectionRegion> list) {
        this.f53435c.clear();
        for (LineCrossingDetectionRegion lineCrossingDetectionRegion : list) {
            this.f53435c.add(new FlexibleLine(this));
        }
        Kh();
        if (this.f53435c.size() == 0) {
            return;
        }
        int i11 = 0;
        while (i11 <= this.f53435c.size() - 1) {
            this.f53435c.get(i11).setOnLineSelectListener(this);
            this.f53435c.get(i11).setEditable(true);
            this.f53435c.get(i11).setArrowDirection(this.f53434b.F(list.get(i11)));
            this.f53435c.get(i11).setPositionFromDevice(Integer.parseInt(list.get(i11).getPoint1X()), Integer.parseInt(list.get(i11).getPoint1Y()), Integer.parseInt(list.get(i11).getPoint2X()), Integer.parseInt(list.get(i11).getPoint2Y()), this.f53436d, this.f53437e);
            int i12 = i11 + 1;
            this.f53439g.I.addView(this.f53435c.get(i11), i12);
            if (i11 == this.f53435c.size() - 1) {
                Ph(this.f53435c.get(i11));
            } else {
                this.f53435c.get(i11).setActive(false);
            }
            i11 = i12;
        }
    }

    private void xh() {
        this.f53434b.I().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.q6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54616a.Ah((Boolean) obj);
            }
        });
        this.f53434b.K().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.r6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54630a.Bh((Boolean) obj);
            }
        });
        this.f53434b.L().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.s6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54682a.Ch((List) obj);
            }
        });
        this.f53434b.H().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.t6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54698a.Dh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh() {
        this.f53436d = this.f53439g.I.getWidth();
        this.f53437e = this.f53439g.I.getHeight();
        if (this.f53438f == 3) {
            this.f53434b.d0();
        } else {
            this.f53434b.c0();
        }
    }

    @Override // com.tplink.iot.widget.FlexibleLine.a
    public void Ob(FlexibleLine flexibleLine) {
        Ph(flexibleLine);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (yh()) {
            setRequestedOrientation(1);
        } else {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        final ArrayList arrayList = new ArrayList(sh());
        vh();
        rh(yh());
        Oh();
        if (!yh()) {
            Mh();
        }
        this.f53439g.getRoot().post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.v6
            @Override // java.lang.Runnable
            public final void run() {
                this.f54765a.Fh(arrayList);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        xh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_edit_done) {
            Jh();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    protected boolean yh() {
        return getResources().getConfiguration().orientation == 2;
    }

    @Override // com.tplink.iot.widget.FlexibleLine.a
    public void j6(boolean z11) {
    }
}
