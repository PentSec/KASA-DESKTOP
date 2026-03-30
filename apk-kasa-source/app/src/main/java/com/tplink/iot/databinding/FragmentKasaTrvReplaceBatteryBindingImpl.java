package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaTrvReplaceBatteryBindingImpl extends FragmentKasaTrvReplaceBatteryBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33352r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33353s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33354p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f33355q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33353s = sparseIntArray;
        sparseIntArray.put(R.id.img_close, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.image_bullet_one_icon, 3);
        sparseIntArray.put(R.id.text_bullet_one_text, 4);
        sparseIntArray.put(R.id.iv_tip1, 5);
        sparseIntArray.put(R.id.image_bullet_two_icon, 6);
        sparseIntArray.put(R.id.text_bullet_two_text, 7);
        sparseIntArray.put(R.id.iv_tip2, 8);
        sparseIntArray.put(R.id.image_bullet_three_icon, 9);
        sparseIntArray.put(R.id.text_bullet_three_text, 10);
    }

    public FragmentKasaTrvReplaceBatteryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f33352r, f33353s));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33355q = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33355q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33355q = 1L;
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

    private FragmentKasaTrvReplaceBatteryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[3], (AppCompatImageView) objArr[9], (AppCompatImageView) objArr[6], (ImageView) objArr[1], (ImageView) objArr[5], (ImageView) objArr[8], (TextViewPlus) objArr[4], (TextViewPlus) objArr[10], (TextViewPlus) objArr[7], (TextViewPlus) objArr[2]);
        this.f33355q = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33354p = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
