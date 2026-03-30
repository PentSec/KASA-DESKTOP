package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.calendar.WeekdayView;
import com.tplink.libbaseui.base.widget.calendar.scrollCalendar.ScrollCalendar;
import java.util.Calendar;
import java.util.List;
import r00.b;
import r00.c;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutPlayBackFullscreenCalendarBindingImpl extends LayoutPlayBackFullscreenCalendarBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37659w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37660x;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37661p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37662q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37663r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37664s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f37665v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37660x = sparseIntArray;
        sparseIntArray.put(R.id.widget_scroll_calendar_weekday, 6);
    }

    public LayoutPlayBackFullscreenCalendarBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f37659w, f37660x));
    }

    private boolean i(ObservableField<com.tplink.libbaseui.base.widget.calendar.a> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37665v |= 128;
        }
        return true;
    }

    private boolean j(ObservableField<Calendar> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37665v |= 16;
        }
        return true;
    }

    private boolean l(ObservableField<List<com.tplink.libbaseui.base.widget.calendar.a>> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37665v |= 64;
        }
        return true;
    }

    private boolean m(ObservableField<com.tplink.libbaseui.base.widget.calendar.a> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37665v |= 4;
        }
        return true;
    }

    private boolean o(ObservableField<com.tplink.libbaseui.base.widget.calendar.a> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37665v |= 32;
        }
        return true;
    }

    private boolean p(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37665v |= 2;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37665v |= 8;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37665v |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f37655g;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f37655g;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        f fVar3 = this.f37655g;
        if (fVar3 != null) {
            fVar3.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutPlayBackFullscreenCalendarBinding
    public void d(@Nullable b bVar) {
        this.f37656i = bVar;
        synchronized (this) {
            this.f37665v |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(BR.monthDateClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutPlayBackFullscreenCalendarBinding
    public void e(@Nullable c cVar) {
        this.f37658o = cVar;
        synchronized (this) {
            this.f37665v |= 256;
        }
        notifyPropertyChanged(BR.monthSelectedListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2 A[PHI: r2
  0x00c2: PHI (r2v4 long) = (r2v3 long), (r2v6 long) binds: [B:47:0x009c, B:60:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0135  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutPlayBackFullscreenCalendarBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.LayoutPlayBackFullscreenCalendarBinding
    public void f(@Nullable f fVar) {
        this.f37655g = fVar;
        synchronized (this) {
            this.f37665v |= 512;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutPlayBackFullscreenCalendarBinding
    public void h(@Nullable PlayBackControlViewModel playBackControlViewModel) {
        this.f37657k = playBackControlViewModel;
        synchronized (this) {
            this.f37665v |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37665v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37665v = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return s((ObservableBoolean) obj, i12);
            case 1:
                return p((ObservableField) obj, i12);
            case 2:
                return m((ObservableField) obj, i12);
            case 3:
                return q((ObservableBoolean) obj, i12);
            case 4:
                return j((ObservableField) obj, i12);
            case 5:
                return o((ObservableField) obj, i12);
            case 6:
                return l((ObservableField) obj, i12);
            case 7:
                return i((ObservableField) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (144 == i11) {
            e((c) obj);
        } else if (163 == i11) {
            f((f) obj);
        } else if (143 == i11) {
            d((b) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            h((PlayBackControlViewModel) obj);
        }
        return true;
    }

    private LayoutPlayBackFullscreenCalendarBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 8, (TextView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[3], (TextView) objArr[4], (ScrollCalendar) objArr[5], (WeekdayView) objArr[6]);
        this.f37665v = -1L;
        this.f37649a.setTag(null);
        this.f37650b.setTag(null);
        this.f37651c.setTag(null);
        this.f37652d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37661p = linearLayout;
        linearLayout.setTag(null);
        this.f37653e.setTag(null);
        setRootTag(view);
        this.f37662q = new a(this, 3);
        this.f37663r = new a(this, 1);
        this.f37664s = new a(this, 2);
        invalidateAll();
    }
}
