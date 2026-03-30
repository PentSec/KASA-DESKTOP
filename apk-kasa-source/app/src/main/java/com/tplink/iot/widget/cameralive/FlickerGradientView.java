package com.tplink.iot.widget.cameralive;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class FlickerGradientView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GradientDrawable f63096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GradientDrawable f63097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private GradientDrawable f63098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private GradientDrawable f63099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Rect f63100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f63101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Rect f63102g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Rect f63103i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f63104k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ObjectAnimator f63105o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f63106p;

    public FlickerGradientView(Context context) {
        this(context, null);
    }

    private void a() {
        this.f63106p[0] = getResources().getColor(R.color.alarm_red_start);
        this.f63106p[1] = getResources().getColor(R.color.transparent);
        this.f63096a = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, this.f63106p);
        this.f63097b = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, this.f63106p);
        this.f63098c = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.f63106p);
        this.f63099d = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.f63106p);
        this.f63105o = new ObjectAnimator();
    }

    private void setColor(int i11) {
        this.f63104k = i11;
        this.f63106p[0] = i11;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f63100e == null) {
            Rect rect = new Rect(0, 0, 20, getBottom());
            this.f63100e = rect;
            this.f63096a.setBounds(rect);
        }
        this.f63096a.setColors(this.f63106p);
        this.f63096a.draw(canvas);
        if (this.f63101f == null) {
            Rect rect2 = new Rect(getRight() - 20, 0, getRight(), getBottom());
            this.f63101f = rect2;
            this.f63097b.setBounds(rect2);
        }
        this.f63097b.setColors(this.f63106p);
        this.f63097b.draw(canvas);
        if (this.f63102g == null) {
            Rect rect3 = new Rect(0, 0, getRight(), 20);
            this.f63102g = rect3;
            this.f63098c.setBounds(rect3);
        }
        this.f63098c.setColors(this.f63106p);
        this.f63098c.draw(canvas);
        if (this.f63103i == null) {
            Rect rect4 = new Rect(0, getBottom() - 20, getRight(), getBottom());
            this.f63103i = rect4;
            this.f63099d.setBounds(rect4);
        }
        this.f63099d.setColors(this.f63106p);
        this.f63099d.draw(canvas);
    }

    public FlickerGradientView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlickerGradientView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63106p = new int[2];
        a();
    }
}
