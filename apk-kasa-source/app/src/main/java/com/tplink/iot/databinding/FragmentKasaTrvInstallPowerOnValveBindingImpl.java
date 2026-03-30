package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaTrvInstallPowerOnValveBindingImpl extends FragmentKasaTrvInstallPowerOnValveBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33327g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33328i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f33329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f33330f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33328i = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 3);
    }

    public FragmentKasaTrvInstallPowerOnValveBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f33327g, f33328i));
    }

    public void d(@Nullable f fVar) {
        this.f33326d = fVar;
        synchronized (this) {
            this.f33330f |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33330f;
            this.f33330f = 0L;
        }
        f fVar = this.f33326d;
        if ((j11 & 3) != 0) {
            this.f33323a.setOnClickListener(fVar);
            this.f33324b.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33330f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33330f = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 != i11) {
            return false;
        }
        d((f) obj);
        return true;
    }

    private FragmentKasaTrvInstallPowerOnValveBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[2], (ImageView) objArr[1], (TextViewPlus) objArr[3]);
        this.f33330f = -1L;
        this.f33323a.setTag(null);
        this.f33324b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f33329e = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
