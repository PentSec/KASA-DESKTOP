package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaSubgHubListBindingImpl extends FragmentKasaSubgHubListBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33138r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33139s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33140p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f33141q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33139s = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 2);
        sparseIntArray.put(R.id.online_recycler_view, 3);
        sparseIntArray.put(R.id.tv_load_status_hint_1, 4);
        sparseIntArray.put(R.id.tv_load_status_hint, 5);
        sparseIntArray.put(R.id.ll_offline_device_layout, 6);
        sparseIntArray.put(R.id.offline_recycler_view, 7);
        sparseIntArray.put(R.id.fl_shared_hubs_hint, 8);
    }

    public FragmentKasaSubgHubListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f33138r, f33139s));
    }

    public void d(@Nullable f fVar) {
        this.f33137o = fVar;
        synchronized (this) {
            this.f33141q |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f33136k = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33141q;
            this.f33141q = 0L;
        }
        f fVar = this.f33137o;
        if ((j11 & 6) != 0) {
            this.f33129b.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33141q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33141q = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (198 == i11) {
            e((SubGViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            d((f) obj);
        }
        return true;
    }

    private FragmentKasaSubgHubListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[8], (ImageView) objArr[1], (LinearLayout) objArr[6], (RecyclerView) objArr[7], (RecyclerView) objArr[3], (TextViewPlus) objArr[2], (TextView) objArr[5], (TextView) objArr[4]);
        this.f33141q = -1L;
        this.f33129b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33140p = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
