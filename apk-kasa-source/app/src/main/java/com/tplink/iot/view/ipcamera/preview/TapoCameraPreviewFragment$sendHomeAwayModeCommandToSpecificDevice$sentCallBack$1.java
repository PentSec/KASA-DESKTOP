package com.tplink.iot.view.ipcamera.preview;

import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.UniversalDialog;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TapoCameraPreviewFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "errorSet", "Lpf0/j;", "invoke", "(Ljava/util/HashSet;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TapoCameraPreviewFragment$sendHomeAwayModeCommandToSpecificDevice$sentCallBack$1 extends Lambda implements yf0.l<HashSet<String>, pf0.j> {
    final /* synthetic */ String $deviceIdMD5;
    final /* synthetic */ boolean $inHomeModel;
    final /* synthetic */ boolean $isOnline;
    final /* synthetic */ ImageView $ivRefresh;
    final /* synthetic */ int $position;
    final /* synthetic */ TapoCameraPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TapoCameraPreviewFragment$sendHomeAwayModeCommandToSpecificDevice$sentCallBack$1(boolean z11, TapoCameraPreviewFragment tapoCameraPreviewFragment, int i11, String str, boolean z12, ImageView imageView) {
        super(1);
        this.$isOnline = z11;
        this.this$0 = tapoCameraPreviewFragment;
        this.$position = i11;
        this.$deviceIdMD5 = str;
        this.$inHomeModel = z12;
        this.$ivRefresh = imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TapoCameraPreviewFragment this$0, ImageView ivRefresh) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(ivRefresh, "$ivRefresh");
        this$0.eh(false, ivRefresh);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(HashSet<String> hashSet) {
        invoke2(hashSet);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(HashSet<String> errorSet) {
        RecyclerView.Adapter adapter;
        kotlin.jvm.internal.j.h(errorSet, "errorSet");
        if (errorSet.isEmpty()) {
            if (this.$isOnline) {
                ((CameraPreviewInfoWithConnectionError) this.this$0.deviceListWithConnectionError.get(this.$position)).e(false);
            } else if (this.this$0.cameraPreviewInfoMap.get(this.$deviceIdMD5) != null) {
                CameraPreviewInfoWithConnectionError cameraPreviewInfoWithConnectionError = (CameraPreviewInfoWithConnectionError) this.this$0.deviceListWithConnectionError.get(this.$position);
                Object obj = this.this$0.cameraPreviewInfoMap.get(this.$deviceIdMD5);
                kotlin.jvm.internal.j.e(obj);
                cameraPreviewInfoWithConnectionError.f((CameraPreviewInfo) obj);
            } else {
                this.this$0.deviceListWithConnectionError.remove(this.$position);
            }
            RecyclerView recyclerView = this.this$0.dialogRecyclerView;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        }
        Handler handler = new Handler(Looper.getMainLooper());
        final TapoCameraPreviewFragment tapoCameraPreviewFragment = this.this$0;
        final ImageView imageView = this.$ivRefresh;
        handler.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.preview.s1
            @Override // java.lang.Runnable
            public final void run() {
                TapoCameraPreviewFragment$sendHomeAwayModeCommandToSpecificDevice$sentCallBack$1.b(tapoCameraPreviewFragment, imageView);
            }
        }, 500L);
        UniversalDialog universalDialog = this.this$0.modeActivateFailDialog;
        if (universalDialog != null) {
            universalDialog.Vc(this.this$0.Bf(this.$inHomeModel));
        }
    }
}
