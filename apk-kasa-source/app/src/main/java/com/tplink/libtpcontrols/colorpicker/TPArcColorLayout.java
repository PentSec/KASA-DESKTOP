package com.tplink.libtpcontrols.colorpicker;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.tplink.libtpcontrols.colorpicker.TPArcColorView;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes6.dex */
public class TPArcColorLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPArcColorView f68636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f68637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f68638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f68639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f68640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f68641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t50.b f68642g;

    public interface a {
    }

    public interface b {
    }

    public TPArcColorLayout(Context context) {
        super(context);
        e(context, null);
    }

    private void e(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            this.f68638c = ContextCompat.getColor(context, R.color.holo_orange_light);
            this.f68639d = ContextCompat.getColor(context, R.color.white);
            this.f68640e = ContextCompat.getColor(context, R.color.holo_blue_light);
            this.f68641f = ContextCompat.getColor(context, R.color.transparent);
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPArcColorLayout);
            this.f68638c = typedArrayObtainStyledAttributes.getColor(n.TPArcColorLayout_tpc_start_color, ContextCompat.getColor(context, R.color.holo_orange_light));
            this.f68639d = typedArrayObtainStyledAttributes.getColor(n.TPArcColorLayout_tpc_middle_color, ContextCompat.getColor(context, R.color.white));
            this.f68640e = typedArrayObtainStyledAttributes.getColor(n.TPArcColorLayout_tpc_end_color, ContextCompat.getColor(context, R.color.holo_blue_light));
            this.f68641f = typedArrayObtainStyledAttributes.getColor(n.TPArcColorLayout_tpc_default_color, ContextCompat.getColor(context, R.color.transparent));
            typedArrayObtainStyledAttributes.recycle();
        }
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(j.layout_automation_common_arc_color_picker, this);
        this.f68637b = (ImageView) findViewById(i.img_center);
        TPArcColorView tPArcColorView = (TPArcColorView) findViewById(i.arc_view);
        this.f68636a = tPArcColorView;
        tPArcColorView.setStartColor(this.f68638c);
        this.f68636a.setMiddleColor(this.f68639d);
        this.f68636a.setEndColor(this.f68640e);
        this.f68636a.setDefaultColor(this.f68641f);
        this.f68637b.setColorFilter(this.f68639d, PorterDuff.Mode.SRC_ATOP);
        this.f68636a.setOnColorChangedListener(new TPArcColorView.a() { // from class: p50.b
            @Override // com.tplink.libtpcontrols.colorpicker.TPArcColorView.a
            public final void a(int i11, boolean z11) {
                this.f86311a.f(i11, z11);
            }
        });
        this.f68636a.setOnProgressListener(new TPArcColorView.b() { // from class: p50.c
            @Override // com.tplink.libtpcontrols.colorpicker.TPArcColorView.b
            public final void a(float f11, boolean z11) {
                this.f86312a.g(f11, z11);
            }
        });
        this.f68636a.setOnTouchListener(new View.OnTouchListener() { // from class: p50.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f86313a.h(view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(int i11, boolean z11) {
        this.f68637b.setColorFilter(i11, PorterDuff.Mode.SRC_ATOP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean h(View view, MotionEvent motionEvent) {
        t50.b bVar;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            t50.b bVar2 = this.f68642g;
            if (bVar2 != null) {
                bVar2.a(true);
            }
        } else if ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && (bVar = this.f68642g) != null) {
            bVar.a(false);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(float f11) {
        this.f68636a.setProgress(f11);
    }

    public float getProgress() {
        TPArcColorView tPArcColorView = this.f68636a;
        if (tPArcColorView != null) {
            return tPArcColorView.getProgress();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            requestDisallowInterceptTouchEvent(false);
        } else {
            requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTouchCancelListener(t50.b bVar) {
        this.f68642g = bVar;
    }

    public void setProgress(final float f11) {
        TPArcColorView tPArcColorView = this.f68636a;
        if (tPArcColorView != null) {
            tPArcColorView.postDelayed(new Runnable() { // from class: p50.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f86309a.i(f11);
                }
            }, 300L);
        }
    }

    public TPArcColorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context, attributeSet);
    }

    public TPArcColorLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        e(context, attributeSet);
    }

    public void setOnColorChangedListener(a aVar) {
    }

    public void setOnProgressListener(b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(float f11, boolean z11) {
    }
}
