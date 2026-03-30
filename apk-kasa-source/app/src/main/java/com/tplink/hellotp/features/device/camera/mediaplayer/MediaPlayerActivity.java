package com.tplink.hellotp.features.device.camera.mediaplayer;

import ab.c;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment;
import com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.c0;
import com.tplink.hellotp.util.o;
import com.tplinkra.activitycenter.impl.CameraActivityOptions;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;
import z9.d;

/* JADX INFO: loaded from: classes3.dex */
@Route(path = "/kasacamera/clip/cameraClip")
public class MediaPlayerActivity extends AbstractMvpActivity<c, ab.b> implements c, AbstractCameraMediaPlayerFragment.d {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f12655v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f12656w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f12657x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f12658y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f12659z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CameraMediaData f12660k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Filter f12661o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ab.a f12662p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f12663q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f12664r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f12665s;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intent = new Intent();
            intent.putExtra(MediaPlayerActivity.f12655v, 100);
            intent.putExtra(MediaPlayerActivity.f12656w, MediaPlayerActivity.this.f12660k.b());
            MediaPlayerActivity.this.setResult(-1, intent);
            MediaPlayerActivity.this.finish();
        }
    }

    static {
        String simpleName = MediaPlayerActivity.class.getSimpleName();
        f12655v = simpleName + "EXTRA_RESPONSE_CODE";
        f12656w = simpleName + "EXTRA_DELETED_EVENT_ID";
        f12657x = pn.a.a();
        f12658y = pn.a.a();
        f12659z = simpleName + ".TAG_PROGRESS_DIALOG";
    }

    private String Ah() {
        if (getIntent() == null || !getIntent().hasExtra("EXTRA_CALLING_CLASS_NAME")) {
            return null;
        }
        return getIntent().getStringExtra("EXTRA_CALLING_CLASS_NAME");
    }

    public static Intent Bh(Context context, CameraMediaData cameraMediaData) {
        return Ch(context, cameraMediaData, null);
    }

    public static Intent Ch(Context context, CameraMediaData cameraMediaData, @Nullable Filter filter) {
        return Dh(context, cameraMediaData, filter, false);
    }

    public static Intent Dh(Context context, CameraMediaData cameraMediaData, @Nullable Filter filter, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) MediaPlayerActivity.class);
        intent.putExtra("EXTRA_CALLING_CLASS_NAME", context.getClass().getName());
        o.f(intent, "EXTRA_CLIP_DATA", cameraMediaData);
        if (filter != null) {
            o.f(intent, "EXTRA_FILTER", filter);
        }
        intent.putExtra("EXTRA_FORCE_LANDSCAPE", z11);
        return intent;
    }

    private List<Filter> Eh() {
        if (this.f12661o != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f12661o);
            return arrayList;
        }
        List<z9.a> listA = ((d) this.f10589a.h().get(d.class)).a();
        ArrayList arrayList2 = new ArrayList();
        if (listA != null) {
            Iterator<z9.a> it = listA.iterator();
            while (it.hasNext()) {
                arrayList2.addAll(it.next().a());
            }
        }
        return arrayList2;
    }

    private void Fh(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().replace(i.content, fragment, this.f12662p.S9()).commit();
    }

    private void Hh() {
        if (getIntent() != null) {
            o.f(getIntent(), "EXTRA_CLIP_DATA", this.f12660k);
            o.f(getIntent(), "EXTRA_FILTER", this.f12661o);
        }
    }

    private void Ih(CameraMediaData cameraMediaData, String str) {
        DeviceContext deviceContextZ;
        String strE;
        AppManager appManagerC = this.f10589a.c();
        if (cameraMediaData == null || appManagerC == null) {
            deviceContextZ = null;
            strE = null;
        } else {
            deviceContextZ = appManagerC.z(cameraMediaData.d());
            strE = cameraMediaData.e();
        }
        AnalyticsUtil.n(deviceContextZ, strE, str);
    }

    private void M0(boolean z11) {
        if (this.f10593e) {
            if (z11) {
                ln.b.b(this, f12659z);
            } else {
                ln.b.g(this, f12659z);
            }
        }
    }

    private void vh(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().add(i.content, fragment, this.f12662p.S9()).commit();
    }

    public static boolean xh(Intent intent) {
        String str = f12655v;
        return intent.hasExtra(str) && intent.getIntExtra(str, 0) == 100;
    }

    private void yh() {
        if (getIntent() != null) {
            this.f12660k = (CameraMediaData) o.a(getIntent(), "EXTRA_CLIP_DATA", CameraMediaData.class);
            this.f12661o = (Filter) o.a(getIntent(), "EXTRA_FILTER", Filter.class);
            this.f12664r = getIntent().getBooleanExtra("EXTRA_FORCE_LANDSCAPE", false);
        }
    }

    private void zh() {
        if (getResources().getConfiguration().orientation == 1) {
            setRequestedOrientation(0);
            getIntent().removeExtra("EXTRA_FORCE_LANDSCAPE");
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment.d
    public void B5(CameraMediaData cameraMediaData) {
        M0(true);
        a0.l(this);
        getPresenter().t0(cameraMediaData.e());
    }

    @Override // ab.c
    public void C(String str) {
        Gh(str);
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment.d
    public void D0(CameraMediaData cameraMediaData, NavDirection navDirection) {
        if (getPresenter() != null) {
            getPresenter().D0(cameraMediaData, navDirection);
        }
    }

    protected void Gh(String str) {
        if (this.f10593e) {
            return;
        }
        Toast.makeText(this, str, 0).show();
    }

    @Override // ab.c
    public void O0(CameraMediaData cameraMediaData) {
        this.f12660k = cameraMediaData;
        if (cameraMediaData.f() != this.f12660k.f()) {
            Fh(this.f12663q.a(cameraMediaData, this));
        }
        ab.a aVar = this.f12662p;
        if (aVar != null) {
            aVar.O0(cameraMediaData);
        }
    }

    @Override // ab.c
    public void Q1(NavDirection navDirection, boolean z11) {
        ab.a aVar = this.f12662p;
        if (aVar != null) {
            aVar.Q1(navDirection, z11);
        }
    }

    @Override // ab.c
    public void Sa() {
        M0(false);
        a0.o(this);
        View view = this.f12665s;
        if (view == null) {
            return;
        }
        Snackbar.make(view, getString(p.clip_share_failed_error), 0).show();
    }

    @Override // ab.c
    public void V6() {
        new Handler().postDelayed(new a(), 500L);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment.d
    public void g1(CameraMediaData cameraMediaData, CameraActivityOptions cameraActivityOptions) {
        if (getPresenter() != null) {
            getPresenter().g1(cameraMediaData, cameraActivityOptions);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ab.a aVar = this.f12662p;
        if (aVar != null) {
            aVar.onBackPressed();
        }
        super.onBackPressed();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        yh();
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f12665s = findViewById(i.content);
        b bVar = new b();
        this.f12663q = bVar;
        AbstractCameraMediaPlayerFragment abstractCameraMediaPlayerFragmentA = bVar.a(this.f12660k, this);
        this.f12662p = abstractCameraMediaPlayerFragmentA;
        if (abstractCameraMediaPlayerFragmentA != null) {
            vh(abstractCameraMediaPlayerFragmentA);
        }
        if (bundle == null && this.f12660k.f() == CameraMediaData.MediaType.VIDEO) {
            String strAh = Ah();
            if (!TextUtils.isEmpty(strAh)) {
                Ih(this.f12660k, strAh);
            }
        }
        if (this.f12664r) {
            zh();
        }
    }

    @Override // ab.c
    public void s(String str) {
        M0(false);
        a0.o(this);
        startActivity(Intent.createChooser(c0.c(str), getString(p.share_sheet_title)));
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment.d
    public void s0(CameraMediaData cameraMediaData) {
        if (getPresenter() != null) {
            getPresenter().s0(cameraMediaData);
        }
    }

    @Override // ab.c
    public void v0(CameraMediaData cameraMediaData) {
        if (cameraMediaData == null) {
            return;
        }
        if (cameraMediaData.f() != this.f12660k.f()) {
            AbstractCameraMediaPlayerFragment abstractCameraMediaPlayerFragmentA = this.f12663q.a(cameraMediaData, this);
            this.f12662p = abstractCameraMediaPlayerFragmentA;
            abstractCameraMediaPlayerFragmentA.v0(cameraMediaData);
            Fh(abstractCameraMediaPlayerFragmentA);
        } else {
            this.f12662p.v0(cameraMediaData);
        }
        this.f12660k = cameraMediaData;
        Hh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: wh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ab.b i1() {
        return new ab.d(zd0.a.s(this), this.f10589a.j().a(), Eh());
    }
}
