package com.tplink.iot.Utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.adapter.home.NotificationImportantMsgAdapter;
import com.tplink.iot.cloud.bean.share.EnumDeviceShareAction;
import com.tplink.iot.cloud.bean.share.params.DeviceShareActionListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceShareActionParams;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devices.sensor.view.SensorDetailActivity;
import com.tplink.iot.devices.ths.view.THSDetailActivity;
import com.tplink.iot.model.notification.NotificationCategoryBean;
import com.tplink.iot.view.cloudvideo.CloudVideoListActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceActivity;
import com.tplink.iot.view.firmware.FirmwareSlideActivity;
import com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity;
import com.tplink.iot.view.ipcamera.play.VideoPlayActivity;
import com.tplink.iot.view.ipcamera.setting.CameraSettingsActivity;
import com.tplink.iot.view.ipcamera.setting.StoreManageActivity;
import com.tplink.iot.view.ipcamera.setting.battery.BatterySettingActivity;
import com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage.ChildCamAndHubStoreManageActivity;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.iot.viewmodel.home.NotificationCenterViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libcloud.bean.NotificationMsgAttachmentBean;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2;
import com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo;
import com.tplink.libiotcloud.bean.cloudvideo.PartCloudVideoSecure;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.DetectEventState;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.enumerate.EnumNotificationMsgType;
import com.tplinkra.camera.impl.RetrieveActivityRequest;
import com.tplinkra.devicecapability.actions.request.ActionRequest;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: NotificationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bc\u0010dJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0007J \u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0007J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0007J0\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0007J \u0010!\u001a\u00020\u00042\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007J \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120\"2\u0010\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\"H\u0007J \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120\u001f2\u0010\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\"H\u0007J \u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\u0010\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\"H\u0007J*\u0010*\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010-\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+H\u0007JB\u00104\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u000102H\u0007J\"\u00106\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u00105\u001a\u00020\u0018H\u0002J$\u00109\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u0001072\u0006\u0010\u0016\u001a\u00020\u00152\b\u00108\u001a\u0004\u0018\u00010\u0012H\u0007J\u0010\u0010:\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0012H\u0007J\u001a\u0010;\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\u0012H\u0007J\u001a\u0010<\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\u0012H\u0007J\u001a\u0010=\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\u0012H\u0007J\u0012\u0010>\u001a\u0004\u0018\u00010\f2\u0006\u00108\u001a\u00020\u0012H\u0007J\"\u0010@\u001a\u00020\u00042\b\u0010?\u001a\u0004\u0018\u0001072\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u0012H\u0003J\u001a\u0010C\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u0001072\u0006\u0010B\u001a\u00020AH\u0002J*\u0010H\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u0001072\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0007J\u001a\u0010I\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u0001072\u0006\u0010\r\u001a\u00020\fH\u0007J*\u0010K\u001a\u00020\u00042\b\u0010?\u001a\u0004\u0018\u0001072\u0006\u0010J\u001a\u00020\f2\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003J$\u0010N\u001a\u00020\u00042\b\u0010?\u001a\u0004\u0018\u0001072\b\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010J\u001a\u00020\fH\u0003Jd\u0010X\u001a\u00020\u00042\b\u0010?\u001a\u0004\u0018\u0001072\u0006\u0010J\u001a\u00020\f2\b\u0010O\u001a\u0004\u0018\u00010\f2\b\u0010P\u001a\u0004\u0018\u00010\f2\u0006\u0010Q\u001a\u00020+2\u0006\u0010R\u001a\u00020+2\u0006\u0010S\u001a\u00020\f2\b\u0010T\u001a\u0004\u0018\u00010\f2\b\u0010U\u001a\u0004\u0018\u00010\f2\b\u0010W\u001a\u0004\u0018\u00010VH\u0003J\"\u0010Y\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u0001072\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0012\u0010[\u001a\u0004\u0018\u00010D2\u0006\u0010Z\u001a\u00020\u0012H\u0007J\u0012\u0010]\u001a\u00020\f2\b\u0010\\\u001a\u0004\u0018\u00010\fH\u0007J,\u0010_\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u0001072\b\u0010J\u001a\u0004\u0018\u00010\f2\u0006\u0010E\u001a\u00020D2\u0006\u0010^\u001a\u00020\bH\u0003J$\u0010`\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u0001072\u0006\u0010^\u001a\u00020\b2\b\u0010J\u001a\u0004\u0018\u00010\fH\u0003R\u0016\u0010b\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010-¨\u0006e"}, d2 = {"Lcom/tplink/iot/Utils/NotificationUtils;", "", "Landroid/content/Context;", "context", "Lpf0/j;", "z", "Lcom/tplink/libtpnetwork/enumerate/EnumNotificationMsgType;", "enumMsgType", "", "Q", "categoryType", "P", "", "deviceIdMD5", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/iot/model/notification/e;", "categoryBean", "U", "Lcom/tplink/cloud/bean/push/NotificationMsgBean;", "msgBean", ExifInterface.LATITUDE_SOUTH, "Landroidx/lifecycle/ViewModel;", "viewModel", "shareId", "", "isAccept", "Landroidx/fragment/app/FragmentActivity;", "activity", "j0", "item", "x0", "", "msgBeans", "B", "", "msgList", "H", "importMessages", "y0", "w", "msgCategory", "notReadCnt", "x", "", "time", "J", "type", RtspHeaders.Values.MODE, "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "helper", "Lcom/tplink/iot/adapter/home/NotificationImportantMsgAdapter$b;", "mOnItemAllClickListener", "m0", "isOperate", "v0", "Landroid/app/Activity;", "itemBean", "h0", "i0", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Y", "X", "O", "mContext", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/libkasanetwork/bean/ALKasaDevice;", "kasaDevice", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/libcloud/bean/NotificationMsgAttachmentBean;", "msgAttachment", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "alIoTDevice", "C", "b0", "deviceId", "K", "Lcom/tplink/libiotcloud/bean/cloudvideo/CloudVideoV2;", "cloudVideo", "Z", RetrieveActivityRequest.DATA_TYPE_M3U8, ActionRequest.TYPE_URI, FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "timestamp", "uuid", "eventLocalTime", "encryptType", "Lcom/tplink/libiotcloud/bean/cloudvideo/DecryptionInfo;", "decryptionInfo", "a0", "c0", "bean", "R", FirebaseAnalytics.Param.CONTENT, "I", "errorStatusType", "D", "z0", "b", "lastEnterLiveActivityTime", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NotificationUtils f23046a = new NotificationUtils();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static long lastEnterLiveActivityTime;

    /* JADX INFO: compiled from: NotificationUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f23049b;

        static {
            int[] iArr = new int[EnumNotificationMsgType.values().length];
            try {
                iArr[EnumNotificationMsgType.SHARE_LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumNotificationMsgType.NEW_FIRMWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumNotificationMsgType.FFS_NEW_DEVICE_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumNotificationMsgType.DEVICE_ACTIVITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumNotificationMsgType.MOTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumNotificationMsgType.PERSON_DETECTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumNotificationMsgType.PERSON_ENHANCED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumNotificationMsgType.CRYING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumNotificationMsgType.AUDIO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumNotificationMsgType.SD_NEED_INITIALIZATION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumNotificationMsgType.SD_INSUFFICIENT_STORAGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumNotificationMsgType.AREA_INTRUSION_DETECTION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumNotificationMsgType.LINE_CROSSING_DETECTION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumNotificationMsgType.CAMERA_TAMPERING.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumNotificationMsgType.GLASS_DETECTION.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumNotificationMsgType.ANTI_THEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumNotificationMsgType.SMOKE_ALARM_DETECTION.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumNotificationMsgType.MEOW_DETECTION.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumNotificationMsgType.BARK_DETECTION.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumNotificationMsgType.PET_DETECTED.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumNotificationMsgType.VEHICLE_DETECTED.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumNotificationMsgType.DELIVER_PACKAGE_DETECTED.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EnumNotificationMsgType.PICK_UP_PACKAGE_DETECTED.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EnumNotificationMsgType.RING_EVENT.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[EnumNotificationMsgType.MISS_RING_EVENT.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[EnumNotificationMsgType.CAMERA_BATTERY_EMPTY.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[EnumNotificationMsgType.CAMERA_BATTERY_FULLY_CHARGED.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[EnumNotificationMsgType.CAMERA_LOW_BATTERY.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[EnumNotificationMsgType.CAMERA_POWER_SAVING_MODE_ENABLED.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_CARE_TRIAL_EXPIRING_IN_3_DAYS.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_CARE_TRIAL_EXPIRED.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_EXPIRING_IN_3_DAYS.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_EXPIRED.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_PAYMENT_FAILED.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_HUB_TRIGGERED.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_CONTACT_SENSOR_TRIGGERED.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_MOTION_SENSOR_TRIGGERED.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_SENSOR_TEMP_TOO_COOL.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_SENSOR_TEMP_TOO_WARM.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_SENSOR_TOO_DRY.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_SENSOR_TOO_HUMID.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_SENSOR_WATER_LEAK_DETECTED.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_SENSOR_WATER_LEAK_SOLVED.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_SMART_BUTTON_TRIGGERED.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_SMART_SWITCH_TRIGGERED.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_THERMOSTAT_RADIATOR_VALVE.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_DEVICE_LOW_BATTERY.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_SENSOR_FREQUENTLY_TRIGGERED.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_DAILY_SUMMARY_CAN_CREATE.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_DAILY_SUMMARY_CREATED.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_CARE_WEEKLY_REPORT.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_CARE_WEEKLY_REPORT_NEW_FEATURE.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT_RELIEVE.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr[EnumNotificationMsgType.BRAND_PROMOTION.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr[EnumNotificationMsgType.MARKET_PROMOTION.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr[EnumNotificationMsgType.USER_RESEARCH.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr[EnumNotificationMsgType.ANNOUNCEMENT.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr[EnumNotificationMsgType.OTHER.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr[EnumNotificationMsgType.CHARGING_PRIVACY_MODE_ENABLE.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr[EnumNotificationMsgType.TAPO_DEVICE_POWER_PROTECTION.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr[EnumNotificationMsgType.ROBOT_BATTERY_EXCEPTION_EVENT.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr[EnumNotificationMsgType.ROBOT_CLEAN_RELATIVE_EVENT.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr[EnumNotificationMsgType.ROBOT_LOCATE_FAIL_EVENT.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr[EnumNotificationMsgType.ROBOT_ISSUE_DETECTED.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            f23048a = iArr;
            int[] iArr2 = new int[EnumIoTDeviceState.values().length];
            try {
                iArr2[EnumIoTDeviceState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr2[EnumIoTDeviceState.OFFLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused67) {
            }
            f23049b = iArr2;
        }
    }

    private NotificationUtils() {
    }

    private static final void A(Activity activity, EnumNotificationMsgType enumNotificationMsgType, NotificationMsgBean notificationMsgBean) {
        NotificationMsgAttachmentBean notificationMsgAttachmentBean = (NotificationMsgAttachmentBean) xc0.b.a(notificationMsgBean.getAttachments(), NotificationMsgAttachmentBean.class);
        if (notificationMsgAttachmentBean == null || TextUtils.isEmpty(notificationMsgAttachmentBean.getDeviceId())) {
            com.tplink.libbaseui.base.utils.f0.F(activity, R.string.not_add_device_remind);
            return;
        }
        notificationMsgAttachmentBean.setUuid(notificationMsgAttachmentBean.getMsgId());
        String strH = ac0.a.h(notificationMsgAttachmentBean.getDeviceId());
        BaseALIoTDevice baseALIoTDeviceS1 = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).s1(strH);
        boolean z11 = true;
        if (baseALIoTDeviceS1 == null) {
            D(activity, notificationMsgAttachmentBean.getDeviceId(), notificationMsgAttachmentBean, 1);
            return;
        }
        if (baseALIoTDeviceS1.getDeviceState() == EnumIoTDeviceState.LOADING) {
            com.tplink.libbaseui.base.utils.f0.F(activity, R.string.tip_device_loading);
            return;
        }
        if (baseALIoTDeviceS1.getDeviceState() == EnumIoTDeviceState.OFFLINE) {
            D(activity, notificationMsgAttachmentBean.getDeviceId(), notificationMsgAttachmentBean, 2);
            return;
        }
        if (baseALIoTDeviceS1 instanceof ALKasaDevice) {
            f23046a.W(activity, (ALKasaDevice) baseALIoTDeviceS1);
            return;
        }
        if ((baseALIoTDeviceS1 instanceof ALCameraDevice) && ((ALCameraDevice) baseALIoTDeviceS1).isBatteryEmpty()) {
            D(activity, notificationMsgAttachmentBean.getDeviceId(), notificationMsgAttachmentBean, 3);
            return;
        }
        kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        if (com.tplink.iot.viewmodel.home.m.J(activity, strH, fragmentActivity.getSupportFragmentManager())) {
            return;
        }
        String parentDeviceIDMD5 = baseALIoTDeviceS1.getParentDeviceIDMD5();
        if (baseALIoTDeviceS1.isSubDevice()) {
            if (parentDeviceIDMD5 != null && parentDeviceIDMD5.length() != 0) {
                z11 = false;
            }
            if (!z11) {
                if (com.tplink.iot.viewmodel.home.m.J(activity, parentDeviceIDMD5, fragmentActivity.getSupportFragmentManager())) {
                    return;
                }
                C(activity, enumNotificationMsgType, notificationMsgAttachmentBean, baseALIoTDeviceS1);
                return;
            }
        }
        C(activity, enumNotificationMsgType, notificationMsgAttachmentBean, baseALIoTDeviceS1);
    }

    public static final void B(List<NotificationMsgBean> msgBeans, ViewModel viewModel) {
        kotlin.jvm.internal.j.h(msgBeans, "msgBeans");
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        try {
            ((NotificationCenterViewModel) viewModel).w(msgBeans);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static final void C(Activity activity, EnumNotificationMsgType enumMsgType, NotificationMsgAttachmentBean msgAttachment, BaseALIoTDevice alIoTDevice) {
        kotlin.jvm.internal.j.h(enumMsgType, "enumMsgType");
        kotlin.jvm.internal.j.h(msgAttachment, "msgAttachment");
        kotlin.jvm.internal.j.h(alIoTDevice, "alIoTDevice");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - lastEnterLiveActivityTime) < 1500) {
            return;
        }
        lastEnterLiveActivityTime = jCurrentTimeMillis;
        if (enumMsgType == EnumNotificationMsgType.MOTION || enumMsgType == EnumNotificationMsgType.AREA_INTRUSION_DETECTION || enumMsgType == EnumNotificationMsgType.LINE_CROSSING_DETECTION || enumMsgType == EnumNotificationMsgType.CAMERA_TAMPERING || enumMsgType == EnumNotificationMsgType.CRYING || enumMsgType == EnumNotificationMsgType.PERSON_DETECTED || enumMsgType == EnumNotificationMsgType.PERSON_ENHANCED || enumMsgType == EnumNotificationMsgType.GLASS_DETECTION || enumMsgType == EnumNotificationMsgType.MEOW_DETECTION || enumMsgType == EnumNotificationMsgType.BARK_DETECTION || enumMsgType == EnumNotificationMsgType.SMOKE_ALARM_DETECTION || enumMsgType == EnumNotificationMsgType.PET_DETECTED || enumMsgType == EnumNotificationMsgType.VEHICLE_DETECTED || enumMsgType == EnumNotificationMsgType.PICK_UP_PACKAGE_DETECTED || enumMsgType == EnumNotificationMsgType.DELIVER_PACKAGE_DETECTED || enumMsgType == EnumNotificationMsgType.ANTI_THEFT || enumMsgType == EnumNotificationMsgType.RING_EVENT || enumMsgType == EnumNotificationMsgType.MISS_RING_EVENT) {
            if (Math.abs((jCurrentTimeMillis / ((long) 1000)) - msgAttachment.getTime()) < 15) {
                String deviceIdMD5 = alIoTDevice.getDeviceIdMD5();
                kotlin.jvm.internal.j.g(deviceIdMD5, "alIoTDevice.deviceIdMD5");
                b0(activity, deviceIdMD5);
                return;
            } else {
                String deviceId = alIoTDevice.getDeviceId();
                kotlin.jvm.internal.j.g(deviceId, "alIoTDevice.deviceId");
                K(activity, deviceId, msgAttachment, enumMsgType);
                return;
            }
        }
        if (enumMsgType == EnumNotificationMsgType.SD_INSUFFICIENT_STORAGE) {
            c0(activity, msgAttachment, enumMsgType);
            return;
        }
        if (enumMsgType == EnumNotificationMsgType.CAMERA_BATTERY_EMPTY || enumMsgType == EnumNotificationMsgType.CAMERA_BATTERY_FULLY_CHARGED || enumMsgType == EnumNotificationMsgType.CAMERA_POWER_SAVING_MODE_ENABLED || enumMsgType == EnumNotificationMsgType.CAMERA_LOW_BATTERY) {
            BatterySettingActivity.ph(activity, alIoTDevice.getDeviceIdMD5());
            return;
        }
        String deviceIdMD52 = alIoTDevice.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD52, "alIoTDevice.deviceIdMD5");
        b0(activity, deviceIdMD52);
    }

    @SuppressLint({"CheckResult"})
    private static final void D(final Activity activity, final String str, final NotificationMsgAttachmentBean notificationMsgAttachmentBean, final int i11) {
        if (str == null || TextUtils.isEmpty(notificationMsgAttachmentBean.getUuid()) || !s0.a(notificationMsgAttachmentBean.getUuid())) {
            z0(activity, i11, str);
            return;
        }
        com.tplink.libbaseui.base.utils.f0.w(activity);
        ze0.q qVarH0 = ze0.q.h0(s7.b.a(u10.a.g(), CloudVideoRepository.class));
        final yf0.l<CloudVideoRepository, ze0.t<? extends CloudVideoV2>> lVar = new yf0.l<CloudVideoRepository, ze0.t<? extends CloudVideoV2>>() { // from class: com.tplink.iot.Utils.NotificationUtils$dispatchSomeErrorStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends CloudVideoV2> invoke(CloudVideoRepository cloudVideoRepository) {
                kotlin.jvm.internal.j.h(cloudVideoRepository, "cloudVideoRepository");
                return cloudVideoRepository.q0(str, notificationMsgAttachmentBean.getUuid());
            }
        };
        ze0.q qVarO0 = qVarH0.P(new df0.l() { // from class: com.tplink.iot.Utils.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return NotificationUtils.E(lVar, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<CloudVideoV2, pf0.j> lVar2 = new yf0.l<CloudVideoV2, pf0.j>() { // from class: com.tplink.iot.Utils.NotificationUtils$dispatchSomeErrorStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudVideoV2 cloudVideoV2) {
                invoke2(cloudVideoV2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudVideoV2 cloudVideoV2) {
                if (cloudVideoV2 != null) {
                    com.tplink.libbaseui.base.utils.f0.j();
                    NotificationUtils.Z(activity, cloudVideoV2, str);
                } else {
                    com.tplink.libbaseui.base.utils.f0.j();
                    NotificationUtils.z0(activity, i11, str);
                }
            }
        };
        df0.g gVar = new df0.g() { // from class: com.tplink.iot.Utils.t
            @Override // df0.g
            public final void accept(Object obj) {
                NotificationUtils.F(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.Utils.NotificationUtils$dispatchSomeErrorStatus$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.libbaseui.base.utils.f0.j();
                NotificationUtils.z0(activity, i11, str);
            }
        };
        qVarO0.N0(gVar, new df0.g() { // from class: com.tplink.iot.Utils.u
            @Override // df0.g
            public final void accept(Object obj) {
                NotificationUtils.G(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t E(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[LOOP:1: B:17:0x0043->B:86:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List<com.tplink.cloud.bean.push.NotificationMsgBean> H(java.util.List<? extends com.tplink.cloud.bean.push.NotificationMsgBean> r10) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.Utils.NotificationUtils.H(java.util.List):java.util.List");
    }

    public static final String I(String content) {
        return content == null ? "" : content;
    }

    public static final String J(Context context, long time) {
        kotlin.jvm.internal.j.h(context, "context");
        if (DateUtils.isToday(time)) {
            String string = context.getString(R.string.today);
            kotlin.jvm.internal.j.g(string, "{\n                contex…ring.today)\n            }");
            return string;
        }
        if (nb0.a.c(new Date(time))) {
            String string2 = context.getString(R.string.yesterday);
            kotlin.jvm.internal.j.g(string2, "{\n                contex….yesterday)\n            }");
            return string2;
        }
        if (e00.a.n(time)) {
            String dateTime = DateUtils.formatDateTime(context, time, 2);
            kotlin.jvm.internal.j.g(dateTime, "{\n                DateUt…OW_WEEKDAY)\n            }");
            return dateTime;
        }
        if (e00.a.o(time)) {
            String dateTime2 = DateUtils.formatDateTime(context, time, 24);
            kotlin.jvm.internal.j.g(dateTime2, "{\n                DateUt…AT_NO_YEAR)\n            }");
            return dateTime2;
        }
        String dateTime3 = DateUtils.formatDateTime(context, time, 4);
        kotlin.jvm.internal.j.g(dateTime3, "{\n                DateUt…_SHOW_YEAR)\n            }");
        return dateTime3;
    }

    @SuppressLint({"CheckResult"})
    private static final void K(final Activity activity, final String str, final NotificationMsgAttachmentBean notificationMsgAttachmentBean, final EnumNotificationMsgType enumNotificationMsgType) {
        if (TextUtils.isEmpty(notificationMsgAttachmentBean.getUuid()) || !s0.a(notificationMsgAttachmentBean.getUuid())) {
            c0(activity, notificationMsgAttachmentBean, enumNotificationMsgType);
            return;
        }
        com.tplink.libbaseui.base.utils.f0.w(activity);
        ze0.q qVarH0 = ze0.q.h0(s7.b.a(u10.a.g(), CloudVideoRepository.class));
        final yf0.l<CloudVideoRepository, ze0.t<? extends CloudVideoV2>> lVar = new yf0.l<CloudVideoRepository, ze0.t<? extends CloudVideoV2>>() { // from class: com.tplink.iot.Utils.NotificationUtils$getCloudVideo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends CloudVideoV2> invoke(CloudVideoRepository cloudVideoRepository) {
                kotlin.jvm.internal.j.h(cloudVideoRepository, "cloudVideoRepository");
                return cloudVideoRepository.q0(str, notificationMsgAttachmentBean.getUuid());
            }
        };
        ze0.q qVarO0 = qVarH0.P(new df0.l() { // from class: com.tplink.iot.Utils.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return NotificationUtils.L(lVar, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<CloudVideoV2, pf0.j> lVar2 = new yf0.l<CloudVideoV2, pf0.j>() { // from class: com.tplink.iot.Utils.NotificationUtils$getCloudVideo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudVideoV2 cloudVideoV2) {
                invoke2(cloudVideoV2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudVideoV2 cloudVideoV2) {
                if (cloudVideoV2 == null) {
                    NotificationUtils.c0(activity, notificationMsgAttachmentBean, enumNotificationMsgType);
                } else {
                    com.tplink.libbaseui.base.utils.f0.j();
                    NotificationUtils.Z(activity, cloudVideoV2, str);
                }
            }
        };
        df0.g gVar = new df0.g() { // from class: com.tplink.iot.Utils.w
            @Override // df0.g
            public final void accept(Object obj) {
                NotificationUtils.M(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.Utils.NotificationUtils$getCloudVideo$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                NotificationUtils.c0(activity, notificationMsgAttachmentBean, enumNotificationMsgType);
            }
        };
        qVarO0.N0(gVar, new df0.g() { // from class: com.tplink.iot.Utils.x
            @Override // df0.g
            public final void accept(Object obj) {
                NotificationUtils.N(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t L(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final String O(NotificationMsgBean itemBean) {
        kotlin.jvm.internal.j.h(itemBean, "itemBean");
        if (itemBean.getAttachments() == null) {
            return null;
        }
        String deviceId = ((NotificationMsgAttachmentBean) xc0.b.a(itemBean.getAttachments(), NotificationMsgAttachmentBean.class)).getDeviceId();
        if (TextUtils.isEmpty(deviceId)) {
            return null;
        }
        return ac0.a.h(deviceId);
    }

    public static final int P(int categoryType) {
        switch (categoryType) {
            case 1:
                return 0;
            case 2:
                return R.drawable.ic_notification_tapo_care_svg36;
            case 3:
            default:
                return R.drawable.ic_notification_tapo_svg36;
            case 4:
                return R.drawable.ic_notification_update;
            case 5:
                return R.drawable.ic_notification_new_device_found;
            case 6:
                return R.drawable.ic_notification_share;
        }
    }

    public static final int Q(EnumNotificationMsgType enumMsgType) {
        if (enumMsgType == null) {
            return R.drawable.ic_notification_unkown_msg_type;
        }
        switch (a.f23048a[enumMsgType.ordinal()]) {
            case 1:
                return R.drawable.ic_notification_share;
            case 2:
                return R.drawable.ic_notification_update;
            case 3:
                return R.mipmap.ic_notification_ffs_new_device;
            case 4:
                return R.mipmap.ic_notification_device_activity;
            case 5:
                return R.mipmap.ic_notification_motion_detection;
            case 6:
                return R.mipmap.ic_notification_person_detected;
            case 7:
                return R.mipmap.ic_notification_person_enhanced;
            case 8:
                return R.mipmap.ic_notification_babycry;
            case 9:
                return R.mipmap.ic_notification_audio;
            case 10:
            case 11:
                return R.mipmap.ic_notification_sd;
            case 12:
                return R.mipmap.ic_notification_area_intrusion;
            case 13:
                return R.mipmap.ic_notification_line_crossing;
            case 14:
                return R.mipmap.ic_notification_tampering;
            case 15:
                return R.mipmap.ic_notification_glass;
            case 16:
            case 17:
                return R.mipmap.ic_notification_smoke_alarm;
            case 18:
                return R.mipmap.ic_notification_meow;
            case 19:
                return R.mipmap.ic_notification_bark;
            case 20:
                return R.mipmap.ic_notification_pet_detection;
            case 21:
                return R.mipmap.ic_notification_vehicle_detection;
            case 22:
                return R.mipmap.ic_notification_package_down;
            case 23:
                return R.mipmap.ic_notification_package_up;
            case 24:
                return R.mipmap.ic_notification_answered_ring;
            case 25:
                return R.mipmap.ic_notification_miss_ring;
            case 26:
                return R.mipmap.ic_notification_empty_power;
            case 27:
                return R.mipmap.ic_notification_full_power;
            case 28:
                return R.mipmap.ic_notification_camera_low_battery;
            case 29:
                return R.mipmap.ic_notification_power_saving;
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
                return R.mipmap.expire;
            case 35:
                return R.mipmap.ic_notification_hub_triggered;
            case 36:
                return R.mipmap.ic_notification_contact_sensor_triggered;
            case 37:
                return R.mipmap.ic_notification_motion_sensor_triggered;
            case 38:
                return R.mipmap.ic_notification_too_cool;
            case 39:
                return R.mipmap.ic_notification_too_warm;
            case 40:
            case 41:
            default:
                return R.drawable.ic_notification_unkown_msg_type;
            case 42:
            case 43:
                return R.mipmap.ic_notification_motion_sensor_triggered;
            case 44:
                return R.mipmap.ic_notification_button_triggered;
            case 45:
                return R.mipmap.ic_notification_switch_triggered;
            case 46:
                return R.mipmap.ic_notification_trv;
            case 47:
                return R.mipmap.ic_notification_low_battery;
            case 48:
                return R.mipmap.iot_notification_sensor_frequently_triggered;
            case 49:
            case 50:
                return R.mipmap.ic_notification_daily_summary_can_create;
            case 51:
            case 52:
                return R.mipmap.ic_notification_new_weekly_report;
            case 53:
            case 54:
                return R.drawable.ic_notification_overheat;
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                return R.mipmap.ic_notification_iac;
            case 60:
                return R.mipmap.ic_notification_privacy_mode;
            case 61:
                return R.mipmap.ic_notification_device_activity;
            case 62:
            case 63:
            case 64:
            case 65:
                return R.mipmap.iot_vac_36;
        }
    }

    public static final NotificationMsgAttachmentBean R(NotificationMsgBean bean) {
        kotlin.jvm.internal.j.h(bean, "bean");
        try {
            return (NotificationMsgAttachmentBean) xc0.b.c(bean.getAttachments(), NotificationMsgAttachmentBean.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final String S(Context context, NotificationMsgBean msgBean) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(msgBean, "msgBean");
        if (!TextUtils.isEmpty(msgBean.getTitle())) {
            return msgBean.getTitle();
        }
        EnumNotificationMsgType enumNotificationMsgTypeFromString = EnumNotificationMsgType.fromString(msgBean.getMsgType());
        if (enumNotificationMsgTypeFromString == null) {
            return "";
        }
        int i11 = a.f23048a[enumNotificationMsgTypeFromString.ordinal()];
        if (i11 == 60) {
            return context.getString(R.string.notification_privacy_mode_is_on_title);
        }
        switch (i11) {
            case 1:
                return context.getString(R.string.share_device_share_devices);
            case 2:
                return context.getString(R.string.drawer_firmware_update);
            case 3:
                return context.getString(R.string.wss_notification_title);
            case 4:
                return context.getString(R.string.device_activity);
            case 5:
            case 7:
                return context.getString(R.string.camera_motion_title);
            case 6:
                return context.getString(R.string.camera_person_detection);
            case 8:
                return context.getString(R.string.camera_baby_crying);
            case 9:
                return context.getString(R.string.camera_sound_detection);
            case 10:
                return context.getString(R.string.sdcard_not_initialized);
            case 11:
                return context.getString(R.string.sdcard_insufficient_storage);
            case 12:
                return context.getString(R.string.setting_area_intrusion);
            case 13:
                return context.getString(R.string.setting_line_crossing);
            case 14:
                return context.getString(R.string.setting_video_tampering);
            case 15:
                return context.getString(R.string.smart_trigger_camera_camera_glass_detected);
            case 16:
                return context.getString(R.string.notification_doorbell_was_taken_off_title);
            case 17:
                return context.getString(R.string.smart_trigger_camera_camera_alarm_detected);
            case 18:
                return context.getString(R.string.smart_trigger_camera_camera_meow_detected);
            case 19:
                return context.getString(R.string.smart_trigger_camera_camera_bark_detected);
            case 20:
                return context.getString(R.string.smart_trigger_camera_camera_pet_detected);
            case 21:
                return context.getString(R.string.smart_trigger_camera_camera_vehicle_detected);
            case 22:
                return context.getString(R.string.notification_package_delivery_detected_title);
            case 23:
                return context.getString(R.string.notification_package_pickup_detected_title);
            case 24:
                return context.getString(R.string.notification_ring_event_title);
            case 25:
                return context.getString(R.string.notification_miss_ring_event_title);
            case 26:
                return context.getString(R.string.camera_battery_empty);
            case 27:
                return context.getString(R.string.camera_battery_full_charged);
            case 28:
                return context.getString(R.string.switch_low_battery);
            case 29:
                return context.getString(R.string.camera_power_saving_mode_enabled);
            default:
                return "";
        }
    }

    public static final String T(Context context, int categoryType, String deviceIdMD5) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        switch (categoryType) {
            case 1:
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(deviceIdMD5);
                String string = baseALIoTDeviceW0 == null ? context.getString(R.string.device_already_removed) : com.tplink.iot.Utils.iot.q.f(context, baseALIoTDeviceW0);
                kotlin.jvm.internal.j.g(string, "{\n                val al…          }\n            }");
                return string;
            case 2:
                String string2 = context.getString(R.string.tapo_care);
                kotlin.jvm.internal.j.g(string2, "{\n                contex….tapo_care)\n            }");
                return string2;
            case 3:
                String string3 = context.getString(R.string.app_name);
                kotlin.jvm.internal.j.g(string3, "{\n                contex…g.app_name)\n            }");
                return string3;
            case 4:
                String string4 = context.getString(R.string.firmware_update);
                kotlin.jvm.internal.j.g(string4, "{\n                contex…are_update)\n            }");
                return string4;
            case 5:
                String string5 = context.getString(R.string.new_device_found);
                kotlin.jvm.internal.j.g(string5, "{\n                contex…vice_found)\n            }");
                return string5;
            case 6:
                String string6 = context.getString(R.string.device_sharing);
                kotlin.jvm.internal.j.g(string6, "{\n                contex…ce_sharing)\n            }");
                return string6;
            default:
                String string7 = context.getString(R.string.app_name);
                kotlin.jvm.internal.j.g(string7, "{\n                contex…g.app_name)\n            }");
                return string7;
        }
    }

    public static final String U(Context context, NotificationCategoryBean categoryBean) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(categoryBean, "categoryBean");
        switch (categoryBean.getMsgCategory()) {
            case 1:
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(categoryBean.getDeviceIdMD5());
                String string = baseALIoTDeviceW0 == null ? context.getString(R.string.device_already_removed) : com.tplink.iot.Utils.iot.q.f(context, baseALIoTDeviceW0);
                kotlin.jvm.internal.j.g(string, "if (alIoTDevice == null)…Device)\n                }");
                String strE = com.tplink.iot.Utils.iot.q.e(context, baseALIoTDeviceW0);
                if (strE == null || strE.length() == 0) {
                    return string;
                }
                return string + " | " + strE;
            case 2:
                String string2 = context.getString(R.string.tapo_care);
                kotlin.jvm.internal.j.g(string2, "{\n                contex….tapo_care)\n            }");
                return string2;
            case 3:
                String string3 = context.getString(R.string.app_name);
                kotlin.jvm.internal.j.g(string3, "{\n                contex…g.app_name)\n            }");
                return string3;
            case 4:
                String string4 = context.getString(R.string.firmware_update);
                kotlin.jvm.internal.j.g(string4, "{\n                contex…are_update)\n            }");
                return string4;
            case 5:
                String string5 = context.getString(R.string.new_device_found);
                kotlin.jvm.internal.j.g(string5, "{\n                contex…vice_found)\n            }");
                return string5;
            case 6:
                String string6 = context.getString(R.string.device_sharing);
                kotlin.jvm.internal.j.g(string6, "{\n                contex…ce_sharing)\n            }");
                return string6;
            default:
                String string7 = context.getString(R.string.app_name);
                kotlin.jvm.internal.j.g(string7, "{\n                contex…g.app_name)\n            }");
                return string7;
        }
    }

    public static final void V(Activity activity, NotificationMsgBean itemBean) {
        kotlin.jvm.internal.j.h(itemBean, "itemBean");
        String strO = O(itemBean);
        if (TextUtils.isEmpty(strO)) {
            return;
        }
        kotlin.jvm.internal.j.e(strO);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strO);
        if (baseALIoTDeviceW0 == null) {
            return;
        }
        if (baseALIoTDeviceW0.getDeviceState() == EnumIoTDeviceState.LOADING) {
            com.tplink.libbaseui.base.utils.f0.F(activity, R.string.tip_device_loading);
        } else if (baseALIoTDeviceW0.getDeviceState() == EnumIoTDeviceState.OFFLINE) {
            com.tplink.libbaseui.base.utils.f0.F(activity, R.string.tip_device_offline);
        } else if (activity instanceof FragmentActivity) {
            com.tplink.iot.devicecommon.utils.a.b((FragmentActivity) activity, strO);
        }
    }

    private final void W(Activity activity, ALKasaDevice aLKasaDevice) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        b10.a.e(activity, aLKasaDevice);
    }

    public static final void X(Activity activity, NotificationMsgBean itemBean) {
        BaseALIoTDevice baseALIoTDeviceW0;
        kotlin.jvm.internal.j.h(itemBean, "itemBean");
        String strO = O(itemBean);
        if (strO == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(strO)) == null) {
            return;
        }
        EnumIoTDeviceState deviceState = baseALIoTDeviceW0.getDeviceState();
        int i11 = deviceState == null ? -1 : a.f23049b[deviceState.ordinal()];
        if (i11 == 1) {
            com.tplink.libbaseui.base.utils.f0.F(activity, R.string.tip_device_loading);
            return;
        }
        if (i11 == 2) {
            com.tplink.libbaseui.base.utils.f0.F(activity, R.string.tip_device_offline);
        } else if (activity != null) {
            SensorDetailActivity.Companion aVar = SensorDetailActivity.INSTANCE;
            String msgType = itemBean.getMsgType();
            kotlin.jvm.internal.j.g(msgType, "itemBean.msgType");
            aVar.b(activity, strO, msgType);
        }
    }

    public static final void Y(Activity activity, NotificationMsgBean itemBean) {
        BaseALIoTDevice baseALIoTDeviceW0;
        kotlin.jvm.internal.j.h(itemBean, "itemBean");
        String strO = O(itemBean);
        if (strO == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(strO)) == null) {
            return;
        }
        EnumIoTDeviceState deviceState = baseALIoTDeviceW0.getDeviceState();
        int i11 = deviceState == null ? -1 : a.f23049b[deviceState.ordinal()];
        if (i11 == 1) {
            com.tplink.libbaseui.base.utils.f0.F(activity, R.string.tip_device_loading);
        } else if (i11 == 2) {
            com.tplink.libbaseui.base.utils.f0.F(activity, R.string.tip_device_offline);
        } else if (activity != null) {
            THSDetailActivity.INSTANCE.a(activity, strO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(Activity activity, CloudVideoV2 cloudVideoV2, String str) {
        if (cloudVideoV2 != null) {
            if (cloudVideoV2.getPartCloudVideos() == null || cloudVideoV2.getPartCloudVideos().size() <= 0) {
                com.tplink.libbaseui.base.utils.f0.C(activity, activity != null ? activity.getString(R.string.video_can_not_play_remind) : null);
                return;
            }
            PartCloudVideoSecure partCloudVideoSecure = cloudVideoV2.getPartCloudVideos().get(0);
            if (partCloudVideoSecure == null || partCloudVideoSecure.getUri() == null) {
                return;
            }
            String m3u8 = partCloudVideoSecure.getM3u8();
            String uri = partCloudVideoSecure.getUri();
            long duration = partCloudVideoSecure.getDuration();
            long startTimestamp = partCloudVideoSecure.getStartTimestamp();
            String uuid = cloudVideoV2.getUuid();
            kotlin.jvm.internal.j.g(uuid, "cloudVideo.uuid");
            a0(activity, str, m3u8, uri, duration, startTimestamp, uuid, cloudVideoV2.getEventLocalTime(), partCloudVideoSecure.getEncryptionMethod(), partCloudVideoSecure.getDecryptionInfo());
        }
    }

    private static final void a0(Activity activity, String str, String str2, String str3, long j11, long j12, String str4, String str5, String str6, DecryptionInfo decryptionInfo) {
        Intent intent = new Intent(activity, (Class<?>) CloudVideoListActivity.class);
        intent.putExtra("cloud_video_device_id", str);
        if (str2 != null && str3 != null) {
            intent.putExtra("cloud_video_m3u8", str2);
            intent.putExtra("cloud_video_uri", str3);
            intent.putExtra("cloud_video_duration", j11);
            intent.putExtra("cloud_video_timestamp", j12);
            intent.putExtra("cloud_video_uuid", str4);
        }
        if (str5 != null) {
            intent.putExtra("cloud_video_event_local_time", str5);
        }
        if (str6 != null && decryptionInfo != null) {
            intent.putExtra("cloud_video_encrypt", str6);
            if (decryptionInfo.getKey() != null) {
                intent.putExtra("cloud_video_encrypt_key", decryptionInfo.getKey());
            }
            if (decryptionInfo.getKeyUri() != null) {
                intent.putExtra("cloud_video_encrypt_key_uri", decryptionInfo.getKeyUri());
            }
        }
        if (activity != null) {
            activity.startActivity(intent);
        }
    }

    public static final void b0(Activity activity, String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) VideoPlayActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra(IoTSubDevice.STATUS_ONLINE, true);
            activity.startActivity(intent);
        }
    }

    @SuppressLint({"CheckResult"})
    public static final void c0(final Activity activity, NotificationMsgAttachmentBean msgAttachment, final EnumNotificationMsgType enumMsgType) {
        kotlin.jvm.internal.j.h(msgAttachment, "msgAttachment");
        kotlin.jvm.internal.j.h(enumMsgType, "enumMsgType");
        com.tplink.libbaseui.base.utils.f0.w(activity);
        final String deviceIdMD5 = ac0.a.h(msgAttachment.getDeviceId());
        final long time = msgAttachment.getTime();
        if ((enumMsgType == EnumNotificationMsgType.MOTION || enumMsgType == EnumNotificationMsgType.AREA_INTRUSION_DETECTION || enumMsgType == EnumNotificationMsgType.LINE_CROSSING_DETECTION || enumMsgType == EnumNotificationMsgType.CAMERA_TAMPERING || enumMsgType == EnumNotificationMsgType.CRYING || enumMsgType == EnumNotificationMsgType.PERSON_DETECTED || enumMsgType == EnumNotificationMsgType.PERSON_ENHANCED || enumMsgType == EnumNotificationMsgType.GLASS_DETECTION || enumMsgType == EnumNotificationMsgType.MEOW_DETECTION || enumMsgType == EnumNotificationMsgType.BARK_DETECTION || enumMsgType == EnumNotificationMsgType.SMOKE_ALARM_DETECTION || enumMsgType == EnumNotificationMsgType.PET_DETECTED || enumMsgType == EnumNotificationMsgType.VEHICLE_DETECTED || enumMsgType == EnumNotificationMsgType.PICK_UP_PACKAGE_DETECTED || enumMsgType == EnumNotificationMsgType.DELIVER_PACKAGE_DETECTED || enumMsgType == EnumNotificationMsgType.ANTI_THEFT || enumMsgType == EnumNotificationMsgType.RING_EVENT || enumMsgType == EnumNotificationMsgType.MISS_RING_EVENT) && (System.currentTimeMillis() / ((long) 1000)) - time < 60) {
            com.tplink.libbaseui.base.utils.f0.j();
            kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
            b0(activity, deviceIdMD5);
            return;
        }
        final CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CameraSettingRepository.class);
        ze0.q qVarH0 = ze0.q.h0(com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CommonCameraRepository.class));
        final NotificationUtils$handleCameraMotionDetection$1 notificationUtils$handleCameraMotionDetection$1 = new yf0.l<CommonCameraRepository, ze0.t<? extends CameraComponent>>() { // from class: com.tplink.iot.Utils.NotificationUtils$handleCameraMotionDetection$1
            @Override // yf0.l
            public final ze0.t<? extends CameraComponent> invoke(CommonCameraRepository obj) {
                kotlin.jvm.internal.j.h(obj, "obj");
                return obj.V1();
            }
        };
        ze0.q qVarP = qVarH0.P(new df0.l() { // from class: com.tplink.iot.Utils.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return NotificationUtils.d0(notificationUtils$handleCameraMotionDetection$1, obj);
            }
        });
        final NotificationUtils$handleCameraMotionDetection$2 notificationUtils$handleCameraMotionDetection$2 = new NotificationUtils$handleCameraMotionDetection$2(cameraSettingRepository, msgAttachment);
        ze0.q qVarO0 = qVarP.P(new df0.l() { // from class: com.tplink.iot.Utils.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return NotificationUtils.e0(notificationUtils$handleCameraMotionDetection$2, obj);
            }
        }).o0(bf0.a.a());
        df0.g gVar = new df0.g() { // from class: com.tplink.iot.Utils.a0
            @Override // df0.g
            public final void accept(Object obj) {
                NotificationUtils.f0(activity, deviceIdMD5, time, cameraSettingRepository, enumMsgType, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.Utils.NotificationUtils$handleCameraMotionDetection$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                throwable.printStackTrace();
                Activity activity2 = activity;
                String deviceIdMD52 = deviceIdMD5;
                kotlin.jvm.internal.j.g(deviceIdMD52, "deviceIdMD5");
                NotificationUtils.b0(activity2, deviceIdMD52);
                com.tplink.libbaseui.base.utils.f0.j();
            }
        };
        qVarO0.N0(gVar, new df0.g() { // from class: com.tplink.iot.Utils.b0
            @Override // df0.g
            public final void accept(Object obj) {
                NotificationUtils.g0(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t d0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t e0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(Activity activity, String deviceIdMD5, long j11, CameraSettingRepository cameraSettingRepository, EnumNotificationMsgType enumMsgType, Object obj) {
        kotlin.jvm.internal.j.h(enumMsgType, "$enumMsgType");
        if (obj instanceof DetectEventState) {
            com.tplink.libbaseui.base.utils.f0.j();
            DetectEventState detectEventState = (DetectEventState) obj;
            if (detectEventState.isEventFinish() && detectEventState.isVideoReady()) {
                PlaybackAndMemoriesActivity.Jh(activity, deviceIdMD5, j11);
            } else {
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                b0(activity, deviceIdMD5);
            }
        } else {
            SdCardInfoCache sdCardInfoCache = cameraSettingRepository.u0().getSdCardInfoCache();
            SdCardStatus status = sdCardInfoCache != null ? sdCardInfoCache.getStatus() : null;
            if (enumMsgType == EnumNotificationMsgType.SD_INSUFFICIENT_STORAGE) {
                if (SdCardStatus.NORMAL == status || SdCardStatus.UNFORMATTED == status || SdCardStatus.INSUFFICIENT == status || SdCardStatus.FULL == status) {
                    Intent intent = com.tplink.iot.Utils.iot.m.M(deviceIdMD5) ? new Intent(activity, (Class<?>) ChildCamAndHubStoreManageActivity.class) : new Intent(activity, (Class<?>) StoreManageActivity.class);
                    intent.putExtra("device_id_md5", deviceIdMD5);
                    if (activity != null) {
                        activity.startActivity(intent);
                    }
                } else {
                    CameraSettingsActivity.Di(activity, deviceIdMD5, true);
                }
            } else if ((SdCardStatus.NORMAL == status || SdCardStatus.FULL == status) && j11 > 0 && (System.currentTimeMillis() / ((long) 1000)) - j11 > 60) {
                PlaybackAndMemoriesActivity.Jh(activity, deviceIdMD5, j11);
            } else {
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
                b0(activity, deviceIdMD5);
            }
        }
        com.tplink.libbaseui.base.utils.f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void h0(Activity activity, ViewModel viewModel, NotificationMsgBean notificationMsgBean) {
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        EnumNotificationMsgType enumNotificationMsgTypeFromString = EnumNotificationMsgType.fromString(notificationMsgBean != null ? notificationMsgBean.getMsgType() : null);
        kotlin.jvm.internal.j.g(enumNotificationMsgTypeFromString, "fromString(itemBean?.msgType)");
        if (notificationMsgBean == null) {
        }
        switch (a.f23048a[enumNotificationMsgTypeFromString.ordinal()]) {
            case 1:
                ShareDeviceActivity.Gh(activity, true);
                break;
            case 2:
                FirmwareSlideActivity.Bh(activity, "message_center");
                break;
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
            case 25:
            case 27:
            case 28:
            case 29:
            case 60:
                A(activity, enumNotificationMsgTypeFromString, notificationMsgBean);
                break;
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
                BillingActivity.fh(activity, com.tplink.libbaseui.base.utils.v.D());
                break;
            case 35:
                V(activity, notificationMsgBean);
                break;
            case 36:
            case 37:
            case 42:
            case 43:
            case 44:
            case 48:
                X(activity, notificationMsgBean);
                break;
            case 38:
            case 39:
            case 40:
            case 41:
                Y(activity, notificationMsgBean);
                break;
            case 46:
                V(activity, notificationMsgBean);
                break;
            case 47:
                if (com.tplink.iot.Utils.iot.y.r(O(notificationMsgBean))) {
                    V(activity, notificationMsgBean);
                }
                break;
            case 53:
            case 54:
            case 61:
                V(activity, notificationMsgBean);
                break;
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                i0(notificationMsgBean);
                break;
            case 62:
            case 63:
            case 64:
            case 65:
                V(activity, notificationMsgBean);
                break;
        }
    }

    public static final void i0(NotificationMsgBean itemBean) {
        kotlin.jvm.internal.j.h(itemBean, "itemBean");
        NotificationMsgAttachmentBean notificationMsgAttachmentBean = (NotificationMsgAttachmentBean) xc0.b.c(itemBean.getAttachments(), NotificationMsgAttachmentBean.class);
        if (notificationMsgAttachmentBean == null || notificationMsgAttachmentBean.getIac() == null || TextUtils.isEmpty(notificationMsgAttachmentBean.getIac().getTaskId())) {
            return;
        }
        e70.e.t().e(notificationMsgAttachmentBean.getIac().getTaskId());
    }

    private final void j0(final ViewModel viewModel, final NotificationMsgBean notificationMsgBean, String str, boolean z11, final FragmentActivity fragmentActivity) {
        DeviceShareActionListParams deviceShareActionListParams = new DeviceShareActionListParams();
        DeviceShareActionParams deviceShareActionParams = new DeviceShareActionParams();
        deviceShareActionParams.setAction(z11 ? EnumDeviceShareAction.ACCEPT : EnumDeviceShareAction.REJECT);
        deviceShareActionParams.setShareId(str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(deviceShareActionParams);
        deviceShareActionListParams.setShareList(arrayList);
        kotlin.jvm.internal.j.f(viewModel, "null cannot be cast to non-null type com.tplink.iot.viewmodel.home.NotificationCenterViewModel");
        ze0.q<Integer> qVarO0 = ((NotificationCenterViewModel) viewModel).G(deviceShareActionListParams).o0(bf0.a.a());
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.Utils.NotificationUtils$handleDeviceShare$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                if (num != null && num.intValue() == 0) {
                    NotificationUtils.x0(notificationMsgBean, viewModel);
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(fragmentActivity, R.string.common_operation_failed);
                }
            }
        };
        ze0.q<Integer> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.Utils.j0
            @Override // df0.g
            public final void accept(Object obj) {
                NotificationUtils.k0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.Utils.NotificationUtils$handleDeviceShare$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.libbaseui.base.utils.f0.A(fragmentActivity, R.string.common_operation_failed);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.Utils.k0
            @Override // df0.g
            public final void accept(Object obj) {
                NotificationUtils.l0(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void m0(final int i11, final int i12, final NotificationMsgBean msgBean, final ViewModel viewModel, final FragmentActivity activity, BaseViewHolder helper, final NotificationImportantMsgAdapter.b bVar) {
        kotlin.jvm.internal.j.h(msgBean, "msgBean");
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        kotlin.jvm.internal.j.h(activity, "activity");
        kotlin.jvm.internal.j.h(helper, "helper");
        ((ImageView) helper.getView(R.id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationUtils.u0(i12, msgBean, viewModel, i11, bVar, view);
            }
        });
        View view = helper.itemView;
        kotlin.jvm.internal.j.g(view, "helper.itemView");
        TextView textView = (TextView) helper.getView(R.id.tv_btn1);
        TextView textView2 = (TextView) helper.getView(R.id.tv_btn2);
        Object objFromString = EnumNotificationMsgType.fromString(msgBean.getMsgType());
        if (objFromString == null) {
            objFromString = "";
        }
        boolean z11 = true;
        if (objFromString != EnumNotificationMsgType.SHARE_LAUNCH) {
            if (objFromString == EnumNotificationMsgType.NEW_FIRMWARE) {
                textView.setText(activity.getString(R.string.fw_update_now));
                textView2.setVisibility(8);
                view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.f0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        NotificationUtils.q0(i12, msgBean, viewModel, i11, activity, bVar, view2);
                    }
                });
                return;
            }
            if (!((objFromString == EnumNotificationMsgType.CAMERA_BATTERY_EMPTY || objFromString == EnumNotificationMsgType.CAMERA_LOW_BATTERY) || objFromString == EnumNotificationMsgType.TAPO_DEVICE_LOW_BATTERY)) {
                textView.setText(textView.getContext().getString(R.string.view_details));
                textView2.setVisibility(8);
                view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.i0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        NotificationUtils.t0(i12, msgBean, viewModel, i11, activity, bVar, view2);
                    }
                });
                return;
            } else {
                textView.setText(activity.getString(R.string.switch_how_to_replace_battery));
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.g0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        NotificationUtils.r0(i12, msgBean, viewModel, i11, activity, bVar, view2);
                    }
                });
                view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.h0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        NotificationUtils.s0(i12, msgBean, viewModel, i11, activity, bVar, view2);
                    }
                });
                textView2.setVisibility(8);
                return;
            }
        }
        NotificationMsgAttachmentBean notificationMsgAttachmentBeanR = R(msgBean);
        final String shareId = notificationMsgAttachmentBeanR != null ? notificationMsgAttachmentBeanR.getShareId() : null;
        if (shareId != null && shareId.length() != 0) {
            z11 = false;
        }
        if (z11) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            textView.setText(activity.getString(R.string.view_details));
        } else {
            textView.setText(activity.getString(R.string.share_device_accept));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    NotificationUtils.n0(i12, viewModel, msgBean, shareId, activity, i11, bVar, view2);
                }
            });
            textView2.setVisibility(0);
            textView2.setText(activity.getString(R.string.share_device_decline));
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    NotificationUtils.o0(i12, viewModel, msgBean, shareId, activity, i11, bVar, view2);
                }
            });
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NotificationUtils.p0(i12, msgBean, viewModel, i11, activity, bVar, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(int i11, ViewModel viewModel, NotificationMsgBean msgBean, String str, FragmentActivity activity, int i12, NotificationImportantMsgAdapter.b bVar, View view) {
        kotlin.jvm.internal.j.h(viewModel, "$viewModel");
        kotlin.jvm.internal.j.h(msgBean, "$msgBean");
        kotlin.jvm.internal.j.h(activity, "$activity");
        if (i11 == 0) {
            NotificationUtils notificationUtils = f23046a;
            notificationUtils.j0(viewModel, msgBean, str, true, activity);
            w0(notificationUtils, i12, msgBean, false, 4, null);
        } else if (bVar != null) {
            bVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(int i11, ViewModel viewModel, NotificationMsgBean msgBean, String str, FragmentActivity activity, int i12, NotificationImportantMsgAdapter.b bVar, View view) {
        kotlin.jvm.internal.j.h(viewModel, "$viewModel");
        kotlin.jvm.internal.j.h(msgBean, "$msgBean");
        kotlin.jvm.internal.j.h(activity, "$activity");
        if (i11 == 0) {
            NotificationUtils notificationUtils = f23046a;
            notificationUtils.j0(viewModel, msgBean, str, false, activity);
            w0(notificationUtils, i12, msgBean, false, 4, null);
        } else if (bVar != null) {
            bVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(int i11, NotificationMsgBean msgBean, ViewModel viewModel, int i12, FragmentActivity activity, NotificationImportantMsgAdapter.b bVar, View view) {
        kotlin.jvm.internal.j.h(msgBean, "$msgBean");
        kotlin.jvm.internal.j.h(viewModel, "$viewModel");
        kotlin.jvm.internal.j.h(activity, "$activity");
        if (i11 == 0) {
            x0(msgBean, viewModel);
            w0(f23046a, i12, msgBean, false, 4, null);
            h0(activity, viewModel, msgBean);
        } else if (bVar != null) {
            bVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(int i11, NotificationMsgBean msgBean, ViewModel viewModel, int i12, FragmentActivity activity, NotificationImportantMsgAdapter.b bVar, View view) {
        kotlin.jvm.internal.j.h(msgBean, "$msgBean");
        kotlin.jvm.internal.j.h(viewModel, "$viewModel");
        kotlin.jvm.internal.j.h(activity, "$activity");
        if (i11 == 0) {
            x0(msgBean, viewModel);
            w0(f23046a, i12, msgBean, false, 4, null);
            h0(activity, viewModel, msgBean);
        } else if (bVar != null) {
            bVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(int i11, NotificationMsgBean msgBean, ViewModel viewModel, int i12, FragmentActivity activity, NotificationImportantMsgAdapter.b bVar, View view) {
        BaseALIoTDevice baseALIoTDeviceW0;
        kotlin.jvm.internal.j.h(msgBean, "$msgBean");
        kotlin.jvm.internal.j.h(viewModel, "$viewModel");
        kotlin.jvm.internal.j.h(activity, "$activity");
        if (i11 != 0) {
            if (bVar != null) {
                bVar.d();
                return;
            }
            return;
        }
        x0(msgBean, viewModel);
        w0(f23046a, i12, msgBean, false, 4, null);
        NotificationMsgAttachmentBean notificationMsgAttachmentBean = (NotificationMsgAttachmentBean) xc0.b.a(msgBean.getAttachments(), NotificationMsgAttachmentBean.class);
        String deviceId = notificationMsgAttachmentBean != null ? notificationMsgAttachmentBean.getDeviceId() : null;
        if ((deviceId == null || deviceId.length() == 0) || (baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(notificationMsgAttachmentBean.getDeviceId()))) == null) {
            return;
        }
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "activity.supportFragmentManager");
        DeviceLowBatteryUtils.a(baseALIoTDeviceW0, supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(int i11, NotificationMsgBean msgBean, ViewModel viewModel, int i12, FragmentActivity activity, NotificationImportantMsgAdapter.b bVar, View view) {
        kotlin.jvm.internal.j.h(msgBean, "$msgBean");
        kotlin.jvm.internal.j.h(viewModel, "$viewModel");
        kotlin.jvm.internal.j.h(activity, "$activity");
        if (i11 == 0) {
            x0(msgBean, viewModel);
            w0(f23046a, i12, msgBean, false, 4, null);
            h0(activity, viewModel, msgBean);
        } else if (bVar != null) {
            bVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(int i11, NotificationMsgBean msgBean, ViewModel viewModel, int i12, FragmentActivity activity, NotificationImportantMsgAdapter.b bVar, View view) {
        kotlin.jvm.internal.j.h(msgBean, "$msgBean");
        kotlin.jvm.internal.j.h(viewModel, "$viewModel");
        kotlin.jvm.internal.j.h(activity, "$activity");
        if (i11 == 0) {
            x0(msgBean, viewModel);
            w0(f23046a, i12, msgBean, false, 4, null);
            h0(activity, viewModel, msgBean);
        } else if (bVar != null) {
            bVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(int i11, NotificationMsgBean msgBean, ViewModel viewModel, int i12, NotificationImportantMsgAdapter.b bVar, View view) {
        kotlin.jvm.internal.j.h(msgBean, "$msgBean");
        kotlin.jvm.internal.j.h(viewModel, "$viewModel");
        if (i11 == 0) {
            x0(msgBean, viewModel);
            f23046a.v0(i12, msgBean, false);
        } else if (bVar != null) {
            bVar.d();
        }
    }

    private final void v0(int i11, NotificationMsgBean notificationMsgBean, boolean z11) {
        String str = i11 == 1 ? z11 ? "important_msg_click" : "important_msg_close" : z11 ? "important_msg_click_on_detail_page" : "important_msg_close_on_detail_page";
        String msgType = notificationMsgBean.getMsgType();
        kotlin.jvm.internal.j.g(msgType, "msgBean.msgType");
        uo.r.i(str, msgType);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List<com.tplink.iot.model.notification.NotificationCategoryBean> w(java.util.List<? extends com.tplink.cloud.bean.push.NotificationMsgBean> r15) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.Utils.NotificationUtils.w(java.util.List):java.util.List");
    }

    static /* synthetic */ void w0(NotificationUtils notificationUtils, int i11, NotificationMsgBean notificationMsgBean, boolean z11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z11 = true;
        }
        notificationUtils.v0(i11, notificationMsgBean, z11);
    }

    private final NotificationCategoryBean x(int msgCategory, NotificationMsgBean msgBean, int notReadCnt, String deviceIdMD5) {
        int iP = P(msgCategory);
        String strI = I(msgBean.getContent());
        NotificationMsgAttachmentBean notificationMsgAttachmentBeanR = R(msgBean);
        String imgUrl = notificationMsgAttachmentBeanR != null ? notificationMsgAttachmentBeanR.getImgUrl() : null;
        long time = msgBean.getTime();
        String content = msgBean.getContent();
        kotlin.jvm.internal.j.g(content, "msgBean.content");
        int iQ = StringsKt__StringsKt.Q(content, SSLClient.COLON, 0, false, 6, null);
        String strF0 = "";
        if (iQ != -1) {
            try {
                String content2 = msgBean.getContent();
                kotlin.jvm.internal.j.g(content2, "msgBean.content");
                strF0 = StringsKt__StringsKt.f0(StringsKt__StringsKt.s0(content2, eg0.g.i(0, iQ)), SSLClient.DOUBLE_QUOTATION);
            } catch (Exception unused) {
            }
        }
        return new NotificationCategoryBean(msgCategory, kotlin.collections.r.n(msgBean), iP, notReadCnt, strI, strF0, imgUrl, time, deviceIdMD5);
    }

    public static final void x0(NotificationMsgBean item, ViewModel viewModel) {
        kotlin.jvm.internal.j.h(item, "item");
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        try {
            ((NotificationCenterViewModel) viewModel).J(item);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    static /* synthetic */ NotificationCategoryBean y(NotificationUtils notificationUtils, int i11, NotificationMsgBean notificationMsgBean, int i12, String str, int i13, Object obj) {
        if ((i13 & 8) != 0) {
            str = "";
        }
        return notificationUtils.x(i11, notificationMsgBean, i12, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List<com.tplink.cloud.bean.push.NotificationMsgBean> y0(java.util.List<? extends com.tplink.cloud.bean.push.NotificationMsgBean> r10) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.Utils.NotificationUtils.y0(java.util.List):java.util.List");
    }

    public static final void z(Context context) {
        if (context == null) {
            return;
        }
        try {
            Object systemService = context.getSystemService(StreamControlType.NOTIFICATION);
            kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).cancelAll();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(Activity activity, int i11, String str) {
        if (activity != null) {
            if (i11 == 2) {
                com.tplink.libbaseui.base.utils.f0.F(activity, R.string.tip_device_offline);
            } else if (i11 != 3) {
                com.tplink.libbaseui.base.utils.f0.F(activity, R.string.not_add_device_remind);
            } else {
                ew.e.g(activity, TPIoTClientManager.W0(xc0.h.a(str)));
            }
        }
    }
}
