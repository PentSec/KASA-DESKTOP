package com.tplink.iot.adapter.cloudvideo;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.request.g;
import com.tplink.iot.widget.viewgroup.DetectionListView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.model.cloudvideo.CloudVideoItem;
import com.tplink.libbaseui.base.utils.a0;
import com.tplink.libiotcloud.bean.cloudvideo.PartCloudVideoSecure;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import uo.z;
import z70.t;

/* JADX INFO: loaded from: classes4.dex */
public class CloudVideoListAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected b f23761k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected c f23762o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Context f23763p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d f23764q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f23769x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f23771z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23753a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23754b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23755c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23756d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f23757e = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23759g = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<CloudVideoItem> f23765r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List<CloudVideoItem> f23766s = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<Integer> f23767v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<CloudVideoItem> f23768w = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f23770y = false;
    private boolean B = false;
    private String H = "";
    private boolean I = n00.a.d(AppContext.f64084c);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<CloudVideoItem> f23758f = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f23760i = 0;
    private g A = new g().g0(R.mipmap.cloud_video_thumbnail_backgroud).n(R.mipmap.cloud_video_thumbnail_backgroud).j(h.f2867d);

    class HeaderViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        @BindView
        ImageView mCloudServiceExpireCloseIv;

        @BindView
        TextView mCloudServiceExpireTv;

        public HeaderViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
            view.setOnClickListener(this);
        }

        @OnClick
        void close() {
            CloudVideoListAdapter cloudVideoListAdapter = CloudVideoListAdapter.this;
            if (cloudVideoListAdapter.f23760i != 1 && cloudVideoListAdapter.f23770y) {
                CloudVideoListAdapter.this.J();
                z.H(CloudVideoListAdapter.this.H, "cloudvideo");
                if (CloudVideoListAdapter.this.f23764q != null) {
                    CloudVideoListAdapter.this.f23764q.V5();
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int adapterPosition = getAdapterPosition();
            if (CloudVideoListAdapter.this.getItemViewType(adapterPosition) != 0 || CloudVideoListAdapter.this.f23764q == null) {
                return;
            }
            CloudVideoListAdapter.this.f23764q.g8((CloudVideoItem) CloudVideoListAdapter.this.f23766s.get(adapterPosition));
        }
    }

    public class HeaderViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private HeaderViewHolder f23773b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private View f23774c;

        /* JADX INFO: compiled from: CloudVideoListAdapter$HeaderViewHolder_ViewBinding.java */
        class a extends b.b {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ HeaderViewHolder f23775c;

            a(HeaderViewHolder headerViewHolder) {
                this.f23775c = headerViewHolder;
            }

            @Override // b.b
            public void b(View view) {
                this.f23775c.close();
            }
        }

        @UiThread
        public HeaderViewHolder_ViewBinding(HeaderViewHolder headerViewHolder, View view) {
            this.f23773b = headerViewHolder;
            headerViewHolder.mCloudServiceExpireTv = (TextView) b.c.d(view, R.id.tv_cloud_service_expire_content, "field 'mCloudServiceExpireTv'", TextView.class);
            View viewC = b.c.c(view, R.id.iv_cloud_service_expire_close, "field 'mCloudServiceExpireCloseIv' and method 'close'");
            headerViewHolder.mCloudServiceExpireCloseIv = (ImageView) b.c.b(viewC, R.id.iv_cloud_service_expire_close, "field 'mCloudServiceExpireCloseIv'", ImageView.class);
            this.f23774c = viewC;
            viewC.setOnClickListener(new a(headerViewHolder));
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            HeaderViewHolder headerViewHolder = this.f23773b;
            if (headerViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23773b = null;
            headerViewHolder.mCloudServiceExpireTv = null;
            headerViewHolder.mCloudServiceExpireCloseIv = null;
            this.f23774c.setOnClickListener(null);
            this.f23774c = null;
        }
    }

    class TitleViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mTitleTv;

        public TitleViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class TitleViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TitleViewHolder f23778b;

        @UiThread
        public TitleViewHolder_ViewBinding(TitleViewHolder titleViewHolder, View view) {
            this.f23778b = titleViewHolder;
            titleViewHolder.mTitleTv = (TextView) b.c.d(view, R.id.tv_title, "field 'mTitleTv'", TextView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            TitleViewHolder titleViewHolder = this.f23778b;
            if (titleViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23778b = null;
            titleViewHolder.mTitleTv = null;
        }
    }

    class VideoViewHolder extends RecyclerView.ViewHolder implements View.OnLongClickListener, View.OnClickListener {

        @BindView
        DetectionListView mDetectionTypeIv;

        @BindView
        ImageView mNoImage;

        @BindView
        ImageView mNoVideoIv;

        @BindView
        ImageView mPlayVideoIv;

        @BindView
        TextView mRecordTimeTv;

        @BindView
        ImageView mSelectIv;

        @BindView
        ImageView mVideoIv;

        public VideoViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
            view.setOnClickListener(this);
            view.setOnLongClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int adapterPosition = getAdapterPosition();
            if (adapterPosition < 0 || adapterPosition >= CloudVideoListAdapter.this.getItemCount() || CloudVideoListAdapter.this.getItemViewType(adapterPosition) != 2) {
                return;
            }
            CloudVideoListAdapter cloudVideoListAdapter = CloudVideoListAdapter.this;
            if (cloudVideoListAdapter.f23760i == 1) {
                cloudVideoListAdapter.W(adapterPosition);
                return;
            }
            if (cloudVideoListAdapter.f23764q != null) {
                this.mPlayVideoIv.setVisibility(0);
                this.mVideoIv.setColorFilter(vz.a.f91869a, PorterDuff.Mode.SRC_OVER);
                CloudVideoListAdapter.this.f23764q.g8((CloudVideoItem) CloudVideoListAdapter.this.f23766s.get(adapterPosition));
                if (CloudVideoListAdapter.this.f23759g != -1) {
                    CloudVideoListAdapter cloudVideoListAdapter2 = CloudVideoListAdapter.this;
                    cloudVideoListAdapter2.notifyItemChanged(cloudVideoListAdapter2.f23759g);
                }
                CloudVideoListAdapter.this.f23759g = adapterPosition;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (CloudVideoListAdapter.this.f23771z) {
                return true;
            }
            int adapterPosition = getAdapterPosition();
            CloudVideoListAdapter cloudVideoListAdapter = CloudVideoListAdapter.this;
            if (cloudVideoListAdapter.f23760i != 1) {
                cloudVideoListAdapter.Q(1);
            }
            CloudVideoListAdapter.this.W(adapterPosition);
            return true;
        }
    }

    public class VideoViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private VideoViewHolder f23780b;

        @UiThread
        public VideoViewHolder_ViewBinding(VideoViewHolder videoViewHolder, View view) {
            this.f23780b = videoViewHolder;
            videoViewHolder.mVideoIv = (ImageView) b.c.d(view, R.id.iv_video, "field 'mVideoIv'", ImageView.class);
            videoViewHolder.mNoVideoIv = (ImageView) b.c.d(view, R.id.iv_no_video, "field 'mNoVideoIv'", ImageView.class);
            videoViewHolder.mPlayVideoIv = (ImageView) b.c.d(view, R.id.iv_playing_video, "field 'mPlayVideoIv'", ImageView.class);
            videoViewHolder.mRecordTimeTv = (TextView) b.c.d(view, R.id.tv_record_time, "field 'mRecordTimeTv'", TextView.class);
            videoViewHolder.mSelectIv = (ImageView) b.c.d(view, R.id.iv_select, "field 'mSelectIv'", ImageView.class);
            videoViewHolder.mDetectionTypeIv = (DetectionListView) b.c.d(view, R.id.iv_detection_type, "field 'mDetectionTypeIv'", DetectionListView.class);
            videoViewHolder.mNoImage = (ImageView) b.c.d(view, R.id.iv_no_image, "field 'mNoImage'", ImageView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            VideoViewHolder videoViewHolder = this.f23780b;
            if (videoViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23780b = null;
            videoViewHolder.mVideoIv = null;
            videoViewHolder.mNoVideoIv = null;
            videoViewHolder.mPlayVideoIv = null;
            videoViewHolder.mRecordTimeTv = null;
            videoViewHolder.mSelectIv = null;
            videoViewHolder.mDetectionTypeIv = null;
            videoViewHolder.mNoImage = null;
        }
    }

    class a extends GridLayoutManager.SpanSizeLookup {
        a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            return (!(CloudVideoListAdapter.this.f23770y && i11 == 0) && ((Integer) CloudVideoListAdapter.this.f23767v.get(i11)).intValue() == -1) ? 1 : 2;
        }
    }

    public interface b {
        void f3(int i11);
    }

    public interface c {
        void ab(int i11);
    }

    public interface d {
        void V5();

        void g8(CloudVideoItem cloudVideoItem);
    }

    public CloudVideoListAdapter(Context context, boolean z11) {
        this.f23771z = false;
        this.f23763p = context;
        this.f23771z = z11;
    }

    private Map<Integer, List<CloudVideoItem>> F(List<CloudVideoItem> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null && !list.isEmpty()) {
            for (CloudVideoItem cloudVideoItem : list) {
                if (cloudVideoItem.getType() != 0) {
                    int iY = y(cloudVideoItem);
                    List list2 = (List) linkedHashMap.get(Integer.valueOf(iY));
                    if (list2 == null || list2.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(cloudVideoItem);
                        linkedHashMap.put(Integer.valueOf(iY), arrayList);
                    } else {
                        list2.add(cloudVideoItem);
                    }
                } else if (!this.f23771z) {
                    linkedHashMap.put(-1, Collections.singletonList(cloudVideoItem));
                    this.f23770y = true;
                }
            }
        }
        return linkedHashMap;
    }

    private void I() {
        V();
        notifyDataSetChanged();
    }

    private boolean K(int i11) {
        return this.f23758f.remove(this.f23766s.get(i11));
    }

    private void V() {
        List<CloudVideoItem> list = this.f23765r;
        if (list == null) {
            return;
        }
        Map<Integer, List<CloudVideoItem>> mapF = F(list);
        this.f23766s.clear();
        this.f23767v.clear();
        this.f23768w.clear();
        for (Map.Entry<Integer, List<CloudVideoItem>> entry : mapF.entrySet()) {
            if (entry.getKey().intValue() != -1) {
                this.f23766s.add(null);
                this.f23767v.add(entry.getKey());
                for (CloudVideoItem cloudVideoItem : entry.getValue()) {
                    this.f23766s.add(cloudVideoItem);
                    this.f23767v.add(-1);
                    this.f23768w.add(cloudVideoItem);
                }
            } else {
                if (mapF.size() <= 1) {
                    return;
                }
                this.f23766s.add(entry.getValue().get(0));
                this.f23767v.add(-1);
            }
        }
    }

    private boolean u(int i11) {
        return this.f23758f.add(this.f23766s.get(i11));
    }

    private void v(VideoViewHolder videoViewHolder, CloudVideoItem cloudVideoItem) {
        VideoRatio videoRatio = VideoRatio.WIDTH_HEIGHT_16_9;
        if (cloudVideoItem != null && cloudVideoItem.getCloudVideo() != null && cloudVideoItem.getCloudVideo().getPartCloudVideos() != null) {
            Iterator<PartCloudVideoSecure> it = cloudVideoItem.getCloudVideo().getPartCloudVideos().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PartCloudVideoSecure next = it.next();
                if (next.getResolution() != null) {
                    videoRatio = VideoRatio.getVideoRatio(next.getResolution());
                    break;
                }
            }
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) videoViewHolder.mVideoIv.getLayoutParams();
        if (videoRatio == VideoRatio.WIDTH_HEIGHT_4_3) {
            if (this.f23763p instanceof Activity) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((Activity) this.f23763p).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                if (this.f23771z) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = ((displayMetrics.widthPixels / 2) - t.a(this.f23763p, 95.0f)) / 2;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = (displayMetrics.widthPixels - t.a(this.f23763p, 28.0f)) / 2;
                }
                ((ViewGroup.MarginLayoutParams) layoutParams).height = (((ViewGroup.MarginLayoutParams) layoutParams).width * 3) / 4;
                return;
            }
            return;
        }
        if (this.f23763p instanceof Activity) {
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            ((Activity) this.f23763p).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics2);
            if (this.f23771z) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = ((displayMetrics2.widthPixels / 2) - t.a(this.f23763p, 95.0f)) / 2;
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = (displayMetrics2.widthPixels - t.a(this.f23763p, 28.0f)) / 2;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).height = (((ViewGroup.MarginLayoutParams) layoutParams).width * 9) / 16;
        }
    }

    private int y(CloudVideoItem cloudVideoItem) {
        if (cloudVideoItem == null) {
            return -1;
        }
        String[] strArrSplit = cloudVideoItem.getCloudVideo().getEventLocalTime().split(SSLClient.WHITE_SPACE);
        if (strArrSplit.length == 2) {
            String[] strArrSplit2 = strArrSplit[1].split(SSLClient.COLON);
            if (strArrSplit2.length == 3) {
                return Integer.parseInt(strArrSplit2[0]);
            }
        }
        return -1;
    }

    public CloudVideoItem A() {
        int iB = B();
        if (iB == -1) {
            return null;
        }
        return this.f23766s.get(iB);
    }

    public int B() {
        List<CloudVideoItem> list = this.f23766s;
        if (list != null && !list.isEmpty()) {
            int size = this.f23766s.size();
            for (int i11 = 0; i11 < size; i11++) {
                CloudVideoItem cloudVideoItem = this.f23766s.get(i11);
                if (cloudVideoItem != null && cloudVideoItem.getCloudVideo() != null && cloudVideoItem.isHasVideo() && !TextUtils.isEmpty(this.f23769x) && this.f23769x.equals(cloudVideoItem.getCloudVideo().getUuid())) {
                    for (int i12 = i11 + 1; i12 < size - 1; i12++) {
                        CloudVideoItem cloudVideoItem2 = this.f23766s.get(i12);
                        if (cloudVideoItem2 != null && cloudVideoItem2.isHasVideo() && cloudVideoItem2.getCloudVideo() != null) {
                            return i12;
                        }
                    }
                }
            }
        }
        return -1;
    }

    public List<CloudVideoItem> C() {
        return new ArrayList(this.f23758f);
    }

    public int D() {
        return this.f23758f.size();
    }

    public int E() {
        List<CloudVideoItem> list = this.f23766s;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f23766s.size();
    }

    public boolean G() {
        return D() == this.f23768w.size();
    }

    public boolean H(int i11) {
        if (i11 < 0 || getItemViewType(i11) != 2) {
            return false;
        }
        return this.f23758f.contains(this.f23766s.get(i11));
    }

    public void J() {
        this.f23766s.remove(0);
        this.f23767v.remove(0);
        this.f23770y = false;
        notifyItemRemoved(0);
    }

    public void L() {
        this.B = true;
        for (int i11 = 0; i11 < this.f23766s.size(); i11++) {
            if (getItemViewType(i11) == 2 && !H(i11)) {
                u(i11);
                notifyItemChanged(i11);
            }
        }
        c cVar = this.f23762o;
        if (cVar != null) {
            cVar.ab(D());
        }
    }

    public void M(List<CloudVideoItem> list) {
        Set<CloudVideoItem> set;
        if (list == null) {
            return;
        }
        if (this.f23765r == null) {
            this.f23765r = new ArrayList();
        }
        this.f23765r.clear();
        this.f23765r.addAll(list);
        this.f23770y = false;
        if (this.B && (set = this.f23758f) != null) {
            set.addAll(list);
            c cVar = this.f23762o;
            if (cVar != null) {
                cVar.ab(D());
            }
        }
        I();
    }

    public void O(String str) {
        this.H = str;
    }

    public void P(d dVar) {
        this.f23764q = dVar;
    }

    public void Q(int i11) {
        if (this.f23760i != i11) {
            this.f23760i = i11;
            b bVar = this.f23761k;
            if (bVar != null) {
                bVar.f3(i11);
            }
            if (this.f23760i == 0) {
                this.f23758f.clear();
                this.B = false;
            }
            c cVar = this.f23762o;
            if (cVar != null) {
                cVar.ab(D());
            }
            this.f23769x = "";
            notifyDataSetChanged();
        }
    }

    public void R(b bVar) {
        this.f23761k = bVar;
    }

    public void T(c cVar) {
        this.f23762o = cVar;
    }

    public void U(String str) {
        if (str == null) {
            return;
        }
        this.f23769x = str;
    }

    public void W(int i11) {
        if (i11 < 0 || getItemViewType(i11) != 2) {
            return;
        }
        if (H(i11)) {
            K(i11);
        } else {
            u(i11);
        }
        this.B = G();
        notifyItemChanged(i11);
        c cVar = this.f23762o;
        if (cVar != null) {
            cVar.ab(D());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Integer> list = this.f23767v;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (this.f23770y && i11 == 0) {
            return 0;
        }
        return this.f23767v.get(i11).intValue() == -1 ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        if (gridLayoutManager == null) {
            return;
        }
        gridLayoutManager.setSpanSizeLookup(new a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        if (viewHolder instanceof HeaderViewHolder) {
            ((HeaderViewHolder) viewHolder).mCloudServiceExpireTv.setText(this.f23763p.getResources().getString(R.string.service_will_expired));
            return;
        }
        if (viewHolder instanceof TitleViewHolder) {
            TitleViewHolder titleViewHolder = (TitleViewHolder) viewHolder;
            if (this.I) {
                titleViewHolder.mTitleTv.setText(n00.a.b(a0.b(this.f23767v.get(i11).intValue())));
                return;
            } else {
                titleViewHolder.mTitleTv.setText(a0.b(this.f23767v.get(i11).intValue()));
                return;
            }
        }
        if (viewHolder instanceof VideoViewHolder) {
            VideoViewHolder videoViewHolder = (VideoViewHolder) viewHolder;
            CloudVideoItem cloudVideoItem = this.f23766s.get(i11);
            if (this.f23763p != null) {
                if (cloudVideoItem.getCloudVideo().getVideoThumbnails() == null || cloudVideoItem.getCloudVideo().getVideoThumbnails().isEmpty()) {
                    com.bumptech.glide.c.u(this.f23763p).t(Integer.valueOf(R.color.black)).d(this.A).I0(videoViewHolder.mVideoIv);
                    videoViewHolder.mNoImage.setVisibility(0);
                } else {
                    com.bumptech.glide.c.u(this.f23763p).u(yu.h.a(cloudVideoItem.getCloudVideo().getUuid(), cloudVideoItem.getCloudVideo().getVideoThumbnails().get(0))).d(this.A).I0(videoViewHolder.mVideoIv);
                    videoViewHolder.mNoImage.setVisibility(8);
                }
            }
            v(videoViewHolder, cloudVideoItem);
            if (this.I) {
                videoViewHolder.mRecordTimeTv.setText(n00.a.b(cloudVideoItem.getDisplayTime()));
            } else {
                videoViewHolder.mRecordTimeTv.setText(cloudVideoItem.getDisplayTime());
            }
            videoViewHolder.mSelectIv.setVisibility(8);
            List<String> eventTypesByAppSupport = cloudVideoItem.getEventTypesByAppSupport();
            if (eventTypesByAppSupport == null || eventTypesByAppSupport.size() <= 0) {
                videoViewHolder.mDetectionTypeIv.setVisibility(4);
            } else {
                videoViewHolder.mDetectionTypeIv.setVisibility(0);
                videoViewHolder.mDetectionTypeIv.setDetectionList(eventTypesByAppSupport);
            }
            if (z() == 1) {
                if (H(i11)) {
                    videoViewHolder.mSelectIv.setImageResource(R.mipmap.photo_selected);
                    videoViewHolder.mVideoIv.setColorFilter(vz.a.f91869a, PorterDuff.Mode.SRC_OVER);
                } else {
                    videoViewHolder.mSelectIv.setImageResource(R.mipmap.photo_unselected);
                    videoViewHolder.mVideoIv.clearColorFilter();
                }
                videoViewHolder.mSelectIv.setVisibility(0);
            } else {
                videoViewHolder.mSelectIv.setVisibility(8);
                if (TextUtils.isEmpty(this.f23769x) || !this.f23769x.equals(cloudVideoItem.getCloudVideo().getUuid())) {
                    videoViewHolder.mPlayVideoIv.setVisibility(8);
                    videoViewHolder.mVideoIv.clearColorFilter();
                } else {
                    videoViewHolder.mPlayVideoIv.setVisibility(0);
                    videoViewHolder.mVideoIv.setColorFilter(vz.a.f91869a, PorterDuff.Mode.SRC_OVER);
                    this.f23759g = i11;
                }
            }
            if (cloudVideoItem.isHasVideo()) {
                videoViewHolder.mNoVideoIv.setVisibility(8);
            } else {
                videoViewHolder.mNoVideoIv.setVisibility(0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        if (i11 == 0) {
            return new HeaderViewHolder(LayoutInflater.from(this.f23763p).inflate(R.layout.cloud_service_will_expire, viewGroup, false));
        }
        if (i11 != 1) {
            return new VideoViewHolder(LayoutInflater.from(this.f23763p).inflate(this.f23771z ? R.layout.item_cloud_video_list_video_land : R.layout.item_cloud_video_list_video, viewGroup, false));
        }
        return new TitleViewHolder(LayoutInflater.from(this.f23763p).inflate(this.f23771z ? R.layout.item_cloud_video_list_title_land : R.layout.item_cloud_video_list_title, viewGroup, false));
    }

    public void w() {
        this.B = false;
        this.f23758f.clear();
        c cVar = this.f23762o;
        if (cVar != null) {
            cVar.ab(D());
        }
        notifyDataSetChanged();
    }

    public List<CloudVideoItem> x() {
        return this.f23765r;
    }

    public int z() {
        return this.f23760i;
    }
}
