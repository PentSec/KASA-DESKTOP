package com.tplink.hellotp.features.onboarding.settingsetup.activitynotification;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityNotificationFragment extends AbstractMvpFragment<Object, com.tplink.hellotp.features.onboarding.settingsetup.activitynotification.a> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f19388v = "ActivityNotificationFragment";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f19389w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f19390x;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f19392k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f19393o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private xk.a f19394p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19391i = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f19395q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f19396r = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f19397s = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ActivityNotificationFragment.this.getActivity() == null) {
                return;
            }
            ActivityNotificationFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!NotificationManagerCompat.from(ActivityNotificationFragment.this.getActivity()).areNotificationsEnabled()) {
                ActivityNotificationFragment activityNotificationFragment = ActivityNotificationFragment.this;
                activityNotificationFragment.de(activityNotificationFragment.getActivity(), ActivityNotificationFragment.f19390x, ActivityNotificationFragment.this.getString(p.alert_disabled_microphone_title), ActivityNotificationFragment.this.getString(p.alert_disabled_notifications_message));
            } else {
                ActivityNotificationFragment.this.getPresenter().m5(true);
                if (ActivityNotificationFragment.this.f19393o != null) {
                    ActivityNotificationFragment.this.f19393o.a(null);
                }
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityNotificationFragment.this.getPresenter().m5(false);
            ActivityNotificationFragment.this.f19393o.a(null);
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            if (ActivityNotificationFragment.this.f19393o != null) {
                ActivityNotificationFragment.this.f19393o.a(null);
            }
        }
    }

    class e implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f19402a;

        e(Activity activity) {
            this.f19402a = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            ActivityNotificationFragment.this.Sd(this.f19402a);
            dialogInterface.dismiss();
        }
    }

    static {
        String simpleName = ActivityNotificationFragment.class.getSimpleName();
        f19389w = simpleName + ".EXTRA_KEY_DEVICE_CONTEXT";
        f19390x = simpleName + ".TAG_PERMISSION_DIALOG";
    }

    private DeviceContext Od() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return null;
        }
        String str = f19389w;
        if (arguments.containsKey(str)) {
            return (DeviceContextImpl) arguments.getSerializable(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName()));
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    public static ActivityNotificationFragment Wd(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f19389w, (DeviceContextImpl) deviceContext);
        ActivityNotificationFragment activityNotificationFragment = new ActivityNotificationFragment();
        activityNotificationFragment.setArguments(bundle);
        return activityNotificationFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de(Activity activity, String str, String str2, String str3) {
        AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(activity);
        builderLc.setNegativeButton(p.button_dont_allow, new d());
        builderLc.setPositiveButton(p.button_go_to_settings_uppercase, new e(activity));
        AlertStyleDialogFragment.gd(str2, str3, builderLc).sd((FragmentActivity) activity, str);
        this.f19391i = true;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.onboarding.settingsetup.activitynotification.a i1() {
        return new ActivityNotificationPresenter(this.f19392k, td0.c.o(zd0.a.t(this.f21517a)), (aa.b) this.f21517a.o().getSettings(), getResources());
    }

    public void ce(com.tplink.hellotp.features.onboarding.settingsetup.a aVar) {
        this.f19393o = aVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_with_animation_template, viewGroup, false);
        this.f19392k = Od();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Boolean boolValueOf = Boolean.valueOf(NotificationManagerCompat.from(getActivity()).areNotificationsEnabled());
        if (this.f19391i) {
            if (boolValueOf.booleanValue()) {
                getPresenter().m5(true);
            }
            com.tplink.hellotp.features.onboarding.settingsetup.a aVar = this.f19393o;
            if (aVar != null) {
                aVar.a(null);
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19394p = new xk.a(view);
        this.f19394p.d(new b.C0802b().f0(getString(p.kc_obd_activity_notifications_title)).c0(getString(p.kc_obd_activity_notifications_detail)).F("lottie/settingsetup/activity_notification.json").V(getString(p.enable_notification_lowercase_text)).L(getString(p.kc_obd_activity_notifications_do_not_notified)).T(this.f19396r).J(this.f19397s).R(this.f19395q).S(h.ic_arrow_back).M(false).E());
    }
}
