package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentPast30CalendarDialogBindingImpl extends FragmentPast30CalendarDialogBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33706s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33707v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f33708q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f33709r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33707v = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.iv_close, 2);
        sparseIntArray.put(R.id.ll_week_bar, 3);
        sparseIntArray.put(R.id.calendar_view, 4);
        sparseIntArray.put(R.id.pre_last_month_tv, 5);
        sparseIntArray.put(R.id.pre_last_month_rcv, 6);
        sparseIntArray.put(R.id.last_month_tv, 7);
        sparseIntArray.put(R.id.last_month_rcv, 8);
        sparseIntArray.put(R.id.current_month_tv, 9);
        sparseIntArray.put(R.id.current_month_rcv, 10);
        sparseIntArray.put(R.id.button_done, 11);
    }

    public FragmentPast30CalendarDialogBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f33706s, f33707v));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33709r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33709r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33709r = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private FragmentPast30CalendarDialogBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[11], (LinearLayout) objArr[4], (RecyclerView) objArr[10], (TextViewPlus) objArr[9], (ImageView) objArr[2], (RecyclerView) objArr[8], (TextViewPlus) objArr[7], (LinearLayout) objArr[3], (RecyclerView) objArr[6], (TextViewPlus) objArr[5], (TextViewPlus) objArr[1]);
        this.f33709r = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f33708q = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
