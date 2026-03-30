package com.tplink.libtpcontrols.expandable;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes6.dex */
public class ExpandableLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f68690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f68691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f68692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FrameLayout f68693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FrameLayout f68694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Animation f68695f;

    class a extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f68696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f68697b;

        a(View view, int i11) {
            this.f68696a = view;
            this.f68697b = i11;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f11, Transformation transformation) {
            if (f11 == 1.0f) {
                ExpandableLayout.this.f68691b = Boolean.TRUE;
            }
            this.f68696a.getLayoutParams().height = f11 == 1.0f ? -2 : (int) (this.f68697b * f11);
            this.f68696a.requestLayout();
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    class b extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f68699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f68700b;

        b(View view, int i11) {
            this.f68699a = view;
            this.f68700b = i11;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f11, Transformation transformation) {
            if (f11 == 1.0f) {
                this.f68699a.setVisibility(8);
                ExpandableLayout.this.f68691b = Boolean.FALSE;
            } else {
                ViewGroup.LayoutParams layoutParams = this.f68699a.getLayoutParams();
                int i11 = this.f68700b;
                layoutParams.height = i11 - ((int) (i11 * f11));
                this.f68699a.requestLayout();
            }
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    public ExpandableLayout(Context context) {
        super(context);
        Boolean bool = Boolean.FALSE;
        this.f68690a = bool;
        this.f68691b = bool;
    }

    private void d(View view) {
        b bVar = new b(view, view.getMeasuredHeight());
        this.f68695f = bVar;
        bVar.setDuration(this.f68692c.intValue());
        view.startAnimation(this.f68695f);
    }

    private void e(View view) {
        view.measure(-1, -2);
        int measuredHeight = view.getMeasuredHeight();
        view.getLayoutParams().height = 0;
        view.setVisibility(0);
        a aVar = new a(view, measuredHeight);
        this.f68695f = aVar;
        aVar.setDuration(this.f68692c.intValue());
        view.startAnimation(this.f68695f);
    }

    private void f(Context context, AttributeSet attributeSet) {
        View viewInflate = View.inflate(context, j.view_expandable, this);
        this.f68694e = (FrameLayout) viewInflate.findViewById(i.view_expandable_headerlayout);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.ExpandableLayout);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.ExpandableLayout_el_headerLayout, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(n.ExpandableLayout_el_contentLayout, -1);
        this.f68693d = (FrameLayout) viewInflate.findViewById(i.view_expandable_contentLayout);
        if (resourceId == -1 || resourceId2 == -1) {
            throw new IllegalArgumentException("HeaderLayout and ContentLayout cannot be null!");
        }
        if (isInEditMode()) {
            return;
        }
        this.f68692c = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(n.ExpandableLayout_el_duration, getContext().getResources().getInteger(R.integer.config_shortAnimTime)));
        View viewInflate2 = View.inflate(context, resourceId, null);
        viewInflate2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.f68694e.addView(viewInflate2);
        View viewInflate3 = View.inflate(context, resourceId2, null);
        viewInflate3.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f68693d.addView(viewInflate3);
        this.f68693d.setVisibility(8);
        this.f68694e.setOnClickListener(new View.OnClickListener() { // from class: q50.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f87010a.g(view);
            }
        });
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        if (this.f68690a.booleanValue()) {
            return;
        }
        if (this.f68693d.getVisibility() == 0) {
            d(this.f68693d);
        } else {
            e(this.f68693d);
        }
        this.f68690a = Boolean.TRUE;
        new Handler().postDelayed(new Runnable() { // from class: q50.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f87011a.h();
            }
        }, this.f68692c.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        this.f68690a = Boolean.FALSE;
    }

    public FrameLayout getContentLayout() {
        return this.f68693d;
    }

    public FrameLayout getHeaderLayout() {
        return this.f68694e;
    }

    @Override // android.view.ViewGroup
    public void setLayoutAnimationListener(Animation.AnimationListener animationListener) {
        this.f68695f.setAnimationListener(animationListener);
    }

    public ExpandableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Boolean bool = Boolean.FALSE;
        this.f68690a = bool;
        this.f68691b = bool;
        f(context, attributeSet);
    }

    public ExpandableLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Boolean bool = Boolean.FALSE;
        this.f68690a = bool;
        this.f68691b = bool;
        f(context, attributeSet);
    }
}
