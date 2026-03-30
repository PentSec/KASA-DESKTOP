package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.onboarding.widget.KasaBulletPointOneLineTextView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentWindowOpenTipsBindingImpl extends FragmentWindowOpenTipsBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36114o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36115p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36116i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f36117k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36115p = sparseIntArray;
        sparseIntArray.put(R.id.img_close, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.rl_content, 3);
        sparseIntArray.put(R.id.tv_tip1, 4);
        sparseIntArray.put(R.id.tv_note, 5);
        sparseIntArray.put(R.id.tv_tip2, 6);
        sparseIntArray.put(R.id.tv_tip3, 7);
    }

    public FragmentWindowOpenTipsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f36114o, f36115p));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f36117k = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36117k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36117k = 1L;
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

    private FragmentWindowOpenTipsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (LinearLayout) objArr[3], (KasaBulletPointOneLineTextView) objArr[5], (KasaBulletPointOneLineTextView) objArr[4], (KasaBulletPointOneLineTextView) objArr[6], (KasaBulletPointOneLineTextView) objArr[7], (TextViewPlus) objArr[2]);
        this.f36117k = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36116i = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
