package com.tplink.iot.view.smart.actionsetup;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.adapter.smart.SmartTaskAdapter;
import com.tplink.iot.adapter.smart.SmartTriggerAdapter;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import com.tplink.iot.databinding.FragmentSmartActionDetailInfoCardUiBinding;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartActionDetailFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b5\u00106J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\nH\u0016R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001c\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001c\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSmartActionDetailInfoCardUiBinding;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "Lpf0/j;", "ud", "td", "Lcom/tplink/iot/cloud/bean/smart/common/SmartPeriodSetting;", "periodSetting", "", "sd", "", "delaySeconds", "", "qd", "getLayoutId", "Landroid/content/Context;", "context", "onAttach", "initView", "onBackPressed", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity;", "i", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity;", "mActivity", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "k", "Lpf0/f;", "pd", "()Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mViewModel", "o", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "mSmartInfoToView", "Landroidx/appcompat/widget/Toolbar;", "p", "Landroidx/appcompat/widget/Toolbar;", "mToolbar", "Landroid/widget/TextView;", "q", "Landroid/widget/TextView;", "mToolbarTitle", "Lcom/tplink/iot/adapter/smart/SmartTriggerAdapter;", "r", "kd", "()Lcom/tplink/iot/adapter/smart/SmartTriggerAdapter;", "mTriggerAdapter", "Lcom/tplink/iot/adapter/smart/SmartTaskAdapter;", "s", "jd", "()Lcom/tplink/iot/adapter/smart/SmartTaskAdapter;", "mTaskAdapter", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartActionDetailFragment extends IoTMVVMBaseFragment<FragmentSmartActionDetailInfoCardUiBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private SmartActionDetailActivity mActivity;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private SmartInfo mSmartInfoToView;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Toolbar mToolbar;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private TextView mToolbarTitle;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f57112v = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<ActionSetupViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.SmartActionDetailFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ActionSetupViewModel invoke() {
            SmartActionDetailActivity smartActionDetailActivity = this.this$0.mActivity;
            if (smartActionDetailActivity == null) {
                kotlin.jvm.internal.j.y("mActivity");
                smartActionDetailActivity = null;
            }
            return (ActionSetupViewModel) new ViewModelProvider(smartActionDetailActivity).get(ActionSetupViewModel.class);
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTriggerAdapter = kotlin.b.b(new yf0.a<SmartTriggerAdapter>() { // from class: com.tplink.iot.view.smart.actionsetup.SmartActionDetailFragment$mTriggerAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SmartTriggerAdapter invoke() {
            SmartActionDetailActivity smartActionDetailActivity = this.this$0.mActivity;
            if (smartActionDetailActivity == null) {
                kotlin.jvm.internal.j.y("mActivity");
                smartActionDetailActivity = null;
            }
            return new SmartTriggerAdapter(smartActionDetailActivity, false, true);
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTaskAdapter = kotlin.b.b(new yf0.a<SmartTaskAdapter>() { // from class: com.tplink.iot.view.smart.actionsetup.SmartActionDetailFragment$mTaskAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SmartTaskAdapter invoke() {
            SmartActionDetailActivity smartActionDetailActivity = this.this$0.mActivity;
            if (smartActionDetailActivity == null) {
                kotlin.jvm.internal.j.y("mActivity");
                smartActionDetailActivity = null;
            }
            return new SmartTaskAdapter(smartActionDetailActivity, false, true);
        }
    });

    private final SmartTaskAdapter jd() {
        return (SmartTaskAdapter) this.mTaskAdapter.getValue();
    }

    private final SmartTriggerAdapter kd() {
        return (SmartTriggerAdapter) this.mTriggerAdapter.getValue();
    }

    private final ActionSetupViewModel pd() {
        return (ActionSetupViewModel) this.mViewModel.getValue();
    }

    private final String qd(int delaySeconds) {
        if (delaySeconds == 0) {
            return "";
        }
        int i11 = delaySeconds % 3600;
        String string = getString(R.string.smart_action_then_delay_minutes_v2, Integer.valueOf(delaySeconds / 3600), Integer.valueOf(i11 / 60), Integer.valueOf(i11 % 60));
        kotlin.jvm.internal.j.g(string, "{\n            getString(…0\n            )\n        }");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(SmartActionDetailFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    private final boolean sd(SmartPeriodSetting periodSetting) {
        SmartTimeSetting customTime = periodSetting.getCustomTime();
        int startTime = customTime != null ? customTime.getStartTime() : 0;
        SmartTimeSetting customTime2 = periodSetting.getCustomTime();
        return periodSetting.getStartType() == 0 && periodSetting.getEndType() == 0 && startTime > (customTime2 != null ? customTime2.getEndTime() : 0);
    }

    private final void td(SmartInfo smartInfo) {
        pf0.j jVar;
        SmartPeriodSetting effectivePeriod = smartInfo.getEffectivePeriod();
        if (effectivePeriod != null) {
            boolean zC = kotlin.jvm.internal.j.c("CUSTOM", effectivePeriod.getPeriodType());
            TextView textView = getMBinding().f34800g;
            kotlin.jvm.internal.j.g(textView, "mBinding.tvAllDay");
            textView.setVisibility(zC ^ true ? 0 : 8);
            RelativeLayout relativeLayout = getMBinding().f34797d;
            kotlin.jvm.internal.j.g(relativeLayout, "mBinding.rlCustomTime");
            relativeLayout.setVisibility(zC ? 0 : 8);
            WeekdayPickerView weekdayPickerView = getMBinding().f34808v;
            kotlin.jvm.internal.j.g(weekdayPickerView, "mBinding.weekdayPickerView");
            weekdayPickerView.setVisibility(zC ? 0 : 8);
            if (zC) {
                TextView textView2 = getMBinding().f34806r;
                Context contextRequireContext = requireContext();
                kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
                int startType = effectivePeriod.getStartType();
                SmartTimeSetting customTime = effectivePeriod.getCustomTime();
                textView2.setText(com.tplink.iot.view.smart.utils.h.o(contextRequireContext, startType, customTime != null ? customTime.getStartTime() : 0));
                TextView textView3 = getMBinding().f34803o;
                Context contextRequireContext2 = requireContext();
                kotlin.jvm.internal.j.g(contextRequireContext2, "requireContext()");
                int endType = effectivePeriod.getEndType();
                SmartTimeSetting customTime2 = effectivePeriod.getCustomTime();
                textView3.setText(com.tplink.iot.view.smart.utils.h.o(contextRequireContext2, endType, customTime2 != null ? customTime2.getEndTime() : 0));
                getMBinding().f34808v.setWeekDay(effectivePeriod.getDaysOfWeek());
                TextView textView4 = getMBinding().f34805q;
                kotlin.jvm.internal.j.g(textView4, "mBinding.tvNextDay");
                textView4.setVisibility(sd(effectivePeriod) ? 0 : 8);
            }
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            View view = getMBinding().f34794a;
            kotlin.jvm.internal.j.g(view, "mBinding.dividerEffectiveTime");
            view.setVisibility(8);
            LinearLayout linearLayout = getMBinding().f34796c;
            kotlin.jvm.internal.j.g(linearLayout, "mBinding.llEffectiveTime");
            linearLayout.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ud(com.tplink.iot.cloud.bean.smart.common.SmartInfo r7) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.actionsetup.SmartActionDetailFragment.ud(com.tplink.iot.cloud.bean.smart.common.SmartInfo):void");
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57112v.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_smart_action_detail_info_card_ui;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        View viewFindViewById = getMBinding().getRoot().findViewById(R.id.toolbar);
        kotlin.jvm.internal.j.g(viewFindViewById, "mBinding.root.findViewById(R.id.toolbar)");
        this.mToolbar = (Toolbar) viewFindViewById;
        View viewFindViewById2 = getMBinding().getRoot().findViewById(R.id.toolbar_title);
        kotlin.jvm.internal.j.g(viewFindViewById2, "mBinding.root.findViewById(R.id.toolbar_title)");
        this.mToolbarTitle = (TextView) viewFindViewById2;
        SmartActionDetailActivity smartActionDetailActivity = this.mActivity;
        Toolbar toolbar = null;
        if (smartActionDetailActivity == null) {
            kotlin.jvm.internal.j.y("mActivity");
            smartActionDetailActivity = null;
        }
        Toolbar toolbar2 = this.mToolbar;
        if (toolbar2 == null) {
            kotlin.jvm.internal.j.y("mToolbar");
            toolbar2 = null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(smartActionDetailActivity, toolbar2);
        setHasOptionsMenu(true);
        SmartInfo smartInfoA0 = pd().a0();
        this.mSmartInfoToView = smartInfoA0;
        if (smartInfoA0 == null) {
            Lc();
            return;
        }
        Toolbar toolbar3 = this.mToolbar;
        if (toolbar3 == null) {
            kotlin.jvm.internal.j.y("mToolbar");
        } else {
            toolbar = toolbar3;
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartActionDetailFragment.rd(this.f57408a, view);
            }
        });
        getMBinding().f34798e.setAdapter(kd());
        getMBinding().f34799f.setAdapter(jd());
        getMBinding().f34808v.setClickDisabled();
        qb0.a.q("Smart", "SmartActionDetail smartInfo: " + xc0.b.k(this.mSmartInfoToView));
        SmartInfo smartInfo = this.mSmartInfoToView;
        if (smartInfo != null) {
            ud(smartInfo);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        super.onAttach(context);
        if (context instanceof SmartActionDetailActivity) {
            this.mActivity = (SmartActionDetailActivity) context;
        } else {
            Lc();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        getParentFragmentManager().popBackStackImmediate();
        return true;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
