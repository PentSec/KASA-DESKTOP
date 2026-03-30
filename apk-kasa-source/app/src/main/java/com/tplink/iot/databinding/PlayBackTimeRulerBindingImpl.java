package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class PlayBackTimeRulerBindingImpl extends PlayBackTimeRulerBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38600o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38601p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f38602g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final TextView f38603i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f38604k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38601p = sparseIntArray;
        sparseIntArray.put(R.id.play_back_center_caribration, 4);
    }

    public PlayBackTimeRulerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f38600o, f38601p));
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38604k |= 512;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38604k |= 16;
        }
        return true;
    }

    private boolean j(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38604k |= 1;
        }
        return true;
    }

    private boolean l(ObservableField<List<ArrayList<int[]>>> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38604k |= 2;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38604k |= 4;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38604k |= 8;
        }
        return true;
    }

    private boolean p(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38604k |= 64;
        }
        return true;
    }

    private boolean q(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38604k |= 32;
        }
        return true;
    }

    private boolean s(ObservableField<Pair<ArrayList<int[]>, ArrayList<int[]>>> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38604k |= 256;
        }
        return true;
    }

    private boolean t(ObservableFloat observableFloat, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38604k |= 128;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.PlayBackTimeRulerBinding
    public void d(@Nullable f fVar) {
        this.f38598e = fVar;
    }

    @Override // com.tplink.iot.databinding.PlayBackTimeRulerBinding
    public void e(@Nullable TimeAxisLayout.b bVar) {
        this.f38599f = bVar;
        synchronized (this) {
            this.f38604k |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.timeChangedListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0101  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.PlayBackTimeRulerBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.PlayBackTimeRulerBinding
    public void f(@Nullable PlayBackControlViewModel playBackControlViewModel) {
        this.f38597d = playBackControlViewModel;
        synchronized (this) {
            this.f38604k |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38604k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38604k = 8192L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return j((ObservableInt) obj, i12);
            case 1:
                return l((ObservableField) obj, i12);
            case 2:
                return m((ObservableBoolean) obj, i12);
            case 3:
                return o((ObservableBoolean) obj, i12);
            case 4:
                return i((ObservableBoolean) obj, i12);
            case 5:
                return q((ObservableInt) obj, i12);
            case 6:
                return p((ObservableInt) obj, i12);
            case 7:
                return t((ObservableFloat) obj, i12);
            case 8:
                return s((ObservableField) obj, i12);
            case 9:
                return h((ObservableField) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            d((f) obj);
        } else if (208 == i11) {
            e((TimeAxisLayout.b) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            f((PlayBackControlViewModel) obj);
        }
        return true;
    }

    private PlayBackTimeRulerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 10, (ImageView) objArr[4], (TextView) objArr[2], (TimeAxisLayout) objArr[1]);
        this.f38604k = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f38602g = relativeLayout;
        relativeLayout.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.f38603i = textView;
        textView.setTag(null);
        this.f38595b.setTag(null);
        this.f38596c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
