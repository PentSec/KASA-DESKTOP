package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.widget.ItemSmartSettingLayout;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubGHubListBindingImpl extends FragmentSubGHubListBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35195s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35196v;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35197o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35198p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35199q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f35200r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35196v = sparseIntArray;
        sparseIntArray.put(R.id.online_recycler_view, 3);
        sparseIntArray.put(R.id.tv_load_status_hint, 4);
        sparseIntArray.put(R.id.ll_offline_device_layout, 5);
        sparseIntArray.put(R.id.offline_recycler_view, 6);
        sparseIntArray.put(R.id.fl_shared_hubs_hint, 7);
    }

    public FragmentSubGHubListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f35195s, f35196v));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35194k;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f35194k;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35194k = fVar;
        synchronized (this) {
            this.f35200r |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35193i = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35200r;
            this.f35200r = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35187b.setOnClickListener(this.f35198p);
            this.f35188c.setOnClickListener(this.f35199q);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35200r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35200r = 4L;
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

    private FragmentSubGHubListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[7], (ImageView) objArr[1], (ItemSmartSettingLayout) objArr[2], (LinearLayout) objArr[5], (RecyclerView) objArr[6], (RecyclerView) objArr[3], (TextView) objArr[4]);
        this.f35200r = -1L;
        this.f35187b.setTag(null);
        this.f35188c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35197o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35198p = new a(this, 1);
        this.f35199q = new a(this, 2);
        invalidateAll();
    }
}
