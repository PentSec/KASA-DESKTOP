package com.tplink.iot.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.viewmodel.ipcamera.play.g1;
import vv.b;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ItemCameraCloudTerracePositionInfoBindingImpl extends ItemCameraCloudTerracePositionInfoBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36159x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36160y = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f36161k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ImageView f36162o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ImageView f36163p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final TextView f36164q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f36165r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f36166s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a f36167v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f36168w;

    public static class a implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View.OnLongClickListener f36169a;

        public a a(View.OnLongClickListener onLongClickListener) {
            this.f36169a = onLongClickListener;
            if (onLongClickListener == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return this.f36169a.onLongClick(view);
        }
    }

    public ItemCameraCloudTerracePositionInfoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f36159x, f36160y));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36168w |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            Integer num = this.f36153c;
            g1 g1Var = this.f36155e;
            String str = this.f36152b;
            if (g1Var != null) {
                g1Var.a(str, num);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        g1 g1Var2 = this.f36156f;
        Integer num2 = this.f36153c;
        String str2 = this.f36152b;
        if (g1Var2 != null) {
            g1Var2.a(str2, num2);
        }
    }

    public void e(@Nullable g1 g1Var) {
        this.f36156f = g1Var;
        synchronized (this) {
            this.f36168w |= 64;
        }
        notifyPropertyChanged(34);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        boolean z11;
        synchronized (this) {
            j11 = this.f36168w;
            this.f36168w = 0L;
        }
        LiveData<Boolean> liveData = this.f36158i;
        View.OnLongClickListener onLongClickListener = this.f36157g;
        String str = this.f36152b;
        Object obj = this.f36154d;
        long j12 = 259 & j11;
        a aVarA = null;
        if (j12 != 0) {
            Boolean value = liveData != null ? liveData.getValue() : null;
            if (onLongClickListener != null) {
                a aVar = this.f36167v;
                if (aVar == null) {
                    aVar = new a();
                    this.f36167v = aVar;
                }
                aVarA = aVar.a(onLongClickListener);
            }
            zSafeUnbox = ViewDataBinding.safeUnbox(value);
            z11 = !zSafeUnbox;
        } else {
            zSafeUnbox = false;
            z11 = false;
        }
        long j13 = 272 & j11;
        boolean z12 = j13 != 0 ? !TextUtils.isEmpty(str) : false;
        long j14 = 288 & j11;
        if ((256 & j11) != 0) {
            this.f36162o.setOnClickListener(this.f36166s);
            this.f36163p.setOnClickListener(this.f36165r);
        }
        if (j14 != 0) {
            b.O(this.f36162o, obj);
        }
        if (j12 != 0) {
            ViewBindingAdapter.setOnLongClick(this.f36162o, aVarA, z11);
        }
        if ((j11 & 257) != 0) {
            b.f0(this.f36163p, zSafeUnbox);
        }
        if (j13 != 0) {
            TextViewBindingAdapter.setText(this.f36164q, str);
            b.f0(this.f36164q, z12);
        }
    }

    public void f(@Nullable Object obj) {
        this.f36154d = obj;
        synchronized (this) {
            this.f36168w |= 32;
        }
        notifyPropertyChanged(50);
        super.requestRebind();
    }

    public void h(@Nullable g1 g1Var) {
        this.f36155e = g1Var;
        synchronized (this) {
            this.f36168w |= 8;
        }
        notifyPropertyChanged(56);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36168w != 0;
        }
    }

    public void i(@Nullable Integer num) {
        this.f36153c = num;
        synchronized (this) {
            this.f36168w |= 128;
        }
        notifyPropertyChanged(59);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36168w = 256L;
        }
        requestRebind();
    }

    public void j(@Nullable LiveData<Boolean> liveData) {
        updateLiveDataRegistration(0, liveData);
        this.f36158i = liveData;
        synchronized (this) {
            this.f36168w |= 1;
        }
        notifyPropertyChanged(60);
        super.requestRebind();
    }

    public void l(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f36157g = onLongClickListener;
        synchronized (this) {
            this.f36168w |= 2;
        }
        notifyPropertyChanged(BR.longClickListener);
        super.requestRebind();
    }

    public void m(@Nullable String str) {
        this.f36152b = str;
        synchronized (this) {
            this.f36168w |= 16;
        }
        notifyPropertyChanged(BR.name);
        super.requestRebind();
    }

    public void o(@Nullable Integer num) {
        this.f36151a = num;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (60 == i11) {
            j((LiveData) obj);
        } else if (130 == i11) {
            l((View.OnLongClickListener) obj);
        } else if (161 == i11) {
            o((Integer) obj);
        } else if (56 == i11) {
            h((g1) obj);
        } else if (147 == i11) {
            m((String) obj);
        } else if (50 == i11) {
            f(obj);
        } else if (34 == i11) {
            e((g1) obj);
        } else {
            if (59 != i11) {
                return false;
            }
            i((Integer) obj);
        }
        return true;
    }

    private ItemCameraCloudTerracePositionInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1);
        this.f36168w = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f36161k = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.f36162o = imageView;
        imageView.setTag(null);
        ImageView imageView2 = (ImageView) objArr[2];
        this.f36163p = imageView2;
        imageView2.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.f36164q = textView;
        textView.setTag(null);
        setRootTag(view);
        this.f36165r = new wr.a(this, 2);
        this.f36166s = new wr.a(this, 1);
        invalidateAll();
    }
}
