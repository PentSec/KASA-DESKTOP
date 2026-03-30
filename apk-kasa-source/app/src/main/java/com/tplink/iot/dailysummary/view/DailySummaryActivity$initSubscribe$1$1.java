package com.tplink.iot.dailysummary.view;

import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DailySummaryActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Boolean;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class DailySummaryActivity$initSubscribe$1$1 extends Lambda implements yf0.l<Boolean, pf0.j> {
    final /* synthetic */ DailySummaryActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DailySummaryActivity$initSubscribe$1$1(DailySummaryActivity dailySummaryActivity) {
        super(1);
        this.this$0 = dailySummaryActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(DailySummaryActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TPSmartRefreshLayout tPSmartRefreshLayout = this$0.mRefreshLayout;
        if (tPSmartRefreshLayout == null) {
            kotlin.jvm.internal.j.y("mRefreshLayout");
            tPSmartRefreshLayout = null;
        }
        tPSmartRefreshLayout.r();
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
        invoke2(bool);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        TPSmartRefreshLayout tPSmartRefreshLayout = this.this$0.mRefreshLayout;
        if (tPSmartRefreshLayout == null) {
            kotlin.jvm.internal.j.y("mRefreshLayout");
            tPSmartRefreshLayout = null;
        }
        final DailySummaryActivity dailySummaryActivity = this.this$0;
        tPSmartRefreshLayout.postDelayed(new Runnable() { // from class: com.tplink.iot.dailysummary.view.v
            @Override // java.lang.Runnable
            public final void run() {
                DailySummaryActivity$initSubscribe$1$1.b(dailySummaryActivity);
            }
        }, 500L);
    }
}
