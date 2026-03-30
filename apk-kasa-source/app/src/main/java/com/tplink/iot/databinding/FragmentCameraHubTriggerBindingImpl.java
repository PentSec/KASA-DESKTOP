package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraHubTriggerBindingImpl extends FragmentCameraHubTriggerBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31720e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31721f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final CardView f31722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f31723d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31721f = sparseIntArray;
        sparseIntArray.put(R.id.radio_group, 1);
        sparseIntArray.put(R.id.rb_ring_trigger, 2);
    }

    public FragmentCameraHubTriggerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f31720e, f31721f));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f31723d = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31723d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31723d = 1L;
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

    private FragmentCameraHubTriggerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RadioGroup) objArr[1], (RadioButton) objArr[2]);
        this.f31723d = -1L;
        CardView cardView = (CardView) objArr[0];
        this.f31722c = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
