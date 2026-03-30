package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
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
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.LensMaskViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.AdvancedSettingViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.DiagnoseSettingViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.LdcSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAdvancedSettingNewIpcBindingImpl extends ActivityAdvancedSettingNewIpcBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts W = null;

    @Nullable
    private static final SparseIntArray X;

    @NonNull
    private final RelativeLayout I;

    @NonNull
    private final View L;

    @NonNull
    private final LinearLayout M;
    private long P;
    private long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        X = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 17);
        sparseIntArray.put(R.id.title, 18);
    }

    public ActivityAdvancedSettingNewIpcBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, W, X));
    }

    private boolean A(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 8;
        }
        return true;
    }

    private boolean B(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 8192;
        }
        return true;
    }

    private boolean F(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        return true;
    }

    private boolean G(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 16777216;
        }
        return true;
    }

    private boolean I(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean K(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 2;
        }
        return true;
    }

    private boolean L(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean N(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 16;
        }
        return true;
    }

    private boolean O(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 16384;
        }
        return true;
    }

    private boolean Q(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 1;
        }
        return true;
    }

    private boolean R(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 32;
        }
        return true;
    }

    private boolean S(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean W(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean l(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean m(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return true;
    }

    private boolean o(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        return true;
    }

    private boolean p(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 4;
        }
        return true;
    }

    private boolean q(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean s(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean u(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 512;
        }
        return true;
    }

    private boolean v(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 8388608;
        }
        return true;
    }

    private boolean w(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 64;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 128;
        }
        return true;
    }

    private boolean y(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 256;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAdvancedSettingNewIpcBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.H = onClickListener;
        synchronized (this) {
            this.P |= 33554432;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAdvancedSettingNewIpcBinding
    public void e(@Nullable CloudTerraceControlViewModel cloudTerraceControlViewModel) {
        this.f25430y = cloudTerraceControlViewModel;
        synchronized (this) {
            this.P |= 67108864;
        }
        notifyPropertyChanged(27);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x04e6 A[PHI: r2
  0x04e6: PHI (r2v34 long) = (r2v33 long), (r2v36 long) binds: [B:334:0x04c0, B:347:0x04e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x079a  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x07d2  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x084c  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:572:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c9  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 2236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityAdvancedSettingNewIpcBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ActivityAdvancedSettingNewIpcBinding
    public void f(@Nullable DiagnoseSettingViewModel diagnoseSettingViewModel) {
        this.B = diagnoseSettingViewModel;
        synchronized (this) {
            this.P |= 1073741824;
        }
        notifyPropertyChanged(39);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAdvancedSettingNewIpcBinding
    public void h(@Nullable LdcSettingViewModel ldcSettingViewModel) {
        this.A = ldcSettingViewModel;
        synchronized (this) {
            this.P |= 134217728;
        }
        notifyPropertyChanged(117);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.P == 0 && this.Q == 0) {
                return false;
            }
            return true;
        }
    }

    @Override // com.tplink.iot.databinding.ActivityAdvancedSettingNewIpcBinding
    public void i(@Nullable LensMaskViewModel lensMaskViewModel) {
        this.f25431z = lensMaskViewModel;
        synchronized (this) {
            this.P |= 268435456;
        }
        notifyPropertyChanged(119);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.P = 2147483648L;
            this.Q = 0L;
        }
        requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAdvancedSettingNewIpcBinding
    public void j(@Nullable AdvancedSettingViewModel advancedSettingViewModel) {
        this.f25429x = advancedSettingViewModel;
        synchronized (this) {
            this.P |= 536870912;
        }
        notifyPropertyChanged(BR.settingVM);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return Q((ObservableField) obj, i12);
            case 1:
                return K((ObservableBoolean) obj, i12);
            case 2:
                return p((MutableLiveData) obj, i12);
            case 3:
                return A((ObservableBoolean) obj, i12);
            case 4:
                return N((ObservableField) obj, i12);
            case 5:
                return R((ObservableBoolean) obj, i12);
            case 6:
                return w((ObservableBoolean) obj, i12);
            case 7:
                return x((ObservableBoolean) obj, i12);
            case 8:
                return y((ObservableField) obj, i12);
            case 9:
                return u((ObservableField) obj, i12);
            case 10:
                return S((ObservableBoolean) obj, i12);
            case 11:
                return t((ObservableBoolean) obj, i12);
            case 12:
                return s((MutableLiveData) obj, i12);
            case 13:
                return B((ObservableBoolean) obj, i12);
            case 14:
                return O((ObservableBoolean) obj, i12);
            case 15:
                return W((ObservableField) obj, i12);
            case 16:
                return L((ObservableBoolean) obj, i12);
            case 17:
                return I((ObservableBoolean) obj, i12);
            case 18:
                return l((MutableLiveData) obj, i12);
            case 19:
                return q((MutableLiveData) obj, i12);
            case 20:
                return m((MutableLiveData) obj, i12);
            case 21:
                return F((ObservableBoolean) obj, i12);
            case 22:
                return o((MutableLiveData) obj, i12);
            case 23:
                return v((ObservableBoolean) obj, i12);
            case 24:
                return G((ObservableField) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else if (27 == i11) {
            e((CloudTerraceControlViewModel) obj);
        } else if (117 == i11) {
            h((LdcSettingViewModel) obj);
        } else if (119 == i11) {
            i((LensMaskViewModel) obj);
        } else if (183 == i11) {
            j((AdvancedSettingViewModel) obj);
        } else {
            if (39 != i11) {
                return false;
            }
            f((DiagnoseSettingViewModel) obj);
        }
        return true;
    }

    private ActivityAdvancedSettingNewIpcBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 25, (RelativeLayout) objArr[14], (TextView) objArr[15], (CameraLoadingView) objArr[16], (ItemSettingLayout) objArr[12], (ItemSettingLayout) objArr[8], (ItemSettingLayout) objArr[7], (ItemSettingLayout) objArr[9], (ItemSettingLayout) objArr[2], (ItemSettingLayout) objArr[4], (ItemSettingLayout) objArr[11], (ItemSettingLayout) objArr[5], (ItemSettingLayout) objArr[1], (ItemSettingLayout) objArr[3], (TextView) objArr[18], (Toolbar) objArr[17], (ItemSettingLayout) objArr[6]);
        this.P = -1L;
        this.Q = -1L;
        this.f25413a.setTag(null);
        this.f25414b.setTag(null);
        this.f25415c.setTag(null);
        this.f25416d.setTag(null);
        this.f25417e.setTag(null);
        this.f25418f.setTag(null);
        this.f25419g.setTag(null);
        this.f25420i.setTag(null);
        this.f25421k.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.I = relativeLayout;
        relativeLayout.setTag(null);
        View view2 = (View) objArr[10];
        this.L = view2;
        view2.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[13];
        this.M = linearLayout;
        linearLayout.setTag(null);
        this.f25422o.setTag(null);
        this.f25423p.setTag(null);
        this.f25424q.setTag(null);
        this.f25425r.setTag(null);
        this.f25428w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
