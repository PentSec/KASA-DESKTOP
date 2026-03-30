package com.tplink.hellotp.features.device.schedule.builder.base;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.appsettings.location.SyncLocationDialogFragment;
import com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment;
import com.tplink.hellotp.features.device.schedule.builder.ui.a;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanel;
import com.tplink.hellotp.features.device.schedule.list.f;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.datetime.picker.day.DayPickerView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import oe.a;
import oe.b;
import oe.c;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: AbstractScheduleBuilderFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 w*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u00012\u00020\u00062\u00020\u0007:\u0001xB\u0007¢\u0006\u0004\bu\u0010vJ\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0002J\b\u0010\u000e\u001a\u00020\nH\u0002J\b\u0010\u000f\u001a\u00020\nH\u0002J\b\u0010\u0010\u001a\u00020\nH\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0016H$J\u000f\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0016J\u0012\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016J&\u0010*\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010+\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016J\b\u0010,\u001a\u00020\u0013H\u0004J\u0010\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\bH\u0016J\b\u0010/\u001a\u00020\u0011H\u0016J\b\u00101\u001a\u000200H&J\b\u00103\u001a\u000202H&J\u0012\u00104\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u00105\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0016\u00108\u001a\u00020\n2\f\u00107\u001a\b\u0012\u0002\b\u0003\u0018\u000106H\u0016J \u00109\u001a\u00020\n2\f\u00107\u001a\b\u0012\u0002\b\u0003\u0018\u0001062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010:\u001a\u00020\nH\u0016J\u0010\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020\u0013H\u0004J\u0010\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u00020\u0019H\u0016J\b\u0010?\u001a\u00020\u0013H\u0004J\u0010\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u0016H\u0004R$\u0010I\u001a\u0004\u0018\u00010B8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010V\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010^\u001a\u0004\u0018\u00010W8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010lR\u0016\u0010p\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010s¨\u0006y"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/base/AbstractScheduleBuilderFragment;", "Loe/b;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Loe/a;", "P", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel$a;", "Landroid/view/View;", "view", "Lpf0/j;", "Le", "deleteButton", "Ve", "Od", "Fe", "Ke", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "", "Ed", "", "", "ne", "De", "Lcom/tplinkra/iot/devices/common/Schedule$TimeOption;", "pe", "Sd", "fe", "de", "Gd", "()Loe/a;", "Landroid/content/Context;", "context", "onAttach", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "onViewCreated", "ve", "v", "onClick", "Dd", "", "me", "Lcom/tplinkra/iot/devices/common/Action;", "le", "bf", "Ja", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "k0", "te", "Af", "show", "L6", "timeOption", "z9", "xe", "messageResourceId", "Ye", "Lcom/tplinkra/iot/devices/DeviceContext;", "i", "Lcom/tplinkra/iot/devices/DeviceContext;", "Wd", "()Lcom/tplinkra/iot/devices/DeviceContext;", "setDeviceContext", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "deviceContext", "k", "Lcom/tplinkra/iot/devices/common/Schedule;", "je", "()Lcom/tplinkra/iot/devices/common/Schedule;", "setSchedule", "(Lcom/tplinkra/iot/devices/common/Schedule;)V", "o", "I", "re", "()I", "setVersion", "(I)V", LocalDBAbstractLightingEffect.VERSION, "Lon/a;", "p", "Lon/a;", "ce", "()Lon/a;", "setFragmentDisplayer", "(Lon/a;)V", "fragmentDisplayer", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel;", "q", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel;", "timePickerSlidingPanel", "Lcom/tplink/hellotp/ui/datetime/picker/day/DayPickerView;", "r", "Lcom/tplink/hellotp/ui/datetime/picker/day/DayPickerView;", "dayPickerView", "Lcom/tplink/hellotp/ui/TextViewPlus;", "s", "Lcom/tplink/hellotp/ui/TextViewPlus;", "saveButton", "Lcom/tplink/hellotp/features/appsettings/location/SyncLocationDialogFragment;", "Lcom/tplink/hellotp/features/appsettings/location/SyncLocationDialogFragment;", "syncLocationDialogFragment", "w", "Z", "isScheduledForNextDay", "Landroid/os/Handler;", "x", "Landroid/os/Handler;", "handler", "<init>", "()V", "z", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractScheduleBuilderFragment<V extends oe.b, P extends oe.a<V>> extends AbstractMvpFragment<V, P> implements oe.b, View.OnClickListener, TimePickerSlidingPanel.a {
    private static final String A;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Schedule schedule;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private on.a fragmentDisplayer;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private TimePickerSlidingPanel timePickerSlidingPanel;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private DayPickerView dayPickerView;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private TextViewPlus saveButton;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private SyncLocationDialogFragment syncLocationDialogFragment;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean isScheduledForNextDay;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f15498y = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int version = 1;

    /* JADX INFO: compiled from: AbstractScheduleBuilderFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15499a;

        static {
            int[] iArr = new int[Schedule.TimeOption.values().length];
            try {
                iArr[Schedule.TimeOption.TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Schedule.TimeOption.SUNRISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Schedule.TimeOption.SUNSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15499a = iArr;
        }
    }

    static {
        String simpleName = AbstractScheduleBuilderFragment.class.getSimpleName();
        j.g(simpleName, "AbstractScheduleBuilderF…nt::class.java.simpleName");
        A = simpleName;
    }

    private final boolean De() {
        List<DayOfWeek> selectedDays;
        DayPickerView dayPickerView = this.dayPickerView;
        if (dayPickerView == null || (selectedDays = dayPickerView.getSelectedDays()) == null) {
            return false;
        }
        return !selectedDays.isEmpty();
    }

    private final boolean Ed(Schedule schedule) {
        if (xe()) {
            return true;
        }
        LightState lightState = schedule.getLightState();
        if ((lightState != null ? lightState.getMode() : null) == LightMode.CIRCADIAN) {
            Ye(p.location_required_text_circadian);
            return false;
        }
        if (schedule.getTimeOption() != Schedule.TimeOption.SUNRISE && schedule.getTimeOption() != Schedule.TimeOption.SUNSET) {
            return true;
        }
        Ye(p.location_required_text_sunset_sunrise);
        return false;
    }

    private final void Fe() {
        oe.a aVar = (oe.a) this.f22611g;
        if (aVar != null) {
            L6(true);
            aVar.e5(this.deviceContext, this.schedule, "deleteScheduledEvent");
        }
    }

    private final void Ke() {
        Schedule scheduleDd = Dd();
        if (!Ed(scheduleDd) || ((oe.a) this.f22611g) == null) {
            return;
        }
        L6(true);
        if (!ve()) {
            ((oe.a) this.f22611g).r7(this.deviceContext, scheduleDd, me());
            return;
        }
        Schedule schedule = this.schedule;
        scheduleDd.setId(schedule != null ? schedule.getId() : null);
        ((oe.a) this.f22611g).r0(this.deviceContext, scheduleDd, me());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(Schedule schedule, AbstractScheduleBuilderFragment this$0) {
        j.h(this$0, "this$0");
        Intent intent = new Intent();
        intent.putExtra("EXTRA_KEY_UPDATED_SCHEDULE", JsonUtils.p(schedule));
        intent.putExtra("EXTRA_KEY_UPDATED_IS_DELETED", false);
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
            activity.finish();
        }
    }

    private final void Le(View view) {
        View viewFindViewById = view.findViewById(i.text_title);
        j.g(viewFindViewById, "view.findViewById(R.id.text_title)");
        TextView textView = (TextView) viewFindViewById;
        if (ve()) {
            textView.setText(getResources().getString(p.schedule_edit_schedule));
        } else {
            textView.setText(getResources().getString(p.schedule_new_schedule));
        }
    }

    private final void Od() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey("EXTRA_KEY_DEVICE_ID")) {
                String string = arguments.getString("EXTRA_KEY_DEVICE_ID");
                if (!TextUtils.isEmpty(string)) {
                    this.deviceContext = this.f21517a.c().z(string);
                }
            }
            if (arguments.containsKey("EXTRA_KEY_SCHEDULE_RULE")) {
                Serializable serializable = arguments.getSerializable("EXTRA_KEY_SCHEDULE_RULE");
                this.schedule = serializable instanceof Schedule ? (Schedule) serializable : null;
            }
            if (arguments.containsKey("EXTRA_KEY_FW_VERSION")) {
                this.version = arguments.getInt("EXTRA_KEY_FW_VERSION", 1);
            }
        }
    }

    private final int Sd() {
        TimePickerSlidingPanel timePickerSlidingPanel = this.timePickerSlidingPanel;
        if (timePickerSlidingPanel != null) {
            return timePickerSlidingPanel.getMinutes();
        }
        return 0;
    }

    private final void Ve(View view) {
        if (ve()) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    private final int fe() {
        TimePickerSlidingPanel timePickerSlidingPanel = this.timePickerSlidingPanel;
        if (timePickerSlidingPanel != null) {
            return timePickerSlidingPanel.getOffsetMins();
        }
        return 0;
    }

    private final List<Integer> ne() {
        a.Companion companion = com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE;
        DayPickerView dayPickerView = this.dayPickerView;
        return companion.g(dayPickerView != null ? dayPickerView.getSelectedDays() : null);
    }

    private final Schedule.TimeOption pe() {
        Schedule.TimeOption timeOption;
        TimePickerSlidingPanel timePickerSlidingPanel = this.timePickerSlidingPanel;
        return (timePickerSlidingPanel == null || (timeOption = timePickerSlidingPanel.getTimeOption()) == null) ? Schedule.TimeOption.TIME : timeOption;
    }

    @Override // oe.b
    public void Af() {
        L6(false);
        int iH = f.INSTANCE.h(this.deviceContext);
        DayPickerView dayPickerView = this.dayPickerView;
        if (dayPickerView != null) {
            Snackbar.make(dayPickerView, iH, 0).show();
        }
    }

    public Schedule Dd() {
        Schedule schedule = new Schedule();
        schedule.setWday(ne());
        schedule.setTimeOption(pe());
        Schedule.TimeOption timeOption = schedule.getTimeOption();
        int i11 = timeOption == null ? -1 : b.f15499a[timeOption.ordinal()];
        if (i11 == 1) {
            schedule.setMin(Integer.valueOf(Sd()));
        } else if (i11 == 2 || i11 == 3) {
            schedule.setSoffset(Integer.valueOf(fe()));
        }
        schedule.setRepeating(Boolean.valueOf(De()));
        Context context = getContext();
        if (context != null) {
            Pair<Schedule, Boolean> pairN = com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE.n(schedule, context);
            Schedule first = pairN.getFirst();
            this.isScheduledForNextDay = pairN.getSecond().booleanValue();
            schedule = first;
        }
        Schedule schedule2 = schedule;
        schedule2.setAction(le());
        schedule2.setName("Schedule Rule");
        schedule2.setEnabled(Boolean.TRUE);
        return schedule2;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public P td() {
        return new c(zd0.a.s(getContext()));
    }

    @Override // oe.b
    public void Ja(Schedule schedule) {
        L6(false);
        Intent intent = new Intent();
        intent.putExtra("EXTRA_KEY_UPDATED_SCHEDULE", JsonUtils.p(schedule));
        intent.putExtra("EXTRA_KEY_UPDATED_IS_DELETED", true);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
            activity.finish();
        }
    }

    protected final void L6(boolean z11) {
        if (z11) {
            TextViewPlus textViewPlus = this.saveButton;
            if (textViewPlus != null) {
                textViewPlus.setVisibility(4);
            }
            ln.b.d((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG", true);
            return;
        }
        TextViewPlus textViewPlus2 = this.saveButton;
        if (textViewPlus2 != null) {
            textViewPlus2.setVisibility(0);
        }
        ln.b.g((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG");
    }

    /* JADX INFO: renamed from: Wd, reason: from getter */
    protected final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    protected final void Ye(int i11) {
        String string = getString(p.location_required_title);
        j.g(string, "getString(R.string.location_required_title)");
        String string2 = getString(i11);
        j.g(string2, "getString(messageResourceId)");
        SyncLocationDialogFragment syncLocationDialogFragmentCd = SyncLocationDialogFragment.cd(string, string2);
        this.syncLocationDialogFragment = syncLocationDialogFragmentCd;
        if (syncLocationDialogFragmentCd != null) {
            syncLocationDialogFragmentCd.jd(getActivity(), "TAG_INFO_DIALOG_FRAGMENT");
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f15498y.clear();
    }

    @Override // oe.b
    public void bf(final Schedule schedule) {
        long j11;
        View view;
        L6(false);
        if (!this.isScheduledForNextDay || (view = getView()) == null) {
            j11 = 0;
        } else {
            Snackbar.make(view, p.schedule_for_next_day_msg, 0).show();
            j11 = 1500;
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: me.a
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractScheduleBuilderFragment.Ld(schedule, this);
                }
            }, j11);
        }
    }

    /* JADX INFO: renamed from: ce, reason: from getter */
    protected final on.a getFragmentDisplayer() {
        return this.fragmentDisplayer;
    }

    protected abstract int de();

    /* JADX INFO: renamed from: je, reason: from getter */
    protected final Schedule getSchedule() {
        return this.schedule;
    }

    @Override // oe.b
    public void k0(IOTResponse<?> iOTResponse) {
        L6(false);
        String msg = iOTResponse != null ? iOTResponse.getMsg() : null;
        if (msg == null) {
            msg = getResources().getString(p.error_try_again_later);
            j.g(msg, "resources.getString(R.st…ng.error_try_again_later)");
        }
        DayPickerView dayPickerView = this.dayPickerView;
        if (dayPickerView != null) {
            Snackbar.make(dayPickerView, msg, 0).show();
        }
    }

    public abstract Action le();

    public abstract String me();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        this.fragmentDisplayer = context instanceof on.a ? (on.a) context : null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == i.text_nav_action) {
            Ke();
        } else if (id2 == i.button_delete) {
            Fe();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Od();
        this.handler = new Handler();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(de(), container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Le(view);
        DayPickerView dayPickerView = (DayPickerView) view.findViewById(i.view_day_picker);
        this.dayPickerView = dayPickerView;
        if (dayPickerView != null) {
            dayPickerView.setSelectedDays(com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE.c(this.schedule));
        }
        TimePickerSlidingPanel timePickerSlidingPanel = (TimePickerSlidingPanel) view.findViewById(i.time_picker_panel);
        this.timePickerSlidingPanel = timePickerSlidingPanel;
        if (timePickerSlidingPanel != null) {
            a.Companion companion = com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE;
            timePickerSlidingPanel.c(companion.i(this.deviceContext, this.version), companion.j(this.deviceContext), this.schedule, this);
        }
        TextViewPlus textViewPlus = (TextViewPlus) view.findViewById(i.text_nav_action);
        this.saveButton = textViewPlus;
        if (textViewPlus != null) {
            textViewPlus.setOnClickListener(this);
        }
        TextViewPlus textViewPlus2 = this.saveButton;
        if (textViewPlus2 != null) {
            textViewPlus2.setTextColor(ContextCompat.getColor(x7.i.e(), u7.f.title_bar_nav_action_text_color_selected));
        }
        View viewFindViewById = view.findViewById(i.button_delete);
        j.g(viewFindViewById, "view.findViewById(R.id.button_delete)");
        viewFindViewById.setOnClickListener(this);
        Ve(viewFindViewById);
    }

    /* JADX INFO: renamed from: re, reason: from getter */
    protected final int getVersion() {
        return this.version;
    }

    @Override // oe.b
    public void te(IOTResponse<?> iOTResponse, Schedule schedule) {
        L6(false);
        String string = getResources().getString(p.error_event_conflict_with_another_one_6_2_sdp52);
        j.g(string, "resources.getString(R.st…th_another_one_6_2_sdp52)");
        DayPickerView dayPickerView = this.dayPickerView;
        if (dayPickerView != null) {
            Snackbar.make(dayPickerView, string, 0).show();
        }
    }

    protected final boolean ve() {
        if (getArguments() == null) {
            return false;
        }
        Bundle arguments = getArguments();
        return arguments != null && arguments.containsKey("EXTRA_KEY_SCHEDULE_RULE");
    }

    protected final boolean xe() {
        return vm.i.c(this.f21517a.i().a().g());
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanel.a
    public void z9(Schedule.TimeOption timeOption) {
        j.h(timeOption, "timeOption");
        int i11 = b.f15499a[timeOption.ordinal()];
        if ((i11 == 2 || i11 == 3) && !xe()) {
            Ye(p.location_required_text_sunset_sunrise);
        }
    }
}
