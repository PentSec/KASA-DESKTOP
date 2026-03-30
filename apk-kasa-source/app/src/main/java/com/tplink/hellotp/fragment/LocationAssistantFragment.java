package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import cn.q;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.model.LocationAssistantManager;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.TaskEnum;
import com.tplink.hellotp.shared.ValueEnum;
import com.tplink.hellotp.util.r;
import u7.f;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LocationAssistantFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LocationAssistantManager f21314f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private StatusType f21315g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f21316i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    View f21317k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f21318o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f21319p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ImageView f21320q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    Button f21321r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Handler f21322s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    v7.a f21323v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ActionDialogFragment f21324w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f21325x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f21326y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Runnable f21327z = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LocationAssistantFragment.this.f21321r.setEnabled(false);
            LocationAssistantFragment locationAssistantFragment = LocationAssistantFragment.this;
            locationAssistantFragment.Od(locationAssistantFragment.getString(p.text_checking_location));
            LocationAssistantFragment.this.Ad();
            LocationAssistantFragment.this.f21517a.l().getLocationManager().u();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r.e("LocationAssistantFragment", "Find RE time out");
            LocationAssistantFragment.this.Ld();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LocationAssistantFragment.this.f21517a.l().getLocationManager().u();
            LocationAssistantFragment.this.f21324w.dismiss();
            LocationAssistantFragment locationAssistantFragment = LocationAssistantFragment.this;
            locationAssistantFragment.f21324w = null;
            locationAssistantFragment.Od(locationAssistantFragment.getString(p.text_checking_location));
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21332b;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f21332b = iArr;
            try {
                iArr[SubTaskEnum.TASK_DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21332b[SubTaskEnum.GET_UPLINK_RSSI_ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ValueEnum.values().length];
            f21331a = iArr2;
            try {
                iArr2[ValueEnum.SIGNAL_DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21331a[ValueEnum.SIGNAL_PHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ad() {
        this.f21316i.findViewById(i.signal_indicator_too_far).setVisibility(4);
        this.f21316i.findViewById(i.signal_indicator_just_right).setVisibility(4);
        this.f21316i.findViewById(i.signal_indicator_too_close).setVisibility(4);
    }

    private void Cd() {
        this.f21318o.setText(p.re_location_assistant_signal_is_good);
        this.f21318o.setTextColor(getResources().getColor(f.theme_lt_blue));
        this.f21319p.setText(p.re_location_assistant_des_good);
        this.f21320q.setImageResource(h.icon_blue_circle_with_check);
        this.f21316i.findViewById(i.signal_indicator_just_right).setVisibility(0);
        this.f21316i.findViewById(i.signal_indicator_too_close).setVisibility(4);
        this.f21316i.findViewById(i.signal_indicator_too_far).setVisibility(4);
    }

    private void Dd() {
        this.f21318o.setText(p.re_location_assistant_signal_too_strong);
        this.f21318o.setTextColor(getResources().getColor(f.scarlet));
        this.f21319p.setText(p.re_location_assistant_signal_too_strong_message);
        this.f21320q.setImageResource(h.icon_alert_red);
        this.f21316i.findViewById(i.signal_indicator_too_close).setVisibility(0);
        this.f21316i.findViewById(i.signal_indicator_too_far).setVisibility(4);
        this.f21316i.findViewById(i.signal_indicator_just_right).setVisibility(4);
    }

    private void Ed() {
        this.f21318o.setText(p.re_location_assistant_signal_too_weak);
        this.f21318o.setTextColor(getResources().getColor(f.scarlet));
        this.f21319p.setText(p.re_location_assistant_signal_too_weak_message);
        this.f21320q.setImageResource(h.icon_alert_red);
        this.f21316i.findViewById(i.signal_indicator_too_far).setVisibility(0);
        this.f21316i.findViewById(i.signal_indicator_just_right).setVisibility(4);
        this.f21316i.findViewById(i.signal_indicator_too_close).setVisibility(4);
    }

    private void Gd() {
        if (((TPActivity) getActivity()).getSupportActionBar() != null) {
            ((TPActivity) getActivity()).getSupportActionBar().show();
            ((TPActivity) getActivity()).getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            ((TPActivity) getActivity()).getSupportActionBar().setHomeAsUpIndicator(h.icon_back);
            ((TPActivity) getActivity()).getSupportActionBar().setTitle(p.re_location_assistant_title);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ld() {
        Rc("LocationAssistantFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        if (this.f21519c) {
            this.f21317k.setVisibility(0);
            this.f21320q.setImageResource(h.icon_alert_red);
            this.f21318o.setText(p.loc_assist_re_not_found_title);
            this.f21318o.setTextColor(getActivity().getResources().getColor(f.scarlet));
            this.f21319p.setText(p.loc_assist_re_not_found_desc);
            Sd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Od(String str) {
        qd(str, "LocationAssistantFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        this.f21316i.findViewById(i.status_layout).setVisibility(8);
        this.f21320q.setImageResource(h.icon_alert_red);
    }

    private void Sd() {
        ActionDialogFragment actionDialogFragment = (ActionDialogFragment) getChildFragmentManager().findFragmentByTag("LocationAssistantFragment.TAG_NOT_FOUND_FRAGMENT");
        this.f21324w = actionDialogFragment;
        if (actionDialogFragment == null && this.f21519c) {
            this.f21324w = new ActionDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.loc_assist_re_not_found_title));
            bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.loc_assist_re_not_found_desc));
            this.f21324w.setArguments(bundle);
            this.f21324w.setCancelable(true);
            this.f21324w.Lc(new c());
            this.f21324w.show(getChildFragmentManager(), "LocationAssistantFragment.TAG_NOT_FOUND_FRAGMENT");
        }
    }

    private void Wd() {
        if (this.f21322s == null) {
            Handler handler = new Handler();
            this.f21322s = handler;
            handler.postDelayed(this.f21327z, 120000L);
        }
    }

    private void ce() {
        Handler handler = this.f21322s;
        if (handler != null) {
            handler.removeCallbacks(this.f21327z);
            this.f21322s = null;
        }
    }

    private void de() {
        int iIntValue = this.f21314f.getSignalStrength().intValue();
        this.f21317k.setVisibility(0);
        Rc("LocationAssistantFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        Ad();
        if (iIntValue > 100) {
            Dd();
        } else if (iIntValue < 60) {
            Ed();
        } else {
            Cd();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof v7.a) {
            this.f21323v = (v7.a) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_location_assistant_new, viewGroup, false);
        this.f21316i = viewInflate;
        this.f21317k = viewInflate.findViewById(i.status_layout);
        this.f21318o = (TextView) this.f21316i.findViewById(i.location_assistant_title);
        this.f21319p = (TextView) this.f21316i.findViewById(i.location_assistant_des);
        this.f21320q = (ImageView) this.f21316i.findViewById(i.location_assistant_icon);
        Button button = (Button) this.f21316i.findViewById(i.check_signal_button);
        this.f21321r = button;
        button.setOnClickListener(new a());
        return this.f21316i;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f21316i = null;
    }

    public void onEventMainThread(q qVar) {
        int i11 = d.f21331a[qVar.f2167a.ordinal()];
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ve0.c.b().n(this);
        this.f21314f = this.f21517a.l().getLocationManager();
        Gd();
        v7.a aVar = this.f21323v;
        if (aVar != null && aVar.E5()) {
            de();
            return;
        }
        Od(getString(p.text_checking_location));
        this.f21321r.setEnabled(false);
        this.f21314f.v();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f21314f.w();
        ve0.c.b().s(this);
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("LocationAssistantFragment", "on event: " + pVar.f2164b);
        SubTaskEnum subTaskEnum = pVar.f2164b;
        StatusType statusType = pVar.f2165c;
        if (subTaskEnum != SubTaskEnum.TASK_DONE && statusType == StatusType.FAILED_UNREACHABLE) {
            r.e("LocationAssistantFragment", "Add discover task");
            org.json.b currentDevice = this.f21517a.l().getCurrentDevice();
            String strOptString = currentDevice.optString("KEY_DEVICE_BSSID_2G", "");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = currentDevice.optString("KEY_DEVICE_BSSID_5G", "");
            }
            this.f21517a.q().h(TaskEnum.CONNECT_TO_RANGE_EXTENDER, SubTaskEnum.DISCOVER_NEARBY_RE_HOST, strOptString);
            Wd();
        }
        int i11 = d.f21332b[subTaskEnum.ordinal()];
        if (i11 == 1) {
            ce();
            if (this.f21315g == StatusType.FAILED_UNREACHABLE) {
                Ld();
            } else if (!this.f21325x) {
                de();
            } else {
                this.f21325x = false;
            }
            this.f21321r.setEnabled(true);
            return;
        }
        if (i11 != 2) {
            return;
        }
        if (statusType == StatusType.SUCCESS) {
            ce();
            if (this.f21315g == StatusType.FAILED_UNREACHABLE) {
                Od(getString(p.text_checking_location));
                this.f21325x = true;
                this.f21517a.l().getLocationManager().u();
            }
        }
        this.f21315g = statusType;
    }
}
