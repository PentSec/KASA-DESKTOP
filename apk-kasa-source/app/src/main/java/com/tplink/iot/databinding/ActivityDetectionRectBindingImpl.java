package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.viewmodel.ipcamera.setting.DetectionRectViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDetectionRectBindingImpl extends ActivityDetectionRectBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f26357z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.detection_rect_toolbar, 5);
        sparseIntArray.put(R.id.detection_rect_title, 6);
        sparseIntArray.put(R.id.divider, 7);
        sparseIntArray.put(R.id.detection_rect_area_content, 8);
        sparseIntArray.put(R.id.detection_rect_area_layout, 9);
        sparseIntArray.put(R.id.detection_rect_area_image, 10);
        sparseIntArray.put(R.id.detection_rect_switch_layout, 11);
        sparseIntArray.put(R.id.detection_rect_switch_description, 12);
        sparseIntArray.put(R.id.divider1, 13);
        sparseIntArray.put(R.id.detection_rect_description, 14);
        sparseIntArray.put(R.id.divide2, 15);
        sparseIntArray.put(R.id.detection_rect_text_switch_description, 16);
    }

    public ActivityDetectionRectBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, B, H));
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityDetectionRectBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26355x = onClickListener;
        synchronized (this) {
            this.A |= 4;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityDetectionRectBinding
    public void e(@Nullable DetectionRectViewModel detectionRectViewModel) {
        this.f26356y = detectionRectViewModel;
        synchronized (this) {
            this.A |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.A;
            this.A = 0L;
        }
        View.OnClickListener onClickListener = this.f26355x;
        DetectionRectViewModel detectionRectViewModel = this.f26356y;
        long j12 = 20 & j11;
        boolean zSafeUnbox2 = false;
        if ((27 & j11) != 0) {
            if ((j11 & 25) != 0) {
                MutableLiveData<Boolean> mutableLiveData = detectionRectViewModel != null ? detectionRectViewModel.f59890e : null;
                updateLiveDataRegistration(0, mutableLiveData);
                zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j11 & 26) != 0) {
                MutableLiveData<Boolean> mutableLiveData2 = detectionRectViewModel != null ? detectionRectViewModel.f59889d : null;
                updateLiveDataRegistration(1, mutableLiveData2);
                zSafeUnbox2 = ViewDataBinding.safeUnbox(mutableLiveData2 != null ? mutableLiveData2.getValue() : null);
            }
        } else {
            zSafeUnbox = false;
        }
        if (j12 != 0) {
            this.f26343e.setOnClickListener(onClickListener);
            this.f26344f.setOnClickListener(onClickListener);
            this.f26347k.setOnClickListener(onClickListener);
        }
        if ((j11 & 26) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f26344f, zSafeUnbox2);
            b.k(this.f26349p, zSafeUnbox2);
        }
        if ((j11 & 25) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f26347k, zSafeUnbox);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((MutableLiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((DetectionRectViewModel) obj);
        }
        return true;
    }

    private ActivityDetectionRectBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ConstraintLayout) objArr[8], (ImageView) objArr[10], (LinearLayout) objArr[9], (TextView) objArr[14], (ImageView) objArr[1], (CheckBox) objArr[2], (TextView) objArr[12], (LinearLayout) objArr[11], (CheckBox) objArr[4], (TextView) objArr[16], (LinearLayout) objArr[3], (TextView) objArr[6], (Toolbar) objArr[5], (View) objArr[15], (View) objArr[7], (View) objArr[13]);
        this.A = -1L;
        this.f26343e.setTag(null);
        this.f26344f.setTag(null);
        this.f26347k.setTag(null);
        this.f26349p.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f26357z = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
