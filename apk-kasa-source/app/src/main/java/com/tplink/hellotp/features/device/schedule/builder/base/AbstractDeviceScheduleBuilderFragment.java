package com.tplink.hellotp.features.device.schedule.builder.base;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.smarthome.ScheduleTimePickerFragment;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.ArrayList;
import java.util.Calendar;
import oe.a;
import oe.b;
import u7.f;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDeviceScheduleBuilderFragment<V extends oe.b, P extends oe.a<V>> extends AbstractMvpFragment<V, P> implements me.b, oe.b, View.OnClickListener {
    private static final String B;
    private static final String H;
    protected TimePagerAdapter A;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f15470i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewPager f15471k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private ImageView f15472o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private ImageView f15473p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private TextView f15474q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private TextView f15475r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private ImageView f15476s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LinearLayout f15477v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Button f15478w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Button f15479x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f15480y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected DeviceContext f15481z;

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractDeviceScheduleBuilderFragment.this.f15471k.setCurrentItem(AbstractDeviceScheduleBuilderFragment.this.f15471k.getCurrentItem() - 1, true);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractDeviceScheduleBuilderFragment.this.f15471k.setCurrentItem(AbstractDeviceScheduleBuilderFragment.this.f15471k.getCurrentItem() + 1, true);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractDeviceScheduleBuilderFragment.this.Fe(!AbstractDeviceScheduleBuilderFragment.this.f15476s.isActivated());
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15486a;

        static {
            int[] iArr = new int[Schedule.TimeOption.values().length];
            f15486a = iArr;
            try {
                iArr[Schedule.TimeOption.TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15486a[Schedule.TimeOption.SUNRISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15486a[Schedule.TimeOption.SUNSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        String simpleName = AbstractDeviceScheduleBuilderFragment.class.getSimpleName();
        B = simpleName + "_TAG_TIME_PICKER";
        H = simpleName + "_TAG_PROGRESS_DIALOG_FRAGMENT";
    }

    private void De(Schedule schedule) {
        if (schedule == null || schedule.getRepeating() == null || !schedule.getRepeating().booleanValue() || schedule.getWday() == null || schedule.getWday().isEmpty() || schedule.getWday().size() != 7) {
            return;
        }
        boolean[] zArr = new boolean[7];
        for (int i11 = 0; i11 < schedule.getWday().size(); i11++) {
            boolean z11 = true;
            if (schedule.getWday().get(i11).intValue() != 1) {
                z11 = false;
            }
            zArr[i11] = z11;
        }
        int childCount = this.f15477v.getChildCount();
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = this.f15477v.getChildAt(i13);
            if ((childAt instanceof CheckBox) && i12 < 7) {
                ((CheckBox) childAt).setChecked(zArr[i12]);
                i12++;
            }
        }
    }

    private void H() {
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        Rc(H);
    }

    private void Ke(Schedule schedule) {
        if (schedule == null || schedule.getTimeOption() == null) {
            return;
        }
        int i11 = e.f15486a[schedule.getTimeOption().ordinal()];
        if (i11 == 1) {
            TpTime tpTimeWd = Wd(schedule);
            this.f15471k.setCurrentItem(1, false);
            this.A.b(tpTimeWd);
        } else if (i11 == 2) {
            this.f15471k.setCurrentItem(0, false);
        } else {
            if (i11 != 3) {
                return;
            }
            this.f15471k.setCurrentItem(2, false);
        }
    }

    @NonNull
    private Schedule Ld() {
        Schedule schedule = new Schedule();
        int iJe = je();
        schedule.setMin(Integer.valueOf(iJe));
        if (this.f15471k.getCurrentItem() == 0) {
            schedule.setTimeOption(Schedule.TimeOption.SUNRISE);
        } else if (this.f15471k.getCurrentItem() == 1) {
            schedule.setTimeOption(Schedule.TimeOption.TIME);
        } else if (this.f15471k.getCurrentItem() == 2) {
            schedule.setTimeOption(Schedule.TimeOption.SUNSET);
        } else {
            schedule.setTimeOption(Schedule.TimeOption.NONE);
        }
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(getContext());
        int year = timeZoneInfo.getYear();
        int month = timeZoneInfo.getMonth();
        int day = timeZoneInfo.getDay();
        int dayOfWeek = timeZoneInfo.getDayOfWeek();
        Calendar calendar = Calendar.getInstance();
        long j11 = (calendar.get(11) * 60) + calendar.get(12);
        ArrayList arrayList = new ArrayList();
        int childCount = this.f15477v.getChildCount();
        boolean zPe = pe();
        if (zPe) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = this.f15477v.getChildAt(i11);
                if (childAt instanceof CheckBox) {
                    arrayList.add(Integer.valueOf(((CheckBox) childAt).isChecked() ? 1 : 0));
                }
            }
        } else {
            if (schedule.getTimeOption() == Schedule.TimeOption.TIME && iJe < j11) {
                Calendar calendarE = com.tplink.common.c.e(1);
                year = com.tplink.common.c.f(calendarE);
                month = com.tplink.common.c.d(calendarE);
                day = com.tplink.common.c.a(calendarE);
                dayOfWeek = com.tplink.common.c.c(calendarE);
            }
            int i12 = 0;
            while (i12 < 7) {
                arrayList.add(i12, Integer.valueOf(i12 == dayOfWeek ? 1 : 0));
                i12++;
            }
        }
        schedule.setRepeating(Boolean.valueOf(zPe));
        schedule.setWday(arrayList);
        schedule.setYear(Integer.valueOf(year));
        schedule.setMonth(Integer.valueOf(month));
        schedule.setDay(Integer.valueOf(day));
        Schedule scheduleOd = Od(schedule);
        scheduleOd.setName("Schedule Rule");
        scheduleOd.setEnabled(Boolean.TRUE);
        return scheduleOd;
    }

    private void Le() {
        if (ne()) {
            this.f15470i.setTitle(p.schedule_edit_event_title);
        } else {
            this.f15470i.setTitle(p.schedule_create_event_title);
        }
    }

    @NonNull
    private TpTime Sd() {
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(getContext());
        return TpTime.c((timeZoneInfo.getHour() * 60) + timeZoneInfo.getMin() + 2, getContext());
    }

    private void Ve() {
        ImageView imageView = this.f15472o;
        if (imageView != null) {
            imageView.setOnClickListener(new b());
        }
        ImageView imageView2 = this.f15473p;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new c());
        }
    }

    private TpTime Wd(Schedule schedule) {
        Integer min;
        if (schedule == null || (min = schedule.getMin()) == null) {
            return null;
        }
        return TpTime.c(min.intValue(), getContext());
    }

    private void Ze() {
        TpTime tpTimeWd = Wd(fe());
        if (tpTimeWd == null) {
            tpTimeWd = Sd();
        }
        TimePagerAdapter timePagerAdapter = new TimePagerAdapter(getActivity().getSupportFragmentManager(), tpTimeWd, B);
        this.A = timePagerAdapter;
        this.f15471k.setAdapter(timePagerAdapter);
        this.f15471k.setOnPageChangeListener(new a());
        this.f15471k.setCurrentItem(1, false);
    }

    private DeviceContext de() {
        if (getArguments() == null || !getArguments().containsKey("EXTRA_KEY_DEVICE_ID")) {
            return null;
        }
        String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return this.f21517a.c().z(string);
    }

    private int je() {
        Fragment fragmentA = this.A.a();
        if (fragmentA != null && (fragmentA instanceof ScheduleTimePickerFragment)) {
            return ((ScheduleTimePickerFragment) fragmentA).ce();
        }
        return 0;
    }

    private boolean pe() {
        int childCount = this.f15477v.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.f15477v.getChildAt(i11);
            if ((childAt instanceof CheckBox) && ((CheckBox) childAt).isChecked()) {
                return true;
            }
        }
        return false;
    }

    private void t() {
        qd(getString(p.toast_waiting), H);
    }

    @Override // oe.b
    public void Af() {
        H();
        Resources resources = getResources();
        int i11 = p.error_event_exceed_maximum_number_16;
        String string = resources.getString(i11);
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(this.f15481z);
        if (DeviceType.SMART_DIMMER.equals(deviceTypeFrom)) {
            string = getResources().getString(p.error_event_exceed_maximum_number_6_3_6_7_sdp51c);
        } else if (DeviceType.IP_CAMERA.equals(deviceTypeFrom)) {
            string = getResources().getString(i11);
        } else if (DeviceType.SMART_BULB.equals(deviceTypeFrom) && !DeviceRegistry.Light.KL400L5.equals(this.f15481z.getModel()) && !DeviceRegistry.Light.KL400L10.equals(this.f15481z.getModel()) && !DeviceRegistry.Light.KL400L20.equals(this.f15481z.getModel())) {
            string = getResources().getString(p.error_event_exceed_maximum_number_6_3_6_7_sdp51c);
        }
        new o8.a(this.f15480y, getContext()).d(string);
    }

    protected void Fe(boolean z11) {
        if (z11) {
            ImageView imageView = this.f15476s;
            if (imageView != null) {
                imageView.setImageResource(h.schedule_on_big);
                this.f15476s.setActivated(true);
            }
            TextView textView = this.f15475r;
            if (textView != null) {
                textView.setText(p.device_on_uppercase);
                this.f15475r.setTextColor(getResources().getColor(f.white));
                return;
            }
            return;
        }
        ImageView imageView2 = this.f15476s;
        if (imageView2 != null) {
            imageView2.setImageResource(h.schedule_off_big);
            this.f15476s.setActivated(false);
        }
        TextView textView2 = this.f15475r;
        if (textView2 != null) {
            textView2.setText(p.device_off_uppercase);
            this.f15475r.setTextColor(getResources().getColor(f.apple_green_90));
        }
    }

    @Override // oe.b
    public void Ja(Schedule schedule) {
        H();
        Intent intent = new Intent();
        intent.putExtra("ScheduleActivity.ARG_UPDATED_RULE_ID ", schedule.getId());
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    @NonNull
    protected Schedule Od(Schedule schedule) {
        ImageView imageView = this.f15476s;
        if (imageView == null || !imageView.isActivated()) {
            schedule.setAction(Action.OFF);
        } else {
            schedule.setAction(Action.ON);
        }
        return schedule;
    }

    public void X() {
        Schedule scheduleFe = fe();
        if (scheduleFe != null) {
            xe(scheduleFe);
            Ke(scheduleFe);
            De(scheduleFe);
        }
    }

    protected void Ye() {
        String string = getResources().getString(p.event_turn_my, DeviceType.getDeviceTypeFrom(this.f15481z).getDisplayString(getContext()));
        TextView textView = this.f15474q;
        if (textView != null) {
            textView.setText(string);
        }
        ImageView imageView = this.f15476s;
        if (imageView != null) {
            imageView.setOnClickListener(new d());
        }
    }

    @Override // oe.b
    public void bf(Schedule schedule) {
        H();
        Intent intent = new Intent();
        intent.putExtra("ScheduleActivity.ARG_UPDATED_RULE_ID ", schedule.getId());
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: ce, reason: merged with bridge method [inline-methods] */
    public P td() {
        return new oe.c(zd0.a.s(getContext()));
    }

    @Nullable
    protected Schedule fe() {
        if (getArguments() != null && getArguments().containsKey("EXTRA_KEY_SCHEDULE_RULE")) {
            return (Schedule) getArguments().getSerializable("EXTRA_KEY_SCHEDULE_RULE");
        }
        return null;
    }

    @Override // oe.b
    public void k0(IOTResponse iOTResponse) {
        H();
        new o8.a(this.f15480y, getContext()).d(iOTResponse.getMsg());
    }

    protected abstract int le();

    protected String me() {
        ImageView imageView = this.f15476s;
        return (imageView == null || !imageView.isActivated()) ? "off" : "on";
    }

    protected boolean ne() {
        return getArguments() != null && getArguments().containsKey("EXTRA_KEY_SCHEDULE_RULE");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == i.save_button) {
            ve(view);
        } else if (id2 == i.cancel_button) {
            re(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f15481z = de();
        return layoutInflater.inflate(le(), viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f15470i = (Toolbar) view.findViewById(i.toolbar);
        Le();
        this.f15471k = (ViewPager) view.findViewById(i.view_pager_time);
        Ze();
        this.f15472o = (ImageView) view.findViewById(i.image_left_arrow);
        this.f15473p = (ImageView) view.findViewById(i.image_right_arrow);
        Ve();
        this.f15474q = (TextView) view.findViewById(i.text_switch_instructions);
        this.f15475r = (TextView) view.findViewById(i.switch_text);
        this.f15476s = (ImageView) view.findViewById(i.switch_image);
        Ye();
        if (!ne()) {
            Fe(true);
        }
        this.f15477v = (LinearLayout) view.findViewById(i.schedule_edit_repeat_date);
        Button button = (Button) view.findViewById(i.save_button);
        this.f15478w = button;
        if (button != null) {
            button.setOnClickListener(this);
        }
        Button button2 = (Button) view.findViewById(i.cancel_button);
        this.f15479x = button2;
        if (button2 != null) {
            button2.setOnClickListener(this);
        }
        this.f15480y = (TextView) view.findViewById(i.error_message);
        if (ne()) {
            X();
        }
    }

    protected void re(View view) {
        if (getActivity() == null) {
            return;
        }
        getActivity().finish();
    }

    @Override // oe.b
    public void te(IOTResponse iOTResponse, Schedule schedule) {
        H();
        new o8.a(this.f15480y, getContext()).d(getResources().getString(p.error_event_conflict_with_another_one_6_2_sdp52));
    }

    protected void ve(View view) {
        if (getPresenter() != null) {
            Schedule scheduleLd = Ld();
            t();
            if (!ne()) {
                getPresenter().r7(this.f15481z, scheduleLd, me());
            } else {
                scheduleLd.setId(fe().getId());
                getPresenter().r0(this.f15481z, scheduleLd, me());
            }
        }
    }

    protected void xe(Schedule schedule) {
        if (schedule == null || schedule.getAction() == null) {
            return;
        }
        Fe(Action.ON.equals(schedule.getAction()));
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
            int currentItem = AbstractDeviceScheduleBuilderFragment.this.f15471k.getCurrentItem();
            if (currentItem > 0) {
                if (AbstractDeviceScheduleBuilderFragment.this.f15472o != null) {
                    AbstractDeviceScheduleBuilderFragment.this.f15472o.setVisibility(0);
                }
            } else if (AbstractDeviceScheduleBuilderFragment.this.f15472o != null) {
                AbstractDeviceScheduleBuilderFragment.this.f15472o.setVisibility(4);
            }
            if (currentItem < 2) {
                if (AbstractDeviceScheduleBuilderFragment.this.f15473p != null) {
                    AbstractDeviceScheduleBuilderFragment.this.f15473p.setVisibility(0);
                }
            } else if (AbstractDeviceScheduleBuilderFragment.this.f15473p != null) {
                AbstractDeviceScheduleBuilderFragment.this.f15473p.setVisibility(4);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }

    @Override // me.b
    public void O(String str, long j11) {
    }
}
