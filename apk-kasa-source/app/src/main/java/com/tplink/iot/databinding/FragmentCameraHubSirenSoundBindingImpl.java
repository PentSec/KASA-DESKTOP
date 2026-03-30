package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devices.iothub.adapter.a;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraHubSirenSoundBindingImpl extends FragmentCameraHubSirenSoundBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31711o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31712p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f31713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final TextView f31714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final TextView f31715g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final TextView f31716i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f31717k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31712p = sparseIntArray;
        sparseIntArray.put(R.id.sensitivity_hints, 4);
        sparseIntArray.put(R.id.seekbar_volume, 5);
        sparseIntArray.put(R.id.rv_siren_types, 6);
    }

    public FragmentCameraHubSirenSoundBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f31711o, f31712p));
    }

    @Override // com.tplink.iot.databinding.FragmentCameraHubSirenSoundBinding
    public void d(@Nullable Integer num) {
        this.f31710d = num;
        synchronized (this) {
            this.f31717k |= 1;
        }
        notifyPropertyChanged(BR.volumeHintProgress);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31717k;
            this.f31717k = 0L;
        }
        Integer num = this.f31710d;
        if ((j11 & 3) != 0) {
            a.b(this.f31714f, num);
            a.b(this.f31715g, num);
            a.b(this.f31716i, num);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31717k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31717k = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (229 != i11) {
            return false;
        }
        d((Integer) obj);
        return true;
    }

    private FragmentCameraHubSirenSoundBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[6], (SeekBar) objArr[5], (FrameLayout) objArr[4]);
        this.f31717k = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f31713e = nestedScrollView;
        nestedScrollView.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f31714f = textView;
        textView.setTag("0");
        TextView textView2 = (TextView) objArr[2];
        this.f31715g = textView2;
        textView2.setTag("30");
        TextView textView3 = (TextView) objArr[3];
        this.f31716i = textView3;
        textView3.setTag("60");
        setRootTag(view);
        invalidateAll();
    }
}
