package com.tplink.iot.robot.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.iot.databinding.FragmentCommonRenameBottomBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CommonRenameBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u000234B\u000f\u0012\u0006\u0010)\u001a\u00020\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0016\u0010\u000f\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J*\u0010\u0018\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J*\u0010\u001a\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J\u0012\u0010\u001c\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016J$\u0010$\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"R\u0017\u0010)\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00065"}, d2 = {"Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentCommonRenameBottomBinding;", "Landroid/view/View$OnClickListener;", "Landroid/text/TextWatcher;", "Lpf0/j;", "Zc", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/widget/FrameLayout;", "behavior", "customBehavior", "Landroid/view/View;", "v", "onClick", "", "s", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "dismissAllowingStateLoss", "Landroidx/fragment/app/FragmentManager;", "fm", "Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment$b;", "saveCustomCleanListener", "", "initName", "cd", "g", "I", "getMMaxLength", "()I", "mMaxLength", "i", "Ljava/lang/String;", "mEditName", "k", "Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment$b;", "mEditNameSavedListener", "<init>", "(I)V", "p", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CommonRenameBottomFragment extends BaseBottomSheetFragment<FragmentCommonRenameBottomBinding> implements View.OnClickListener, TextWatcher {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int mMaxLength;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mEditName;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private b mEditNameSavedListener;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f48919o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.widget.CommonRenameBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CommonRenameBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment$a;", "", "", "maxLength", "Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ CommonRenameBottomFragment b(Companion companion, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i11 = 64;
            }
            return companion.a(i11);
        }

        public final CommonRenameBottomFragment a(int maxLength) {
            return new CommonRenameBottomFragment(maxLength);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CommonRenameBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment$b;", "", "", "saveName", "Lpf0/j;", "L8", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void L8(String str);
    }

    public CommonRenameBottomFragment(int i11) {
        this.mMaxLength = i11;
    }

    private final void Zc() {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(requireActivity().getWindow().getDecorView().getWindowToken(), 0);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f48919o.clear();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        String string2;
        if (editable == null || (string = editable.toString()) == null) {
            string = "";
        }
        this.mEditName = string;
        TextView textView = getMBinding().f32457c;
        boolean z11 = false;
        if (editable != null && (string2 = editable.toString()) != null && string2.length() > 0) {
            z11 = true;
        }
        textView.setEnabled(z11);
    }

    public final void cd(FragmentManager fm2, b bVar, String str) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        this.mEditName = str;
        this.mEditNameSavedListener = bVar;
        showSingle(fm2);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void customBehavior(BottomSheetBehavior<FrameLayout> behavior) {
        kotlin.jvm.internal.j.h(behavior, "behavior");
        behavior.setState(3);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        Zc();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_common_rename_bottom;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).skipCollapsed(true).fullscreen(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentCommonRenameBottomBinding mBinding = getMBinding();
        mBinding.setLifecycleOwner(this);
        mBinding.d(this);
        DrawableEditText drawableEditText = mBinding.f32455a;
        drawableEditText.setMaxLength(this.mMaxLength);
        String str = this.mEditName;
        if (str == null) {
            str = "";
        }
        drawableEditText.setText(str);
        drawableEditText.f(this);
        TextView textView = mBinding.f32457c;
        String str2 = this.mEditName;
        textView.setEnabled(!(str2 == null || str2.length() == 0));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        b bVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_rename_back) {
            dismissAllowingStateLoss();
        } else {
            if (numValueOf == null || numValueOf.intValue() != R.id.tv_rename_save || (str = this.mEditName) == null || (bVar = this.mEditNameSavedListener) == null) {
                return;
            }
            bVar.L8(str);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
