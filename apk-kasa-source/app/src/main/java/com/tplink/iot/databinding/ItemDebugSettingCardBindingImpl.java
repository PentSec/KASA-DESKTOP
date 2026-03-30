package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemDebugSettingCardBindingImpl extends ItemDebugSettingCardBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36302f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36303g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final CardView f36304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f36305e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36303g = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 2);
    }

    public ItemDebugSettingCardBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f36302f, f36303g));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36305e;
            this.f36305e = 0L;
        }
        boolean z11 = this.f36301c;
        if ((j11 & 3) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f36299a, z11);
        }
    }

    @Override // com.tplink.iot.databinding.ItemDebugSettingCardBinding
    public void f(boolean z11) {
        this.f36301c = z11;
        synchronized (this) {
            this.f36305e |= 1;
        }
        notifyPropertyChanged(BR.settingEnabled);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36305e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36305e = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (182 != i11) {
            return false;
        }
        f(((Boolean) obj).booleanValue());
        return true;
    }

    private ItemDebugSettingCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (SwitchCompat) objArr[1], (TextView) objArr[2]);
        this.f36305e = -1L;
        CardView cardView = (CardView) objArr[0];
        this.f36304d = cardView;
        cardView.setTag(null);
        this.f36299a.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
