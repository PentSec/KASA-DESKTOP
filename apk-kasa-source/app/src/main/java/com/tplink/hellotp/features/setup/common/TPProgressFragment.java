package com.tplink.hellotp.features.setup.common;

import android.app.Activity;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class TPProgressFragment extends TPFragment {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f20591p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f20592q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f20593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f20594s;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f20595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPProgressType f20596g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceType f20597i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Long f20598k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f20599o;

    public enum TPProgressType {
        PAIRING,
        RESET
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TPProgressFragment.this.f20595f == null || TPProgressFragment.this.f20596g == null) {
                return;
            }
            TPProgressFragment.this.f20595f.N9(TPProgressFragment.this.f20596g);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TPProgressFragment.this.f20595f == null || TPProgressFragment.this.f20596g == null) {
                return;
            }
            TPProgressFragment.this.f20595f.Lf(TPProgressFragment.this.f20596g);
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20602a;

        static {
            int[] iArr = new int[TPProgressType.values().length];
            f20602a = iArr;
            try {
                iArr[TPProgressType.PAIRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20602a[TPProgressType.RESET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private class d extends CountDownTimer {
        public d(long j11, long j12) {
            super(j11, j12);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (TPProgressFragment.this.isVisible()) {
                ((TextView) ((TPFragment) TPProgressFragment.this).f21518b.findViewById(i.countdown_text)).setText(String.valueOf(0));
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            if (TPProgressFragment.this.isVisible()) {
                ((TextView) ((TPFragment) TPProgressFragment.this).f21518b.findViewById(i.countdown_text)).setText(String.valueOf(j11 / 1000));
            }
        }
    }

    public interface e {
        void Lf(TPProgressType tPProgressType);

        void N9(TPProgressType tPProgressType);
    }

    static {
        String simpleName = TPProgressFragment.class.getSimpleName();
        f20591p = simpleName + "EXTRA_IOT_DEVICE_PROGRESS_TYPE";
        f20592q = simpleName + "EXTRA_DEVICE_TYPE";
        f20593r = simpleName + "EXTRA_COUNTDOWN_START";
        f20594s = simpleName + "EXTRA_MODEL_NUMBER";
    }

    private void Cd() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f20596g = (TPProgressType) arguments.getSerializable(f20591p);
            this.f20597i = (DeviceType) arguments.getSerializable(f20592q);
            String str = f20593r;
            if (arguments.containsKey(str)) {
                this.f20598k = Long.valueOf(arguments.getLong(str));
            }
            String str2 = f20594s;
            if (arguments.containsKey(str2)) {
                this.f20599o = arguments.getString(str2);
            }
        }
    }

    public static TPProgressFragment Dd(TPProgressType tPProgressType, DeviceType deviceType, long j11) {
        TPProgressFragment tPProgressFragment = new TPProgressFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(f20591p, tPProgressType);
        bundle.putSerializable(f20592q, deviceType);
        bundle.putLong(f20593r, j11);
        tPProgressFragment.setArguments(bundle);
        return tPProgressFragment;
    }

    public static TPProgressFragment Ed(TPProgressType tPProgressType, DeviceType deviceType, long j11, String str) {
        TPProgressFragment tPProgressFragmentDd = Dd(tPProgressType, deviceType, j11);
        Bundle arguments = tPProgressFragmentDd.getArguments();
        arguments.putString(f20594s, str);
        tPProgressFragmentDd.setArguments(arguments);
        return tPProgressFragmentDd;
    }

    private void Gd() {
        TextView textView = (TextView) this.f21518b.findViewById(i.connecting_title);
        View view = this.f21518b;
        int i11 = i.connecting_text;
        TextView textView2 = (TextView) view.findViewById(i11);
        textView.setText(p.contact_sensor_device_looking_title);
        textView2.setText(p.contact_sensor_device_looking_desc);
        DeviceType deviceType = this.f20597i;
        if (deviceType != null && deviceType == DeviceType.DOOR_LOCK) {
            ((TextView) this.f21518b.findViewById(i11)).setText(p.door_lock_looking_desc);
        }
        DeviceType deviceType2 = this.f20597i;
        if (deviceType2 != null && ((deviceType2 == DeviceType.MOTION_SENSOR || deviceType2 == DeviceType.CONTACT_SENSOR) && dm.e.a(deviceType2, this.f20599o))) {
            textView2.setText(p.tp_contact_sensor_device_looking_desc);
        }
        DeviceType deviceType3 = this.f20597i;
        if (deviceType3 == null || deviceType3 != DeviceType.IOT_ROUTER_SMART_BULB) {
            return;
        }
        ((TextView) this.f21518b.findViewById(i11)).setText(p.smart_bulb_zigbee_looking_for_devices_detail);
    }

    private void Ld() {
        TPProgressType tPProgressType = this.f20596g;
        if (tPProgressType != null) {
            int i11 = c.f20602a[tPProgressType.ordinal()];
            if (i11 == 1) {
                Gd();
            } else if (i11 == 2) {
                ((TextView) this.f21518b.findViewById(i.connecting_title)).setText(p.contact_sensor_reset_device_search_title);
                ((TextView) this.f21518b.findViewById(i.connecting_text)).setText(p.contact_sensor_reset_device_search_desc);
                this.f21518b.findViewById(i.troubleshooting_text).setVisibility(4);
            }
        }
        if (this.f20598k != null) {
            new d(this.f20598k.longValue(), 1000L).start();
        }
        this.f21518b.findViewById(i.cancel_button).setOnClickListener(new a());
        this.f21518b.findViewById(i.troubleshooting_text).setOnClickListener(new b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof e)) {
            throw new IllegalArgumentException("fragment must implement ProgressInterface");
        }
        this.f20595f = (e) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_iot_device_progress, viewGroup, false);
        Cd();
        Ld();
        return this.f21518b;
    }
}
