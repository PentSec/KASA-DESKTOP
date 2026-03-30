package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.login.RegionListNewAdapter;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRegionListContentBindingImpl extends ItemRegionListContentBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36504i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36505k = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final ToggleButton f36507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final TextView f36508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f36509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f36510g;

    public ItemRegionListContentBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f36504i, f36505k));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36510g |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36510g |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        RegionListNewAdapter.c cVar = this.f36503b;
        yy.a aVar = this.f36502a;
        if (cVar != null) {
            if (aVar != null) {
                ObservableField<String> observableField = aVar.f93488a;
                if (observableField != null) {
                    String str = observableField.get();
                    ObservableField<String> observableField2 = aVar.f93489b;
                    if (observableField2 != null) {
                        cVar.a(str, observableField2.get());
                    }
                }
            }
        }
    }

    @Override // com.tplink.iot.databinding.ItemRegionListContentBinding
    public void d(@Nullable RegionListNewAdapter.c cVar) {
        this.f36503b = cVar;
        synchronized (this) {
            this.f36510g |= 4;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemRegionListContentBinding
    public void e(@Nullable yy.a aVar) {
        this.f36502a = aVar;
        synchronized (this) {
            this.f36510g |= 8;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36510g;
            this.f36510g = 0L;
        }
        yy.a aVar = this.f36502a;
        boolean z11 = false;
        String str = null;
        if ((27 & j11) != 0) {
            if ((j11 & 25) != 0) {
                ObservableBoolean observableBoolean = aVar != null ? aVar.f93490c : null;
                updateRegistration(0, observableBoolean);
                if (observableBoolean != null) {
                    z11 = observableBoolean.get();
                }
            }
            if ((j11 & 26) != 0) {
                ObservableField<String> observableField = aVar != null ? aVar.f93488a : null;
                updateRegistration(1, observableField);
                if (observableField != null) {
                    str = observableField.get();
                }
            }
        }
        if ((16 & j11) != 0) {
            this.f36506c.setOnClickListener(this.f36509f);
        }
        if ((j11 & 25) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f36507d, z11);
        }
        if ((j11 & 26) != 0) {
            TextViewBindingAdapter.setText(this.f36508e, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36510g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36510g = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((RegionListNewAdapter.c) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((yy.a) obj);
        }
        return true;
    }

    private ItemRegionListContentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2);
        this.f36510g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36506c = linearLayout;
        linearLayout.setTag(null);
        ToggleButton toggleButton = (ToggleButton) objArr[1];
        this.f36507d = toggleButton;
        toggleButton.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f36508e = textView;
        textView.setTag(null);
        setRootTag(view);
        this.f36509f = new a(this, 1);
        invalidateAll();
    }
}
