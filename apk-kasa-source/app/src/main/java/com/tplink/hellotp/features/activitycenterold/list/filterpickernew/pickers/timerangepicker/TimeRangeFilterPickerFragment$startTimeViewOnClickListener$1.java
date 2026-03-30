package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker;

import android.app.Activity;
import android.content.Context;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import pf0.j;
import v9.a;

/* JADX INFO: compiled from: TimeRangeFilterPickerFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpf0/j;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TimeRangeFilterPickerFragment$startTimeViewOnClickListener$1 extends Lambda implements yf0.a<j> {
    final /* synthetic */ TimeRangeFilterPickerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeRangeFilterPickerFragment$startTimeViewOnClickListener$1(TimeRangeFilterPickerFragment timeRangeFilterPickerFragment) {
        super(0);
        this.this$0 = timeRangeFilterPickerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TimeRangeFilterPickerFragment this$0, Date date) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        gh.a aVar = this$0.startTimeRowViewDelegate;
        if (aVar == null) {
            kotlin.jvm.internal.j.y("startTimeRowViewDelegate");
            aVar = null;
        }
        aVar.x(this$0.getFormat().format(date));
        e eVar = this$0.timeRangeFilterPickerViewModel;
        if (eVar != null) {
            eVar.g(date.getTime());
        }
        this$0.de(this$0.timeRangeFilterPickerViewModel);
    }

    @Override // yf0.a
    public /* bridge */ /* synthetic */ j invoke() {
        invoke2();
        return j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Context context = this.this$0.getContext();
        final TimeRangeFilterPickerFragment timeRangeFilterPickerFragment = this.this$0;
        v9.a aVarE = new a.f(context, new a.g() { // from class: com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.d
            @Override // v9.a.g
            public final void a(Date date) {
                TimeRangeFilterPickerFragment$startTimeViewOnClickListener$1.b(timeRangeFilterPickerFragment, date);
            }
        }).f(h9.b.c() + 1).e();
        Context context2 = this.this$0.getContext();
        if (context2 instanceof Activity) {
            aVarE.j((Activity) context2);
        }
    }
}
