package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import pg0.b;

/* JADX INFO: loaded from: classes8.dex */
public class ClipPagerTitleView extends View implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f83420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f83423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f83424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f83425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Rect f83426g;

    public ClipPagerTitleView(Context context) {
        super(context);
        this.f83426g = new Rect();
        e(context);
    }

    private void e(Context context) {
        int iA = og0.b.a(context, 16.0d);
        Paint paint = new Paint(1);
        this.f83425f = paint;
        paint.setTextSize(iA);
        int iA2 = og0.b.a(context, 10.0d);
        setPadding(iA2, 0, iA2, 0);
    }

    private int f(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        return mode != Integer.MIN_VALUE ? mode != 0 ? size : this.f83426g.height() + getPaddingTop() + getPaddingBottom() : Math.min(this.f83426g.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    private void g() {
        Paint paint = this.f83425f;
        String str = this.f83420a;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f83426g);
    }

    private int h(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        return mode != Integer.MIN_VALUE ? mode != 0 ? size : this.f83426g.width() + getPaddingLeft() + getPaddingRight() : Math.min(this.f83426g.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    @Override // pg0.d
    public void a(int i11, int i12, float f11, boolean z11) {
        this.f83423d = z11;
        this.f83424e = f11;
        invalidate();
    }

    @Override // pg0.d
    public void d(int i11, int i12, float f11, boolean z11) {
        this.f83423d = !z11;
        this.f83424e = 1.0f - f11;
        invalidate();
    }

    public int getClipColor() {
        return this.f83422c;
    }

    @Override // pg0.b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f83425f.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // pg0.b
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.f83426g.width() / 2);
    }

    @Override // pg0.b
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.f83426g.width() / 2);
    }

    @Override // pg0.b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f83425f.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.f83420a;
    }

    public int getTextColor() {
        return this.f83421b;
    }

    public float getTextSize() {
        return this.f83425f.getTextSize();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width = (getWidth() - this.f83426g.width()) / 2;
        Paint.FontMetrics fontMetrics = this.f83425f.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f83425f.setColor(this.f83421b);
        float f11 = width;
        float f12 = height;
        canvas.drawText(this.f83420a, f11, f12, this.f83425f);
        canvas.save();
        if (this.f83423d) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.f83424e, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.f83424e), 0.0f, getWidth(), getHeight());
        }
        this.f83425f.setColor(this.f83422c);
        canvas.drawText(this.f83420a, f11, f12, this.f83425f);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        g();
        setMeasuredDimension(h(i11), f(i12));
    }

    public void setClipColor(int i11) {
        this.f83422c = i11;
        invalidate();
    }

    public void setText(String str) {
        this.f83420a = str;
        requestLayout();
    }

    public void setTextColor(int i11) {
        this.f83421b = i11;
        invalidate();
    }

    public void setTextSize(float f11) {
        this.f83425f.setTextSize(f11);
        requestLayout();
    }

    @Override // pg0.d
    public void b(int i11, int i12) {
    }

    @Override // pg0.d
    public void c(int i11, int i12) {
    }
}
