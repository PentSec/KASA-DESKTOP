package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubGSetupLocationSelectBindingImpl extends FragmentSubGSetupLocationSelectBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35338w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35339x;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f35340o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35341p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35342q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35343r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35344s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f35345v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35339x = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.ll_bottom, 6);
        sparseIntArray.put(R.id.device_place_list, 7);
    }

    public FragmentSubGSetupLocationSelectBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f35338w, f35339x));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35337k;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f35337k;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f35337k;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.f35337k;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35337k = fVar;
        synchronized (this) {
            this.f35345v |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35336i = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35345v;
            this.f35345v = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35329a.setOnClickListener(this.f35344s);
            this.f35331c.setOnClickListener(this.f35343r);
            this.f35333e.setOnClickListener(this.f35342q);
            this.f35334f.setOnClickListener(this.f35341p);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35345v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35345v = 4L;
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

    private FragmentSubGSetupLocationSelectBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButton2) objArr[2], (RecyclerView) objArr[7], (ImageView) objArr[1], (LinearLayout) objArr[6], (View) objArr[4], (TextView) objArr[3], (TextView) objArr[5]);
        this.f35345v = -1L;
        this.f35329a.setTag(null);
        this.f35331c.setTag(null);
        this.f35333e.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f35340o = relativeLayout;
        relativeLayout.setTag(null);
        this.f35334f.setTag(null);
        setRootTag(view);
        this.f35341p = new a(this, 3);
        this.f35342q = new a(this, 4);
        this.f35343r = new a(this, 1);
        this.f35344s = new a(this, 2);
        invalidateAll();
    }
}
