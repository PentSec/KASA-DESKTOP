package b60;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ThumbDrawable.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends b implements Animatable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1066g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f1067i;

    /* JADX INFO: compiled from: ThumbDrawable.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f1065f = true;
            c.this.invalidateSelf();
            c.this.f1066g = false;
        }
    }

    public c(@NonNull ColorStateList colorStateList, int i11) {
        super(colorStateList);
        this.f1067i = new a();
        this.f1064e = i11;
    }

    @Override // b60.b
    public void a(Canvas canvas, Paint paint) {
        if (this.f1065f) {
            return;
        }
        Rect bounds = getBounds();
        canvas.drawCircle(bounds.centerX(), bounds.centerY(), this.f1064e / 2.0f, paint);
    }

    public void g() {
        this.f1065f = false;
        this.f1066g = false;
        unscheduleSelf(this.f1067i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f1064e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f1064e;
    }

    public void h() {
        scheduleSelf(this.f1067i, SystemClock.uptimeMillis() + 100);
        this.f1066g = true;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f1066g;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        g();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
    }
}
