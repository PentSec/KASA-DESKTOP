package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.onboarding.widget.KasaBulletPointOneLineTextView;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaSubgNoFoundBindingImpl extends FragmentKasaSubgNoFoundBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33154v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33155w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33156r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f33157s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33155w = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.img_ble_state, 4);
        sparseIntArray.put(R.id.tv_tip1, 5);
        sparseIntArray.put(R.id.tv_tip2, 6);
        sparseIntArray.put(R.id.tv_tip3, 7);
        sparseIntArray.put(R.id.tv_tip4, 8);
        sparseIntArray.put(R.id.tv_tip5, 9);
        sparseIntArray.put(R.id.tv_reset_hint, 10);
        sparseIntArray.put(R.id.tv_contact_us, 11);
    }

    public FragmentKasaSubgNoFoundBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f33154v, f33155w));
    }

    public void d(@Nullable f fVar) {
        this.f33153q = fVar;
        synchronized (this) {
            this.f33157s |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33157s;
            this.f33157s = 0L;
        }
        f fVar = this.f33153q;
        if ((j11 & 3) != 0) {
            this.f33142a.setOnClickListener(fVar);
            this.f33143b.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33157s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33157s = 2L;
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

    private FragmentKasaSubgNoFoundBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[2], (ImageView) objArr[1], (ImageView) objArr[4], (LinearLayout) objArr[3], (TextView) objArr[11], (TextViewPlus) objArr[10], (KasaBulletPointOneLineTextView) objArr[5], (KasaBulletPointOneLineTextView) objArr[6], (KasaBulletPointOneLineTextView) objArr[7], (KasaBulletPointOneLineTextView) objArr[8], (KasaBulletPointOneLineTextView) objArr[9]);
        this.f33157s = -1L;
        this.f33142a.setTag(null);
        this.f33143b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33156r = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
