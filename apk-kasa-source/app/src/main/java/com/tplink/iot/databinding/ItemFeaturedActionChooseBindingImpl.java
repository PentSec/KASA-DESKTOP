package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.tplink.kasa_android.R;
import yq.FeaturedActionChooseItem;

/* JADX INFO: loaded from: classes4.dex */
public class ItemFeaturedActionChooseBindingImpl extends ItemFeaturedActionChooseBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36320i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36321k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f36322g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36321k = sparseIntArray;
        sparseIntArray.put(R.id.iv_arrow_right, 3);
        sparseIntArray.put(R.id.barrier_title, 4);
    }

    public ItemFeaturedActionChooseBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f36320i, f36321k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String title;
        int sceneImgId;
        synchronized (this) {
            j11 = this.f36322g;
            this.f36322g = 0L;
        }
        FeaturedActionChooseItem featuredActionChooseItem = this.f36319f;
        long j12 = j11 & 3;
        if (j12 == 0 || featuredActionChooseItem == null) {
            title = null;
            sceneImgId = 0;
        } else {
            title = featuredActionChooseItem.getTitle();
            sceneImgId = featuredActionChooseItem.getSceneImgId();
        }
        if (j12 != 0) {
            this.f36317d.setImageResource(sceneImgId);
            TextViewBindingAdapter.setText(this.f36318e, title);
        }
    }

    @Override // com.tplink.iot.databinding.ItemFeaturedActionChooseBinding
    public void f(@Nullable FeaturedActionChooseItem featuredActionChooseItem) {
        this.f36319f = featuredActionChooseItem;
        synchronized (this) {
            this.f36322g |= 1;
        }
        notifyPropertyChanged(113);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36322g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36322g = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (113 != i11) {
            return false;
        }
        f((FeaturedActionChooseItem) obj);
        return true;
    }

    private ItemFeaturedActionChooseBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Barrier) objArr[4], (CardView) objArr[0], (ImageView) objArr[3], (ImageView) objArr[2], (TextView) objArr[1]);
        this.f36322g = -1L;
        this.f36315b.setTag(null);
        this.f36317d.setTag(null);
        this.f36318e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
