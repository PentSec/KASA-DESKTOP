package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentTssChooseNetworkBindingImpl extends FragmentTssChooseNetworkBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35937k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35938o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final FrameLayout f35939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final CardView f35940g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f35941i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35938o = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_description, 4);
        sparseIntArray.put(R.id.rv_network, 5);
    }

    public FragmentTssChooseNetworkBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f35937k, f35938o));
    }

    @Override // com.tplink.iot.databinding.FragmentTssChooseNetworkBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35936e = onClickListener;
        synchronized (this) {
            this.f35941i |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35941i;
            this.f35941i = 0L;
        }
        View.OnClickListener onClickListener = this.f35936e;
        if ((j11 & 3) != 0) {
            this.f35940g.setOnClickListener(onClickListener);
            this.f35935d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35941i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35941i = 2L;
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

    private FragmentTssChooseNetworkBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[5], (TextView) objArr[4], (TextView) objArr[3], (View) objArr[1]);
        this.f35941i = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f35939f = frameLayout;
        frameLayout.setTag(null);
        CardView cardView = (CardView) objArr[2];
        this.f35940g = cardView;
        cardView.setTag(null);
        this.f35935d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
