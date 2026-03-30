package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ActivityZoneOverviewSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter$getSnapshotRefreshSignature$2", f = "ActivityZoneOverviewSettingPresenter.kt", l = {}, m = "invokeSuspend")
final class ActivityZoneOverviewSettingPresenter$getSnapshotRefreshSignature$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super String>, Object> {
    final /* synthetic */ String $presetSnapshotUrl;
    int label;
    final /* synthetic */ ActivityZoneOverviewSettingPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActivityZoneOverviewSettingPresenter$getSnapshotRefreshSignature$2(ActivityZoneOverviewSettingPresenter activityZoneOverviewSettingPresenter, String str, kotlin.coroutines.c<? super ActivityZoneOverviewSettingPresenter$getSnapshotRefreshSignature$2> cVar) {
        super(2, cVar);
        this.this$0 = activityZoneOverviewSettingPresenter;
        this.$presetSnapshotUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ActivityZoneOverviewSettingPresenter$getSnapshotRefreshSignature$2(this.this$0, this.$presetSnapshotUrl, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<String> list;
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        this.this$0.httpClient.setUrl(this.$presetSnapshotUrl);
        this.this$0.httpClient.setRequestMethod(SSLClient.HTTP_GET);
        Map<String, List<String>> headers = this.this$0.httpClient.k().getHeaders();
        boolean z11 = false;
        if (headers != null && headers.containsKey("Last-Modified")) {
            z11 = true;
        }
        if (!z11 || (list = headers.get("Last-Modified")) == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.L(list);
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super String> cVar) {
        return ((ActivityZoneOverviewSettingPresenter$getSnapshotRefreshSignature$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
