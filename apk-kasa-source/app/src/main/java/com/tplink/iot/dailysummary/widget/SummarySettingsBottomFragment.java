package com.tplink.iot.dailysummary.widget;

import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.dailysummary.widget.SummarySettingsBottomFragment;
import com.tplink.iot.databinding.FragmentSummarySettingsBottomBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import eq.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SummarySettingsBottomFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\"#B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J$\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummarySettingsBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentSummarySettingsBottomBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "jd", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroid/view/View;", "v", "onClick", "Landroidx/fragment/app/FragmentManager;", "fm", "Leq/c;", "summarySetting", "Lcom/tplink/iot/dailysummary/widget/SummarySettingsBottomFragment$b;", "settingsChangedListener", "qd", "", "isEnable", "gd", "rd", "g", "Lcom/tplink/iot/dailysummary/widget/SummarySettingsBottomFragment$b;", "mSettingsChangedListener", "i", "Leq/c;", "mSummarySetting", "<init>", "()V", "o", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummarySettingsBottomFragment extends BaseBottomSheetFragment<FragmentSummarySettingsBottomBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b mSettingsChangedListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private c mSummarySetting;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f25370k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.dailysummary.widget.SummarySettingsBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SummarySettingsBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummarySettingsBottomFragment$a;", "", "Lcom/tplink/iot/dailysummary/widget/SummarySettingsBottomFragment;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SummarySettingsBottomFragment a() {
            return new SummarySettingsBottomFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SummarySettingsBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&J\b\u0010\b\u001a\u00020\u0004H&J\b\u0010\t\u001a\u00020\u0004H&¨\u0006\n"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummarySettingsBottomFragment$b;", "", "", CurrentSmartMode.AUTO_MODE, "Lpf0/j;", "a5", "notify", "s4", "l2", "ud", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a5(boolean z11);

        void l2();

        void s4(boolean z11);

        void ud();
    }

    private final void jd() {
        FragmentSummarySettingsBottomBinding mBinding = getMBinding();
        mBinding.f35591v.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: fq.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                SummarySettingsBottomFragment.kd(this.f76138a, compoundButton, z11);
            }
        });
        mBinding.f35592w.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: fq.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                SummarySettingsBottomFragment.pd(this.f76139a, compoundButton, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(SummarySettingsBottomFragment this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        b bVar = this$0.mSettingsChangedListener;
        if (bVar != null) {
            bVar.a5(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(SummarySettingsBottomFragment this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        b bVar = this$0.mSettingsChangedListener;
        if (bVar != null) {
            bVar.s4(z11);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f25370k.clear();
    }

    public final void gd(boolean z11) {
        try {
            getMBinding().f35577a.setEnabled(z11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_summary_settings_bottom;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentSummarySettingsBottomBinding mBinding = getMBinding();
        mBinding.d(this);
        c cVar = this.mSummarySetting;
        if (cVar != null) {
            mBinding.f35591v.setChecked(cVar.getMAutoCreate());
            mBinding.f35594y.setText(getString(cVar.c()));
            mBinding.f35592w.setChecked(cVar.getMNotify());
            mBinding.A.setText(getString(cVar.e()));
        }
        mBinding.f35577a.setEnabled(false);
        jd();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_summary_setting_back) {
            dismissAllowingStateLoss();
            b bVar2 = this.mSettingsChangedListener;
            if (bVar2 != null) {
                bVar2.ud();
                return;
            }
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_save_setting || (bVar = this.mSettingsChangedListener) == null) {
            return;
        }
        bVar.l2();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void qd(FragmentManager fm2, c cVar, b bVar) {
        j.h(fm2, "fm");
        this.mSummarySetting = cVar;
        this.mSettingsChangedListener = bVar;
        showSingle(fm2);
    }

    public final void rd(c summarySetting) {
        j.h(summarySetting, "summarySetting");
        this.mSummarySetting = summarySetting;
        try {
            FragmentSummarySettingsBottomBinding mBinding = getMBinding();
            mBinding.f35591v.setChecked(summarySetting.getMAutoCreate());
            mBinding.f35594y.setText(getString(summarySetting.c()));
            mBinding.f35592w.setChecked(summarySetting.getMNotify());
            mBinding.A.setText(getString(summarySetting.e()));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
