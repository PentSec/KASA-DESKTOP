package com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem;

import an.h;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.work.PeriodicWorkRequest;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView;
import com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemViewPresenter;
import com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData;
import com.tplink.hellotp.features.device.camera.mediaplayer.MediaPlayerActivity;
import com.tplink.hellotp.features.device.detail.camera.CameraDetailActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.common.media.Image;
import com.tplinkra.common.media.Media;
import com.tplinkra.common.media.Video;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CameraClipItemView extends AbstractEventNotificationItemView<com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.b, com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.a, CameraClipItemViewModel> implements com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.b {
    private static final String L = "CameraClipItemView";
    private static final String M;
    private static final String P;
    private static final String Q;
    private static final String W;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f11858p0;
    private View.OnClickListener A;
    private View.OnClickListener B;
    private View.OnClickListener H;
    private c.a I;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SnapshotImageView f11859o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Button f11860p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Button f11861q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f11862r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private zd0.a f11863s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f11864v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f11865w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f11866x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f11867y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private k f11868z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!((CameraClipItemViewModel) ((AbstractEventNotificationItemView) CameraClipItemView.this).f11847k).r()) {
                CameraClipItemView.this.j1();
                return;
            }
            Intent intentBh = MediaPlayerActivity.Bh(CameraClipItemView.this.getContext(), CameraClipItemView.this.getClipData());
            if (((AbstractEventNotificationItemView) CameraClipItemView.this).f11846i != null) {
                ((AbstractEventNotificationItemView) CameraClipItemView.this).f11846i.W(intentBh, ((CameraClipItemViewModel) ((AbstractEventNotificationItemView) CameraClipItemView.this).f11847k).r() ? MediaPlayerActivity.f12658y : MediaPlayerActivity.f12657x);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceContext deviceContextD = t7.a.d(((CameraClipItemViewModel) ((AbstractEventNotificationItemView) CameraClipItemView.this).f11847k).k());
            if (deviceContextD == null || !deviceContextD.isDeviceOnline().booleanValue()) {
                CameraClipItemView cameraClipItemView = CameraClipItemView.this;
                cameraClipItemView.b2(cameraClipItemView.getResources().getString(p.alert_device_unreachable_title), CameraClipItemView.this.getResources().getString(p.alert_device_unreachable_message));
                return;
            }
            Activity activity = (Activity) CameraClipItemView.this.getContext();
            if (((AbstractEventNotificationItemView) CameraClipItemView.this).f11846i != null) {
                ((AbstractEventNotificationItemView) CameraClipItemView.this).f11846i.W(CameraDetailActivity.Bh(activity, deviceContextD, true, true), CameraDetailActivity.f12764x);
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CameraClipItemView.this.a2();
        }
    }

    class d implements h.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ an.c f11872a;

        d(an.c cVar) {
            this.f11872a = cVar;
        }

        @Override // an.h.c
        public void we() {
            an.c cVar = this.f11872a;
            if (cVar != null) {
                cVar.b(null);
            }
        }
    }

    class e implements j {
        e() {
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemView.j
        public void a() {
            CameraClipItemView.this.Y1(CameraClipItemViewPresenter.EventActionType.STREAM_VIDEO);
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemView.j
        public void b() {
            CameraClipItemView.this.N8(ActivityEventHelper.a(((CameraClipItemViewModel) ((AbstractEventNotificationItemView) CameraClipItemView.this).f11847k).n(), CameraClipItemView.this.f11863s.Y()));
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemView.j
        public void c() {
            CameraClipItemView.this.W1(CameraClipItemViewPresenter.EventActionType.STREAM_VIDEO);
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemView.j
        public void d() {
            CameraClipItemView.this.y1(CameraClipItemViewPresenter.EventActionType.STREAM_VIDEO);
        }
    }

    class f implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CameraClipItemViewPresenter.EventActionType f11875a;

        f(CameraClipItemViewPresenter.EventActionType eventActionType) {
            this.f11875a = eventActionType;
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemView.j
        public void a() {
            CameraClipItemView.this.Y1(this.f11875a);
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemView.j
        public void b() {
            if (this.f11875a == CameraClipItemViewPresenter.EventActionType.DOWNLOAD_VIDEO) {
                CameraClipItemView cameraClipItemView = CameraClipItemView.this;
                cameraClipItemView.L0(ActivityEventHelper.a(((CameraClipItemViewModel) ((AbstractEventNotificationItemView) cameraClipItemView).f11847k).h(), CameraClipItemView.this.f11863s.Y()), this.f11875a);
            } else {
                CameraClipItemView cameraClipItemView2 = CameraClipItemView.this;
                cameraClipItemView2.L0(ActivityEventHelper.a(((CameraClipItemViewModel) ((AbstractEventNotificationItemView) cameraClipItemView2).f11847k).m(), CameraClipItemView.this.f11863s.Y()), this.f11875a);
            }
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemView.j
        public void c() {
            CameraClipItemView.this.W1(this.f11875a);
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemView.j
        public void d() {
            CameraClipItemView.this.y1(this.f11875a);
        }
    }

    class g implements DialogInterface.OnClickListener {
        g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (CameraClipItemView.this.getPresenter() != 0) {
                ((com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.a) CameraClipItemView.this.getPresenter()).Y6(((CameraClipItemViewModel) ((AbstractEventNotificationItemView) CameraClipItemView.this).f11847k).getId(), ((CameraClipItemViewModel) ((AbstractEventNotificationItemView) CameraClipItemView.this).f11847k).getEventId());
            }
        }
    }

    static /* synthetic */ class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f11881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f11882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f11883d;

        static {
            int[] iArr = new int[CameraClipItemViewModel.TriggerType.values().length];
            f11883d = iArr;
            try {
                iArr[CameraClipItemViewModel.TriggerType.MANUAL_RECORDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11883d[CameraClipItemViewModel.TriggerType.SOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11883d[CameraClipItemViewModel.TriggerType.MOTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11883d[CameraClipItemViewModel.TriggerType.PERSON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11883d[CameraClipItemViewModel.TriggerType.BABY_CRY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11883d[CameraClipItemViewModel.TriggerType.RING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[CameraClipItemViewPresenter.EventActionType.values().length];
            f11882c = iArr2;
            try {
                iArr2[CameraClipItemViewPresenter.EventActionType.SHARE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11882c[CameraClipItemViewPresenter.EventActionType.STREAM_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11882c[CameraClipItemViewPresenter.EventActionType.DOWNLOAD_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr3 = new int[Media.Status.values().length];
            f11881b = iArr3;
            try {
                iArr3[Media.Status.ready.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11881b[Media.Status.preparing.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11881b[Media.Status.uploading.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11881b[Media.Status.failed.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11881b[Media.Status.deleted.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11881b[Media.Status.expired.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            int[] iArr4 = new int[CameraClipItemViewModel.DeletedType.values().length];
            f11880a = iArr4;
            try {
                iArr4[CameraClipItemViewModel.DeletedType.EXPIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11880a[CameraClipItemViewModel.DeletedType.OUT_OF_STORAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f11880a[CameraClipItemViewModel.DeletedType.USER_TRIGGERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    interface j {
        void a();

        void b();

        void c();

        void d();
    }

    public interface k {
        void a(String str, String str2);
    }

    static {
        String simpleName = CameraClipItemView.class.getSimpleName();
        M = simpleName + ".TAG_INFO_DIALOG_FRAGMENT";
        P = simpleName + ".TAG_CLIP_UNAVAILABLE_DIALOG";
        Q = simpleName + ".TAG_CLIP_NO_LONGER_AVAILABLE_DIALOG";
        W = simpleName + ".TAG_CLIP_IN_PROGRESS_DIALOG";
        f11858p0 = simpleName + ".TAG_REMOVE_CLIP_DIALOG";
    }

    public CameraClipItemView(Context context) {
        super(context);
        this.A = new a();
        this.B = new b();
        this.H = new c();
        this.I = new h();
    }

    private void C1() {
        this.f11867y.setVisibility(0);
        this.f11867y.setText(p.activity_expired);
        this.f11867y.setTextColor(getResources().getColor(u7.f.camera_clip_expired_color));
    }

    private void G0(SpannableStringBuilder spannableStringBuilder, String str) {
        Resources resources = getResources();
        if (resources == null || TextUtils.isEmpty(str)) {
            return;
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(resources.getAssets(), "Roboto/Roboto-Regular.ttf");
        int iIndexOf = spannableStringBuilder.toString().indexOf(str);
        if (iIndexOf == -1) {
            return;
        }
        spannableStringBuilder.setSpan(new co.a(typefaceCreateFromAsset), iIndexOf, str.length() + iIndexOf, 34);
    }

    private void I1() {
        this.f11867y.setVisibility(0);
        this.f11867y.setText(p.activity_manual_recording_subtext);
        this.f11867y.setTextColor(getResources().getColor(u7.f.mid_gray));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(String str, CameraClipItemViewPresenter.EventActionType eventActionType) {
        if (com.tplink.hellotp.util.f.INSTANCE.a(getContext(), str, U0(eventActionType, str))) {
            return;
        }
        b(getResources().getString(p.clip_download_failed_error));
    }

    private void L1() {
        this.f11867y.setVisibility(0);
        this.f11867y.setText(p.activity_manually_removed);
        this.f11867y.setTextColor(getResources().getColor(u7.f.camera_clip_manually_deleted_color));
    }

    private void P1() {
        if (((CameraClipItemViewModel) this.f11847k).p() != null) {
            int i11 = i.f11880a[((CameraClipItemViewModel) this.f11847k).p().ordinal()];
            if (i11 == 1 || i11 == 2) {
                C1();
            } else if (i11 != 3) {
                this.f11867y.setVisibility(8);
            } else {
                L1();
            }
        }
    }

    private void R1() {
        this.f11864v.setVisibility(0);
        this.f11865w.setVisibility(8);
        setupSnapShot((CameraClipItemViewModel) this.f11847k);
        setMessageText(this.f11862r);
        if (CameraClipItemViewModel.TriggerType.MANUAL_RECORDING == ((CameraClipItemViewModel) this.f11847k).o()) {
            I1();
        } else {
            this.f11867y.setVisibility(8);
        }
    }

    private void S1() {
        this.f11864v.setVisibility(8);
        this.f11865w.setVisibility(0);
        setMessageText(this.f11866x);
        P1();
    }

    private void T1() {
        this.f11864v.setVisibility(8);
        this.f11865w.setVisibility(0);
        this.f11867y.setVisibility(8);
        setMessageText(this.f11866x);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String U0(com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemViewPresenter.EventActionType r6, java.lang.String r7) {
        /*
            r5 = this;
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "MMddyyyy_HHmm"
            java.util.Locale r2 = java.util.Locale.ENGLISH
            r0.<init>(r1, r2)
            if (r7 == 0) goto L14
            java.lang.String r1 = ".mov"
            boolean r7 = r7.contains(r1)
            if (r7 == 0) goto L14
            goto L16
        L14:
            java.lang.String r1 = ".mp4"
        L16:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "KC_"
            r7.<init>(r2)
            VM extends fa.b r2 = r5.f11847k
            com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel r2 = (com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel) r2
            java.lang.String r2 = r2.i()
            r7.append(r2)
            java.lang.String r2 = "_"
            r7.append(r2)
            java.util.Date r2 = new java.util.Date
            VM extends fa.b r3 = r5.f11847k
            com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel r3 = (com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel) r3
            long r3 = r3.getViewModelTimeStamp()
            r2.<init>(r3)
            java.lang.String r0 = r0.format(r2)
            r7.append(r0)
            com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemViewPresenter$EventActionType r0 = com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemViewPresenter.EventActionType.DOWNLOAD_SNAPSHOT
            if (r0 != r6) goto L47
            java.lang.String r1 = ".jpg"
        L47:
            r7.append(r1)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = " "
            java.lang.String r0 = ""
            java.lang.String r6 = r6.replace(r7, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemView.U0(com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemViewPresenter$EventActionType, java.lang.String):java.lang.String");
    }

    private void U1(CameraClipItemViewPresenter.EventActionType eventActionType) {
        if (this.f11846i != null) {
            this.f11846i.x(AlertStyleDialogFragment.gd(getResources().getString(p.video_clip_in_progress_title), getResources().getString(CameraClipItemViewPresenter.EventActionType.DOWNLOAD_VIDEO == eventActionType ? p.download_video_clip_in_progress_text : p.play_video_clip_in_progress_text), AlertStyleDialogFragment.Tc(getContext())), W);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W1(CameraClipItemViewPresenter.EventActionType eventActionType) {
        if (this.f11846i != null) {
            this.f11846i.x(AlertStyleDialogFragment.gd(getResources().getString(p.video_clip_no_longer_available_title), p1(eventActionType), AlertStyleDialogFragment.Tc(getContext())), Q);
        }
    }

    private void Y0(j jVar) {
        Media.Status statusQ = ((CameraClipItemViewModel) this.f11847k).q();
        if (statusQ == null) {
            jVar.b();
        }
        switch (i.f11881b[statusQ.ordinal()]) {
            case 1:
                jVar.b();
                break;
            case 2:
            case 3:
                jVar.d();
                break;
            case 4:
                jVar.a();
                break;
            case 5:
            case 6:
                jVar.c();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y1(CameraClipItemViewPresenter.EventActionType eventActionType) {
        if (this.f11846i != null) {
            this.f11846i.x(AlertStyleDialogFragment.gd(getResources().getString(p.video_clip_unavailable_title), getResources().getString(CameraClipItemViewPresenter.EventActionType.DOWNLOAD_VIDEO == eventActionType ? p.download_video_clip_unavailable_text : p.play_video_clip_unavailable_text), AlertStyleDialogFragment.Tc(getContext())), P);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z1() {
        if (this.f11846i != null) {
            String string = getResources().getString(p.activity_remove_video_title);
            String string2 = getResources().getString(p.activity_remove_video_message);
            AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(getContext());
            builderLc.setPositiveButton(getResources().getString(p.button_remove).toUpperCase(), new g());
            this.f11846i.x(AlertStyleDialogFragment.gd(string, string2, builderLc), f11858p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a2() {
        if (getContext() == null) {
            return;
        }
        new com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c(getContext(), this.I, true, !((CameraClipItemViewModel) this.f11847k).r()).f();
    }

    private boolean e1() {
        Media.Status statusQ = ((CameraClipItemViewModel) this.f11847k).q();
        if (statusQ == null) {
            return false;
        }
        if (statusQ == Media.Status.preparing || statusQ == Media.Status.uploading) {
            if (System.currentTimeMillis() - ((CameraClipItemViewModel) this.f11847k).getViewModelTimeStamp() > PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
                return true;
            }
        }
        return false;
    }

    private boolean g1() {
        Media.Status status = Media.Status.deleted;
        return ((status == ((CameraClipItemViewModel) this.f11847k).q()) || (status == ((CameraClipItemViewModel) this.f11847k).l())) && (((CameraClipItemViewModel) this.f11847k).p() == CameraClipItemViewModel.DeletedType.USER_TRIGGERED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CameraMediaData getClipData() {
        String strA = ActivityEventHelper.a(((CameraClipItemViewModel) this.f11847k).m(), this.f11863s.Y());
        return CameraMediaData.a().k(((CameraClipItemViewModel) this.f11847k).i()).l(((CameraClipItemViewModel) this.f11847k).k()).m(((CameraClipItemViewModel) this.f11847k).getEventId()).q(Video.builder().url(ActivityEventHelper.a(((CameraClipItemViewModel) this.f11847k).h(), this.f11863s.Y())).streamUrl(ActivityEventHelper.a(((CameraClipItemViewModel) this.f11847k).n(), this.f11863s.Y())).status(((CameraClipItemViewModel) this.f11847k).q()).build()).o(Image.builder().url(strA).status(((CameraClipItemViewModel) this.f11847k).l()).build()).p(Long.valueOf(((CameraClipItemViewModel) this.f11847k).getViewModelTimeStamp())).j(((CameraClipItemViewModel) this.f11847k).getId()).n(((CameraClipItemViewModel) this.f11847k).r() ? CameraMediaData.MediaType.SNAP_SHOT : CameraMediaData.MediaType.VIDEO).i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1() {
        Y0(new f(((CameraClipItemViewModel) this.f11847k).r() ? CameraClipItemViewPresenter.EventActionType.DOWNLOAD_SNAPSHOT : CameraClipItemViewPresenter.EventActionType.DOWNLOAD_VIDEO));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1() {
        Y0(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n1(an.c cVar) {
        if (getContext() instanceof Activity) {
            an.h.a((Activity) getContext(), getResources().getString(p.alert_external_storage_allow_permission_title), getResources().getString(p.alert_external_storage_allow_permission_download_video_message), new d(cVar));
        }
    }

    private String p1(CameraClipItemViewPresenter.EventActionType eventActionType) {
        int i11 = i.f11882c[eventActionType.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : getResources().getString(p.download_video_clip_no_longer_available_text) : getResources().getString(p.play_video_clip_no_longer_available_text) : getResources().getString(p.share_video_clip_no_longer_available_text);
    }

    private String q1(CameraClipItemViewModel cameraClipItemViewModel, String str) {
        Resources resources = getResources();
        switch (i.f11883d[cameraClipItemViewModel.o().ordinal()]) {
            case 1:
                return resources.getString(p.activity_manual_recording_text, str);
            case 2:
                return resources.getString(p.notification_camera_item_detect_sound, str);
            case 3:
                return resources.getString(p.notification_camera_item_detect_motion, str);
            case 4:
                return resources.getString(p.activity_person_detected, str);
            case 5:
                return resources.getString(p.activity_baby_cry_detected, str);
            case 6:
                return resources.getString(p.activity_doorbell_press_detected, str);
            default:
                return "";
        }
    }

    private void setMessageText(TextView textView) {
        String strI = ((CameraClipItemViewModel) this.f11847k).i();
        if (TextUtils.isEmpty(strI)) {
            strI = "This Camera";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w1((CameraClipItemViewModel) this.f11847k, strI));
        G0(spannableStringBuilder, strI);
        textView.setText(spannableStringBuilder);
    }

    private void setupSnapShot(CameraClipItemViewModel cameraClipItemViewModel) {
        this.f11859o.e(cameraClipItemViewModel);
        this.f11859o.setOnSucceedClickListener(this.A);
        this.f11859o.setOnFailedClickListener(this.A);
        this.f11861q.setOnClickListener(this.B);
        this.f11860p.setOnClickListener(this.H);
    }

    private String w1(CameraClipItemViewModel cameraClipItemViewModel, String str) {
        return q1(cameraClipItemViewModel, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y1(CameraClipItemViewPresenter.EventActionType eventActionType) {
        if (getPresenter() != 0) {
            ((com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.a) getPresenter()).i3(((CameraClipItemViewModel) this.f11847k).getEventId(), eventActionType);
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.b
    public void F() {
        if (getContext() == null) {
            return;
        }
        Toast.makeText(getContext(), getResources().getString(p.clip_share_failed_error), 1).show();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.b
    public void G2(CameraClipItemViewPresenter.EventActionType eventActionType) {
        b(getResources().getString(p.notification_camera_item_video_not_available));
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.b
    public void H7(String str, CameraClipItemViewPresenter.EventActionType eventActionType) {
        L0(str, eventActionType);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, com.tplink.hellotp.features.activitycenterold.list.items.base.a
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public void c(CameraClipItemViewModel cameraClipItemViewModel) {
        super.c(cameraClipItemViewModel);
        if (g1()) {
            S1();
        } else if (h9.b.f(cameraClipItemViewModel)) {
            T1();
        } else {
            R1();
        }
        f();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.a i1() {
        da.a aVarJ = x7.i.u().j();
        return new CameraClipItemViewPresenter(aVarJ.a(), this.f11863s, aVarJ.b());
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.b
    public void N8(String str) {
        if (!(getContext() instanceof Activity) || TextUtils.isEmpty(str)) {
            return;
        }
        Intent intentBh = MediaPlayerActivity.Bh((Activity) getContext(), getClipData());
        i9.a aVar = this.f11846i;
        if (aVar != null) {
            aVar.W(intentBh, MediaPlayerActivity.f12657x);
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.b
    public void ae(CameraClipItemViewPresenter.EventActionType eventActionType) {
        if (e1()) {
            Y1(eventActionType);
        } else {
            U1(eventActionType);
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.b
    public void b(String str) {
        if (getContext() != null) {
            Toast.makeText(getContext(), str, 0).show();
        }
    }

    public void b2(String str, String str2) {
        r.a(L, "showUnreachableDialog() - message: " + str2);
        InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        infoDialogFragment.setArguments(bundle);
        infoDialogFragment.setCancelable(false);
        i9.a aVar = this.f11846i;
        if (aVar != null) {
            aVar.x(infoDialogFragment, M);
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.b
    public void ld() {
        k kVar = this.f11868z;
        if (kVar != null) {
            kVar.a(((CameraClipItemViewModel) this.f11847k).getId(), ((CameraClipItemViewModel) this.f11847k).getEventId());
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        this.f11859o = (SnapshotImageView) findViewById(u7.i.event_snapshot_view);
        this.f11860p = (Button) findViewById(u7.i.more_button);
        this.f11861q = (Button) findViewById(u7.i.streaming_button);
        this.f11862r = (TextView) findViewById(u7.i.event_text);
        this.f11863s = zd0.a.s(getContext());
        this.f11864v = findViewById(u7.i.clip_view);
        this.f11865w = findViewById(u7.i.media_deleted_view);
        this.f11866x = (TextView) findViewById(u7.i.message_text);
        this.f11867y = (TextView) findViewById(u7.i.clip_deleted_info);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (((CameraClipItemViewModel) this.f11847k).getIsSelectable()) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.b
    public void s(String str) {
        i9.a aVar = this.f11846i;
        if (aVar != null) {
            aVar.sb(str);
        }
    }

    public void setOnNotificationOperatedListener(k kVar) {
        this.f11868z = kVar;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView
    protected void setupIcon(ImageView imageView) {
        DeviceContextImpl deviceContextImplJ = ((CameraClipItemViewModel) this.f11847k).j();
        imageView.setActivated(true);
        if (deviceContextImplJ == null) {
            imageView.setImageResource(u7.h.icon_kc);
        } else {
            imageView.setImageDrawable(new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext()).a(deviceContextImplJ));
        }
    }

    public CameraClipItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A = new a();
        this.B = new b();
        this.H = new c();
        this.I = new h();
    }

    public CameraClipItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.A = new a();
        this.B = new b();
        this.H = new c();
        this.I = new h();
    }

    class h implements c.a {

        class a extends an.c {
            a() {
            }

            @Override // an.c
            public void b(an.b bVar) {
                super.b(bVar);
                CameraClipItemView.this.h1();
            }
        }

        h() {
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void b() {
            if (an.h.c(CameraClipItemView.this.getContext())) {
                CameraClipItemView.this.h1();
            } else {
                CameraClipItemView.this.n1(new a());
            }
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void c() {
            CameraClipItemView.this.Z1();
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void d() {
            if (((AbstractEventNotificationItemView) CameraClipItemView.this).f11847k == null || TextUtils.isEmpty(((CameraClipItemViewModel) ((AbstractEventNotificationItemView) CameraClipItemView.this).f11847k).getEventId())) {
                return;
            }
            if (((CameraClipItemViewModel) ((AbstractEventNotificationItemView) CameraClipItemView.this).f11847k).q() == Media.Status.ready) {
                ((com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.a) CameraClipItemView.this.getPresenter()).t0(((CameraClipItemViewModel) ((AbstractEventNotificationItemView) CameraClipItemView.this).f11847k).getEventId());
            } else {
                CameraClipItemView.this.W1(CameraClipItemViewPresenter.EventActionType.SHARE_VIDEO);
            }
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void a() {
        }
    }
}
