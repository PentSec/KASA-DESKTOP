package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.widget.viewgroup.OptionNumberView;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaKe110InstallPlaceDeviceBindingImpl extends FragmentKasaKe110InstallPlaceDeviceBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts A = null;

    @Nullable
    private static final SparseIntArray B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final LinearLayout f33034y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f33035z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.scroll_view, 4);
        sparseIntArray.put(R.id.number_1, 5);
        sparseIntArray.put(R.id.tv_option_1_note, 6);
        sparseIntArray.put(R.id.iv_option_1, 7);
        sparseIntArray.put(R.id.number_2, 8);
        sparseIntArray.put(R.id.tv_option_2_note, 9);
        sparseIntArray.put(R.id.iv_option_2, 10);
        sparseIntArray.put(R.id.number_3, 11);
        sparseIntArray.put(R.id.tv_option_3_note, 12);
        sparseIntArray.put(R.id.iv_option_3, 13);
        sparseIntArray.put(R.id.ll_bottom_button_container, 14);
        sparseIntArray.put(R.id.pag_scroll, 15);
        sparseIntArray.put(R.id.tv_scroll, 16);
    }

    public FragmentKasaKe110InstallPlaceDeviceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, A, B));
    }

    public void d(@Nullable f fVar) {
        this.f33033x = fVar;
        synchronized (this) {
            this.f33035z |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33035z;
            this.f33035z = 0L;
        }
        f fVar = this.f33033x;
        if ((j11 & 3) != 0) {
            this.f33017a.setOnClickListener(fVar);
            this.f33018b.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33035z != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33035z = 2L;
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
        d((f) obj);
        return true;
    }

    private FragmentKasaKe110InstallPlaceDeviceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (ImageView) objArr[7], (ImageView) objArr[10], (ImageView) objArr[13], (LinearLayout) objArr[14], (OptionNumberView) objArr[5], (OptionNumberView) objArr[8], (OptionNumberView) objArr[11], (PAGView) objArr[15], (NestedScrollView) objArr[4], (TextView) objArr[6], (TextView) objArr[9], (TextView) objArr[12], (TextView) objArr[16], (TextView) objArr[3]);
        this.f33035z = -1L;
        this.f33017a.setTag(null);
        this.f33018b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f33034y = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
