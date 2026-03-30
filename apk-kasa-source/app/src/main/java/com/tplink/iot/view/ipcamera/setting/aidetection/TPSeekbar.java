package com.tplink.iot.view.ipcamera.setting.aidetection;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class TPSeekbar extends AppCompatSeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f53929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f53930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f53931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f53934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f53935g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f53936i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f53937k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f53938o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f53939p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f53940q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f53941r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    float f53942s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    float f53943v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    float f53944w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b f53945x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f53946y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final SeekBar.OnSeekBarChangeListener f53947z;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (TPSeekbar.this.f53946y != null) {
                TPSeekbar.this.f53946y.onProgressChanged(seekBar, i11, z11);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (TPSeekbar.this.f53946y != null) {
                TPSeekbar.this.f53946y.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            TPSeekbar tPSeekbar = (TPSeekbar) seekBar;
            if (TPSeekbar.this.f53945x != null) {
                TPSeekbar.this.f53945x.a(tPSeekbar.getRealProgress());
            }
            if (TPSeekbar.this.f53946y != null) {
                TPSeekbar.this.f53946y.onStopTrackingTouch(seekBar);
            }
        }
    }

    public interface b {
        void a(int i11);
    }

    public TPSeekbar(@NonNull Context context) {
        super(context);
        this.f53947z = new a();
    }

    private void c() {
        this.f53937k = this.f53934f + getRealProgress() + this.f53935g;
    }

    private void d() {
        Paint paint = this.f53929a;
        String str = this.f53937k;
        paint.getTextBounds(str, 0, str.length(), this.f53930b);
        this.f53938o = this.f53930b.width();
        this.f53939p = this.f53930b.height();
    }

    private void e() {
        this.f53941r = this.f53939p;
        if (n00.a.d(getContext())) {
            this.f53940q = this.f53942s + (((this.f53933e - super.getProgress()) - this.f53932d) * this.f53944w) + (this.f53938o / 2.0f);
        } else {
            this.f53940q = (this.f53942s + (super.getProgress() * this.f53944w)) - (this.f53938o / 2.0f);
        }
    }

    private void f() {
        Paint paint = new Paint();
        this.f53929a = paint;
        paint.setTextSize(this.f53931c);
        this.f53929a.setColor(this.f53936i);
        this.f53929a.setAntiAlias(true);
        this.f53930b = new Rect();
        float width = (getWidth() - getProgressDrawable().getBounds().width()) / 2.0f;
        this.f53942s = width;
        float width2 = getWidth() - width;
        this.f53943v = width2;
        this.f53944w = (width2 - this.f53942s) / (this.f53933e - this.f53932d);
        c();
        d();
        e();
    }

    public synchronized int getRealProgress() {
        return super.getProgress() + this.f53932d;
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        c();
        d();
        e();
        if (eh0.a.c(this.f53937k)) {
            this.f53937k = String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(Integer.parseInt(this.f53937k)));
        }
        canvas.drawText(this.f53937k, this.f53940q, this.f53941r, this.f53929a);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        f();
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.f53946y = onSeekBarChangeListener;
    }

    public void setOnStopTouchSeekbar(b bVar) {
        this.f53945x = bVar;
    }

    public synchronized void setRealProgress(int i11) {
        super.setProgress(i11 - this.f53932d);
    }

    public void setmProgress(int i11) {
        setRealProgress(i11);
    }

    public TPSeekbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a();
        this.f53947z = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.CustomSeekbar);
        this.f53931c = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
        this.f53932d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f53933e = typedArrayObtainStyledAttributes.getInteger(1, 0);
        this.f53934f = typedArrayObtainStyledAttributes.getString(0);
        this.f53935g = typedArrayObtainStyledAttributes.getString(4);
        this.f53936i = typedArrayObtainStyledAttributes.getColor(5, getResources().getColor(R.color.black));
        int integer = typedArrayObtainStyledAttributes.getInteger(3, 0);
        if (this.f53934f == null) {
            this.f53934f = "";
        }
        if (this.f53935g == null) {
            this.f53935g = "";
        }
        setRealProgress(integer);
        setMax(this.f53933e - this.f53932d);
        super.setOnSeekBarChangeListener(aVar);
    }

    public TPSeekbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f53947z = new a();
    }
}
