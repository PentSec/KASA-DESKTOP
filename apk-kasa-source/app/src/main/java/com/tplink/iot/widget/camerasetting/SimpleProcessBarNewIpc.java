package com.tplink.iot.widget.camerasetting;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import oo.b;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleProcessBarNewIpc extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f63249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f63250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f63251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SdCardStatus f63252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f63253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f63254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63255g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f63256i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f63257k;

    public SimpleProcessBarNewIpc(Context context) {
        super(context);
        this.f63249a = getResources().getColor(R.color.playback_calender_mark_day);
        this.f63250b = getResources().getColor(R.color.color_d9d9d9);
        this.f63251c = getResources().getColor(R.color.tomato);
        this.f63253e = a(getContext(), 5.0f);
        this.f63254f = new Paint(1);
        this.f63257k = 0;
    }

    private int a(Context context, float f11) {
        return Math.round(TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics()));
    }

    private void b(Canvas canvas, int i11) {
        float f11 = this.f63256i;
        float f12 = this.f63253e;
        canvas.drawRoundRect(0.0f, 0.0f, i11, f11, f12, f12, this.f63254f);
    }

    public int getProcess() {
        return this.f63257k;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f63255g = getWidth();
        this.f63256i = getHeight();
        if (!SdCardStatus.ABNORMAL.equals(this.f63252d)) {
            SdCardStatus sdCardStatus = SdCardStatus.FULL;
            if (!sdCardStatus.equals(this.f63252d)) {
                if (SdCardStatus.UNFORMATTED.equals(this.f63252d)) {
                    this.f63254f.setColor(this.f63250b);
                    b(canvas, this.f63255g);
                    return;
                } else {
                    if (sdCardStatus.equals(this.f63252d)) {
                        this.f63254f.setColor(this.f63251c);
                        b(canvas, this.f63255g);
                        return;
                    }
                    this.f63254f.setColor(this.f63250b);
                    this.f63254f.setStyle(Paint.Style.FILL);
                    b(canvas, this.f63255g);
                    float f11 = (float) (((double) this.f63257k) / 100.0d);
                    this.f63254f.setColor(this.f63249a);
                    b(canvas, (int) (this.f63255g * f11));
                    return;
                }
            }
        }
        this.f63254f.setColor(this.f63251c);
        b(canvas, this.f63255g);
    }

    public void setBgColor(int i11) {
        this.f63250b = i11;
    }

    public void setNormalColor(int i11) {
        this.f63249a = i11;
    }

    public void setProcess(int i11) {
        this.f63257k = i11;
        invalidate();
    }

    public void setStatus(SdCardStatus sdCardStatus) {
        this.f63252d = sdCardStatus;
    }

    public SimpleProcessBarNewIpc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimpleProcessBarNewIpc(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63249a = getResources().getColor(R.color.playback_calender_mark_day);
        this.f63250b = getResources().getColor(R.color.color_d9d9d9);
        this.f63251c = getResources().getColor(R.color.tomato);
        this.f63253e = a(getContext(), 5.0f);
        this.f63254f = new Paint(1);
        this.f63257k = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.SimpleProcessBarNewIpc);
        this.f63249a = typedArrayObtainStyledAttributes.getColor(2, getResources().getColor(R.color.playback_calender_mark_day));
        this.f63250b = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.color_d9d9d9));
        this.f63251c = typedArrayObtainStyledAttributes.getColor(1, getResources().getColor(R.color.tomato));
        typedArrayObtainStyledAttributes.recycle();
    }
}
