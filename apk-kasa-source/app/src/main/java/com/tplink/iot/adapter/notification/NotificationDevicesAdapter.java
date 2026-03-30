package com.tplink.iot.adapter.notification;

import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tplink.iot.model.notification.DeviceOneTypeNotificationBean;
import com.tplink.iot.viewmodel.home.i;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: NotificationDevicesAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0014R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/adapter/notification/NotificationDevicesAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/tplink/iot/model/notification/d;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "item", "Lpf0/j;", "t0", "Landroidx/lifecycle/ViewModel;", "B", "Landroidx/lifecycle/ViewModel;", "mViewModel", "", "layoutResId", "viewModel", "<init>", "(ILandroidx/lifecycle/ViewModel;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationDevicesAdapter extends BaseQuickAdapter<DeviceOneTypeNotificationBean, BaseViewHolder> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ViewModel mViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationDevicesAdapter(int i11, ViewModel viewModel) {
        super(i11, null, 2, null);
        j.h(viewModel, "viewModel");
        this.mViewModel = viewModel;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public void t(BaseViewHolder holder, DeviceOneTypeNotificationBean item) {
        j.h(holder, "holder");
        j.h(item, "item");
        holder.setText(R.id.tv_device_type, i.a(y(), item.getDeviceType()));
        RecyclerView recyclerView = (RecyclerView) holder.getView(R.id.rcv_devices_of_type);
        recyclerView.setLayoutManager(new LinearLayoutManager(y()));
        NotificationDevicesOneTypeAdapter notificationDevicesOneTypeAdapter = new NotificationDevicesOneTypeAdapter(R.layout.item_devices_of_one_type_devices, this.mViewModel, item.getDeviceType());
        recyclerView.setAdapter(notificationDevicesOneTypeAdapter);
        notificationDevicesOneTypeAdapter.p0(item.b());
    }
}
