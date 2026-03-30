package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.widget.timeaxis.ClipTimeAxisLayout;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackClipViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class DialogFragmentClipPlaybackBindingImpl extends DialogFragmentClipPlaybackBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30804v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30805w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30806p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30807q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30808r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f30809s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30805w = sparseIntArray;
        sparseIntArray.put(R.id.clip_hint, 6);
    }

    public DialogFragmentClipPlaybackBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f30804v, f30805w));
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= 2;
        }
        return true;
    }

    private boolean j(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean l(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= 16;
        }
        return true;
    }

    private boolean m(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean o(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= 1;
        }
        return true;
    }

    private boolean p(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= 512;
        }
        return true;
    }

    private boolean q(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= 8192;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= 64;
        }
        return true;
    }

    private boolean t(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= 4;
        }
        return true;
    }

    private boolean u(ObservableField<List<ArrayList<int[]>>> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= 8;
        }
        return true;
    }

    private boolean v(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= 32;
        }
        return true;
    }

    private boolean w(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= 256;
        }
        return true;
    }

    private boolean x(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= 128;
        }
        return true;
    }

    private boolean y(ObservableField<Pair<ArrayList<int[]>, ArrayList<int[]>>> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30809s |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f30802k;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f30802k;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.DialogFragmentClipPlaybackBinding
    public void d(@Nullable PlayBackClipViewModel playBackClipViewModel) {
        this.f30801i = playBackClipViewModel;
        synchronized (this) {
            this.f30809s |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(25);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.DialogFragmentClipPlaybackBinding
    public void e(@Nullable f fVar) {
        this.f30802k = fVar;
        synchronized (this) {
            this.f30809s |= 16384;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0152  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 685
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.DialogFragmentClipPlaybackBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.DialogFragmentClipPlaybackBinding
    public void f(@Nullable TimeAxisLayout.b bVar) {
        this.f30803o = bVar;
        synchronized (this) {
            this.f30809s |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.timeChangedListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.DialogFragmentClipPlaybackBinding
    public void h(@Nullable PlayBackControlViewModel playBackControlViewModel) {
        this.f30800g = playBackControlViewModel;
        synchronized (this) {
            this.f30809s |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30809s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30809s = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return o((ObservableField) obj, i12);
            case 1:
                return i((ObservableBoolean) obj, i12);
            case 2:
                return t((ObservableInt) obj, i12);
            case 3:
                return u((ObservableField) obj, i12);
            case 4:
                return l((ObservableInt) obj, i12);
            case 5:
                return v((ObservableBoolean) obj, i12);
            case 6:
                return s((ObservableBoolean) obj, i12);
            case 7:
                return x((ObservableInt) obj, i12);
            case 8:
                return w((ObservableInt) obj, i12);
            case 9:
                return p((ObservableInt) obj, i12);
            case 10:
                return m((ObservableField) obj, i12);
            case 11:
                return j((ObservableInt) obj, i12);
            case 12:
                return y((ObservableField) obj, i12);
            case 13:
                return q((ObservableField) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            e((f) obj);
        } else if (25 == i11) {
            d((PlayBackClipViewModel) obj);
        } else if (208 == i11) {
            f((TimeAxisLayout.b) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            h((PlayBackControlViewModel) obj);
        }
        return true;
    }

    private DialogFragmentClipPlaybackBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 14, (TextView) objArr[6], (ImageView) objArr[1], (ClipTimeAxisLayout) objArr[2], (Button) objArr[5], (TextView) objArr[3], (TextView) objArr[4]);
        this.f30809s = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30806p = linearLayout;
        linearLayout.setTag(null);
        this.f30795b.setTag(null);
        this.f30796c.setTag(null);
        this.f30797d.setTag(null);
        this.f30798e.setTag(null);
        this.f30799f.setTag(null);
        setRootTag(view);
        this.f30807q = new a(this, 1);
        this.f30808r = new a(this, 2);
        invalidateAll();
    }
}
