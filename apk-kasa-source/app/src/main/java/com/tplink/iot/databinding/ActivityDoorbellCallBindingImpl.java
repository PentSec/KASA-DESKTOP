package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorbellCallViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDoorbellCallBindingImpl extends ActivityDoorbellCallBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26570r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26571s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f26572p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f26573q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26571s = sparseIntArray;
        sparseIntArray.put(R.id.doorbell_toolbar, 4);
        sparseIntArray.put(R.id.doorbell_title, 5);
        sparseIntArray.put(R.id.doorbell_call_switch, 6);
        sparseIntArray.put(R.id.ring_switch_description, 7);
        sparseIntArray.put(R.id.tv_doorbell_call_desc, 8);
    }

    public ActivityDoorbellCallBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f26570r, f26571s));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26573q |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityDoorbellCallBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26569o = onClickListener;
        synchronized (this) {
            this.f26573q |= 2;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityDoorbellCallBinding
    public void e(@Nullable DoorbellCallViewModel doorbellCallViewModel) {
        this.f26568k = doorbellCallViewModel;
        synchronized (this) {
            this.f26573q |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26573q;
            this.f26573q = 0L;
        }
        View.OnClickListener onClickListener = this.f26569o;
        DoorbellCallViewModel doorbellCallViewModel = this.f26568k;
        long j12 = j11 & 13;
        Drawable drawable = null;
        if (j12 != 0) {
            ObservableBoolean doorbellCallEnabled = doorbellCallViewModel != null ? doorbellCallViewModel.getDoorbellCallEnabled() : null;
            updateRegistration(0, doorbellCallEnabled);
            z = doorbellCallEnabled != null ? doorbellCallEnabled.get() : false;
            if (j12 != 0) {
                j11 |= z ? 32L : 16L;
            }
            drawable = AppCompatResources.getDrawable(this.f26564e.getContext(), z ? R.drawable.doorbell_call_on : R.drawable.doorbell_call_off);
        }
        if ((10 & j11) != 0) {
            this.f26561b.setOnClickListener(onClickListener);
            this.f26565f.setOnClickListener(onClickListener);
        }
        if ((j11 & 13) != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f26564e, drawable);
            CompoundButtonBindingAdapter.setChecked(this.f26565f, z);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26573q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26573q = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((DoorbellCallViewModel) obj);
        }
        return true;
    }

    private ActivityDoorbellCallBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (LinearLayout) objArr[6], (LinearLayout) objArr[3], (TextView) objArr[5], (Toolbar) objArr[4], (ImageView) objArr[1], (CheckBox) objArr[2], (TextView) objArr[7], (TextView) objArr[8]);
        this.f26573q = -1L;
        this.f26561b.setTag(null);
        this.f26564e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f26572p = constraintLayout;
        constraintLayout.setTag(null);
        this.f26565f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
