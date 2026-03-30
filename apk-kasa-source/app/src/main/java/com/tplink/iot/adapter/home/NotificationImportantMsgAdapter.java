package com.tplink.iot.adapter.home;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.iot.Utils.iot.q;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.bean.NotificationMsgAttachmentBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.enumerate.EnumNotificationMsgType;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: NotificationImportantMsgAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 \u001e2\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001f B\u001f\u0012\u0006\u0010\u0019\u001a\u00020\b\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0014J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013¨\u0006!"}, d2 = {"Lcom/tplink/iot/adapter/home/NotificationImportantMsgAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/tplink/cloud/bean/push/NotificationMsgBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "item", "Lpf0/j;", "t0", "", RtspHeaders.Values.MODE, "u0", "Lcom/tplink/iot/adapter/home/NotificationImportantMsgAdapter$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "v0", "Landroidx/lifecycle/ViewModel;", "B", "Landroidx/lifecycle/ViewModel;", "mViewModel", "H", "I", "mType", "Lcom/tplink/iot/adapter/home/NotificationImportantMsgAdapter$b;", "mOnItemAllClickListener", "L", "mMode", "layoutResId", "viewModel", "type", "<init>", "(ILandroidx/lifecycle/ViewModel;I)V", "M", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationImportantMsgAdapter extends BaseQuickAdapter<NotificationMsgBean, BaseViewHolder> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ViewModel mViewModel;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private int mType;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private b mOnItemAllClickListener;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private int mMode;

    /* JADX INFO: compiled from: NotificationImportantMsgAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/adapter/home/NotificationImportantMsgAdapter$b;", "", "Lpf0/j;", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationImportantMsgAdapter(int i11, ViewModel viewModel, int i12) {
        super(i11, null, 2, 0 == true ? 1 : 0);
        j.h(viewModel, "viewModel");
        this.mViewModel = viewModel;
        this.mType = i12;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public void t(BaseViewHolder holder, NotificationMsgBean notificationMsgBean) {
        ImageView imageView;
        String strS;
        TextView textView;
        TextView textView2;
        j.h(holder, "holder");
        if (notificationMsgBean != null) {
            EnumNotificationMsgType enumNotificationMsgTypeFromString = EnumNotificationMsgType.fromString(notificationMsgBean.getMsgType());
            j.g(enumNotificationMsgTypeFromString, "fromString(msgBean.msgType)");
            TextView textView3 = null;
            try {
                imageView = (ImageView) holder.getView(R.id.iv_msg);
            } catch (Exception unused) {
                imageView = null;
            }
            if (imageView != null) {
                imageView.setImageResource(NotificationUtils.Q(enumNotificationMsgTypeFromString));
            }
            boolean z11 = true;
            if (this.mType == 1) {
                NotificationMsgAttachmentBean notificationMsgAttachmentBeanR = NotificationUtils.R(notificationMsgBean);
                String deviceId = notificationMsgAttachmentBeanR != null ? notificationMsgAttachmentBeanR.getDeviceId() : null;
                if (deviceId != null && deviceId.length() != 0) {
                    z11 = false;
                }
                if (z11) {
                    strS = NotificationUtils.S(y(), notificationMsgBean);
                } else {
                    BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(deviceId));
                    strS = baseALIoTDeviceW0 == null ? y().getString(R.string.device_already_removed) : q.f(y(), baseALIoTDeviceW0);
                }
            } else {
                strS = NotificationUtils.S(y(), notificationMsgBean);
            }
            try {
                textView = (TextView) holder.getView(R.id.tv_msg_title);
            } catch (Exception unused2) {
                textView = null;
            }
            if (textView != null) {
                textView.setText(strS);
            }
            try {
                textView2 = (TextView) holder.getView(R.id.tv_msg_content);
            } catch (Exception unused3) {
                textView2 = null;
            }
            if (textView2 != null) {
                textView2.setText(NotificationUtils.I(notificationMsgBean.getContent()));
            }
            try {
                textView3 = (TextView) holder.getView(R.id.tv_time);
            } catch (Exception unused4) {
            }
            if (textView3 != null) {
                textView3.setText(e00.a.c(y(), notificationMsgBean.getTime()));
            }
            int i11 = this.mType;
            int i12 = this.mMode;
            ViewModel viewModel = this.mViewModel;
            Context contextY = y();
            j.f(contextY, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            NotificationUtils.m0(i11, i12, notificationMsgBean, viewModel, (FragmentActivity) contextY, holder, this.mOnItemAllClickListener);
        }
    }

    public final void u0(int i11) {
        if (i11 != 1) {
            i11 = 0;
        }
        this.mMode = i11;
    }

    public final void v0(b bVar) {
        this.mOnItemAllClickListener = bVar;
    }
}
