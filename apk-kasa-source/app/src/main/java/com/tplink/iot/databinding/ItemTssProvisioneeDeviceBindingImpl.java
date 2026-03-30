package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemTssProvisioneeDeviceBindingImpl extends ItemTssProvisioneeDeviceBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36819e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36820f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final CardView f36821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f36822d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36820f = sparseIntArray;
        sparseIntArray.put(R.id.iv_device_image, 1);
        sparseIntArray.put(R.id.tv_device_name, 2);
    }

    public ItemTssProvisioneeDeviceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f36819e, f36820f));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f36822d = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36822d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36822d = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ItemTssProvisioneeDeviceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (TextView) objArr[2]);
        this.f36822d = -1L;
        CardView cardView = (CardView) objArr[0];
        this.f36821c = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
