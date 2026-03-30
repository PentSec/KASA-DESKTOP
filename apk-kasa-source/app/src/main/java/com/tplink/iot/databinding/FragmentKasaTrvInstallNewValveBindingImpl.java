package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaTrvInstallNewValveBindingImpl extends FragmentKasaTrvInstallNewValveBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33319p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33320q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f33321k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f33322o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33320q = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 4);
        sparseIntArray.put(R.id.view_scroll, 5);
        sparseIntArray.put(R.id.pag_scroll, 6);
        sparseIntArray.put(R.id.tv_scroll, 7);
    }

    public FragmentKasaTrvInstallNewValveBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f33319p, f33320q));
    }

    public void d(@Nullable f fVar) {
        this.f33318i = fVar;
        synchronized (this) {
            this.f33322o |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33322o;
            this.f33322o = 0L;
        }
        f fVar = this.f33318i;
        if ((j11 & 3) != 0) {
            this.f33311a.setOnClickListener(fVar);
            this.f33312b.setOnClickListener(fVar);
            this.f33315e.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33322o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33322o = 2L;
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

    private FragmentKasaTrvInstallNewValveBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[2], (ImageView) objArr[1], (PAGView) objArr[6], (TextViewPlus) objArr[4], (TextView) objArr[3], (TextView) objArr[7], (NestedScrollView) objArr[5]);
        this.f33322o = -1L;
        this.f33311a.setTag(null);
        this.f33312b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f33321k = linearLayout;
        linearLayout.setTag(null);
        this.f33315e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
