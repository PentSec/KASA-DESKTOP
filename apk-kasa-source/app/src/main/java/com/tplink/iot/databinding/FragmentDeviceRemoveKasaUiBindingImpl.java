package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentDeviceRemoveKasaUiBindingImpl extends FragmentDeviceRemoveKasaUiBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32621s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32622v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f32623q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f32624r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32622v = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 1);
        sparseIntArray.put(R.id.close_button, 2);
        sparseIntArray.put(R.id.toolbar_title, 3);
        sparseIntArray.put(R.id.text_desc, 4);
        sparseIntArray.put(R.id.image_bullet_one_icon, 5);
        sparseIntArray.put(R.id.text_bullet_one_text, 6);
        sparseIntArray.put(R.id.image_bullet_two_icon, 7);
        sparseIntArray.put(R.id.text_bullet_two_text, 8);
        sparseIntArray.put(R.id.image_bullet_three_icon, 9);
        sparseIntArray.put(R.id.text_bullet_three_text, 10);
        sparseIntArray.put(R.id.btn_remove_device, 11);
    }

    public FragmentDeviceRemoveKasaUiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f32621s, f32622v));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f32624r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32624r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32624r = 1L;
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

    private FragmentDeviceRemoveKasaUiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[11], (ImageView) objArr[2], (AppCompatImageView) objArr[5], (AppCompatImageView) objArr[9], (AppCompatImageView) objArr[7], (TextViewPlus) objArr[6], (TextViewPlus) objArr[10], (TextViewPlus) objArr[8], (TextViewPlus) objArr[4], (RelativeLayout) objArr[1], (TextViewPlus) objArr[3]);
        this.f32624r = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f32623q = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
