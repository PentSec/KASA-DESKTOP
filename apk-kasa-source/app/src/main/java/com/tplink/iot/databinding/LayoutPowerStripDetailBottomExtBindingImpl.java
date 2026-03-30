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
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripDetailViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutPowerStripDetailBottomExtBindingImpl extends LayoutPowerStripDetailBottomExtBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37714w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37715x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37716s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f37717v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37715x = sparseIntArray;
        sparseIntArray.put(R.id.ll_rules, 7);
        sparseIntArray.put(R.id.ll_rules2, 8);
        sparseIntArray.put(R.id.thing_next_event_view, 9);
        sparseIntArray.put(R.id.ext_divider, 10);
        sparseIntArray.put(R.id.thing_usage_view, 11);
    }

    public LayoutPowerStripDetailBottomExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f37714w, f37715x));
    }

    public void d(@Nullable PowerStripDetailViewModel powerStripDetailViewModel) {
        this.f37713r = powerStripDetailViewModel;
    }

    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f37712q = onClickListener;
        synchronized (this) {
            this.f37717v |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37717v;
            this.f37717v = 0L;
        }
        View.OnClickListener onClickListener = this.f37712q;
        if ((j11 & 6) != 0) {
            this.f37702b.setOnClickListener(onClickListener);
            this.f37703c.setOnClickListener(onClickListener);
            this.f37704d.setOnClickListener(onClickListener);
            this.f37709k.setOnClickListener(onClickListener);
            this.f37710o.setOnClickListener(onClickListener);
            this.f37711p.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37717v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37717v = 4L;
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
            d((PowerStripDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutPowerStripDetailBottomExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[10], (ImageView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[3], (LinearLayout) objArr[7], (LinearLayout) objArr[8], (ThingNextEventView) objArr[9], (ThingUsageView) objArr[11], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[6]);
        this.f37717v = -1L;
        this.f37702b.setTag(null);
        this.f37703c.setTag(null);
        this.f37704d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37716s = linearLayout;
        linearLayout.setTag(null);
        this.f37709k.setTag(null);
        this.f37710o.setTag(null);
        this.f37711p.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
