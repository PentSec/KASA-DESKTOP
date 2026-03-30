package com.tplink.hellotp.features.device.detail.camera.activitylist.items;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.j;
import com.bumptech.glide.request.f;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel;
import com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData;
import com.tplink.hellotp.features.device.camera.mediaplayer.MediaPlayerActivity;
import com.tplink.hellotp.ui.ImageTransformation.RoundedCornersTransformation;
import com.tplink.hellotp.util.a0;
import com.tplinkra.common.listing.StringFilter;
import com.tplinkra.common.media.Image;
import com.tplinkra.common.media.Media;
import com.tplinkra.common.media.Video;
import com.tplinkra.common.utils.Utils;
import java.util.Date;
import o0.k;
import u7.h;
import u7.i;
import ub.c;

/* JADX INFO: loaded from: classes3.dex */
public class CameraDetailActivityItemView extends ConstraintLayout implements ub.a<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f12783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f12784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f12785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private zd0.a f12786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RoundedCornersTransformation f12787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ub.b f12788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f12789g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f12790i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f f12791k;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context context = CameraDetailActivityItemView.this.getContext();
            if (context == null) {
                return;
            }
            CameraDetailActivityItemView.this.f12788f.startActivity(MediaPlayerActivity.Ch(context, CameraDetailActivityItemView.this.getClipData(), CameraDetailActivityItemView.this.getDeviceFilter()));
        }
    }

    class b implements f {
        b() {
        }

        @Override // com.bumptech.glide.request.f
        public boolean a(Object obj, Object obj2, k kVar, DataSource dataSource, boolean z11) {
            return false;
        }

        @Override // com.bumptech.glide.request.f
        public boolean j(@Nullable GlideException glideException, Object obj, k kVar, boolean z11) {
            CameraDetailActivityItemView.this.f12784b.setBackgroundResource(h.background_camera_detail_activity_load_image_failed);
            return false;
        }
    }

    public CameraDetailActivityItemView(@NonNull Context context) {
        super(context);
        this.f12791k = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CameraMediaData getClipData() {
        String strA = ActivityEventHelper.a(this.f12783a.m(), this.f12786d.Y());
        return CameraMediaData.a().k(this.f12783a.i()).l(this.f12783a.k()).m(this.f12783a.getEventId()).q(Video.builder().url(ActivityEventHelper.a(this.f12783a.h(), this.f12786d.Y())).streamUrl(ActivityEventHelper.a(this.f12783a.n(), this.f12786d.Y())).status(this.f12783a.q()).build()).o(Image.builder().url(strA).status(this.f12783a.l()).build()).p(Long.valueOf(this.f12783a.getViewModelTimeStamp())).j(this.f12783a.getId()).n(this.f12783a.I() ? CameraMediaData.MediaType.SNAP_SHOT : CameraMediaData.MediaType.VIDEO).i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StringFilter getDeviceFilter() {
        StringFilter stringFilter = new StringFilter();
        stringFilter.setKey("device.deviceId");
        stringFilter.setEq(this.f12783a.k());
        return stringFilter;
    }

    private void setupClipDurationView(c cVar) {
        if (getContext() == null) {
            return;
        }
        if (cVar.q() != Media.Status.ready) {
            this.f12790i.setVisibility(8);
            return;
        }
        long jL = Utils.L(cVar.H(), 0L);
        this.f12790i.setText(String.format("%d:%02d", Integer.valueOf((int) (jL / 60)), Integer.valueOf((int) (jL % 60))));
        this.f12790i.setVisibility(0);
    }

    private void setupIntelligenceDetectionView(c cVar) {
        if (cVar.o() == CameraClipItemViewModel.TriggerType.PERSON) {
            this.f12789g.setBackgroundColor(getResources().getColor(u7.f.person_detection_clip_indicator_color));
            this.f12789g.setVisibility(0);
        } else if (cVar.o() == CameraClipItemViewModel.TriggerType.BABY_CRY) {
            this.f12789g.setBackgroundColor(getResources().getColor(u7.f.baby_cry_detection_clip_indicator_color));
            this.f12789g.setVisibility(0);
        } else if (cVar.o() == CameraClipItemViewModel.TriggerType.RING) {
            this.f12789g.setBackgroundColor(getResources().getColor(u7.f.ring_detection_clip_indicator_color));
            this.f12789g.setVisibility(0);
        }
    }

    private void setupSnapshot(c cVar) {
        if (getContext() == null) {
            return;
        }
        this.f12784b.setBackgroundColor(getResources().getColor(u7.f.transparent));
        String strA = ActivityEventHelper.a(cVar.m(), this.f12786d.Y());
        int iA = m1.a.a(96.0f, getResources());
        com.bumptech.glide.c.u(getContext().getApplicationContext()).v(strA).f0(iA, iA).u0(new j(), this.f12787e).K0(this.f12791k).I0(this.f12784b);
    }

    private void setupTimestamp(c cVar) {
        if (getContext() == null) {
            return;
        }
        this.f12785c.setText(DateFormat.getTimeFormat(getContext()).format(new Date(cVar.getViewModelTimeStamp())));
    }

    @Override // ub.a
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void c(c cVar) {
        this.f12783a = cVar;
        setupSnapshot(cVar);
        setupTimestamp(cVar);
        setupClipDurationView(cVar);
        setupIntelligenceDetectionView(cVar);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f12786d = zd0.a.s(getContext());
        this.f12784b = (ImageView) findViewById(i.snapshot_view);
        this.f12785c = (TextView) findViewById(i.timestamp_text_view);
        this.f12787e = new RoundedCornersTransformation(getContext(), a0.e(2), 0);
        this.f12790i = (TextView) findViewById(i.clip_duration_view);
        this.f12789g = findViewById(i.view_intelligent_detection_indicator);
        setOnClickListener(new a());
    }

    @Override // ub.a
    public void setItemViewDelegate(ub.b bVar) {
        this.f12788f = bVar;
    }

    public c getViewModel() {
        return this.f12783a;
    }

    public CameraDetailActivityItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12791k = new b();
    }

    public CameraDetailActivityItemView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f12791k = new b();
    }
}
