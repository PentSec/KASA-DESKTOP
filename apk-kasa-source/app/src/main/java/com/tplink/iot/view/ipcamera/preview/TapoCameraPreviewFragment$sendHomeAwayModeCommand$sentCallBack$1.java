package com.tplink.iot.view.ipcamera.preview;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TapoCameraPreviewFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "errorSet", "Lpf0/j;", "invoke", "(Ljava/util/HashSet;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TapoCameraPreviewFragment$sendHomeAwayModeCommand$sentCallBack$1 extends Lambda implements yf0.l<HashSet<String>, pf0.j> {
    final /* synthetic */ ArrayList<String> $deviceIdMD5List;
    final /* synthetic */ boolean $inHomeModel;
    final /* synthetic */ ArrayList<String> $offlineDeviceIdMd5List;
    final /* synthetic */ TapoCameraPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TapoCameraPreviewFragment$sendHomeAwayModeCommand$sentCallBack$1(ArrayList<String> arrayList, TapoCameraPreviewFragment tapoCameraPreviewFragment, boolean z11, ArrayList<String> arrayList2) {
        super(1);
        this.$offlineDeviceIdMd5List = arrayList;
        this.this$0 = tapoCameraPreviewFragment;
        this.$inHomeModel = z11;
        this.$deviceIdMD5List = arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(HashSet errorSet, TapoCameraPreviewFragment this$0, boolean z11, ArrayList deviceIdMD5List) {
        kotlin.jvm.internal.j.h(errorSet, "$errorSet");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceIdMD5List, "$deviceIdMD5List");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(errorSet);
        this$0.zg(z11, arrayList, deviceIdMD5List);
        this$0.jf();
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(HashSet<String> hashSet) {
        invoke2(hashSet);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final HashSet<String> errorSet) {
        kotlin.jvm.internal.j.h(errorSet, "errorSet");
        if (errorSet.size() <= 0 && this.$offlineDeviceIdMd5List.size() <= 0) {
            this.this$0.Lg(this.$inHomeModel);
            this.this$0.jf();
            return;
        }
        long j11 = errorSet.size() + this.$offlineDeviceIdMd5List.size() >= this.this$0.previewDeviceListData.size() ? 1000L : 500L;
        Handler handler = new Handler(Looper.getMainLooper());
        final TapoCameraPreviewFragment tapoCameraPreviewFragment = this.this$0;
        final boolean z11 = this.$inHomeModel;
        final ArrayList<String> arrayList = this.$deviceIdMD5List;
        handler.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.preview.r1
            @Override // java.lang.Runnable
            public final void run() {
                TapoCameraPreviewFragment$sendHomeAwayModeCommand$sentCallBack$1.b(errorSet, tapoCameraPreviewFragment, z11, arrayList);
            }
        }, j11);
    }
}
