package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.databinding.library.baseAdapters.BR;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.robot.widget.CircleIndicatorView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotBindingImpl extends FragmentRobotBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34022q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34023r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34024k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34025o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34026p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34023r = sparseIntArray;
        sparseIntArray.put(R.id.view_header, 2);
        sparseIntArray.put(R.id.layout_refresh, 3);
        sparseIntArray.put(R.id.view_stub_empty, 4);
        sparseIntArray.put(R.id.layout_fragment, 5);
        sparseIntArray.put(R.id.view_pager2, 6);
        sparseIntArray.put(R.id.circleIndicatorView, 7);
    }

    public FragmentRobotBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f34022q, f34023r));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        View.OnClickListener onClickListener = this.f34021i;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentRobotBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34021i = onClickListener;
        synchronized (this) {
            this.f34026p |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34026p;
            this.f34026p = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f34015b.setOnClickListener(this.f34025o);
        }
        if (this.f34020g.getBinding() != null) {
            ViewDataBinding.executeBindingsOn(this.f34020g.getBinding());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34026p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34026p = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private FragmentRobotBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CircleIndicatorView) objArr[7], (AppCompatImageView) objArr[1], (LinearLayout) objArr[5], (PullToRefreshContainer) objArr[3], (FrameLayout) objArr[2], (ViewPager2) objArr[6], new ViewStubProxy((ViewStub) objArr[4]));
        this.f34026p = -1L;
        this.f34015b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34024k = linearLayout;
        linearLayout.setTag(null);
        this.f34020g.setContainingBinding(this);
        setRootTag(view);
        this.f34025o = new a(this, 1);
        invalidateAll();
    }
}
