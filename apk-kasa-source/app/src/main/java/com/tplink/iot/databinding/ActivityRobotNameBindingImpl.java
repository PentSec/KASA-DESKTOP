package com.tplink.iot.databinding;

import android.text.TextWatcher;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotNameBindingImpl extends ActivityRobotNameBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29306k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29307o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InverseBindingListener f29309g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f29310i;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(ActivityRobotNameBindingImpl.this.f29301a);
            ObservableField<String> observableField = ActivityRobotNameBindingImpl.this.f29305e;
            if (observableField != null) {
                observableField.set(textString);
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29307o = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 2);
        sparseIntArray.put(R.id.layout_delete, 3);
    }

    public ActivityRobotNameBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f29306k, f29307o));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29310i |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotNameBinding
    public void d(@Nullable ObservableField<String> observableField) {
        updateRegistration(0, observableField);
        this.f29305e = observableField;
        synchronized (this) {
            this.f29310i |= 1;
        }
        notifyPropertyChanged(BR.name);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotNameBinding
    public void e(@Nullable TextWatcher textWatcher) {
        this.f29304d = textWatcher;
        synchronized (this) {
            this.f29310i |= 2;
        }
        notifyPropertyChanged(BR.textWatcher);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29310i;
            this.f29310i = 0L;
        }
        TextWatcher textWatcher = this.f29304d;
        ObservableField<String> observableField = this.f29305e;
        long j12 = 6 & j11;
        long j13 = 5 & j11;
        String str = (j13 == 0 || observableField == null) ? null : observableField.get();
        if (j13 != 0) {
            TextViewBindingAdapter.setText(this.f29301a, str);
        }
        if (j12 != 0) {
            this.f29301a.addTextChangedListener(textWatcher);
        }
        if ((j11 & 4) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.f29301a, null, null, null, this.f29309g);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29310i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29310i = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (207 == i11) {
            e((TextWatcher) obj);
        } else {
            if (147 != i11) {
                return false;
            }
            d((ObservableField) obj);
        }
        return true;
    }

    private ActivityRobotNameBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (AppCompatEditText) objArr[1], (FrameLayout) objArr[3], (ToolBar) objArr[2]);
        this.f29309g = new a();
        this.f29310i = -1L;
        this.f29301a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f29308f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
