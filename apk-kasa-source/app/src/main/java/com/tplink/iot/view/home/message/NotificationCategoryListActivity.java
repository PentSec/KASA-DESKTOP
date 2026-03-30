package com.tplink.iot.view.home.message;

import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.iot.adapter.home.NotificationCategoryMsgAdapter;
import com.tplink.iot.adapter.home.NotificationImportantMsgAdapter;
import com.tplink.iot.base.BaseAutoSizeActivity;
import com.tplink.iot.databinding.ActivityNotificationCenterV2Binding;
import com.tplink.iot.model.notification.NotificationCategoryBean;
import com.tplink.iot.viewmodel.home.NotificationCenterViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationCategoryListActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b=\u0010>J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0014J\b\u0010\u000f\u001a\u00020\u0004H\u0014J\b\u0010\u0010\u001a\u00020\u0004H\u0014J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/tplink/iot/view/home/message/NotificationCategoryListActivity;", "Lcom/tplink/iot/base/BaseAutoSizeActivity;", "Lcom/tplink/iot/databinding/ActivityNotificationCenterV2Binding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "yh", "xh", "zh", "", "getLayoutId", "Landroid/view/View;", "eh", "initView", "loadData", "onStart", "onResume", "onStop", "view", "onClick", "setupDataBinding", "subscribeToViewModel", "", "Lcom/tplink/cloud/bean/push/NotificationMsgBean;", "c", "Ljava/util/List;", "mImportantMsgData", "Lcom/tplink/iot/model/notification/e;", "d", "mCategoryMsgData", "Lcom/tplink/iot/adapter/home/NotificationImportantMsgAdapter;", "e", "Lcom/tplink/iot/adapter/home/NotificationImportantMsgAdapter;", "mImportantMsgAdapter", "Lcom/tplink/iot/adapter/home/NotificationCategoryMsgAdapter;", "f", "Lcom/tplink/iot/adapter/home/NotificationCategoryMsgAdapter;", "mCategoryMsgAdapter", "", "g", "Z", "mIsFoldClose", "i", "mIsRefreshing", "Ljava/util/concurrent/atomic/AtomicInteger;", "k", "Ljava/util/concurrent/atomic/AtomicInteger;", "mDataFetchCount", "", "o", "J", "mPageStartTimeStamp", "", "p", "Ljava/lang/String;", "mTaskId", "Lcom/tplink/iot/viewmodel/home/NotificationCenterViewModel;", "q", "Lpf0/f;", "wh", "()Lcom/tplink/iot/viewmodel/home/NotificationCenterViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationCategoryListActivity extends BaseAutoSizeActivity<ActivityNotificationCenterV2Binding> implements View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private NotificationImportantMsgAdapter mImportantMsgAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private NotificationCategoryMsgAdapter mCategoryMsgAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsRefreshing;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private long mPageStartTimeStamp;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String mTaskId;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f50847r = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<NotificationMsgBean> mImportantMsgData = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<NotificationCategoryBean> mCategoryMsgData = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFoldClose = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private AtomicInteger mDataFetchCount = new AtomicInteger(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<NotificationCenterViewModel>() { // from class: com.tplink.iot.view.home.message.NotificationCategoryListActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final NotificationCenterViewModel invoke() {
            return (NotificationCenterViewModel) new ViewModelProvider(this.this$0).get(NotificationCenterViewModel.class);
        }
    });

    /* JADX INFO: compiled from: NotificationCategoryListActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/view/home/message/NotificationCategoryListActivity$b", "Lcom/tplink/iot/adapter/home/NotificationImportantMsgAdapter$b;", "Lpf0/j;", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements NotificationImportantMsgAdapter.b {
        b() {
        }

        @Override // com.tplink.iot.adapter.home.NotificationImportantMsgAdapter.b
        public void d() {
            if (NotificationCategoryListActivity.this.mIsFoldClose) {
                NotificationCategoryListActivity.this.mIsFoldClose = false;
                NotificationCategoryListActivity.this.zh();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(NotificationCategoryListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsFoldClose = true;
        this$0.zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityNotificationCenterV2Binding jh(NotificationCategoryListActivity notificationCategoryListActivity) {
        return notificationCategoryListActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationCenterViewModel wh() {
        return (NotificationCenterViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void xh() {
        ActivityNotificationCenterV2Binding mBinding = getMBinding();
        mBinding.f28517f.setVisibility(8);
        mBinding.f28512a.setVisibility(8);
        NotificationImportantMsgAdapter notificationImportantMsgAdapter = this.mImportantMsgAdapter;
        if (notificationImportantMsgAdapter == null) {
            kotlin.jvm.internal.j.y("mImportantMsgAdapter");
            notificationImportantMsgAdapter = null;
        }
        notificationImportantMsgAdapter.o0(this.mImportantMsgData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yh() {
        if (this.mImportantMsgData.isEmpty() && this.mCategoryMsgData.isEmpty()) {
            ActivityNotificationCenterV2Binding mBinding = getMBinding();
            mBinding.f28522p.setVisibility(0);
            mBinding.f28513b.setVisibility(8);
        } else {
            ActivityNotificationCenterV2Binding mBinding2 = getMBinding();
            mBinding2.f28522p.setVisibility(8);
            mBinding2.f28513b.setVisibility(0);
        }
        if (this.mDataFetchCount.incrementAndGet() == 2) {
            uo.r.f(this.mImportantMsgData.size(), this.mCategoryMsgData.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zh() {
        ActivityNotificationCenterV2Binding mBinding = getMBinding();
        NotificationImportantMsgAdapter notificationImportantMsgAdapter = null;
        if (!this.mIsFoldClose) {
            mBinding.f28517f.setVisibility(0);
            mBinding.f28512a.setVisibility(8);
            mBinding.f28517f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.home.message.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotificationCategoryListActivity.Ah(this.f50930a, view);
                }
            });
            NotificationImportantMsgAdapter notificationImportantMsgAdapter2 = this.mImportantMsgAdapter;
            if (notificationImportantMsgAdapter2 == null) {
                kotlin.jvm.internal.j.y("mImportantMsgAdapter");
                notificationImportantMsgAdapter2 = null;
            }
            notificationImportantMsgAdapter2.u0(0);
            NotificationImportantMsgAdapter notificationImportantMsgAdapter3 = this.mImportantMsgAdapter;
            if (notificationImportantMsgAdapter3 == null) {
                kotlin.jvm.internal.j.y("mImportantMsgAdapter");
            } else {
                notificationImportantMsgAdapter = notificationImportantMsgAdapter3;
            }
            notificationImportantMsgAdapter.o0(this.mImportantMsgData);
            return;
        }
        mBinding.f28517f.setVisibility(8);
        mBinding.f28512a.setVisibility(0);
        NotificationImportantMsgAdapter notificationImportantMsgAdapter4 = this.mImportantMsgAdapter;
        if (notificationImportantMsgAdapter4 == null) {
            kotlin.jvm.internal.j.y("mImportantMsgAdapter");
            notificationImportantMsgAdapter4 = null;
        }
        notificationImportantMsgAdapter4.u0(1);
        NotificationImportantMsgAdapter notificationImportantMsgAdapter5 = this.mImportantMsgAdapter;
        if (notificationImportantMsgAdapter5 == null) {
            kotlin.jvm.internal.j.y("mImportantMsgAdapter");
            notificationImportantMsgAdapter5 = null;
        }
        notificationImportantMsgAdapter5.o0(kotlin.collections.r.n(this.mImportantMsgData.get(0)));
        NotificationImportantMsgAdapter notificationImportantMsgAdapter6 = this.mImportantMsgAdapter;
        if (notificationImportantMsgAdapter6 == null) {
            kotlin.jvm.internal.j.y("mImportantMsgAdapter");
        } else {
            notificationImportantMsgAdapter = notificationImportantMsgAdapter6;
        }
        notificationImportantMsgAdapter.v0(new b());
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public View eh() {
        LinearLayout linearLayout = getMBinding().f28518g;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.llToolbar");
        return linearLayout;
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public int getLayoutId() {
        return R.layout.activity_notification_center_v2;
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void initView() {
        this.mImportantMsgAdapter = new NotificationImportantMsgAdapter(R.layout.item_notification_important_msg, wh(), 1);
        this.mCategoryMsgAdapter = new NotificationCategoryMsgAdapter(R.layout.item_notification_category_msg, wh());
        ActivityNotificationCenterV2Binding mBinding = getMBinding();
        mBinding.f28520k.setLayoutManager(new LinearLayoutManager(this));
        mBinding.f28519i.setLayoutManager(new LinearLayoutManager(this));
        PullToRefreshContainer pullToRefreshContainer = mBinding.f28521o;
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        pullToRefreshContainer.setEnableFooter(false);
        pullToRefreshContainer.setListener(new a());
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void loadData() {
        getMBinding().f28521o.e();
        this.mTaskId = getIntent().getStringExtra(ax.a.f879a);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            finish();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_setting) {
            uo.r.m();
            gotoActivity(NotificationSettingActivity.class);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        NotificationUtils.z(this);
        String str = this.mTaskId;
        if (str != null) {
            e70.e.t().e(str);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        wh().K(true);
        this.mPageStartTimeStamp = System.currentTimeMillis();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        uo.r.l("quit_notification_page", System.currentTimeMillis() - this.mPageStartTimeStamp);
        super.onStop();
        wh().K(false);
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void setupDataBinding() {
        ActivityNotificationCenterV2Binding mBinding = getMBinding();
        mBinding.e(wh());
        mBinding.d(this);
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void subscribeToViewModel() {
        MutableLiveData<List<NotificationMsgBean>> mutableLiveDataD = wh().D();
        final yf0.l<List<NotificationMsgBean>, pf0.j> lVar = new yf0.l<List<NotificationMsgBean>, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotificationCategoryListActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<NotificationMsgBean> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<NotificationMsgBean> list) {
                if (list != null) {
                    NotificationCategoryListActivity.this.mImportantMsgData.clear();
                    List<NotificationMsgBean> list2 = list;
                    if (!list2.isEmpty()) {
                        NotificationCategoryListActivity.this.mImportantMsgData.addAll(list2);
                    }
                }
                if (NotificationCategoryListActivity.this.mImportantMsgData.size() > 3) {
                    NotificationCategoryListActivity.this.zh();
                } else {
                    NotificationCategoryListActivity.this.xh();
                }
                RecyclerView recyclerView = NotificationCategoryListActivity.jh(NotificationCategoryListActivity.this).f28520k;
                NotificationImportantMsgAdapter notificationImportantMsgAdapter = NotificationCategoryListActivity.this.mImportantMsgAdapter;
                if (notificationImportantMsgAdapter == null) {
                    kotlin.jvm.internal.j.y("mImportantMsgAdapter");
                    notificationImportantMsgAdapter = null;
                }
                recyclerView.setAdapter(notificationImportantMsgAdapter);
                NotificationCategoryListActivity.this.yh();
            }
        };
        mutableLiveDataD.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationCategoryListActivity.Bh(lVar, obj);
            }
        });
        MutableLiveData<List<NotificationCategoryBean>> mutableLiveDataA = wh().A();
        final yf0.l<List<NotificationCategoryBean>, pf0.j> lVar2 = new yf0.l<List<NotificationCategoryBean>, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotificationCategoryListActivity.subscribeToViewModel.2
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
                if (NotificationCategoryListActivity.this.mIsRefreshing) {
                    NotificationCategoryListActivity.this.mIsRefreshing = false;
                    NotificationCategoryListActivity.jh(NotificationCategoryListActivity.this).f28521o.A();
                }
                if (list != null) {
                    NotificationCategoryListActivity.this.mCategoryMsgData.clear();
                    List<NotificationCategoryBean> list2 = list;
                    if (!list2.isEmpty()) {
                        NotificationCategoryListActivity.this.mCategoryMsgData.addAll(list2);
                    }
                }
                RecyclerView recyclerView = NotificationCategoryListActivity.jh(NotificationCategoryListActivity.this).f28519i;
                NotificationCategoryMsgAdapter notificationCategoryMsgAdapter = NotificationCategoryListActivity.this.mCategoryMsgAdapter;
                NotificationCategoryMsgAdapter notificationCategoryMsgAdapter2 = null;
                if (notificationCategoryMsgAdapter == null) {
                    kotlin.jvm.internal.j.y("mCategoryMsgAdapter");
                    notificationCategoryMsgAdapter = null;
                }
                recyclerView.setAdapter(notificationCategoryMsgAdapter);
                NotificationCategoryMsgAdapter notificationCategoryMsgAdapter3 = NotificationCategoryListActivity.this.mCategoryMsgAdapter;
                if (notificationCategoryMsgAdapter3 == null) {
                    kotlin.jvm.internal.j.y("mCategoryMsgAdapter");
                } else {
                    notificationCategoryMsgAdapter2 = notificationCategoryMsgAdapter3;
                }
                notificationCategoryMsgAdapter2.o0(NotificationCategoryListActivity.this.mCategoryMsgData);
                NotificationCategoryListActivity.this.yh();
            }
        };
        mutableLiveDataA.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationCategoryListActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataB = wh().B();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotificationCategoryListActivity.subscribeToViewModel.3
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
                if (bool == null || !kotlin.jvm.internal.j.c(bool, Boolean.FALSE)) {
                    return;
                }
                com.tplink.libbaseui.base.utils.f0.A(NotificationCategoryListActivity.this, R.string.operation_failed_try_again);
            }
        };
        liveDataB.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationCategoryListActivity.Ch(lVar3, obj);
            }
        });
    }

    /* JADX INFO: compiled from: NotificationCategoryListActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/home/message/NotificationCategoryListActivity$a", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements PullToRefreshContainer.f {
        a() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            NotificationCategoryListActivity.this.mIsRefreshing = true;
            NotificationCategoryListActivity.this.wh().F();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
