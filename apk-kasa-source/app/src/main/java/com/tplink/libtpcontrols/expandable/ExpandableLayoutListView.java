package com.tplink.libtpcontrols.expandable;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;

/* JADX INFO: loaded from: classes6.dex */
public class ExpandableLayoutListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f68715a;

    public class a implements AbsListView.OnScrollListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f68716a = 0;

        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
            if (this.f68716a != 0) {
                for (int i14 = 0; i14 < ExpandableLayoutListView.this.getChildCount(); i14++) {
                    ExpandableLayoutItem expandableLayoutItem = (ExpandableLayoutItem) ExpandableLayoutListView.this.getChildAt(i14).findViewWithTag(ExpandableLayoutItem.class.getName());
                    if (expandableLayoutItem.i().booleanValue() && i14 != ExpandableLayoutListView.this.f68715a.intValue() - ExpandableLayoutListView.this.getFirstVisiblePosition()) {
                        expandableLayoutItem.g();
                    } else if (!expandableLayoutItem.getCloseByUser().booleanValue() && !expandableLayoutItem.i().booleanValue() && i14 == ExpandableLayoutListView.this.f68715a.intValue() - ExpandableLayoutListView.this.getFirstVisiblePosition()) {
                        expandableLayoutItem.l();
                    }
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            this.f68716a = i11;
        }
    }

    public ExpandableLayoutListView(Context context) {
        super(context);
        this.f68715a = -1;
        setOnScrollListener(new a());
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView
    public boolean performItemClick(View view, int i11, long j11) {
        this.f68715a = Integer.valueOf(i11);
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (i12 != i11 - getFirstVisiblePosition()) {
                ((ExpandableLayoutItem) getChildAt(i12).findViewWithTag(ExpandableLayoutItem.class.getName())).f();
            }
        }
        ExpandableLayoutItem expandableLayoutItem = (ExpandableLayoutItem) getChildAt(i11 - getFirstVisiblePosition()).findViewWithTag(ExpandableLayoutItem.class.getName());
        if (expandableLayoutItem.i().booleanValue()) {
            expandableLayoutItem.f();
        } else {
            expandableLayoutItem.k();
        }
        return super.performItemClick(view, i11, j11);
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        if (!(onScrollListener instanceof a)) {
            throw new IllegalArgumentException("OnScrollListner must be an OnExpandableLayoutScrollListener");
        }
        super.setOnScrollListener(onScrollListener);
    }

    public ExpandableLayoutListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68715a = -1;
        setOnScrollListener(new a());
    }

    public ExpandableLayoutListView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68715a = -1;
        setOnScrollListener(new a());
    }
}
