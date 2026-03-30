package com.tplink.iot.dailysummary.view;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.dailysummary.viewmodel.SummaryHistoryViewModel;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SummaryHistoryActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Boolean;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class SummaryHistoryActivity$initSubscribe$1$4 extends Lambda implements yf0.l<Boolean, pf0.j> {
    final /* synthetic */ SummaryHistoryViewModel $this_run;
    final /* synthetic */ SummaryHistoryActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SummaryHistoryActivity$initSubscribe$1$4(SummaryHistoryActivity summaryHistoryActivity, SummaryHistoryViewModel summaryHistoryViewModel) {
        super(1);
        this.this$0 = summaryHistoryActivity;
        this.$this_run = summaryHistoryViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
        invoke2(bool);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        if (!bool.booleanValue()) {
            this.this$0.finish();
        }
        MutableLiveData<Boolean> mutableLiveDataV0 = this.$this_run.V0();
        final SummaryHistoryActivity summaryHistoryActivity = this.this$0;
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryHistoryActivity$initSubscribe$1$4.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool2) {
                invoke2(bool2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.w(summaryHistoryActivity);
                } else if (com.tplink.libbaseui.base.utils.f0.o()) {
                    com.tplink.libbaseui.base.utils.f0.j();
                }
            }
        };
        mutableLiveDataV0.observe(summaryHistoryActivity, new Observer() { // from class: com.tplink.iot.dailysummary.view.b1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHistoryActivity$initSubscribe$1$4.c(lVar, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataU0 = this.$this_run.U0();
        final SummaryHistoryActivity summaryHistoryActivity2 = this.this$0;
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryHistoryActivity$initSubscribe$1$4.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool2) {
                invoke2(bool2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    SummaryHistoryActivity summaryHistoryActivity3 = summaryHistoryActivity2;
                    com.tplink.libbaseui.base.utils.f0.C(summaryHistoryActivity3, summaryHistoryActivity3.getString(R.string.home_network_unstable));
                }
            }
        };
        mutableLiveDataU0.observe(summaryHistoryActivity2, new Observer() { // from class: com.tplink.iot.dailysummary.view.c1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHistoryActivity$initSubscribe$1$4.d(lVar2, obj);
            }
        });
    }
}
