package com.tplink.iot.adapter.notification;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tplink.iot.adapter.notification.NotDisturbAddDeviceOneTypeAdapter;
import com.tplink.iot.model.notification.DeviceOneTypeBean;
import com.tplink.iot.viewmodel.home.i;
import com.tplink.iot.viewmodel.notification.NotDisturbViewModel;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: NotDisturbAddDeviceAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0014R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/adapter/notification/NotDisturbAddDeviceAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/tplink/iot/model/notification/c;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "item", "Lpf0/j;", "t0", "Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "B", "Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "mViewModel", "Lcom/tplink/iot/adapter/notification/NotDisturbAddDeviceOneTypeAdapter$a;", "H", "Lcom/tplink/iot/adapter/notification/NotDisturbAddDeviceOneTypeAdapter$a;", "mSelectedListener", "", "layoutResId", "viewModel", "selectedListener", "<init>", "(ILcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;Lcom/tplink/iot/adapter/notification/NotDisturbAddDeviceOneTypeAdapter$a;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotDisturbAddDeviceAdapter extends BaseQuickAdapter<DeviceOneTypeBean, BaseViewHolder> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private NotDisturbViewModel mViewModel;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private NotDisturbAddDeviceOneTypeAdapter.a mSelectedListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotDisturbAddDeviceAdapter(int i11, NotDisturbViewModel viewModel, NotDisturbAddDeviceOneTypeAdapter.a selectedListener) {
        super(i11, null, 2, null);
        j.h(viewModel, "viewModel");
        j.h(selectedListener, "selectedListener");
        this.mViewModel = viewModel;
        this.mSelectedListener = selectedListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public void t(BaseViewHolder holder, DeviceOneTypeBean item) {
        j.h(holder, "holder");
        j.h(item, "item");
        holder.setText(R.id.tv_device_type, i.a(y(), item.getDeviceType()));
        RecyclerView recyclerView = (RecyclerView) holder.getView(R.id.rcv_devices_of_type);
        recyclerView.setLayoutManager(new LinearLayoutManager(y()));
        NotDisturbAddDeviceOneTypeAdapter notDisturbAddDeviceOneTypeAdapter = new NotDisturbAddDeviceOneTypeAdapter(this.mViewModel, item.getDeviceType(), this.mSelectedListener);
        recyclerView.setAdapter(notDisturbAddDeviceOneTypeAdapter);
        notDisturbAddDeviceOneTypeAdapter.p0(item.b());
    }
}
