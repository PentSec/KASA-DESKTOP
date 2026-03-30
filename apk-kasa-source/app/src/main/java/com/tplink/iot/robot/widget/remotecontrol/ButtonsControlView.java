package com.tplink.iot.robot.widget.remotecontrol;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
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
import com.tplink.kasa_android.R;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class ButtonsControlView extends View {
    int A;
    float B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean[] f49167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f49168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f49169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Paint f49170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    RectF f49171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Bitmap f49172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    a f49173g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f49174i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f49175k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f49176o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f49177p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f49178q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f49179r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f49180s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f49181v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f49182w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f49183x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f49184y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f49185z;

    public interface b {
    }

    public ButtonsControlView(Context context) {
        this(context, null);
        d(null);
    }

    private float a(float f11) {
        return TypedValue.applyDimension(1, f11, getResources().getDisplayMetrics());
    }

    private void b(Canvas canvas, float f11, float f12, int i11, float f13, float f14) {
        float f15 = f11 - (f12 / 2.0f);
        RectF rectF = this.f49171e;
        int i12 = this.f49185z;
        rectF.top = i12 - f15;
        rectF.bottom = i12 + f15;
        int i13 = this.f49184y;
        rectF.left = i13 - f15;
        rectF.right = i13 + f15;
        this.f49170d.setStrokeWidth(f12);
        this.f49170d.setColor(i11);
        canvas.drawArc(this.f49171e, f13, f14, false, this.f49170d);
    }

    private Bitmap c(@DrawableRes int i11) {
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

    private void d(AttributeSet attributeSet) {
        this.f49170d.setColor(SupportMenu.CATEGORY_MASK);
        this.f49170d.setStyle(Paint.Style.STROKE);
        this.f49170d.setAntiAlias(true);
        a aVar = new a();
        this.f49173g = aVar;
        aVar.a(1500L);
        this.f49173g.b(500L);
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, oo.b.ControlPanel);
            this.f49179r = typedArrayObtainStyledAttributes.getColor(7, 0);
            this.f49182w = typedArrayObtainStyledAttributes.getColor(3, 0);
            this.f49180s = typedArrayObtainStyledAttributes.getColor(6, -986896);
            this.f49181v = typedArrayObtainStyledAttributes.getColor(1, -1644826);
            this.A = typedArrayObtainStyledAttributes.getColor(14, 0);
            this.f49183x = typedArrayObtainStyledAttributes.getColor(9, 844924350);
            this.B = typedArrayObtainStyledAttributes.getDimension(15, a(6.0f));
            this.f49178q = typedArrayObtainStyledAttributes.getDimension(4, a(18.0f));
            this.f49176o = typedArrayObtainStyledAttributes.getDimension(13, a(43.0f));
            this.f49177p = typedArrayObtainStyledAttributes.getDimension(2, a(6.0f));
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            if (drawable == null) {
                this.f49172f = c(R.mipmap.camera_cloud_terrace_arrow_white);
            } else {
                this.f49172f = ((BitmapDrawable) drawable).getBitmap();
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public int getClickedArea() {
        for (int i11 = 0; i11 < 4; i11++) {
            if (this.f49167a[i11]) {
                return i11;
            }
        }
        return -1;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.save();
        if (this.f49184y == 0) {
            this.f49184y = getWidth() >> 1;
            this.f49185z = getHeight() >> 1;
        }
        float f11 = this.f49178q;
        b(canvas, f11, f11, this.f49182w, 0.0f, 360.0f);
        float f12 = this.f49178q;
        float f13 = this.f49177p;
        b(canvas, f12 + f13, f13, this.f49181v, 0.0f, 360.0f);
        b(canvas, this.f49175k, this.f49176o, this.f49179r, 0.0f, 360.0f);
        float f14 = this.f49175k;
        float f15 = this.B;
        b(canvas, f14 + f15, f15, this.A, 0.0f, 360.0f);
        for (int i11 = 0; i11 < 4; i11++) {
            this.f49170d.setColor(this.f49180s);
            this.f49170d.setStrokeWidth(a(3.0f));
            int i12 = this.f49184y;
            float f16 = this.f49175k;
            int i13 = this.f49185z;
            canvas.drawLine(i12 + (f16 / 3.0f), i13 - (f16 / 3.0f), ((f16 / 7.0f) * 4.0f) + i12, i13 - ((f16 / 7.0f) * 4.0f), this.f49170d);
            this.f49170d.setStrokeWidth(a(1.0f));
            canvas.drawBitmap(this.f49172f, this.f49184y + (this.f49175k / 2.0f), this.f49185z - (r0.getHeight() >> 1), (Paint) null);
            if (this.f49167a[i11]) {
                b(canvas, this.f49175k - a(6.0f), this.f49176o - a(12.0f), this.f49183x, -40.0f, 80.0f);
            }
            canvas.rotate(90.0f, this.f49184y, this.f49185z);
        }
        canvas.restore();
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f49174i == 0.0f) {
            float height = getHeight() < getWidth() ? getHeight() : getWidth() - (this.B * 2.0f);
            this.f49174i = height;
            this.f49175k = height / 2.0f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.widget.remotecontrol.ButtonsControlView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public void setOnLongPressListener(@Nullable b bVar) {
        this.f49173g.c(bVar);
    }

    public ButtonsControlView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f49167a = new boolean[4];
        this.f49168b = 1.19f;
        this.f49169c = 0.83f;
        this.f49170d = new Paint();
        this.f49171e = new RectF();
        d(attributeSet);
    }

    public ButtonsControlView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f49167a = new boolean[4];
        this.f49168b = 1.19f;
        this.f49169c = 0.83f;
        this.f49170d = new Paint();
        this.f49171e = new RectF();
        d(attributeSet);
    }

    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f49186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f49187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f49188c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f49189d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        AtomicBoolean f49190e;

        public a() {
            super(Looper.myLooper());
            this.f49188c = false;
            this.f49189d = "LongPressHandler";
            this.f49190e = new AtomicBoolean(false);
        }

        void a(long j11) {
            this.f49187b = j11;
        }

        void b(long j11) {
            this.f49186a = j11;
        }

        void d() {
            this.f49190e.get();
        }

        void e() {
            if (this.f49190e.get()) {
                this.f49190e.lazySet(false);
                removeMessages(0);
                this.f49188c = false;
                qb0.a.d("LongPressHandler", "stop");
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            sendEmptyMessageDelayed(0, this.f49187b);
            if (this.f49188c) {
                return;
            }
            this.f49188c = true;
        }

        void c(b bVar) {
        }
    }
}
