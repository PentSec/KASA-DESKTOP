package com.tplink.libtpcontrols;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import com.tplink.libtpcontrols.materialnormalcompat.seekbar.DiscreteSeekBar;

/* JADX INFO: loaded from: classes6.dex */
public class TPSeekBarLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f68535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DiscreteSeekBar f68536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f68537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f68538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f68541g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f68542i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f68543k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Bitmap[] f68544o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Bitmap[] f68545p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private t50.b f68546q;

    class a implements DiscreteSeekBar.d {
        a() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.seekbar.DiscreteSeekBar.d
        public void a(DiscreteSeekBar discreteSeekBar) {
            if (TPSeekBarLayout.this.f68543k) {
                TPSeekBarLayout.this.setBrightness(true);
            }
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.seekbar.DiscreteSeekBar.d
        public void b(DiscreteSeekBar discreteSeekBar, int i11, boolean z11) {
            TPSeekBarLayout.b(TPSeekBarLayout.this);
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.seekbar.DiscreteSeekBar.d
        public void c(DiscreteSeekBar discreteSeekBar) {
            if (TPSeekBarLayout.this.f68543k) {
                TPSeekBarLayout.this.setBrightness(false);
            }
        }
    }

    public interface b {
    }

    public TPSeekBarLayout(Context context) {
        super(context);
        g(context, null);
    }

    static /* synthetic */ b b(TPSeekBarLayout tPSeekBarLayout) {
        tPSeekBarLayout.getClass();
        return null;
    }

    private Bitmap[] e(@DrawableRes int i11) {
        if (i11 == -1) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(getResources(), i11, options);
        options.inSampleSize = 1;
        options.inJustDecodeBounds = false;
        return f(BitmapFactory.decodeResource(getResources(), i11, options));
    }

    private Bitmap[] f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap[] bitmapArr = {bitmap.copy(Bitmap.Config.ARGB_8888, true), bitmap.copy(Bitmap.Config.ARGB_8888, true)};
        new Canvas(bitmapArr[1]).drawColor(this.f68539e, PorterDuff.Mode.SRC_IN);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapArr;
    }

    private void g(Context context, AttributeSet attributeSet) {
        View viewInflate = LayoutInflater.from(context).inflate(j.layout_float_seekbar, this);
        this.f68535a = viewInflate;
        this.f68536b = (DiscreteSeekBar) viewInflate.findViewById(i.discrete);
        this.f68537c = (ImageView) this.f68535a.findViewById(i.img_brightness_left);
        this.f68538d = (ImageView) this.f68535a.findViewById(i.img_brightness_right);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPSeekBarLayout);
        this.f68539e = typedArrayObtainStyledAttributes.getColor(n.TPSeekBarLayout_tp_seekbar_primmary_color, getResources().getColor(f.common_tplink_yellow));
        this.f68540f = typedArrayObtainStyledAttributes.getColor(n.TPSeekBarLayout_tp_seekbar_secondary_color, getResources().getColor(f.seekbar_bg));
        this.f68541g = typedArrayObtainStyledAttributes.getBoolean(n.TPSeekBarLayout_tp_seekbar_icon_colorable, false);
        this.f68542i = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.TPSeekBarLayout_tp_seekbar_left_icon_padding, -1);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(n.TPSeekBarLayout_tp_seekbar_enable, true);
        this.f68543k = z11;
        this.f68536b.setEnabled(z11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.TPSeekBarLayout_tp_seekbar_left, k.brightness_low);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(n.TPSeekBarLayout_tp_seekbar_right, k.brightness);
        this.f68544o = e(resourceId);
        this.f68545p = e(resourceId2);
        typedArrayObtainStyledAttributes.recycle();
        int i11 = this.f68542i;
        if (i11 > 0) {
            this.f68537c.setPadding(i11, i11, i11, i11);
        }
        DiscreteSeekBar discreteSeekBar = this.f68536b;
        int i12 = this.f68539e;
        discreteSeekBar.setThumbColor(i12, i12);
        this.f68536b.setScrubberColor(this.f68539e);
        this.f68536b.setTrackColor(this.f68540f);
        this.f68536b.setOnProgressChangeListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(boolean z11) {
        this.f68546q.a(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(boolean z11) {
        ImageView imageView = this.f68537c;
        Bitmap[] bitmapArr = this.f68544o;
        imageView.setImageBitmap(z11 ? bitmapArr[1] : bitmapArr[0]);
        this.f68538d.setImageBitmap(z11 ? this.f68545p[1] : this.f68545p[0]);
    }

    public int getProgress() {
        return this.f68536b.getProgress();
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.f68543k;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        this.f68543k = z11;
        this.f68536b.setEnabled(z11);
    }

    public void setOnTouchCancelListener(t50.b bVar) {
        this.f68546q = bVar;
        DiscreteSeekBar discreteSeekBar = this.f68536b;
        if (discreteSeekBar != null) {
            discreteSeekBar.setOnTouchCancelListener(new t50.b() { // from class: com.tplink.libtpcontrols.q0
                @Override // t50.b
                public final void a(boolean z11) {
                    this.f69108a.h(z11);
                }
            });
        }
    }

    public void setProgress(int i11) {
        this.f68536b.setProgress(i11);
    }

    public TPSeekBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        g(context, attributeSet);
    }

    public TPSeekBarLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        g(context, attributeSet);
    }

    public void setOnPositionChangeListener(b bVar) {
    }
}
