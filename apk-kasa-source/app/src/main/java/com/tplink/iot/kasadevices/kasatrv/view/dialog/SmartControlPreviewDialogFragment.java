package com.tplink.iot.kasadevices.kasatrv.view.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.thing.result.Schedule;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.iot.databinding.FragmentKasaTrvSmartControlPreviewDialogBinding;
import com.tplink.iot.kasadevices.kasatrv.adapter.RuleClockPagerAdapter;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.kasadevices.kasatrv.widget.KasaTRVRuleClockPreviewFragment;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartControlPreviewDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001/B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u001a\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\"\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0011H\u0002J\u0012\u0010\u0019\u001a\u00020\u00182\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0011H\u0016R\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010&¨\u00060"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/SmartControlPreviewDialogFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentKasaTrvSmartControlPreviewDialogBinding;", "Lcom/tplink/iot/kasadevices/kasatrv/widget/KasaTRVRuleClockPreviewFragment$b;", "Lpf0/j;", "Ld", "je", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "rules", "", RtspHeaders.Values.MODE, "ce", "", "previousCan", "nextCan", "Sd", "canPress", "", "greenDrawableRes", "grayDrawableRes", "Landroid/graphics/drawable/Drawable;", "Dd", FirebaseAnalytics.Param.INDEX, "Wd", "", "Od", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "p3", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "g", "Lpf0/f;", "Ed", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "targetDeviceViewModel", "i", "Ljava/lang/String;", "k", "I", "mCurrentPosition", "o", "currentDeviceIdMD5", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartControlPreviewDialogFragment extends BaseBottomSheetFragment<FragmentKasaTrvSmartControlPreviewDialogBinding> implements KasaTRVRuleClockPreviewFragment.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String currentDeviceIdMD5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f43830p = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f targetDeviceViewModel = kotlin.b.b(new yf0.a<TRVSmartControlScheduleViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.SmartControlPreviewDialogFragment$targetDeviceViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSmartControlScheduleViewModel invoke() {
            SmartControlPreviewDialogFragment smartControlPreviewDialogFragment = this.this$0;
            String str = smartControlPreviewDialogFragment.currentDeviceIdMD5;
            if (str == null) {
                kotlin.jvm.internal.j.y("currentDeviceIdMD5");
                str = null;
            }
            return (TRVSmartControlScheduleViewModel) ((AndroidViewModel) new ViewModelProvider(smartControlPreviewDialogFragment, new IoTViewModelFactory(smartControlPreviewDialogFragment, str)).get(TRVSmartControlScheduleViewModel.class));
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mode = SmartControlScheduleInfo.MODE_EVERYDAY;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mCurrentPosition = -1;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.dialog.SmartControlPreviewDialogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartControlPreviewDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/SmartControlPreviewDialogFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/SmartControlPreviewDialogFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SmartControlPreviewDialogFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            SmartControlPreviewDialogFragment smartControlPreviewDialogFragment = new SmartControlPreviewDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            smartControlPreviewDialogFragment.setArguments(bundle);
            return smartControlPreviewDialogFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SmartControlPreviewDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/dialog/SmartControlPreviewDialogFragment$b", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/RuleClockPagerAdapter$a;", "", "position", "Landroidx/fragment/app/Fragment;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RuleClockPagerAdapter.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<Schedule> f43831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartControlPreviewDialogFragment f43832b;

        b(List<Schedule> list, SmartControlPreviewDialogFragment smartControlPreviewDialogFragment) {
            this.f43831a = list;
            this.f43832b = smartControlPreviewDialogFragment;
        }

        @Override // com.tplink.iot.kasadevices.kasatrv.adapter.RuleClockPagerAdapter.a
        public Fragment a(int position) {
            String str = null;
            if (this.f43831a.size() <= position) {
                return null;
            }
            KasaTRVRuleClockPreviewFragment.Companion companion = KasaTRVRuleClockPreviewFragment.INSTANCE;
            String str2 = this.f43832b.currentDeviceIdMD5;
            if (str2 == null) {
                kotlin.jvm.internal.j.y("currentDeviceIdMD5");
            } else {
                str = str2;
            }
            KasaTRVRuleClockPreviewFragment kasaTRVRuleClockPreviewFragmentA = companion.a(str, position);
            kasaTRVRuleClockPreviewFragmentA.yd(this.f43832b);
            return kasaTRVRuleClockPreviewFragmentA;
        }
    }

    private final Drawable Dd(boolean canPress, int greenDrawableRes, int grayDrawableRes) {
        Context contextRequireContext = requireContext();
        if (!canPress) {
            greenDrawableRes = grayDrawableRes;
        }
        return ContextCompat.getDrawable(contextRequireContext, greenDrawableRes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TRVSmartControlScheduleViewModel Ed() {
        return (TRVSmartControlScheduleViewModel) this.targetDeviceViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(SmartControlPreviewDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    private final void Ld() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.currentDeviceIdMD5 = string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CharSequence Od(String mode) {
        if (mode != null) {
            int iHashCode = mode.hashCode();
            if (iHashCode != -66800548) {
                if (iHashCode != 281966241) {
                    if (iHashCode == 913953573 && mode.equals(SmartControlScheduleInfo.MODE_SINGLE_DAY)) {
                        String string = getString(R.string.trv_single_day_v2);
                        kotlin.jvm.internal.j.g(string, "getString(R.string.trv_single_day_v2)");
                        return string;
                    }
                } else if (mode.equals(SmartControlScheduleInfo.MODE_EVERYDAY)) {
                    String string2 = getString(R.string.trv_everyday_v2);
                    kotlin.jvm.internal.j.g(string2, "getString(R.string.trv_everyday_v2)");
                    return string2;
                }
            } else if (mode.equals(SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
                String string3 = getString(R.string.trv_weekday_sat_sun_v2);
                kotlin.jvm.internal.j.g(string3, "getString(R.string.trv_weekday_sat_sun_v2)");
                return string3;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Sd(boolean z11, boolean z12) {
        FragmentKasaTrvSmartControlPreviewDialogBinding mBinding = getMBinding();
        mBinding.f33387g.setImageDrawable(Dd(z11, R.drawable.ic_trv_left_green_arrow, R.drawable.ic_trv_left_gray_arrow));
        mBinding.f33386f.setImageDrawable(Dd(z12, R.drawable.ic_right_green_arrow, R.drawable.ic_right_gray_arrow));
    }

    private final void Wd(int i11) {
        SmartControlScheduleRules value = Ed().A().getValue();
        List<Schedule> scheduleList = value != null ? value.getScheduleList() : null;
        List<Schedule> list = scheduleList;
        if (!(list == null || list.isEmpty()) && i11 >= 0 && i11 < scheduleList.size()) {
            getMBinding().f33381a.setCurrentItem(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ce(SmartControlScheduleRules smartControlScheduleRules, String str) {
        final List<Schedule> scheduleList = smartControlScheduleRules != null ? smartControlScheduleRules.getScheduleList() : null;
        List<Schedule> list = scheduleList;
        if (list == null || list.isEmpty()) {
            return;
        }
        FragmentKasaTrvSmartControlPreviewDialogBinding mBinding = getMBinding();
        FragmentManager childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.g(childFragmentManager, "childFragmentManager");
        RuleClockPagerAdapter ruleClockPagerAdapter = new RuleClockPagerAdapter(childFragmentManager, scheduleList);
        ruleClockPagerAdapter.a(new b(scheduleList, this));
        mBinding.f33381a.setAdapter(ruleClockPagerAdapter);
        mBinding.f33381a.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.SmartControlPreviewDialogFragment$setupViewPagerAndIndicator$1$2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i11, float f11, int i12) {
                this.f43833a.mCurrentPosition = i11;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i11) {
                SmartControlScheduleRules value = this.f43833a.Ed().A().getValue();
                List<Schedule> scheduleList2 = value != null ? value.getScheduleList() : null;
                List<Schedule> list2 = scheduleList2;
                if ((list2 == null || list2.isEmpty()) || scheduleList2.size() == 1) {
                    this.f43833a.Sd(false, false);
                    return;
                }
                if (i11 == 0) {
                    this.f43833a.Sd(false, true);
                } else if (i11 == scheduleList2.size() - 1) {
                    this.f43833a.Sd(true, false);
                } else {
                    this.f43833a.Sd(true, true);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i11) {
            }
        });
        mBinding.f33383c.setViewPager(mBinding.f33381a);
        int i11 = this.mCurrentPosition;
        if (i11 != -1) {
            mBinding.f33381a.setCurrentItem(i11, false);
        }
        final FragmentKasaTrvSmartControlPreviewDialogBinding mBinding2 = getMBinding();
        if (kotlin.jvm.internal.j.c(str, SmartControlScheduleInfo.MODE_EVERYDAY)) {
            mBinding2.f33391p.setVisibility(8);
        } else {
            mBinding2.f33391p.setVisibility(0);
        }
        mBinding2.f33387g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartControlPreviewDialogFragment.de(mBinding2, this, view);
            }
        });
        mBinding2.f33386f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartControlPreviewDialogFragment.fe(mBinding2, scheduleList, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(FragmentKasaTrvSmartControlPreviewDialogBinding this_run, SmartControlPreviewDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int currentItem = this_run.f33381a.getCurrentItem();
        if (currentItem > 0) {
            this$0.Wd(currentItem - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(FragmentKasaTrvSmartControlPreviewDialogBinding this_run, List list, SmartControlPreviewDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int currentItem = this_run.f33381a.getCurrentItem();
        if (currentItem < list.size() - 1) {
            this$0.Wd(currentItem + 1);
        }
    }

    private final void je() {
        LiveData<SmartControlScheduleInfo> liveDataC = Ed().C();
        final yf0.l<SmartControlScheduleInfo, pf0.j> lVar = new yf0.l<SmartControlScheduleInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.SmartControlPreviewDialogFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleInfo smartControlScheduleInfo) {
                invoke2(smartControlScheduleInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleInfo smartControlScheduleInfo) {
                String mode;
                if (smartControlScheduleInfo == null || (mode = smartControlScheduleInfo.getMode()) == null) {
                    return;
                }
                SmartControlPreviewDialogFragment smartControlPreviewDialogFragment = this.this$0;
                smartControlPreviewDialogFragment.mode = mode;
                smartControlPreviewDialogFragment.getMBinding().f33385e.setText(smartControlPreviewDialogFragment.Od(mode));
            }
        };
        liveDataC.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartControlPreviewDialogFragment.le(lVar, obj);
            }
        });
        LiveData<SmartControlScheduleRules> liveDataA = Ed().A();
        final yf0.l<SmartControlScheduleRules, pf0.j> lVar2 = new yf0.l<SmartControlScheduleRules, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.SmartControlPreviewDialogFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleRules smartControlScheduleRules) {
                invoke2(smartControlScheduleRules);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleRules smartControlScheduleRules) {
                SmartControlPreviewDialogFragment smartControlPreviewDialogFragment = this.this$0;
                smartControlPreviewDialogFragment.ce(smartControlScheduleRules, smartControlPreviewDialogFragment.mode);
            }
        };
        liveDataA.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartControlPreviewDialogFragment.me(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f43830p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_trv_smart_control_preview_dialog;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        Ld();
        je();
        getMBinding().f33382b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartControlPreviewDialogFragment.Gd(this.f43847a, view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.widget.KasaTRVRuleClockPreviewFragment.b
    public void p3(int i11) {
        Wd(i11);
    }
}
