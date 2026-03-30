package com.tplink.iot.kasadevices.common;

import android.view.View;
import com.tplink.iot.databinding.FragmentOverheatProtectionHelpKasaUiBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: OverheatProtectionFragmentKasaStyle.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0011\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0016\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/kasadevices/common/OverheatProtectionFragmentKasaStyle;", "Lcom/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog;", "Lcom/tplink/iot/databinding/FragmentOverheatProtectionHelpKasaUiBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "", "charSequence", "Tc", "Pc", "deviceType", "Rc", "a", "Ljava/lang/CharSequence;", "mOverHeatTipText", "b", "mCoolDownTipText", "c", "I", "mDeviceType", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class OverheatProtectionFragmentKasaStyle extends BaseBottomSheetDialog<FragmentOverheatProtectionHelpKasaUiBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private CharSequence mOverHeatTipText;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CharSequence mCoolDownTipText;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f42156d = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mDeviceType = 1;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lc(OverheatProtectionFragmentKasaStyle this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    public final OverheatProtectionFragmentKasaStyle Pc(CharSequence charSequence) {
        j.h(charSequence, "charSequence");
        this.mCoolDownTipText = charSequence;
        return this;
    }

    public final OverheatProtectionFragmentKasaStyle Rc(int deviceType) {
        this.mDeviceType = deviceType;
        return this;
    }

    public final OverheatProtectionFragmentKasaStyle Tc(CharSequence charSequence) {
        j.h(charSequence, "charSequence");
        this.mOverHeatTipText = charSequence;
        return this;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void _$_clearFindViewByIdCache() {
        this.f42156d.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f42156d;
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

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.fragment_overheat_protection_help_kasa_ui;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void initView() {
        getMBinding().f33660a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.common.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OverheatProtectionFragmentKasaStyle.Lc(this.f42157a, view);
            }
        });
        CharSequence charSequence = this.mOverHeatTipText;
        if (charSequence != null) {
            getMBinding().f33671q.setText(charSequence);
        }
        CharSequence charSequence2 = this.mCoolDownTipText;
        if (charSequence2 != null) {
            getMBinding().f33670p.setText(charSequence2);
        }
        if (this.mDeviceType == 2) {
            FragmentOverheatProtectionHelpKasaUiBinding mBinding = getMBinding();
            mBinding.f33665f.setVisibility(0);
            mBinding.f33666g.setVisibility(8);
            mBinding.f33667i.setVisibility(8);
            mBinding.f33668k.setVisibility(8);
            mBinding.f33669o.setVisibility(8);
            return;
        }
        FragmentOverheatProtectionHelpKasaUiBinding mBinding2 = getMBinding();
        mBinding2.f33665f.setVisibility(0);
        mBinding2.f33666g.setVisibility(0);
        mBinding2.f33667i.setVisibility(0);
        mBinding2.f33668k.setVisibility(0);
        mBinding2.f33669o.setVisibility(0);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
