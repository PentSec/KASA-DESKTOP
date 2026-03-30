package com.tplink.iot.kasadevices.kasatrv.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.FragmentPast30CalendarDialogBinding;
import com.tplink.iot.kasadevices.kasatrv.adapter.KasaKe110ReportCalendarAdapter;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110HistoryDataViewModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import es.ReportedDayInfo;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: Past30CalendarDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001HB\u0007¢\u0006\u0004\bE\u0010FJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\u0018\u0010\u0010\u001a\u00020\b2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0002J(\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\u0016\u0010\u001e\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0017H\u0016R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u00100\u001a\n -*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u001c\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00102R\u0016\u0010:\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010>\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u00109R\u0018\u0010@\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010/R$\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0017\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006I"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/Past30CalendarDialogFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentPast30CalendarDialogBinding;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/KasaKe110ReportCalendarAdapter$a;", "Ljava/util/Calendar;", "dayCalendar", "", "qd", "Lpf0/j;", "sd", "startCalendar", "endCalendar", "rd", "", "Les/i;", "monthList", "gd", "Landroid/widget/TextView;", "titleView", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/KasaKe110ReportCalendarAdapter;", "td", "", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/widget/FrameLayout;", "behavior", "customBehavior", "initView", "adapter", "pos", "F4", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel;", "g", "Lpf0/f;", "jd", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel;", "mViewModel", "Ljava/text/SimpleDateFormat;", "i", "Ljava/text/SimpleDateFormat;", "monthTitleDateFormat", "kotlin.jvm.PlatformType", "k", "Ljava/util/Calendar;", "todayCalendar", "o", "Ljava/util/List;", "currentMonthList", "p", "lastMonthList", "q", "preLastMonthList", "r", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/KasaKe110ReportCalendarAdapter;", "currentMonthAdapter", "s", "lastMonthAdapter", "v", "preLastMonthAdapter", "w", "defaultSelectedCalendar", "Lkotlin/Pair;", "x", "Lkotlin/Pair;", "selectedPosition", "<init>", "()V", "z", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class Past30CalendarDialogFragment extends BaseBottomSheetFragment<FragmentPast30CalendarDialogBinding> implements KasaKe110ReportCalendarAdapter.a {

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private KasaKe110ReportCalendarAdapter currentMonthAdapter;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private KasaKe110ReportCalendarAdapter lastMonthAdapter;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private KasaKe110ReportCalendarAdapter preLastMonthAdapter;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private Calendar defaultSelectedCalendar;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private Pair<KasaKe110ReportCalendarAdapter, Integer> selectedPosition;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f43824y = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(Ke110HistoryDataViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.Past30CalendarDialogFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.Past30CalendarDialogFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat monthTitleDateFormat = new SimpleDateFormat("MMM yyyy", Locale.getDefault());

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Calendar todayCalendar = Calendar.getInstance();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<ReportedDayInfo> currentMonthList = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final List<ReportedDayInfo> lastMonthList = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final List<ReportedDayInfo> preLastMonthList = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.dialog.Past30CalendarDialogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Past30CalendarDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/Past30CalendarDialogFragment$a;", "", "Ljava/util/Calendar;", "selectedDate", "Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/Past30CalendarDialogFragment;", "a", "", "DEFAULT_SELECTED_CALENDAR", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Past30CalendarDialogFragment a(Calendar selectedDate) {
            kotlin.jvm.internal.j.h(selectedDate, "selectedDate");
            Past30CalendarDialogFragment past30CalendarDialogFragment = new Past30CalendarDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("default_selected_calendar", selectedDate);
            past30CalendarDialogFragment.setArguments(bundle);
            return past30CalendarDialogFragment;
        }

        private Companion() {
        }
    }

    private final void gd(List<ReportedDayInfo> list) {
        ReportedDayInfo reportedDayInfo;
        Calendar dayCalendar;
        if (!(!list.isEmpty()) || (reportedDayInfo = (ReportedDayInfo) CollectionsKt___CollectionsKt.L(list)) == null || (dayCalendar = reportedDayInfo.getDayCalendar()) == null) {
            return;
        }
        int i11 = (dayCalendar.get(7) - 1) % 7;
        for (int i12 = 0; i12 < i11; i12++) {
            list.add(0, null);
        }
    }

    private final Ke110HistoryDataViewModel jd() {
        return (Ke110HistoryDataViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(Past30CalendarDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(Past30CalendarDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Pair<KasaKe110ReportCalendarAdapter, Integer> pair = this$0.selectedPosition;
        if (pair != null) {
            KasaKe110ReportCalendarAdapter kasaKe110ReportCalendarAdapterComponent1 = pair.component1();
            ReportedDayInfo reportedDayInfo = kasaKe110ReportCalendarAdapterComponent1.E().get(pair.component2().intValue());
            if (reportedDayInfo != null) {
                this$0.jd().q0(reportedDayInfo.getDayCalendar());
            }
        }
        this$0.dismiss();
    }

    private final boolean qd(Calendar dayCalendar) {
        Calendar calendar = this.defaultSelectedCalendar;
        if (calendar != null) {
            return com.tplink.common.c.g(dayCalendar, calendar);
        }
        return false;
    }

    private final void rd(Calendar calendar, Calendar calendar2) {
        this.preLastMonthList.clear();
        this.lastMonthList.clear();
        this.currentMonthList.clear();
        int i11 = calendar2.get(2);
        int i12 = calendar2.get(1);
        Object objClone = calendar.clone();
        kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar3 = (Calendar) objClone;
        while (!calendar3.after(calendar2)) {
            Object objClone2 = calendar3.clone();
            kotlin.jvm.internal.j.f(objClone2, "null cannot be cast to non-null type java.util.Calendar");
            ReportedDayInfo reportedDayInfo = new ReportedDayInfo((Calendar) objClone2, qd(calendar3));
            int i13 = calendar3.get(2);
            int i14 = calendar3.get(1);
            if (i14 == i12 && i13 == i11) {
                this.currentMonthList.add(reportedDayInfo);
            } else if (i14 == i12 && i13 == i11 - 1) {
                this.lastMonthList.add(reportedDayInfo);
            } else if (i14 == i12 - 1 && i11 == 0 && i13 == 11) {
                this.lastMonthList.add(reportedDayInfo);
            } else {
                this.preLastMonthList.add(reportedDayInfo);
            }
            calendar3.add(5, 1);
        }
        gd(this.preLastMonthList);
        gd(this.lastMonthList);
        gd(this.currentMonthList);
    }

    private final void sd() {
        Object objClone = this.todayCalendar.clone();
        kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Object objClone2 = this.todayCalendar.clone();
        kotlin.jvm.internal.j.f(objClone2, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone2;
        calendar.add(5, -29);
        rd(calendar, (Calendar) objClone);
        if (!this.preLastMonthList.isEmpty()) {
            List<ReportedDayInfo> list = this.preLastMonthList;
            TextViewPlus textViewPlus = getMBinding().f33704o;
            kotlin.jvm.internal.j.g(textViewPlus, "mBinding.preLastMonthTv");
            RecyclerView recyclerView = getMBinding().f33703k;
            kotlin.jvm.internal.j.g(recyclerView, "mBinding.preLastMonthRcv");
            this.preLastMonthAdapter = td(list, textViewPlus, recyclerView);
        } else {
            getMBinding().f33704o.setVisibility(8);
            getMBinding().f33703k.setVisibility(8);
        }
        if (!this.lastMonthList.isEmpty()) {
            List<ReportedDayInfo> list2 = this.lastMonthList;
            TextViewPlus textViewPlus2 = getMBinding().f33701g;
            kotlin.jvm.internal.j.g(textViewPlus2, "mBinding.lastMonthTv");
            RecyclerView recyclerView2 = getMBinding().f33700f;
            kotlin.jvm.internal.j.g(recyclerView2, "mBinding.lastMonthRcv");
            this.lastMonthAdapter = td(list2, textViewPlus2, recyclerView2);
        } else {
            getMBinding().f33701g.setVisibility(8);
            getMBinding().f33700f.setVisibility(8);
        }
        if (!(!this.currentMonthList.isEmpty())) {
            getMBinding().f33698d.setVisibility(8);
            getMBinding().f33697c.setVisibility(8);
            return;
        }
        List<ReportedDayInfo> list3 = this.currentMonthList;
        TextViewPlus textViewPlus3 = getMBinding().f33698d;
        kotlin.jvm.internal.j.g(textViewPlus3, "mBinding.currentMonthTv");
        RecyclerView recyclerView3 = getMBinding().f33697c;
        kotlin.jvm.internal.j.g(recyclerView3, "mBinding.currentMonthRcv");
        this.currentMonthAdapter = td(list3, textViewPlus3, recyclerView3);
    }

    private final KasaKe110ReportCalendarAdapter td(List<ReportedDayInfo> monthList, TextView titleView, RecyclerView recyclerView) {
        Object next;
        String str;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        KasaKe110ReportCalendarAdapter kasaKe110ReportCalendarAdapter = new KasaKe110ReportCalendarAdapter(contextRequireContext, monthList);
        kasaKe110ReportCalendarAdapter.F(this);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 7));
        recyclerView.setAdapter(kasaKe110ReportCalendarAdapter);
        Iterator<T> it = monthList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ReportedDayInfo) next) != null) {
                break;
            }
        }
        ReportedDayInfo reportedDayInfo = (ReportedDayInfo) next;
        if (reportedDayInfo == null || (str = this.monthTitleDateFormat.format(reportedDayInfo.getDayCalendar().getTime())) == null) {
            str = "";
        }
        titleView.setText(str);
        Iterator<ReportedDayInfo> it2 = monthList.iterator();
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i11 = -1;
                break;
            }
            ReportedDayInfo next2 = it2.next();
            if (next2 != null && next2.getSelected()) {
                break;
            }
            i11++;
        }
        if (i11 >= 0) {
            this.selectedPosition = new Pair<>(kasaKe110ReportCalendarAdapter, Integer.valueOf(i11));
        }
        return kasaKe110ReportCalendarAdapter;
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.adapter.KasaKe110ReportCalendarAdapter.a
    public void F4(KasaKe110ReportCalendarAdapter adapter, int i11) {
        kotlin.jvm.internal.j.h(adapter, "adapter");
        Pair<KasaKe110ReportCalendarAdapter, Integer> pair = this.selectedPosition;
        if (pair != null) {
            if (kotlin.jvm.internal.j.c(pair.getFirst(), adapter) && pair.getSecond().intValue() == i11) {
                return;
            } else {
                pair.getFirst().D(pair.getSecond().intValue());
            }
        }
        this.selectedPosition = new Pair<>(adapter, Integer.valueOf(i11));
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f43824y.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void customBehavior(BottomSheetBehavior<FrameLayout> behavior) {
        kotlin.jvm.internal.j.h(behavior, "behavior");
        behavior.setState(3);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_past30_calendar_dialog;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        BottomSheetOptions bottomSheetOptions = new BottomSheetOptions();
        bottomSheetOptions.fullscreen(false);
        bottomSheetOptions.cancelable(true);
        bottomSheetOptions.skipCollapsed(true);
        bottomSheetOptions.draggable(false);
        return bottomSheetOptions;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("default_selected_calendar") : null;
        kotlin.jvm.internal.j.f(serializable, "null cannot be cast to non-null type java.util.Calendar");
        this.defaultSelectedCalendar = (Calendar) serializable;
        getMBinding().f33699e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Past30CalendarDialogFragment.kd(this.f43845a, view);
            }
        });
        getMBinding().f33695a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Past30CalendarDialogFragment.pd(this.f43846a, view);
            }
        });
        sd();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
