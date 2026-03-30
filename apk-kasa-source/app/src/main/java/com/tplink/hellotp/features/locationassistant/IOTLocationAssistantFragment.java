package com.tplink.hellotp.features.locationassistant;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.locationassistant.model.LocationAssistantEnum;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import u7.f;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class IOTLocationAssistantFragment extends AbstractMvpFragment<ai.b, ai.a> implements ai.b {
    private static final String A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f18328y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f18329z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    TextView f18330i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    TextView f18331k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ImageView f18332o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Button f18333p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    View f18334q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    View f18335r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    View f18336s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    AlertStyleDialogFragment f18337v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f18338w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private DeviceContext f18339x;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IOTLocationAssistantFragment.this.f18339x != null) {
                IOTLocationAssistantFragment.this.Sd();
                IOTLocationAssistantFragment.this.getPresenter().z2();
            }
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            ((TPActivity) IOTLocationAssistantFragment.this.getActivity()).hh();
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            IOTLocationAssistantFragment.this.Sd();
            IOTLocationAssistantFragment.this.getPresenter().z2();
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18343a;

        static {
            int[] iArr = new int[LocationAssistantEnum.values().length];
            f18343a = iArr;
            try {
                iArr[LocationAssistantEnum.TOO_CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18343a[LocationAssistantEnum.TOO_FAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18343a[LocationAssistantEnum.GOOD_LOCATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18343a[LocationAssistantEnum.NOT_CONNECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        String simpleName = IOTLocationAssistantFragment.class.getSimpleName();
        f18328y = simpleName + ".KEY_EXTRA_DEVICE_ID";
        f18329z = simpleName + ".KEY_EXTRA_DEVICE_ID";
        A = simpleName + " .CANNOT_CONNECT_DIALOG";
    }

    private DeviceContext Gd() {
        if (TextUtils.isEmpty(this.f18338w)) {
            return null;
        }
        DeviceContext deviceContextZ = this.f21517a.c().z(this.f18338w);
        this.f18339x = deviceContextZ;
        return deviceContextZ;
    }

    private void Ld() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = f18328y;
            if (arguments.containsKey(str)) {
                this.f18338w = arguments.getString(str);
            }
        }
    }

    public static IOTLocationAssistantFragment Od(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f18328y, str);
        IOTLocationAssistantFragment iOTLocationAssistantFragment = new IOTLocationAssistantFragment();
        iOTLocationAssistantFragment.setArguments(bundle);
        return iOTLocationAssistantFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd() {
        qd(getString(p.toast_waiting), f18329z);
        this.f18334q.setVisibility(4);
        this.f18335r.setVisibility(4);
        this.f18336s.setVisibility(4);
        this.f18330i.setText("");
        this.f18331k.setText("");
        this.f18332o.setVisibility(4);
    }

    private boolean Wd() {
        AlertStyleDialogFragment alertStyleDialogFragment = this.f18337v;
        return alertStyleDialogFragment != null && (alertStyleDialogFragment.isAdded() || this.f18337v.isVisible());
    }

    private void ce() {
        this.f18330i = (TextView) this.f21518b.findViewById(i.location_assistant_title);
        this.f18331k = (TextView) this.f21518b.findViewById(i.location_assistant_des);
        this.f18332o = (ImageView) this.f21518b.findViewById(i.location_assistant_icon);
        this.f18333p = (Button) this.f21518b.findViewById(i.check_signal_button);
        this.f18336s = this.f21518b.findViewById(i.signal_indicator_just_right);
        this.f18335r = this.f21518b.findViewById(i.signal_indicator_too_far);
        this.f18334q = this.f21518b.findViewById(i.signal_indicator_too_close);
        this.f18333p.setOnClickListener(new a());
        Sd();
        de();
    }

    private void de() {
        if (((TPActivity) getActivity()).getSupportActionBar() != null) {
            ActionBar supportActionBar = ((TPActivity) getActivity()).getSupportActionBar();
            supportActionBar.show();
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            supportActionBar.setHomeAsUpIndicator(h.icon_back);
            supportActionBar.setTitle(p.re_location_assistant_title);
        }
    }

    private void fe() {
        Rc(f18329z);
        this.f18334q.setVisibility(4);
        this.f18335r.setVisibility(4);
        this.f18336s.setVisibility(0);
        this.f18330i.setText(p.re_location_assistant_signal_is_good);
        this.f18330i.setTextColor(getResources().getColor(f.theme_lt_blue));
        this.f18331k.setText(p.re_location_assistant_signal_is_good_message);
        this.f18332o.setImageResource(h.icon_blue_circle_with_check);
        this.f18332o.setVisibility(0);
    }

    private void je() {
        Rc(f18329z);
        this.f18334q.setVisibility(4);
        this.f18335r.setVisibility(0);
        this.f18336s.setVisibility(4);
        this.f18330i.setText(p.re_location_assistant_signal_too_weak);
        this.f18330i.setTextColor(getResources().getColor(f.scarlet));
        this.f18331k.setText(p.re_location_assistant_signal_too_weak_message);
        this.f18332o.setImageResource(h.icon_alert_red);
        this.f18332o.setVisibility(0);
    }

    private void le() {
        Rc(f18329z);
        this.f18334q.setVisibility(0);
        this.f18335r.setVisibility(4);
        this.f18336s.setVisibility(4);
        this.f18330i.setText(p.re_location_assistant_signal_too_strong);
        this.f18330i.setTextColor(getResources().getColor(f.scarlet));
        this.f18331k.setText(p.re_location_assistant_signal_too_strong_message);
        this.f18332o.setImageResource(h.icon_alert_red);
        this.f18332o.setVisibility(0);
    }

    private void me() {
        if (this.f21519c && getActivity() != null) {
            if (this.f18337v == null) {
                AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(getActivity());
                String string = getResources().getString(p.loc_assist_re_not_found_title);
                String string2 = getResources().getString(p.loc_assist_re_not_found_desc);
                builderLc.setNegativeButton(p.button_cancel_uppercase, new b());
                builderLc.setPositiveButton(p.button_retry_uppercase, new c());
                this.f18337v = AlertStyleDialogFragment.gd(string, string2, builderLc);
            }
            if (Wd()) {
                return;
            }
            this.f18337v.sd(getActivity(), A);
        }
    }

    @Override // ai.b
    public void A3() {
        Rc(f18329z);
        if (this.f21519c) {
            me();
        }
    }

    @Override // ai.b
    public void E8(LocationAssistantEnum locationAssistantEnum) {
        if (this.f21519c) {
            int i11 = d.f18343a[locationAssistantEnum.ordinal()];
            if (i11 == 1) {
                le();
                return;
            }
            if (i11 == 2) {
                je();
            } else if (i11 == 3) {
                fe();
            } else {
                if (i11 != 4) {
                    return;
                }
                je();
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public ai.a i1() {
        return new ai.c(this.f18339x, zd0.a.t(this.f21517a));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_location_assistant_new, viewGroup, false);
        ce();
        Ld();
        this.f18339x = Gd();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f18339x == null || Wd()) {
            return;
        }
        qd(getString(p.toast_waiting), f18329z);
        getPresenter().z2();
    }
}
