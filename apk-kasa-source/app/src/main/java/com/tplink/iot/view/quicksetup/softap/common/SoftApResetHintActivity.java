package com.tplink.iot.view.quicksetup.softap.common;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.Utils.extension.w;
import com.tplink.iot.databinding.ActivitySoftApResetHintBinding;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SoftApResetHintActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\u000e\u001a\u00020\u0003H\u0014J\b\u0010\u000f\u001a\u00020\u0003H\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006%"}, d2 = {"Lcom/tplink/iot/view/quicksetup/softap/common/SoftApResetHintActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "hh", "ih", "jh", "fh", "eh", "gh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "onStop", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/databinding/ActivitySoftApResetHintBinding;", "a", "Lcom/tplink/iot/databinding/ActivitySoftApResetHintBinding;", "binding", "b", "Landroid/view/View;", "mResetContentView", "Landroid/widget/ImageView;", "c", "Landroid/widget/ImageView;", "mAnimationImageView", "", "d", "Ljava/lang/String;", Device.DEVICE_MODEL, "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SoftApResetHintActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivitySoftApResetHintBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View mResetContentView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ImageView mAnimationImageView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f56510e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.softap.common.SoftApResetHintActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SoftApResetHintActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/quicksetup/softap/common/SoftApResetHintActivity$a;", "", "Landroid/content/Context;", "context", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context context, String str) {
            j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) SoftApResetHintActivity.class);
            intent.putExtra("device_model", str);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SoftApResetHintActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56511a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            try {
                iArr[EnumDeviceType.TAPO_SWITCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f56511a = iArr;
        }
    }

    private final void eh() {
        View view = this.mResetContentView;
        if (view != null) {
            w.d(view.findViewById(R.id.tv_reset_title), getString(ix.b.g(this.deviceModel)));
            w.d(view.findViewById(R.id.tv_reset_hint), ix.b.e(this.deviceModel));
            ImageView imageView = (ImageView) view.findViewById(R.id.image_reset);
            if (imageView != null) {
                j.g(imageView, "findViewById<ImageView>(R.id.image_reset)");
                imageView.setImageResource(ix.b.f(this.deviceModel));
            } else {
                imageView = null;
            }
            this.mAnimationImageView = imageView;
        }
    }

    private final void fh() {
        EnumDeviceType enumDeviceTypeL = ix.b.l(this.deviceModel);
        int i11 = enumDeviceTypeL == null ? -1 : b.f56511a[enumDeviceTypeL.ordinal()];
        if (i11 == 1 || i11 == 2) {
            gh();
        } else {
            eh();
        }
    }

    private final void gh() {
        View view = this.mResetContentView;
        if (view == null) {
            return;
        }
        l.q(this, view.findViewById(R.id.tv_reset_hint2));
        ImageView imageView = (ImageView) view.findViewById(R.id.image_reset);
        if (imageView != null) {
            imageView.setImageResource(l.i(this.deviceModel));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void hh() {
        /*
            r3 = this;
            com.tplink.iot.databinding.ActivitySoftApResetHintBinding r0 = r3.binding
            if (r0 != 0) goto La
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.j.y(r0)
            r0 = 0
        La:
            androidx.databinding.ViewStubProxy r0 = r0.f29843b
            java.lang.String r1 = "binding.viewStubResetHint"
            kotlin.jvm.internal.j.g(r0, r1)
            android.view.ViewStub r1 = r0.getViewStub()
            if (r1 == 0) goto L26
            java.lang.String r2 = r3.deviceModel
            int r2 = ix.b.v(r2)
            r1.setLayoutResource(r2)
            android.view.View r1 = r1.inflate()
            if (r1 != 0) goto L2a
        L26:
            android.view.View r1 = r0.getRoot()
        L2a:
            r3.mResetContentView = r1
            r3.fh()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.quicksetup.softap.common.SoftApResetHintActivity.hh():void");
    }

    private final void ih() {
        ImageView imageView = this.mAnimationImageView;
        Drawable drawable = imageView != null ? imageView.getDrawable() : null;
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).start();
        }
    }

    private final void initData() {
        Intent intent = getIntent();
        ActivitySoftApResetHintBinding activitySoftApResetHintBinding = null;
        this.deviceModel = intent != null ? intent.getStringExtra("device_model") : null;
        ActivitySoftApResetHintBinding activitySoftApResetHintBinding2 = this.binding;
        if (activitySoftApResetHintBinding2 == null) {
            j.y("binding");
        } else {
            activitySoftApResetHintBinding = activitySoftApResetHintBinding2;
        }
        activitySoftApResetHintBinding.d(this);
    }

    private final void jh() {
        ImageView imageView = this.mAnimationImageView;
        Drawable drawable = imageView != null ? imageView.getDrawable() : null;
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).stop();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            onBackPressed();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_soft_ap_reset_hint);
        j.g(contentView, "setContentView(this, R.l…ivity_soft_ap_reset_hint)");
        this.binding = (ActivitySoftApResetHintBinding) contentView;
        initData();
        hh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ih();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        jh();
    }
}
