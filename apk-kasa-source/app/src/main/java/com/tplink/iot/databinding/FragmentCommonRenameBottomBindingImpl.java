package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCommonRenameBottomBindingImpl extends FragmentCommonRenameBottomBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32460i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32461k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final FrameLayout f32462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f32463g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32461k = sparseIntArray;
        sparseIntArray.put(R.id.tv_rename_title, 3);
        sparseIntArray.put(R.id.et_name_text, 4);
    }

    public FragmentCommonRenameBottomBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f32460i, f32461k));
    }

    @Override // com.tplink.iot.databinding.FragmentCommonRenameBottomBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32459e = onClickListener;
        synchronized (this) {
            this.f32463g |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32463g;
            this.f32463g = 0L;
        }
        View.OnClickListener onClickListener = this.f32459e;
        if ((j11 & 3) != 0) {
            this.f32456b.setOnClickListener(onClickListener);
            this.f32457c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32463g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32463g = 2L;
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

    private FragmentCommonRenameBottomBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (DrawableEditText) objArr[4], (ImageView) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.f32463g = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f32462f = frameLayout;
        frameLayout.setTag(null);
        this.f32456b.setTag(null);
        this.f32457c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
