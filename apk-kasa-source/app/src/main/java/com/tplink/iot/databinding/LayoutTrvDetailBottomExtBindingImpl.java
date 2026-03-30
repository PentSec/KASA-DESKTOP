package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutTrvDetailBottomExtBindingImpl extends LayoutTrvDetailBottomExtBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38350s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38351v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f38352q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f38353r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38351v = sparseIntArray;
        sparseIntArray.put(R.id.ll_rules, 7);
        sparseIntArray.put(R.id.ll_rules2, 8);
        sparseIntArray.put(R.id.thing_next_event_view, 9);
    }

    public LayoutTrvDetailBottomExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f38350s, f38351v));
    }

    public void d(@Nullable TRVDetailViewModel tRVDetailViewModel) {
        this.f38349p = tRVDetailViewModel;
    }

    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f38348o = onClickListener;
        synchronized (this) {
            this.f38353r |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f38353r;
            this.f38353r = 0L;
        }
        View.OnClickListener onClickListener = this.f38348o;
        if ((j11 & 6) != 0) {
            this.f38339a.setOnClickListener(onClickListener);
            this.f38340b.setOnClickListener(onClickListener);
            this.f38341c.setOnClickListener(onClickListener);
            this.f38345g.setOnClickListener(onClickListener);
            this.f38346i.setOnClickListener(onClickListener);
            this.f38347k.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38353r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38353r = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            d((TRVDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutTrvDetailBottomExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (ImageView) objArr[1], (ImageView) objArr[2], (LinearLayout) objArr[7], (LinearLayout) objArr[8], (ThingNextEventView) objArr[9], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[5]);
        this.f38353r = -1L;
        this.f38339a.setTag(null);
        this.f38340b.setTag(null);
        this.f38341c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f38352q = linearLayout;
        linearLayout.setTag(null);
        this.f38345g.setTag(null);
        this.f38346i.setTag(null);
        this.f38347k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
