package com.tplink.iot.widget.bottomsheet.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import pf0.j;
import yf0.a;

/* JADX INFO: compiled from: BaseBottomSheetDialog.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 P*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004:\u0001QB\u0007¢\u0006\u0004\bN\u0010OJ\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0006\u001a\u00020\u0005H\u0004J\u0010\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0018H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001b\u001a\u00020\fH'J\b\u0010\u001c\u001a\u00020\tH&J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0016J\u0016\u0010!\u001a\u00020\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u0018H\u0016J\b\u0010\"\u001a\u00020\u0007H\u0016J\u001c\u0010%\u001a\u00020\t2\u000e\b\u0004\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0#H\u0084\bø\u0001\u0000J\u000e\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020&J\n\u0010*\u001a\u0004\u0018\u00010)H\u0016R\"\u0010+\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160\u00188\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0004\u0018\u00010\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010?\u001a\u00020=2\u0006\u0010>\u001a\u00020=8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR \u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0018\u0010M\u001a\u00020\f*\u00020\f8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bK\u0010L\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006R"}, d2 = {"Lcom/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "dialog", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "options", "Lpf0/j;", "customizeByOptions", "markOnViewCreated", "", "spacedPx", "makeTopSpaced", "matchFullscreen", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/app/Dialog;", "onCreateDialog", "getTheme", "Landroid/widget/FrameLayout;", "findBottomSheetWrapperView", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "getBehavior", "getWrapperView", "getLayoutId", "initView", "customizeDialog", "wrapperView", "customizeWrapperView", "behavior", "customBehavior", "getOptions", "Lkotlin/Function0;", "action", "executeOrPostViewRunnable", "Landroidx/fragment/app/FragmentManager;", "fm", "showSingle", "", "getTagName", "mBinding", "Landroidx/databinding/ViewDataBinding;", "getMBinding", "()Landroidx/databinding/ViewDataBinding;", "setMBinding", "(Landroidx/databinding/ViewDataBinding;)V", "mBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "getMBehavior", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "setMBehavior", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "mWrapperView", "Landroid/widget/FrameLayout;", "getMWrapperView", "()Landroid/widget/FrameLayout;", "setMWrapperView", "(Landroid/widget/FrameLayout;)V", "", "<set-?>", "mIsViewCreated", "Z", "getMIsViewCreated", "()Z", "mOptions", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "", "Ljava/lang/Runnable;", "mPendingViewRunQueue", "Ljava/util/List;", "getMPendingViewRunQueue", "()Ljava/util/List;", "getDp", "(I)I", "dp", "<init>", "()V", "Companion", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class BaseBottomSheetDialog<VDB extends ViewDataBinding> extends BottomSheetDialogFragment {
    protected BottomSheetBehavior<FrameLayout> mBehavior;
    protected VDB mBinding;
    private boolean mIsViewCreated;
    private FrameLayout mWrapperView;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private BottomSheetOptions mOptions = new BottomSheetOptions();
    private final List<Runnable> mPendingViewRunQueue = new ArrayList();

    /* JADX INFO: compiled from: BaseBottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/databinding/ViewDataBinding;", "VDB", "Lpf0/j;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a<j> f62851a;

        public b(a<j> aVar) {
            this.f62851a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f62851a.invoke();
        }
    }

    private final void customizeByOptions(BottomSheetDialog bottomSheetDialog, BottomSheetOptions bottomSheetOptions) {
        if (bottomSheetOptions == null) {
            return;
        }
        setCancelable(bottomSheetOptions.getCancelable());
        BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
        behavior.setHideable(bottomSheetOptions.getHideable());
        behavior.setSkipCollapsed(bottomSheetOptions.getSkipCollapsed());
        behavior.setDraggable(bottomSheetOptions.getDraggable());
        if (bottomSheetOptions.getTopSpacedPixels() != 0) {
            makeTopSpaced(bottomSheetDialog, bottomSheetOptions.getTopSpacedPixels());
        } else if (bottomSheetOptions.getFullscreen()) {
            matchFullscreen(bottomSheetDialog);
        }
    }

    private final void makeTopSpaced(BottomSheetDialog bottomSheetDialog, int i11) {
        int i12 = getResources().getDisplayMetrics().heightPixels - i11;
        FrameLayout frameLayoutFindBottomSheetWrapperView = findBottomSheetWrapperView(bottomSheetDialog);
        ViewGroup.LayoutParams layoutParams = frameLayoutFindBottomSheetWrapperView != null ? frameLayoutFindBottomSheetWrapperView.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = i12;
        }
        BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
        behavior.setPeekHeight(i12);
        behavior.setHideable(false);
    }

    private final void markOnViewCreated() {
        this.mIsViewCreated = true;
        if (true ^ this.mPendingViewRunQueue.isEmpty()) {
            Iterator<Runnable> it = this.mPendingViewRunQueue.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }
        this.mPendingViewRunQueue.clear();
    }

    private final void matchFullscreen(BottomSheetDialog bottomSheetDialog) {
        FrameLayout frameLayoutFindBottomSheetWrapperView = findBottomSheetWrapperView(bottomSheetDialog);
        ViewGroup.LayoutParams layoutParams = frameLayoutFindBottomSheetWrapperView != null ? frameLayoutFindBottomSheetWrapperView.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = -1;
        }
        bottomSheetDialog.getBehavior().setState(3);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public void customBehavior(BottomSheetBehavior<FrameLayout> behavior) {
        kotlin.jvm.internal.j.h(behavior, "behavior");
    }

    public void customizeDialog(BottomSheetDialog dialog) {
        kotlin.jvm.internal.j.h(dialog, "dialog");
    }

    protected final void executeOrPostViewRunnable(a<j> action) {
        kotlin.jvm.internal.j.h(action, "action");
        if (this.mIsViewCreated) {
            action.invoke();
        } else {
            this.mPendingViewRunQueue.add(new b(action));
        }
    }

    protected final FrameLayout findBottomSheetWrapperView(BottomSheetDialog dialog) {
        kotlin.jvm.internal.j.h(dialog, "dialog");
        return (FrameLayout) dialog.findViewById(R.id.design_bottom_sheet);
    }

    public BottomSheetBehavior<FrameLayout> getBehavior() {
        return getMBehavior();
    }

    protected final int getDp(int i11) {
        return (int) TypedValue.applyDimension(1, i11, getResources().getDisplayMetrics());
    }

    @LayoutRes
    public abstract int getLayoutId();

    /* JADX INFO: Access modifiers changed from: protected */
    public final BottomSheetBehavior<FrameLayout> getMBehavior() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        kotlin.jvm.internal.j.y("mBehavior");
        return null;
    }

    protected final VDB getMBinding() {
        VDB vdb = this.mBinding;
        if (vdb != null) {
            return vdb;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    protected final boolean getMIsViewCreated() {
        return this.mIsViewCreated;
    }

    protected final List<Runnable> getMPendingViewRunQueue() {
        return this.mPendingViewRunQueue;
    }

    protected final FrameLayout getMWrapperView() {
        return this.mWrapperView;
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

    public FrameLayout getWrapperView() {
        return this.mWrapperView;
    }

    public abstract void initView();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mOptions = BottomSheetOptions.INSTANCE.a(getArguments());
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(requireContext()), getLayoutId(), null, false);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…tLayoutId(), null, false)");
        setMBinding(viewDataBindingInflate);
        initView();
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setContentView(getMBinding().getRoot());
        BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
        kotlin.jvm.internal.j.g(behavior, "behavior");
        setMBehavior(behavior);
        this.mWrapperView = findBottomSheetWrapperView(bottomSheetDialog);
        customizeByOptions(bottomSheetDialog, getMOptions());
        customizeDialog(bottomSheetDialog);
        customizeWrapperView(this.mWrapperView);
        BottomSheetBehavior<FrameLayout> behavior2 = bottomSheetDialog.getBehavior();
        kotlin.jvm.internal.j.g(behavior2, "behavior");
        customBehavior(behavior2);
        markOnViewCreated();
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    protected final void setMBehavior(BottomSheetBehavior<FrameLayout> bottomSheetBehavior) {
        kotlin.jvm.internal.j.h(bottomSheetBehavior, "<set-?>");
        this.mBehavior = bottomSheetBehavior;
    }

    protected final void setMBinding(VDB vdb) {
        kotlin.jvm.internal.j.h(vdb, "<set-?>");
        this.mBinding = vdb;
    }

    protected final void setMWrapperView(FrameLayout frameLayout) {
        this.mWrapperView = frameLayout;
    }

    public final void showSingle(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        String tagName = getTagName();
        if (isVisible()) {
            return;
        }
        Fragment fragmentFindFragmentByTag = fm2.findFragmentByTag(tagName);
        BaseBottomSheetDialog baseBottomSheetDialog = fragmentFindFragmentByTag instanceof BaseBottomSheetDialog ? (BaseBottomSheetDialog) fragmentFindFragmentByTag : null;
        if (baseBottomSheetDialog == null) {
            show(fm2, tagName);
        } else if (baseBottomSheetDialog.isAdded()) {
            fm2.beginTransaction().show(baseBottomSheetDialog).commit();
        } else {
            baseBottomSheetDialog.show(fm2, tagName);
        }
    }

    public void customizeWrapperView(FrameLayout frameLayout) {
    }
}
