package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devices.switches.viewmodel.SwitchDetailViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutSwitchDetailBottomExtBindingImpl extends LayoutSwitchDetailBottomExtBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38156v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38157w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f38158r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f38159s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38157w = sparseIntArray;
        sparseIntArray.put(R.id.ll_rules, 7);
        sparseIntArray.put(R.id.ll_rules2, 8);
        sparseIntArray.put(R.id.thing_next_event_view, 9);
        sparseIntArray.put(R.id.thing_usage_view, 10);
    }

    public LayoutSwitchDetailBottomExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f38156v, f38157w));
    }

    public void d(@Nullable SwitchDetailViewModel switchDetailViewModel) {
        this.f38155q = switchDetailViewModel;
    }

    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f38154p = onClickListener;
        synchronized (this) {
            this.f38159s |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f38159s;
            this.f38159s = 0L;
        }
        View.OnClickListener onClickListener = this.f38154p;
        if ((j11 & 6) != 0) {
            this.f38144a.setOnClickListener(onClickListener);
            this.f38145b.setOnClickListener(onClickListener);
            this.f38146c.setOnClickListener(onClickListener);
            this.f38151i.setOnClickListener(onClickListener);
            this.f38152k.setOnClickListener(onClickListener);
            this.f38153o.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38159s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38159s = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            d((SwitchDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutSwitchDetailBottomExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[3], (LinearLayout) objArr[7], (LinearLayout) objArr[8], (ThingNextEventView) objArr[9], (ThingUsageView) objArr[10], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[6]);
        this.f38159s = -1L;
        this.f38144a.setTag(null);
        this.f38145b.setTag(null);
        this.f38146c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f38158r = linearLayout;
        linearLayout.setTag(null);
        this.f38151i.setTag(null);
        this.f38152k.setTag(null);
        this.f38153o.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
