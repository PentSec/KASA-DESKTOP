package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.colorbulb.TitleSelectorView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySelectCategoryV2BindingImpl extends ActivitySelectCategoryV2Binding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29622p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29623q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f29624k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f29625o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29623q = sparseIntArray;
        sparseIntArray.put(R.id.cv_devices_discovery, 1);
        sparseIntArray.put(R.id.tv_devices_discovery, 2);
        sparseIntArray.put(R.id.tv_amazon_alexa, 3);
        sparseIntArray.put(R.id.tv_google_assistant, 4);
        sparseIntArray.put(R.id.tv_alice, 5);
        sparseIntArray.put(R.id.category_selector_view, 6);
        sparseIntArray.put(R.id.recycler_view, 7);
        sparseIntArray.put(R.id.search_fragment_container, 8);
    }

    public ActivitySelectCategoryV2BindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f29622p, f29623q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f29625o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29625o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29625o = 1L;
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

    private ActivitySelectCategoryV2BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TitleSelectorView) objArr[6], (CardView) objArr[1], (RecyclerView) objArr[7], (FrameLayout) objArr[8], (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[4]);
        this.f29625o = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f29624k = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
