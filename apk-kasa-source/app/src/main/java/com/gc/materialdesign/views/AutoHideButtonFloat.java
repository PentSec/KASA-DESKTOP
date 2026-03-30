package com.gc.materialdesign.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;
import t6.b;

/* JADX INFO: loaded from: classes.dex */
public class AutoHideButtonFloat extends ButtonFloat implements AbsListView.OnScrollListener {
    ListView M;
    private boolean P;
    private boolean Q;
    private int W;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private AbsListView.OnScrollListener f3667b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private View f3668p0;

    public AutoHideButtonFloat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.P = false;
        this.Q = false;
        this.f3668p0 = this;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
        if (this.W < i11) {
            if (this.Q) {
                this.Q = false;
            }
            if (!this.P) {
                b.a(this.f3668p0).c(500.0f).b(300L);
                this.P = true;
            }
        }
        if (this.W > i11) {
            if (this.P) {
                this.P = false;
            }
            if (!this.Q) {
                b.a(this.f3668p0).c(0.0f).b(300L);
                this.Q = true;
            }
        }
        this.W = i11;
        AbsListView.OnScrollListener onScrollListener = this.f3667b1;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i11, i12, i13);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i11) {
        if (i11 == 0) {
            this.P = false;
            this.Q = false;
            b.a(this.f3668p0).c(0.0f).b(300L);
        }
        AbsListView.OnScrollListener onScrollListener = this.f3667b1;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i11);
        }
    }

    public void setListView(ListView listView) {
        this.M = listView;
        listView.setOnScrollListener(this);
    }

    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f3667b1 = onScrollListener;
    }
}
