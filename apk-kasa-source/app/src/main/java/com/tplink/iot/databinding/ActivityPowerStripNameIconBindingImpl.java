package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityPowerStripNameIconBindingImpl extends ActivityPowerStripNameIconBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28840k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28841o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28842g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f28843i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28841o = sparseIntArray;
        sparseIntArray.put(R.id.item_icon_hint, 3);
        sparseIntArray.put(R.id.iv_avatar, 4);
        sparseIntArray.put(R.id.right_arrow, 5);
    }

    public ActivityPowerStripNameIconBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f28840k, f28841o));
    }

    @Override // com.tplink.iot.databinding.ActivityPowerStripNameIconBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28839f = onClickListener;
        synchronized (this) {
            this.f28843i |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f28843i;
            this.f28843i = 0L;
        }
        View.OnClickListener onClickListener = this.f28839f;
        if ((j11 & 3) != 0) {
            this.f28834a.setOnClickListener(onClickListener);
            this.f28836c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28843i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28843i = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityPowerStripNameIconBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[1], (TextView) objArr[3], (ItemSettingLayout) objArr[2], (ImageView) objArr[4], (ImageView) objArr[5]);
        this.f28843i = -1L;
        this.f28834a.setTag(null);
        this.f28836c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28842g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
