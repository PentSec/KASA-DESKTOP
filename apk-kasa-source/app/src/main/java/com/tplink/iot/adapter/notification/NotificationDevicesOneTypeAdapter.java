package com.tplink.iot.adapter.notification;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import bx.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.adapter.notification.NotificationDevicesOneTypeAdapter;
import com.tplink.iot.model.notification.DeviceNotificationBean;
import com.tplink.iot.view.home.message.NotificationDeviceAdvancedSettingsActivity;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import uo.r;

/* JADX INFO: compiled from: NotificationDevicesOneTypeAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0014R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/adapter/notification/NotificationDevicesOneTypeAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/tplink/iot/model/notification/DeviceNotificationBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "item", "", "y0", "holder", "Lpf0/j;", "v0", "Landroidx/lifecycle/ViewModel;", "B", "Landroidx/lifecycle/ViewModel;", "mViewModel", "", "layoutResId", "viewModel", "deviceType", "<init>", "(ILandroidx/lifecycle/ViewModel;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationDevicesOneTypeAdapter extends BaseQuickAdapter<DeviceNotificationBean, BaseViewHolder> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ViewModel mViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationDevicesOneTypeAdapter(int i11, ViewModel viewModel, int i12) {
        super(i11, null, 2, null);
        j.h(viewModel, "viewModel");
        this.mViewModel = viewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(SwitchCompat this_run, DeviceNotificationBean item, NotificationDevicesOneTypeAdapter this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this_run, "$this_run");
        j.h(item, "$item");
        j.h(this$0, "this$0");
        if (compoundButton.isPressed()) {
            if (z11) {
                c.Companion companion = c.INSTANCE;
                Context context = this_run.getContext();
                j.g(context, "context");
                if (!companion.a(context)) {
                    compoundButton.setChecked(false);
                    Context context2 = this_run.getContext();
                    j.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    companion.b((FragmentActivity) context2);
                    return;
                }
            }
            String deviceId = item.getAlIoTDevice().getDeviceId();
            if (deviceId != null) {
                ViewModel viewModel = this$0.mViewModel;
                j.f(viewModel, "null cannot be cast to non-null type com.tplink.iot.viewmodel.notification.MessagePushViewModel");
                ((MessagePushViewModel) viewModel).U(deviceId, EnumMsgSubscribeType.CAMERA_MOTION, z11);
                r.e(item.getAlIoTDevice().getDeviceIdMD5(), z11);
                item.setSubscribe(z11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(NotificationDevicesOneTypeAdapter this$0, DeviceNotificationBean item, View view) {
        j.h(this$0, "this$0");
        j.h(item, "$item");
        Context contextY = this$0.y();
        j.f(contextY, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) contextY;
        Intent intent = new Intent(activity, (Class<?>) NotificationDeviceAdvancedSettingsActivity.class);
        intent.putExtra("device_id_md5", item.getAlIoTDevice().getDeviceIdMD5());
        intent.putExtra("KEY_INTENT_IS_SUBSCRIBE", item.isSubscribe());
        intent.putExtra("KEY_INTENT_DEVICE_NAME", q.f(this$0.y(), item.getAlIoTDevice()));
        activity.startActivityForResult(intent, 100);
    }

    private final boolean y0(DeviceNotificationBean item) {
        return item.getAlIoTDevice().isCamera() || j.c(item.getAlIoTDevice().getDeviceModel(), "T100") || j.c(item.getAlIoTDevice().getDeviceModel(), "T110") || j.c(item.getAlIoTDevice().getDeviceModel(), "T310") || j.c(item.getAlIoTDevice().getDeviceModel(), "T315") || j.c(item.getAlIoTDevice().getDeviceModel(), "S120");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public void t(BaseViewHolder holder, final DeviceNotificationBean item) {
        j.h(holder, "holder");
        j.h(item, "item");
        q.s(y(), item.getAlIoTDevice(), (ImageView) holder.getView(R.id.iv_device_icon));
        holder.setText(R.id.tv_device_name, q.f(y(), item.getAlIoTDevice()));
        holder.setText(R.id.tv_device_location, q.e(y(), item.getAlIoTDevice()));
        final SwitchCompat switchCompat = (SwitchCompat) holder.getView(R.id.switch_device);
        switchCompat.setChecked(item.isSubscribe());
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: np.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                NotificationDevicesOneTypeAdapter.w0(switchCompat, item, this, compoundButton, z11);
            }
        });
        View view = holder.getView(R.id.divider_vertical);
        if (!y0(item)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: np.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    NotificationDevicesOneTypeAdapter.x0(this.f83606a, item, view2);
                }
            });
        }
    }
}
