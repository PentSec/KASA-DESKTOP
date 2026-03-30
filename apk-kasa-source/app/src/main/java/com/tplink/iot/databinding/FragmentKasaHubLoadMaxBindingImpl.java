package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaHubLoadMaxBindingImpl extends FragmentKasaHubLoadMaxBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32965i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32966k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f32967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f32968g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32966k = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 3);
        sparseIntArray.put(R.id.text_subtitle, 4);
    }

    public FragmentKasaHubLoadMaxBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f32965i, f32966k));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaHubLoadMaxBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32964e = onClickListener;
        synchronized (this) {
            this.f32968g |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32968g;
            this.f32968g = 0L;
        }
        View.OnClickListener onClickListener = this.f32964e;
        if ((j11 & 3) != 0) {
            this.f32960a.setOnClickListener(onClickListener);
            this.f32961b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32968g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32968g = 2L;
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

    private FragmentKasaHubLoadMaxBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (TextViewPlus) objArr[4], (TextViewPlus) objArr[3]);
        this.f32968g = -1L;
        this.f32960a.setTag(null);
        this.f32961b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f32967f = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
