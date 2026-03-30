package com.tplink.iot.robot.setting.base;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SwipeRecyclerView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 92\u00020\u0001:\u0001\u0012B'\b\u0007\u0012\u0006\u00103\u001a\u000202\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u00106\u001a\u00020\u0007¢\u0006\u0004\b7\u00108J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bJ\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u0006\u0010\u0012\u001a\u00020\u0004R\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010$\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0016\u0010'\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u0013R\u0016\u0010/\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u0013R\u0016\u00101\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010&¨\u0006:"}, d2 = {"Lcom/tplink/iot/robot/setting/base/SwipeRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "b", "d", "", "x", "y", "c", "", PreviewAudio.AUDIO_ENABLE, "setFirstItemCanSwipe", "e", "onInterceptTouchEvent", "onTouchEvent", "computeScroll", "a", "I", "touchSlop", "Landroid/view/VelocityTracker;", "Landroid/view/VelocityTracker;", "velocityTracker", "Landroid/widget/Scroller;", "Landroid/widget/Scroller;", "scroller", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "touchFrame", "", "F", "lastX", "f", "firstX", "g", "firstY", "i", "Z", "isSlide", "Landroid/view/ViewGroup;", "k", "Landroid/view/ViewGroup;", "flingView", "o", "position", "p", "menuViewWidth", "q", "firstItemCanSwipe", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "s", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwipeRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int touchSlop;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private VelocityTracker velocityTracker;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Scroller scroller;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Rect touchFrame;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float lastX;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float firstX;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float firstY;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isSlide;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ViewGroup flingView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int position;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int menuViewWidth;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean firstItemCanSwipe;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f47977r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeRecyclerView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void b(MotionEvent motionEvent) {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.velocityTracker;
        j.e(velocityTracker);
        velocityTracker.addMovement(motionEvent);
    }

    private final int c(int x11, int y11) {
        if (getLayoutManager() == null) {
            return -1;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        j.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        Rect rect = this.touchFrame;
        if (rect == null) {
            rect = new Rect();
            this.touchFrame = rect;
        }
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() == 0) {
                childAt.getHitRect(rect);
                j.e(rect);
                if (rect.contains(x11, y11)) {
                    return iFindFirstVisibleItemPosition + childCount;
                }
            }
        }
        return -1;
    }

    private final void d() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        VelocityTracker velocityTracker2 = this.velocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
        }
        this.velocityTracker = null;
    }

    public final void a() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.flingView;
        if (viewGroup2 != null) {
            if ((viewGroup2 != null && viewGroup2.getScrollX() == 0) || (viewGroup = this.flingView) == null) {
                return;
            }
            viewGroup.scrollTo(0, 0);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.scroller.computeScrollOffset()) {
            ViewGroup viewGroup = this.flingView;
            if (viewGroup != null) {
                viewGroup.scrollTo(this.scroller.getCurrX(), this.scroller.getCurrY());
            }
            invalidate();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e11) {
        if (e11 == null) {
            return super.onInterceptTouchEvent(e11);
        }
        float x11 = e11.getX();
        float y11 = e11.getY();
        b(e11);
        int action = e11.getAction();
        if (action == 0) {
            if (!this.scroller.isFinished()) {
                this.scroller.abortAnimation();
            }
            this.firstX = x11;
            this.lastX = x11;
            this.firstY = y11;
            int iC = c((int) x11, (int) y11);
            this.position = iC;
            if (iC == 0 && !this.firstItemCanSwipe) {
                return super.onInterceptTouchEvent(e11);
            }
            int width = -1;
            if (iC != -1) {
                ViewGroup viewGroup = this.flingView;
                RecyclerView.LayoutManager layoutManager = getLayoutManager();
                j.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                ViewGroup viewGroup2 = (ViewGroup) getChildAt(iC - ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
                this.flingView = viewGroup2;
                if (viewGroup != null && !j.c(viewGroup2, viewGroup) && viewGroup.getScrollX() != 0) {
                    viewGroup.scrollTo(0, 0);
                }
                ViewGroup viewGroup3 = this.flingView;
                j.e(viewGroup3);
                if (viewGroup3.getChildCount() == 2) {
                    ViewGroup viewGroup4 = this.flingView;
                    j.e(viewGroup4);
                    width = viewGroup4.getChildAt(1).getWidth();
                }
                this.menuViewWidth = width;
            }
        } else if (action == 1) {
            d();
        } else if (action == 2) {
            VelocityTracker velocityTracker = this.velocityTracker;
            j.e(velocityTracker);
            velocityTracker.computeCurrentVelocity(1000);
            VelocityTracker velocityTracker2 = this.velocityTracker;
            j.e(velocityTracker2);
            float xVelocity = velocityTracker2.getXVelocity();
            VelocityTracker velocityTracker3 = this.velocityTracker;
            j.e(velocityTracker3);
            float yVelocity = velocityTracker3.getYVelocity();
            if ((Math.abs(xVelocity) > 600.0f && Math.abs(xVelocity) > Math.abs(yVelocity)) || (Math.abs(x11 - this.firstX) >= this.touchSlop && Math.abs(x11 - this.firstX) > Math.abs(y11 - this.firstY))) {
                this.isSlide = true;
                return true;
            }
        }
        return super.onInterceptTouchEvent(e11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent e11) {
        ViewGroup viewGroup;
        if (e11 == null) {
            return super.onTouchEvent(e11);
        }
        if (!this.isSlide || this.position == -1) {
            a();
            d();
            return super.onTouchEvent(e11);
        }
        float x11 = e11.getX();
        b(e11);
        int action = e11.getAction();
        if (action == 1) {
            if (this.menuViewWidth != -1 && (viewGroup = this.flingView) != null && this.velocityTracker != null) {
                j.e(viewGroup);
                int scrollX = viewGroup.getScrollX();
                VelocityTracker velocityTracker = this.velocityTracker;
                j.e(velocityTracker);
                velocityTracker.computeCurrentVelocity(1000);
                VelocityTracker velocityTracker2 = this.velocityTracker;
                j.e(velocityTracker2);
                if (velocityTracker2.getXVelocity() < -600.0f) {
                    Scroller scroller = this.scroller;
                    int i11 = this.menuViewWidth;
                    scroller.startScroll(scrollX, 0, i11 - scrollX, 0, Math.abs(i11 - scrollX));
                } else {
                    VelocityTracker velocityTracker3 = this.velocityTracker;
                    j.e(velocityTracker3);
                    if (velocityTracker3.getXVelocity() >= 600.0f) {
                        this.scroller.startScroll(scrollX, 0, -scrollX, 0, Math.abs(scrollX));
                    } else {
                        int i12 = this.menuViewWidth;
                        if (scrollX >= i12 / 2) {
                            this.scroller.startScroll(scrollX, 0, i12 - scrollX, 0, Math.abs(i12 - scrollX));
                        } else {
                            this.scroller.startScroll(scrollX, 0, -scrollX, 0, Math.abs(scrollX));
                        }
                    }
                }
                invalidate();
            }
            this.menuViewWidth = -1;
            this.isSlide = false;
            this.position = -1;
            d();
        } else if (action == 2 && this.menuViewWidth != -1) {
            float f11 = this.lastX - x11;
            ViewGroup viewGroup2 = this.flingView;
            if (viewGroup2 != null && viewGroup2.getScrollX() + f11 <= this.menuViewWidth && viewGroup2.getScrollX() + f11 > 0.0f) {
                viewGroup2.scrollBy((int) f11, 0);
            }
            this.lastX = x11;
        }
        return true;
    }

    public final void setFirstItemCanSwipe(boolean z11) {
        this.firstItemCanSwipe = z11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeRecyclerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f47977r = new LinkedHashMap();
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.scroller = new Scroller(context);
        this.firstItemCanSwipe = true;
    }

    public /* synthetic */ SwipeRecyclerView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
