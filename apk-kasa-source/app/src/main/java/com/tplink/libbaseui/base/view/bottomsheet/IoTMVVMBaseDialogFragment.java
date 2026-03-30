package com.tplink.libbaseui.base.view.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IoTMVVMBaseDialogFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b1\u00102J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u000b\u001a\u00020\nH'J\b\u0010\f\u001a\u00020\u0006H&J\u0014\u0010\u000f\u001a\u00020\u00062\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0016R\"\u0010\u0016\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010$\u001a\u00020\u001f8\u0016X\u0096D¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010'\u001a\u00020\u001f8\u0016X\u0096D¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u001a\u0010*\u001a\u00020\u001f8\u0016X\u0096D¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#R\u001a\u0010-\u001a\u00020\u001f8\u0016X\u0096D¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#R\u001a\u00100\u001a\u00020\u001f8\u0016X\u0096D¢\u0006\f\n\u0004\b.\u0010!\u001a\u0004\b/\u0010#¨\u00063"}, d2 = {"Lcom/tplink/libbaseui/base/view/bottomsheet/IoTMVVMBaseDialogFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Landroid/app/Dialog;", "onCreateDialog", "", "getLayoutId", "initView", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "Jc", "a", "Landroidx/databinding/ViewDataBinding;", "getMBinding", "()Landroidx/databinding/ViewDataBinding;", "setMBinding", "(Landroidx/databinding/ViewDataBinding;)V", "mBinding", "", "b", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "", "c", "Z", "Pc", "()Z", "isHeightMatchParent", "d", "Tc", "isSkipCollapsed", "e", "Lc", "isExpandedShow", "f", "Rc", "isNoDim", "g", "Uc", "isTopRoundCorner", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class IoTMVVMBaseDialogFragment<VDB extends ViewDataBinding> extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    protected VDB mBinding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean isNoDim;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean isTopRoundCorner;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f64311i = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isHeightMatchParent = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean isSkipCollapsed = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isExpandedShow = true;

    public void Jc(BottomSheetBehavior<?> behavior) {
        j.h(behavior, "behavior");
    }

    /* JADX INFO: renamed from: Lc, reason: from getter */
    public boolean getIsExpandedShow() {
        return this.isExpandedShow;
    }

    /* JADX INFO: renamed from: Pc, reason: from getter */
    public boolean getIsHeightMatchParent() {
        return this.isHeightMatchParent;
    }

    /* JADX INFO: renamed from: Rc, reason: from getter */
    public boolean getIsNoDim() {
        return this.isNoDim;
    }

    /* JADX INFO: renamed from: Tc, reason: from getter */
    public boolean getIsSkipCollapsed() {
        return this.isSkipCollapsed;
    }

    /* JADX INFO: renamed from: Uc, reason: from getter */
    public boolean getIsTopRoundCorner() {
        return this.isTopRoundCorner;
    }

    public void _$_clearFindViewByIdCache() {
        this.f64311i.clear();
    }

    @LayoutRes
    public abstract int getLayoutId();

    protected final VDB getMBinding() {
        VDB vdb = this.mBinding;
        if (vdb != null) {
            return vdb;
        }
        j.y("mBinding");
        return null;
    }

    public abstract void initView();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View viewFindViewById;
        ViewGroup.LayoutParams layoutParams;
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(requireContext()), getLayoutId(), null, false);
        j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…tLayoutId(), null, false)");
        setMBinding(viewDataBindingInflate);
        getMBinding().setLifecycleOwner(this);
        initView();
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getIsNoDim() ? getIsTopRoundCorner() ? rz.j.CustomBottomSheetDialog_NoDim_RoundCorner : rz.j.CustomBottomSheetDialog_NoDim : getIsTopRoundCorner() ? rz.j.CustomBottomSheetDialog_RoundCorner : rz.j.CustomBottomSheetDialog);
        bottomSheetDialog.setContentView(getMBinding().getRoot());
        if (getIsHeightMatchParent() && (viewFindViewById = bottomSheetDialog.findViewById(R.id.design_bottom_sheet)) != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = -1;
        }
        BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
        behavior.setHideable(true);
        behavior.setSkipCollapsed(getIsSkipCollapsed());
        if (getIsExpandedShow()) {
            behavior.setState(3);
        }
        j.g(behavior, "this");
        Jc(behavior);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    protected final void setMBinding(VDB vdb) {
        j.h(vdb, "<set-?>");
        this.mBinding = vdb;
    }
}
