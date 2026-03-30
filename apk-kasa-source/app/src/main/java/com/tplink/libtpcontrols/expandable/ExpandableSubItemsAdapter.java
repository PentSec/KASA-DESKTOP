package com.tplink.libtpcontrols.expandable;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class ExpandableSubItemsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f68718i = "ExpandableSubItemsAdapter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f68719a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f68720b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f68721c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f68722d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewGroup f68724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RecyclerView.Adapter f68725g;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.ViewHolder f68726a;

        a(RecyclerView.ViewHolder viewHolder) {
            this.f68726a = viewHolder;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ExpandableSubItemsAdapter.this.f68721c && !ExpandableSubItemsAdapter.this.q()) {
                this.f68726a.itemView.getLayoutParams().height = 1;
                ExpandableSubItemsAdapter.this.f68724f.setVisibility(8);
                this.f68726a.itemView.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            return true;
        }
    }

    ExpandableSubItemsAdapter(RecyclerView.Adapter adapter) {
        this.f68725g = adapter;
    }

    private void p(final RecyclerView.ViewHolder viewHolder, final int i11) {
        if (this.f68719a || this.f68720b) {
            viewHolder.itemView.measure(-1, -2);
            qb0.a.e("targetHeight = 280");
            if (this.f68722d) {
                ValueAnimator valueAnimatorOfInt = this.f68719a ? ValueAnimator.ofInt(0, 280) : ValueAnimator.ofInt(280, 0);
                valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                valueAnimatorOfInt.setDuration(this.f68723e);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q50.d
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        this.f87013a.r(i11, viewHolder, valueAnimator);
                    }
                });
                valueAnimatorOfInt.start();
                return;
            }
            if (this.f68719a) {
                viewHolder.itemView.getLayoutParams().height = 280;
                this.f68724f.requestLayout();
                if (i11 == getItemCount() - 1) {
                    this.f68719a = false;
                    return;
                }
                return;
            }
            if (this.f68720b) {
                viewHolder.itemView.getLayoutParams().height = 0;
                this.f68724f.requestLayout();
                if (i11 == getItemCount() - 1) {
                    this.f68720b = false;
                    this.f68721c = false;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(int i11, RecyclerView.ViewHolder viewHolder, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (this.f68719a) {
            if (iIntValue == 0) {
                iIntValue = 1;
            }
            if (iIntValue == 280 && i11 == getItemCount() - 1) {
                this.f68719a = false;
            }
        } else if (this.f68720b) {
            if (iIntValue == 280) {
                iIntValue = 279;
            }
            if (iIntValue == 0 && i11 == getItemCount() - 1) {
                this.f68720b = false;
                this.f68721c = false;
                this.f68724f.setVisibility(8);
            }
        }
        viewHolder.itemView.getLayoutParams().height = iIntValue;
        this.f68724f.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f68725g.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        Log.i(f68718i, "onBindViewHolder");
        if (!this.f68721c && !q()) {
            viewHolder.itemView.getViewTreeObserver().addOnPreDrawListener(new a(viewHolder));
        }
        p(viewHolder, i11);
        this.f68725g.onBindViewHolder(viewHolder, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        if (this.f68724f == null) {
            this.f68724f = viewGroup;
        }
        return this.f68725g.onCreateViewHolder(viewGroup, i11);
    }

    boolean q() {
        return this.f68720b || this.f68719a;
    }
}
