package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityQsBulbLocationCustomBindingImpl extends ActivityQsBulbLocationCustomBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28904i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28905k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final ScrollView f28906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f28907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f28908g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28905k = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 2);
        sparseIntArray.put(R.id.img_back, 3);
        sparseIntArray.put(R.id.draw_edit_text, 4);
        sparseIntArray.put(R.id.flow_tag_layout, 5);
    }

    public ActivityQsBulbLocationCustomBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f28904i, f28905k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f28908g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28908g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28908g = 1L;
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

    private ActivityQsBulbLocationCustomBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (DrawableEditText) objArr[4], (FlowTagLayout) objArr[5], (ImageView) objArr[3], (LinearLayout) objArr[2]);
        this.f28908g = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f28906e = scrollView;
        scrollView.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[1];
        this.f28907f = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
