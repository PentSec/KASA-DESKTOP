package com.tplink.iot.firebase;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import bx.b;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.p0;
import com.tplink.iot.firebase.TapoFirebaseMessagingService;
import com.tplink.iot.model.notification.NotificationCenterManager;
import com.tplink.iot.view.firmware.FirmwareSlideActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TNotificationSnackbar;
import com.tplink.iot.view.login.LoginActivity;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.notification.NotificationClickActivity;
import com.tplink.iot.view.welcome.StartupActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libbaseui.base.core.l;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import com.tplink.libtapocameranetwork.model.NotificationEvent;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import com.tplink.libtpnetwork.enumerate.EnumNotificationMsgType;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import l70.k;
import r10.d;
import tw.g;
import tw.i;
import w10.e;

/* JADX INFO: loaded from: classes4.dex */
public class TapoFirebaseMessagingService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f42093b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static CloudMessageBean f42094c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f42095a;

    class a extends TNotificationSnackbar.l {
        a() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.TNotificationSnackbar.l
        public void a(TNotificationSnackbar tNotificationSnackbar, int i11) {
            super.a(tNotificationSnackbar, i11);
            CloudMessageBean cloudMessageBean = TapoFirebaseMessagingService.f42094c;
            TapoFirebaseMessagingService.h();
            if (i11 != 2 || cloudMessageBean == null) {
                return;
            }
            TapoFirebaseMessagingService.this.t(cloudMessageBean);
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.TNotificationSnackbar.l
        public void b(TNotificationSnackbar tNotificationSnackbar) {
            super.b(tNotificationSnackbar);
            TapoFirebaseMessagingService.f42093b.set(true);
        }
    }

    public static void h() {
        f42094c = null;
        f42093b.set(false);
    }

    private Activity i() {
        if (!l.d()) {
            return null;
        }
        Activity activityC = l.c();
        if ((activityC instanceof StartupActivity) || (activityC instanceof LoginActivity)) {
            return null;
        }
        return activityC;
    }

    private String j(Map<String, String> map, String str, String str2) {
        String str3;
        return (map == null || map.size() <= 0 || !map.containsKey(str) || (str3 = map.get(str)) == null) ? str2 : str3;
    }

    public static boolean k(CloudMessageBean cloudMessageBean) {
        return TextUtils.equals(cloudMessageBean.getMessageType(), EnumNotificationMsgType.RING_EVENT.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(Activity activity, CloudMessageBean cloudMessageBean, View view) {
        Intent intentA = ax.a.a(activity, cloudMessageBean);
        if (intentA != null) {
            activity.startActivity(intentA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(CloudMessageBean cloudMessageBean, Bitmap bitmap) throws Exception {
        qb0.a.f("TapoFirebaseMessagingService", "img download success");
        p(cloudMessageBean, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(CloudMessageBean cloudMessageBean, Throwable th2) throws Exception {
        qb0.a.f("TapoFirebaseMessagingService", "img download fail");
        p(cloudMessageBean, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(Activity activity, CloudMessageBean cloudMessageBean) {
        if (activity instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) activity;
            if (mainActivity.Rh()) {
                mainActivity.di(cloudMessageBean.getDeviceId());
                return;
            }
        }
        if (activity instanceof FirmwareSlideActivity) {
            ((FirmwareSlideActivity) activity).qh(cloudMessageBean.getDeviceId());
        }
    }

    private void p(CloudMessageBean cloudMessageBean, Bitmap bitmap) {
        String strH = ac0.a.h(cloudMessageBean.getDeviceId());
        if (!k(cloudMessageBean)) {
            q(cloudMessageBean, bitmap);
            return;
        }
        if (i() == null && cloudMessageBean.isMuteMsg()) {
            p0.a(strH);
            return;
        }
        if (i() == null || cloudMessageBean.isMuteMsg()) {
            return;
        }
        if (e.e(strH)) {
            r(cloudMessageBean, bitmap);
        } else {
            q(cloudMessageBean, bitmap);
        }
    }

    private void q(final CloudMessageBean cloudMessageBean, Bitmap bitmap) {
        final Activity activityI = i();
        if (activityI == null) {
            h();
        } else {
            g.a().c(activityI);
            TNotificationSnackbar.u(activityI, cloudMessageBean.getTitle(), 3000).A(cloudMessageBean.getContent()).C(bitmap).D(true).z(new View.OnClickListener() { // from class: vr.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TapoFirebaseMessagingService.l(activityI, cloudMessageBean, view);
                }
            }).y(new a()).G();
        }
    }

    private void r(CloudMessageBean cloudMessageBean, Bitmap bitmap) {
        if (i() == null) {
            h();
            return;
        }
        if (TextUtils.isEmpty(cloudMessageBean.getDeviceId())) {
            return;
        }
        String strH = ac0.a.h(cloudMessageBean.getDeviceId());
        if (cloudMessageBean.isRepeated() || !i.n(strH, NotificationEvent.RING_EVENT_ARRIVE)) {
            tw.e.m().y(cloudMessageBean, bitmap);
        }
    }

    @SuppressLint({"CheckResult"})
    private void s(final CloudMessageBean cloudMessageBean) {
        if (TextUtils.isEmpty(cloudMessageBean.getImgUrl())) {
            p(cloudMessageBean, null);
        } else {
            b.c(cloudMessageBean.getImgUrl()).N0(new df0.g() { // from class: vr.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f91715a.m(cloudMessageBean, (Bitmap) obj);
                }
            }, new df0.g() { // from class: vr.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f91717a.n(cloudMessageBean, (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void t(final CloudMessageBean cloudMessageBean) {
        if (cloudMessageBean == null) {
            return;
        }
        if (EnumMsgSubscribeType.MFA_VERIFICATION.equals(EnumMsgSubscribeType.fromString(cloudMessageBean.getMessageType()))) {
            NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this);
            NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(this, "VERIFICATION_CHANNEL_ID").setContentTitle(cloudMessageBean.getTitle()).setStyle(new NotificationCompat.BigTextStyle().bigText(getString(R.string.mfa_notification_content, cloudMessageBean.getVerificationCode()))).setSmallIcon(2131233663);
            if (m.i()) {
                smallIcon.setSmallIcon(R.drawable.ic_tapo_msg).setColor(getResources().getColor(R.color.notification_action_button));
            }
            if (i() != null) {
                Intent intent = new Intent(this, (Class<?>) NotificationClickActivity.class);
                intent.putExtra("msgType", cloudMessageBean.getMessageType());
                intent.putExtra("code", cloudMessageBean.getVerificationCode());
                smallIcon.setContentIntent(PendingIntent.getActivity(this, 0, intent, z70.b.d() ? 167772160 : 134217728));
                smallIcon.setAutoCancel(true);
            }
            notificationManagerCompatFrom.notify((int) System.currentTimeMillis(), smallIcon.build());
            return;
        }
        if (!EnumMsgSubscribeType.KASA_KS230_DEVICE_ABNORMAL.equals(EnumMsgSubscribeType.fromString(cloudMessageBean.getMessageType())) && !EnumMsgSubscribeType.KASA_KS230_DEVICE_LOAD_ABNORMAL.equals(EnumMsgSubscribeType.fromString(cloudMessageBean.getMessageType()))) {
            if (EnumNotificationMsgType.TP_SIMPLE_SETUP == EnumNotificationMsgType.fromString(cloudMessageBean.getMessageType())) {
                com.tplink.iot.devicefeature.tss.utils.b.a(cloudMessageBean);
                return;
            }
            EnumNotificationMsgType enumNotificationMsgTypeFromString = EnumNotificationMsgType.fromString(cloudMessageBean.getMessageType());
            if (!tw.e.m().n() || enumNotificationMsgTypeFromString == EnumNotificationMsgType.RING_EVENT || enumNotificationMsgTypeFromString.isImportantMsg()) {
                if (f42093b.get() && System.currentTimeMillis() - this.f42095a < 3000) {
                    if (!k(cloudMessageBean)) {
                        f42094c = cloudMessageBean;
                    }
                    return;
                } else {
                    f42094c = null;
                    this.f42095a = System.currentTimeMillis();
                    s(cloudMessageBean);
                    return;
                }
            }
            return;
        }
        final Activity activityI = i();
        if (activityI != null) {
            activityI.runOnUiThread(new Runnable() { // from class: vr.a
                @Override // java.lang.Runnable
                public final void run() {
                    TapoFirebaseMessagingService.o(activityI, cloudMessageBean);
                }
            });
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        String str;
        String strB;
        String strC;
        zp.a aVarG;
        TCAccountBean tCAccountBeanE;
        qb0.a.d("TapoFirebaseMessagingService", "From: " + remoteMessage.getFrom());
        qb0.a.d("TapoFirebaseMessagingService", "Data: " + remoteMessage.getData());
        String strJ = j(remoteMessage.getData(), "msgId", "");
        String strJ2 = j(remoteMessage.getData(), FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "");
        String strJ3 = j(remoteMessage.getData(), FirebaseAnalytics.Param.CONTENT, "");
        String strJ4 = j(remoteMessage.getData(), "msgType", "");
        String strJ5 = j(remoteMessage.getData(), "time", "");
        j(remoteMessage.getData(), "deviceCount", String.valueOf(0));
        j(remoteMessage.getData(), "userName", "");
        String strJ6 = j(remoteMessage.getData(), "deviceId", "");
        String strJ7 = j(remoteMessage.getData(), "imgUrl", "");
        String strJ8 = j(remoteMessage.getData(), "alias", "");
        String strJ9 = j(remoteMessage.getData(), "uuid", "");
        String strJ10 = j(remoteMessage.getData(), "summaryDate", "");
        String strJ11 = j(remoteMessage.getData(), "date", "");
        String strJ12 = j(remoteMessage.getData(), "code", "");
        String strJ13 = j(remoteMessage.getData(), "provisionees", "[]");
        String strJ14 = j(remoteMessage.getData(), "localTime", "");
        String strJ15 = j(remoteMessage.getData(), "pushMsgMethod", "");
        String strJ16 = j(remoteMessage.getData(), "eventId", "");
        String strJ17 = j(remoteMessage.getData(), "repeatedEventTag", "");
        if (!l.d() || (aVarG = u10.a.g()) == null || (tCAccountBeanE = aVarG.e()) == null || TextUtils.isEmpty(tCAccountBeanE.getCloudUserName())) {
            str = "";
        } else {
            str = "";
            ((NotificationCenterManager) s7.b.a(aVarG, NotificationCenterManager.class)).z();
        }
        if (TextUtils.isEmpty(k.b(remoteMessage))) {
            strB = strJ4;
            strC = str;
        } else {
            strB = k.b(remoteMessage);
            strC = k.c(remoteMessage);
        }
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        CloudMessageBean cloudMessageBean = new CloudMessageBean(strJ, strB, strJ5);
        cloudMessageBean.setTitle(strJ2);
        cloudMessageBean.setContent(strJ3);
        cloudMessageBean.setDeviceId(strJ6);
        cloudMessageBean.setImgUrl(strJ7);
        cloudMessageBean.setAlias(strJ8);
        cloudMessageBean.setUuid(strJ9);
        cloudMessageBean.setTaskId(strC);
        cloudMessageBean.setSummaryDate(strJ10);
        cloudMessageBean.setDate(strJ11);
        cloudMessageBean.setVerificationCode(strJ12);
        cloudMessageBean.setTssProvisionees(strJ13);
        cloudMessageBean.setLocalTime(strJ14);
        cloudMessageBean.setPushMsgMethod(strJ15);
        cloudMessageBean.setEventId(strJ16);
        cloudMessageBean.setRepeatedEventTag(strJ17);
        t(cloudMessageBean);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(@NonNull String str) {
        try {
            String strJ0 = d.H0().j0();
            if (org.apache.commons.lang.e.d(str)) {
                return;
            }
            if (!str.equals(strJ0)) {
                d.H0().N1(str);
            }
            qb0.a.f("TapoFirebaseMessagingService", "onNewToken====");
            ((TCMessagePushRepository) s7.b.a(u10.a.g(), TCMessagePushRepository.class)).P(h.f64144f, h.f64143e, str, h.f64139a, h.f64140b);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
