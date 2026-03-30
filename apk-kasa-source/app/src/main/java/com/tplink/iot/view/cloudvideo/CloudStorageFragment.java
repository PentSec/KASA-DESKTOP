package com.tplink.iot.view.cloudvideo;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.tplink.iot.Utils.iot.d;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.view.ipcamera.setting.firmware.FirmwareUpdateNewIpcActivity;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.a0;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.r;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2;
import com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.bean.cloudvideo.PartCloudVideoSecure;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.List;
import uo.z;
import yu.h;
import z70.t;

/* JADX INFO: loaded from: classes5.dex */
public class CloudStorageFragment extends BaseFragment implements r.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CloudVideoViewModel f49517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VideoPlayViewModel f49518d;

    @BindView
    ImageView mCloseIv;

    @BindView
    TextView mCloudStorageConfirmTv;

    @BindView
    TextView mCloudStorageContentTv;

    @BindView
    TextView mCloudStorageTitleTv;

    @BindView
    View mCloudStorageVideoListView;

    @BindView
    View mCloudStorageView;

    @BindView
    View mCloudVideoListView;

    @BindView
    View mEmptyView;

    @BindView
    TextView mExpireTimeTv;

    @BindView
    ImageView mFirstCloudNoVideoIv;

    @BindView
    ImageView mFirstCloudVideoIv;

    @BindView
    TextView mFirstCloudVideoTv;

    @BindView
    View mFirstCloudVideoView;

    @BindView
    ImageView mNewDailySummaryPoint;

    @BindView
    ImageView mSecondCloudNoVideoIv;

    @BindView
    ImageView mSecondCloudVideoIv;

    @BindView
    TextView mSecondCloudVideoTv;

    @BindView
    View mSecondCloudVideoView;

    @BindView
    ImageView mThirdCloudNoVideoIv;

    @BindView
    ImageView mThirdCloudVideoIv;

    @BindView
    TextView mThirdCloudVideoTv;

    @BindView
    View mThirdCloudVideoView;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceCloudProductV2 f49524o;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f49519e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<CloudVideoV2> f49520f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.disposables.a f49521g = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f49522i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f49523k = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f49525p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f49526q = "";

    class a implements Observer<List<OrderInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            CloudStorageFragment.this.f49517c.d1().removeObserver(this);
            if (CloudStorageFragment.this.f49517c.X0(list)) {
                BillingDialogActivity.fh(CloudStorageFragment.this.getActivity(), v.D());
            } else {
                BillingDialogActivity.fh(CloudStorageFragment.this.getActivity(), v.o(CloudStorageFragment.this.f49519e, CloudStorageFragment.this.f49526q));
            }
        }
    }

    class b implements Observer<List<CloudVideoV2>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<CloudVideoV2> list) {
            CloudStorageFragment.this.mCloudStorageVideoListView.setVisibility(0);
            if (list == null || list.size() <= 0) {
                CloudStorageFragment.this.mCloudVideoListView.setVisibility(8);
                CloudStorageFragment.this.mEmptyView.setVisibility(0);
            } else {
                CloudStorageFragment.this.mCloudVideoListView.setVisibility(0);
                CloudStorageFragment.this.mEmptyView.setVisibility(8);
                CloudStorageFragment.this.Ve(list);
            }
        }
    }

    class c implements Observer<DeviceCloudProductV2> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(DeviceCloudProductV2 deviceCloudProductV2) {
            if (CloudStorageFragment.this.f49519e == null || deviceCloudProductV2 == null || !CloudStorageFragment.this.f49519e.equalsIgnoreCase(deviceCloudProductV2.getDeviceId())) {
                return;
            }
            CloudStorageFragment.this.f49524o = deviceCloudProductV2;
            CloudStorageFragment cloudStorageFragment = CloudStorageFragment.this;
            cloudStorageFragment.De(cloudStorageFragment.f49524o, false);
        }
    }

    class d implements Observer<String> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            CloudStorageFragment.this.f49517c.D0();
            if (TextUtils.isEmpty(str) || !yz.b.f(str)) {
                CloudStorageFragment.this.mCloudStorageView.setVisibility(8);
                CloudStorageFragment.this.mCloudStorageVideoListView.setVisibility(8);
                return;
            }
            String strO = m.o(str);
            if (CloudStorageFragment.this.f49517c.w1(str)) {
                return;
            }
            CloudStorageFragment.this.f49519e = strO;
            if (TextUtils.isEmpty(CloudStorageFragment.this.f49519e)) {
                return;
            }
            CloudStorageFragment cloudStorageFragment = CloudStorageFragment.this;
            cloudStorageFragment.f49526q = m.r(ac0.a.h(cloudStorageFragment.f49519e));
            CloudStorageFragment.this.f49517c.G0(CloudStorageFragment.this.f49519e);
        }
    }

    class e implements Observer<List<OrderInfo>> {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(View view) {
            CloudStorageFragment.this.re(true);
            if (CloudStorageFragment.this.f49518d == null || TextUtils.isEmpty(CloudStorageFragment.this.f49518d.f59442r)) {
                return;
            }
            z.H(CloudStorageFragment.this.f49518d.f59442r, "detail_manage");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(View view) {
            CloudStorageFragment.this.re(false);
            if (CloudStorageFragment.this.f49518d == null || TextUtils.isEmpty(CloudStorageFragment.this.f49518d.f59442r)) {
                return;
            }
            z.H(CloudStorageFragment.this.f49518d.f59442r, "detail_upgrade");
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            CloudStorageFragment.this.f49517c.d1().removeObserver(this);
            if (!CloudStorageFragment.this.f49517c.X0(list)) {
                CloudStorageFragment.this.f49523k = false;
                CloudStorageFragment.this.mCloseIv.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.cloudvideo.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f49714a.d(view);
                    }
                });
                if (!CloudStorageFragment.this.f49517c.o0()) {
                    CloudStorageFragment.this.mCloudStorageView.setVisibility(8);
                }
                CloudStorageFragment cloudStorageFragment = CloudStorageFragment.this;
                cloudStorageFragment.mCloudStorageConfirmTv.setText(cloudStorageFragment.getString(R.string.tapo_care_upgrade_now));
                CloudStorageFragment.this.ve();
                return;
            }
            CloudStorageFragment.this.f49523k = true;
            CloudStorageFragment.this.mCloseIv.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.cloudvideo.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f49713a.c(view);
                }
            });
            if (CloudStorageFragment.this.f49517c.p0()) {
                CloudStorageFragment.this.mCloudStorageView.setVisibility(0);
            } else {
                CloudStorageFragment.this.mCloudStorageView.setVisibility(8);
            }
            CloudStorageFragment cloudStorageFragment2 = CloudStorageFragment.this;
            cloudStorageFragment2.mCloudStorageConfirmTv.setText(cloudStorageFragment2.getString(R.string.tapo_care_manage_subscription));
            CloudStorageFragment.this.ve();
        }
    }

    class g implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f49533a;

        g(String str) {
            this.f49533a = str;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            CloudStorageFragment.this.Od(this.f49533a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void De(DeviceCloudProductV2 deviceCloudProductV2, boolean z11) {
        int iL1 = this.f49517c.l1(deviceCloudProductV2, z11);
        if (iL1 == 1) {
            this.f49522i = true;
            this.mCloudStorageView.setVisibility(this.f49517c.o0() ? 0 : 8);
            if (!this.f49517c.o0()) {
                pe();
            }
            this.mCloudStorageVideoListView.setVisibility(8);
            this.mCloseIv.setOnClickListener(new View.OnClickListener() { // from class: yu.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f93461a.fe(view);
                }
            });
            this.mCloudStorageConfirmTv.setText(String.format(getString(R.string.tapo_care_cloud_stroage_trial_bt_V2), "30"));
            ve();
            Ze();
            return;
        }
        if (iL1 == 2) {
            this.f49522i = false;
            if (!this.f49525p) {
                this.f49525p = true;
                Ld();
            }
            this.mCloudStorageView.setVisibility(8);
            Le(deviceCloudProductV2);
            this.f49517c.g1(this.f49519e);
            this.mCloudStorageVideoListView.setVisibility(0);
            this.mEmptyView.setVisibility(0);
            return;
        }
        if (iL1 == 3) {
            this.f49522i = false;
            this.mCloudStorageView.setVisibility(0);
            this.mCloudStorageVideoListView.setVisibility(8);
            pe();
            return;
        }
        this.f49522i = false;
        this.mCloseIv.setOnClickListener(new View.OnClickListener() { // from class: yu.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f93462a.je(view);
            }
        });
        this.mCloudStorageView.setVisibility(this.f49517c.o0() ? 0 : 8);
        this.mCloudStorageVideoListView.setVisibility(8);
        this.mCloudStorageConfirmTv.setText(getString(R.string.tapo_care_upgrade_now));
        ve();
    }

    private void Fe(String str) {
        if (getActivity() == null) {
            return;
        }
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(getActivity());
        builder.setTitle(R.string.service_firmware_update);
        builder.setMessage(R.string.service_firmware_update_content);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.update, R.color.common_iot_main_blue, new g(str));
        builder.l(R.string.common_cancel, R.color.common_iot_light_black, null);
        builder.g(8, 8);
        builder.create().show();
    }

    private void Ke() {
        this.f49517c.M0().observe(getViewLifecycleOwner(), new b());
        this.f49517c.I0().observe(getViewLifecycleOwner(), new c());
        this.f49518d.f59444s.observe(getViewLifecycleOwner(), new d());
        this.f49517c.n1().observe(getViewLifecycleOwner(), new Observer() { // from class: yu.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f93456a.le((Boolean) obj);
            }
        });
        this.f49517c.a1().observe(getViewLifecycleOwner(), new Observer() { // from class: yu.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f93458a.me((Boolean) obj);
            }
        });
        this.f49517c.P0().observe(getViewLifecycleOwner(), new Observer() { // from class: yu.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f93460a.ne((p20.a) obj);
            }
        });
    }

    private void Ld() {
        if (TextUtils.isEmpty(this.f49519e)) {
            return;
        }
        final String strH = ac0.a.h(this.f49519e);
        if (!TextUtils.isEmpty(strH) && g80.d.g(strH)) {
            this.f49521g.c(((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(strH, CommonCameraRepository.class)).V1().R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: yu.g
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f93464a.ce(strH, (CameraComponent) obj);
                }
            }));
        }
    }

    private void Le(DeviceCloudProductV2 deviceCloudProductV2) {
        if (this.f49517c.z0(deviceCloudProductV2)) {
            this.mExpireTimeTv.setText(getResources().getString(R.string.cloud_storage_service_expires_on, y.y(deviceCloudProductV2.getEndTime())));
        } else {
            this.mExpireTimeTv.setText(getResources().getString(R.string.tapo_care_trial_expires_on, y.y(deviceCloudProductV2.getTrial().getEndTime())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Od(String str) {
        if (getActivity() == null) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) FirmwareUpdateNewIpcActivity.class);
        intent.putExtra("device_id_md5", str);
        startActivity(intent);
    }

    private void Sd(CloudVideoV2 cloudVideoV2) {
        if (cloudVideoV2 != null) {
            if (cloudVideoV2.getPartCloudVideos() == null || cloudVideoV2.getPartCloudVideos().size() <= 0) {
                f0.C(getActivity(), getString(R.string.video_can_not_play_remind));
                return;
            }
            PartCloudVideoSecure partCloudVideoSecure = cloudVideoV2.getPartCloudVideos().get(0);
            if (partCloudVideoSecure == null || partCloudVideoSecure.getUri() == null) {
                return;
            }
            Wd(partCloudVideoSecure.getM3u8(), partCloudVideoSecure.getUri(), partCloudVideoSecure.getDuration(), partCloudVideoSecure.getStartTimestamp(), cloudVideoV2.getUuid(), cloudVideoV2.getEventLocalTime(), partCloudVideoSecure.getEncryptionMethod(), partCloudVideoSecure.getDecryptionInfo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ve(List<CloudVideoV2> list) {
        String str;
        ALCameraDevice cameraDevice;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        requireActivity().getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int iA = (displayMetrics.widthPixels - t.a(requireContext(), 44.0f)) / 3;
        int i11 = (iA / 16) * 9;
        String strA = m.A(this.f49518d.f59442r);
        VideoRatio videoRatioFromValue = VideoRatio.WIDTH_HEIGHT_16_9;
        if (strA != null) {
            videoRatioFromValue = VideoRatio.fromValue(strA);
        } else {
            VideoPlayViewModel videoPlayViewModel = this.f49518d;
            if (videoPlayViewModel != null && (str = videoPlayViewModel.f59442r) != null && (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) != null && cameraDevice.getDeviceModel() != null && DeviceModel.fromValue(cameraDevice.getDeviceModel()) == DeviceModel.CAMERA_DOORBELL_D230) {
                videoRatioFromValue = VideoRatio.WIDTH_HEIGHT_4_3;
            }
        }
        if (videoRatioFromValue == VideoRatio.WIDTH_HEIGHT_4_3) {
            i11 = (iA / 4) * 3;
        }
        ((LinearLayout.LayoutParams) this.mCloudVideoListView.getLayoutParams()).height = i11;
        if (list == null || list.size() == 0) {
            return;
        }
        if (this.f49520f == null) {
            this.f49520f = new ArrayList();
        }
        this.f49520f.clear();
        this.f49520f.addAll(list);
        this.mFirstCloudVideoView.setVisibility(4);
        this.mSecondCloudVideoView.setVisibility(4);
        this.mThirdCloudVideoView.setVisibility(4);
        this.mFirstCloudNoVideoIv.setVisibility(8);
        this.mSecondCloudNoVideoIv.setVisibility(8);
        this.mThirdCloudNoVideoIv.setVisibility(8);
        for (int i12 = 0; i12 < list.size(); i12++) {
            CloudVideoV2 cloudVideoV2 = list.get(i12);
            List<PartCloudVideoSecure> partCloudVideos = cloudVideoV2.getPartCloudVideos();
            boolean z11 = partCloudVideos == null || partCloudVideos.isEmpty();
            wo.c cVarA = !(cloudVideoV2.getVideoThumbnails() == null || cloudVideoV2.getVideoThumbnails().isEmpty()) ? h.a(cloudVideoV2.getUuid(), cloudVideoV2.getVideoThumbnails().get(0)) : null;
            String strB = n00.a.b(a0.c(cloudVideoV2.getEventLocalTime()));
            if (i12 == 0) {
                this.mFirstCloudVideoView.setVisibility(0);
                if (z11) {
                    this.mFirstCloudNoVideoIv.setVisibility(0);
                }
                this.mFirstCloudVideoTv.setText(strB);
                Ye(this.mFirstCloudVideoIv, cVarA);
            } else if (i12 == 1) {
                this.mSecondCloudVideoView.setVisibility(0);
                if (z11) {
                    this.mSecondCloudNoVideoIv.setVisibility(0);
                }
                this.mSecondCloudVideoTv.setText(strB);
                Ye(this.mSecondCloudVideoIv, cVarA);
            } else if (i12 == 2) {
                this.mThirdCloudVideoView.setVisibility(0);
                if (z11) {
                    this.mThirdCloudNoVideoIv.setVisibility(0);
                }
                this.mThirdCloudVideoTv.setText(strB);
                Ye(this.mThirdCloudVideoIv, cVarA);
                return;
            }
        }
    }

    private void Wd(String str, String str2, long j11, long j12, String str3, String str4, String str5, DecryptionInfo decryptionInfo) {
        Intent intent = new Intent(getActivity(), (Class<?>) CloudVideoListActivity.class);
        intent.putExtra("cloud_video_device_id", this.f49519e);
        if (str != null && str2 != null) {
            intent.putExtra("cloud_video_m3u8", str);
            intent.putExtra("cloud_video_uri", str2);
            intent.putExtra("cloud_video_duration", j11);
            intent.putExtra("cloud_video_timestamp", j12);
            intent.putExtra("cloud_video_uuid", str3);
        }
        if (str4 != null) {
            intent.putExtra("cloud_video_event_local_time", str4);
        }
        if (str5 != null && decryptionInfo != null) {
            intent.putExtra("cloud_video_encrypt", str5);
            if (decryptionInfo.getKey() != null) {
                intent.putExtra("cloud_video_encrypt_key", decryptionInfo.getKey());
            }
            if (decryptionInfo.getKeyUri() != null) {
                intent.putExtra("cloud_video_encrypt_key_uri", decryptionInfo.getKeyUri());
            }
        }
        startActivity(intent);
    }

    private void Ye(ImageView imageView, wo.c cVar) {
        if (imageView != null) {
            com.bumptech.glide.request.g gVarJ = new com.bumptech.glide.request.g().g0(R.mipmap.cloud_video_thumbnail_backgroud).n(R.mipmap.cloud_video_thumbnail_backgroud).j(com.bumptech.glide.load.engine.h.f2867d);
            if (cVar != null) {
                com.bumptech.glide.c.x(getActivity()).u(cVar).d(gVarJ).I0(imageView);
            } else {
                com.bumptech.glide.c.x(getActivity()).t(Integer.valueOf(R.mipmap.cloud_video_thumbnail_backgroud)).d(gVarJ).I0(imageView);
            }
        }
    }

    private void Ze() {
        zp.a aVarG = u10.a.g();
        if (aVarG == null || aVarG.e() == null) {
            return;
        }
        String accountId = aVarG.e().getAccountId();
        if (TextUtils.isEmpty(accountId) || r10.d.H0().P0(accountId, this.f49519e)) {
            return;
        }
        r10.d.H0().c2(accountId, this.f49519e);
        z.T(this.f49518d.f59442r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ce(String str, CameraComponent cameraComponent) throws Exception {
        if (cameraComponent.hasComponent(ComponentType.TAPO_CARE)) {
            return;
        }
        Fe(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void de(View view) {
        w10.c.p0(this.f49519e, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fe(View view) {
        com.tplink.iot.Utils.iot.d.k(getActivity(), new f());
        VideoPlayViewModel videoPlayViewModel = this.f49518d;
        if (videoPlayViewModel == null || TextUtils.isEmpty(videoPlayViewModel.f59442r)) {
            return;
        }
        z.H(this.f49518d.f59442r, "detail_trial");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void je(View view) {
        re(false);
        VideoPlayViewModel videoPlayViewModel = this.f49518d;
        if (videoPlayViewModel == null || TextUtils.isEmpty(videoPlayViewModel.f59442r)) {
            return;
        }
        z.H(this.f49518d.f59442r, "detail_upgrade");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void le(Boolean bool) {
        if (bool.booleanValue()) {
            TrialDialogActivity.gh(getActivity(), v.p());
        } else {
            f0.A(getActivity(), R.string.operation_failed_try_again);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void me(Boolean bool) {
        if (bool.booleanValue()) {
            f0.w(getActivity());
        } else {
            f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ne(p20.a aVar) {
        if (org.apache.commons.lang.b.d((Boolean) aVar.a()) && w10.c.g(this.f49519e)) {
            xe();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re(boolean z11) {
        this.mCloudStorageView.setVisibility(8);
        if (z11) {
            this.f49517c.x2();
        } else {
            this.f49517c.w2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ve() {
        if (getContext() != null) {
            float intrinsicWidth = (a30.d.d(getContext())[0] - getResources().getDrawable(R.mipmap.cloud_storage_ad).getIntrinsicWidth()) - wb0.a.a(getContext(), 10.0f);
            Paint paint = new Paint();
            paint.setTextSize(this.mCloudStorageConfirmTv.getTextSize());
            if (intrinsicWidth < paint.measureText(this.mCloudStorageConfirmTv.getText().toString())) {
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams.topToBottom = R.id.tv_ad;
                layoutParams.startToStart = R.id.ll_cloud_video_server;
                layoutParams.bottomToBottom = R.id.ll_cloud_video_server;
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = wb0.a.a(getContext(), 12.0f);
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = wb0.a.a(getContext(), 12.0f);
                this.mCloudStorageConfirmTv.setLayoutParams(layoutParams);
            }
        }
    }

    private void xe() {
        if (getActivity() == null) {
            return;
        }
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(getActivity());
        builder.setMessage(R.string.camera_nvr_sdcard_cloud_storage_conflict_tip);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.common_ok, R.color.common_iot_main_blue, null);
        builder.l(R.string.camera_do_not_remind_tip, R.color.common_iot_light_black, new TPMaterialDialogV2.d() { // from class: yu.f
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f93463a.de(view);
            }
        });
        builder.g(8, 8);
        builder.create().show();
    }

    @OnClick
    void firstCloudVideoClicked() {
        List<CloudVideoV2> list = this.f49520f;
        if (list == null || list.size() < 1) {
            return;
        }
        Sd(this.f49520f.get(0));
    }

    @OnClick
    void gotoStorageService() {
        z.u();
        if (this.f49522i) {
            TrialDialogActivity.gh(getActivity(), v.q(this.f49519e, this.f49526q));
            VideoPlayViewModel videoPlayViewModel = this.f49518d;
            z.D(videoPlayViewModel != null ? videoPlayViewModel.f59442r : null);
        } else if (this.f49523k) {
            BillingDialogActivity.fh(getActivity(), v.D());
            z.v();
        } else {
            BillingDialogActivity.fh(getActivity(), v.o(this.f49519e, this.f49526q));
            z.F();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f49517c = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f49518d = (VideoPlayViewModel) ViewModelProviders.of(getActivity()).get(VideoPlayViewModel.class);
        this.mCloudStorageContentTv.setText(String.format(getString(R.string.tapo_care_cloud_storage_services_content_new), "30"));
        Ke();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 1345) {
            this.f49517c.G0(this.f49519e);
        } else {
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        List<CloudVideoV2> value;
        super.onConfigurationChanged(configuration);
        CloudVideoViewModel cloudVideoViewModel = this.f49517c;
        if (cloudVideoViewModel == null || (value = cloudVideoViewModel.M0().getValue()) == null || value.isEmpty()) {
            return;
        }
        Ve(this.f49517c.M0().getValue());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_cloud_storage, viewGroup, false);
        setHasOptionsMenu(false);
        ButterKnife.b(this, viewInflate);
        r.a().c(this);
        initView();
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f49521g.e();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        r.a().d(this);
        super.onDestroyView();
    }

    @OnClick
    void onExpireClick() {
        z.u();
        if (this.f49517c.z0(this.f49524o)) {
            BillingDialogActivity.fh(getActivity(), v.k(this.f49519e, this.f49526q));
        } else if (this.f49517c.y0(this.f49524o)) {
            this.f49517c.d1().observe(this, new a());
        }
    }

    public void pe() {
        this.f49517c.d1().observe(this, new e());
    }

    @OnClick
    void secondCloudVideoClicked() {
        List<CloudVideoV2> list = this.f49520f;
        if (list == null || list.size() < 2) {
            return;
        }
        Sd(this.f49520f.get(1));
    }

    @OnClick
    void showVideoList() {
        Wd(null, null, 0L, 0L, "", null, null, null);
    }

    @OnClick
    void thirdCloudVideoClicked() {
        List<CloudVideoV2> list = this.f49520f;
        if (list == null || list.size() < 3) {
            return;
        }
        Sd(this.f49520f.get(2));
    }

    @Override // com.tplink.libbaseui.base.utils.r.a
    public void z8() {
        this.f49517c.G0(this.f49519e);
    }

    class f implements d.k {
        f() {
        }

        @Override // com.tplink.iot.Utils.iot.d.k
        public void a() {
            CloudStorageFragment.this.re(false);
            CloudStorageFragment.this.pe();
        }

        @Override // com.tplink.iot.Utils.iot.d.k
        public void b() {
        }
    }

    private void initView() {
    }
}
