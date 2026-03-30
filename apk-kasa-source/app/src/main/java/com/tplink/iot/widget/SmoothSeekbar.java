package com.tplink.iot.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSeekBar;

/* JADX INFO: loaded from: classes6.dex */
public class SmoothSeekbar extends AppCompatSeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f62755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f62756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f62757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f62758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f62759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f62760f;

    public interface b {
        void a(int i11);

        void b(int i11);
    }

    public SmoothSeekbar(@NonNull Context context) {
        this(context, null);
        this.f62760f = n00.a.d(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d(int i11) {
        for (int i12 = 0; i12 <= this.f62756b; i12++) {
            float f11 = i11;
            float f12 = i12;
            float f13 = this.f62758d;
            if (f11 >= (f12 * f13) - (f13 / 2.0f) && f11 < (f12 * f13) + (f13 / 2.0f)) {
                return i12 + 1;
            }
        }
        return 1;
    }

    public int getVisibleProgress() {
        return this.f62757c;
    }

    public void setAllGears(int i11) {
        this.f62756b = i11;
        this.f62758d = this.f62755a / (i11 - 1);
    }

    public void setVisibleProgress(int i11) {
        if (i11 < 1 || i11 > this.f62756b) {
            i11 = i11 < 1 ? 1 : this.f62756b;
        }
        this.f62757c = i11;
        setProgress((int) ((i11 - 1) * this.f62758d), true);
    }

    public void setVisibleProgressListener(b bVar) {
        this.f62759e = bVar;
    }

    public SmoothSeekbar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.f62760f = n00.a.d(context);
    }

    public SmoothSeekbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62755a = 18000;
        this.f62760f = false;
        this.f62760f = n00.a.d(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.SmoothSeekbar);
        super.setMax(this.f62755a);
        this.f62756b = typedArrayObtainStyledAttributes.getInteger(0, 3);
        this.f62757c = typedArrayObtainStyledAttributes.getInteger(1, 1);
        this.f62758d = this.f62755a / (this.f62756b - 1);
        setOnSeekBarChangeListener(new a());
        setVisibleProgress(this.f62757c);
        typedArrayObtainStyledAttributes.recycle();
        if (this.f62760f) {
            setRotation(180.0f);
        }
    }

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (SmoothSeekbar.this.f62759e == null || !z11) {
                return;
            }
            SmoothSeekbar.this.f62759e.a(SmoothSeekbar.this.d(i11));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SmoothSeekbar smoothSeekbar = SmoothSeekbar.this;
            smoothSeekbar.setVisibleProgress(smoothSeekbar.d(seekBar.getProgress()));
            if (SmoothSeekbar.this.f62759e != null) {
                SmoothSeekbar.this.f62759e.b(SmoothSeekbar.this.f62757c);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
