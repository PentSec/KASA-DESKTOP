package com.tplink.iot.widget.bottomsheet.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: BaseBottomSheetFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001c\b&\u0018\u0000 N*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004:\u00015B\u0007¢\u0006\u0004\bL\u0010MJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\u0012\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017J\u0012\u0010\u0018\u001a\u00020\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0019\u001a\u00020\u000bH\u0016J&\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\"\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010#\u001a\u00020\u0005H\u0016J\u0010\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0016J\b\u0010'\u001a\u00020\u000bH'J\b\u0010(\u001a\u00020\u0005H&J\u0012\u0010*\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010%H\u0016J\u0016\u0010,\u001a\u00020\u00052\f\u0010+\u001a\b\u0012\u0004\u0012\u00020%0$H\u0016J\n\u0010-\u001a\u0004\u0018\u00010\bH\u0016J\u000e\u00100\u001a\u00020\u00052\u0006\u0010/\u001a\u00020.J\b\u00101\u001a\u00020\u0005H\u0016J\b\u00102\u001a\u00020\u0005H\u0016J\n\u00104\u001a\u0004\u0018\u000103H\u0016R\u0018\u00107\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R*\u0010>\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010E\u001a\u0004\u0018\u00010%8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010K\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006O"}, d2 = {"Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "Lpf0/j;", "Pc", "Lc", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "options", "Jc", "", "spacedPx", "Rc", "topSpacedHeight", "Tc", "Uc", "Vc", "Wc", "Yc", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/app/Dialog;", "onCreateDialog", "getTheme", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onActivityCreated", "onDestroyView", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/widget/FrameLayout;", "getBehavior", "getLayoutId", "initView", "wrapperView", "customizeWrapperView", "behavior", "customBehavior", "getOptions", "Landroidx/fragment/app/FragmentManager;", "fm", "showSingle", "dismissAllowingStateLoss", "dismiss", "", "getTagName", "a", "Landroidx/databinding/ViewDataBinding;", "_binding", "b", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "getMBehavior", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "setMBehavior", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "mBehavior", "c", "Landroid/widget/FrameLayout;", "getMWrapperView", "()Landroid/widget/FrameLayout;", "setMWrapperView", "(Landroid/widget/FrameLayout;)V", "mWrapperView", "d", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "mOptions", "getMBinding", "()Landroidx/databinding/ViewDataBinding;", "mBinding", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class BaseBottomSheetFragment<VDB extends ViewDataBinding> extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private VDB _binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private BottomSheetBehavior<FrameLayout> mBehavior;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FrameLayout mWrapperView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private BottomSheetOptions mOptions;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f62857e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BaseBottomSheetFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0006\u001a\u00028\u0001\"\f\b\u0001\u0010\u0003*\u0006\u0012\u0002\b\u00030\u0002*\u00028\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment$a;", "", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "options", "a", "(Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;)Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final <T extends BaseBottomSheetFragment<?>> T a(T t11, BottomSheetOptions options) {
            j.h(t11, "<this>");
            j.h(options, "options");
            Bundle arguments = t11.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putAll(options.toBundle());
            t11.setArguments(arguments);
            return t11;
        }

        private Companion() {
        }
    }

    private final void Jc(BottomSheetOptions bottomSheetOptions) {
        if (bottomSheetOptions == null) {
            return;
        }
        setCancelable(bottomSheetOptions.getCancelable());
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setHideable(bottomSheetOptions.getHideable());
            bottomSheetBehavior.setSkipCollapsed(bottomSheetOptions.getSkipCollapsed());
            bottomSheetBehavior.setDraggable(bottomSheetOptions.getDraggable());
        }
        if (bottomSheetOptions.getTopSpacedPixels() != 0) {
            Rc(bottomSheetOptions.getTopSpacedPixels());
        } else if (bottomSheetOptions.getFullscreen()) {
            Vc();
        }
    }

    private final void Lc() {
        if (this.mBehavior == null && getShowsDialog()) {
            Dialog dialog = getDialog();
            BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
            this.mBehavior = bottomSheetDialog != null ? bottomSheetDialog.getBehavior() : null;
        }
    }

    private final void Pc() {
        if (this.mWrapperView != null) {
            return;
        }
        FrameLayout frameLayout = null;
        if (getShowsDialog()) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                frameLayout = (FrameLayout) dialog.findViewById(R.id.design_bottom_sheet);
            }
        } else {
            View view = getView();
            ViewParent parent = view != null ? view.getParent() : null;
            if (parent instanceof FrameLayout) {
                frameLayout = (FrameLayout) parent;
            }
        }
        this.mWrapperView = frameLayout;
    }

    private final void Rc(int i11) {
        int i12 = getResources().getDisplayMetrics().heightPixels - i11;
        if (getShowsDialog()) {
            Tc(i12);
        } else {
            Uc(i12);
        }
    }

    private final void Tc(int i11) {
        FrameLayout frameLayout = this.mWrapperView;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = i11;
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setPeekHeight(i11);
            bottomSheetBehavior.setHideable(false);
        }
    }

    private final void Uc(int i11) {
        View view = getView();
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = i11;
    }

    private final void Vc() {
        if (getShowsDialog()) {
            Wc();
        } else {
            Yc();
        }
    }

    private final void Wc() {
        FrameLayout frameLayout = this.mWrapperView;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = -1;
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
    }

    private final void Yc() {
        View view = getView();
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = -1;
    }

    public void _$_clearFindViewByIdCache() {
        this.f62857e.clear();
    }

    public void customBehavior(BottomSheetBehavior<FrameLayout> behavior) {
        j.h(behavior, "behavior");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        try {
            super.dismissAllowingStateLoss();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public BottomSheetBehavior<FrameLayout> getBehavior() {
        return this.mBehavior;
    }

    @LayoutRes
    public abstract int getLayoutId();

    /* JADX INFO: Access modifiers changed from: protected */
    public final VDB getMBinding() {
        VDB vdb = this._binding;
        j.e(vdb);
        return vdb;
    }

    /* JADX INFO: renamed from: getOptions, reason: from getter */
    public BottomSheetOptions getMOptions() {
        return this.mOptions;
    }

    public String getTagName() {
        return m.b(getClass()).b();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        BottomSheetOptions mOptions = getMOptions();
        if (mOptions == null) {
            return R.style.CustomBottomSheetDialog;
        }
        if (mOptions.getNoDim() && mOptions.getTopRoundCorner()) {
            return 2132017509;
        }
        if (mOptions.getNoDim()) {
            return 2132017508;
        }
        return mOptions.getTopRoundCorner() ? R.style.CustomBottomSheetDialog_RoundCorner : R.style.CustomBottomSheetDialog;
    }

    public abstract void initView();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Pc();
        Lc();
        Jc(getMOptions());
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            customBehavior(bottomSheetBehavior);
        }
        customizeWrapperView(this.mWrapperView);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mOptions = BottomSheetOptions.INSTANCE.a(getArguments());
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        this.mBehavior = bottomSheetDialog.getBehavior();
        return bottomSheetDialog;
    }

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
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        getMBinding().setLifecycleOwner(getViewLifecycleOwner());
        initView();
    }

    public final void showSingle(FragmentManager fm2) {
        j.h(fm2, "fm");
        String tagName = getTagName();
        if (isVisible()) {
            return;
        }
        Fragment fragmentFindFragmentByTag = fm2.findFragmentByTag(tagName);
        BaseBottomSheetFragment baseBottomSheetFragment = fragmentFindFragmentByTag instanceof BaseBottomSheetFragment ? (BaseBottomSheetFragment) fragmentFindFragmentByTag : null;
        if (baseBottomSheetFragment == null) {
            show(fm2, tagName);
        } else if (baseBottomSheetFragment.isAdded()) {
            fm2.beginTransaction().show(baseBottomSheetFragment).commit();
        } else {
            baseBottomSheetFragment.show(fm2, tagName);
        }
    }

    public void customizeWrapperView(FrameLayout frameLayout) {
    }
}
