package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecords;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotSettingsRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecords;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotSettingsRepository$sortedCleaningReportLiveData$2 extends Lambda implements yf0.a<LiveData<CleanRecords>> {
    final /* synthetic */ RobotSettingsRepository this$0;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(Long.valueOf(((CleanRecord) t12).getTimestamp()), Long.valueOf(((CleanRecord) t11).getTimestamp()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotSettingsRepository$sortedCleaningReportLiveData$2(RobotSettingsRepository robotSettingsRepository) {
        super(0);
        this.this$0 = robotSettingsRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CleanRecords b(CleanRecords cleanRecords) {
        List<CleanRecord> listI0;
        List<CleanRecord> recordList = cleanRecords.getRecordList();
        if (recordList != null && (listI0 = CollectionsKt___CollectionsKt.i0(recordList, new a())) != null) {
            cleanRecords.setRecordList(listI0);
        }
        return cleanRecords;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<CleanRecords> invoke() {
        return Transformations.map(this.this$0._cleaningReportLiveData, new Function() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.s6
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotSettingsRepository$sortedCleaningReportLiveData$2.b((CleanRecords) obj);
            }
        });
    }
}
