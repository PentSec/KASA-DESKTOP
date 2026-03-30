package com.tplink.iot.view.ipcamera.preview;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TapoCameraPreviewFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Lpf0/j;", "invoke", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TapoCameraPreviewFragment$showModeActivateFailDialog$dialogInit$1 extends Lambda implements yf0.l<View, pf0.j> {
    final /* synthetic */ boolean $inHomeModel;
    final /* synthetic */ TapoCameraPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TapoCameraPreviewFragment$showModeActivateFailDialog$dialogInit$1(TapoCameraPreviewFragment tapoCameraPreviewFragment, boolean z11) {
        super(1);
        this.this$0 = tapoCameraPreviewFragment;
        this.$inHomeModel = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TapoCameraPreviewFragment this$0, boolean z11, View view, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ng(i11, z11, ((CameraPreviewInfoWithConnectionError) this$0.deviceListWithConnectionError.get(i11)).d().getDeviceIdMD5(), ((CameraPreviewInfoWithConnectionError) this$0.deviceListWithConnectionError.get(i11)).d().getOnline());
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(View view) {
        invoke2(view);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View it) {
        kotlin.jvm.internal.j.h(it, "it");
        this.this$0.dialogRecyclerView = (RecyclerView) it.findViewById(R.id.recycler_view);
        RecyclerView recyclerView = this.this$0.dialogRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.this$0.requireContext()) { // from class: com.tplink.iot.view.ipcamera.preview.TapoCameraPreviewFragment$showModeActivateFailDialog$dialogInit$1.1
            });
        }
        final TapoCameraPreviewFragment tapoCameraPreviewFragment = this.this$0;
        final boolean z11 = this.$inHomeModel;
        gp.d dVar = new gp.d() { // from class: com.tplink.iot.view.ipcamera.preview.t1
            @Override // gp.d
            public final void c(View view, int i11) {
                TapoCameraPreviewFragment$showModeActivateFailDialog$dialogInit$1.b(tapoCameraPreviewFragment, z11, view, i11);
            }
        };
        RecyclerView recyclerView2 = this.this$0.dialogRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(new DataBindingListAdapter(R.layout.item_home_away_mode_fail, new int[]{gp.a.f76753p, gp.a.f76752o}, new int[0], this.this$0.deviceListWithConnectionError, dVar));
        }
        RecyclerView recyclerView3 = this.this$0.dialogRecyclerView;
        ViewGroup.LayoutParams layoutParams = recyclerView3 != null ? recyclerView3.getLayoutParams() : null;
        if (this.this$0.deviceListWithConnectionError.size() > 3) {
            int iA = wb0.a.a(this.this$0.requireContext(), 80.0f);
            if (layoutParams != null) {
                layoutParams.height = iA * 3;
            }
        }
        RecyclerView recyclerView4 = this.this$0.dialogRecyclerView;
        if (recyclerView4 == null) {
            return;
        }
        recyclerView4.setLayoutParams(layoutParams);
    }
}
