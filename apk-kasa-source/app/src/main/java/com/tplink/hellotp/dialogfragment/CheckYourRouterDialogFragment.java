package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tplink.hellotp.features.setup.smartre.SmartREReconfigActivity;
import com.tplink.hellotp.fragment.MoveDeviceDialogFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import gm.g;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CheckYourRouterDialogFragment extends TPDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f10962a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Button f10963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    View f10964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    View f10965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    DeviceType f10966e;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10967a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f10967a = iArr;
            try {
                iArr[DeviceType.EXTENDER_SMART_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10967a[DeviceType.IP_CAMERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public class b extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f10968a;

        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CheckYourRouterDialogFragment.this.f10962a != null) {
                    CheckYourRouterDialogFragment.this.f10962a.w();
                } else {
                    r.a("CheckYourRouterDialogFragment", "mRescanListener is null");
                }
                b.this.dismiss();
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.CheckYourRouterDialogFragment$b$b, reason: collision with other inner class name */
        class ViewOnClickListenerC0195b implements View.OnClickListener {
            ViewOnClickListenerC0195b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DeviceType deviceType = CheckYourRouterDialogFragment.this.f10966e;
                if (deviceType == DeviceType.SMART_PLUG || deviceType == DeviceType.SMART_BULB || deviceType == DeviceType.SMART_PLUG_MINI) {
                    new MoveYourSmartPlugDialogFragment().show(CheckYourRouterDialogFragment.this.getActivity().getSupportFragmentManager(), "MoveYourSmartPlugDialogFragment");
                    b.this.dismiss();
                    return;
                }
                if (deviceType == DeviceType.SMART_SWITCH) {
                    new WeakSignalDialogFragment().show(CheckYourRouterDialogFragment.this.getActivity().getSupportFragmentManager(), "WeakSignalDialogFragment");
                    b.this.dismiss();
                } else if (deviceType == DeviceType.EXTENDER_SMART_PLUG || deviceType == DeviceType.IP_CAMERA) {
                    Bundle bundle = new Bundle();
                    CheckYourRouterDialogFragment checkYourRouterDialogFragment = CheckYourRouterDialogFragment.this;
                    bundle.putInt("ARG_RESOURCE_ID", checkYourRouterDialogFragment.Yc(checkYourRouterDialogFragment.f10966e));
                    MoveDeviceDialogFragment.jd(bundle).show(CheckYourRouterDialogFragment.this.getFragmentManager(), MoveDeviceDialogFragment.f21333g);
                    b.this.dismiss();
                }
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CheckYourRouterDialogFragment.this.f10962a != null) {
                    CheckYourRouterDialogFragment.this.f10962a.w();
                } else {
                    r.a("CheckYourRouterDialogFragment", "mRescanListener is null");
                }
                b.this.dismiss();
            }
        }

        public b(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f10968a = context;
        }

        private void a() {
            CheckYourRouterDialogFragment checkYourRouterDialogFragment = CheckYourRouterDialogFragment.this;
            DeviceType deviceType = checkYourRouterDialogFragment.f10966e;
            if (deviceType == DeviceType.SMART_SWITCH) {
                ((TextView) checkYourRouterDialogFragment.f10964c).setText(p.check_your_router_still_not_working);
            } else if (deviceType == DeviceType.SMART_BULB || deviceType == DeviceType.EXTENDER_SMART_PLUG) {
                ((TextView) checkYourRouterDialogFragment.f10964c).setText(p.check_your_router_more_help);
            }
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_check_router);
            CheckYourRouterDialogFragment.this.f10963b = (Button) findViewById(i.button_rescan);
            CheckYourRouterDialogFragment.this.f10964c = findViewById(i.more_help_text_view);
            CheckYourRouterDialogFragment.this.f10965d = findViewById(i.dialog_exit_image_view);
            a();
            CheckYourRouterDialogFragment.this.f10963b.setOnClickListener(new a());
            CheckYourRouterDialogFragment.this.f10964c.setOnClickListener(new ViewOnClickListenerC0195b());
            CheckYourRouterDialogFragment.this.f10965d.setOnClickListener(new c());
        }
    }

    public interface c {
        void w();
    }

    private void Uc() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("KEY_DEVICE_TYPE")) {
            return;
        }
        this.f10966e = DeviceType.valueOf(arguments.getString("KEY_DEVICE_TYPE"));
    }

    public static CheckYourRouterDialogFragment Vc(DeviceType deviceType, c cVar) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DEVICE_TYPE", deviceType.name());
        CheckYourRouterDialogFragment checkYourRouterDialogFragment = new CheckYourRouterDialogFragment();
        checkYourRouterDialogFragment.setArguments(bundle);
        checkYourRouterDialogFragment.Zc(cVar);
        return checkYourRouterDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Yc(DeviceType deviceType) {
        int i11 = a.f10967a[deviceType.ordinal()];
        if (i11 == 1) {
            return h.move_se_closer;
        }
        if (i11 != 2) {
            return 0;
        }
        return h.move_kc_closer;
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Wc, reason: merged with bridge method [inline-methods] */
    public b onCreateDialog(Bundle bundle) {
        b bVar = new b(getActivity());
        bVar.show();
        return bVar;
    }

    public void Zc(c cVar) {
        this.f10962a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof g) {
            this.f10966e = ((g) activity).getDeviceType();
        } else if (activity instanceof SmartREReconfigActivity) {
            this.f10966e = ((SmartREReconfigActivity) activity).getDeviceType();
        } else {
            Uc();
        }
    }
}
