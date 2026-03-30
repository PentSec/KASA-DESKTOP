package com.tplink.iot.adapter.home;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.ViewModel;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.iot.adapter.home.NotificationNormalMsgAdapter;
import com.tplink.iot.adapter.home.NotificationNormalMsgItemAdapter;
import com.tplink.iot.widget.RoundCornerImageView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libcloud.bean.NotificationMsgAttachmentBean;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import uo.r;
import vo.h;

/* JADX INFO: compiled from: NotificationNormalMsgItemAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u001c\u001a\u00020\b\u0012\u0006\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/tplink/iot/adapter/home/NotificationNormalMsgItemAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/tplink/cloud/bean/push/NotificationMsgBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "item", "Lpf0/j;", "u0", "", "itemMode", "x0", "", "w0", "Lcom/tplink/iot/adapter/home/NotificationNormalMsgAdapter$b;", "selectedChangeListener", "y0", "Landroidx/lifecycle/ViewModel;", "B", "Landroidx/lifecycle/ViewModel;", "mViewModel", "H", "I", "mItemMode", "Ljava/util/List;", "mSelectedList", "L", "Lcom/tplink/iot/adapter/home/NotificationNormalMsgAdapter$b;", "mSelectedChangeListener", "layoutResId", "viewModel", "<init>", "(ILandroidx/lifecycle/ViewModel;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationNormalMsgItemAdapter extends BaseQuickAdapter<NotificationMsgBean, BaseViewHolder> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ViewModel mViewModel;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private int mItemMode;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private List<NotificationMsgBean> mSelectedList;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private NotificationNormalMsgAdapter.b mSelectedChangeListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationNormalMsgItemAdapter(int i11, ViewModel viewModel) {
        super(i11, null, 2, null);
        j.h(viewModel, "viewModel");
        this.mViewModel = viewModel;
        this.mSelectedList = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(NotificationNormalMsgItemAdapter this$0, NotificationMsgBean notificationMsgBean, TPCheckboxCompat checkBox, View view) {
        j.h(this$0, "this$0");
        j.h(checkBox, "$checkBox");
        if (this$0.mItemMode == 1) {
            if (this$0.mSelectedList.contains(notificationMsgBean)) {
                this$0.mSelectedList.remove(notificationMsgBean);
                checkBox.setChecked(false);
            } else {
                this$0.mSelectedList.add(notificationMsgBean);
                checkBox.setChecked(true);
            }
            NotificationNormalMsgAdapter.b bVar = this$0.mSelectedChangeListener;
            if (bVar != null) {
                bVar.Ic();
                return;
            }
            return;
        }
        if (notificationMsgBean.getMsgType() != null) {
            Context contextY = this$0.y();
            j.f(contextY, "null cannot be cast to non-null type android.app.Activity");
            NotificationUtils.h0((Activity) contextY, this$0.mViewModel, notificationMsgBean);
            String msgType = notificationMsgBean.getMsgType();
            j.g(msgType, "item.msgType");
            r.c(msgType);
        }
        NotificationNormalMsgAdapter.b bVar2 = this$0.mSelectedChangeListener;
        if (bVar2 != null) {
            bVar2.ma(notificationMsgBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public void t(BaseViewHolder holder, final NotificationMsgBean notificationMsgBean) {
        j.h(holder, "holder");
        final TPCheckboxCompat tPCheckboxCompat = (TPCheckboxCompat) holder.getView(R.id.checkbox);
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) holder.getView(R.id.iv_msg_pic);
        ImageView imageView = (ImageView) holder.getView(R.id.iv_red_point_follow_pic);
        ImageView imageView2 = (ImageView) holder.getView(R.id.iv_red_point);
        TextView textView = (TextView) holder.getView(R.id.tv_notification_desc);
        TextView textView2 = (TextView) holder.getView(R.id.tv_notification_real_desc);
        TextView textView3 = (TextView) holder.getView(R.id.tv_time);
        View view = holder.getView(R.id.view_bottom_divider);
        if (notificationMsgBean != null) {
            tPCheckboxCompat.setVisibility(this.mItemMode == 1 ? 0 : 8);
            NotificationMsgAttachmentBean notificationMsgAttachmentBeanR = NotificationUtils.R(notificationMsgBean);
            if (notificationMsgAttachmentBeanR == null || TextUtils.isEmpty(notificationMsgAttachmentBeanR.getImgUrl())) {
                roundCornerImageView.setVisibility(8);
                imageView2.setVisibility(notificationMsgBean.isReadFlag() ? 8 : 0);
                imageView.setVisibility(8);
            } else {
                roundCornerImageView.setVisibility(0);
                h.INSTANCE.a(y(), notificationMsgAttachmentBeanR.getImgUrl(), roundCornerImageView);
                imageView.setVisibility(notificationMsgBean.isReadFlag() ? 8 : 0);
                imageView2.setVisibility(8);
            }
            tPCheckboxCompat.setChecked(false);
            if (j.c(notificationMsgBean.getMsgCategory(), "Tapo") || j.c(notificationMsgBean.getMsgCategory(), "Tapo Care")) {
                textView.setText(notificationMsgBean.getTitle());
                textView2.setVisibility(0);
                textView2.setText(NotificationUtils.I(notificationMsgBean.getContent()));
            } else {
                textView2.setVisibility(8);
                textView.setText(NotificationUtils.I(notificationMsgBean.getContent()));
            }
            textView3.setText(y.a(y(), y.p(notificationMsgBean.getTime())));
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: lp.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    NotificationNormalMsgItemAdapter.v0(this.f82051a, notificationMsgBean, tPCheckboxCompat, view2);
                }
            });
            if (holder.getAdapterPosition() == kotlin.collections.r.k(z())) {
                view.setVisibility(4);
            } else {
                view.setVisibility(0);
            }
        }
    }

    public final List<NotificationMsgBean> w0() {
        return this.mSelectedList;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void x0(int i11) {
        this.mItemMode = i11;
        this.mSelectedList.clear();
        notifyDataSetChanged();
    }

    public final void y0(NotificationNormalMsgAdapter.b selectedChangeListener) {
        j.h(selectedChangeListener, "selectedChangeListener");
        this.mSelectedChangeListener = selectedChangeListener;
    }
}
