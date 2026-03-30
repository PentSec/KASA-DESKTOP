package com.tplink.iot.view.cloudvideo;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CloudStorageFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudStorageFragment f49535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f49537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f49538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f49539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f49540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f49541h;

    class a extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudStorageFragment f49542c;

        a(CloudStorageFragment cloudStorageFragment) {
            this.f49542c = cloudStorageFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49542c.gotoStorageService();
        }
    }

    class b extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudStorageFragment f49544c;

        b(CloudStorageFragment cloudStorageFragment) {
            this.f49544c = cloudStorageFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49544c.firstCloudVideoClicked();
        }
    }

    class c extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudStorageFragment f49546c;

        c(CloudStorageFragment cloudStorageFragment) {
            this.f49546c = cloudStorageFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49546c.secondCloudVideoClicked();
        }
    }

    class d extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudStorageFragment f49548c;

        d(CloudStorageFragment cloudStorageFragment) {
            this.f49548c = cloudStorageFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49548c.thirdCloudVideoClicked();
        }
    }

    class e extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudStorageFragment f49550c;

        e(CloudStorageFragment cloudStorageFragment) {
            this.f49550c = cloudStorageFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49550c.showVideoList();
        }
    }

    class f extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudStorageFragment f49552c;

        f(CloudStorageFragment cloudStorageFragment) {
            this.f49552c = cloudStorageFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49552c.onExpireClick();
        }
    }

    @UiThread
    public CloudStorageFragment_ViewBinding(CloudStorageFragment cloudStorageFragment, View view) {
        this.f49535b = cloudStorageFragment;
        View viewC = b.c.c(view, R.id.layout_play_storage_server, "field 'mCloudStorageView' and method 'gotoStorageService'");
        cloudStorageFragment.mCloudStorageView = viewC;
        this.f49536c = viewC;
        viewC.setOnClickListener(new a(cloudStorageFragment));
        cloudStorageFragment.mCloudStorageVideoListView = b.c.c(view, R.id.layout_play_storage_server_video_list, "field 'mCloudStorageVideoListView'");
        cloudStorageFragment.mEmptyView = b.c.c(view, R.id.layout_cloud_video_list_empty, "field 'mEmptyView'");
        cloudStorageFragment.mCloudVideoListView = b.c.c(view, R.id.ll_cloud_video_list, "field 'mCloudVideoListView'");
        cloudStorageFragment.mCloudStorageTitleTv = (TextView) b.c.d(view, R.id.tv_cloud_storage_title, "field 'mCloudStorageTitleTv'", TextView.class);
        cloudStorageFragment.mCloudStorageContentTv = (TextView) b.c.d(view, R.id.tv_cloud_storage_content, "field 'mCloudStorageContentTv'", TextView.class);
        cloudStorageFragment.mCloudStorageConfirmTv = (TextView) b.c.d(view, R.id.tv_confirm, "field 'mCloudStorageConfirmTv'", TextView.class);
        cloudStorageFragment.mFirstCloudVideoView = b.c.c(view, R.id.ll_first_cloud_video, "field 'mFirstCloudVideoView'");
        cloudStorageFragment.mSecondCloudVideoView = b.c.c(view, R.id.ll_second_cloud_video, "field 'mSecondCloudVideoView'");
        cloudStorageFragment.mThirdCloudVideoView = b.c.c(view, R.id.ll_third_cloud_video, "field 'mThirdCloudVideoView'");
        View viewC2 = b.c.c(view, R.id.iv_first_cloud_video, "field 'mFirstCloudVideoIv' and method 'firstCloudVideoClicked'");
        cloudStorageFragment.mFirstCloudVideoIv = (ImageView) b.c.b(viewC2, R.id.iv_first_cloud_video, "field 'mFirstCloudVideoIv'", ImageView.class);
        this.f49537d = viewC2;
        viewC2.setOnClickListener(new b(cloudStorageFragment));
        View viewC3 = b.c.c(view, R.id.iv_second_cloud_video, "field 'mSecondCloudVideoIv' and method 'secondCloudVideoClicked'");
        cloudStorageFragment.mSecondCloudVideoIv = (ImageView) b.c.b(viewC3, R.id.iv_second_cloud_video, "field 'mSecondCloudVideoIv'", ImageView.class);
        this.f49538e = viewC3;
        viewC3.setOnClickListener(new c(cloudStorageFragment));
        View viewC4 = b.c.c(view, R.id.iv_third_cloud_video, "field 'mThirdCloudVideoIv' and method 'thirdCloudVideoClicked'");
        cloudStorageFragment.mThirdCloudVideoIv = (ImageView) b.c.b(viewC4, R.id.iv_third_cloud_video, "field 'mThirdCloudVideoIv'", ImageView.class);
        this.f49539f = viewC4;
        viewC4.setOnClickListener(new d(cloudStorageFragment));
        cloudStorageFragment.mFirstCloudNoVideoIv = (ImageView) b.c.d(view, R.id.iv_first_cloud_no_video, "field 'mFirstCloudNoVideoIv'", ImageView.class);
        cloudStorageFragment.mSecondCloudNoVideoIv = (ImageView) b.c.d(view, R.id.iv_second_cloud_no_video, "field 'mSecondCloudNoVideoIv'", ImageView.class);
        cloudStorageFragment.mThirdCloudNoVideoIv = (ImageView) b.c.d(view, R.id.iv_third_cloud_no_video, "field 'mThirdCloudNoVideoIv'", ImageView.class);
        cloudStorageFragment.mFirstCloudVideoTv = (TextView) b.c.d(view, R.id.tv_first_cloud_video_record_time, "field 'mFirstCloudVideoTv'", TextView.class);
        cloudStorageFragment.mSecondCloudVideoTv = (TextView) b.c.d(view, R.id.tv_second_cloud_video_record_time, "field 'mSecondCloudVideoTv'", TextView.class);
        cloudStorageFragment.mThirdCloudVideoTv = (TextView) b.c.d(view, R.id.tv_third_cloud_video_record_time, "field 'mThirdCloudVideoTv'", TextView.class);
        cloudStorageFragment.mExpireTimeTv = (TextView) b.c.d(view, R.id.tv_cloud_service_expires_time, "field 'mExpireTimeTv'", TextView.class);
        cloudStorageFragment.mCloseIv = (ImageView) b.c.d(view, R.id.iv_cloud_service_close, "field 'mCloseIv'", ImageView.class);
        cloudStorageFragment.mNewDailySummaryPoint = (ImageView) b.c.d(view, R.id.iv_new_daily_summary_red_point, "field 'mNewDailySummaryPoint'", ImageView.class);
        View viewC5 = b.c.c(view, R.id.more_tv, "method 'showVideoList'");
        this.f49540g = viewC5;
        viewC5.setOnClickListener(new e(cloudStorageFragment));
        View viewC6 = b.c.c(view, R.id.rl_cloud_storage_service, "method 'onExpireClick'");
        this.f49541h = viewC6;
        viewC6.setOnClickListener(new f(cloudStorageFragment));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        CloudStorageFragment cloudStorageFragment = this.f49535b;
        if (cloudStorageFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f49535b = null;
        cloudStorageFragment.mCloudStorageView = null;
        cloudStorageFragment.mCloudStorageVideoListView = null;
        cloudStorageFragment.mEmptyView = null;
        cloudStorageFragment.mCloudVideoListView = null;
        cloudStorageFragment.mCloudStorageTitleTv = null;
        cloudStorageFragment.mCloudStorageContentTv = null;
        cloudStorageFragment.mCloudStorageConfirmTv = null;
        cloudStorageFragment.mFirstCloudVideoView = null;
        cloudStorageFragment.mSecondCloudVideoView = null;
        cloudStorageFragment.mThirdCloudVideoView = null;
        cloudStorageFragment.mFirstCloudVideoIv = null;
        cloudStorageFragment.mSecondCloudVideoIv = null;
        cloudStorageFragment.mThirdCloudVideoIv = null;
        cloudStorageFragment.mFirstCloudNoVideoIv = null;
        cloudStorageFragment.mSecondCloudNoVideoIv = null;
        cloudStorageFragment.mThirdCloudNoVideoIv = null;
        cloudStorageFragment.mFirstCloudVideoTv = null;
        cloudStorageFragment.mSecondCloudVideoTv = null;
        cloudStorageFragment.mThirdCloudVideoTv = null;
        cloudStorageFragment.mExpireTimeTv = null;
        cloudStorageFragment.mCloseIv = null;
        cloudStorageFragment.mNewDailySummaryPoint = null;
        this.f49536c.setOnClickListener(null);
        this.f49536c = null;
        this.f49537d.setOnClickListener(null);
        this.f49537d = null;
        this.f49538e.setOnClickListener(null);
        this.f49538e = null;
        this.f49539f.setOnClickListener(null);
        this.f49539f = null;
        this.f49540g.setOnClickListener(null);
        this.f49540g = null;
        this.f49541h.setOnClickListener(null);
        this.f49541h = null;
    }
}
