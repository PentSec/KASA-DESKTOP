package com.tplink.iot.adapter.home;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.adapter.home.NotificationCategoryMsgAdapter;
import com.tplink.iot.model.notification.NotificationCategoryBean;
import com.tplink.iot.view.home.message.NotificationCategoryDetailActivity;
import com.tplink.iot.widget.actionsheet.BottomActionSheet;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import uo.r;
import vo.h;

/* JADX INFO: compiled from: NotificationCategoryMsgAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J\u001a\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002J\u001a\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/adapter/home/NotificationCategoryMsgAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/tplink/iot/model/notification/e;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "action", "itemBean", "Lpf0/j;", "B0", "Landroid/content/Context;", "context", "notificationCategoryBean", "z0", "holder", "item", "w0", "Landroidx/lifecycle/ViewModel;", "B", "Landroidx/lifecycle/ViewModel;", "mViewModel", "", "layoutResId", "viewModel", "<init>", "(ILandroidx/lifecycle/ViewModel;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationCategoryMsgAdapter extends BaseQuickAdapter<NotificationCategoryBean, BaseViewHolder> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ViewModel mViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationCategoryMsgAdapter(int i11, ViewModel viewModel) {
        super(i11, null, 2, null);
        j.h(viewModel, "viewModel");
        this.mViewModel = viewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(FragmentActivity activity, List msgList, NotificationCategoryMsgAdapter this$0, NotificationCategoryBean notificationCategoryBean, View view) {
        j.h(activity, "$activity");
        j.h(msgList, "$msgList");
        j.h(this$0, "this$0");
        f0.w(activity);
        NotificationUtils.B(msgList, this$0.mViewModel);
        this$0.B0("category_msg_delete", notificationCategoryBean);
    }

    private final void B0(String str, NotificationCategoryBean notificationCategoryBean) {
        if (notificationCategoryBean.getMsgCategory() == 1) {
            r.a(str, 1, notificationCategoryBean.getDeviceIdMD5());
        } else {
            r.b(str, notificationCategoryBean.getMsgCategory(), null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(NotificationCategoryMsgAdapter this$0, NotificationCategoryBean itemBean, View view) {
        j.h(this$0, "this$0");
        j.h(itemBean, "$itemBean");
        try {
            this$0.B0("category_msg_click", itemBean);
            Context contextY = this$0.y();
            j.f(contextY, "null cannot be cast to non-null type com.tplink.libbaseui.base.core.BaseActivity");
            BaseActivity baseActivity = (BaseActivity) contextY;
            f0.w(baseActivity);
            new Intent();
            Intent intent = new Intent(baseActivity, (Class<?>) NotificationCategoryDetailActivity.class);
            intent.putExtra("msgCategoryType", itemBean.getMsgCategory());
            intent.putExtra("deviceIdMd5", itemBean.getDeviceIdMD5());
            baseActivity.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y0(NotificationCategoryMsgAdapter this$0, NotificationCategoryBean itemBean, View view) {
        j.h(this$0, "this$0");
        j.h(itemBean, "$itemBean");
        this$0.z0(this$0.y(), itemBean);
        return true;
    }

    private final void z0(Context context, final NotificationCategoryBean notificationCategoryBean) {
        final List<NotificationMsgBean> listF;
        try {
            j.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            final FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (notificationCategoryBean == null || (listF = notificationCategoryBean.f()) == null) {
                return;
            }
            BottomActionSheet.a aVar = new BottomActionSheet.a(context);
            String string = context.getString(R.string.confirm_delete_msg_type);
            j.g(string, "context.getString(R.stri….confirm_delete_msg_type)");
            BottomActionSheet bottomActionSheetC = aVar.h(string).a(new fz.a(R.string.common_delete, R.color.common_iot_red, new View.OnClickListener() { // from class: lp.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotificationCategoryMsgAdapter.A0(fragmentActivity, listF, this, notificationCategoryBean, view);
                }
            })).d(new fz.a(R.string.common_cancel, R.color.common_iot_main_blue, null)).e(false).f(false).c();
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            j.g(supportFragmentManager, "activity.supportFragmentManager");
            bottomActionSheetC.showSingle(supportFragmentManager);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public void t(BaseViewHolder holder, final NotificationCategoryBean notificationCategoryBean) {
        int i11;
        NotificationMsgBean notificationMsgBean;
        String str = "";
        j.h(holder, "holder");
        if (notificationCategoryBean != null) {
            ImageView imageView = (ImageView) holder.getView(R.id.iv_msg);
            boolean z11 = true;
            if (notificationCategoryBean.getMsgCategory() == 1) {
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(notificationCategoryBean.getDeviceIdMD5());
                if (baseALIoTDeviceW0 != null) {
                    q.s(y(), baseALIoTDeviceW0, imageView);
                } else {
                    imageView.setImageDrawable(ContextCompat.getDrawable(y(), R.drawable.ic_notification_device_removed));
                }
            } else {
                imageView.setImageResource(notificationCategoryBean.getImageResourceId());
            }
            TextView textView = (TextView) holder.getView(R.id.tv_msg_not_read_count);
            if (notificationCategoryBean.getNotReadCnt() <= 0) {
                i11 = 8;
            } else {
                textView.setText(notificationCategoryBean.getNotReadCnt() > 99 ? "99+" : String.valueOf(notificationCategoryBean.getNotReadCnt()));
                i11 = 0;
            }
            textView.setVisibility(i11);
            holder.setText(R.id.tv_msg_title, NotificationUtils.U(y(), notificationCategoryBean));
            holder.setText(R.id.tv_time, e00.a.c(y(), notificationCategoryBean.getTime()));
            TextView textView2 = (TextView) holder.getView(R.id.tv_msg_real_content);
            if (notificationCategoryBean.getMsgCategory() == 2 || notificationCategoryBean.getMsgCategory() == 3) {
                try {
                    List<NotificationMsgBean> listF = notificationCategoryBean.f();
                    String title = (listF == null || (notificationMsgBean = listF.get(0)) == null) ? null : notificationMsgBean.getTitle();
                    if (title != null) {
                        j.g(title, "itemBean.msgList?.get(0)?.title ?: \"\"");
                        str = title;
                    }
                } catch (Exception unused) {
                }
                holder.setText(R.id.tv_msg_content, str);
                textView2.setVisibility(0);
                textView2.setText(notificationCategoryBean.getMsgContent());
            } else {
                holder.setText(R.id.tv_msg_content, notificationCategoryBean.getMsgContent());
                textView2.setVisibility(8);
            }
            ImageView imageView2 = (ImageView) holder.getView(R.id.iv_rich_notification);
            String imgUrl = notificationCategoryBean.getImgUrl();
            if (imgUrl != null && imgUrl.length() != 0) {
                z11 = false;
            }
            if (z11) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                h.INSTANCE.a(imageView2.getContext(), imgUrl, imageView2);
            }
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: lp.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotificationCategoryMsgAdapter.x0(this.f82013a, notificationCategoryBean, view);
                }
            });
            holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: lp.d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return NotificationCategoryMsgAdapter.y0(this.f82015a, notificationCategoryBean, view);
                }
            });
        }
    }
}
