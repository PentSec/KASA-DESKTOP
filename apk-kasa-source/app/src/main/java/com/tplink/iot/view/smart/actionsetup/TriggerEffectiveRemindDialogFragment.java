package com.tplink.iot.view.smart.actionsetup;

import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.iot.databinding.FragmentTriggerEffectiveRemindDialogBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TriggerEffectiveRemindDialogFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0019B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010\u0011\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/TriggerEffectiveRemindDialogFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentTriggerEffectiveRemindDialogBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initView", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/view/smart/actionsetup/TriggerEffectiveRemindDialogFragment$a;", "callback", "Zc", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/widget/FrameLayout;", "behavior", "customBehavior", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "g", "Lcom/tplink/iot/view/smart/actionsetup/TriggerEffectiveRemindDialogFragment$a;", "mCallback", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TriggerEffectiveRemindDialogFragment extends BaseBottomSheetFragment<FragmentTriggerEffectiveRemindDialogBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a mCallback;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f57178i = new LinkedHashMap();

    /* JADX INFO: compiled from: TriggerEffectiveRemindDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/TriggerEffectiveRemindDialogFragment$a;", "", "Lpf0/j;", "a", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();

        void d();
    }

    public final void Zc(a callback) {
        kotlin.jvm.internal.j.h(callback, "callback");
        this.mCallback = callback;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f57178i.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void customBehavior(BottomSheetBehavior<FrameLayout> behavior) {
        kotlin.jvm.internal.j.h(behavior, "behavior");
        behavior.setState(3);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_trigger_effective_remind_dialog;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().cancelable(false).topRoundCorner(true).hideable(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().d(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = getMBinding().f35913b.getId();
        boolean z11 = true;
        if (numValueOf == null || numValueOf.intValue() != id2) {
            int id3 = getMBinding().f35914c.getId();
            if (numValueOf == null || numValueOf.intValue() != id3) {
                z11 = false;
            }
        }
        if (z11) {
            a aVar2 = this.mCallback;
            if (aVar2 != null) {
                aVar2.d();
                return;
            }
            return;
        }
        int id4 = getMBinding().f35912a.getId();
        if (numValueOf == null || numValueOf.intValue() != id4 || (aVar = this.mCallback) == null) {
            return;
        }
        aVar.a();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
