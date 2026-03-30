package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubGSetupLocationCustomBindingImpl extends FragmentSubGSetupLocationCustomBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35321x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35322y;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ScrollView f35323p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35324q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35325r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35326s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35327v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f35328w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35322y = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 5);
        sparseIntArray.put(R.id.draw_edit_text, 6);
        sparseIntArray.put(R.id.flow_tag_layout, 7);
        sparseIntArray.put(R.id.ll_bottom, 8);
    }

    public FragmentSubGSetupLocationCustomBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f35321x, f35322y));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35320o;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f35320o;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f35320o;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.f35320o;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35320o = fVar;
        synchronized (this) {
            this.f35328w |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35319k = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35328w;
            this.f35328w = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35311a.setOnClickListener(this.f35325r);
            this.f35314d.setOnClickListener(this.f35324q);
            this.f35317g.setOnClickListener(this.f35326s);
            this.f35318i.setOnClickListener(this.f35327v);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35328w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35328w = 4L;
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

    private FragmentSubGSetupLocationCustomBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButton2) objArr[2], (DrawableEditText) objArr[6], (FlowTagLayout) objArr[7], (ImageView) objArr[1], (LinearLayout) objArr[8], (LinearLayout) objArr[5], (View) objArr[4], (TextView) objArr[3]);
        this.f35328w = -1L;
        this.f35311a.setTag(null);
        this.f35314d.setTag(null);
        this.f35317g.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f35323p = scrollView;
        scrollView.setTag(null);
        this.f35318i.setTag(null);
        setRootTag(view);
        this.f35324q = new a(this, 1);
        this.f35325r = new a(this, 2);
        this.f35326s = new a(this, 4);
        this.f35327v = new a(this, 3);
        invalidateAll();
    }
}
