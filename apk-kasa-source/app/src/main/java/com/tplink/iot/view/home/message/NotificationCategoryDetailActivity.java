package com.tplink.iot.view.home.message;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.iot.adapter.home.NotificationImportantMsgAdapter;
import com.tplink.iot.adapter.home.NotificationNormalMsgAdapter;
import com.tplink.iot.base.BaseAutoSizeActivity;
import com.tplink.iot.databinding.ActivityNotificationCenterBinding;
import com.tplink.iot.databinding.LayoutCategoryMsgCenterHeadBinding;
import com.tplink.iot.databinding.LayoutToolbarMessageEditBinding;
import com.tplink.iot.model.notification.NotificationCategoryBean;
import com.tplink.iot.privacypolicy.view.PrivacyPolicyActivity;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.iot.viewmodel.home.NotificationCenterViewModel;
import com.tplink.iot.widget.actionsheet.BottomActionSheet;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.enumerate.EnumNotificationMsgType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationCategoryDetailActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 T2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001UB\u0007¢\u0006\u0004\bR\u0010SJ\u0018\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J \u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\bH\u0002J\b\u0010\u0018\u001a\u00020\bH\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0014J\b\u0010\u001f\u001a\u00020\bH\u0014J\b\u0010 \u001a\u00020\bH\u0014J\b\u0010!\u001a\u00020\bH\u0014J\u0010\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u001aH\u0016J\b\u0010$\u001a\u00020\bH\u0016J\u0012\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0016R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010.R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010CR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010N\u001a\u0004\bO\u0010P¨\u0006V"}, d2 = {"Lcom/tplink/iot/view/home/message/NotificationCategoryDetailActivity;", "Lcom/tplink/iot/base/BaseAutoSizeActivity;", "Lcom/tplink/iot/databinding/ActivityNotificationCenterBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/adapter/home/NotificationNormalMsgAdapter$b;", "", "Lcom/tplink/cloud/bean/push/NotificationMsgBean;", "dataList", "Lpf0/j;", "Mh", "Fh", "Gh", "Landroid/content/Context;", "context", "", "msgList", "Qh", "", "Wh", "msgNumber", "Nh", "selectedMsgNumber", "Oh", "Ph", "Ih", "getLayoutId", "Landroid/view/View;", "eh", "initView", "subscribeToViewModel", "onStart", "onResume", "onStop", "onDestroy", "v", "onClick", "Ic", "msgItem", "ma", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "tvMaskAsRead", "d", "tvDelete", "e", "Ljava/util/List;", "mImportantMsgData", "Lcom/tplink/iot/adapter/home/NotificationImportantMsgAdapter;", "f", "Lcom/tplink/iot/adapter/home/NotificationImportantMsgAdapter;", "mImportantMsgAdapter", "g", "mDataList", "Lcom/tplink/iot/adapter/home/NotificationNormalMsgAdapter;", "i", "Lcom/tplink/iot/adapter/home/NotificationNormalMsgAdapter;", "mAdapter", "k", "I", "mMsgCategory", "", "o", "Ljava/lang/String;", "mDeviceIdMD5", "", "p", "Z", "mIsDeleteAllThisCategoryMsg", "q", "mFirstInitData", "", "r", "J", "mPageStartTimeStamp", "s", "mIsRefreshing", "Lcom/tplink/iot/viewmodel/home/NotificationCenterViewModel;", "Lpf0/f;", "Hh", "()Lcom/tplink/iot/viewmodel/home/NotificationCenterViewModel;", "mViewModel", "<init>", "()V", "x", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationCategoryDetailActivity extends BaseAutoSizeActivity<ActivityNotificationCenterBinding> implements View.OnClickListener, NotificationNormalMsgAdapter.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextView tvMaskAsRead;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TextView tvDelete;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private NotificationImportantMsgAdapter mImportantMsgAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private NotificationNormalMsgAdapter mAdapter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean mIsDeleteAllThisCategoryMsg;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long mPageStartTimeStamp;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean mIsRefreshing;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f50835w = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<NotificationMsgBean> mImportantMsgData = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<NotificationMsgBean> mDataList = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mMsgCategory = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mFirstInitData = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<NotificationCenterViewModel>() { // from class: com.tplink.iot.view.home.message.NotificationCategoryDetailActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final NotificationCenterViewModel invoke() {
            return (NotificationCenterViewModel) new ViewModelProvider(this.this$0).get(NotificationCenterViewModel.class);
        }
    });

    private final void Fh() {
        getMBinding().f28504g.setEnableHeader(false);
        TextView textView = this.tvMaskAsRead;
        if (textView != null) {
            textView.setText(R.string.notification_read_all);
        }
        TextView textView2 = this.tvDelete;
        if (textView2 != null) {
            textView2.setText(R.string.notification_delete_all);
        }
        NotificationNormalMsgAdapter notificationNormalMsgAdapter = this.mAdapter;
        NotificationNormalMsgAdapter notificationNormalMsgAdapter2 = null;
        if (notificationNormalMsgAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            notificationNormalMsgAdapter = null;
        }
        notificationNormalMsgAdapter.x0(1);
        NotificationNormalMsgAdapter notificationNormalMsgAdapter3 = this.mAdapter;
        if (notificationNormalMsgAdapter3 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
        } else {
            notificationNormalMsgAdapter2 = notificationNormalMsgAdapter3;
        }
        Oh(notificationNormalMsgAdapter2.v0().size());
        LayoutToolbarMessageEditBinding layoutToolbarMessageEditBinding = getMBinding().f28499b;
        layoutToolbarMessageEditBinding.f38313c.setVisibility(4);
        layoutToolbarMessageEditBinding.f38314d.setVisibility(0);
        layoutToolbarMessageEditBinding.f38312b.setVisibility(8);
        layoutToolbarMessageEditBinding.f38311a.setVisibility(8);
        ActivityNotificationCenterBinding mBinding = getMBinding();
        mBinding.f28498a.getRoot().setVisibility(8);
        mBinding.f28502e.setVisibility(8);
        Ph();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Gh() {
        getMBinding().f28504g.setEnableHeader(true);
        Nh(Wh());
        LayoutToolbarMessageEditBinding layoutToolbarMessageEditBinding = getMBinding().f28499b;
        layoutToolbarMessageEditBinding.f38313c.setVisibility(8);
        layoutToolbarMessageEditBinding.f38314d.setVisibility(8);
        layoutToolbarMessageEditBinding.f38312b.setVisibility(0);
        layoutToolbarMessageEditBinding.f38311a.setVisibility(this.mDataList.isEmpty() ? 8 : 0);
        ActivityNotificationCenterBinding mBinding = getMBinding();
        mBinding.f28498a.getRoot().setVisibility(0);
        mBinding.f28502e.setVisibility(0);
        NotificationNormalMsgAdapter notificationNormalMsgAdapter = this.mAdapter;
        if (notificationNormalMsgAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            notificationNormalMsgAdapter = null;
        }
        notificationNormalMsgAdapter.x0(0);
        Ih();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationCenterViewModel Hh() {
        return (NotificationCenterViewModel) this.mViewModel.getValue();
    }

    private final void Ih() {
        com.tplink.iot.Utils.o0.d(getMBinding().f28500c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(NotificationCategoryDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        BillingActivity.fh(this$0, com.tplink.libbaseui.base.utils.v.D());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(NotificationCategoryDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.j();
        this$0.Gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Mh(List<? extends NotificationMsgBean> list) {
        NotificationNormalMsgAdapter notificationNormalMsgAdapter = this.mAdapter;
        if (notificationNormalMsgAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            notificationNormalMsgAdapter = null;
        }
        notificationNormalMsgAdapter.w0(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Nh(int i11) {
        getMBinding().f28499b.f38315e.setText(getString(R.string.notification_message_number_format, String.valueOf(i11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Oh(int i11) {
        if (i11 == 1) {
            getMBinding().f28499b.f38315e.setText(getString(R.string.notification_one_message_selected, Integer.valueOf(i11)));
        } else {
            getMBinding().f28499b.f38315e.setText(getString(R.string.notification_message_selected, Integer.valueOf(i11)));
        }
    }

    private final void Ph() {
        com.tplink.iot.Utils.o0.a(getMBinding().f28500c);
    }

    private final void Qh(Context context, final List<NotificationMsgBean> list) {
        try {
            kotlin.jvm.internal.j.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            final FragmentActivity fragmentActivity = (FragmentActivity) context;
            BottomActionSheet.a aVar = new BottomActionSheet.a(context);
            String string = context.getString(R.string.confirm_delete_all_messages);
            kotlin.jvm.internal.j.g(string, "context.getString(R.stri…firm_delete_all_messages)");
            BottomActionSheet bottomActionSheetC = aVar.h(string).a(new fz.a(R.string.common_delete, R.color.common_iot_red, new View.OnClickListener() { // from class: com.tplink.iot.view.home.message.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotificationCategoryDetailActivity.Rh(fragmentActivity, this, list, view);
                }
            })).d(new fz.a(R.string.common_cancel, R.color.common_iot_main_blue, null)).e(false).f(false).c();
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "activity.supportFragmentManager");
            bottomActionSheetC.showSingle(supportFragmentManager);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(FragmentActivity activity, NotificationCategoryDetailActivity this$0, List msgList, View view) {
        kotlin.jvm.internal.j.h(activity, "$activity");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(msgList, "$msgList");
        com.tplink.libbaseui.base.utils.f0.w(activity);
        this$0.mIsDeleteAllThisCategoryMsg = true;
        NotificationUtils.B(msgList, this$0.Hh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Wh() {
        return this.mDataList.size();
    }

    public static final /* synthetic */ ActivityNotificationCenterBinding ph(NotificationCategoryDetailActivity notificationCategoryDetailActivity) {
        return notificationCategoryDetailActivity.getMBinding();
    }

    @Override // com.tplink.iot.adapter.home.NotificationNormalMsgAdapter.b
    public void Ic() {
        NotificationNormalMsgAdapter notificationNormalMsgAdapter = this.mAdapter;
        if (notificationNormalMsgAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            notificationNormalMsgAdapter = null;
        }
        List<NotificationMsgBean> listV0 = notificationNormalMsgAdapter.v0();
        int size = listV0.size();
        Oh(size);
        if (size == 0) {
            TextView textView = this.tvMaskAsRead;
            if (textView != null) {
                textView.setEnabled(Hh().v(this.mDataList));
            }
        } else {
            TextView textView2 = this.tvMaskAsRead;
            if (textView2 != null) {
                textView2.setEnabled(Hh().v(listV0));
            }
        }
        TextView textView3 = this.tvMaskAsRead;
        if (textView3 != null) {
            boolean z11 = false;
            if (textView3 != null && textView3.isEnabled()) {
                z11 = true;
            }
            textView3.setAlpha(z11 ? 1.0f : 0.5f);
        }
        if (size == 0 || size == this.mDataList.size()) {
            TextView textView4 = this.tvMaskAsRead;
            if (textView4 != null) {
                textView4.setText(R.string.notification_read_all);
            }
            TextView textView5 = this.tvDelete;
            if (textView5 != null) {
                textView5.setText(R.string.notification_delete_all);
                return;
            }
            return;
        }
        TextView textView6 = this.tvMaskAsRead;
        if (textView6 != null) {
            textView6.setText(R.string.notification_mark_as_read);
        }
        TextView textView7 = this.tvDelete;
        if (textView7 != null) {
            textView7.setText(R.string.common_delete);
        }
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public View eh() {
        View root = getMBinding().f28499b.getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.clToolBar.root");
        return root;
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public int getLayoutId() {
        return R.layout.activity_notification_center;
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void initView() {
        Bundle extras = getIntent().getExtras();
        this.mMsgCategory = extras != null ? extras.getInt("msgCategoryType") : 3;
        Bundle extras2 = getIntent().getExtras();
        NotificationNormalMsgAdapter notificationNormalMsgAdapter = null;
        String string = extras2 != null ? extras2.getString("deviceIdMd5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
        Nh(0);
        this.tvMaskAsRead = (TextView) findViewById(R.id.tv_mark_as_read);
        this.tvDelete = (TextView) findViewById(R.id.tv_delete);
        TextView textView = this.tvMaskAsRead;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = this.tvDelete;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        NotificationNormalMsgAdapter notificationNormalMsgAdapter2 = new NotificationNormalMsgAdapter(R.layout.item_notification_normal_message, Hh());
        this.mAdapter = notificationNormalMsgAdapter2;
        notificationNormalMsgAdapter2.y0(this);
        this.mImportantMsgAdapter = new NotificationImportantMsgAdapter(R.layout.item_notification_important_msg_no_icon, Hh(), 2);
        ActivityNotificationCenterBinding mBinding = getMBinding();
        LayoutToolbarMessageEditBinding layoutToolbarMessageEditBinding = mBinding.f28499b;
        layoutToolbarMessageEditBinding.f38312b.setOnClickListener(this);
        layoutToolbarMessageEditBinding.f38311a.setOnClickListener(this);
        layoutToolbarMessageEditBinding.f38314d.setOnClickListener(this);
        LayoutCategoryMsgCenterHeadBinding layoutCategoryMsgCenterHeadBinding = mBinding.f28498a;
        int i11 = this.mMsgCategory;
        if (i11 == 1) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.mDeviceIdMD5);
            if (baseALIoTDeviceW0 != null) {
                com.tplink.iot.Utils.iot.q.t(this, baseALIoTDeviceW0, layoutCategoryMsgCenterHeadBinding.f37016a);
            } else {
                layoutCategoryMsgCenterHeadBinding.f37016a.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_notification_device_removed));
            }
        } else {
            layoutCategoryMsgCenterHeadBinding.f37016a.setImageResource(NotificationUtils.P(i11));
        }
        layoutCategoryMsgCenterHeadBinding.f37018c.setText(NotificationUtils.T(this, this.mMsgCategory, this.mDeviceIdMD5));
        switch (this.mMsgCategory) {
            case 1:
                layoutCategoryMsgCenterHeadBinding.f37017b.setTextColor(ContextCompat.getColor(this, R.color.color_661D2529));
                layoutCategoryMsgCenterHeadBinding.f37017b.setText(com.tplink.iot.Utils.iot.q.e(this, TPIoTClientManager.W0(this.mDeviceIdMD5)));
                break;
            case 2:
                TextView textView3 = layoutCategoryMsgCenterHeadBinding.f37017b;
                textView3.setTextColor(ContextCompat.getColor(this, R.color.color_1BCBFF));
                textView3.setText(getString(R.string.common_manage));
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.home.message.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        NotificationCategoryDetailActivity.Jh(this.f50921a, view);
                    }
                });
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                layoutCategoryMsgCenterHeadBinding.f37017b.setText("");
                break;
        }
        mBinding.f28502e.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = getMBinding().f28502e;
        NotificationImportantMsgAdapter notificationImportantMsgAdapter = this.mImportantMsgAdapter;
        if (notificationImportantMsgAdapter == null) {
            kotlin.jvm.internal.j.y("mImportantMsgAdapter");
            notificationImportantMsgAdapter = null;
        }
        recyclerView.setAdapter(notificationImportantMsgAdapter);
        RecyclerView recyclerView2 = mBinding.f28503f;
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        NotificationNormalMsgAdapter notificationNormalMsgAdapter3 = this.mAdapter;
        if (notificationNormalMsgAdapter3 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
        } else {
            notificationNormalMsgAdapter = notificationNormalMsgAdapter3;
        }
        recyclerView2.setAdapter(notificationNormalMsgAdapter);
        PullToRefreshContainer pullToRefreshContainer = mBinding.f28504g;
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        pullToRefreshContainer.setEnableFooter(false);
        pullToRefreshContainer.setListener(new b());
    }

    @Override // com.tplink.iot.adapter.home.NotificationNormalMsgAdapter.b
    public void ma(NotificationMsgBean notificationMsgBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(notificationMsgBean);
        Hh().I(arrayList).C();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        NotificationNormalMsgAdapter notificationNormalMsgAdapter = null;
        switch (v11.getId()) {
            case R.id.iv_toolbar_edit /* 2131365504 */:
                if (!this.mIsRefreshing) {
                    Fh();
                    break;
                }
                break;
            case R.id.iv_toolbar_nav_back /* 2131365505 */:
                finish();
                break;
            case R.id.tv_cancel /* 2131369025 */:
            case R.id.tv_done /* 2131369211 */:
                Gh();
                break;
            case R.id.tv_delete /* 2131369153 */:
                if (!this.mIsRefreshing) {
                    NotificationNormalMsgAdapter notificationNormalMsgAdapter2 = this.mAdapter;
                    if (notificationNormalMsgAdapter2 == null) {
                        kotlin.jvm.internal.j.y("mAdapter");
                        notificationNormalMsgAdapter2 = null;
                    }
                    int size = notificationNormalMsgAdapter2.v0().size();
                    int size2 = this.mDataList.size();
                    if (size != size2 && (size != 0 || size2 == 0)) {
                        com.tplink.libbaseui.base.utils.f0.w(this);
                        this.mIsDeleteAllThisCategoryMsg = false;
                        NotificationCenterViewModel notificationCenterViewModelHh = Hh();
                        NotificationNormalMsgAdapter notificationNormalMsgAdapter3 = this.mAdapter;
                        if (notificationNormalMsgAdapter3 == null) {
                            kotlin.jvm.internal.j.y("mAdapter");
                        } else {
                            notificationNormalMsgAdapter = notificationNormalMsgAdapter3;
                        }
                        notificationCenterViewModelHh.w(notificationNormalMsgAdapter.v0());
                    } else {
                        Qh(this, this.mDataList);
                    }
                    break;
                }
                break;
            case R.id.tv_mark_as_read /* 2131369531 */:
                if (!this.mIsRefreshing) {
                    NotificationCenterViewModel notificationCenterViewModelHh2 = Hh();
                    NotificationNormalMsgAdapter notificationNormalMsgAdapter4 = this.mAdapter;
                    if (notificationNormalMsgAdapter4 == null) {
                        kotlin.jvm.internal.j.y("mAdapter");
                    } else {
                        notificationNormalMsgAdapter = notificationNormalMsgAdapter4;
                    }
                    ze0.a aVarU = notificationCenterViewModelHh2.I(notificationNormalMsgAdapter.v0()).u(bf0.a.a());
                    final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotificationCategoryDetailActivity.onClick.1
                        {
                            super(1);
                        }

                        @Override // yf0.l
                        public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                            invoke2(bVar);
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(io.reactivex.disposables.b bVar) {
                            com.tplink.libbaseui.base.utils.f0.w(NotificationCategoryDetailActivity.this);
                        }
                    };
                    aVarU.o(new df0.g() { // from class: com.tplink.iot.view.home.message.q
                        @Override // df0.g
                        public final void accept(Object obj) {
                            NotificationCategoryDetailActivity.Kh(lVar, obj);
                        }
                    }).k(new df0.a() { // from class: com.tplink.iot.view.home.message.r
                        @Override // df0.a
                        public final void run() {
                            NotificationCategoryDetailActivity.Lh(this.f50923a);
                        }
                    }).C();
                    break;
                }
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        try {
            if (!this.mDataList.isEmpty()) {
                Hh().I(this.mDataList).C();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        NotificationUtils.z(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        Hh().K(true);
        this.mPageStartTimeStamp = System.currentTimeMillis();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        uo.r.l("quit_notification_detail_page", System.currentTimeMillis() - this.mPageStartTimeStamp);
        super.onStop();
        Hh().K(false);
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void subscribeToViewModel() {
        MutableLiveData<List<NotificationCategoryBean>> mutableLiveDataA = Hh().A();
        final yf0.l<List<NotificationCategoryBean>, pf0.j> lVar = new yf0.l<List<NotificationCategoryBean>, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotificationCategoryDetailActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<NotificationCategoryBean> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<NotificationCategoryBean> list) {
                NotificationNormalMsgAdapter notificationNormalMsgAdapter;
                Iterator<NotificationCategoryBean> it = list.iterator();
                boolean z11 = false;
                while (true) {
                    notificationNormalMsgAdapter = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    NotificationCategoryBean next = it.next();
                    if ((NotificationCategoryDetailActivity.this.mMsgCategory != 1 && NotificationCategoryDetailActivity.this.mMsgCategory == next.getMsgCategory()) || (NotificationCategoryDetailActivity.this.mMsgCategory == 1 && kotlin.jvm.internal.j.c(NotificationCategoryDetailActivity.this.mDeviceIdMD5, next.getDeviceIdMD5()))) {
                        NotificationCategoryDetailActivity.this.mImportantMsgData.clear();
                        NotificationCategoryDetailActivity.this.mDataList.clear();
                        if (NotificationCategoryDetailActivity.this.mMsgCategory == 4 || NotificationCategoryDetailActivity.this.mMsgCategory == 6) {
                            NotificationCategoryDetailActivity.this.mImportantMsgData.clear();
                            NotificationCategoryDetailActivity.this.mDataList.clear();
                            List<NotificationMsgBean> listF = next.f();
                            if (!(listF == null || listF.isEmpty())) {
                                NotificationCategoryDetailActivity.this.mDataList.addAll(listF);
                            }
                        } else {
                            NotificationCategoryDetailActivity.this.mImportantMsgData.clear();
                            NotificationCategoryDetailActivity.this.mDataList.clear();
                            List<NotificationMsgBean> listF2 = next.f();
                            if (listF2 != null) {
                                NotificationCategoryDetailActivity notificationCategoryDetailActivity = NotificationCategoryDetailActivity.this;
                                for (NotificationMsgBean notificationMsgBean : listF2) {
                                    if (notificationMsgBean != null) {
                                        EnumNotificationMsgType enumNotificationMsgTypeFromString = EnumNotificationMsgType.fromString(notificationMsgBean.getMsgType());
                                        kotlin.jvm.internal.j.g(enumNotificationMsgTypeFromString, "fromString(msgBean.msgType)");
                                        if (enumNotificationMsgTypeFromString.isImportantMsg() && !notificationMsgBean.isImpMsgReadFlag()) {
                                            notificationCategoryDetailActivity.mImportantMsgData.add(notificationMsgBean);
                                        }
                                        notificationCategoryDetailActivity.mDataList.add(notificationMsgBean);
                                    }
                                }
                            }
                        }
                        if (NotificationCategoryDetailActivity.this.mDataList.isEmpty() && NotificationCategoryDetailActivity.this.mImportantMsgData.isEmpty()) {
                            ActivityNotificationCenterBinding activityNotificationCenterBindingPh = NotificationCategoryDetailActivity.ph(NotificationCategoryDetailActivity.this);
                            activityNotificationCenterBindingPh.f28501d.setVisibility(8);
                            activityNotificationCenterBindingPh.f28505i.setVisibility(0);
                            NotificationNormalMsgAdapter notificationNormalMsgAdapter2 = NotificationCategoryDetailActivity.this.mAdapter;
                            if (notificationNormalMsgAdapter2 == null) {
                                kotlin.jvm.internal.j.y("mAdapter");
                            } else {
                                notificationNormalMsgAdapter = notificationNormalMsgAdapter2;
                            }
                            notificationNormalMsgAdapter.x0(0);
                            NotificationCategoryDetailActivity.ph(NotificationCategoryDetailActivity.this).f28500c.setVisibility(8);
                            NotificationCategoryDetailActivity.ph(NotificationCategoryDetailActivity.this).f28499b.f38311a.setVisibility(8);
                        } else {
                            ActivityNotificationCenterBinding activityNotificationCenterBindingPh2 = NotificationCategoryDetailActivity.ph(NotificationCategoryDetailActivity.this);
                            activityNotificationCenterBindingPh2.f28505i.setVisibility(8);
                            activityNotificationCenterBindingPh2.f28501d.setVisibility(0);
                            NotificationImportantMsgAdapter notificationImportantMsgAdapter = NotificationCategoryDetailActivity.this.mImportantMsgAdapter;
                            if (notificationImportantMsgAdapter == null) {
                                kotlin.jvm.internal.j.y("mImportantMsgAdapter");
                                notificationImportantMsgAdapter = null;
                            }
                            notificationImportantMsgAdapter.o0(NotificationUtils.y0(NotificationCategoryDetailActivity.this.mImportantMsgData));
                            NotificationCategoryDetailActivity notificationCategoryDetailActivity2 = NotificationCategoryDetailActivity.this;
                            notificationCategoryDetailActivity2.Mh(notificationCategoryDetailActivity2.mDataList);
                            NotificationNormalMsgAdapter notificationNormalMsgAdapter3 = NotificationCategoryDetailActivity.this.mAdapter;
                            if (notificationNormalMsgAdapter3 == null) {
                                kotlin.jvm.internal.j.y("mAdapter");
                                notificationNormalMsgAdapter3 = null;
                            }
                            if (notificationNormalMsgAdapter3.getMItemMode() == 0) {
                                NotificationCategoryDetailActivity notificationCategoryDetailActivity3 = NotificationCategoryDetailActivity.this;
                                notificationCategoryDetailActivity3.Nh(notificationCategoryDetailActivity3.Wh());
                                NotificationNormalMsgAdapter notificationNormalMsgAdapter4 = NotificationCategoryDetailActivity.this.mAdapter;
                                if (notificationNormalMsgAdapter4 == null) {
                                    kotlin.jvm.internal.j.y("mAdapter");
                                } else {
                                    notificationNormalMsgAdapter = notificationNormalMsgAdapter4;
                                }
                                notificationNormalMsgAdapter.x0(0);
                                NotificationCategoryDetailActivity.ph(NotificationCategoryDetailActivity.this).f28500c.setVisibility(8);
                            } else {
                                NotificationNormalMsgAdapter notificationNormalMsgAdapter5 = NotificationCategoryDetailActivity.this.mAdapter;
                                if (notificationNormalMsgAdapter5 == null) {
                                    kotlin.jvm.internal.j.y("mAdapter");
                                    notificationNormalMsgAdapter5 = null;
                                }
                                notificationNormalMsgAdapter5.x0(1);
                                NotificationCategoryDetailActivity notificationCategoryDetailActivity4 = NotificationCategoryDetailActivity.this;
                                NotificationNormalMsgAdapter notificationNormalMsgAdapter6 = notificationCategoryDetailActivity4.mAdapter;
                                if (notificationNormalMsgAdapter6 == null) {
                                    kotlin.jvm.internal.j.y("mAdapter");
                                } else {
                                    notificationNormalMsgAdapter = notificationNormalMsgAdapter6;
                                }
                                notificationCategoryDetailActivity4.Oh(notificationNormalMsgAdapter.v0().size());
                            }
                            NotificationCategoryDetailActivity.ph(NotificationCategoryDetailActivity.this).f28499b.f38311a.setVisibility(0);
                        }
                        z11 = true;
                    }
                }
                if (!z11) {
                    ActivityNotificationCenterBinding activityNotificationCenterBindingPh3 = NotificationCategoryDetailActivity.ph(NotificationCategoryDetailActivity.this);
                    activityNotificationCenterBindingPh3.f28505i.setVisibility(0);
                    activityNotificationCenterBindingPh3.f28501d.setVisibility(8);
                    NotificationNormalMsgAdapter notificationNormalMsgAdapter7 = NotificationCategoryDetailActivity.this.mAdapter;
                    if (notificationNormalMsgAdapter7 == null) {
                        kotlin.jvm.internal.j.y("mAdapter");
                    } else {
                        notificationNormalMsgAdapter = notificationNormalMsgAdapter7;
                    }
                    notificationNormalMsgAdapter.x0(0);
                    NotificationCategoryDetailActivity.ph(NotificationCategoryDetailActivity.this).f28500c.setVisibility(8);
                    NotificationCategoryDetailActivity.ph(NotificationCategoryDetailActivity.this).f28499b.f38311a.setVisibility(8);
                }
                if (NotificationCategoryDetailActivity.this.mFirstInitData) {
                    NotificationCategoryDetailActivity.this.mFirstInitData = false;
                    com.tplink.libbaseui.base.utils.f0.j();
                }
                if (NotificationCategoryDetailActivity.this.mIsRefreshing) {
                    NotificationCategoryDetailActivity.this.mIsRefreshing = false;
                    NotificationCategoryDetailActivity.ph(NotificationCategoryDetailActivity.this).f28504g.A();
                }
                NotificationCategoryDetailActivity.this.Gh();
            }
        };
        mutableLiveDataA.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationCategoryDetailActivity.Th(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataB = Hh().B();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotificationCategoryDetailActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                com.tplink.libbaseui.base.utils.f0.j();
                if (bool == null || !bool.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.A(NotificationCategoryDetailActivity.this, R.string.operation_failed_try_again);
                } else if (NotificationCategoryDetailActivity.this.mIsDeleteAllThisCategoryMsg) {
                    NotificationCategoryDetailActivity.this.mDataList.clear();
                }
                NotificationCategoryDetailActivity.this.Gh();
            }
        };
        liveDataB.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationCategoryDetailActivity.Uh(lVar2, obj);
            }
        });
        MutableLiveData<String> mutableLiveDataC = Hh().C();
        final yf0.l<String, pf0.j> lVar3 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotificationCategoryDetailActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                if (TextUtils.isEmpty(str)) {
                    com.tplink.libbaseui.base.utils.f0.A(NotificationCategoryDetailActivity.this, R.string.operation_failed_try_again);
                } else if (str != null) {
                    PrivacyPolicyActivity.INSTANCE.a(NotificationCategoryDetailActivity.this, str);
                }
            }
        };
        mutableLiveDataC.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationCategoryDetailActivity.Vh(lVar3, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataE = Hh().E();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotificationCategoryDetailActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (kotlin.jvm.internal.j.c(bool, Boolean.TRUE)) {
                    com.tplink.libbaseui.base.utils.f0.w(NotificationCategoryDetailActivity.this);
                } else {
                    com.tplink.libbaseui.base.utils.f0.j();
                }
            }
        };
        mutableLiveDataE.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationCategoryDetailActivity.Sh(lVar4, obj);
            }
        });
    }

    /* JADX INFO: compiled from: NotificationCategoryDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/home/message/NotificationCategoryDetailActivity$b", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PullToRefreshContainer.f {
        b() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            NotificationCategoryDetailActivity.this.mIsRefreshing = true;
            NotificationCategoryDetailActivity.this.Hh().F();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
