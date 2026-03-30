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
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.b;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubGSetupAvatarBindingImpl extends FragmentSubGSetupAvatarBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35303w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35304x;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f35305o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35306p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35307q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35308r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35309s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f35310v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35304x = sparseIntArray;
        sparseIntArray.put(R.id.tv_select, 5);
        sparseIntArray.put(R.id.ll_bottom, 6);
        sparseIntArray.put(R.id.icon_list, 7);
    }

    public FragmentSubGSetupAvatarBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f35303w, f35304x));
    }

    private boolean d(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35310v |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35302k;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f35302k;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f35302k;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.f35302k;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    public void e(@Nullable f fVar) {
        this.f35302k = fVar;
        synchronized (this) {
            this.f35310v |= 4;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35310v;
            this.f35310v = 0L;
        }
        SubGViewModel subGViewModel = this.f35301i;
        long j12 = 11 & j11;
        boolean z11 = false;
        if (j12 != 0) {
            ObservableInt observableInt = subGViewModel != null ? subGViewModel.L : null;
            updateRegistration(0, observableInt);
            if ((observableInt != null ? observableInt.get() : 0) > 0) {
                z11 = true;
            }
        }
        if ((j11 & 8) != 0) {
            this.f35294a.setOnClickListener(this.f35307q);
            this.f35296c.setOnClickListener(this.f35309s);
            this.f35298e.setOnClickListener(this.f35306p);
            this.f35299f.setOnClickListener(this.f35308r);
        }
        if (j12 != 0) {
            b.f0(this.f35299f, z11);
        }
    }

    public void f(@Nullable SubGViewModel subGViewModel) {
        this.f35301i = subGViewModel;
        synchronized (this) {
            this.f35310v |= 2;
        }
        notifyPropertyChanged(BR.subGViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35310v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35310v = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableInt) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (198 == i11) {
            f((SubGViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            e((f) obj);
        }
        return true;
    }

    private FragmentSubGSetupAvatarBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TPRefreshableButton2) objArr[2], (RecyclerView) objArr[7], (ImageView) objArr[1], (LinearLayout) objArr[6], (View) objArr[4], (TextView) objArr[3], (TextView) objArr[5]);
        this.f35310v = -1L;
        this.f35294a.setTag(null);
        this.f35296c.setTag(null);
        this.f35298e.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f35305o = relativeLayout;
        relativeLayout.setTag(null);
        this.f35299f.setTag(null);
        setRootTag(view);
        this.f35306p = new a(this, 4);
        this.f35307q = new a(this, 2);
        this.f35308r = new a(this, 3);
        this.f35309s = new a(this, 1);
        invalidateAll();
    }
}
