package com.tplink.iot.adapter.notification;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.adapter.notification.NotDisturbDeviceApplyAdapter;
import com.tplink.iot.viewmodel.notification.NotDisturbViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: NotDisturbDeviceApplyAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B!\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0014R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/adapter/notification/NotDisturbDeviceApplyAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "item", "Lpf0/j;", "u0", "Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "B", "Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "mViewMode", "Lcom/tplink/iot/adapter/notification/NotDisturbDeviceApplyAdapter$a;", "H", "Lcom/tplink/iot/adapter/notification/NotDisturbDeviceApplyAdapter$a;", "mDeleteCallback", "", "layoutResId", "viewModel", "deleteCallback", "<init>", "(ILcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;Lcom/tplink/iot/adapter/notification/NotDisturbDeviceApplyAdapter$a;)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotDisturbDeviceApplyAdapter extends BaseQuickAdapter<BaseALIoTDevice, BaseViewHolder> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private NotDisturbViewModel mViewMode;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private a mDeleteCallback;

    /* JADX INFO: compiled from: NotDisturbDeviceApplyAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/adapter/notification/NotDisturbDeviceApplyAdapter$a;", "", "", "deviceId", "Lpf0/j;", "F0", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void F0(String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotDisturbDeviceApplyAdapter(int i11, NotDisturbViewModel viewModel, a deleteCallback) {
        super(i11, null, 2, null);
        j.h(viewModel, "viewModel");
        j.h(deleteCallback, "deleteCallback");
        this.mViewMode = viewModel;
        this.mDeleteCallback = deleteCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(NotDisturbDeviceApplyAdapter this$0, BaseALIoTDevice item, View view) {
        j.h(this$0, "this$0");
        j.h(item, "$item");
        a aVar = this$0.mDeleteCallback;
        if (aVar != null) {
            String deviceId = item.getDeviceId();
            j.g(deviceId, "item.deviceId");
            aVar.F0(deviceId);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public void t(BaseViewHolder holder, final BaseALIoTDevice item) {
        j.h(holder, "holder");
        j.h(item, "item");
        q.s(y(), item, (ImageView) holder.getView(R.id.iv_device_icon));
        holder.setText(R.id.tv_device_name, q.f(y(), item));
        holder.setText(R.id.tv_device_location, q.e(y(), item));
        ((ImageView) holder.getView(R.id.remove_device)).setOnClickListener(new View.OnClickListener() { // from class: np.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotDisturbDeviceApplyAdapter.v0(this.f83601a, item, view);
            }
        });
    }
}
