package com.tplink.iot.robot.widget.remotecontrol;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class ButtonsWithoutDownControlView extends View {
    int A;
    int B;
    int H;
    int I;
    int L;
    int M;
    int P;
    float Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean[] f49191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean[] f49192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Paint f49193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    RectF f49194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Bitmap f49195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Bitmap f49196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Bitmap f49197g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Bitmap f49198i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Bitmap f49199k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Bitmap f49200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    a f49201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    b f49202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    float f49203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    float f49204s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    float f49205v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    float f49206w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    float f49207x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f49208y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f49209z;

    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        b f49210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f49211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f49212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f49213d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f49214e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        AtomicBoolean f49215f;

        public a() {
            super(Looper.myLooper());
            this.f49213d = false;
            this.f49214e = "LongPressHandler";
            this.f49215f = new AtomicBoolean(false);
        }

        void a(long j11) {
            this.f49212c = j11;
        }

        void b(long j11) {
            this.f49211b = j11;
        }

        void c(b bVar) {
            this.f49210a = bVar;
        }

        void d() {
            if (this.f49215f.get() || this.f49210a == null) {
                return;
            }
            sendEmptyMessageDelayed(0, this.f49211b);
            qb0.a.d("LongPressHandler", "start");
            this.f49215f.set(true);
        }

        void e() {
            if (this.f49215f.get()) {
                this.f49215f.lazySet(false);
                removeMessages(0);
                this.f49213d = false;
                qb0.a.d("LongPressHandler", "stop");
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            sendEmptyMessageDelayed(0, this.f49212c);
            if (!this.f49213d) {
                this.f49213d = true;
            }
            b bVar = this.f49210a;
            if (bVar != null) {
                bVar.Y0();
                qb0.a.d("LongPressHandler", "trigger");
            }
        }
    }

    public interface b {
        void Y0();

        void Z1();
    }

    public ButtonsWithoutDownControlView(Context context) {
        this(context, null);
        h(null);
    }

    private Bitmap a(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(-1.0f, -1.0f);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    private float b(float f11) {
        return TypedValue.applyDimension(1, f11, getResources().getDisplayMetrics());
    }

    private void c(Canvas canvas, float f11, float f12, int i11, float f13, float f14) {
        float f15 = f11 - (f12 / 2.0f);
        RectF rectF = this.f49194d;
        int i12 = this.M;
        rectF.top = i12 - f15;
        rectF.bottom = i12 + f15;
        int i13 = this.L;
        rectF.left = i13 - f15;
        rectF.right = i13 + f15;
        this.f49193c.setStrokeWidth(f12);
        this.f49193c.setColor(i11);
        canvas.drawArc(this.f49194d, f13, f14, false, this.f49193c);
    }

    private Bitmap d(@DrawableRes int i11) {
        if (i11 == -1) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(getResources(), i11, options);
        options.inSampleSize = 1;
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(getResources(), i11, options);
    }

    private int e(float f11, int i11) {
        return (Math.min(255, Math.max(0, (int) (f11 * 255.0f))) << 24) + (i11 & 16777215);
    }

    private Bitmap g(Drawable drawable, int i11) {
        Bitmap bitmapD = drawable == null ? d(i11) : ((BitmapDrawable) drawable).getBitmap();
        return bitmapD != null ? f(bitmapD, (int) b(24.0f), (int) b(24.0f)) : bitmapD;
    }

    private void h(AttributeSet attributeSet) {
        this.f49193c.setColor(SupportMenu.CATEGORY_MASK);
        this.f49193c.setStyle(Paint.Style.STROKE);
        this.f49193c.setAntiAlias(true);
        a aVar = new a();
        this.f49201p = aVar;
        aVar.a(500L);
        this.f49201p.b(20L);
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, oo.b.ControlPanel);
            this.f49208y = typedArrayObtainStyledAttributes.getColor(7, 0);
            this.B = typedArrayObtainStyledAttributes.getColor(3, 0);
            this.f49209z = typedArrayObtainStyledAttributes.getColor(6, -986896);
            this.A = typedArrayObtainStyledAttributes.getColor(1, -1644826);
            this.P = typedArrayObtainStyledAttributes.getColor(14, 0);
            int color = typedArrayObtainStyledAttributes.getColor(9, 844924350);
            this.H = color;
            this.I = e(0.5f, color);
            this.Q = typedArrayObtainStyledAttributes.getDimension(15, b(6.0f));
            this.f49207x = typedArrayObtainStyledAttributes.getDimension(4, b(18.0f));
            this.f49205v = typedArrayObtainStyledAttributes.getDimension(13, b(43.0f));
            this.f49206w = typedArrayObtainStyledAttributes.getDimension(2, b(6.0f));
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(8);
            Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(5);
            Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(10);
            Drawable drawable5 = typedArrayObtainStyledAttributes.getDrawable(12);
            Drawable drawable6 = typedArrayObtainStyledAttributes.getDrawable(11);
            this.f49195e = g(drawable, 2131235493);
            this.f49196f = g(drawable2, 2131235496);
            this.f49197g = a(g(drawable3, 2131235494));
            this.f49198i = a(g(drawable4, 2131235495));
            this.f49199k = g(drawable5, 2131235497);
            this.f49200o = g(drawable6, 2131235498);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public Bitmap f(Bitmap bitmap, int i11, int i12) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i11 / width, i12 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public int getClickedArea() {
        for (int i11 = 0; i11 < 4; i11++) {
            if (this.f49191a[i11]) {
                return i11;
            }
        }
        return -1;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.save();
        if (this.L == 0) {
            this.L = getWidth() >> 1;
            this.M = getWidth() >> 1;
        }
        float f11 = this.f49207x;
        c(canvas, f11, f11, this.B, 0.0f, 360.0f);
        float f12 = this.f49207x;
        float f13 = this.f49206w;
        c(canvas, f12 + f13, f13, this.A, 0.0f, 360.0f);
        c(canvas, this.f49204s, this.f49205v, this.f49208y, 0.0f, 360.0f);
        float f14 = this.f49204s;
        float f15 = this.Q;
        c(canvas, f14 + f15, f15, this.P, 0.0f, 360.0f);
        for (int i11 = 0; i11 < 4; i11++) {
            this.f49193c.setColor(this.f49209z);
            this.f49193c.setStrokeWidth(b(2.0f));
            if (i11 == 0 || i11 == 3) {
                int i12 = this.L;
                float f16 = this.f49204s;
                int i13 = this.M;
                canvas.drawLine(i12 + (f16 / 3.0f), i13 - (f16 / 3.0f), ((f16 / 7.0f) * 4.0f) + i12, i13 - ((f16 / 7.0f) * 4.0f), this.f49193c);
            }
            this.f49193c.setStrokeWidth(b(1.0f));
            if (i11 != 1) {
                Bitmap bitmap = this.f49195e;
                if (i11 == 0) {
                    bitmap = this.f49199k;
                } else if (i11 == 2) {
                    bitmap = this.f49197g;
                }
                canvas.drawBitmap(bitmap, this.L + (this.f49204s / 2.0f) + (bitmap.getWidth() >> 1), this.M - (bitmap.getHeight() >> 1), (Paint) null);
            }
            if (this.f49191a[i11]) {
                c(canvas, this.f49204s - b(4.0f), this.f49205v - b(8.0f), this.H, -45.0f, 90.0f);
                Bitmap bitmap2 = this.f49196f;
                if (i11 == 0) {
                    bitmap2 = this.f49200o;
                } else if (i11 == 2) {
                    bitmap2 = this.f49198i;
                }
                canvas.drawBitmap(bitmap2, this.L + (this.f49204s / 2.0f) + (bitmap2.getWidth() >> 1), this.M - (bitmap2.getHeight() >> 1), (Paint) null);
            }
            if (this.f49192b[i11]) {
                c(canvas, this.f49204s - b(4.0f), this.f49205v - b(8.0f), this.I, -45.0f, 90.0f);
            }
            canvas.rotate(90.0f, this.L, this.M);
        }
        canvas.restore();
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f49203r == 0.0f) {
            float width = getWidth() - (this.Q * 2.0f);
            this.f49203r = width;
            this.f49204s = width / 2.0f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0117  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.widget.remotecontrol.ButtonsWithoutDownControlView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setOnLongPressListener(@Nullable b bVar) {
        this.f49202q = bVar;
        this.f49201p.c(bVar);
    }

    public ButtonsWithoutDownControlView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f49191a = new boolean[4];
        this.f49192b = new boolean[]{false, false, false, false};
        this.f49193c = new Paint();
        this.f49194d = new RectF();
        h(attributeSet);
    }

    public ButtonsWithoutDownControlView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f49191a = new boolean[4];
        this.f49192b = new boolean[]{false, false, false, false};
        this.f49193c = new Paint();
        this.f49194d = new RectF();
        h(attributeSet);
    }
}
