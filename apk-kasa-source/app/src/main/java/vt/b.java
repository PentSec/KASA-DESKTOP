package vt;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.media.AudioRecord;
import android.util.Log;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.e;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.TPLongThreeMaterialDialog;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmGlobalConfigBean;
import com.tplink.iot.musicphonerhythm.enumerate.Sensitivity;
import com.tplink.iot.musicphonerhythm.enumerate.SpeedGap;
import com.tplink.iot.musicphonerhythm.views.MusicRhymeFirstShowGuideDialog;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.view.feedback.HelpAndFeedbackActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicRhythmUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: vt.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class C0774b implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f91799a;

        C0774b(p pVar) {
            this.f91799a = pVar;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f91799a.a();
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class d implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f91800a;

        d(q qVar) {
            this.f91800a = qVar;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f91800a.a();
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class e implements com.airbnb.lottie.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LottieAnimationView f91801a;

        /* JADX INFO: compiled from: MusicRhythmUtil.java */
        class a implements o.e<Integer[]> {
            a() {
            }

            @Override // o.e
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer[] a(o.b<Integer[]> bVar) {
                return new Integer[]{Integer.valueOf(Color.argb(BR.onLongClickListener, BR.viewHolder, 27, 255)), Integer.valueOf(Color.argb(255, 237, BR.markPointName, 255))};
            }
        }

        /* JADX INFO: renamed from: vt.b$e$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicRhythmUtil.java */
        class C0775b implements o.e<Integer[]> {
            C0775b() {
            }

            @Override // o.e
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer[] a(o.b<Integer[]> bVar) {
                return new Integer[]{Integer.valueOf(Color.argb(BR.liveTagVisible, 245, BR.onClickListener, BR.presenter)), Integer.valueOf(Color.argb(BR.viewHolder, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, BR.supportMap, BR.timeChangedListener))};
            }
        }

        /* JADX INFO: compiled from: MusicRhythmUtil.java */
        class c implements o.e<Integer[]> {
            c() {
            }

            @Override // o.e
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer[] a(o.b<Integer[]> bVar) {
                return new Integer[]{Integer.valueOf(Color.argb(BR.resolutionVisible, 62, BR.turnOnMFAClickListener, 242)), Integer.valueOf(Color.argb(255, 70, BR.visible, 255))};
            }
        }

        /* JADX INFO: compiled from: MusicRhythmUtil.java */
        class d implements o.e<Integer[]> {
            d() {
            }

            @Override // o.e
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer[] a(o.b<Integer[]> bVar) {
                return new Integer[]{Integer.valueOf(Color.argb(BR.resolutionVisible, 62, BR.turnOnMFAClickListener, 242)), Integer.valueOf(Color.argb(255, 70, BR.visible, 255))};
            }
        }

        e(LottieAnimationView lottieAnimationView) {
            this.f91801a = lottieAnimationView;
        }

        @Override // com.airbnb.lottie.k
        @SuppressLint({"RestrictedApi"})
        public void a(com.airbnb.lottie.e eVar) {
            for (i.d dVar : this.f91801a.t(new i.d("**"))) {
                qb0.a.d("mirror", dVar.g());
                if (dVar.h("矩形备份 2", 1) || dVar.h("矩形备份 5", 1) || dVar.h("矩形备份 8", 1) || dVar.h("矩形备份 11", 1) || dVar.h("矩形备份 14", 1) || dVar.h("矩形备份 17", 1) || dVar.h("矩形备份 20", 1)) {
                    this.f91801a.g(dVar, com.airbnb.lottie.l.D, new a());
                } else if (dVar.h("矩形备份 3", 1) || dVar.h("矩形备份 6", 1) || dVar.h("矩形备份 9", 1) || dVar.h("矩形备份 12", 1) || dVar.h("矩形备份 15", 1) || dVar.h("矩形备份 18", 1) || dVar.h("矩形备份 21", 1)) {
                    this.f91801a.g(dVar, com.airbnb.lottie.l.D, new C0775b());
                } else if (dVar.h("矩形备份 4", 1) || dVar.h("矩形备份 7", 1) || dVar.h("矩形备份 10", 1) || dVar.h("矩形备份 13", 1) || dVar.h("矩形备份 16", 1) || dVar.h("矩形备份 19", 1)) {
                    this.f91801a.g(dVar, com.airbnb.lottie.l.D, new c());
                } else {
                    this.f91801a.g(dVar, com.airbnb.lottie.l.D, new d());
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class f implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2 f91806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f91807b;

        f(TPMaterialDialogV2 tPMaterialDialogV2, o oVar) {
            this.f91806a = tPMaterialDialogV2;
            this.f91807b = oVar;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f91806a.dismiss();
            this.f91807b.cancel();
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class g implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f91808a;

        g(o oVar) {
            this.f91808a = oVar;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f91808a.a();
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class h implements TPLongThreeMaterialDialog.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPLongThreeMaterialDialog f91809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f91810b;

        h(TPLongThreeMaterialDialog tPLongThreeMaterialDialog, o oVar) {
            this.f91809a = tPLongThreeMaterialDialog;
            this.f91810b = oVar;
        }

        @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
        public void onClick(View view) {
            this.f91809a.dismiss();
            this.f91810b.cancel();
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class i implements TPLongThreeMaterialDialog.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f91811a;

        i(o oVar) {
            this.f91811a = oVar;
        }

        @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
        public void onClick(View view) {
            this.f91811a.a();
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class j implements TPLongThreeMaterialDialog.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f91812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f91813b;

        j(Activity activity, o oVar) {
            this.f91812a = activity;
            this.f91813b = oVar;
        }

        @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
        public void onClick(View view) {
            HelpAndFeedbackActivity.mh(this.f91812a, "https://www.tapo.com/app/#/faqDetail/122?locale=" + kt.d.g(), com.tplink.libbaseui.base.utils.q.b(R.string.iot_light_strips), new EnumFeedbackCategory[]{EnumFeedbackCategory.LIGHT_STRIP});
            this.f91813b.cancel();
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class k implements TPLongMaterialDialogV2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPLongMaterialDialogV2 f91814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f91815b;

        k(TPLongMaterialDialogV2 tPLongMaterialDialogV2, Activity activity) {
            this.f91814a = tPLongMaterialDialogV2;
            this.f91815b = activity;
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            this.f91814a.dismiss();
            this.f91815b.finish();
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class l implements TPLongMaterialDialogV2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPLongMaterialDialogV2 f91816a;

        l(TPLongMaterialDialogV2 tPLongMaterialDialogV2) {
            this.f91816a = tPLongMaterialDialogV2;
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            this.f91816a.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class m implements TPLongMaterialDialogV2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPLongMaterialDialogV2 f91817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f91818b;

        m(TPLongMaterialDialogV2 tPLongMaterialDialogV2, Activity activity) {
            this.f91817a = tPLongMaterialDialogV2;
            this.f91818b = activity;
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            this.f91817a.dismiss();
            this.f91818b.finish();
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class n implements TPLongMaterialDialogV2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPLongMaterialDialogV2 f91819a;

        n(TPLongMaterialDialogV2 tPLongMaterialDialogV2) {
            this.f91819a = tPLongMaterialDialogV2;
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            this.f91819a.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    public interface o {
        void a();

        void cancel();
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    public interface p {
        void a();
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    public interface q {
        void a();
    }

    public static ArrayList<String> a() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("single_lamp");
        return arrayList;
    }

    public static MusicRhythmGlobalConfigBean b() {
        return new MusicRhythmGlobalConfigBean(false, 280, 0, 100);
    }

    private static String c(String str) {
        str.hashCode();
        switch (str) {
            case "single_lamp":
                return "music_rhythm_single_lamp_mode.json";
            case "light_flow":
                return "music_rhythm_flowing_beam_mode.json";
            case "power_mode":
                return "music_rhythm_power_mode.json";
            default:
                return null;
        }
    }

    public static ArrayList<String> d() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("single_lamp");
        return arrayList;
    }

    public static String e(String str) {
        str.hashCode();
        switch (str) {
            case "single_lamp":
                return com.tplink.libbaseui.base.utils.q.b(R.string.music_rhythm_chameleon_control);
            case "light_flow":
                return com.tplink.libbaseui.base.utils.q.b(R.string.music_rhythm_flowing_beam);
            case "power_mode":
                return com.tplink.libbaseui.base.utils.q.b(R.string.music_rhythm_powerful_pulse);
            default:
                return com.tplink.libbaseui.base.utils.q.b(R.string.music_rhythm_chameleon_control);
        }
    }

    public static Sensitivity f(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? Sensitivity.NORMAL_SENSITIVE : Sensitivity.VERY_SENSITIVE : Sensitivity.SENSITIVE : Sensitivity.NORMAL_SENSITIVE : Sensitivity.LITTLE_SENSITIVE : Sensitivity.LESS_SENSITIVE;
    }

    public static SpeedGap g(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? SpeedGap.NORMAL_SPEED : SpeedGap.VERY_FAST : SpeedGap.FAST : SpeedGap.NORMAL_SPEED : SpeedGap.SLOW : SpeedGap.VERY_SLOW;
    }

    public static void h(Activity activity, int i11, o oVar) {
        if (activity == null) {
            return;
        }
        if (i11 < 2) {
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            builder.j(activity.getApplicationContext().getString(R.string.music_rhythm_not_in_same_wlan)).o(R.string.common_retry, R.color.common_iot_main_blue, new g(oVar)).m(R.string.common_cancel, new f(tPMaterialDialogV2Create, oVar)).g(8, 0).setCancelable(false).c(false).create();
            tPMaterialDialogV2Create.show();
            return;
        }
        TPLongThreeMaterialDialog.Builder builder2 = new TPLongThreeMaterialDialog.Builder(activity);
        TPLongThreeMaterialDialog tPLongThreeMaterialDialogCreate = builder2.create();
        builder2.setMessage(R.string.music_rhythm_more_troubleshooting_message).l(R.string.music_rhythm_more_troubleshooting_button, R.color.common_iot_main_blue, new j(activity, oVar)).o(R.string.common_retry, R.color.common_iot_main_blue, new i(oVar)).j(R.string.common_cancel, new h(tPLongThreeMaterialDialogCreate, oVar)).d(8, 0).setCancelable(false).c(false).create();
        tPLongThreeMaterialDialogCreate.show();
    }

    public static void i(Activity activity, p pVar) {
        if (activity == null) {
            return;
        }
        new TPMaterialDialogV2.Builder(activity).setMessage(R.string.music_rhythm_double_check_quit_notice).l(R.string.common_leave, R.color.common_grey, new C0774b(pVar)).o(R.string.camera_alarm_stay, R.color.common_iot_main_blue, new a()).g(8, 8).setCancelable(false).c(false).create().show();
    }

    public static void j(FragmentManager fragmentManager) {
        MusicRhymeFirstShowGuideDialog.Pc().show(fragmentManager, MusicRhymeFirstShowGuideDialog.f46785c);
    }

    public static void k(Activity activity) {
        if (activity == null) {
            return;
        }
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
        TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        builder.g(activity.getApplicationContext().getString(R.string.music_rhythm_others_stop_details)).l(R.string.common_ok, R.color.common_iot_main_blue, new m(tPLongMaterialDialogV2Create, activity)).d(8, 0).setCancelable(false).c(false).create();
        if (tPLongMaterialDialogV2Create.isShowing()) {
            return;
        }
        tPLongMaterialDialogV2Create.show();
    }

    public static void l(Activity activity) {
        if (activity == null) {
            return;
        }
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
        TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        builder.g(activity.getApplicationContext().getString(R.string.music_rhythm_not_in_same_wlan)).l(R.string.common_ok, R.color.common_iot_main_blue, new k(tPLongMaterialDialogV2Create, activity)).d(8, 0).setCancelable(false).c(false).create();
        if (tPLongMaterialDialogV2Create.isShowing()) {
            return;
        }
        tPLongMaterialDialogV2Create.show();
    }

    public static void m(Activity activity) {
        if (activity == null) {
            return;
        }
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
        TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        builder.g(activity.getApplicationContext().getString(R.string.lightstrip_detail_music_rhythm_note)).l(R.string.common_ok, R.color.common_iot_main_blue, new l(tPLongMaterialDialogV2Create)).d(8, 0).setCancelable(false).c(false).create();
        if (tPLongMaterialDialogV2Create.isShowing()) {
            return;
        }
        tPLongMaterialDialogV2Create.show();
    }

    public static void n(Activity activity, q qVar) {
        if (activity == null) {
            return;
        }
        new TPMaterialDialogV2.Builder(activity).setMessage(R.string.music_rhythm_others_stop_note).l(R.string.smart_action_device_turn_off, R.color.common_grey, new d(qVar)).o(R.string.common_cancel, R.color.common_iot_main_blue, new c()).g(8, 8).setCancelable(false).c(false).create().show();
    }

    public static void o(Activity activity) {
        if (activity == null) {
            return;
        }
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
        TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        builder.g(activity.getApplicationContext().getString(R.string.music_rhythm_is_user_device)).l(R.string.common_ok, R.color.common_iot_main_blue, new n(tPLongMaterialDialogV2Create)).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    public static void p(LottieAnimationView lottieAnimationView, String str) {
        try {
            lottieAnimationView.setImageAssetsFolder("images/");
            com.airbnb.lottie.e eVarB = e.b.b(lottieAnimationView.getContext(), c(str));
            lottieAnimationView.h();
            lottieAnimationView.setProgress(0.0f);
            if (eVarB != null) {
                lottieAnimationView.setComposition(eVarB);
            }
            lottieAnimationView.q();
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.e(new e(lottieAnimationView));
        } catch (Exception unused) {
            Log.e("lottie", "load local lottie anim error");
        }
    }

    public static boolean q(Context context) {
        boolean z11 = false;
        if (ContextCompat.checkSelfPermission(context, "android.permission.RECORD_AUDIO") != 0) {
            return false;
        }
        AudioRecord audioRecord = new AudioRecord(1, 44100, 16, 1, 44100);
        try {
            boolean z12 = audioRecord.getRecordingState() == 1;
            if (audioRecord.getState() == 1) {
                audioRecord.startRecording();
                if (audioRecord.getRecordingState() != 3) {
                    audioRecord.stop();
                    z12 = false;
                }
                audioRecord.stop();
            }
            z11 = z12;
        } catch (Exception unused) {
        } catch (Throwable th2) {
            audioRecord.release();
            throw th2;
        }
        audioRecord.release();
        return z11;
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class a implements TPMaterialDialogV2.d {
        a() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
        }
    }

    /* JADX INFO: compiled from: MusicRhythmUtil.java */
    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
        }
    }
}
