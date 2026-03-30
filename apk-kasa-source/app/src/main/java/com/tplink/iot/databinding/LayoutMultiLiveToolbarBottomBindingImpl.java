package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutMultiLiveToolbarBottomBindingImpl extends LayoutMultiLiveToolbarBottomBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Q = null;

    @Nullable
    private static final SparseIntArray W;

    @Nullable
    private final View.OnClickListener A;

    @Nullable
    private final View.OnClickListener B;

    @Nullable
    private final View.OnClickListener H;

    @Nullable
    private final View.OnClickListener I;

    @Nullable
    private final View.OnClickListener L;

    @Nullable
    private final View.OnClickListener M;
    private long P;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f37623y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37624z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.guideline_1, 8);
        sparseIntArray.put(R.id.guideline_2, 9);
        sparseIntArray.put(R.id.guideline_3, 10);
        sparseIntArray.put(R.id.guideline_4, 11);
        sparseIntArray.put(R.id.guideline_5, 12);
        sparseIntArray.put(R.id.guideline_6, 13);
    }

    public LayoutMultiLiveToolbarBottomBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, Q, W));
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 16;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 64;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 256;
        }
        return true;
    }

    private boolean m(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 32;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 512;
        }
        return true;
    }

    private boolean p(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 1;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 8;
        }
        return true;
    }

    private boolean s(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 4;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 2;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 128;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        switch (i11) {
            case 1:
                f fVar = this.f37619s;
                if (fVar != null) {
                    fVar.onClick(view);
                }
                break;
            case 2:
                f fVar2 = this.f37619s;
                if (fVar2 != null) {
                    fVar2.onClick(view);
                }
                break;
            case 3:
                f fVar3 = this.f37619s;
                if (fVar3 != null) {
                    fVar3.onClick(view);
                }
                break;
            case 4:
                f fVar4 = this.f37619s;
                if (fVar4 != null) {
                    fVar4.onClick(view);
                }
                break;
            case 5:
                f fVar5 = this.f37619s;
                if (fVar5 != null) {
                    fVar5.onClick(view);
                }
                break;
            case 6:
                f fVar6 = this.f37619s;
                if (fVar6 != null) {
                    fVar6.onClick(view);
                }
                break;
            case 7:
                f fVar7 = this.f37619s;
                if (fVar7 != null) {
                    fVar7.onClick(view);
                }
                break;
        }
    }

    @Override // com.tplink.iot.databinding.LayoutMultiLiveToolbarBottomBinding
    public void d(@Nullable MultiLiveVideoViewModel multiLiveVideoViewModel) {
        this.f37621w = multiLiveVideoViewModel;
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.multiVM);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutMultiLiveToolbarBottomBinding
    public void e(@Nullable VideoPlayViewModel videoPlayViewModel) {
        this.f37620v = videoPlayViewModel;
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(BR.playVM);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012f  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 957
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutMultiLiveToolbarBottomBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.LayoutMultiLiveToolbarBottomBinding
    public void f(@Nullable f fVar) {
        this.f37619s = fVar;
        synchronized (this) {
            this.P |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutMultiLiveToolbarBottomBinding
    public void h(@Nullable TalkViewModel talkViewModel) {
        this.f37622x = talkViewModel;
        synchronized (this) {
            this.P |= 8192;
        }
        notifyPropertyChanged(BR.talkVM);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.P != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.P = 16384L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return p((ObservableBoolean) obj, i12);
            case 1:
                return t((ObservableBoolean) obj, i12);
            case 2:
                return s((ObservableInt) obj, i12);
            case 3:
                return q((ObservableBoolean) obj, i12);
            case 4:
                return i((ObservableBoolean) obj, i12);
            case 5:
                return m((ObservableField) obj, i12);
            case 6:
                return j((ObservableBoolean) obj, i12);
            case 7:
                return u((ObservableBoolean) obj, i12);
            case 8:
                return l((ObservableBoolean) obj, i12);
            case 9:
                return o((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (159 == i11) {
            e((VideoPlayViewModel) obj);
        } else if (163 == i11) {
            f((f) obj);
        } else if (146 == i11) {
            d((MultiLiveVideoViewModel) obj);
        } else {
            if (204 != i11) {
                return false;
            }
            h((TalkViewModel) obj);
        }
        return true;
    }

    private LayoutMultiLiveToolbarBottomBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 10, (Guideline) objArr[8], (Guideline) objArr[9], (Guideline) objArr[10], (Guideline) objArr[11], (Guideline) objArr[12], (Guideline) objArr[13], (TextView) objArr[5], (ImageView) objArr[7], (ImageView) objArr[3], (ImageView) objArr[2], (ImageView) objArr[6], (ImageView) objArr[4], (ImageView) objArr[1]);
        this.P = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f37623y = constraintLayout;
        constraintLayout.setTag(null);
        this.f37612g.setTag(null);
        this.f37613i.setTag(null);
        this.f37614k.setTag(null);
        this.f37615o.setTag(null);
        this.f37616p.setTag(null);
        this.f37617q.setTag(null);
        this.f37618r.setTag(null);
        setRootTag(view);
        this.f37624z = new a(this, 1);
        this.A = new a(this, 5);
        this.B = new a(this, 6);
        this.H = new a(this, 2);
        this.I = new a(this, 7);
        this.L = new a(this, 3);
        this.M = new a(this, 4);
        invalidateAll();
    }
}
