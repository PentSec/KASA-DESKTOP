package b60;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: compiled from: MarkerDrawable.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends b60.b implements Animatable {
    private final Runnable A;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Interpolator f1045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f1046g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1047i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1048k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1049o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f1050p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f1051q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1052r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1053s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1054v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Path f1055w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    RectF f1056x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Matrix f1057y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b f1058z;

    /* JADX INFO: renamed from: b60.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MarkerDrawable.java */
    class RunnableC0028a implements Runnable {
        RunnableC0028a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j11 = jUptimeMillis - a.this.f1046g;
            if (j11 < a.this.f1049o) {
                float interpolation = a.this.f1045f.getInterpolation(j11 / a.this.f1049o);
                a aVar = a.this;
                aVar.scheduleSelf(aVar.A, jUptimeMillis + 16);
                a.this.u(interpolation);
                return;
            }
            a aVar2 = a.this;
            aVar2.unscheduleSelf(aVar2.A);
            a.this.f1048k = false;
            a.this.u(1.0f);
            a.this.q();
        }
    }

    /* JADX INFO: compiled from: MarkerDrawable.java */
    public interface b {
        void a();

        void b();
    }

    public a(@NonNull ColorStateList colorStateList, int i11) {
        super(colorStateList);
        this.f1044e = 0.0f;
        this.f1047i = false;
        this.f1048k = false;
        this.f1049o = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        this.f1055w = new Path();
        this.f1056x = new RectF();
        this.f1057y = new Matrix();
        this.A = new RunnableC0028a();
        this.f1045f = new AccelerateDecelerateInterpolator();
        this.f1050p = i11;
        this.f1053s = colorStateList.getColorForState(new int[]{R.attr.state_pressed}, colorStateList.getDefaultColor());
        this.f1054v = colorStateList.getDefaultColor();
    }

    private static int n(int i11, int i12, float f11) {
        float f12 = 1.0f - f11;
        return Color.argb((int) ((Color.alpha(i11) * f11) + (Color.alpha(i12) * f12)), (int) ((Color.red(i11) * f11) + (Color.red(i12) * f12)), (int) ((Color.green(i11) * f11) + (Color.green(i12) * f12)), (int) ((Color.blue(i11) * f11) + (Color.blue(i12) * f12)));
    }

    private void o(Rect rect) {
        float f11 = this.f1044e;
        Path path = this.f1055w;
        RectF rectF = this.f1056x;
        Matrix matrix = this.f1057y;
        path.reset();
        int iMin = Math.min(rect.width(), rect.height());
        float f12 = this.f1050p;
        float f13 = f12 + ((iMin - f12) * f11);
        float f14 = f13 / 2.0f;
        float f15 = 1.0f - f11;
        float f16 = f14 * f15;
        float[] fArr = {f14, f14, f14, f14, f14, f14, f16, f16};
        int i11 = rect.left;
        int i12 = rect.top;
        rectF.set(i11, i12, i11 + f13, i12 + f13);
        path.addRoundRect(rectF, fArr, Path.Direction.CCW);
        matrix.reset();
        matrix.postRotate(-45.0f, rect.left + f14, rect.top + f14);
        matrix.postTranslate((rect.width() - f13) / 2.0f, 0.0f);
        matrix.postTranslate(0.0f, ((rect.bottom - f13) - this.f1052r) * f15);
        path.transform(matrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        b bVar = this.f1058z;
        if (bVar != null) {
            if (this.f1047i) {
                bVar.a();
            } else {
                bVar.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(float f11) {
        float f12 = this.f1051q;
        this.f1044e = f12 + (((this.f1047i ? 0.0f : 1.0f) - f12) * f11);
        o(getBounds());
        invalidateSelf();
    }

    @Override // b60.b
    void a(Canvas canvas, Paint paint) {
        if (this.f1055w.isEmpty()) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(n(this.f1053s, this.f1054v, this.f1044e));
        canvas.drawPath(this.f1055w, paint);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f1048k;
    }

    public void l() {
        this.f1047i = true;
        unscheduleSelf(this.A);
        float f11 = this.f1044e;
        if (f11 <= 0.0f) {
            q();
            return;
        }
        this.f1048k = true;
        this.f1051q = f11;
        this.f1049o = 250 - ((int) ((1.0f - f11) * 250.0f));
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f1046g = jUptimeMillis;
        scheduleSelf(this.A, jUptimeMillis + 16);
    }

    public void m() {
        unscheduleSelf(this.A);
        this.f1047i = false;
        float f11 = this.f1044e;
        if (f11 >= 1.0f) {
            q();
            return;
        }
        this.f1048k = true;
        this.f1051q = f11;
        this.f1049o = (int) ((1.0f - f11) * 250.0f);
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f1046g = jUptimeMillis;
        scheduleSelf(this.A, jUptimeMillis + 16);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        o(rect);
    }

    public Path p() {
        return this.f1055w;
    }

    public void r(int i11, int i12) {
        this.f1053s = i11;
        this.f1054v = i12;
    }

    public void s(int i11) {
        this.f1052r = i11;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        unscheduleSelf(this.A);
    }

    public void t(b bVar) {
        this.f1058z = bVar;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
    }
}
