package d7;

import a7.i;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.viewpager.widget.ViewPager;
import java.util.LinkedList;
import x6.b;
import x6.e;

/* JADX INFO: compiled from: RefreshContentWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements b, a7.a, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected View f74485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected View f74486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected View f74487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected View f74488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected View f74489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f74490f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f74491g = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f74492i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected b7.a f74493k = new b7.a();

    public a(@NonNull View view) {
        this.f74487c = view;
        this.f74486b = view;
        this.f74485a = view;
    }

    @Override // x6.b
    public void M(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f74485a.getLeft(), -this.f74485a.getTop());
        View view = this.f74487c;
        View view2 = this.f74485a;
        if (view != view2) {
            this.f74487c = k(view2, pointF, view);
        }
        if (this.f74487c == this.f74485a) {
            this.f74493k.f1071a = null;
        } else {
            this.f74493k.f1071a = pointF;
        }
    }

    @Override // x6.b
    public void a(boolean z11) {
        this.f74493k.f1073c = z11;
    }

    @Override // x6.b
    public ValueAnimator.AnimatorUpdateListener b(int i11) {
        View view = this.f74487c;
        if (view == null || i11 == 0) {
            return null;
        }
        if ((i11 >= 0 || !view.canScrollVertically(1)) && (i11 <= 0 || !this.f74487c.canScrollVertically(-1))) {
            return null;
        }
        this.f74490f = i11;
        return this;
    }

    @Override // x6.b
    public void c(int i11, int i12, int i13) {
        boolean z11;
        View viewFindViewById;
        View viewFindViewById2;
        boolean z12 = true;
        if (i12 == -1 || (viewFindViewById2 = this.f74486b.findViewById(i12)) == null) {
            z11 = false;
        } else if (i11 > 0) {
            viewFindViewById2.setTranslationY(i11);
            z11 = true;
        } else {
            if (viewFindViewById2.getTranslationY() > 0.0f) {
                viewFindViewById2.setTranslationY(0.0f);
            }
            z11 = false;
        }
        if (i13 == -1 || (viewFindViewById = this.f74486b.findViewById(i13)) == null) {
            z12 = z11;
        } else if (i11 < 0) {
            viewFindViewById.setTranslationY(i11);
        } else {
            if (viewFindViewById.getTranslationY() < 0.0f) {
                viewFindViewById.setTranslationY(0.0f);
            }
            z12 = z11;
        }
        if (z12) {
            this.f74486b.setTranslationY(0.0f);
        } else {
            this.f74486b.setTranslationY(i11);
        }
        View view = this.f74488d;
        if (view != null) {
            view.setTranslationY(Math.max(0, i11));
        }
        View view2 = this.f74489e;
        if (view2 != null) {
            view2.setTranslationY(Math.min(0, i11));
        }
    }

    @Override // x6.b
    public boolean d() {
        return this.f74492i && this.f74493k.a(this.f74485a);
    }

    @Override // x6.b
    public void e(i iVar) {
        if (iVar instanceof b7.a) {
            this.f74493k = (b7.a) iVar;
        } else {
            this.f74493k.f1072b = iVar;
        }
    }

    @Override // x6.b
    @NonNull
    public View f() {
        return this.f74487c;
    }

    @Override // x6.b
    public boolean g() {
        return this.f74491g && this.f74493k.b(this.f74485a);
    }

    @Override // x6.b
    @NonNull
    public View getView() {
        return this.f74485a;
    }

    @Override // a7.a
    public void h(boolean z11, boolean z12) {
        this.f74491g = z11;
        this.f74492i = z12;
    }

    @Override // x6.b
    public void i(e eVar, View view, View view2) {
        j(this.f74485a, eVar);
        if (view == null && view2 == null) {
            return;
        }
        this.f74488d = view;
        this.f74489e = view2;
        FrameLayout frameLayout = new FrameLayout(this.f74485a.getContext());
        int iIndexOfChild = eVar.b().getLayout().indexOfChild(this.f74485a);
        eVar.b().getLayout().removeView(this.f74485a);
        frameLayout.addView(this.f74485a, 0, new ViewGroup.LayoutParams(-1, -1));
        eVar.b().getLayout().addView(frameLayout, iIndexOfChild, this.f74485a.getLayoutParams());
        this.f74485a = frameLayout;
        if (view != null) {
            view.setTag(z6.a.srl_tag, "fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int iIndexOfChild2 = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            layoutParams.height = c7.b.h(view);
            viewGroup.addView(new Space(this.f74485a.getContext()), iIndexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 != null) {
            view2.setTag(z6.a.srl_tag, "fixed-bottom");
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
            int iIndexOfChild3 = viewGroup2.indexOfChild(view2);
            viewGroup2.removeView(view2);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
            layoutParams2.height = c7.b.h(view2);
            viewGroup2.addView(new Space(this.f74485a.getContext()), iIndexOfChild3, layoutParams2);
            layoutParams3.gravity = 80;
            frameLayout.addView(view2, 1, layoutParams3);
        }
    }

    protected void j(View view, e eVar) {
        boolean zIsInEditMode = this.f74485a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = l(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!zIsInEditMode) {
                c7.a.a(view, eVar, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f74487c = view2;
        }
    }

    protected View k(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (c7.b.g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && c7.b.e(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View viewK = k(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return viewK;
                }
            }
        }
        return view2;
    }

    protected View l(View view, boolean z11) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z11 || view3 != view) && c7.b.e(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                        linkedList.add(viewGroup.getChildAt(i11));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (iIntValue - this.f74490f) * this.f74487c.getScaleY();
            View view = this.f74487c;
            if (view instanceof AbsListView) {
                c7.b.j((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f74490f = iIntValue;
    }
}
