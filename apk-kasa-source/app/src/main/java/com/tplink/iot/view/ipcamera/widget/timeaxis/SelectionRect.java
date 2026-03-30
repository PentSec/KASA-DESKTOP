package com.tplink.iot.view.ipcamera.widget.timeaxis;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class SelectionRect extends View {
    private int A;
    private int B;
    private int H;
    private int I;
    private int L;
    private int M;
    private int M1;
    private int P;
    private int Q;
    private int V1;
    private Path V2;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f55025b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f55026b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private Paint f55027b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f55028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f55029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f55030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f55031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f55032g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f55033i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f55034i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private Paint f55035i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f55036k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private Bitmap f55037m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private Paint f55038n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f55039o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private a f55040o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f55041p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private String f55042p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f55043p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private Paint f55044p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private float f55045p3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f55046q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f55047r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f55048s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f55049v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int f55050v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private Rect f55051v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private Bitmap f55052v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f55053w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f55054x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f55055x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private Paint f55056x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f55057y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f55058y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private Paint f55059y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f55060z;

    public interface a {
        void b(int i11);

        String g(int i11);

        String i(int i11);

        void j(int i11);
    }

    public SelectionRect(Context context) {
        super(context);
        this.f55024a = SelectionRect.class.getSimpleName();
        this.f55025b = R.color.white;
        this.f55028c = c.a(14.0f, getContext());
        this.f55029d = R.color.black;
        this.f55030e = R.color.color_474747;
        this.f55031f = R.color.color_636363;
        this.f55032g = c.a(2.0f, getContext());
        this.f55033i = c.a(3.0f, getContext());
        this.f55036k = c.a(12.0f, getContext());
        int iA = c.a(30.0f, getContext());
        this.f55039o = iA;
        int iA2 = c.a(16.0f, getContext());
        this.f55041p = iA2;
        this.f55046q = c.a(4.0f, getContext());
        this.f55047r = c.a(16.0f, getContext());
        this.f55048s = c.a(5.0f, getContext());
        this.f55049v = c.a(6.5f, getContext());
        this.f55055x1 = iA;
        this.M1 = iA2;
        this.f55051v2 = new Rect();
        this.V2 = new Path();
        this.f55045p3 = 1.0f;
    }

    private Bitmap a(Bitmap bitmap, float f11, float f12) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.preScale(f11, f12);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        if (bitmapCreateBitmap.equals(bitmap)) {
            return bitmapCreateBitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    public int getCursorPosition() {
        return this.W;
    }

    public int getMinimumValidLeftBoundaryX() {
        return this.A + this.B;
    }

    public int getValidLeftBoundaryX() {
        return this.H;
    }

    public int getValidRightBoundaryX() {
        return this.I;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.f55052v3, this.H - this.B, this.L - this.f55026b1, this.f55035i2);
        canvas.drawBitmap(this.f55037m4, this.I, this.L - this.f55026b1, this.f55035i2);
        canvas.drawRect(this.H, r1 - this.f55026b1, this.I, this.L, this.f55027b2);
        canvas.drawRect(this.H, this.M, this.I, r1 + this.f55026b1, this.f55027b2);
        int i11 = this.W;
        int i12 = this.Q;
        int i13 = i11 + (i12 / 2);
        int i14 = this.H;
        if (i13 < i14 || i13 > (i14 = this.I)) {
            int i15 = i12 / 2;
            i13 = i15 + i14;
        }
        int i16 = i13;
        int i17 = (this.f55047r + this.P) - this.f55046q;
        int i18 = this.f55026b1;
        float f11 = i16;
        canvas.drawRoundRect(i16 - i12, i17 - i18, f11, i17 + (this.M - this.L) + i18, i12 / 2.0f, i12 / 2.0f, this.f55038n4);
        Paint paint = this.f55044p2;
        String str = this.f55042p0;
        paint.getTextBounds(str, 0, str.length(), this.f55051v2);
        int iWidth = this.f55051v2.width();
        int iHeight = this.f55051v2.height();
        int i19 = this.Q;
        int i21 = this.f55048s;
        int i22 = this.P;
        int i23 = this.f55046q;
        int i24 = this.f55032g;
        canvas.drawRoundRect((f11 - ((i19 + iWidth) / 2.0f)) - i21, ((i22 - iHeight) - (i23 * 3)) - i24, ((i19 + iWidth) / 2.0f) + f11 + i21, i22 - i24, i23, i23, this.f55056x2);
        this.V2.reset();
        this.V2.moveTo(i16 - this.f55048s, this.P - this.f55032g);
        this.V2.lineTo(f11, (this.P - this.f55032g) + this.f55049v);
        this.V2.lineTo(i16 + this.f55048s, this.P - this.f55032g);
        this.V2.close();
        canvas.drawPath(this.V2, this.f55059y2);
        canvas.drawText(this.f55042p0, f11 - ((this.Q + iWidth) / 2.0f), this.P - (this.f55046q * 2), this.f55044p2);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        setMeasuredDimension(size, size2);
        this.f55060z = size2;
        this.f55057y = size;
        this.f55058y1 = size;
        int i13 = this.f55055x1;
        int i14 = this.B;
        this.H = ((size / 2) - i13) + i14;
        this.I = ((size / 2) + i13) - i14;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01bd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.widget.timeaxis.SelectionRect.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCursorPosition(int i11, String str, boolean z11) {
        if (this.f55050v1 == 1) {
            this.W = i11;
            this.f55042p0 = str;
            if (z11) {
                invalidate();
            }
        }
    }

    public void setCursorPositionWhenDragging(int i11, String str) {
        this.W = i11;
        this.f55042p0 = str;
    }

    public void setOnTouchActionListener(a aVar) {
        this.f55040o4 = aVar;
    }

    public void setValidHorizontalPosition(int i11, int i12) {
        this.H = i11;
        this.I = i12;
        invalidate();
    }

    public void setValidVerticalPosition(int i11, int i12, int i13, int i14, int i15) {
        this.L = i11;
        this.M = i12;
        this.P = i13 + this.f55046q;
        if (i14 > 0) {
            this.f55055x1 = i14;
        }
        if (i15 > 0) {
            this.f55058y1 = i15;
        }
        float height = ((((i12 - i11) + 1) + (this.f55032g * 2)) * 1.0f) / this.f55052v3.getHeight();
        this.f55045p3 = height;
        this.f55052v3 = a(this.f55052v3, height, height);
        Bitmap bitmap = this.f55037m4;
        float f11 = this.f55045p3;
        this.f55037m4 = a(bitmap, f11, f11);
        int width = this.f55052v3.getWidth();
        this.B = width;
        int i16 = this.f55057y;
        int i17 = this.f55055x1;
        this.H = ((i16 / 2) - i17) + width;
        this.I = ((i16 / 2) + i17) - width;
        invalidate();
    }

    public SelectionRect(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SelectionRect(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f55024a = SelectionRect.class.getSimpleName();
        this.f55025b = R.color.white;
        this.f55028c = c.a(14.0f, getContext());
        this.f55029d = R.color.black;
        this.f55030e = R.color.color_474747;
        this.f55031f = R.color.color_636363;
        this.f55032g = c.a(2.0f, getContext());
        this.f55033i = c.a(3.0f, getContext());
        this.f55036k = c.a(12.0f, getContext());
        int iA = c.a(30.0f, getContext());
        this.f55039o = iA;
        int iA2 = c.a(16.0f, getContext());
        this.f55041p = iA2;
        this.f55046q = c.a(4.0f, getContext());
        this.f55047r = c.a(16.0f, getContext());
        this.f55048s = c.a(5.0f, getContext());
        this.f55049v = c.a(6.5f, getContext());
        this.f55055x1 = iA;
        this.M1 = iA2;
        this.f55051v2 = new Rect();
        this.V2 = new Path();
        this.f55045p3 = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.SelectionRect);
        for (int i12 = 0; i12 < typedArrayObtainStyledAttributes.length(); i12++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i12);
            if (index == 0) {
                this.f55034i1 = typedArrayObtainStyledAttributes.getColor(index, getResources().getColor(R.color.black));
            } else if (index == 1) {
                this.f55026b1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f55032g);
            } else if (index == 2) {
                this.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f55036k);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f55052v3 = BitmapFactory.decodeResource(getResources(), R.drawable.record_delay_left_drager_nor);
        this.f55037m4 = BitmapFactory.decodeResource(getResources(), R.drawable.record_delay_right_drager_nor);
        Bitmap bitmap = this.f55052v3;
        float f11 = this.f55045p3;
        this.f55052v3 = a(bitmap, f11, f11);
        Bitmap bitmap2 = this.f55037m4;
        float f12 = this.f55045p3;
        this.f55037m4 = a(bitmap2, f12, f12);
        this.B = this.f55052v3.getWidth();
        this.Q = this.f55033i;
        Paint paint = new Paint(4);
        this.f55027b2 = paint;
        paint.setAntiAlias(true);
        this.f55027b2.setColor(this.f55034i1);
        Paint paint2 = new Paint(4);
        this.f55035i2 = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint(4);
        this.f55038n4 = paint3;
        paint3.setAntiAlias(true);
        this.f55038n4.setColor(getResources().getColor(R.color.color_474747));
        Paint paint4 = new Paint(4);
        this.f55044p2 = paint4;
        paint4.setAntiAlias(true);
        this.f55044p2.setColor(getResources().getColor(R.color.white));
        this.f55044p2.setTextSize(this.f55028c);
        Paint paint5 = new Paint(4);
        this.f55056x2 = paint5;
        paint5.setAntiAlias(true);
        this.f55056x2.setColor(getResources().getColor(R.color.color_636363));
        this.f55056x2.setStyle(Paint.Style.FILL);
        Paint paint6 = new Paint(4);
        this.f55059y2 = paint6;
        paint6.setAntiAlias(true);
        this.f55059y2.setColor(getResources().getColor(R.color.color_636363));
        this.f55059y2.setStrokeWidth(1.0f);
        this.f55059y2.setStyle(Paint.Style.FILL);
        this.f55043p1 = 0;
        this.f55050v1 = 1;
        this.V1 = 2;
        this.f55053w = 0.0f;
        this.f55054x = 0.0f;
    }
}
