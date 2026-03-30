package com.tplink.libbaseui.base.view.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.libbaseui.base.view.bottomsheet.MVVMBottomSheetFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: MVVMBottomSheetFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u001f\u0010 J&\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\u0010H'J\b\u0010\u0012\u001a\u00020\rH&J\u0014\u0010\u0015\u001a\u00020\r2\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/libbaseui/base/view/bottomsheet/MVVMBottomSheetFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "Lpf0/j;", "onViewCreated", "onDestroyView", "", "getLayoutId", "initView", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "Lc", "Landroid/widget/FrameLayout;", "bottomSheet", "Pc", "a", "Landroidx/databinding/ViewDataBinding;", "_binding", "getMBinding", "()Landroidx/databinding/ViewDataBinding;", "mBinding", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class MVVMBottomSheetFragment<VDB extends ViewDataBinding> extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private VDB _binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f64323b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rc(View view, MVVMBottomSheetFragment this$0) {
        j.h(view, "$view");
        j.h(this$0, "this$0");
        ViewParent parent = view.getParent();
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout != null) {
            this$0.Pc(frameLayout);
        }
    }

    public void Lc(BottomSheetBehavior<?> behavior) {
        j.h(behavior, "behavior");
        behavior.setSkipCollapsed(true);
        behavior.setState(3);
    }

    public void Pc(FrameLayout bottomSheet) {
        j.h(bottomSheet, "bottomSheet");
        bottomSheet.setBackgroundColor(0);
    }

    public void _$_clearFindViewByIdCache() {
        this.f64323b.clear();
    }

    @LayoutRes
    public abstract int getLayoutId();

    protected final VDB getMBinding() {
        VDB vdb = this._binding;
        j.e(vdb);
        return vdb;
    }

    public abstract void initView();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        this._binding = (VDB) DataBindingUtil.inflate(inflater, getLayoutId(), container, false);
        return getMBinding().getRoot();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        BottomSheetBehavior<FrameLayout> behavior;
        Window window;
        j.h(view, "view");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(rz.j.CustomBottomSheetDialogAnimation);
        }
        Dialog dialog2 = getDialog();
        BottomSheetDialog bottomSheetDialog = dialog2 instanceof BottomSheetDialog ? (BottomSheetDialog) dialog2 : null;
        if (bottomSheetDialog != null && (behavior = bottomSheetDialog.getBehavior()) != null) {
            Lc(behavior);
        }
        view.post(new Runnable() { // from class: p00.e
            @Override // java.lang.Runnable
            public final void run() {
                MVVMBottomSheetFragment.Rc(view, this);
            }
        });
        initView();
    }
}
