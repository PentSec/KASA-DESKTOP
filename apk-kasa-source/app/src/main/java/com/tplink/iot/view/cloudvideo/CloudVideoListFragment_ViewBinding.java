package com.tplink.iot.view.cloudvideo;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import com.tplink.iot.widget.calendar.TPCalendarView;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.calendar.scrollCalendar.ScrollCalendar;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes5.dex */
public class CloudVideoListFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudVideoListFragment f49588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f49590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f49591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f49592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f49593g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f49594h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f49595i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f49596j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f49597k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f49598l;

    class a extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudVideoListFragment f49599c;

        a(CloudVideoListFragment cloudVideoListFragment) {
            this.f49599c = cloudVideoListFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49599c.onClickDelete();
        }
    }

    class b extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudVideoListFragment f49601c;

        b(CloudVideoListFragment cloudVideoListFragment) {
            this.f49601c = cloudVideoListFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49601c.hideDateSelector();
        }
    }

    class c extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudVideoListFragment f49603c;

        c(CloudVideoListFragment cloudVideoListFragment) {
            this.f49603c = cloudVideoListFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49603c.dateMoveForward();
        }
    }

    class d extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudVideoListFragment f49605c;

        d(CloudVideoListFragment cloudVideoListFragment) {
            this.f49605c = cloudVideoListFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49605c.hideDateSelector();
        }
    }

    class e extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudVideoListFragment f49607c;

        e(CloudVideoListFragment cloudVideoListFragment) {
            this.f49607c = cloudVideoListFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49607c.dateCurDate();
        }
    }

    class f extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudVideoListFragment f49609c;

        f(CloudVideoListFragment cloudVideoListFragment) {
            this.f49609c = cloudVideoListFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49609c.dateToday();
        }
    }

    class g extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudVideoListFragment f49611c;

        g(CloudVideoListFragment cloudVideoListFragment) {
            this.f49611c = cloudVideoListFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49611c.enterSelectMode();
        }
    }

    class h extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudVideoListFragment f49613c;

        h(CloudVideoListFragment cloudVideoListFragment) {
            this.f49613c = cloudVideoListFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49613c.dateMoveBackward();
        }
    }

    class i extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudVideoListFragment f49615c;

        i(CloudVideoListFragment cloudVideoListFragment) {
            this.f49615c = cloudVideoListFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49615c.handleClickDailySummaryBtn();
        }
    }

    class j extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudVideoListFragment f49617c;

        j(CloudVideoListFragment cloudVideoListFragment) {
            this.f49617c = cloudVideoListFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49617c.onClickShare();
        }
    }

    @UiThread
    public CloudVideoListFragment_ViewBinding(CloudVideoListFragment cloudVideoListFragment, View view) {
        this.f49588b = cloudVideoListFragment;
        cloudVideoListFragment.mToolbar = (Toolbar) b.c.d(view, R.id.toolbar, "field 'mToolbar'", Toolbar.class);
        cloudVideoListFragment.mCloudVideoRv = (RecyclerView) b.c.d(view, R.id.recycle_cloud_video_list, "field 'mCloudVideoRv'", RecyclerView.class);
        cloudVideoListFragment.mCloudVideoListEmptyView = b.c.c(view, R.id.layout_cloud_video_list_empty, "field 'mCloudVideoListEmptyView'");
        cloudVideoListFragment.mCloudVideoPlayView = b.c.c(view, R.id.cloud_video_play_layout, "field 'mCloudVideoPlayView'");
        cloudVideoListFragment.mDateSelectWidget = (LinearLayout) b.c.d(view, R.id.ll_date_select_widget, "field 'mDateSelectWidget'", LinearLayout.class);
        View viewC = b.c.c(view, R.id.shadow_view, "field 'mShadowView' and method 'hideDateSelector'");
        cloudVideoListFragment.mShadowView = viewC;
        this.f49589c = viewC;
        viewC.setOnClickListener(new b(cloudVideoListFragment));
        View viewC2 = b.c.c(view, R.id.date_move_forward, "field 'mNextMonthIv' and method 'dateMoveForward'");
        cloudVideoListFragment.mNextMonthIv = (ImageView) b.c.b(viewC2, R.id.date_move_forward, "field 'mNextMonthIv'", ImageView.class);
        this.f49590d = viewC2;
        viewC2.setOnClickListener(new c(cloudVideoListFragment));
        cloudVideoListFragment.mScrollCalendar = (ScrollCalendar) b.c.d(view, R.id.scroll_calendar, "field 'mScrollCalendar'", ScrollCalendar.class);
        View viewC3 = b.c.c(view, R.id.date_index_back, "field 'mDataIndexBackIv' and method 'hideDateSelector'");
        cloudVideoListFragment.mDataIndexBackIv = (ImageView) b.c.b(viewC3, R.id.date_index_back, "field 'mDataIndexBackIv'", ImageView.class);
        this.f49591e = viewC3;
        viewC3.setOnClickListener(new d(cloudVideoListFragment));
        View viewC4 = b.c.c(view, R.id.date_cur_date, "field 'mDataCurDateTv' and method 'dateCurDate'");
        cloudVideoListFragment.mDataCurDateTv = (TextView) b.c.b(viewC4, R.id.date_cur_date, "field 'mDataCurDateTv'", TextView.class);
        this.f49592f = viewC4;
        viewC4.setOnClickListener(new e(cloudVideoListFragment));
        View viewC5 = b.c.c(view, R.id.date_today, "field 'mDateToday' and method 'dateToday'");
        cloudVideoListFragment.mDateToday = (TextView) b.c.b(viewC5, R.id.date_today, "field 'mDateToday'", TextView.class);
        this.f49593g = viewC5;
        viewC5.setOnClickListener(new f(cloudVideoListFragment));
        cloudVideoListFragment.mDateSelectorView = b.c.c(view, R.id.cloud_video_date_selector, "field 'mDateSelectorView'");
        View viewC6 = b.c.c(view, R.id.iv_edit, "field 'mEditBtn' and method 'enterSelectMode'");
        cloudVideoListFragment.mEditBtn = (ImageView) b.c.b(viewC6, R.id.iv_edit, "field 'mEditBtn'", ImageView.class);
        this.f49594h = viewC6;
        viewC6.setOnClickListener(new g(cloudVideoListFragment));
        cloudVideoListFragment.mSelectDateTopBar = b.c.c(view, R.id.select_date_top_bar, "field 'mSelectDateTopBar'");
        View viewC7 = b.c.c(view, R.id.date_move_backward, "field 'mNextIv' and method 'dateMoveBackward'");
        cloudVideoListFragment.mNextIv = (ImageView) b.c.b(viewC7, R.id.date_move_backward, "field 'mNextIv'", ImageView.class);
        this.f49595i = viewC7;
        viewC7.setOnClickListener(new h(cloudVideoListFragment));
        cloudVideoListFragment.mRefreshLayout = (TPSmartRefreshLayout) b.c.d(view, R.id.cloud_video_list_refresh_container, "field 'mRefreshLayout'", TPSmartRefreshLayout.class);
        View viewC8 = b.c.c(view, R.id.btn_into_daily_summary, "field 'mBtnIntoDailySummary' and method 'handleClickDailySummaryBtn'");
        cloudVideoListFragment.mBtnIntoDailySummary = viewC8;
        this.f49596j = viewC8;
        viewC8.setOnClickListener(new i(cloudVideoListFragment));
        cloudVideoListFragment.mDailySummaryIntoInfo = (TextView) b.c.d(view, R.id.tv_daily_summary_into_info, "field 'mDailySummaryIntoInfo'", TextView.class);
        cloudVideoListFragment.mNewDailySummaryPoint = (ImageView) b.c.d(view, R.id.iv_new_daily_summary_red_point, "field 'mNewDailySummaryPoint'", ImageView.class);
        cloudVideoListFragment.mDailySummaryCanaryFlag = (TextView) b.c.d(view, R.id.tv_summary_canary_lable, "field 'mDailySummaryCanaryFlag'", TextView.class);
        cloudVideoListFragment.mTPCalendar = (TPCalendarView) b.c.d(view, R.id.calendar, "field 'mTPCalendar'", TPCalendarView.class);
        cloudVideoListFragment.mTPCalendarCover = b.c.c(view, R.id.v_calendar_cover, "field 'mTPCalendarCover'");
        cloudVideoListFragment.mBottomOperationView = b.c.c(view, R.id.fl_bottom_operation_view, "field 'mBottomOperationView'");
        cloudVideoListFragment.toastView = (ToastTipBarView) b.c.d(view, R.id.toast_shared_cloud_video_up_to_limit, "field 'toastView'", ToastTipBarView.class);
        View viewC9 = b.c.c(view, R.id.tv_device_share, "method 'onClickShare'");
        this.f49597k = viewC9;
        viewC9.setOnClickListener(new j(cloudVideoListFragment));
        View viewC10 = b.c.c(view, R.id.tv_move_location, "method 'onClickDelete'");
        this.f49598l = viewC10;
        viewC10.setOnClickListener(new a(cloudVideoListFragment));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        CloudVideoListFragment cloudVideoListFragment = this.f49588b;
        if (cloudVideoListFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f49588b = null;
        cloudVideoListFragment.mToolbar = null;
        cloudVideoListFragment.mCloudVideoRv = null;
        cloudVideoListFragment.mCloudVideoListEmptyView = null;
        cloudVideoListFragment.mCloudVideoPlayView = null;
        cloudVideoListFragment.mDateSelectWidget = null;
        cloudVideoListFragment.mShadowView = null;
        cloudVideoListFragment.mNextMonthIv = null;
        cloudVideoListFragment.mScrollCalendar = null;
        cloudVideoListFragment.mDataIndexBackIv = null;
        cloudVideoListFragment.mDataCurDateTv = null;
        cloudVideoListFragment.mDateToday = null;
        cloudVideoListFragment.mDateSelectorView = null;
        cloudVideoListFragment.mEditBtn = null;
        cloudVideoListFragment.mSelectDateTopBar = null;
        cloudVideoListFragment.mNextIv = null;
        cloudVideoListFragment.mRefreshLayout = null;
        cloudVideoListFragment.mBtnIntoDailySummary = null;
        cloudVideoListFragment.mDailySummaryIntoInfo = null;
        cloudVideoListFragment.mNewDailySummaryPoint = null;
        cloudVideoListFragment.mDailySummaryCanaryFlag = null;
        cloudVideoListFragment.mTPCalendar = null;
        cloudVideoListFragment.mTPCalendarCover = null;
        cloudVideoListFragment.mBottomOperationView = null;
        cloudVideoListFragment.toastView = null;
        this.f49589c.setOnClickListener(null);
        this.f49589c = null;
        this.f49590d.setOnClickListener(null);
        this.f49590d = null;
        this.f49591e.setOnClickListener(null);
        this.f49591e = null;
        this.f49592f.setOnClickListener(null);
        this.f49592f = null;
        this.f49593g.setOnClickListener(null);
        this.f49593g = null;
        this.f49594h.setOnClickListener(null);
        this.f49594h = null;
        this.f49595i.setOnClickListener(null);
        this.f49595i = null;
        this.f49596j.setOnClickListener(null);
        this.f49596j = null;
        this.f49597k.setOnClickListener(null);
        this.f49597k = null;
        this.f49598l.setOnClickListener(null);
        this.f49598l = null;
    }
}
