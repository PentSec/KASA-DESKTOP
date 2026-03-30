package com.tplink.libtpcontrols.expandable;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes6.dex */
public class ExpandableLayoutItem extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f68702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f68703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f68704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FrameLayout f68705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FrameLayout f68706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f68707f;

    class a extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f68708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f68709b;

        a(View view, int i11) {
            this.f68708a = view;
            this.f68709b = i11;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f11, Transformation transformation) {
            this.f68708a.getLayoutParams().height = f11 == 1.0f ? -2 : (int) (this.f68709b * f11);
            this.f68708a.requestLayout();
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    class b extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f68711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f68712b;

        b(View view, int i11) {
            this.f68711a = view;
            this.f68712b = i11;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f11, Transformation transformation) {
            if (f11 == 1.0f) {
                this.f68711a.setVisibility(8);
                ExpandableLayoutItem.this.f68703b = Boolean.FALSE;
            } else {
                ViewGroup.LayoutParams layoutParams = this.f68711a.getLayoutParams();
                int i11 = this.f68712b;
                layoutParams.height = i11 - ((int) (i11 * f11));
                this.f68711a.requestLayout();
            }
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ExpandableLayoutItem.this.f68702a = Boolean.FALSE;
        }
    }

    public ExpandableLayoutItem(Context context) {
        super(context);
        Boolean bool = Boolean.FALSE;
        this.f68702a = bool;
        this.f68703b = bool;
        this.f68707f = Boolean.TRUE;
    }

    private void d(View view) {
        this.f68703b = Boolean.FALSE;
        b bVar = new b(view, view.getMeasuredHeight());
        bVar.setInterpolator(new AccelerateDecelerateInterpolator());
        bVar.setDuration(this.f68704c.intValue());
        view.startAnimation(bVar);
    }

    private void e(View view) {
        this.f68703b = Boolean.TRUE;
        view.measure(-1, -2);
        int measuredHeight = view.getMeasuredHeight();
        view.getLayoutParams().height = 0;
        view.setVisibility(0);
        a aVar = new a(view, measuredHeight);
        aVar.setInterpolator(new AccelerateDecelerateInterpolator());
        aVar.setDuration(this.f68704c.intValue());
        view.startAnimation(aVar);
    }

    private void h(Context context, AttributeSet attributeSet) {
        View viewInflate = View.inflate(context, j.view_expandable, this);
        this.f68706e = (FrameLayout) viewInflate.findViewById(i.view_expandable_headerlayout);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.ExpandableLayout);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.ExpandableLayout_el_headerLayout, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(n.ExpandableLayout_el_contentLayout, -1);
        this.f68705d = (FrameLayout) viewInflate.findViewById(i.view_expandable_contentLayout);
        if (resourceId == -1 || resourceId2 == -1) {
            throw new IllegalArgumentException("HeaderLayout and ContentLayout cannot be null!");
        }
        if (isInEditMode()) {
            return;
        }
        this.f68704c = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(n.ExpandableLayout_el_duration, 300));
        View viewInflate2 = View.inflate(context, resourceId, null);
        viewInflate2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.f68706e.addView(viewInflate2);
        setTag(ExpandableLayoutItem.class.getName());
        View viewInflate3 = View.inflate(context, resourceId2, null);
        viewInflate3.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.f68705d.addView(viewInflate3);
        this.f68705d.setVisibility(8);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        this.f68702a = Boolean.FALSE;
    }

    public void f() {
        if (!this.f68702a.booleanValue()) {
            d(this.f68705d);
            this.f68702a = Boolean.TRUE;
            new Handler().postDelayed(new c(), this.f68704c.intValue());
        }
        this.f68707f = Boolean.FALSE;
    }

    public void g() {
        this.f68705d.getLayoutParams().height = 0;
        this.f68705d.invalidate();
        this.f68705d.setVisibility(8);
        this.f68703b = Boolean.FALSE;
    }

    public Boolean getCloseByUser() {
        return this.f68707f;
    }

    public FrameLayout getContentLayout() {
        return this.f68705d;
    }

    public FrameLayout getHeaderLayout() {
        return this.f68706e;
    }

    public Boolean i() {
        return this.f68703b;
    }

    public void k() {
        if (this.f68702a.booleanValue()) {
            return;
        }
        e(this.f68705d);
        this.f68702a = Boolean.TRUE;
        new Handler().postDelayed(new Runnable() { // from class: q50.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f87012a.j();
            }
        }, this.f68704c.intValue());
    }

    public void l() {
        if (i().booleanValue()) {
            return;
        }
        this.f68705d.setVisibility(0);
        this.f68703b = Boolean.TRUE;
        this.f68705d.getLayoutParams().height = -2;
        this.f68705d.invalidate();
    }

    public ExpandableLayoutItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Boolean bool = Boolean.FALSE;
        this.f68702a = bool;
        this.f68703b = bool;
        this.f68707f = Boolean.TRUE;
        h(context, attributeSet);
    }

    public ExpandableLayoutItem(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Boolean bool = Boolean.FALSE;
        this.f68702a = bool;
        this.f68703b = bool;
        this.f68707f = Boolean.TRUE;
        h(context, attributeSet);
    }
}
