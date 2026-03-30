package com.tplink.iot.devicecommon.feature;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnimationDrawableImageViewFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \b2\u00020\u0001:\u0001\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tJ\b\u0010\f\u001a\u00020\u0002H\u0007J\b\u0010\r\u001a\u00020\u0002H\u0007J\b\u0010\u000e\u001a\u00020\u0002H\u0007R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/AnimationDrawableImageViewFeature;", "Landroidx/lifecycle/LifecycleObserver;", "Lpf0/j;", "e", "d", "f", "", "resId", "c", "Landroid/graphics/drawable/Drawable;", "drawable", "b", "onCreate", "onResume", "onPause", "Landroidx/lifecycle/LifecycleOwner;", "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "mImageView", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Landroid/widget/ImageView;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AnimationDrawableImageViewFeature implements LifecycleObserver {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ImageView mImageView;

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.feature.AnimationDrawableImageViewFeature$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AnimationDrawableImageViewFeature.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/AnimationDrawableImageViewFeature$a;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/iot/devicecommon/feature/AnimationDrawableImageViewFeature;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final AnimationDrawableImageViewFeature a(LifecycleOwner owner, ImageView imageView) {
            kotlin.jvm.internal.j.h(owner, "owner");
            kotlin.jvm.internal.j.h(imageView, "imageView");
            return new AnimationDrawableImageViewFeature(owner, imageView, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ AnimationDrawableImageViewFeature(LifecycleOwner lifecycleOwner, ImageView imageView, kotlin.jvm.internal.f fVar) {
        this(lifecycleOwner, imageView);
    }

    public static final AnimationDrawableImageViewFeature a(LifecycleOwner lifecycleOwner, ImageView imageView) {
        return INSTANCE.a(lifecycleOwner, imageView);
    }

    private final void d() {
        Drawable drawable = this.mImageView.getDrawable();
        if (drawable == null || !(drawable instanceof AnimationDrawable)) {
            return;
        }
        ((AnimationDrawable) drawable).start();
    }

    private final void e() {
        if (this.owner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            d();
        }
    }

    private final void f() {
        Drawable drawable = this.mImageView.getDrawable();
        if (drawable == null || !(drawable instanceof AnimationDrawable)) {
            return;
        }
        ((AnimationDrawable) drawable).stop();
    }

    public final void b(Drawable drawable) {
        this.mImageView.setImageDrawable(drawable);
        e();
    }

    public final void c(@DrawableRes int i11) {
        this.mImageView.setImageResource(i11);
        e();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        f();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        d();
    }

    private AnimationDrawableImageViewFeature(LifecycleOwner lifecycleOwner, ImageView imageView) {
        this.owner = lifecycleOwner;
        this.mImageView = imageView;
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
    }
}
