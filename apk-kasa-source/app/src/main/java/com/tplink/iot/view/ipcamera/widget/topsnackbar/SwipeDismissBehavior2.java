package com.tplink.iot.view.ipcamera.widget.topsnackbar;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.widget.ViewDragHelper;

/* JADX INFO: loaded from: classes5.dex */
public class SwipeDismissBehavior2<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ViewDragHelper f55176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f55177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55178c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f55180e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f55179d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f55181f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f55182g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f55183h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f55184i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ViewDragHelper.Callback f55185j = new a();

    class a extends ViewDragHelper.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f55186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f55187b = -1;

        a() {
        }

        private boolean shouldDismiss(@NonNull View view, float f11) {
            if (f11 == 0.0f) {
                return Math.abs(view.getLeft() - this.f55186a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior2.this.f55182g);
            }
            boolean z11 = ViewCompat.getLayoutDirection(view) == 1;
            int i11 = SwipeDismissBehavior2.this.f55181f;
            if (i11 == 2) {
                return true;
            }
            if (i11 == 0) {
                if (z11) {
                    if (f11 >= 0.0f) {
                        return false;
                    }
                } else if (f11 <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i11 != 1) {
                return false;
            }
            if (z11) {
                if (f11 <= 0.0f) {
                    return false;
                }
            } else if (f11 >= 0.0f) {
                return false;
            }
            return true;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(@NonNull View view, int i11, int i12) {
            int width;
            int width2;
            int width3;
            boolean z11 = ViewCompat.getLayoutDirection(view) == 1;
            int i13 = SwipeDismissBehavior2.this.f55181f;
            if (i13 == 0) {
                if (z11) {
                    width = this.f55186a - view.getWidth();
                    width2 = this.f55186a;
                } else {
                    width = this.f55186a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i13 != 1) {
                width = this.f55186a - view.getWidth();
                width2 = view.getWidth() + this.f55186a;
            } else if (z11) {
                width = this.f55186a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f55186a - view.getWidth();
                width2 = this.f55186a;
            }
            return SwipeDismissBehavior2.clamp(width, i11, width2);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(@NonNull View view, int i11, int i12) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(@NonNull View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewCaptured(@NonNull View view, int i11) {
            this.f55187b = i11;
            this.f55186a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i11) {
            c cVar = SwipeDismissBehavior2.this.f55177b;
            if (cVar != null) {
                cVar.onDragStateChanged(i11);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(@NonNull View view, int i11, int i12, int i13, int i14) {
            float width = this.f55186a + (view.getWidth() * SwipeDismissBehavior2.this.f55183h);
            float width2 = this.f55186a + (view.getWidth() * SwipeDismissBehavior2.this.f55184i);
            float f11 = i11;
            if (f11 <= width) {
                view.setAlpha(1.0f);
            } else if (f11 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior2.clamp(0.0f, 1.0f - SwipeDismissBehavior2.fraction(width, width2, f11), 1.0f));
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(@NonNull View view, float f11, float f12) {
            int i11;
            boolean z11;
            c cVar;
            this.f55187b = -1;
            int width = view.getWidth();
            if (shouldDismiss(view, f11)) {
                i11 = f11 < 0.0f ? this.f55186a - width : this.f55186a + width;
                z11 = true;
            } else {
                i11 = this.f55186a;
                z11 = false;
            }
            if (SwipeDismissBehavior2.this.f55176a.settleCapturedViewAt(i11, view.getTop())) {
                ViewCompat.postOnAnimation(view, new d(view, z11));
            } else {
                if (!z11 || (cVar = SwipeDismissBehavior2.this.f55177b) == null) {
                    return;
                }
                cVar.onDismiss(view);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i11) {
            int i12 = this.f55187b;
            return (i12 == -1 || i12 == i11) && SwipeDismissBehavior2.this.canSwipeDismissView(view);
        }
    }

    class b implements AccessibilityViewCommand {
        b() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public boolean perform(@NonNull View view, @Nullable AccessibilityViewCommand.CommandArguments commandArguments) {
            boolean z11 = false;
            if (!SwipeDismissBehavior2.this.canSwipeDismissView(view)) {
                return false;
            }
            boolean z12 = ViewCompat.getLayoutDirection(view) == 1;
            int i11 = SwipeDismissBehavior2.this.f55181f;
            if ((i11 == 0 && z12) || (i11 == 1 && !z12)) {
                z11 = true;
            }
            int width = view.getWidth();
            if (z11) {
                width = -width;
            }
            ViewCompat.offsetLeftAndRight(view, width);
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior2.this.f55177b;
            if (cVar != null) {
                cVar.onDismiss(view);
            }
            return true;
        }
    }

    public interface c {
        void onDismiss(View view);

        void onDragStateChanged(int i11);
    }

    private class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f55190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f55191b;

        d(View view, boolean z11) {
            this.f55190a = view;
            this.f55191b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            ViewDragHelper viewDragHelper = SwipeDismissBehavior2.this.f55176a;
            if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
                ViewCompat.postOnAnimation(this.f55190a, this);
            } else {
                if (!this.f55191b || (cVar = SwipeDismissBehavior2.this.f55177b) == null) {
                    return;
                }
                cVar.onDismiss(this.f55190a);
            }
        }
    }

    static float clamp(float f11, float f12, float f13) {
        return Math.min(Math.max(f11, f12), f13);
    }

    private void ensureViewDragHelper(ViewGroup viewGroup) {
        if (this.f55176a == null) {
            this.f55176a = this.f55180e ? ViewDragHelper.create(viewGroup, this.f55179d, this.f55185j) : ViewDragHelper.create(viewGroup, this.f55185j);
        }
    }

    static float fraction(float f11, float f12, float f13) {
        return (f13 - f11) / (f12 - f11);
    }

    private void updateAccessibilityActions(View view) {
        ViewCompat.removeAccessibilityAction(view, 1048576);
        if (canSwipeDismissView(view)) {
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS, null, new b());
        }
    }

    public void a(@Nullable c cVar) {
        this.f55177b = cVar;
    }

    public boolean canSwipeDismissView(@NonNull View view) {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull MotionEvent motionEvent) {
        boolean zIsPointInChildBounds = this.f55178c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zIsPointInChildBounds = coordinatorLayout.isPointInChildBounds(v11, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f55178c = zIsPointInChildBounds;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f55178c = false;
        }
        if (!zIsPointInChildBounds) {
            return false;
        }
        ensureViewDragHelper(coordinatorLayout);
        return this.f55176a.shouldInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11) {
        boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, v11, i11);
        if (ViewCompat.getImportantForAccessibility(v11) == 0) {
            ViewCompat.setImportantForAccessibility(v11, 1);
            updateAccessibilityActions(v11);
        }
        return zOnLayoutChild;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v11, MotionEvent motionEvent) {
        ViewDragHelper viewDragHelper = this.f55176a;
        if (viewDragHelper == null) {
            return false;
        }
        viewDragHelper.processTouchEvent(motionEvent);
        return true;
    }

    public void setEndAlphaSwipeDistance(float f11) {
        this.f55184i = clamp(0.0f, f11, 1.0f);
    }

    public void setStartAlphaSwipeDistance(float f11) {
        this.f55183h = clamp(0.0f, f11, 1.0f);
    }

    public void setSwipeDirection(int i11) {
        this.f55181f = i11;
    }

    static int clamp(int i11, int i12, int i13) {
        return Math.min(Math.max(i11, i12), i13);
    }
}
