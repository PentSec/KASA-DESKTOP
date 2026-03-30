package com.tplink.hellotp.features.device.notification.base;

import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.appsettings.SetTimeZoneActivity;
import com.tplink.hellotp.ui.SilentSwitch;
import com.tplink.hellotp.ui.datetime.picker.day.DayPickerView;
import com.tplink.hellotp.ui.datetime.picker.time.AppStyleTimePickerDialogFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.notifications.model.NotificationSetting;
import ge.a;
import ge.b;
import gh.b;
import java.util.List;
import org.joda.time.LocalTime;
import org.joda.time.format.DateTimeFormatterBuilder;
import u7.h;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDeviceNotificationSettingFragment<V extends ge.b, P extends ge.a<V>> extends AbstractMvpFragment<V, P> implements ge.b, ce.b, pn.d, i {
    private static final String W;
    private static final String X;
    private static final String Y;
    private static final String Z;
    private TextView A;
    protected DeviceContext B;

    @Nullable
    protected NotificationSetting H;
    private LocalTime I;
    private LocalTime L;
    private boolean M = true;
    private boolean P = false;
    private i Q = new d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f15356i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f15357k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f15358o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SilentSwitch f15359p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected gh.a f15360q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private gh.a f15361r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private gh.a f15362s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private gh.a f15363v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.tplink.hellotp.ui.c f15364w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private gh.a f15365x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private gh.a f15366y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private DayPickerView f15367z;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            AbstractDeviceNotificationSettingFragment.this.Pf(z11);
        }
    }

    class b implements View.OnClickListener {

        class a implements TimePickerDialog.OnTimeSetListener {
            a() {
            }

            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public void onTimeSet(TimePicker timePicker, int i11, int i12) {
                AbstractDeviceNotificationSettingFragment.this.I = new LocalTime(i11, i12);
                AbstractDeviceNotificationSettingFragment abstractDeviceNotificationSettingFragment = AbstractDeviceNotificationSettingFragment.this;
                AbstractDeviceNotificationSettingFragment.this.f15365x.x(abstractDeviceNotificationSettingFragment.De(abstractDeviceNotificationSettingFragment.I));
                AbstractDeviceNotificationSettingFragment abstractDeviceNotificationSettingFragment2 = AbstractDeviceNotificationSettingFragment.this;
                abstractDeviceNotificationSettingFragment2.me(abstractDeviceNotificationSettingFragment2.I, AbstractDeviceNotificationSettingFragment.this.L);
            }
        }

        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractDeviceNotificationSettingFragment abstractDeviceNotificationSettingFragment = AbstractDeviceNotificationSettingFragment.this;
            abstractDeviceNotificationSettingFragment.Sf(abstractDeviceNotificationSettingFragment.I, AbstractDeviceNotificationSettingFragment.X, new a());
        }
    }

    class c implements View.OnClickListener {

        class a implements TimePickerDialog.OnTimeSetListener {
            a() {
            }

            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public void onTimeSet(TimePicker timePicker, int i11, int i12) {
                AbstractDeviceNotificationSettingFragment.this.L = new LocalTime(i11, i12);
                AbstractDeviceNotificationSettingFragment abstractDeviceNotificationSettingFragment = AbstractDeviceNotificationSettingFragment.this;
                AbstractDeviceNotificationSettingFragment.this.f15366y.x(abstractDeviceNotificationSettingFragment.De(abstractDeviceNotificationSettingFragment.L));
                AbstractDeviceNotificationSettingFragment abstractDeviceNotificationSettingFragment2 = AbstractDeviceNotificationSettingFragment.this;
                abstractDeviceNotificationSettingFragment2.me(abstractDeviceNotificationSettingFragment2.I, AbstractDeviceNotificationSettingFragment.this.L);
            }
        }

        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractDeviceNotificationSettingFragment abstractDeviceNotificationSettingFragment = AbstractDeviceNotificationSettingFragment.this;
            abstractDeviceNotificationSettingFragment.Sf(abstractDeviceNotificationSettingFragment.L, AbstractDeviceNotificationSettingFragment.Y, new a());
        }
    }

    class d implements i {
        d() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            if (AbstractDeviceNotificationSettingFragment.this.f15367z.getSelectedDays().isEmpty()) {
                AbstractDeviceNotificationSettingFragment.this.f15367z.setDaySelected(checkable, true, true);
            }
        }
    }

    class e extends Snackbar.Callback {
        e() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.material.snackbar.Snackbar.Callback, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        public void onDismissed(Snackbar snackbar, int i11) {
            AbstractDeviceNotificationSettingFragment.this.re();
        }
    }

    class f implements DialogInterface.OnClickListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            SetTimeZoneActivity.oh(AbstractDeviceNotificationSettingFragment.this.getContext());
        }
    }

    class g implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f15376a;

        g(boolean z11) {
            this.f15376a = z11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (this.f15376a) {
                AbstractDeviceNotificationSettingFragment.this.re();
            }
        }
    }

    static {
        String simpleName = AbstractDeviceNotificationSettingFragment.class.getSimpleName();
        W = simpleName + "_LOADING_DIALOG";
        X = simpleName + "_START_TIME_DIALOG";
        Y = simpleName + "_END_TIME_DIALOG";
        Z = simpleName + "_TIMEZONE_NOT_SET_DIALOG";
    }

    private void Bf(@Nullable NotificationSetting notificationSetting) {
        this.f15364w.h(getView(), be.b.q(notificationSetting) ? u7.i.view_send_custom_time : u7.i.view_send_always);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String De(LocalTime localTime) {
        return localTime.toString(new DateTimeFormatterBuilder().F(DateFormat.is24HourFormat(getContext()) ? "H:mm" : "h:mm a").f0());
    }

    private boolean Ff() {
        if (getArguments() == null) {
            return false;
        }
        return getArguments().getBoolean("EXTRA_SHOW_DEVICE_NAME", false);
    }

    private void If(boolean z11) {
        this.f15357k.setVisibility(z11 ? 0 : 8);
    }

    private void Ke() {
        g(true);
        getPresenter().I0(this.B);
    }

    private boolean Le(LocalTime localTime, LocalTime localTime2) {
        return localTime.isAfter(localTime2);
    }

    private void Lf() {
        if (getView() == null) {
            return;
        }
        Snackbar.make(getView(), getString(p.error_event_incorrect_start_end_time_6_4_sdp61), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Pf(boolean z11) {
        this.f15356i.setVisibility((z11 || Fe()) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sf(LocalTime localTime, String str, TimePickerDialog.OnTimeSetListener onTimeSetListener) {
        AppStyleTimePickerDialogFragment appStyleTimePickerDialogFragment = (AppStyleTimePickerDialogFragment) AppStyleTimePickerDialogFragment.Jc((AppCompatActivity) getActivity(), str, AppStyleTimePickerDialogFragment.Lc(localTime.getHourOfDay(), localTime.getMinuteOfHour()));
        if (appStyleTimePickerDialogFragment != null) {
            appStyleTimePickerDialogFragment.gd(onTimeSetListener);
        }
    }

    private boolean Ve() {
        return this.f15359p.isEnabled();
    }

    private void Vf(boolean z11) {
        AlertStyleDialogFragment.gd(getString(p.operation_failed), getString(p.timezone_not_set_message), AlertStyleDialogFragment.Lc(getActivity()).setNegativeButton(p.rate_positive_dialog_negative_btn_text, new g(z11)).setPositiveButton(p.set_up_now, new f())).sd(getActivity(), Z);
    }

    private void Ze(NotificationSetting notificationSetting) {
        if (Ff()) {
            nf();
        }
        qf(notificationSetting);
        Bf(notificationSetting);
        wf(notificationSetting);
        jf(notificationSetting);
        tf(notificationSetting);
    }

    private void jf(@Nullable NotificationSetting notificationSetting) {
        this.I = be.b.l(notificationSetting);
        this.L = be.b.e(notificationSetting);
        this.f15365x.x(De(this.I));
        this.f15366y.x(De(this.L));
        me(this.I, this.L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me(LocalTime localTime, LocalTime localTime2) {
        boolean zLe = Le(localTime, localTime2);
        TextView textView = this.A;
        if (textView == null) {
            return;
        }
        if (zLe) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    private void nf() {
        TextView textView;
        DeviceContext deviceContext = this.B;
        if (deviceContext == null || (textView = this.f15358o) == null) {
            return;
        }
        textView.setText(deviceContext.getDeviceAlias());
    }

    private void qf(@Nullable NotificationSetting notificationSetting) {
        boolean zO = notificationSetting != null ? Utils.O(notificationSetting.getEnabled(), true) : true;
        this.f15360q.s(zO);
        Pf(zO);
    }

    private void tf(@Nullable NotificationSetting notificationSetting) {
        this.f15363v.t(be.b.p(notificationSetting, this.B), false);
    }

    private void ve() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string) && getContext() != null) {
                this.B = this.f21517a.c().z(string);
            }
        }
        if (this.B == null) {
            this.B = new DeviceContextImpl();
        }
        if (getArguments() != null) {
            String string2 = getArguments().getString("EXTRA_KEY_NOTIFICATION_SETTING_ID");
            if (TextUtils.isEmpty(string2) || getContext() == null) {
                return;
            }
            this.H = ((aa.b) this.f21517a.o().getSettings()).l(string2);
        }
    }

    private void wf(@Nullable NotificationSetting notificationSetting) {
        this.f15367z.setSelectedDays(be.b.b(notificationSetting));
    }

    protected boolean Fe() {
        return false;
    }

    @Override // ge.b
    public void Pe(NotificationSetting notificationSetting) {
        this.H = notificationSetting;
        g(false);
        re();
    }

    @Override // on.b
    public void X() {
        Ze(this.H);
    }

    @Override // ge.b
    public void Y8(IOTResponse iOTResponse, boolean z11) {
        if (!this.f21519c || getView() == null || getActivity() == null) {
            return;
        }
        if (iOTResponse.getErrorCode().intValue() == -99120) {
            if (this.P) {
                return;
            }
            this.P = true;
            Vf(z11);
            return;
        }
        Snackbar snackbarMake = Snackbar.make(getView(), getString(p.error_try_again_later), 0);
        if (z11) {
            snackbarMake.addCallback(new e());
        }
        snackbarMake.show();
    }

    protected boolean Ye() {
        return this.f15360q.f();
    }

    @Override // ge.b
    public void Zd(NotificationSetting notificationSetting) {
        if (be.b.o(notificationSetting)) {
            this.H = notificationSetting;
        }
        X();
    }

    protected boolean ff() {
        be.a aVarNe = ne();
        if (aVarNe == null) {
            return false;
        }
        NotificationSetting notificationSettingI = aVarNe.i();
        this.M = true;
        this.P = false;
        getPresenter().p0(notificationSettingI);
        return true;
    }

    @Override // ge.b
    public void g(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                ln.b.d((AppCompatActivity) getActivity(), W, true);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), W);
            }
        }
    }

    @Override // ge.b
    public void kf(boolean z11) {
        this.f15360q.t(false, true);
        this.f15359p.setEnabled(z11);
        Pf(z11);
    }

    @Nullable
    protected be.a ne() {
        boolean zYe = Ye();
        boolean z11 = this.f15364w.d() == u7.i.view_send_custom_time;
        LocalTime localTimeL = this.I;
        LocalTime localTimeE = this.L;
        List<DayOfWeek> selectedDays = this.f15367z.getSelectedDays();
        if (z11) {
            boolean zEquals = localTimeL.equals(localTimeE);
            if (zYe && zEquals) {
                Lf();
                return null;
            }
            if (!zYe && zEquals) {
                localTimeL = be.b.l(null);
                localTimeE = be.b.e(null);
            }
        } else {
            localTimeL = be.b.l(null);
            localTimeE = be.b.e(null);
            selectedDays.clear();
            selectedDays = be.b.b(null);
        }
        return be.a.a().u(Boolean.valueOf(zYe)).y(localTimeL).v(localTimeE).s(selectedDays).x(Boolean.valueOf(z11)).z(Boolean.valueOf(this.f15363v.f())).t(this.B).w(this.H);
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (!Ve()) {
            return false;
        }
        if (this.M && ff()) {
            g(true);
        }
        return this.M;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ve();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(xe(), viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f21519c = true;
        DayPickerView dayPickerView = (DayPickerView) view.findViewById(u7.i.view_day_picker);
        this.f15367z = dayPickerView;
        dayPickerView.setOnCheckedChangeListener(this.Q);
        this.f15358o = (TextView) view.findViewById(u7.i.text_subtitle_view);
        this.f15356i = view.findViewById(u7.i.notification_settings_section_view);
        this.f15357k = view.findViewById(u7.i.view_custom_time_section);
        View viewFindViewById = view.findViewById(u7.i.view_enable_notifications);
        this.f15359p = (SilentSwitch) viewFindViewById.findViewById(u7.i.switch_view);
        gh.a aVar = new gh.a(viewFindViewById);
        this.f15360q = aVar;
        aVar.a(new b.C0502b().o(getString(p.enable_notification_lowercase_text)).u(new a()).n());
        View viewFindViewById2 = view.findViewById(u7.i.view_send_always);
        gh.a aVar2 = new gh.a(viewFindViewById2);
        this.f15361r = aVar2;
        b.C0502b c0502bO = new b.C0502b().o(getString(p.notification_always));
        int i11 = u7.i.checkable;
        b.C0502b c0502bR = c0502bO.r(i11);
        int i12 = h.radio_button_teal;
        aVar2.a(c0502bR.q(i12).n());
        View viewFindViewById3 = view.findViewById(u7.i.view_send_custom_time);
        gh.a aVar3 = new gh.a(viewFindViewById3);
        this.f15362s = aVar3;
        aVar3.a(new b.C0502b().o(getString(p.app_wide_notification_settings_custom_time)).r(i11).q(i12).n());
        com.tplink.hellotp.ui.c cVar = new com.tplink.hellotp.ui.c(viewFindViewById2, viewFindViewById3);
        this.f15364w = cVar;
        cVar.e(this);
        gh.a aVar4 = new gh.a(view.findViewById(u7.i.view_start_time));
        this.f15365x = aVar4;
        aVar4.a(new b.C0502b().o(getString(p.app_wide_notification_settings_from)).p(new b()).n());
        View viewFindViewById4 = view.findViewById(u7.i.view_end_time);
        this.A = (TextView) viewFindViewById4.findViewById(u7.i.text_control_sub_value);
        gh.a aVar5 = new gh.a(viewFindViewById4);
        this.f15366y = aVar5;
        aVar5.a(new b.C0502b().o(getString(p.app_wide_notification_settings_to)).p(new c()).n());
        gh.a aVar6 = new gh.a(view.findViewById(u7.i.view_auto_limit));
        this.f15363v = aVar6;
        aVar6.a(new b.C0502b().o(getString(p.notification_automatically_limit)).n());
        Ke();
        X();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: pe, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public P i1() {
        return new ge.c(zd0.a.s(getActivity()), (com.tplink.hellotp.features.notification.a) this.f21517a.h().get(com.tplink.hellotp.features.notification.a.class));
    }

    public void re() {
        this.M = false;
        if (getActivity() != null) {
            getActivity().onBackPressed();
        }
    }

    @Override // com.tplink.hellotp.ui.i
    public void v9(Checkable checkable, boolean z11) {
        int iD = this.f15364w.d();
        if (iD == u7.i.view_send_always) {
            If(false);
        } else if (iD == u7.i.view_send_custom_time) {
            If(true);
        }
    }

    protected int xe() {
        return j.fragment_common_device_notification_settings;
    }
}
