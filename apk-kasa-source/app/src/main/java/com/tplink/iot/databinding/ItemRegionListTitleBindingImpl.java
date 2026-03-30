package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import yy.a;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRegionListTitleBindingImpl extends ItemRegionListTitleBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36512e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36513f = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final TextView f36515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f36516d;

    public ItemRegionListTitleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f36512e, f36513f));
    }

    private boolean e(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36516d |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ItemRegionListTitleBinding
    public void d(@Nullable a aVar) {
        this.f36511a = aVar;
        synchronized (this) {
            this.f36516d |= 2;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36516d;
            this.f36516d = 0L;
        }
        a aVar = this.f36511a;
        long j12 = j11 & 7;
        String str = null;
        if (j12 != 0) {
            ObservableField<String> observableField = aVar != null ? aVar.f93488a : null;
            updateRegistration(0, observableField);
            if (observableField != null) {
                str = observableField.get();
            }
        }
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.f36515c, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36516d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36516d = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (223 != i11) {
            return false;
        }
        d((a) obj);
        return true;
    }

    private ItemRegionListTitleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1);
        this.f36516d = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36514b = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f36515c = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
