package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.calendar.WeekdayView;
import com.tplink.libbaseui.base.widget.calendar.a;
import com.tplink.libbaseui.base.widget.calendar.scrollCalendar.ScrollCalendar;
import java.util.Calendar;
import java.util.List;
import r00.b;
import r00.c;

/* JADX INFO: loaded from: classes4.dex */
public class PlayBackDateSelectorBindingImpl extends PlayBackDateSelectorBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38582i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38583k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ScrollView f38584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38585g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38583k = sparseIntArray;
        sparseIntArray.put(R.id.widget_scroll_calendar_weekday, 2);
    }

    public PlayBackDateSelectorBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f38582i, f38583k));
    }

    private boolean h(ObservableField<a> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38585g |= 2;
        }
        return true;
    }

    private boolean i(ObservableField<Calendar> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38585g |= 4;
        }
        return true;
    }

    private boolean j(ObservableField<List<a>> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38585g |= 8;
        }
        return true;
    }

    private boolean l(ObservableField<a> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38585g |= 16;
        }
        return true;
    }

    private boolean m(ObservableField<a> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38585g |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.PlayBackDateSelectorBinding
    public void d(@Nullable b bVar) {
        this.f38579c = bVar;
        synchronized (this) {
            this.f38585g |= 128;
        }
        notifyPropertyChanged(BR.monthDateClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.PlayBackDateSelectorBinding
    public void e(@Nullable c cVar) {
        this.f38581e = cVar;
        synchronized (this) {
            this.f38585g |= 32;
        }
        notifyPropertyChanged(BR.monthSelectedListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009e  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.PlayBackDateSelectorBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.PlayBackDateSelectorBinding
    public void f(@Nullable PlayBackControlViewModel playBackControlViewModel) {
        this.f38580d = playBackControlViewModel;
        synchronized (this) {
            this.f38585g |= 64;
        }
        notifyPropertyChanged(BR.playbackViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38585g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38585g = 256L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return m((ObservableField) obj, i12);
        }
        if (i11 == 1) {
            return h((ObservableField) obj, i12);
        }
        if (i11 == 2) {
            return i((ObservableField) obj, i12);
        }
        if (i11 == 3) {
            return j((ObservableField) obj, i12);
        }
        if (i11 != 4) {
            return false;
        }
        return l((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (144 == i11) {
            e((c) obj);
        } else if (160 == i11) {
            f((PlayBackControlViewModel) obj);
        } else {
            if (143 != i11) {
                return false;
            }
            d((b) obj);
        }
        return true;
    }

    private PlayBackDateSelectorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (ScrollCalendar) objArr[1], (WeekdayView) objArr[2]);
        this.f38585g = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f38584f = scrollView;
        scrollView.setTag(null);
        this.f38577a.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
