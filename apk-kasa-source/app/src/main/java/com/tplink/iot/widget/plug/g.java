package com.tplink.iot.widget.plug;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;

/* JADX INFO: compiled from: InfiniteAnimationDrawable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005R\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/widget/plug/g;", "", "Lpf0/j;", "c", "b", "Landroid/widget/ImageView;", "iv", "a", "", "J", "getDuration", "()J", "setDuration", "(J)V", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Landroid/graphics/drawable/AnimationDrawable;", "Landroid/graphics/drawable/AnimationDrawable;", "mAnimationDrawable", "", "Landroid/graphics/drawable/Drawable;", "drawables", "<init>", "([Landroid/graphics/drawable/Drawable;J)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long duration;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AnimationDrawable mAnimationDrawable;

    public g(Drawable[] drawables, long j11) {
        kotlin.jvm.internal.j.h(drawables, "drawables");
        this.duration = j11;
        this.mAnimationDrawable = new AnimationDrawable();
        for (Drawable drawable : drawables) {
            this.mAnimationDrawable.addFrame(drawable, (int) this.duration);
        }
    }

    public final void a(ImageView imageView) {
        if (imageView != null) {
            imageView.setImageDrawable(this.mAnimationDrawable);
        }
    }

    public final void b() {
        this.mAnimationDrawable.stop();
    }

    public final void c() {
        this.mAnimationDrawable.start();
    }
}
