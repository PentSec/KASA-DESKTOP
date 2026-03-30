package com.tplink.iot.view.ipcamera.setting;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.iot.databinding.ActivitySetLocationBinding;
import com.tplink.iot.view.ipcamera.setting.LocationSettingAdapter;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.LocateSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class LocationSettingActivity extends BaseActivity implements LocationSettingAdapter.b, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivitySetLocationBinding f53445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LocationSettingAdapter f53446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LocateSettingViewModel f53447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f53448e = 12;

    class a implements Observer<p20.a<com.tplink.iot.viewmodel.ipcamera.setting.ma>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable p20.a<com.tplink.iot.viewmodel.ipcamera.setting.ma> aVar) {
            com.tplink.iot.viewmodel.ipcamera.setting.ma maVarA = aVar.a();
            if (maVarA != null) {
                LocationSettingActivity.this.f53447d.B();
                LocationSettingActivity.this.kh(maVarA.a(), maVarA.b(), maVarA.c());
            }
        }
    }

    class b extends o0.i<Drawable> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f53450d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f53451e;

        b(String str, boolean z11) {
            this.f53450d = str;
            this.f53451e = z11;
        }

        @Override // o0.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void h(Drawable drawable, p0.d<? super Drawable> dVar) {
            LocationSettingActivity.this.hh(this.f53450d, this.f53451e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh(String str, boolean z11) {
        this.f53445b.f29748c.d();
        Intent intent = new Intent();
        intent.putExtra("locationName", str);
        intent.putExtra("isDefault", z11);
        setResult(103, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ih(View view) {
        finish();
    }

    public static void jh(Activity activity, String str, boolean z11) {
        Intent intent = new Intent(activity, (Class<?>) LocationSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("is_support_iot", z11);
        activity.startActivity(intent);
    }

    @Override // com.tplink.iot.view.ipcamera.setting.LocationSettingAdapter.b
    public void c(View view, int i11) {
        this.f53445b.f29752g.setEnabled(true);
        this.f53446c.x(i11);
    }

    public void kh(String str, String str2, boolean z11) {
        this.f53445b.f29752g.h();
        if (org.apache.commons.lang.e.d(str2)) {
            hh(str, z11);
            return;
        }
        com.bumptech.glide.request.g gVar = new com.bumptech.glide.request.g();
        gVar.s0(new g00.a()).f0(this.f53445b.f29746a.getWidth(), this.f53445b.f29746a.getHeight());
        com.bumptech.glide.c.x(this).v(str2).d(gVar).F0(new b(str, z11));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 12 && i12 == 13) {
            Intent intent2 = new Intent();
            intent2.putExtra("locationName", intent.getStringExtra("locationName"));
            setResult(103, intent2);
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String strN;
        if (view.getId() != R.id.next_btn) {
            return;
        }
        this.f53445b.f29748c.d();
        int iP = this.f53446c.p();
        if (this.f53446c.s(iP)) {
            strN = this.f53446c.n(iP);
            this.f53447d.F(this, this.f53444a, strN, this.f53446c.o(iP));
        } else {
            strN = this.f53446c.n(iP);
            this.f53447d.C(this.f53444a, this.f53446c.n(iP), this.f53446c.o(iP));
        }
        uo.h.e(this.f53444a, strN);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f53444a = getIntent().getStringExtra("device_id_md5");
        boolean booleanExtra = getIntent().getBooleanExtra("is_support_iot", false);
        this.f53445b = (ActivitySetLocationBinding) DataBindingUtil.setContentView(this, R.layout.activity_set_location);
        this.f53447d = (LocateSettingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f53444a)).get(LocateSettingViewModel.class);
        LocationSettingAdapter locationSettingAdapter = new LocationSettingAdapter(this, booleanExtra);
        this.f53446c = locationSettingAdapter;
        locationSettingAdapter.v(this);
        this.f53445b.f29749d.setLayoutManager(new GridLayoutManager(this, 3));
        this.f53445b.f29749d.setAdapter(this.f53446c);
        this.f53445b.d(this);
        if (booleanExtra) {
            this.f53445b.f29751f.setText(R.string.quicksetup_device_select_icon);
            this.f53445b.f29750e.setVisibility(8);
        }
        this.f53447d.f60124d.observe(this, new a());
        this.f53446c.w(this.f53447d.u(), this.f53447d.t());
        this.f53445b.f29752g.setEnabled(this.f53446c.p() >= 0);
        this.f53445b.f29747b.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.e7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54197a.ih(view);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
