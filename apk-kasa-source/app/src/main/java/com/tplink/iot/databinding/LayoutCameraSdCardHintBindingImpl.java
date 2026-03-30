package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutCameraSdCardHintBindingImpl extends LayoutCameraSdCardHintBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37012k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37013o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ScrollView f37014g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f37015i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37013o = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 1);
        sparseIntArray.put(R.id.img_device, 2);
        sparseIntArray.put(R.id.no_sd_card_page_content, 3);
        sparseIntArray.put(R.id.point_view1, 4);
        sparseIntArray.put(R.id.point_view2, 5);
        sparseIntArray.put(R.id.tv_need_help, 6);
    }

    public LayoutCameraSdCardHintBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f37012k, f37013o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37015i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37015i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37015i = 1L;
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

    private LayoutCameraSdCardHintBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (LinearLayout) objArr[1], (TextView) objArr[3], (PointTextView) objArr[4], (PointTextView) objArr[5], (TextView) objArr[6]);
        this.f37015i = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f37014g = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
