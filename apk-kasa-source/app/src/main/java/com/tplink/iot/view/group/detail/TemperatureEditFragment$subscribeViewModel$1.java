package com.tplink.iot.view.group.detail;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupSyncResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import yf0.l;

/* JADX INFO: compiled from: TemperatureEditFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/group/GroupSyncResult;", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/group/GroupSyncResult;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TemperatureEditFragment$subscribeViewModel$1 extends Lambda implements l<GroupSyncResult, pf0.j> {
    final /* synthetic */ TemperatureEditFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TemperatureEditFragment$subscribeViewModel$1(TemperatureEditFragment temperatureEditFragment) {
        super(1);
        this.this$0 = temperatureEditFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TemperatureEditFragment this$0, GroupSyncResult groupSyncResult, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.view.group.detail.GroupDetailActivity");
        ((GroupDetailActivity) activity).Ah();
        this$0.lastRequestSeq++;
        this$0.sycToastHasShown = false;
        this$0.rd().c0(groupSyncResult.getFailedDeviceList(), this$0.lastTemp, this$0.lastRequestSeq);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(GroupSyncResult groupSyncResult) {
        invoke2(groupSyncResult);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final GroupSyncResult groupSyncResult) {
        if ((this.this$0.getActivity() instanceof GroupDetailActivity) && groupSyncResult.getRequestReq() == this.this$0.lastRequestSeq) {
            FragmentActivity activity = this.this$0.getActivity();
            kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.view.group.detail.GroupDetailActivity");
            ((GroupDetailActivity) activity).Bh();
            if (groupSyncResult.getFailedDeviceList() == null || groupSyncResult.getFailedDeviceList().size() == 0 || this.this$0.sycToastHasShown) {
                if (this.this$0.sycToastHasShown) {
                    return;
                }
                this.this$0.sycToastHasShown = true;
                TSnackbar.B(this.this$0, R.string.settings_sync_to_group_device_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
                return;
            }
            this.this$0.sycToastHasShown = true;
            FragmentActivity activity2 = this.this$0.getActivity();
            List<String> failedDeviceList = groupSyncResult.getFailedDeviceList();
            final TemperatureEditFragment temperatureEditFragment = this.this$0;
            t.k(activity2, failedDeviceList, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.view.group.detail.j
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    TemperatureEditFragment$subscribeViewModel$1.b(temperatureEditFragment, groupSyncResult, dialogInterface, i11);
                }
            });
        }
    }
}
