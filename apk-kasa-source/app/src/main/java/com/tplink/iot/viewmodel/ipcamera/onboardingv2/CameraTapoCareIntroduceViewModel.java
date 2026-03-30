package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.cloud.bean.cloudvideo.result.TrialResult;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.r;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libutility.enumerate.EnumDeviceType;
import df0.g;
import java.util.List;
import s7.b;
import u10.a;

/* JADX INFO: loaded from: classes5.dex */
public class CameraTapoCareIntroduceViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f59014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f59015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MutableLiveData<String> f59016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MutableLiveData<Boolean> f59017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MutableLiveData<Boolean> f59018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudVideoRepository f59019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f59020g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f59021i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f59022k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f59023o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableField<String> f59024p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableField<String> f59025q;

    public CameraTapoCareIntroduceViewModel(@NonNull Application application) {
        super(application);
        this.f59014a = new ObservableBoolean(false);
        this.f59015b = new ObservableBoolean(false);
        this.f59016c = new MutableLiveData<>();
        this.f59017d = new MutableLiveData<>();
        this.f59018e = new MutableLiveData<>();
        this.f59020g = new ObservableBoolean(false);
        this.f59021i = new ObservableBoolean(false);
        this.f59022k = new ObservableBoolean(false);
        this.f59023o = new ObservableBoolean(false);
        this.f59024p = new ObservableField<>();
        this.f59025q = new ObservableField<>();
        this.f59019f = (CloudVideoRepository) b.c(a.g()).a(CloudVideoRepository.class);
        this.f59023o.set(yz.b.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(io.reactivex.disposables.b bVar) throws Exception {
        this.f59015b.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(TrialResult trialResult) throws Exception {
        if (trialResult == null || trialResult.getStatus() == null || !"active".equals(trialResult.getStatus())) {
            this.f59016c.postValue(getApplication().getString(R.string.general_failed));
        } else {
            this.f59017d.postValue(Boolean.TRUE);
            r.a().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Throwable th2) throws Exception {
        this.f59016c.postValue(getApplication().getString(R.string.general_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() throws Exception {
        this.f59015b.set(false);
    }

    public void A(Activity activity, String str) {
        BillingActivity.fh(activity, v.D());
    }

    public void B(Activity activity, String str) {
        BillingDialogActivity.fh(activity, v.k(str, EnumDeviceType.TAPO_CAMERA.getDeviceType()));
    }

    public void C(Activity activity) {
        TrialDialogActivity.hh(activity, v.p());
    }

    @SuppressLint({"SetTextI18n"})
    public void D(TextView textView, String str) {
        if ("motion_tracking".equals(str)) {
            textView.setVisibility(0);
            textView.setText("*" + getApplication().getString(R.string.motion_tracking_tip_note));
        }
    }

    public void E(String str) {
        Application application;
        int i11;
        this.f59022k.set(yz.b.d(this.f59019f.A0().getValue(), a.g().e().getAccountId()));
        ObservableField<String> observableField = this.f59024p;
        if (this.f59022k.get()) {
            application = getApplication();
            i11 = R.string.tapo_care_add_to_plan;
        } else {
            application = getApplication();
            i11 = R.string.start_a_plan;
        }
        observableField.set(application.getString(i11));
        DeviceCloudProductV2 deviceCloudProductV2I0 = this.f59019f.i0(str);
        if (deviceCloudProductV2I0 != null) {
            this.f59020g.set(deviceCloudProductV2I0.getTrialQualified());
            if (deviceCloudProductV2I0.getTrial() == null) {
                this.f59021i.set(true);
                this.f59025q.set(getApplication().getString(R.string.tapo_care_trial_tip, "30"));
                return;
            }
            TrialResult trial = deviceCloudProductV2I0.getTrial();
            if (TrialResult.TrialStatus.EXPIRED.equals(trial.getStatus())) {
                this.f59021i.set(false);
                return;
            }
            this.f59021i.set(true);
            long endTime = (trial.getEndTime() - deviceCloudProductV2I0.getTimestamp()) / 86400000;
            if (this.f59022k.get()) {
                this.f59025q.set(getApplication().getResources().getString(R.string.camera_obd_tapo_care_trial_in_plan_rest_days, endTime + ""));
                return;
            }
            this.f59025q.set(getApplication().getResources().getString(R.string.camera_obd_tapo_care_trial_not_in_plan_rest_days, endTime + ""));
        }
    }

    public void J(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            this.f59016c.postValue(getApplication().getString(R.string.general_failed));
        } else {
            this.f59019f.E1(str, str2).H(new g() { // from class: qy.i1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87341a.F((io.reactivex.disposables.b) obj);
                }
            }).G(new g() { // from class: qy.j1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87343a.G((TrialResult) obj);
                }
            }).E(new g() { // from class: qy.k1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87348a.H((Throwable) obj);
                }
            }).A(new df0.a() { // from class: qy.l1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f87351a.I();
                }
            }).L0();
        }
    }

    public void s(Activity activity, String str) {
        BillingDialogActivity.fh(activity, v.m(str));
    }

    public int t(int i11) {
        int i12 = i11 % 3;
        return i12 != 1 ? i12 != 2 ? R.mipmap.intro_bg_blue : R.mipmap.intro_bg_cyan : R.mipmap.intro_bg_purple;
    }

    public void u(Pair<DeviceCloudProductV2, List<OrderInfo>> pair) {
        Application application;
        int i11;
        Object obj = pair.first;
        if (obj == null || pair.second == null) {
            return;
        }
        DeviceCloudProductV2 deviceCloudProductV2 = (DeviceCloudProductV2) obj;
        this.f59018e.postValue(Boolean.valueOf("active".equals(deviceCloudProductV2.getStatus())));
        this.f59022k.set(yz.b.d((List) pair.second, a.g().e().getAccountId()));
        this.f59020g.set(deviceCloudProductV2.getTrialQualified());
        ObservableField<String> observableField = this.f59024p;
        if (this.f59022k.get()) {
            application = getApplication();
            i11 = R.string.tapo_care_add_to_plan;
        } else {
            application = getApplication();
            i11 = R.string.start_a_plan;
        }
        observableField.set(application.getString(i11));
        if (deviceCloudProductV2.getTrial() == null) {
            this.f59021i.set(true);
            this.f59025q.set(getApplication().getString(R.string.tapo_care_trial_tip, "30"));
            return;
        }
        TrialResult trial = deviceCloudProductV2.getTrial();
        if (TrialResult.TrialStatus.EXPIRED.equals(trial.getStatus())) {
            this.f59021i.set(false);
            return;
        }
        this.f59021i.set(true);
        long endTime = (trial.getEndTime() - deviceCloudProductV2.getTimestamp()) / 86400000;
        if (this.f59022k.get()) {
            this.f59025q.set(getApplication().getResources().getString(R.string.camera_obd_tapo_care_trial_in_plan_rest_days, endTime + ""));
            return;
        }
        this.f59025q.set(getApplication().getResources().getString(R.string.camera_obd_tapo_care_trial_not_in_plan_rest_days, endTime + ""));
    }

    public int v(String str, DeviceModel deviceModel) {
        str.hashCode();
        switch (str) {
            case "rich_notification":
                return R.mipmap.intro_rich_notification;
            case "cloud_video_classify":
                return R.mipmap.intro_cloud_video_classify;
            case "weekly_report":
                return R.mipmap.intro_weekly_report;
            case "privacy_zone":
                return R.mipmap.intro_privacy_zone;
            case "video_summary":
                return R.mipmap.intro_video_summary;
            case "ai_detection":
                return R.mipmap.intro_ai_detection;
            case "motion_tracking":
                return R.mipmap.intro_motion_track;
            default:
                return R.mipmap.intro_cloud_storage;
        }
    }

    public String w(String str, DeviceModel deviceModel) {
        str.hashCode();
        if (!str.equals("video_summary")) {
            return "";
        }
        return "*" + getApplication().getString(R.string.video_summary_note);
    }

    public String y(String str, DeviceModel deviceModel) {
        str.hashCode();
        switch (str) {
            case "rich_notification":
                return getApplication().getString(R.string.rich_notifications_with_snapshots_tip);
            case "cloud_video_classify":
                return getApplication().getString(R.string.smart_sort_cloud_video_classify_intro);
            case "cloud_storage":
                return this.f59023o.get() ? getApplication().getString(R.string.unlimited_cloud_storage_tip_v2, "7", "30") : getApplication().getString(R.string.unlimited_cloud_storage_tip, "30");
            case "weekly_report":
                return getApplication().getString(R.string.tapo_care_weekly_report_instr);
            case "privacy_zone":
                return getApplication().getString(R.string.custom_privacy_zones_tip);
            case "video_summary":
                return getApplication().getString(R.string.daily_summary_into_info_v2);
            case "ai_detection":
                return getApplication().getString(R.string.exclusive_ai_detection_tip_v2, "");
            case "motion_tracking":
                return getApplication().getString(R.string.motion_tracking_tip);
            default:
                return "";
        }
    }

    public String z(String str) {
        str.hashCode();
        switch (str) {
            case "rich_notification":
                return getApplication().getString(R.string.rich_notifications_with_snapshots);
            case "cloud_video_classify":
                return getApplication().getString(R.string.smart_sort);
            case "cloud_storage":
                return getApplication().getString(R.string.unlimited_cloud_storage);
            case "weekly_report":
                return getApplication().getString(R.string.weekly_report);
            case "privacy_zone":
                return getApplication().getString(R.string.custom_privacy_zones);
            case "video_summary":
                return getApplication().getString(R.string.daily_summary_title);
            case "ai_detection":
                return getApplication().getString(R.string.exclusive_ai_detection);
            case "motion_tracking":
                return getApplication().getString(R.string.target_track_title) + "*";
            default:
                return "";
        }
    }
}
