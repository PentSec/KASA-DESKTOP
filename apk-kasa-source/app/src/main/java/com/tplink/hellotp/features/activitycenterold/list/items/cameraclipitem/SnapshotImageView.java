package com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.work.PeriodicWorkRequest;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.f;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel;
import com.tplink.hellotp.ui.ImageTransformation.RoundedCornersTransformation;
import com.tplinkra.common.media.Media;
import o0.k;
import u7.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SnapshotImageView extends RelativeLayout implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f11893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f11894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f<Object> f11895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f11896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f11897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RoundedCornersTransformation f11898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f11899g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f11900i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f11901k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11902o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CameraClipItemViewModel f11903p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Runnable f11904q;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnapshotImageView.this.f();
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11906a;

        static {
            int[] iArr = new int[Media.Status.values().length];
            f11906a = iArr;
            try {
                iArr[Media.Status.ready.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11906a[Media.Status.expired.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11906a[Media.Status.deleted.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11906a[Media.Status.failed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11906a[Media.Status.preparing.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11906a[Media.Status.uploading.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public SnapshotImageView(Context context) {
        super(context);
        this.f11902o = false;
        this.f11904q = new a();
    }

    private boolean c() {
        if (!(getContext() instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) getContext();
        return (activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    private int d(CameraClipItemViewModel cameraClipItemViewModel) {
        return System.currentTimeMillis() - cameraClipItemViewModel.getViewModelTimeStamp() > PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS ? h.camera_activity_upload_failed : h.camera_activity_clip_ready;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (!TextUtils.isEmpty(this.f11899g) && c()) {
            com.bumptech.glide.c.u(getContext()).v(this.f11899g).Y0(h0.c.m()).s0(this.f11898f).g0(h.notification_iamgeview_background).K0(this).I0(this.f11893a);
        }
    }

    private int g(CameraClipItemViewModel cameraClipItemViewModel) {
        Media.Status statusQ = cameraClipItemViewModel.q();
        if (statusQ != null) {
            switch (b.f11906a[statusQ.ordinal()]) {
                case 1:
                    return h.camera_activity_clip_ready;
                case 2:
                case 3:
                    return h.camera_activity_clip_expired;
                case 4:
                    return h.camera_activity_upload_failed;
                case 5:
                case 6:
                    return d(cameraClipItemViewModel);
            }
        }
        return h.camera_activity_clip_ready;
    }

    private void h() {
        this.f11894b.setVisibility(8);
        setBackgroundResource(h.notification_iamgeview_background);
        k();
    }

    private void i() {
        this.f11894b.setVisibility(8);
        setBackgroundColor(getResources().getColor(u7.f.transparent));
        k();
    }

    private void k() {
        if (this.f11903p.r()) {
            this.f11900i.setVisibility(8);
        } else {
            this.f11900i.setVisibility(0);
            this.f11900i.setImageResource(g(this.f11903p));
        }
    }

    @Override // com.bumptech.glide.request.f
    public boolean a(Object obj, Object obj2, k kVar, DataSource dataSource, boolean z11) {
        f<Object> fVar = this.f11895c;
        if (fVar != null) {
            fVar.a(obj, obj2, kVar, dataSource, z11);
        }
        View.OnClickListener onClickListener = this.f11896d;
        if (onClickListener != null) {
            setOnClickListener(onClickListener);
        }
        i();
        return false;
    }

    public void e(CameraClipItemViewModel cameraClipItemViewModel) {
        if (h9.b.f(cameraClipItemViewModel)) {
            return;
        }
        this.f11894b.setVisibility(0);
        this.f11900i.setVisibility(8);
        setBackgroundResource(h.notification_iamgeview_background);
        if (this.f11902o) {
            this.f11901k.removeCallbacks(this.f11904q);
            this.f11902o = false;
        }
        this.f11903p = cameraClipItemViewModel;
        this.f11899g = ActivityEventHelper.a(cameraClipItemViewModel.m(), zd0.a.s(getContext()).Y());
        f();
    }

    @Override // com.bumptech.glide.request.f
    public boolean j(@Nullable GlideException glideException, Object obj, k kVar, boolean z11) {
        f<Object> fVar = this.f11895c;
        if (fVar != null) {
            fVar.j(glideException, obj, kVar, z11);
        }
        View.OnClickListener onClickListener = this.f11897e;
        if (onClickListener != null) {
            setOnClickListener(onClickListener);
        }
        if (this.f11902o) {
            h();
            return false;
        }
        this.f11901k.postDelayed(this.f11904q, 5000L);
        this.f11902o = true;
        return false;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f11893a = (ImageView) findViewById(i.snapshot_image_view);
        this.f11894b = findViewById(i.progress_indicator);
        this.f11900i = (ImageView) findViewById(i.load_succeed_view);
        this.f11898f = new RoundedCornersTransformation(getContext(), 30, 0, RoundedCornersTransformation.CornerType.TOP_RIGHT);
        this.f11901k = new Handler();
    }

    public void setOnFailedClickListener(View.OnClickListener onClickListener) {
        this.f11897e = onClickListener;
    }

    public void setOnSucceedClickListener(View.OnClickListener onClickListener) {
        this.f11896d = onClickListener;
    }

    public void setRequestListener(f<Object> fVar) {
        this.f11895c = fVar;
    }

    public SnapshotImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11902o = false;
        this.f11904q = new a();
    }

    public SnapshotImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f11902o = false;
        this.f11904q = new a();
    }
}
