package com.tplink.hellotp.features.countdown;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.TimerTimePicker;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.Timer;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceCountDownFragment extends AbstractMvpFragment<ra.b, ra.a> implements ra.b {
    Timer A;
    private f H;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TimerTimePicker f12462i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewSwitcher f12463k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f12464o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f12465p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f12466q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f12467r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Button f12468s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Toolbar f12469v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f12470w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f12473z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f12471x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f12472y = false;
    private Handler B = new Handler();
    private View.OnClickListener I = new c();
    private View.OnClickListener L = new d();
    private Runnable M = new e();

    class a extends AccessibilityDelegateCompat {
        a() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName(DeviceCountDownFragment.this.getString(p.button));
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceCountDownFragment.this.getActivity().onBackPressed();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceCountDownFragment deviceCountDownFragment = DeviceCountDownFragment.this;
            if (deviceCountDownFragment.A == null) {
                return;
            }
            if (deviceCountDownFragment.ff()) {
                DeviceCountDownFragment.this.tf();
            } else {
                DeviceCountDownFragment.this.wf();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceCountDownFragment deviceCountDownFragment = DeviceCountDownFragment.this;
            if (deviceCountDownFragment.A == null) {
                r.b("DeviceCountDownFragment", "TODO: Count down data not retrievable. Need to handle this");
            } else {
                deviceCountDownFragment.If();
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DeviceCountDownFragment.this.getPresenter().U3();
            DeviceCountDownFragment.this.B.postDelayed(DeviceCountDownFragment.this.M, 6000L);
        }
    }

    private class f extends CountDownTimer {
        public f(long j11, long j12) {
            super(j11 * 1000, j12);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (!((TPFragment) DeviceCountDownFragment.this).f21519c || DeviceCountDownFragment.this.getPresenter() == null) {
                return;
            }
            DeviceCountDownFragment.this.f12463k.setDisplayedChild(0);
            DeviceCountDownFragment.this.f12468s.setText(DeviceCountDownFragment.this.getString(p.button_start));
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            DeviceCountDownFragment deviceCountDownFragment;
            int i11;
            DeviceCountDownFragment deviceCountDownFragment2;
            int i12;
            DeviceCountDownFragment deviceCountDownFragment3;
            int i13;
            r.e("DeviceCountDownFragment", "count down " + j11 + " left");
            if (((TPFragment) DeviceCountDownFragment.this).f21519c) {
                int i14 = ((int) j11) / 1000;
                ((TextView) ((TPFragment) DeviceCountDownFragment.this).f21518b.findViewById(i.countdown_on_sec)).setText(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(DeviceCountDownFragment.this.Ve(i14))));
                ((TextView) ((TPFragment) DeviceCountDownFragment.this).f21518b.findViewById(i.countdown_on_min)).setText(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(DeviceCountDownFragment.this.Le(i14))));
                ((TextView) ((TPFragment) DeviceCountDownFragment.this).f21518b.findViewById(i.countdown_on_hour)).setText(String.valueOf(DeviceCountDownFragment.this.Fe(i14)));
                String strValueOf = String.valueOf(DeviceCountDownFragment.this.Fe(i14));
                String str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(DeviceCountDownFragment.this.Le(i14)));
                String str2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(DeviceCountDownFragment.this.Ve(i14)));
                View view = DeviceCountDownFragment.this.f12470w;
                Object[] objArr = new Object[6];
                objArr[0] = strValueOf;
                if (TextUtils.equals(strValueOf, "1")) {
                    deviceCountDownFragment = DeviceCountDownFragment.this;
                    i11 = p.talkback_time_hour;
                } else {
                    deviceCountDownFragment = DeviceCountDownFragment.this;
                    i11 = p.talkback_hours;
                }
                objArr[1] = deviceCountDownFragment.getString(i11);
                objArr[2] = str;
                if (TextUtils.equals(str, "01")) {
                    deviceCountDownFragment2 = DeviceCountDownFragment.this;
                    i12 = p.text_minute;
                } else {
                    deviceCountDownFragment2 = DeviceCountDownFragment.this;
                    i12 = p.text_minutes;
                }
                objArr[3] = deviceCountDownFragment2.getString(i12);
                objArr[4] = str2;
                if (TextUtils.equals(str2, "01")) {
                    deviceCountDownFragment3 = DeviceCountDownFragment.this;
                    i13 = p.talkback_time_second;
                } else {
                    deviceCountDownFragment3 = DeviceCountDownFragment.this;
                    i13 = p.text_seconds;
                }
                objArr[5] = deviceCountDownFragment3.getString(i13);
                view.setContentDescription(String.format("%s %s, %s %s and %s %s", objArr));
            }
        }
    }

    private void Bf() {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(this.f21517a.c().z(this.f12473z));
        ((TextView) this.f21518b.findViewById(i.turn_my_sp_text)).setText(getResources().getString(p.event_turn_my, deviceTypeFrom.getDisplayString(getActivity())));
        ((TextView) this.f21518b.findViewById(i.timer_on_text)).setText(getResources().getString(p.timer_your_device_will_turn, deviceTypeFrom.getDisplayString(getActivity())));
    }

    private void De() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("DeviceCountDownFragment.KEY_EXTRA_DEVICE_ID")) {
            return;
        }
        this.f12473z = arguments.getString("DeviceCountDownFragment.KEY_EXTRA_DEVICE_ID");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Fe(int i11) {
        return (i11 / 60) / 60;
    }

    private void Ff() {
        f fVar = this.H;
        if (fVar != null) {
            fVar.cancel();
        }
        this.H = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void If() {
        if (ve()) {
            qd(getString(p.toast_waiting), "DeviceCountDownFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
            getPresenter().m2(this.A);
        }
    }

    public static DeviceCountDownFragment Ke(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("DeviceCountDownFragment.KEY_EXTRA_DEVICE_ID", str);
        DeviceCountDownFragment deviceCountDownFragment = new DeviceCountDownFragment();
        deviceCountDownFragment.setArguments(bundle);
        return deviceCountDownFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Le(int i11) {
        int i12 = i11 / 60;
        int i13 = i12 / 60;
        return i12 % 60;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Ve(int i11) {
        int i12 = i11 / 60;
        return (i11 - ((i12 / 60) * 3600)) - ((i12 % 60) * 60);
    }

    private void Ye() {
        this.f12469v.setNavigationOnClickListener(new b());
        this.f12469v.setNavigationIcon(h.icon_back);
        this.f12469v.setNavigationContentDescription(p.talkback_back_previous_page);
        this.f12469v.setTitle(p.timer_title);
    }

    private void Ze() {
        r.a("DeviceCountDownFragment", "init count down values");
        Timer timer = this.A;
        if (timer == null) {
            r.a("DeviceCountDownFragment", "mControlRule is null");
            return;
        }
        jf(Utils.O(timer.getEnable(), false));
        Action action = this.A.getAction();
        Action action2 = Action.ON;
        if (action == action2) {
            qf();
        } else {
            nf();
        }
        if (this.f12472y) {
            return;
        }
        if (this.A.getAction() == action2) {
            wf();
        } else {
            tf();
        }
        if (Utils.J(this.A.getDelay(), 1800) == 0) {
            this.f12462i.setDelay(1800);
        } else {
            this.f12462i.setDelay(this.A.getDelay().intValue());
        }
        this.f12472y = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ff() {
        TextView textView;
        if (this.f21519c && (textView = this.f12465p) != null) {
            return textView.isActivated();
        }
        return false;
    }

    private void initView() {
        this.f12470w = this.f21518b.findViewById(i.ll_timer);
        this.f12468s = (Button) this.f21518b.findViewById(i.countdown_button);
        this.f12465p = (TextView) this.f21518b.findViewById(i.on_off_text_view);
        ImageView imageView = (ImageView) this.f21518b.findViewById(i.on_off_image_view);
        this.f12464o = imageView;
        imageView.setOnClickListener(this.I);
        ImageView imageView2 = (ImageView) this.f21518b.findViewById(i.countdown_on_image_view);
        this.f12466q = imageView2;
        if (imageView2 != null) {
            ViewCompat.setAccessibilityDelegate(imageView2, new a());
        }
        this.f12467r = (TextView) this.f21518b.findViewById(i.countdown_on_text_view);
        this.f12468s.setOnClickListener(this.L);
        Bf();
        Ze();
        Ye();
    }

    private void jf(boolean z11) {
        if (this.A == null) {
            return;
        }
        if (!z11) {
            this.f12471x = false;
            this.f12463k.setDisplayedChild(0);
            this.f12468s.setText(getString(p.button_start));
            f fVar = this.H;
            if (fVar != null) {
                fVar.cancel();
                this.H = null;
                return;
            }
            return;
        }
        this.f12471x = true;
        this.f12472y = false;
        this.f12463k.setDisplayedChild(1);
        this.f12468s.setText(getString(p.button_stop));
        if (this.A.getAction() == Action.ON) {
            qf();
        } else {
            nf();
        }
        if (this.H == null) {
            f fVar2 = new f(Utils.J(this.A.getRemain(), 0), 1000L);
            this.H = fVar2;
            fVar2.start();
        }
    }

    private void nf() {
        this.f12466q.setImageResource(h.schedule_off_big);
        this.f12466q.setContentDescription(getString(p.device_off));
        this.f12467r.setText(p.device_off_uppercase);
        this.f12467r.setTextColor(getResources().getColor(u7.f.apple_green_90));
    }

    private void qf() {
        this.f12466q.setImageResource(h.schedule_on_big);
        this.f12466q.setContentDescription(getString(p.device_on));
        this.f12467r.setText(p.device_on_uppercase);
        this.f12467r.setTextColor(getResources().getColor(u7.f.white));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tf() {
        this.f12464o.setImageResource(h.schedule_off_big);
        this.f12464o.setContentDescription(getString(p.device_off));
        this.f12465p.setText(p.device_off_uppercase);
        this.f12465p.setTextColor(getResources().getColor(u7.f.apple_green_90));
        this.f12465p.setActivated(false);
    }

    private boolean ve() {
        if (this.A == null) {
            this.A = new Timer();
        }
        if (this.f12462i.getDelay() == 0) {
            if (this.f21519c) {
                Toast.makeText(getActivity(), getString(p.timer_cannot_be_zero), 0).show();
            }
            return false;
        }
        this.A.setEnable(Boolean.valueOf(!this.f12471x));
        this.A.setDelay(Integer.valueOf(this.f12462i.getDelay()));
        this.A.setRemain(Integer.valueOf(this.f12462i.getDelay()));
        this.A.setAction(ff() ? Action.ON : Action.OFF);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wf() {
        this.f12464o.setImageResource(h.schedule_on_big);
        this.f12464o.setContentDescription(getString(p.device_on));
        this.f12465p.setText(p.device_on_uppercase);
        this.f12465p.setTextColor(getResources().getColor(u7.f.white));
        this.f12465p.setActivated(true);
    }

    @Override // ra.b
    public void I3(Timer timer) {
        Rc("DeviceCountDownFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        if (this.f21519c) {
            this.A = timer;
            Ze();
        }
    }

    @Override // ra.b
    public void b(String str) {
        if (this.f21519c) {
            Toast.makeText(getActivity(), str, 0).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_timer_fragment, viewGroup, false);
        this.f21518b = viewInflate;
        this.f12462i = (TimerTimePicker) viewInflate.findViewById(i.timer_time_picker);
        this.f12463k = (ViewSwitcher) this.f21518b.findViewById(i.timer_view_switcher);
        this.f12469v = (Toolbar) this.f21518b.findViewById(i.toolbar);
        De();
        initView();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Rc("DeviceCountDownFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    @Override // ra.b
    public void onFinish() {
        if (this.f21519c) {
            Rc("DeviceCountDownFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.B.post(this.M);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        rd(getString(p.toast_waiting), "DeviceCountDownFragment.TAG_PROGRESS_DIALOG_FRAGMENT", false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.B.removeCallbacks(this.M);
        Ff();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: xe, reason: merged with bridge method [inline-methods] */
    public ra.a td() {
        return new ra.c(zd0.a.t(this.f21517a), this.f12473z, this.f21517a.c());
    }
}
