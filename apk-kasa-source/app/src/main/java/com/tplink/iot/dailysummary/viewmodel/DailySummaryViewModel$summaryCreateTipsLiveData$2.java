package com.tplink.iot.dailysummary.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DailySummaryViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class DailySummaryViewModel$summaryCreateTipsLiveData$2 extends Lambda implements yf0.a<LiveData<String>> {
    final /* synthetic */ Application $application;
    final /* synthetic */ DailySummaryViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DailySummaryViewModel$summaryCreateTipsLiveData$2(DailySummaryViewModel dailySummaryViewModel, Application application) {
        super(0);
        this.this$0 = dailySummaryViewModel;
        this.$application = application;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(Application application, eq.c cVar) {
        kotlin.jvm.internal.j.h(application, "$application");
        return cVar != null && cVar.getMRotationAll() ? application.getString(R.string.daily_summary_video_combination_all_info_v2, Integer.valueOf(BR.onBoardingViewModel)) : application.getString(R.string.daily_summary_video_combination_recommended_info_v2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<String> invoke() {
        MutableLiveData<eq.c> mutableLiveDataE0 = this.this$0.E0();
        final Application application = this.$application;
        return Transformations.map(mutableLiveDataE0, new Function() { // from class: com.tplink.iot.dailysummary.viewmodel.o0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return DailySummaryViewModel$summaryCreateTipsLiveData$2.b(application, (eq.c) obj);
            }
        });
    }
}
