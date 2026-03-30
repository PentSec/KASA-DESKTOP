package com.tplink.libbaseui.base.widget;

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
import android.os.Message;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class CloudTerraceControlPanel extends View {
    int A;
    int B;
    float H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean[] f64445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f64446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f64447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Paint f64448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    RectF f64449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Bitmap f64450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    b f64451g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    c f64452i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f64453k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f64454o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f64455p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f64456q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    float f64457r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f64458s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f64459v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f64460w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f64461x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f64462y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f64463z;

    private static class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f64464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f64465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f64466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f64467d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f64468e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        AtomicBoolean f64469f;

        private b() {
            this.f64467d = false;
            this.f64468e = "LongPressHandler";
            this.f64469f = new AtomicBoolean(false);
        }

        void a(long j11) {
            this.f64466c = j11;
        }

        void b(long j11) {
            this.f64465b = j11;
        }

        void c(c cVar) {
            this.f64464a = cVar;
        }

        void d() {
            if (this.f64469f.get() || this.f64464a == null) {
                return;
            }
            sendEmptyMessageDelayed(0, this.f64465b);
            qb0.a.d(this.f64468e, "start");
            this.f64469f.set(true);
        }

        void e() {
            if (this.f64469f.get()) {
                this.f64469f.lazySet(false);
                removeMessages(0);
                this.f64467d = false;
                qb0.a.d(this.f64468e, "stop");
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            sendEmptyMessageDelayed(0, this.f64466c);
            if (!this.f64467d) {
                this.f64467d = true;
            }
            c cVar = this.f64464a;
            if (cVar != null) {
                cVar.Y0();
                qb0.a.d(this.f64468e, "trigger");
            }
        }
    }

    public interface c {
        void Y0();

        void Z1();
    }

    public CloudTerraceControlPanel(Context context) {
        this(context, null);
        d(null);
    }

    private float a(float f11) {
        return TypedValue.applyDimension(1, f11, getResources().getDisplayMetrics());
    }

    private void b(Canvas canvas, float f11, float f12, int i11, float f13, float f14) {
        float f15 = f11 - (f12 / 2.0f);
        RectF rectF = this.f64449e;
        int i12 = this.A;
        rectF.top = i12 - f15;
        rectF.bottom = i12 + f15;
        int i13 = this.f64463z;
        rectF.left = i13 - f15;
        rectF.right = i13 + f15;
        this.f64448d.setStrokeWidth(f12);
        this.f64448d.setColor(i11);
        canvas.drawArc(this.f64449e, f13, f14, false, this.f64448d);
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
        this.f64448d.setColor(SupportMenu.CATEGORY_MASK);
        this.f64448d.setStyle(Paint.Style.STROKE);
        this.f64448d.setAntiAlias(true);
        this.f64455p = a(43.0f);
        this.f64456q = a(6.0f);
        b bVar = new b();
        this.f64451g = bVar;
        bVar.a(1500L);
        this.f64451g.b(500L);
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, rz.k.ControlPanel);
            this.f64458s = typedArrayObtainStyledAttributes.getColor(rz.k.ControlPanel_ovalColor, 0);
            this.f64461x = typedArrayObtainStyledAttributes.getColor(rz.k.ControlPanel_innerCycleColor, 0);
            this.f64459v = typedArrayObtainStyledAttributes.getColor(rz.k.ControlPanel_lineColor, -986896);
            this.f64460w = typedArrayObtainStyledAttributes.getColor(rz.k.ControlPanel_gapColor, -1644826);
            this.B = typedArrayObtainStyledAttributes.getColor(rz.k.ControlPanel_shadowColor, 0);
            this.f64462y = typedArrayObtainStyledAttributes.getColor(rz.k.ControlPanel_pressColor, 844924350);
            this.H = typedArrayObtainStyledAttributes.getDimension(rz.k.ControlPanel_shadowWidth, a(6.0f));
            this.f64457r = typedArrayObtainStyledAttributes.getDimension(rz.k.ControlPanel_innerCycleRadius, a(18.0f));
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(rz.k.ControlPanel_arrowImage);
            if (drawable == null) {
                this.f64450f = c(rz.h.camera_cloud_terrace_arrow_white);
            } else {
                this.f64450f = ((BitmapDrawable) drawable).getBitmap();
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public int getClickedArea() {
        for (int i11 = 0; i11 < 4; i11++) {
            if (this.f64445a[i11]) {
                return i11;
            }
        }
        return -1;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.save();
        if (this.f64463z == 0) {
            this.f64463z = getWidth() >> 1;
            this.A = getHeight() >> 1;
        }
        float f11 = this.f64457r;
        b(canvas, f11, f11, this.f64461x, 0.0f, 360.0f);
        float f12 = this.f64457r;
        float f13 = this.f64456q;
        b(canvas, f12 + f13, f13, this.f64460w, 0.0f, 360.0f);
        b(canvas, this.f64454o, this.f64455p, this.f64458s, 0.0f, 360.0f);
        float f14 = this.f64454o;
        float f15 = this.H;
        b(canvas, f14 + f15, f15, this.B, 0.0f, 360.0f);
        for (int i11 = 0; i11 < 4; i11++) {
            this.f64448d.setColor(this.f64459v);
            this.f64448d.setStrokeWidth(a(1.0f));
            int i12 = this.f64463z;
            float f16 = this.f64454o;
            int i13 = this.A;
            canvas.drawLine(i12 + (f16 / 3.0f), i13 - (f16 / 3.0f), ((f16 / 7.0f) * 4.0f) + i12, i13 - ((f16 / 7.0f) * 4.0f), this.f64448d);
            canvas.drawBitmap(this.f64450f, this.f64463z + (this.f64454o / 2.0f), this.A - (r0.getHeight() >> 1), (Paint) null);
            if (this.f64445a[i11]) {
                b(canvas, this.f64454o - a(6.0f), this.f64455p - a(12.0f), this.f64462y, -40.0f, 80.0f);
            }
            canvas.rotate(90.0f, this.f64463z, this.A);
        }
        canvas.restore();
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f64453k == 0.0f) {
            float height = getHeight() < getWidth() ? getHeight() : getWidth() - (this.H * 2.0f);
            this.f64453k = height;
            this.f64454o = height / 2.0f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libbaseui.base.widget.CloudTerraceControlPanel.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public void setCommonTriggerDelay(long j11) {
        this.f64451g.a(j11);
    }

    public void setOnLongPressListener(@Nullable c cVar) {
        this.f64452i = cVar;
        this.f64451g.c(cVar);
    }

    public CloudTerraceControlPanel(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64445a = new boolean[4];
        this.f64446b = 1.19f;
        this.f64447c = 0.83f;
        this.f64448d = new Paint();
        this.f64449e = new RectF();
        d(attributeSet);
    }

    public CloudTerraceControlPanel(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64445a = new boolean[4];
        this.f64446b = 1.19f;
        this.f64447c = 0.83f;
        this.f64448d = new Paint();
        this.f64449e = new RectF();
        d(attributeSet);
    }
}
