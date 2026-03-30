package com.tplink.iot.adapter.home;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.s0;
import com.tplink.iot.adapter.home.NotificationExpandableAdapter;
import com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter;
import com.tplink.iot.devices.powerstrip.view.PowerStripDetailActivity;
import com.tplink.iot.devices.sensor.view.SensorDetailActivity;
import com.tplink.iot.view.cloudvideo.CloudVideoListActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceActivity;
import com.tplink.iot.view.firmware.FirmwareSlideActivity;
import com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity;
import com.tplink.iot.view.ipcamera.play.VideoPlayActivity;
import com.tplink.iot.view.ipcamera.setting.CameraSettingsActivity;
import com.tplink.iot.view.ipcamera.setting.StoreManageActivity;
import com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage.ChildCamAndHubStoreManageActivity;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.iot.viewmodel.home.m;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libcloud.bean.NotificationMsgAttachmentBean;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2;
import com.tplink.libiotcloud.bean.cloudvideo.PartCloudVideoSecure;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentBean;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.DetectEventState;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.enumerate.EnumNotificationMsgType;
import com.tplinkra.activitycenter.impl.RetrieveActivityResponse;
import com.tplinkra.common.media.Video;
import com.tplinkra.iot.events.SimpleEvent;
import df0.g;
import df0.l;
import e70.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.j0;
import lp.h;
import lp.n;
import ze0.t;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class NotificationExpandableAdapter extends BaseExpandableRecyclerViewAdapter<ov.a, NotificationMsgBean, c, b> implements BaseExpandableRecyclerViewAdapter.g<ov.a, NotificationMsgBean> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FragmentActivity f24280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FragmentManager f24281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24282g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<NotificationMsgBean> f24283i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<ov.a> f24284k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<ov.a> f24285o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f24286p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private j0 f24287q;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24288a;

        static {
            int[] iArr = new int[EnumNotificationMsgType.values().length];
            f24288a = iArr;
            try {
                iArr[EnumNotificationMsgType.SHARE_LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24288a[EnumNotificationMsgType.NEW_FIRMWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24288a[EnumNotificationMsgType.MOTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24288a[EnumNotificationMsgType.AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24288a[EnumNotificationMsgType.CRYING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24288a[EnumNotificationMsgType.PERSON_DETECTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24288a[EnumNotificationMsgType.PERSON_ENHANCED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f24288a[EnumNotificationMsgType.SD_NEED_INITIALIZATION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f24288a[EnumNotificationMsgType.SD_INSUFFICIENT_STORAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f24288a[EnumNotificationMsgType.AREA_INTRUSION_DETECTION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f24288a[EnumNotificationMsgType.LINE_CROSSING_DETECTION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f24288a[EnumNotificationMsgType.CAMERA_TAMPERING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f24288a[EnumNotificationMsgType.GLASS_DETECTION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f24288a[EnumNotificationMsgType.MEOW_DETECTION.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f24288a[EnumNotificationMsgType.BARK_DETECTION.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f24288a[EnumNotificationMsgType.SMOKE_ALARM_DETECTION.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f24288a[EnumNotificationMsgType.CAMERA_BATTERY_EMPTY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f24288a[EnumNotificationMsgType.CAMERA_BATTERY_FULLY_CHARGED.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f24288a[EnumNotificationMsgType.CAMERA_POWER_SAVING_MODE_ENABLED.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f24288a[EnumNotificationMsgType.CAMERA_LOW_BATTERY.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f24288a[EnumNotificationMsgType.PET_DETECTED.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f24288a[EnumNotificationMsgType.VEHICLE_DETECTED.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f24288a[EnumNotificationMsgType.IOT_DEVICE_MANUAL_RECORDING.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f24288a[EnumNotificationMsgType.IOT_DOOR_BELL_RING.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_CARE_TRIAL_EXPIRING_IN_3_DAYS.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_CARE_TRIAL_EXPIRED.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_EXPIRING_IN_3_DAYS.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_EXPIRED.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_PAYMENT_FAILED.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f24288a[EnumNotificationMsgType.KASA_CARE_FREE_TRIAL_ENDED.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f24288a[EnumNotificationMsgType.KASA_CARE_SUBSCRIPTION_EXPIRED.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f24288a[EnumNotificationMsgType.KASA_CARE_PAYMENT_FAILED.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f24288a[EnumNotificationMsgType.KASA_CARE_SUBSCRIPTION_CANCELLATION_FAILED.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_HUB_TRIGGERED.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_CONTACT_SENSOR_TRIGGERED.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_MOTION_SENSOR_TRIGGERED.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_SMART_BUTTON_TRIGGERED.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_SENSOR_FREQUENTLY_TRIGGERED.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_SMART_SWITCH_TRIGGERED.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_THERMOSTAT_RADIATOR_VALVE.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_DEVICE_LOW_BATTERY.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_DAILY_SUMMARY_CAN_CREATE.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_DAILY_SUMMARY_CREATED.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_CARE_WEEKLY_REPORT.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_CARE_WEEKLY_REPORT_NEW_FEATURE.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f24288a[EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT_RELIEVE.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f24288a[EnumNotificationMsgType.BRAND_PROMOTION.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f24288a[EnumNotificationMsgType.MARKET_PROMOTION.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f24288a[EnumNotificationMsgType.USER_RESEARCH.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f24288a[EnumNotificationMsgType.ANNOUNCEMENT.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f24288a[EnumNotificationMsgType.OTHER.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
        }
    }

    static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TPCheckboxCompat f24289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f24291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f24292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f24293e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f24294f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ImageView f24295g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        ImageView f24296i;

        public b(@NonNull View view) {
            super(view);
            this.f24289a = (TPCheckboxCompat) view.findViewById(R.id.checkbox);
            this.f24290b = (ImageView) view.findViewById(R.id.iv_notification);
            this.f24291c = (ImageView) view.findViewById(R.id.iv_red_point);
            this.f24292d = (TextView) view.findViewById(R.id.tv_notification_title);
            this.f24293e = (TextView) view.findViewById(R.id.tv_notification_desc);
            this.f24294f = (TextView) view.findViewById(R.id.tv_time);
            this.f24295g = (ImageView) view.findViewById(R.id.iv_child_red_point);
            this.f24296i = (ImageView) view.findViewById(R.id.iv_arrow);
        }
    }

    static class c extends BaseExpandableRecyclerViewAdapter.BaseGroupViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f24297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f24298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f24299c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f24300d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f24301e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TPCheckboxCompat f24302f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ImageView f24303g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        ImageView f24304i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        TextView f24305k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        TextView f24306o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        TextView f24307p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        ImageView f24308q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        ImageView f24309r;

        public c(View view) {
            super(view);
            this.f24297a = view.findViewById(R.id.layout_date);
            this.f24298b = view.findViewById(R.id.layout_item_info);
            this.f24299c = view.findViewById(R.id.ll_year);
            this.f24300d = (TextView) view.findViewById(R.id.tv_year);
            this.f24301e = (TextView) view.findViewById(R.id.tv_group_title);
            this.f24302f = (TPCheckboxCompat) view.findViewById(R.id.checkbox);
            this.f24303g = (ImageView) view.findViewById(R.id.iv_notification);
            this.f24304i = (ImageView) view.findViewById(R.id.iv_red_point);
            this.f24305k = (TextView) view.findViewById(R.id.tv_notification_title);
            this.f24306o = (TextView) view.findViewById(R.id.tv_notification_desc);
            this.f24307p = (TextView) view.findViewById(R.id.tv_time);
            this.f24308q = (ImageView) view.findViewById(R.id.iv_child_red_point);
            this.f24309r = (ImageView) view.findViewById(R.id.iv_arrow);
        }

        @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter.BaseGroupViewHolder
        protected void k(RecyclerView.Adapter adapter, boolean z11) {
            this.f24309r.setImageResource(z11 ? R.mipmap.ic_arrow_group_up : R.mipmap.ic_arrow_group_down);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(ALKasaDevice aLKasaDevice, Throwable th2) throws Exception {
        qb0.a.d("handleKasaCamera", "exception error_" + th2.getMessage());
        f0.j();
        d0(this.f24280e, aLKasaDevice);
    }

    private void J0(TextView textView, TextView textView2, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            textView.setText(str);
            textView2.setText(str2);
        } else if (TextUtils.isEmpty(str2)) {
            textView.setText("");
            textView2.setText("");
        } else {
            textView.setText(str2);
            textView2.setVisibility(8);
        }
    }

    private void Q(c cVar, ov.a aVar) {
        cVar.f24297a.setVisibility(0);
        cVar.f24298b.setVisibility(8);
        String strC = aVar.c();
        if (!p0(strC)) {
            cVar.f24299c.setVisibility(8);
            cVar.f24301e.setText(strC);
            return;
        }
        cVar.f24299c.setVisibility(0);
        String strSubstring = strC.substring(0, 4);
        String strSubstring2 = strC.substring(5);
        cVar.f24300d.setText(strSubstring);
        cVar.f24301e.setText(strSubstring2);
    }

    @SuppressLint({"DefaultLocale"})
    private void R(final c cVar, final ov.a aVar) {
        cVar.f24297a.setVisibility(8);
        cVar.f24298b.setVisibility(0);
        cVar.f24306o.setVisibility(8);
        cVar.f24302f.setVisibility(8);
        cVar.f24308q.setVisibility(4);
        cVar.f24309r.setVisibility(0);
        if (aVar.d() != null) {
            cVar.f24305k.setText(String.format("%s(%d)", q.f(this.f24280e, TPIoTClientManager.W0(ac0.a.h(aVar.d()))), Integer.valueOf(aVar.getChildCount())));
        }
        NotificationMsgBean notificationMsgBean = aVar.f().get(0);
        cVar.f24303g.setImageResource(pv.a.a(EnumNotificationMsgType.fromString(notificationMsgBean.getMsgType()), true));
        cVar.f24307p.setText(y.a(this.f24280e, y.p(notificationMsgBean.getTime())));
        cVar.f24304i.setVisibility(aVar.g() ? 8 : 0);
        cVar.f24302f.setVisibility(this.f24282g == 1 ? 0 : 8);
        cVar.f24309r.setImageResource(R.mipmap.ic_arrow_group_down);
        cVar.f24302f.setChecked(this.f24284k.contains(aVar));
        cVar.f24302f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.home.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f24336a.q0(cVar, aVar, view);
            }
        });
    }

    private void T(c cVar, ov.a aVar) {
        cVar.f24297a.setVisibility(8);
        cVar.f24298b.setVisibility(0);
        cVar.f24306o.setVisibility(0);
        cVar.f24308q.setVisibility(4);
        NotificationMsgBean notificationMsgBean = aVar.f().get(0);
        cVar.f24303g.setImageResource(pv.a.b(EnumNotificationMsgType.fromString(notificationMsgBean.getMsgType())));
        J0(cVar.f24305k, cVar.f24306o, notificationMsgBean.getTitle(), notificationMsgBean.getContent());
        cVar.f24307p.setText(y.a(this.f24280e, y.p(notificationMsgBean.getTime())));
        cVar.f24304i.setVisibility(notificationMsgBean.isReadFlag() ? 4 : 0);
        cVar.f24302f.setVisibility(this.f24282g == 1 ? 0 : 8);
        cVar.f24302f.setChecked(this.f24283i.contains(notificationMsgBean));
        cVar.f24309r.setImageResource(2131233035);
    }

    private void U(EnumNotificationMsgType enumNotificationMsgType, NotificationMsgBean notificationMsgBean) {
        NotificationMsgAttachmentBean notificationMsgAttachmentBean = (NotificationMsgAttachmentBean) xc0.b.a(notificationMsgBean.getAttachments(), NotificationMsgAttachmentBean.class);
        notificationMsgAttachmentBean.setUuid(notificationMsgBean.getMsgId());
        if (TextUtils.isEmpty(notificationMsgAttachmentBean.getDeviceId())) {
            f0.F(this.f24280e, R.string.not_add_device_remind);
            return;
        }
        String strH = ac0.a.h(notificationMsgAttachmentBean.getDeviceId());
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strH);
        if (baseALIoTDeviceW0 == null || !baseALIoTDeviceW0.isCamera()) {
            f0.F(this.f24280e, R.string.not_add_device_remind);
            return;
        }
        if (baseALIoTDeviceW0.getDeviceState() == EnumIoTDeviceState.LOADING) {
            f0.F(this.f24280e, R.string.tip_device_loading);
            return;
        }
        if (baseALIoTDeviceW0.getDeviceState() == EnumIoTDeviceState.OFFLINE) {
            f0.F(this.f24280e, R.string.tip_device_offline);
        } else {
            if (m.J(this.f24280e, strH, this.f24281f)) {
                return;
            }
            if (baseALIoTDeviceW0 instanceof ALCameraDevice) {
                V(enumNotificationMsgType, notificationMsgAttachmentBean, baseALIoTDeviceW0);
            } else {
                W(enumNotificationMsgType, notificationMsgAttachmentBean, baseALIoTDeviceW0);
            }
        }
    }

    private void V(EnumNotificationMsgType enumNotificationMsgType, NotificationMsgAttachmentBean notificationMsgAttachmentBean, BaseALIoTDevice baseALIoTDevice) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f24286p) < 500) {
            return;
        }
        this.f24286p = jCurrentTimeMillis;
        if (enumNotificationMsgType == EnumNotificationMsgType.MOTION || enumNotificationMsgType == EnumNotificationMsgType.AREA_INTRUSION_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.LINE_CROSSING_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.CAMERA_TAMPERING || enumNotificationMsgType == EnumNotificationMsgType.CRYING || enumNotificationMsgType == EnumNotificationMsgType.PERSON_DETECTED || enumNotificationMsgType == EnumNotificationMsgType.PERSON_ENHANCED || enumNotificationMsgType == EnumNotificationMsgType.GLASS_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.MEOW_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.BARK_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.SMOKE_ALARM_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.PET_DETECTED || enumNotificationMsgType == EnumNotificationMsgType.VEHICLE_DETECTED) {
            if (Math.abs((jCurrentTimeMillis / 1000) - notificationMsgAttachmentBean.getTime()) < 15) {
                i0(baseALIoTDevice.getDeviceIdMD5());
                return;
            } else {
                Z(baseALIoTDevice.getDeviceId(), notificationMsgAttachmentBean, enumNotificationMsgType);
                return;
            }
        }
        if (enumNotificationMsgType == EnumNotificationMsgType.SD_INSUFFICIENT_STORAGE) {
            j0(notificationMsgAttachmentBean, enumNotificationMsgType);
        } else {
            if (enumNotificationMsgType == EnumNotificationMsgType.CAMERA_BATTERY_EMPTY) {
                return;
            }
            i0(baseALIoTDevice.getDeviceIdMD5());
        }
    }

    @SuppressLint({"CheckResult"})
    private void W(EnumNotificationMsgType enumNotificationMsgType, NotificationMsgAttachmentBean notificationMsgAttachmentBean, BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice instanceof ALKasaDevice) {
            final ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - this.f24286p) < 500) {
                return;
            }
            this.f24286p = jCurrentTimeMillis;
            final long time = notificationMsgAttachmentBean.getTime();
            if (enumNotificationMsgType != EnumNotificationMsgType.AUDIO && enumNotificationMsgType != EnumNotificationMsgType.MOTION && enumNotificationMsgType != EnumNotificationMsgType.CRYING && enumNotificationMsgType != EnumNotificationMsgType.PERSON_DETECTED && enumNotificationMsgType != EnumNotificationMsgType.PERSON_ENHANCED && enumNotificationMsgType != EnumNotificationMsgType.CAMERA_TAMPERING && enumNotificationMsgType != EnumNotificationMsgType.IOT_DEVICE_MANUAL_RECORDING && enumNotificationMsgType != EnumNotificationMsgType.IOT_DOOR_BELL_RING) {
                d0(this.f24280e, aLKasaDevice);
                return;
            }
            f0.w(this.f24280e);
            if (TextUtils.isEmpty(notificationMsgAttachmentBean.getUuid())) {
                o0(aLKasaDevice, time);
            } else {
                k80.a.f80702k.f(notificationMsgAttachmentBean.getUuid()).o0(bf0.a.a()).N0(new g() { // from class: lp.i
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82026a.r0(aLKasaDevice, time, (RetrieveActivityResponse) obj);
                    }
                }, new g() { // from class: lp.j
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82029a.s0(aLKasaDevice, time, (Throwable) obj);
                    }
                });
            }
        }
    }

    @SuppressLint({"CheckResult"})
    private void Z(final String str, final NotificationMsgAttachmentBean notificationMsgAttachmentBean, final EnumNotificationMsgType enumNotificationMsgType) {
        if (TextUtils.isEmpty(notificationMsgAttachmentBean.getUuid()) || !s0.a(notificationMsgAttachmentBean.getUuid())) {
            j0(notificationMsgAttachmentBean, enumNotificationMsgType);
            return;
        }
        f0.w(this.f24280e);
        final long time = notificationMsgAttachmentBean.getTime();
        ze0.q.h0((CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class)).P(new l() { // from class: lp.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return NotificationExpandableAdapter.t0(str, notificationMsgAttachmentBean, (CloudVideoRepository) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).N0(new g() { // from class: lp.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82034a.u0(time, str, notificationMsgAttachmentBean, enumNotificationMsgType, (CloudVideoV2) obj);
            }
        }, new g() { // from class: lp.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82039a.v0(notificationMsgAttachmentBean, enumNotificationMsgType, (Throwable) obj);
            }
        });
    }

    private String a0(NotificationMsgBean notificationMsgBean) {
        if (notificationMsgBean.getAttachments() == null) {
            return null;
        }
        String deviceId = ((NotificationMsgAttachmentBean) xc0.b.a(notificationMsgBean.getAttachments(), NotificationMsgAttachmentBean.class)).getDeviceId();
        if (TextUtils.isEmpty(deviceId)) {
            return null;
        }
        return ac0.a.h(deviceId);
    }

    private void c0(NotificationMsgBean notificationMsgBean) {
        BaseALIoTDevice baseALIoTDeviceW0;
        String strA0 = a0(notificationMsgBean);
        if (strA0 == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(strA0)) == null) {
            return;
        }
        if (baseALIoTDeviceW0.getDeviceState() == EnumIoTDeviceState.LOADING) {
            f0.F(this.f24280e, R.string.tip_device_loading);
        } else if (baseALIoTDeviceW0.getDeviceState() == EnumIoTDeviceState.OFFLINE) {
            f0.F(this.f24280e, R.string.tip_device_offline);
        } else {
            com.tplink.iot.devicecommon.utils.a.a(this.f24280e, baseALIoTDeviceW0);
        }
    }

    private void d0(Activity activity, ALKasaDevice aLKasaDevice) {
        b10.a.e(activity, aLKasaDevice);
    }

    private void e0(NotificationMsgBean notificationMsgBean) {
        BaseALIoTDevice baseALIoTDeviceW0;
        String strA0 = a0(notificationMsgBean);
        if (TextUtils.isEmpty(strA0) || (baseALIoTDeviceW0 = TPIoTClientManager.W0(strA0)) == null) {
            return;
        }
        if (baseALIoTDeviceW0.getDeviceState() == EnumIoTDeviceState.LOADING) {
            f0.F(this.f24280e, R.string.tip_device_loading);
        } else if (baseALIoTDeviceW0.getDeviceState() == EnumIoTDeviceState.OFFLINE) {
            f0.F(this.f24280e, R.string.tip_device_offline);
        } else {
            PowerStripDetailActivity.si(this.f24280e, baseALIoTDeviceW0.getOriginalDeviceIdMD5(), 1);
        }
    }

    private void f0(NotificationMsgBean notificationMsgBean) {
        BaseALIoTDevice baseALIoTDeviceW0;
        String strA0 = a0(notificationMsgBean);
        if (strA0 == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(strA0)) == null) {
            return;
        }
        if (baseALIoTDeviceW0.getDeviceState() == EnumIoTDeviceState.LOADING) {
            f0.F(this.f24280e, R.string.tip_device_loading);
        } else if (baseALIoTDeviceW0.getDeviceState() == EnumIoTDeviceState.OFFLINE) {
            f0.F(this.f24280e, R.string.tip_device_offline);
        } else {
            SensorDetailActivity.Ci(this.f24280e, strA0, notificationMsgBean.getMsgType());
        }
    }

    private void g0(CloudVideoV2 cloudVideoV2, String str) {
        if (cloudVideoV2 != null) {
            if (cloudVideoV2.getPartCloudVideos() == null || cloudVideoV2.getPartCloudVideos().size() <= 0) {
                FragmentActivity fragmentActivity = this.f24280e;
                f0.C(fragmentActivity, fragmentActivity.getString(R.string.video_can_not_play_remind));
                return;
            }
            PartCloudVideoSecure partCloudVideoSecure = cloudVideoV2.getPartCloudVideos().get(0);
            if (partCloudVideoSecure == null || partCloudVideoSecure.getUri() == null) {
                return;
            }
            h0(str, partCloudVideoSecure.getM3u8(), partCloudVideoSecure.getUri(), partCloudVideoSecure.getDuration(), partCloudVideoSecure.getStartTimestamp(), cloudVideoV2.getUuid());
        }
    }

    private void h0(String str, String str2, String str3, long j11, long j12, String str4) {
        Intent intent = new Intent(this.f24280e, (Class<?>) CloudVideoListActivity.class);
        intent.putExtra("cloud_video_device_id", str);
        if (str2 != null && str3 != null) {
            intent.putExtra("cloud_video_m3u8", str2);
            intent.putExtra("cloud_video_uri", str3);
            intent.putExtra("cloud_video_duration", j11);
            intent.putExtra("cloud_video_timestamp", j12);
            intent.putExtra("cloud_video_uuid", str4);
        }
        this.f24280e.startActivity(intent);
    }

    private void i0(String str) {
        if (this.f24280e != null) {
            Intent intent = new Intent(this.f24280e, (Class<?>) VideoPlayActivity.class);
            intent.putExtra("device_id_md5", str);
            intent.putExtra(IoTSubDevice.STATUS_ONLINE, true);
            this.f24280e.startActivity(intent);
        }
    }

    @SuppressLint({"CheckResult"})
    private void j0(final NotificationMsgAttachmentBean notificationMsgAttachmentBean, final EnumNotificationMsgType enumNotificationMsgType) {
        f0.w(this.f24280e);
        final String strH = ac0.a.h(notificationMsgAttachmentBean.getDeviceId());
        final long time = notificationMsgAttachmentBean.getTime();
        if ((enumNotificationMsgType == EnumNotificationMsgType.MOTION || enumNotificationMsgType == EnumNotificationMsgType.AREA_INTRUSION_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.LINE_CROSSING_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.CAMERA_TAMPERING || enumNotificationMsgType == EnumNotificationMsgType.CRYING || enumNotificationMsgType == EnumNotificationMsgType.PERSON_DETECTED || enumNotificationMsgType == EnumNotificationMsgType.PERSON_ENHANCED || enumNotificationMsgType == EnumNotificationMsgType.GLASS_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.MEOW_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.BARK_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.SMOKE_ALARM_DETECTION || enumNotificationMsgType == EnumNotificationMsgType.PET_DETECTED || enumNotificationMsgType == EnumNotificationMsgType.VEHICLE_DETECTED) && (System.currentTimeMillis() / 1000) - time < 60) {
            f0.j();
            i0(strH);
        } else {
            final CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) d.e(strH, CameraSettingRepository.class);
            ze0.q.h0((CommonCameraRepository) d.e(strH, CommonCameraRepository.class)).P(new n()).P(new l() { // from class: lp.o
                @Override // df0.l
                public final Object apply(Object obj) {
                    return NotificationExpandableAdapter.w0(cameraSettingRepository, notificationMsgAttachmentBean, (CameraComponent) obj);
                }
            }).o0(bf0.a.a()).N0(new g() { // from class: lp.p
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82044a.x0(strH, time, cameraSettingRepository, enumNotificationMsgType, obj);
                }
            }, new g() { // from class: lp.q
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82049a.y0(strH, (Throwable) obj);
                }
            });
        }
    }

    private void k0(EnumNotificationMsgType enumNotificationMsgType, NotificationMsgBean notificationMsgBean) {
        if (enumNotificationMsgType == null || notificationMsgBean == null) {
            return;
        }
        int i11 = a.f24288a[enumNotificationMsgType.ordinal()];
        switch (i11) {
            case 1:
                ShareDeviceActivity.Gh(this.f24280e, true);
                break;
            case 2:
                FirmwareSlideActivity.Bh(this.f24280e, "message_center");
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
                U(enumNotificationMsgType, notificationMsgBean);
                break;
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
                BillingActivity.fh(this.f24280e, v.D());
                break;
            case 34:
                c0(notificationMsgBean);
                break;
            case 35:
            case 36:
            case 37:
            case 38:
                f0(notificationMsgBean);
                break;
            default:
                switch (i11) {
                    case 46:
                    case 47:
                        e0(notificationMsgBean);
                        break;
                    case 48:
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                        l0(notificationMsgBean);
                        break;
                }
                break;
        }
    }

    private void l0(NotificationMsgBean notificationMsgBean) {
        NotificationMsgAttachmentBean notificationMsgAttachmentBean = (NotificationMsgAttachmentBean) xc0.b.c(notificationMsgBean.getAttachments(), NotificationMsgAttachmentBean.class);
        if (notificationMsgAttachmentBean == null || notificationMsgAttachmentBean.getIac() == null || TextUtils.isEmpty(notificationMsgAttachmentBean.getIac().getTaskId())) {
            return;
        }
        e.t().e(notificationMsgAttachmentBean.getIac().getTaskId());
    }

    private void m0(TPCheckboxCompat tPCheckboxCompat, int i11, ov.a aVar) {
        if (this.f24284k.contains(aVar)) {
            this.f24284k.remove(aVar);
            tPCheckboxCompat.setChecked(false);
            List<NotificationMsgBean> listF = aVar.f();
            if (listF != null) {
                Iterator<NotificationMsgBean> it = listF.iterator();
                while (it.hasNext()) {
                    this.f24283i.remove(it.next());
                }
            }
        } else {
            this.f24284k.add(aVar);
            tPCheckboxCompat.setChecked(true);
            List<NotificationMsgBean> listF2 = aVar.f();
            if (listF2 != null) {
                for (NotificationMsgBean notificationMsgBean : listF2) {
                    if (!this.f24283i.contains(notificationMsgBean)) {
                        this.f24283i.add(notificationMsgBean);
                    }
                }
            }
        }
        if (aVar.a()) {
            notifyItemRangeChanged(i11 + 1, aVar.getChildCount());
        }
    }

    private void n0(TPCheckboxCompat tPCheckboxCompat, int i11, NotificationMsgBean notificationMsgBean, ov.a aVar) {
        if (notificationMsgBean == null) {
            return;
        }
        boolean z11 = true;
        if (this.f24282g != 1) {
            notificationMsgBean.setReadFlag(true);
            notifyItemChanged(i11);
            if (notificationMsgBean.getMsgType() != null) {
                k0(EnumNotificationMsgType.fromString(notificationMsgBean.getMsgType()), notificationMsgBean);
                return;
            }
            return;
        }
        if (this.f24283i.contains(notificationMsgBean)) {
            this.f24283i.remove(notificationMsgBean);
            tPCheckboxCompat.setChecked(false);
        } else {
            this.f24283i.add(notificationMsgBean);
            tPCheckboxCompat.setChecked(true);
        }
        if (aVar == null || !aVar.a() || aVar.getChildCount() <= 1) {
            return;
        }
        Iterator<NotificationMsgBean> it = aVar.f().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!this.f24283i.contains(it.next())) {
                z11 = false;
                break;
            }
        }
        if (!z11) {
            this.f24284k.remove(aVar);
        } else if (!this.f24284k.contains(aVar)) {
            this.f24284k.add(aVar);
        }
        notifyItemChanged(q(t(aVar)));
    }

    @SuppressLint({"CheckResult"})
    private void o0(final ALKasaDevice aLKasaDevice, final long j11) {
        k80.a.f80702k.A(aLKasaDevice.getLocalIoTDevice(), this.f24287q).o0(bf0.a.a()).N0(new g() { // from class: lp.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82021a.z0(j11, aLKasaDevice, (Boolean) obj);
            }
        }, new g() { // from class: lp.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82024a.A0(aLKasaDevice, (Throwable) obj);
            }
        });
    }

    private boolean p0(String str) {
        return str.matches("\\d{4}\\.\\d{2}\\.\\d{2}.*?");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(c cVar, ov.a aVar, View view) {
        m0(cVar.f24302f, cVar.getAdapterPosition(), aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(ALKasaDevice aLKasaDevice, long j11, RetrieveActivityResponse retrieveActivityResponse) throws Exception {
        if (retrieveActivityResponse != null && retrieveActivityResponse.getActivity() != null) {
            com.tplinkra.iot.activities.Activity activity = retrieveActivityResponse.getActivity();
            if (activity.getEvent() != null) {
                SimpleEvent event = activity.getEvent();
                Video videoC = pv.a.c(event.getData());
                if (!TextUtils.isEmpty(event.getId()) && videoC != null) {
                    f0.j();
                    b10.a.c(this.f24280e, aLKasaDevice.getDeviceId(), videoC.getStreamUrl(), event.getId(), videoC.getDuration().longValue());
                    return;
                }
            }
        }
        o0(aLKasaDevice, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(ALKasaDevice aLKasaDevice, long j11, Throwable th2) throws Exception {
        o0(aLKasaDevice, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t t0(String str, NotificationMsgAttachmentBean notificationMsgAttachmentBean, CloudVideoRepository cloudVideoRepository) throws Exception {
        return cloudVideoRepository.q0(str, notificationMsgAttachmentBean.getUuid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(long j11, String str, NotificationMsgAttachmentBean notificationMsgAttachmentBean, EnumNotificationMsgType enumNotificationMsgType, CloudVideoV2 cloudVideoV2) throws Exception {
        f0.j();
        if (j11 <= 0 || (System.currentTimeMillis() / 1000) - j11 <= 60) {
            j0(notificationMsgAttachmentBean, enumNotificationMsgType);
        } else {
            g0(cloudVideoV2, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(NotificationMsgAttachmentBean notificationMsgAttachmentBean, EnumNotificationMsgType enumNotificationMsgType, Throwable th2) throws Exception {
        j0(notificationMsgAttachmentBean, enumNotificationMsgType);
        f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t w0(CameraSettingRepository cameraSettingRepository, NotificationMsgAttachmentBean notificationMsgAttachmentBean, CameraComponent cameraComponent) throws Exception {
        if (cameraComponent.isSupportCheckDetectEventState()) {
            return cameraSettingRepository.s0(notificationMsgAttachmentBean.getTime()).i0(new h());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ComponentBean> it = cameraComponent.getComponentList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ComponentBean next = it.next();
            if (ComponentType.SD_CARD.getComponentName().equals(next.getName())) {
                arrayList.add(next);
                break;
            }
        }
        return cameraSettingRepository.B0(new CameraComponent(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(String str, long j11, CameraSettingRepository cameraSettingRepository, EnumNotificationMsgType enumNotificationMsgType, Object obj) throws Exception {
        if (obj instanceof DetectEventState) {
            f0.j();
            DetectEventState detectEventState = (DetectEventState) obj;
            if (detectEventState.isEventFinish() && detectEventState.isVideoReady()) {
                PlaybackAndMemoriesActivity.Jh(this.f24280e, str, j11);
            } else {
                i0(str);
            }
        } else {
            SdCardInfoCache sdCardInfoCache = cameraSettingRepository.u0().getSdCardInfoCache();
            SdCardStatus status = sdCardInfoCache != null ? sdCardInfoCache.getStatus() : null;
            if (enumNotificationMsgType == EnumNotificationMsgType.SD_INSUFFICIENT_STORAGE) {
                if (SdCardStatus.NORMAL.equals(status) || SdCardStatus.UNFORMATTED.equals(status) || SdCardStatus.INSUFFICIENT.equals(status) || SdCardStatus.FULL.equals(status)) {
                    Intent intent = com.tplink.iot.Utils.iot.m.M(str) ? new Intent(this.f24280e, (Class<?>) ChildCamAndHubStoreManageActivity.class) : new Intent(this.f24280e, (Class<?>) StoreManageActivity.class);
                    intent.putExtra("device_id_md5", str);
                    this.f24280e.startActivity(intent);
                } else {
                    CameraSettingsActivity.Di(this.f24280e, str, true);
                }
            } else if ((SdCardStatus.NORMAL.equals(status) || SdCardStatus.FULL.equals(status)) && j11 > 0 && (System.currentTimeMillis() / 1000) - j11 > 60) {
                PlaybackAndMemoriesActivity.Jh(this.f24280e, str, j11);
            } else {
                i0(str);
            }
        }
        f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(String str, Throwable th2) throws Exception {
        th2.printStackTrace();
        i0(str);
        f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0(long j11, ALKasaDevice aLKasaDevice, Boolean bool) throws Exception {
        f0.j();
        if (bool == null || !bool.booleanValue() || (System.currentTimeMillis() / 1000) - j11 <= 60) {
            d0(this.f24280e, aLKasaDevice);
        } else {
            b10.a.g(this.f24280e, aLKasaDevice.getDeviceId(), String.valueOf(j11 * 1000));
        }
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public void x(b bVar, ov.a aVar, NotificationMsgBean notificationMsgBean) {
        bVar.f24293e.setVisibility(0);
        bVar.f24291c.setVisibility(4);
        bVar.f24290b.setVisibility(4);
        J0(bVar.f24292d, bVar.f24293e, notificationMsgBean.getTitle(), notificationMsgBean.getContent());
        bVar.f24294f.setText(y.a(this.f24280e, y.p(notificationMsgBean.getTime())));
        bVar.f24289a.setVisibility(this.f24282g == 1 ? 0 : 8);
        bVar.f24289a.setChecked(this.f24283i.contains(notificationMsgBean));
        bVar.f24295g.setVisibility(notificationMsgBean.isReadFlag() ? 8 : 0);
        bVar.f24296i.setImageResource(2131233035);
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public void z(c cVar, ov.a aVar, boolean z11) {
        if (aVar.e() == 1) {
            T(cVar, aVar);
        } else if (aVar.e() == 2) {
            R(cVar, aVar);
        } else {
            Q(cVar, aVar);
        }
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter.g
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public void c(View view, int i11, ov.a aVar, NotificationMsgBean notificationMsgBean) {
        if (aVar == null || notificationMsgBean == null) {
            return;
        }
        try {
            n0((TPCheckboxCompat) view.findViewById(R.id.checkbox), i11, notificationMsgBean, aVar);
        } catch (Exception e11) {
            qb0.a.e("onChildClicked error--" + e11.getMessage());
        }
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public b B(ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_notification_item_group_info, viewGroup, false));
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public c C(ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_notification_date_item_group, viewGroup, false));
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter.g
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public void k(View view, int i11, ov.a aVar) {
        if (aVar == null || aVar.e() != 1) {
            return;
        }
        try {
            n0((TPCheckboxCompat) view.findViewById(R.id.checkbox), i11, aVar.f().get(0), aVar);
        } catch (Exception unused) {
            qb0.a.e("onChildClicked error");
        }
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter.g
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public boolean l(ov.a aVar) {
        return false;
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter.g
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public boolean h(ov.a aVar, boolean z11) {
        return false;
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public ov.a u(int i11) {
        if (i11 < this.f24285o.size()) {
            return this.f24285o.get(i11);
        }
        return null;
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter
    public int s() {
        return this.f24285o.size();
    }
}
