package com.handmark.pulltorefresh.library;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tplink.libtpcontrols.i;

/* JADX INFO: loaded from: classes2.dex */
public class PullToRefreshScrollView extends PullToRefreshBase<ScrollView> {

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (PullToRefreshScrollView.this.getHeaderLayout().getHeight() <= 0) {
                return true;
            }
            PullToRefreshScrollView.J(PullToRefreshScrollView.this);
            PullToRefreshScrollView.this.getHeaderLayout().getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    @TargetApi(9)
    final class b extends ScrollView {
        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        private int a() {
            if (getChildCount() > 0) {
                return Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
            }
            return 0;
        }

        @Override // android.view.View
        protected boolean overScrollBy(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
            boolean zOverScrollBy = super.overScrollBy(i11, i12, i13, i14, i15, i16, i17, i18, z11);
            com.handmark.pulltorefresh.library.c.c(PullToRefreshScrollView.this, i11, i13, i12, i14, a(), z11);
            return zOverScrollBy;
        }
    }

    public interface c {
    }

    public interface d {
    }

    public PullToRefreshScrollView(Context context) {
        super(context);
    }

    static /* synthetic */ c J(PullToRefreshScrollView pullToRefreshScrollView) {
        pullToRefreshScrollView.getClass();
        return null;
    }

    private void L() {
        getHeaderLayout().getViewTreeObserver().addOnPreDrawListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public ScrollView i(Context context, AttributeSet attributeSet) {
        b bVar = new b(context, attributeSet);
        bVar.setId(i.scrollview);
        return bVar;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean q() {
        View childAt = ((ScrollView) this.f9468q).getChildAt(0);
        return childAt != null && ((ScrollView) this.f9468q).getScrollY() >= childAt.getHeight() - getHeight();
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean r() {
        return ((ScrollView) this.f9468q).getScrollY() == 0;
    }

    public void setHeaderWheelBarColor(int i11) {
        getHeaderLayout().setHeaderWheelBarColor(i11);
    }

    public PullToRefreshScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        L();
    }

    public void setOnPullToRefreshReadyListener(c cVar) {
    }

    public void setPullToRefreshScrollListener(d dVar) {
    }
}
