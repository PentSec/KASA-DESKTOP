package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.LinearLayout;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.util.o;
import gh.b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import pf0.j;
import u7.h;
import u7.p;

/* JADX INFO: compiled from: TimeRangeFilterPickerFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 L2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001MB\u0007¢\u0006\u0004\bJ\u0010KJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J&\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u0018\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\tH\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010(\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010#R\u0016\u0010*\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010#R\u0016\u0010,\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010#R\u0016\u0010.\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010#R\u0016\u00100\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010#R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00050D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00050D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010F¨\u0006N"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/timerangepicker/TimeRangeFilterPickerFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/d;", "Lcom/tplink/hellotp/ui/i;", "Landroid/widget/Checkable;", "Lpf0/j;", "Ed", "Ld", "Wd", "", "show", "ce", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/timerangepicker/e;", "viewModel", "de", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lr9/c;", "activityCenterFilterPickerDelegate", "Q2", "buttonView", "isChecked", "v9", "f", "Lr9/c;", "Lgh/a;", "g", "Lgh/a;", "todayRowViewDelegate", "i", "past2DaysRowViewDelegate", "k", "past14DaysRowViewDelegate", "o", "past30DaysRowViewDelegate", "p", "customTimeRowViewDelegate", "q", "startTimeRowViewDelegate", "r", "endTimeRowViewDelegate", "Lcom/tplink/hellotp/ui/c;", "s", "Lcom/tplink/hellotp/ui/c;", "timeRangeFilterRadioGroup", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/timerangepicker/f;", "v", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/timerangepicker/f;", "timeRangeSearchContextBuilder", "w", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/timerangepicker/e;", "timeRangeFilterPickerViewModel", "Ljava/text/DateFormat;", "x", "Ljava/text/DateFormat;", "Gd", "()Ljava/text/DateFormat;", "setFormat$libkasaprotocol_kasaui_kasaPlaystoreDistRelease", "(Ljava/text/DateFormat;)V", "format", "Lkotlin/Function0;", "y", "Lyf0/a;", "startTimeViewOnClickListener", "z", "endTimeViewOnClickListener", "<init>", "()V", "B", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TimeRangeFilterPickerFragment extends TPFragment implements com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d, i<Checkable> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private r9.c activityCenterFilterPickerDelegate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private gh.a todayRowViewDelegate;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private gh.a past2DaysRowViewDelegate;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private gh.a past14DaysRowViewDelegate;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private gh.a past30DaysRowViewDelegate;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private gh.a customTimeRowViewDelegate;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private gh.a startTimeRowViewDelegate;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private gh.a endTimeRowViewDelegate;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.ui.c timeRangeFilterRadioGroup;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private f timeRangeSearchContextBuilder;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private e timeRangeFilterPickerViewModel;
    public Map<Integer, View> A = new LinkedHashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private DateFormat format = new SimpleDateFormat("d MMM, hh:mm a", Locale.ENGLISH);

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final yf0.a<j> startTimeViewOnClickListener = new TimeRangeFilterPickerFragment$startTimeViewOnClickListener$1(this);

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final yf0.a<j> endTimeViewOnClickListener = new TimeRangeFilterPickerFragment$endTimeViewOnClickListener$1(this);

    /* JADX INFO: renamed from: com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.TimeRangeFilterPickerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TimeRangeFilterPickerFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/timerangepicker/TimeRangeFilterPickerFragment$a;", "", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/timerangepicker/e;", "timeRangeFilterPickerViewModel", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/timerangepicker/TimeRangeFilterPickerFragment;", "a", "", "EXTRA_SELECTED_TIME_FILTER", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final TimeRangeFilterPickerFragment a(e timeRangeFilterPickerViewModel) {
            kotlin.jvm.internal.j.h(timeRangeFilterPickerViewModel, "timeRangeFilterPickerViewModel");
            Bundle bundle = new Bundle();
            o.g(bundle, "EXTRA_SELECTED_TIME_FILTER", timeRangeFilterPickerViewModel);
            TimeRangeFilterPickerFragment timeRangeFilterPickerFragment = new TimeRangeFilterPickerFragment();
            timeRangeFilterPickerFragment.setArguments(bundle);
            return timeRangeFilterPickerFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TimeRangeFilterPickerFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11743a;

        static {
            int[] iArr = new int[TimeFilter.values().length];
            try {
                iArr[TimeFilter.TODAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeFilter.PAST2DAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeFilter.PAST14DAYS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeFilter.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11743a = iArr;
        }
    }

    private final void Ed() {
        this.timeRangeFilterPickerViewModel = (e) o.c(getArguments(), "EXTRA_SELECTED_TIME_FILTER", e.class);
    }

    private final void Ld() {
        int i11 = u7.i.view_today;
        gh.a aVar = new gh.a(_$_findCachedViewById(i11));
        this.todayRowViewDelegate = aVar;
        b.C0502b c0502bO = new b.C0502b().o(getString(TimeFilter.TODAY.getValue()));
        int i12 = u7.i.checkable;
        b.C0502b c0502bR = c0502bO.r(i12);
        int i13 = h.radio_button_teal;
        aVar.a(c0502bR.q(i13).n());
        int i14 = u7.i.view_past_two_days;
        gh.a aVar2 = new gh.a(_$_findCachedViewById(i14));
        this.past2DaysRowViewDelegate = aVar2;
        aVar2.a(new b.C0502b().o(getString(TimeFilter.PAST2DAYS.getValue())).r(i12).q(i13).n());
        int i15 = u7.i.view_past_fourteen_days;
        gh.a aVar3 = new gh.a(_$_findCachedViewById(i15));
        this.past14DaysRowViewDelegate = aVar3;
        aVar3.a(new b.C0502b().o(getString(TimeFilter.PAST14DAYS.getValue())).r(i12).q(i13).n());
        int i16 = u7.i.view_past_thirty_days;
        gh.a aVar4 = new gh.a(_$_findCachedViewById(i16));
        this.past30DaysRowViewDelegate = aVar4;
        aVar4.a(new b.C0502b().o(getString(TimeFilter.PAST30DAYS.getValue())).r(i12).q(i13).n());
        int i17 = u7.i.view_custom_time;
        gh.a aVar5 = new gh.a(_$_findCachedViewById(i17));
        this.customTimeRowViewDelegate = aVar5;
        aVar5.a(new b.C0502b().o(getString(TimeFilter.CUSTOM.getValue())).r(i12).q(i13).n());
        int i18 = u7.i.view_start_time;
        gh.a aVar6 = new gh.a(_$_findCachedViewById(i18));
        this.startTimeRowViewDelegate = aVar6;
        b.C0502b c0502bO2 = new b.C0502b().o(getResources().getString(p.activity_center_time_picker_start_time));
        Resources resources = getResources();
        int i19 = p.activity_center_time_picker_set_time;
        aVar6.a(c0502bO2.v(resources.getString(i19)).n());
        int i21 = u7.i.view_end_time;
        gh.a aVar7 = new gh.a(_$_findCachedViewById(i21));
        this.endTimeRowViewDelegate = aVar7;
        aVar7.a(new b.C0502b().o(getResources().getString(p.activity_center_time_picker_end_time)).v(getResources().getString(i19)).n());
        _$_findCachedViewById(i18).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimeRangeFilterPickerFragment.Od(this.f11744a, view);
            }
        });
        _$_findCachedViewById(i21).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimeRangeFilterPickerFragment.Sd(this.f11745a, view);
            }
        });
        com.tplink.hellotp.ui.c cVar = new com.tplink.hellotp.ui.c(_$_findCachedViewById(i11), _$_findCachedViewById(i14), _$_findCachedViewById(i15), _$_findCachedViewById(i16), _$_findCachedViewById(i17));
        this.timeRangeFilterRadioGroup = cVar;
        cVar.e(this);
        this.timeRangeSearchContextBuilder = new f();
        Wd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(TimeRangeFilterPickerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.startTimeViewOnClickListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(TimeRangeFilterPickerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.endTimeViewOnClickListener.invoke();
    }

    private final void Wd() {
        e eVar;
        e eVar2 = this.timeRangeFilterPickerViewModel;
        com.tplink.hellotp.ui.c cVar = null;
        TimeFilter timeFilterD = eVar2 != null ? eVar2.d() : null;
        int i11 = timeFilterD == null ? -1 : b.f11743a[timeFilterD.ordinal()];
        int id2 = i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? _$_findCachedViewById(u7.i.view_past_thirty_days).getId() : _$_findCachedViewById(u7.i.view_custom_time).getId() : _$_findCachedViewById(u7.i.view_past_fourteen_days).getId() : _$_findCachedViewById(u7.i.view_past_two_days).getId() : _$_findCachedViewById(u7.i.view_today).getId();
        if (timeFilterD == TimeFilter.CUSTOM) {
            e eVar3 = this.timeRangeFilterPickerViewModel;
            if (!(eVar3 != null && eVar3.b() == 0)) {
                e eVar4 = this.timeRangeFilterPickerViewModel;
                if (!(eVar4 != null && eVar4.c() == 0) && (eVar = this.timeRangeFilterPickerViewModel) != null) {
                    gh.a aVar = this.startTimeRowViewDelegate;
                    if (aVar == null) {
                        kotlin.jvm.internal.j.y("startTimeRowViewDelegate");
                        aVar = null;
                    }
                    aVar.x(this.format.format(new Date(eVar.c())));
                    gh.a aVar2 = this.endTimeRowViewDelegate;
                    if (aVar2 == null) {
                        kotlin.jvm.internal.j.y("endTimeRowViewDelegate");
                        aVar2 = null;
                    }
                    aVar2.x(this.format.format(new Date(eVar.b())));
                }
            }
        }
        com.tplink.hellotp.ui.c cVar2 = this.timeRangeFilterRadioGroup;
        if (cVar2 == null) {
            kotlin.jvm.internal.j.y("timeRangeFilterRadioGroup");
        } else {
            cVar = cVar2;
        }
        cVar.h(getView(), id2);
    }

    private final void ce(boolean z11) {
        ((LinearLayout) _$_findCachedViewById(u7.i.view_custom_time_section)).setVisibility(z11 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void de(e eVar) {
        f fVar = this.timeRangeSearchContextBuilder;
        f fVar2 = null;
        if (fVar == null) {
            kotlin.jvm.internal.j.y("timeRangeSearchContextBuilder");
            fVar = null;
        }
        fVar.c(eVar);
        r9.c cVar = this.activityCenterFilterPickerDelegate;
        r9.b bVarQ1 = cVar != null ? cVar.q1() : null;
        f fVar3 = this.timeRangeSearchContextBuilder;
        if (fVar3 == null) {
            kotlin.jvm.internal.j.y("timeRangeSearchContextBuilder");
            fVar3 = null;
        }
        if (fVar3.d()) {
            if (bVarQ1 != null) {
                f fVar4 = this.timeRangeSearchContextBuilder;
                if (fVar4 == null) {
                    kotlin.jvm.internal.j.y("timeRangeSearchContextBuilder");
                } else {
                    fVar2 = fVar4;
                }
                bVarQ1.c(fVar2);
                return;
            }
            return;
        }
        if (bVarQ1 != null) {
            f fVar5 = this.timeRangeSearchContextBuilder;
            if (fVar5 == null) {
                kotlin.jvm.internal.j.y("timeRangeSearchContextBuilder");
            } else {
                fVar2 = fVar5;
            }
            bVarQ1.d(fVar2);
        }
    }

    /* JADX INFO: renamed from: Gd, reason: from getter */
    public final DateFormat getFormat() {
        return this.format;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d
    public void Q2(r9.c cVar) {
        this.activityCenterFilterPickerDelegate = cVar;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d
    public String V9() {
        return d.a.a(this);
    }

    public void _$_clearFindViewByIdCache() {
        this.A.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.A;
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_time_range_filter_picker, container, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        Ed();
        Ld();
    }

    @Override // com.tplink.hellotp.ui.i
    public void v9(Checkable buttonView, boolean z11) {
        e eVar;
        kotlin.jvm.internal.j.h(buttonView, "buttonView");
        com.tplink.hellotp.ui.c cVar = this.timeRangeFilterRadioGroup;
        if (cVar == null) {
            kotlin.jvm.internal.j.y("timeRangeFilterRadioGroup");
            cVar = null;
        }
        int iD = cVar.d();
        if (iD == _$_findCachedViewById(u7.i.view_custom_time).getId()) {
            ce(true);
            e eVar2 = this.timeRangeFilterPickerViewModel;
            if (eVar2 != null) {
                eVar2.h(TimeFilter.CUSTOM);
            }
        } else {
            ce(false);
            if (iD == _$_findCachedViewById(u7.i.view_today).getId()) {
                e eVar3 = this.timeRangeFilterPickerViewModel;
                if (eVar3 != null) {
                    eVar3.h(TimeFilter.TODAY);
                }
            } else if (iD == _$_findCachedViewById(u7.i.view_past_two_days).getId()) {
                e eVar4 = this.timeRangeFilterPickerViewModel;
                if (eVar4 != null) {
                    eVar4.h(TimeFilter.PAST2DAYS);
                }
            } else if (iD == _$_findCachedViewById(u7.i.view_past_fourteen_days).getId()) {
                e eVar5 = this.timeRangeFilterPickerViewModel;
                if (eVar5 != null) {
                    eVar5.h(TimeFilter.PAST14DAYS);
                }
            } else if (iD == _$_findCachedViewById(u7.i.view_past_thirty_days).getId() && (eVar = this.timeRangeFilterPickerViewModel) != null) {
                eVar.h(TimeFilter.PAST30DAYS);
            }
        }
        de(this.timeRangeFilterPickerViewModel);
    }
}
