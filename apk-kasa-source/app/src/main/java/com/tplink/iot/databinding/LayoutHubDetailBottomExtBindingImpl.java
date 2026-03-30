package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutHubDetailBottomExtBindingImpl extends LayoutHubDetailBottomExtBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37228i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37229k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final View f37231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f37232g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37229k = sparseIntArray;
        sparseIntArray.put(R.id.multi_features_grid, 3);
    }

    public LayoutHubDetailBottomExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f37228i, f37229k));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37232g |= 1;
        }
        return true;
    }

    public void e(@Nullable HubDetailViewModel hubDetailViewModel) {
        this.f37227d = hubDetailViewModel;
        synchronized (this) {
            this.f37232g |= 2;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37232g;
            this.f37232g = 0L;
        }
        HubDetailViewModel hubDetailViewModel = this.f37227d;
        View.OnClickListener onClickListener = this.f37226c;
        long j12 = 11 & j11;
        boolean zSafeUnbox = false;
        if (j12 != 0) {
            LiveData<Boolean> liveDataA1 = hubDetailViewModel != null ? hubDetailViewModel.a1() : null;
            updateLiveDataRegistration(0, liveDataA1);
            zSafeUnbox = ViewDataBinding.safeUnbox(liveDataA1 != null ? liveDataA1.getValue() : null);
        }
        if ((j11 & 12) != 0) {
            this.f37224a.setOnClickListener(onClickListener);
        }
        if (j12 != 0) {
            b.k(this.f37224a, zSafeUnbox);
            b.k(this.f37231f, zSafeUnbox);
        }
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f37226c = onClickListener;
        synchronized (this) {
            this.f37232g |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37232g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37232g = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            e((HubDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            f((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutHubDetailBottomExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ItemSettingLayout) objArr[2], (MultiFeaturesGridView) objArr[3]);
        this.f37232g = -1L;
        this.f37224a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37230e = linearLayout;
        linearLayout.setTag(null);
        View view2 = (View) objArr[1];
        this.f37231f = view2;
        view2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
