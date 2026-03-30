package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaTrvInstallWirelessLedNotBlinkingBindingImpl extends FragmentKasaTrvInstallWirelessLedNotBlinkingBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33338o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33339p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f33340i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f33341k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33339p = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 2);
        sparseIntArray.put(R.id.image_bullet_one_icon, 3);
        sparseIntArray.put(R.id.text_bullet_one_text, 4);
        sparseIntArray.put(R.id.image_bullet_two_icon, 5);
        sparseIntArray.put(R.id.text_bullet_two_text, 6);
    }

    public FragmentKasaTrvInstallWirelessLedNotBlinkingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f33338o, f33339p));
    }

    public void d(@Nullable f fVar) {
        this.f33337g = fVar;
        synchronized (this) {
            this.f33341k |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33341k;
            this.f33341k = 0L;
        }
        f fVar = this.f33337g;
        if ((j11 & 3) != 0) {
            this.f33333c.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33341k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33341k = 2L;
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

    private FragmentKasaTrvInstallWirelessLedNotBlinkingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[3], (AppCompatImageView) objArr[5], (ImageView) objArr[1], (TextViewPlus) objArr[4], (TextViewPlus) objArr[6], (TextViewPlus) objArr[2]);
        this.f33341k = -1L;
        this.f33333c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f33340i = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
