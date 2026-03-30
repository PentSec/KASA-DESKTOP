package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugDetailViewModel;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutDimmerPlugDetailBottomExtBindingImpl extends LayoutDimmerPlugDetailBottomExtBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37091i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37092k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f37094g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37092k = sparseIntArray;
        sparseIntArray.put(R.id.multi_features_grid, 1);
        sparseIntArray.put(R.id.thing_next_event_view, 2);
        sparseIntArray.put(R.id.thing_usage_view, 3);
    }

    public LayoutDimmerPlugDetailBottomExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f37091i, f37092k));
    }

    public void d(@Nullable DimmerPlugDetailViewModel dimmerPlugDetailViewModel) {
        this.f37090e = dimmerPlugDetailViewModel;
    }

    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f37089d = onClickListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37094g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37094g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37094g = 4L;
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
            d((DimmerPlugDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutDimmerPlugDetailBottomExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MultiFeaturesGridView) objArr[1], (ThingNextEventView) objArr[2], (ThingUsageView) objArr[3]);
        this.f37094g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37093f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
