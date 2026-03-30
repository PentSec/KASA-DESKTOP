package com.tplink.hellotp.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes3.dex */
public class BulbPreferredStateView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f21955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f21956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f21957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f21958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f21959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f21960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f21961g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f21962i;

    public BulbPreferredStateView(Context context) {
        super(context);
        this.f21956b = true;
        this.f21957c = false;
        this.f21958d = false;
        this.f21959e = false;
        this.f21962i = false;
    }

    private void a(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        int i11 = u7.f.brownish_grey;
        if (this.f21962i) {
            i11 = u7.f.brownish_grey_76;
        }
        paint.setColor(i11);
        paint.setStrokeWidth(TypedValue.applyDimension(1, this.f21962i ? 0.2f : 1.0f, getResources().getDisplayMetrics()));
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f21955a, paint);
    }

    private void c(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(Color.parseColor("#3d7396"));
        paint.setStrokeWidth(TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics()));
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f21955a - TypedValue.applyDimension(1, 1.5f, getResources().getDisplayMetrics()), paint);
    }

    public void b(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f21960f);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f21955a - TypedValue.applyDimension(1, 0.5f, getResources().getDisplayMetrics()), paint);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setTextSize(TypedValue.applyDimension(2, 10.0f, getResources().getDisplayMetrics()));
        paint.setTextAlign(Paint.Align.LEFT);
        Rect rect = new Rect();
        String str = Integer.toString(this.f21961g) + "%";
        paint.getTextBounds(str, 0, str.length(), rect);
        paint.getFontMetricsInt();
        int height = (getHeight() / 2) + ((int) ((this.f21955a - TypedValue.applyDimension(1, 0.5f, getResources().getDisplayMetrics())) * 2.0f)) + ((int) TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics()));
        if (this.f21956b) {
            canvas.drawText(str, (getMeasuredWidth() / 2) - (rect.width() / 2), height, paint);
        }
    }

    public int getColor() {
        return this.f21960f;
    }

    public int getCurrentBrightness() {
        return this.f21961g;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f21957c) {
            setBackgroundResource(u7.h.ic_auto_white_button);
            return;
        }
        b(canvas);
        if (this.f21958d) {
            c(canvas);
        } else {
            a(canvas);
        }
        if (this.f21959e) {
            setBackgroundResource(u7.h.custom_unselected_schedule);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode != 1073741824) {
            size = mode == Integer.MIN_VALUE ? Math.min(0, size) : 0;
        }
        if (mode2 != 1073741824) {
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(0, size2) : 0;
        }
        this.f21955a = (int) ((Math.min(size, size2) / 2) - TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics()));
        setMeasuredDimension(size, size2);
    }

    public void setColor(int i11) {
        this.f21962i = false;
        this.f21960f = i11;
        invalidate();
    }

    public void setCurrentBrightness(int i11) {
        this.f21961g = i11;
        invalidate();
    }

    public void setEmptyStateView() {
        this.f21962i = true;
        this.f21960f = 0;
        setIsDrawNumber(false);
    }

    public void setIsCircadianMode(boolean z11) {
        this.f21962i = false;
        this.f21957c = z11;
        invalidate();
    }

    public void setIsCustom(boolean z11) {
        this.f21959e = z11;
        invalidate();
    }

    public void setIsDrawNumber(boolean z11) {
        this.f21956b = z11;
        invalidate();
    }

    public void setIsSlected(boolean z11) {
        this.f21958d = z11;
        setSelected(z11);
        invalidate();
    }

    public BulbPreferredStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21956b = true;
        this.f21957c = false;
        this.f21958d = false;
        this.f21959e = false;
        this.f21962i = false;
    }

    public BulbPreferredStateView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f21956b = true;
        this.f21957c = false;
        this.f21958d = false;
        this.f21959e = false;
        this.f21962i = false;
    }
}
