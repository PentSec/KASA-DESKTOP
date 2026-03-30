package com.tplink.iot.view.home.funcguidance;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.databinding.FragmentNewFunctionGuidanceDialogBinding;
import com.tplink.iot.view.home.funcguidance.NewFunctionGuidanceFragment;
import com.tplink.iot.view.home.funcguidance.adapter.NewFunctionGuidancePageAdapter;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: NewFunctionGuidanceDialogFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\u0012\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/view/home/funcguidance/NewFunctionGuidanceDialogFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentNewFunctionGuidanceDialogBinding;", "Landroid/view/View$OnClickListener;", "", "Landroidx/fragment/app/Fragment;", "Zc", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NewFunctionGuidanceDialogFragment extends BaseBottomSheetFragment<FragmentNewFunctionGuidanceDialogBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f50793g = new LinkedHashMap();

    private final List<Fragment> Zc() {
        ArrayList arrayList = new ArrayList();
        NewFunctionGuidanceFragment.Companion companion = NewFunctionGuidanceFragment.INSTANCE;
        String string = getString(R.string.daily_summary_title);
        j.g(string, "getString(R.string.daily_summary_title)");
        String string2 = getString(R.string.video_summary_intro);
        j.g(string2, "getString(R.string.video_summary_intro)");
        String string3 = getString(R.string.video_summary_quality_notes);
        j.g(string3, "getString(R.string.video_summary_quality_notes)");
        String string4 = getString(R.string.daily_summary_canary_label);
        j.g(string4, "getString(R.string.daily_summary_canary_label)");
        arrayList.add(companion.a(string, string2, string3, R.mipmap.img_new_function_summary, string4));
        String string5 = getString(R.string.weekly_report);
        j.g(string5, "getString(R.string.weekly_report)");
        String string6 = getString(R.string.tapo_care_weekly_report_instr);
        j.g(string6, "getString(R.string.tapo_care_weekly_report_instr)");
        String string7 = getString(R.string.tapo_care);
        j.g(string7, "getString(R.string.tapo_care)");
        arrayList.add(companion.a(string5, string6, "", R.mipmap.img_new_function_week_report, string7));
        return arrayList;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f50793g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_new_function_guidance_dialog;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).cancelable(false).hideable(false).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().d(this);
        getMBinding().f33616d.setVisibility(4);
        getMBinding().f33617e.setVisibility(0);
        FragmentManager childFragmentManager = getChildFragmentManager();
        j.g(childFragmentManager, "childFragmentManager");
        Lifecycle lifecycle = getLifecycle();
        j.g(lifecycle, "lifecycle");
        NewFunctionGuidancePageAdapter newFunctionGuidancePageAdapter = new NewFunctionGuidancePageAdapter(childFragmentManager, lifecycle, Zc());
        final FragmentNewFunctionGuidanceDialogBinding mBinding = getMBinding();
        mBinding.f33613a.setDotsNum(newFunctionGuidancePageAdapter.getItemCount());
        mBinding.f33619g.setAdapter(newFunctionGuidancePageAdapter);
        mBinding.f33619g.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.view.home.funcguidance.NewFunctionGuidanceDialogFragment$initView$1$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                super.onPageSelected(i11);
                mBinding.f33613a.c(i11);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.img_close) {
            if (numValueOf != null && numValueOf.intValue() == R.id.btn_start) {
                getMBinding().f33617e.setVisibility(8);
                getMBinding().f33616d.setVisibility(0);
                return;
            }
            return;
        }
        dismissAllowingStateLoss();
        Fragment targetFragment = getTargetFragment();
        if (targetFragment != null) {
            FragmentActivity activity = getActivity();
            targetFragment.onActivityResult(279, -1, activity != null ? activity.getIntent() : null);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
