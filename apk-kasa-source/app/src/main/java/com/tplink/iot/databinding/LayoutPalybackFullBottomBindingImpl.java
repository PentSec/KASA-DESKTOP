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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackVodViewModel;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutPalybackFullBottomBindingImpl extends LayoutPalybackFullBottomBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts I = null;

    @Nullable
    private static final SparseIntArray L;

    @Nullable
    private final View.OnClickListener A;

    @Nullable
    private final View.OnClickListener B;
    private long H;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final TextView f37645w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37646x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37647y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37648z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.play_back_toolbar, 9);
        sparseIntArray.put(R.id.play_back_center_caribration, 10);
    }

    public LayoutPalybackFullBottomBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, I, L));
    }

    private boolean A(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 16;
        }
        return true;
    }

    private boolean j(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 32;
        }
        return true;
    }

    private boolean l(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 2;
        }
        return true;
    }

    private boolean o(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 4;
        }
        return true;
    }

    private boolean p(ObservableField<List<ArrayList<int[]>>> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 128;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    private boolean t(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 512;
        }
        return true;
    }

    private boolean u(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 8192;
        }
        return true;
    }

    private boolean v(ObservableField<Pair<ArrayList<int[]>, ArrayList<int[]>>> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 256;
        }
        return true;
    }

    private boolean w(ObservableFloat observableFloat, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 64;
        }
        return true;
    }

    private boolean y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 8;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f37640p;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f37640p;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f37640p;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 4) {
            f fVar4 = this.f37640p;
            if (fVar4 != null) {
                fVar4.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 5) {
            return;
        }
        f fVar5 = this.f37640p;
        if (fVar5 != null) {
            fVar5.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutPalybackFullBottomBinding
    public void d(@Nullable PlayBackControlViewModel playBackControlViewModel) {
        this.f37643s = playBackControlViewModel;
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        notifyPropertyChanged(BR.playbackViewModel);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutPalybackFullBottomBinding
    public void e(@Nullable f fVar) {
        this.f37640p = fVar;
        synchronized (this) {
            this.H |= 16384;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015a  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 848
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutPalybackFullBottomBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.LayoutPalybackFullBottomBinding
    public void f(@Nullable TimeAxisLayout.b bVar) {
        this.f37644v = bVar;
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(BR.timeChangedListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutPalybackFullBottomBinding
    public void h(@Nullable PlaybackMainViewModel playbackMainViewModel) {
        this.f37642r = playbackMainViewModel;
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.videoPlayViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.H != 0;
        }
    }

    @Override // com.tplink.iot.databinding.LayoutPalybackFullBottomBinding
    public void i(@Nullable PlaybackVodViewModel playbackVodViewModel) {
        this.f37641q = playbackVodViewModel;
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        notifyPropertyChanged(BR.vodViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.H = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return s((ObservableBoolean) obj, i12);
            case 1:
                return m((ObservableBoolean) obj, i12);
            case 2:
                return o((ObservableInt) obj, i12);
            case 3:
                return y((ObservableBoolean) obj, i12);
            case 4:
                return A((ObservableField) obj, i12);
            case 5:
                return j((ObservableField) obj, i12);
            case 6:
                return x((ObservableBoolean) obj, i12);
            case 7:
                return q((ObservableBoolean) obj, i12);
            case 8:
                return v((ObservableField) obj, i12);
            case 9:
                return t((ObservableInt) obj, i12);
            case 10:
                return l((ObservableField) obj, i12);
            case 11:
                return w((ObservableFloat) obj, i12);
            case 12:
                return p((ObservableField) obj, i12);
            case 13:
                return u((ObservableInt) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            e((f) obj);
        } else if (208 == i11) {
            f((TimeAxisLayout.b) obj);
        } else if (216 == i11) {
            h((PlaybackMainViewModel) obj);
        } else if (228 == i11) {
            i((PlaybackVodViewModel) obj);
        } else {
            if (160 != i11) {
                return false;
            }
            d((PlayBackControlViewModel) obj);
        }
        return true;
    }

    private LayoutPalybackFullBottomBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 14, (ImageView) objArr[10], (TextView) objArr[7], (ConstraintLayout) objArr[0], (TimeAxisLayout) objArr[6], (RelativeLayout) objArr[9], (ImageView) objArr[3], (ImageView) objArr[1], (TextView) objArr[5], (TextView) objArr[4], (ImageView) objArr[2]);
        this.H = -1L;
        TextView textView = (TextView) objArr[8];
        this.f37645w = textView;
        textView.setTag(null);
        this.f37631b.setTag(null);
        this.f37632c.setTag(null);
        this.f37633d.setTag(null);
        this.f37635f.setTag(null);
        this.f37636g.setTag(null);
        this.f37637i.setTag(null);
        this.f37638k.setTag(null);
        this.f37639o.setTag(null);
        setRootTag(view);
        this.f37646x = new a(this, 4);
        this.f37647y = new a(this, 5);
        this.f37648z = new a(this, 1);
        this.A = new a(this, 2);
        this.B = new a(this, 3);
        invalidateAll();
    }
}
