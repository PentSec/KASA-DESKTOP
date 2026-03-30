package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.widget.ScheduleWeekdayTextView;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutScheduleViewBindingImpl extends LayoutScheduleViewBinding {

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38041v1 = null;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38042x1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    private final LinearLayout f38043i1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private long f38044p1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38042x1 = sparseIntArray;
        sparseIntArray.put(R.id.tv_schedule_always_title, 14);
        sparseIntArray.put(R.id.tv_schedule_always_desc, 15);
        sparseIntArray.put(R.id.divider1, 16);
        sparseIntArray.put(R.id.tv_schedule_day_title, 17);
        sparseIntArray.put(R.id.tv_schedule_day_desc, 18);
        sparseIntArray.put(R.id.tv_schedule_night_title, 19);
        sparseIntArray.put(R.id.tv_schedule_night_desc, 20);
        sparseIntArray.put(R.id.tv_schedule_custom_title, 21);
        sparseIntArray.put(R.id.tv_schedule_custom_desc, 22);
        sparseIntArray.put(R.id.iv_schedule_enter, 23);
        sparseIntArray.put(R.id.iv_more, 24);
    }

    public LayoutScheduleViewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 25, f38041v1, f38042x1));
    }

    private boolean p(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38044p1 |= 8;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38044p1 |= 4;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38044p1 |= 1;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38044p1 |= 128;
        }
        return true;
    }

    private boolean u(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38044p1 |= 64;
        }
        return true;
    }

    private boolean v(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38044p1 |= 32;
        }
        return true;
    }

    private boolean w(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38044p1 |= 16;
        }
        return true;
    }

    private boolean x(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38044p1 |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.LayoutScheduleViewBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(3, observableBoolean);
        this.P = observableBoolean;
        synchronized (this) {
            this.f38044p1 |= 8;
        }
        notifyPropertyChanged(98);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutScheduleViewBinding
    public void e(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.X = observableBoolean;
        synchronized (this) {
            this.f38044p1 |= 4;
        }
        notifyPropertyChanged(99);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f38044p1;
            this.f38044p1 = 0L;
        }
        ObservableBoolean observableBoolean = this.Q;
        ObservableField<String> observableField = this.Y;
        View.OnClickListener onClickListener = this.M;
        ObservableBoolean observableBoolean2 = this.X;
        ObservableBoolean observableBoolean3 = this.P;
        ObservableField<String> observableField2 = this.Z;
        ObservableBoolean observableBoolean4 = this.f38032p0;
        ObservableInt observableInt = this.f38022b1;
        ObservableBoolean observableBoolean5 = this.W;
        long j12 = 513 & j11;
        boolean z11 = false;
        boolean z12 = (j12 == 0 || observableBoolean == null) ? false : observableBoolean.get();
        long j13 = j11 & 514;
        String str = null;
        String str2 = (j13 == 0 || observableField == null) ? null : observableField.get();
        long j14 = j11 & 768;
        long j15 = j11 & 516;
        boolean z13 = (j15 == 0 || observableBoolean2 == null) ? false : observableBoolean2.get();
        long j16 = j11 & 520;
        boolean z14 = (j16 == 0 || observableBoolean3 == null) ? false : observableBoolean3.get();
        long j17 = j11 & 528;
        if (j17 != 0 && observableField2 != null) {
            str = observableField2.get();
        }
        String str3 = str;
        long j18 = j11 & 544;
        boolean z15 = (j18 == 0 || observableBoolean4 == null) ? false : observableBoolean4.get();
        long j19 = j11 & 576;
        int i11 = (j19 == 0 || observableInt == null) ? 0 : observableInt.get();
        long j21 = j11 & 640;
        if (j21 != 0 && observableBoolean5 != null) {
            z11 = observableBoolean5.get();
        }
        if (j16 != 0) {
            b.f0(this.f38023c, z14);
        }
        if (j15 != 0) {
            b.f0(this.f38024d, z13);
            b.f0(this.f38030o, z13);
        }
        if (j12 != 0) {
            b.f0(this.f38025e, z12);
        }
        if (j21 != 0) {
            b.f0(this.f38027g, z11);
        }
        if (j14 != 0) {
            this.f38028i.setOnClickListener(onClickListener);
            this.f38029k.setOnClickListener(onClickListener);
            this.f38030o.setOnClickListener(onClickListener);
            this.f38031p.setOnClickListener(onClickListener);
            this.f38033q.setOnClickListener(onClickListener);
        }
        if (j17 != 0) {
            TextViewBindingAdapter.setText(this.f38034r, str3);
        }
        if (j18 != 0) {
            b.f0(this.A, z15);
        }
        if (j19 != 0) {
            ScheduleWeekdayTextView.setText(this.I, i11);
        }
        if (j13 != 0) {
            TextViewBindingAdapter.setText(this.L, str2);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutScheduleViewBinding
    public void f(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.Q = observableBoolean;
        synchronized (this) {
            this.f38044p1 |= 1;
        }
        notifyPropertyChanged(100);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutScheduleViewBinding
    public void h(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(7, observableBoolean);
        this.W = observableBoolean;
        synchronized (this) {
            this.f38044p1 |= 128;
        }
        notifyPropertyChanged(101);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38044p1 != 0;
        }
    }

    @Override // com.tplink.iot.databinding.LayoutScheduleViewBinding
    public void i(@Nullable View.OnClickListener onClickListener) {
        this.M = onClickListener;
        synchronized (this) {
            this.f38044p1 |= 256;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38044p1 = 512L;
        }
        requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutScheduleViewBinding
    public void j(@Nullable ObservableInt observableInt) {
        updateRegistration(6, observableInt);
        this.f38022b1 = observableInt;
        synchronized (this) {
            this.f38044p1 |= 64;
        }
        notifyPropertyChanged(BR.scheduleDays);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutScheduleViewBinding
    public void l(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(5, observableBoolean);
        this.f38032p0 = observableBoolean;
        synchronized (this) {
            this.f38044p1 |= 32;
        }
        notifyPropertyChanged(BR.showNextDay);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutScheduleViewBinding
    public void m(@Nullable ObservableField<String> observableField) {
        updateRegistration(4, observableField);
        this.Z = observableField;
        synchronized (this) {
            this.f38044p1 |= 16;
        }
        notifyPropertyChanged(BR.tvEndTime);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutScheduleViewBinding
    public void o(@Nullable ObservableField<String> observableField) {
        updateRegistration(1, observableField);
        this.Y = observableField;
        synchronized (this) {
            this.f38044p1 |= 2;
        }
        notifyPropertyChanged(BR.tvStartTime);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return s((ObservableBoolean) obj, i12);
            case 1:
                return x((ObservableField) obj, i12);
            case 2:
                return q((ObservableBoolean) obj, i12);
            case 3:
                return p((ObservableBoolean) obj, i12);
            case 4:
                return w((ObservableField) obj, i12);
            case 5:
                return v((ObservableBoolean) obj, i12);
            case 6:
                return u((ObservableInt) obj, i12);
            case 7:
                return t((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (100 == i11) {
            f((ObservableBoolean) obj);
        } else if (212 == i11) {
            o((ObservableField) obj);
        } else if (125 == i11) {
            i((View.OnClickListener) obj);
        } else if (99 == i11) {
            e((ObservableBoolean) obj);
        } else if (98 == i11) {
            d((ObservableBoolean) obj);
        } else if (211 == i11) {
            m((ObservableField) obj);
        } else if (185 == i11) {
            l((ObservableBoolean) obj);
        } else if (177 == i11) {
            j((ObservableInt) obj);
        } else {
            if (101 != i11) {
                return false;
            }
            h((ObservableBoolean) obj);
        }
        return true;
    }

    private LayoutScheduleViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 8, (View) objArr[16], (ImageView) objArr[24], (ImageView) objArr[2], (ImageView) objArr[8], (ImageView) objArr[4], (ImageView) objArr[23], (ImageView) objArr[6], (ConstraintLayout) objArr[1], (RelativeLayout) objArr[7], (RelativeLayout) objArr[9], (RelativeLayout) objArr[3], (RelativeLayout) objArr[5], (TextView) objArr[11], (TextView) objArr[15], (TextView) objArr[14], (TextView) objArr[22], (TextView) objArr[21], (TextView) objArr[18], (TextView) objArr[17], (TextView) objArr[12], (TextView) objArr[20], (TextView) objArr[19], (ScheduleWeekdayTextView) objArr[13], (TextView) objArr[10]);
        this.f38044p1 = -1L;
        this.f38023c.setTag(null);
        this.f38024d.setTag(null);
        this.f38025e.setTag(null);
        this.f38027g.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f38043i1 = linearLayout;
        linearLayout.setTag(null);
        this.f38028i.setTag(null);
        this.f38029k.setTag(null);
        this.f38030o.setTag(null);
        this.f38031p.setTag(null);
        this.f38033q.setTag(null);
        this.f38034r.setTag(null);
        this.A.setTag(null);
        this.I.setTag(null);
        this.L.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
