package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityScheduleEditBindingImpl extends ActivityScheduleEditBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29565q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29566r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f29567o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f29568p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29566r = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.save, 5);
        sparseIntArray.put(R.id.schedule_edit_weekday_view, 6);
        sparseIntArray.put(R.id.start, 7);
    }

    public ActivityScheduleEditBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f29565q, f29566r));
    }

    private boolean e(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29568p |= 1;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29568p |= 4;
        }
        return true;
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29568p |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityScheduleEditBinding
    public void d(@Nullable AlarmSettingViewModel alarmSettingViewModel) {
        this.f29563i = alarmSettingViewModel;
        synchronized (this) {
            this.f29568p |= 16;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r20 = this;
            r1 = r20
            monitor-enter(r20)
            long r2 = r1.f29568p     // Catch: java.lang.Throwable -> L8d
            r4 = 0
            r1.f29568p = r4     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r20)     // Catch: java.lang.Throwable -> L8d
            com.tplink.iot.viewmodel.ipcamera.setting.AlarmSettingViewModel r0 = r1.f29563i
            r6 = 55
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 50
            r9 = 52
            r11 = 49
            r13 = 0
            r14 = 0
            if (r6 == 0) goto L6c
            long r15 = r2 & r11
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r6 == 0) goto L33
            if (r0 == 0) goto L26
            androidx.databinding.ObservableField<java.lang.String> r6 = r0.f59764y
            goto L27
        L26:
            r6 = r14
        L27:
            r1.updateRegistration(r13, r6)
            if (r6 == 0) goto L33
            java.lang.Object r6 = r6.get()
            java.lang.String r6 = (java.lang.String) r6
            goto L34
        L33:
            r6 = r14
        L34:
            long r15 = r2 & r7
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L4d
            if (r0 == 0) goto L3f
            androidx.databinding.ObservableField<java.lang.String> r15 = r0.f59763x
            goto L40
        L3f:
            r15 = r14
        L40:
            r13 = 1
            r1.updateRegistration(r13, r15)
            if (r15 == 0) goto L4d
            java.lang.Object r13 = r15.get()
            java.lang.String r13 = (java.lang.String) r13
            goto L4e
        L4d:
            r13 = r14
        L4e:
            long r17 = r2 & r9
            int r15 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r15 == 0) goto L69
            if (r0 == 0) goto L58
            androidx.databinding.ObservableBoolean r14 = r0.H
        L58:
            r0 = 2
            r1.updateRegistration(r0, r14)
            if (r14 == 0) goto L69
            boolean r0 = r14.get()
            r14 = r6
            r19 = r13
            r13 = r0
            r0 = r19
            goto L6e
        L69:
            r14 = r6
            r0 = r13
            goto L6d
        L6c:
            r0 = r14
        L6d:
            r13 = 0
        L6e:
            long r11 = r11 & r2
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto L78
            android.widget.TextView r6 = r1.f29556a
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r6, r14)
        L78:
            long r9 = r9 & r2
            int r6 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r6 == 0) goto L82
            android.widget.TextView r6 = r1.f29557b
            vv.b.f0(r6, r13)
        L82:
            long r2 = r2 & r7
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L8c
            android.widget.TextView r2 = r1.f29561f
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r2, r0)
        L8c:
            return
        L8d:
            r0 = move-exception
            monitor-exit(r20)     // Catch: java.lang.Throwable -> L8d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityScheduleEditBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29568p != 0;
        }
    }

    public void i(@Nullable View.OnClickListener onClickListener) {
        this.f29564k = onClickListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29568p = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((ObservableField) obj, i12);
        }
        if (i11 == 1) {
            return h((ObservableField) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            i((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            d((AlarmSettingViewModel) obj);
        }
        return true;
    }

    private ActivityScheduleEditBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[5], (WeekdayPickerView) objArr[6], (Button) objArr[7], (TextView) objArr[1], (Toolbar) objArr[4]);
        this.f29568p = -1L;
        this.f29556a.setTag(null);
        this.f29557b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f29567o = relativeLayout;
        relativeLayout.setTag(null);
        this.f29561f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
