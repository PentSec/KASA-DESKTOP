package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentTriggerEffectiveRemindDialogBindingImpl extends FragmentTriggerEffectiveRemindDialogBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35918k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35919o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f35920g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f35921i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35919o = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_description, 5);
    }

    public FragmentTriggerEffectiveRemindDialogBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f35918k, f35919o));
    }

    @Override // com.tplink.iot.databinding.FragmentTriggerEffectiveRemindDialogBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35917f = onClickListener;
        synchronized (this) {
            this.f35921i |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35921i;
            this.f35921i = 0L;
        }
        View.OnClickListener onClickListener = this.f35917f;
        if ((j11 & 3) != 0) {
            this.f35912a.setOnClickListener(onClickListener);
            this.f35913b.setOnClickListener(onClickListener);
            this.f35914c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35921i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35921i = 2L;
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

    private FragmentTriggerEffectiveRemindDialogBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[5], (TextView) objArr[4]);
        this.f35921i = -1L;
        this.f35912a.setTag(null);
        this.f35913b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f35920g = constraintLayout;
        constraintLayout.setTag(null);
        this.f35914c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
