package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.RadioGroupBindingAdapter;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRecordTypeDialogBindingImpl extends FragmentRecordTypeDialogBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33903r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33904s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f33905p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f33906q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33904s = sparseIntArray;
        sparseIntArray.put(R.id.tips, 4);
        sparseIntArray.put(R.id.divider, 5);
        sparseIntArray.put(R.id.item_time, 6);
        sparseIntArray.put(R.id.tv_time_hint, 7);
        sparseIntArray.put(R.id.item_motion, 8);
    }

    public FragmentRecordTypeDialogBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f33903r, f33904s));
    }

    @Override // com.tplink.iot.databinding.FragmentRecordTypeDialogBinding
    public void d(@Nullable RadioGroup.OnCheckedChangeListener onCheckedChangeListener) {
        this.f33902o = onCheckedChangeListener;
        synchronized (this) {
            this.f33906q |= 2;
        }
        notifyPropertyChanged(19);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentRecordTypeDialogBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f33901k = onClickListener;
        synchronized (this) {
            this.f33906q |= 1;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33906q;
            this.f33906q = 0L;
        }
        View.OnClickListener onClickListener = this.f33901k;
        RadioGroup.OnCheckedChangeListener onCheckedChangeListener = this.f33902o;
        long j12 = 5 & j11;
        long j13 = j11 & 6;
        if (j12 != 0) {
            this.f33893a.setOnClickListener(onClickListener);
            this.f33897e.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            RadioGroupBindingAdapter.setListeners(this.f33900i, onCheckedChangeListener, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33906q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33906q = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (23 == i11) {
            e((View.OnClickListener) obj);
        } else {
            if (19 != i11) {
                return false;
            }
            d((RadioGroup.OnCheckedChangeListener) obj);
        }
        return true;
    }

    private FragmentRecordTypeDialogBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (View) objArr[5], (AppCompatRadioButton) objArr[8], (AppCompatRadioButton) objArr[6], (Button) objArr[3], (TextView) objArr[4], (TextView) objArr[7], (RadioGroup) objArr[1]);
        this.f33906q = -1L;
        this.f33893a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f33905p = relativeLayout;
        relativeLayout.setTag(null);
        this.f33897e.setTag(null);
        this.f33900i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
