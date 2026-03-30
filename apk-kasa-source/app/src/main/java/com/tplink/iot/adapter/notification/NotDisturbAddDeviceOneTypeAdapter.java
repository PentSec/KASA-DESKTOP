package com.tplink.iot.adapter.notification;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.adapter.notification.NotDisturbAddDeviceOneTypeAdapter;
import com.tplink.iot.viewmodel.notification.NotDisturbViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: NotDisturbAddDeviceOneTypeAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B!\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\b\u0012\u0006\u0010\u0014\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0014R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/adapter/notification/NotDisturbAddDeviceOneTypeAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "item", "Lpf0/j;", "u0", "Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "B", "Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "mViewModel", "", "H", "I", "mDeviceType", "Lcom/tplink/iot/adapter/notification/NotDisturbAddDeviceOneTypeAdapter$a;", "Lcom/tplink/iot/adapter/notification/NotDisturbAddDeviceOneTypeAdapter$a;", "mSelectedListener", "viewModel", "deviceType", "selectedListener", "<init>", "(Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;ILcom/tplink/iot/adapter/notification/NotDisturbAddDeviceOneTypeAdapter$a;)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotDisturbAddDeviceOneTypeAdapter extends BaseQuickAdapter<BaseALIoTDevice, BaseViewHolder> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private NotDisturbViewModel mViewModel;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private int mDeviceType;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private a mSelectedListener;

    /* JADX INFO: compiled from: NotDisturbAddDeviceOneTypeAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/adapter/notification/NotDisturbAddDeviceOneTypeAdapter$a;", "", "", "selectNum", "Lpf0/j;", "l9", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void l9(int i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotDisturbAddDeviceOneTypeAdapter(NotDisturbViewModel viewModel, int i11, a selectedListener) {
        super(R.layout.item_notification_not_disturb_exclude_add_device, null, 2, null);
        j.h(viewModel, "viewModel");
        j.h(selectedListener, "selectedListener");
        this.mViewModel = viewModel;
        this.mDeviceType = i11;
        this.mSelectedListener = selectedListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(NotDisturbAddDeviceOneTypeAdapter this$0, BaseALIoTDevice item, BaseViewHolder holder, View view) {
        j.h(this$0, "this$0");
        j.h(item, "$item");
        j.h(holder, "$holder");
        NotDisturbViewModel notDisturbViewModel = this$0.mViewModel;
        String deviceId = item.getDeviceId();
        j.g(deviceId, "item.deviceId");
        boolean z11 = !notDisturbViewModel.I(deviceId);
        ((TPCheckboxCompat) holder.getView(R.id.checkbox)).setChecked(z11);
        if (z11) {
            NotDisturbViewModel notDisturbViewModel2 = this$0.mViewModel;
            String deviceId2 = item.getDeviceId();
            j.g(deviceId2, "item.deviceId");
            notDisturbViewModel2.u(deviceId2);
        } else {
            NotDisturbViewModel notDisturbViewModel3 = this$0.mViewModel;
            String deviceId3 = item.getDeviceId();
            j.g(deviceId3, "item.deviceId");
            notDisturbViewModel3.J(deviceId3);
        }
        this$0.mSelectedListener.l9(this$0.mViewModel.E());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public void t(final BaseViewHolder holder, final BaseALIoTDevice item) {
        j.h(holder, "holder");
        j.h(item, "item");
        q.s(y(), item, (ImageView) holder.getView(R.id.iv_device_icon));
        holder.setText(R.id.tv_device_name, q.f(y(), item));
        holder.setText(R.id.tv_device_location, q.e(y(), item));
        TPCheckboxCompat tPCheckboxCompat = (TPCheckboxCompat) holder.getView(R.id.checkbox);
        NotDisturbViewModel notDisturbViewModel = this.mViewModel;
        String deviceId = item.getDeviceId();
        j.g(deviceId, "item.deviceId");
        tPCheckboxCompat.setChecked(notDisturbViewModel.I(deviceId));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: np.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotDisturbAddDeviceOneTypeAdapter.v0(this.f83598a, item, holder, view);
            }
        });
    }
}
