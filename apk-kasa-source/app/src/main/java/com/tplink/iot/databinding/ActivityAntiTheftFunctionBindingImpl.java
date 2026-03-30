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
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAntiTheftFunctionBindingImpl extends ActivityAntiTheftFunctionBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Y = null;

    @Nullable
    private static final SparseIntArray Z;

    @NonNull
    private final ConstraintLayout M;

    @NonNull
    private final LinearLayout P;

    @NonNull
    private final LinearLayout Q;

    @NonNull
    private final LinearLayout W;
    private long X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Z = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 8);
        sparseIntArray.put(R.id.detection_title, 9);
        sparseIntArray.put(R.id.detection_area_content, 10);
        sparseIntArray.put(R.id.iv_anti_theft, 11);
        sparseIntArray.put(R.id.detection_switch_layout, 12);
        sparseIntArray.put(R.id.detection_switch_description, 13);
        sparseIntArray.put(R.id.divider1, 14);
        sparseIntArray.put(R.id.func_description1, 15);
        sparseIntArray.put(R.id.tv_response, 16);
        sparseIntArray.put(R.id.ll_question1, 17);
        sparseIntArray.put(R.id.iv_question1, 18);
        sparseIntArray.put(R.id.ll_question2, 19);
        sparseIntArray.put(R.id.iv_question2, 20);
        sparseIntArray.put(R.id.ll_question3, 21);
        sparseIntArray.put(R.id.iv_question3, 22);
        sparseIntArray.put(R.id.loading_view, 23);
    }

    public ActivityAntiTheftFunctionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 24, Y, Z));
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 4;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAntiTheftFunctionBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.H = observableBoolean;
        synchronized (this) {
            this.X |= 1;
        }
        notifyPropertyChanged(BR.openQuestion1);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAntiTheftFunctionBinding
    public void e(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.I = observableBoolean;
        synchronized (this) {
            this.X |= 4;
        }
        notifyPropertyChanged(BR.openQuestion2);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.X;
            this.X = 0L;
        }
        ObservableBoolean observableBoolean = this.H;
        ObservableBoolean observableBoolean2 = this.L;
        ObservableBoolean observableBoolean3 = this.I;
        View.OnClickListener onClickListener = this.B;
        long j12 = 17 & j11;
        boolean z11 = false;
        boolean z12 = (j12 == 0 || observableBoolean == null) ? false : observableBoolean.get();
        long j13 = 18 & j11;
        boolean z13 = (j13 == 0 || observableBoolean2 == null) ? false : observableBoolean2.get();
        long j14 = 20 & j11;
        if (j14 != 0 && observableBoolean3 != null) {
            z11 = observableBoolean3.get();
        }
        if ((j11 & 24) != 0) {
            this.f25566a.setOnClickListener(onClickListener);
            this.f25582x.setOnClickListener(onClickListener);
            this.f25583y.setOnClickListener(onClickListener);
            this.f25584z.setOnClickListener(onClickListener);
        }
        if (j12 != 0) {
            b.f0(this.P, z12);
        }
        if (j14 != 0) {
            b.f0(this.Q, z11);
        }
        if (j13 != 0) {
            b.f0(this.W, z13);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityAntiTheftFunctionBinding
    public void f(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.L = observableBoolean;
        synchronized (this) {
            this.X |= 2;
        }
        notifyPropertyChanged(BR.openQuestion3);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAntiTheftFunctionBinding
    public void h(@Nullable View.OnClickListener onClickListener) {
        this.B = onClickListener;
        synchronized (this) {
            this.X |= 8;
        }
        notifyPropertyChanged(BR.viewListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.X != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.X = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return l((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return j((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (155 == i11) {
            d((ObservableBoolean) obj);
        } else if (157 == i11) {
            f((ObservableBoolean) obj);
        } else if (156 == i11) {
            e((ObservableBoolean) obj);
        } else {
            if (220 != i11) {
                return false;
            }
            h((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityAntiTheftFunctionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (CheckBox) objArr[1], (ConstraintLayout) objArr[10], (TextView) objArr[13], (LinearLayout) objArr[12], (TextView) objArr[9], (View) objArr[14], (TextView) objArr[15], (ImageView) objArr[11], (ImageView) objArr[18], (ImageView) objArr[20], (ImageView) objArr[22], (LinearLayout) objArr[17], (LinearLayout) objArr[19], (LinearLayout) objArr[21], (CameraLoadingView) objArr[23], (Toolbar) objArr[8], (ConstraintLayout) objArr[2], (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[6], (TextView) objArr[16]);
        this.X = -1L;
        this.f25566a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.M = constraintLayout;
        constraintLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[3];
        this.P = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[5];
        this.Q = linearLayout2;
        linearLayout2.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArr[7];
        this.W = linearLayout3;
        linearLayout3.setTag(null);
        this.f25582x.setTag(null);
        this.f25583y.setTag(null);
        this.f25584z.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
