package com.tplink.libtpcontrols.tpcountview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.n;
import com.tplink.libtpcontrols.tpcountview.TPCircleProgressImageView;
import io.reactivex.disposables.b;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class TPDownCountProgressImageView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f69266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f69267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f69268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f69269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimeUnit f69270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f69271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f69272g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TPCircleProgressImageView f69273i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f69274k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f69275o;

    public interface a {
    }

    public TPDownCountProgressImageView(@NonNull Context context) {
        super(context);
        this.f69266a = 120;
        this.f69267b = 120;
        this.f69268c = false;
        this.f69269d = 1000L;
        this.f69270e = TimeUnit.MILLISECONDS;
        this.f69271f = false;
    }

    private void b(Context context, AttributeSet attributeSet) {
        LayoutInflater.from(context).inflate(j.layout_down_count_progress, (ViewGroup) this, true);
        this.f69275o = this;
        TPCircleProgressImageView tPCircleProgressImageView = (TPCircleProgressImageView) findViewById(i.image_view);
        this.f69273i = tPCircleProgressImageView;
        tPCircleProgressImageView.setOnAnimCompleteListener(new TPCircleProgressImageView.d() { // from class: f60.a
            @Override // com.tplink.libtpcontrols.tpcountview.TPCircleProgressImageView.d
            public final void a(boolean z11) {
                this.f75697a.c(z11);
            }
        });
        this.f69274k = (TextView) findViewById(i.text);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPDownCountProgressImageView);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(n.TPDownCountProgressImageView_cpi_center_size, -1);
        if (dimensionPixelOffset != -1) {
            this.f69273i.setIconCenterSize(dimensionPixelOffset);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.TPDownCountProgressImageView_cpi_center_image, -1);
        if (resourceId != -1) {
            this.f69273i.setCenterImageResource(resourceId);
        }
        int color = typedArrayObtainStyledAttributes.getColor(n.TPDownCountProgressImageView_bur_center_color, -1);
        if (color != -1) {
            this.f69273i.setBurCenterColor(color);
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(n.TPDownCountProgressImageView_hook_color, -1);
        if (color2 != -1) {
            this.f69273i.setHookColor(color2);
        }
        int color3 = typedArrayObtainStyledAttributes.getColor(n.TPDownCountProgressImageView_arc_color, -1);
        if (color3 != -1) {
            this.f69273i.setArcColor(color3);
        }
        int color4 = typedArrayObtainStyledAttributes.getColor(n.TPDownCountProgressImageView_circle_color, -1);
        if (color4 != -1) {
            this.f69273i.setCircleColor(color4);
        }
        float dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(n.TPDownCountProgressImageView_hook_width, -1);
        if (dimensionPixelOffset2 != -1.0f) {
            this.f69273i.setHookWidth(dimensionPixelOffset2);
        }
        float dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(n.TPDownCountProgressImageView_arc_width, -1);
        if (dimensionPixelOffset3 != -1.0f) {
            this.f69273i.setArcWidth(dimensionPixelOffset3);
        }
        float dimensionPixelOffset4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(n.TPDownCountProgressImageView_circle_padding, -1);
        if (dimensionPixelOffset4 != -1.0f) {
            this.f69273i.setCirclePadding(dimensionPixelOffset4);
        }
        float dimensionPixelOffset5 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(n.TPDownCountProgressImageView_hook_padding, -1);
        if (dimensionPixelOffset4 != -1.0f) {
            this.f69273i.setHookPadding(dimensionPixelOffset5);
        }
        int i11 = n.TPDownCountProgressImageView_inner_arc;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.f69273i.setInnerArc(typedArrayObtainStyledAttributes.getBoolean(i11, false));
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(n.TPDownCountProgressImageView_android_textAppearance, -1);
        if (resourceId2 != -1) {
            this.f69274k.setTextAppearance(context, resourceId2);
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(n.TPDownCountProgressImageView_cpi_max_down_count, 120);
        this.f69266a = i12;
        this.f69267b = i12;
        typedArrayObtainStyledAttributes.recycle();
    }

    private void d() {
        b bVar = this.f69272g;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f69272g.dispose();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b bVar = this.f69272g;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f69272g.dispose();
    }

    public void setEnable(boolean z11) {
        this.f69268c = z11;
        setClickable(z11);
        TPCircleProgressImageView tPCircleProgressImageView = this.f69273i;
        if (tPCircleProgressImageView != null) {
            tPCircleProgressImageView.setDisableView(!z11);
        }
        if (z11) {
            return;
        }
        TPCircleProgressImageView tPCircleProgressImageView2 = this.f69273i;
        if (tPCircleProgressImageView2 != null) {
            tPCircleProgressImageView2.o();
        }
        d();
        this.f69274k.setText("");
        this.f69267b = this.f69266a;
    }

    public void setMaxProgressNumber(int i11) {
        this.f69266a = i11;
    }

    public void setNormalProgressNumber(int i11) {
        this.f69267b = i11;
    }

    public TPDownCountProgressImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69266a = 120;
        this.f69267b = 120;
        this.f69268c = false;
        this.f69269d = 1000L;
        this.f69270e = TimeUnit.MILLISECONDS;
        this.f69271f = false;
        b(context, attributeSet);
    }

    public TPDownCountProgressImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69266a = 120;
        this.f69267b = 120;
        this.f69268c = false;
        this.f69269d = 1000L;
        this.f69270e = TimeUnit.MILLISECONDS;
        this.f69271f = false;
        b(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z11) {
    }

    public void setOnProgressCompleteListener(a aVar) {
    }
}
