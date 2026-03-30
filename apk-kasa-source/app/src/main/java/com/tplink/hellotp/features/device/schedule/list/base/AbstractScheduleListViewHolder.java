package com.tplink.hellotp.features.device.schedule.list.base;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.device.schedule.list.base.AbstractScheduleListViewHolder;
import com.tplink.hellotp.ui.CustomTypefaceSpan;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.o;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import re.DeviceScheduleListViewModel;
import re.b;
import u7.f;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: AbstractScheduleListViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002B\u000f\u0012\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u001f\u0010\u0015\u001a\n \u0014*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0004H\u0016J\u000e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0003R\u0016\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u0004\u0018\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010)\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010 R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00101\u001a\u00020\u001e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b/\u00100R\u001a\u00105\u001a\u00020\"8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b2\u0010$\u001a\u0004\b3\u00104R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006<"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/base/AbstractScheduleListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lre/c;", "Lre/b;", "viewModel", "", "w", "Lpf0/j;", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "p", "", "o", "u", "t", "s", "Landroid/text/SpannableStringBuilder;", "r", "kotlin.jvm.PlatformType", "m", "(Lre/c;)Ljava/lang/Boolean;", "", AppEnvironment.ALPHA, "x", "l", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "y", "q", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "tvPrimaryTime", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "ivPrimaryTime", "c", "tvSecondaryTime", "d", "tvRepeatDay", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "e", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "switch", "f", "v", "()Landroid/widget/TextView;", "tvAction", "g", "n", "()Landroid/widget/ImageView;", "ivAction", "i", "Lre/c;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractScheduleListViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TextView tvPrimaryTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivPrimaryTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextView tvSecondaryTime;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TextView tvRepeatDay;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final SwitchWithProgressView switch;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TextView tvAction;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivAction;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DeviceScheduleListViewModel viewModel;

    /* JADX INFO: compiled from: AbstractScheduleListViewHolder.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15725a;

        static {
            int[] iArr = new int[Schedule.TimeOption.values().length];
            try {
                iArr[Schedule.TimeOption.SUNRISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Schedule.TimeOption.SUNSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15725a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractScheduleListViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
        this.tvPrimaryTime = (TextViewPlus) itemView.findViewById(i.text_schedule_time);
        this.ivPrimaryTime = (ImageView) itemView.findViewById(i.image_schedule_time);
        TextViewPlus textViewPlus = (TextViewPlus) itemView.findViewById(i.text_schedule_period);
        j.g(textViewPlus, "itemView.text_schedule_period");
        this.tvSecondaryTime = textViewPlus;
        TextViewPlus textViewPlus2 = (TextViewPlus) itemView.findViewById(i.text_repeat_day);
        j.g(textViewPlus2, "itemView.text_repeat_day");
        this.tvRepeatDay = textViewPlus2;
        SwitchWithProgressView switchWithProgressView = (SwitchWithProgressView) itemView.findViewById(i.switch_with_progress_view);
        j.g(switchWithProgressView, "itemView.switch_with_progress_view");
        this.switch = switchWithProgressView;
        TextViewPlus textViewPlus3 = (TextViewPlus) itemView.findViewById(i.text_action);
        j.g(textViewPlus3, "itemView.text_action");
        this.tvAction = textViewPlus3;
        ImageView imageView = (ImageView) itemView.findViewById(i.image_action);
        j.g(imageView, "itemView.image_action");
        this.ivAction = imageView;
    }

    private final void A(DeviceScheduleListViewModel deviceScheduleListViewModel) {
        TextView textView = this.tvPrimaryTime;
        if (textView == null) {
            return;
        }
        textView.setText(p(deviceScheduleListViewModel));
    }

    private final void B(DeviceScheduleListViewModel deviceScheduleListViewModel) {
        ImageView imageView = this.ivPrimaryTime;
        if (imageView != null) {
            imageView.setImageResource(o(deviceScheduleListViewModel));
        }
        ImageView imageView2 = this.ivPrimaryTime;
        if (imageView2 == null) {
            return;
        }
        imageView2.setContentDescription(u(deviceScheduleListViewModel));
    }

    private final Boolean m(DeviceScheduleListViewModel viewModel) {
        return viewModel.getSchedule().getEnabled();
    }

    private final int o(DeviceScheduleListViewModel viewModel) {
        Schedule.TimeOption timeOption = viewModel.getSchedule().getTimeOption();
        int i11 = timeOption == null ? -1 : a.f15725a[timeOption.ordinal()];
        if (i11 == 1) {
            return h.ic_sunrise_black;
        }
        if (i11 != 2) {
            return 0;
        }
        return h.ic_sunset_black;
    }

    private final String p(DeviceScheduleListViewModel viewModel) {
        Schedule schedule = viewModel.getSchedule();
        Context context = this.itemView.getContext();
        String strE = TpTime.c(schedule.getMin().intValue(), context).e(context);
        j.g(strE, "time.toFriendlyTimeString(context)");
        return (String) StringsKt__StringsKt.m0(strE, new String[]{SSLClient.WHITE_SPACE}, false, 0, 6, null).get(0);
    }

    private final SpannableStringBuilder r(DeviceScheduleListViewModel viewModel) {
        Schedule schedule = viewModel.getSchedule();
        Context context = this.itemView.getContext();
        String[] strArr = {context.getString(p.event_sunday), context.getString(p.event_monday), context.getString(p.event_tuesday), context.getString(p.event_wednesday), context.getString(p.event_thursday), context.getString(p.event_friday), context.getString(p.event_saturday)};
        Typeface typefaceA = o.a(context, "Roboto/Roboto-Bold.ttf");
        Typeface typefaceA2 = o.a(context, "Roboto/Roboto-Light.ttf");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        List<Integer> wday = schedule.getWday();
        j.g(wday, "schedule.wday");
        int i11 = 0;
        for (Object obj : wday) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            Integer num = (Integer) obj;
            SpannableString spannableString = new SpannableString(strArr[i11] + "  ");
            if (num != null && num.intValue() == 1) {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, f.schedule_repeat_day_color)), 0, spannableString.length(), 33);
                spannableString.setSpan(new CustomTypefaceSpan("", typefaceA), 0, spannableString.length(), 33);
            } else {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, f.schedule_non_repeat_day_color)), 0, spannableString.length(), 33);
                spannableString.setSpan(new CustomTypefaceSpan("", typefaceA2), 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) spannableString);
            i11 = i12;
        }
        return spannableStringBuilder;
    }

    private final String s(DeviceScheduleListViewModel viewModel) {
        Schedule schedule = viewModel.getSchedule();
        Context context = this.itemView.getContext();
        if (schedule.getRepeating().booleanValue()) {
            return "";
        }
        String string = context.getString(p.schedule_one_time_only);
        j.g(string, "context.getString(R.string.schedule_one_time_only)");
        return string;
    }

    private final String t(DeviceScheduleListViewModel viewModel) {
        String string;
        Schedule schedule = viewModel.getSchedule();
        Context context = this.itemView.getContext();
        String string2 = "";
        if (!w(viewModel)) {
            TpTime tpTimeC = TpTime.c(schedule.getMin().intValue(), context);
            if (DateFormat.is24HourFormat(context)) {
                return "";
            }
            if (tpTimeC.f71900c == 1) {
                String string3 = context.getString(p.device_list_time_am);
                j.g(string3, "context.getString(R.string.device_list_time_am)");
                return string3;
            }
            String string4 = context.getString(p.device_list_time_pm);
            j.g(string4, "context.getString(R.string.device_list_time_pm)");
            return string4;
        }
        Integer soffset = schedule.getSoffset();
        if (soffset != null) {
            soffset.intValue();
            Integer soffset2 = schedule.getSoffset();
            j.g(soffset2, "schedule.soffset");
            if (soffset2.intValue() < 0) {
                int i11 = p.schedule_offset_min_before;
                Integer soffset3 = schedule.getSoffset();
                j.g(soffset3, "schedule.soffset");
                string = context.getString(i11, Integer.valueOf(Math.abs(soffset3.intValue())));
            } else {
                Integer soffset4 = schedule.getSoffset();
                j.g(soffset4, "schedule.soffset");
                if (soffset4.intValue() > 0) {
                    int i12 = p.schedule_offset_min_after;
                    Integer soffset5 = schedule.getSoffset();
                    j.g(soffset5, "schedule.soffset");
                    string = context.getString(i12, Integer.valueOf(Math.abs(soffset5.intValue())));
                } else {
                    Schedule.TimeOption timeOption = schedule.getTimeOption();
                    int i13 = timeOption == null ? -1 : a.f15725a[timeOption.ordinal()];
                    string = i13 != 1 ? i13 != 2 ? "" : context.getString(p.schedule_at_sunset) : context.getString(p.schedule_at_sunrise);
                }
            }
        } else {
            string = null;
        }
        if (string != null) {
            return string;
        }
        Schedule.TimeOption timeOption2 = schedule.getTimeOption();
        int i14 = timeOption2 != null ? a.f15725a[timeOption2.ordinal()] : -1;
        if (i14 == 1) {
            string2 = context.getString(p.schedule_at_sunrise);
        } else if (i14 == 2) {
            string2 = context.getString(p.schedule_at_sunset);
        }
        j.g(string2, "when(schedule.timeOption…e -> \"\"\n                }");
        return string2;
    }

    private final String u(DeviceScheduleListViewModel viewModel) {
        Schedule.TimeOption timeOption = viewModel.getSchedule().getTimeOption();
        int i11 = timeOption == null ? -1 : a.f15725a[timeOption.ordinal()];
        if (i11 == 1) {
            String string = this.itemView.getContext().getString(p.sunrise);
            j.g(string, "itemView.context.getString(R.string.sunrise)");
            return string;
        }
        if (i11 != 2) {
            return "";
        }
        String string2 = this.itemView.getContext().getString(p.sunset);
        j.g(string2, "itemView.context.getString(R.string.sunset)");
        return string2;
    }

    private final boolean w(DeviceScheduleListViewModel viewModel) {
        Schedule schedule = viewModel.getSchedule();
        return (schedule.getTimeOption() == Schedule.TimeOption.SUNRISE || schedule.getTimeOption() == Schedule.TimeOption.SUNSET) && this.ivPrimaryTime != null;
    }

    private final void x(float f11) {
        TextView textView = this.tvPrimaryTime;
        if (textView != null) {
            textView.setAlpha(f11);
        }
        ImageView imageView = this.ivPrimaryTime;
        if (imageView != null) {
            imageView.setAlpha(f11);
        }
        this.tvSecondaryTime.setAlpha(f11);
        this.tvRepeatDay.setAlpha(f11);
        this.switch.setAlpha(f11);
        this.tvAction.setAlpha(f11);
        this.ivAction.setAlpha(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(AbstractScheduleListViewHolder this$0, b listener, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        j.h(listener, "$listener");
        DeviceScheduleListViewModel deviceScheduleListViewModel = this$0.viewModel;
        if (deviceScheduleListViewModel != null) {
            this$0.switch.b();
            listener.a8(deviceScheduleListViewModel, z11);
        }
    }

    public void l(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        this.viewModel = viewModel;
        if (w(viewModel)) {
            B(viewModel);
        } else {
            A(viewModel);
        }
        this.tvSecondaryTime.setText(t(viewModel));
        String strS = s(viewModel);
        if (TextUtils.isEmpty(strS)) {
            this.tvRepeatDay.setText(r(viewModel));
            this.tvRepeatDay.setContentDescription(q(viewModel));
        } else {
            this.tvRepeatDay.setText(strS);
        }
        Boolean enabled = m(viewModel);
        SwitchWithProgressView switchWithProgressView = this.switch;
        j.g(enabled, "enabled");
        switchWithProgressView.setEnableState(enabled.booleanValue(), true);
        x(!enabled.booleanValue() ? 0.45f : 1.0f);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    protected final ImageView getIvAction() {
        return this.ivAction;
    }

    public final String q(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        Schedule schedule = viewModel.getSchedule();
        Context context = this.itemView.getContext();
        ArrayList arrayListE = r.e(context.getString(p.weekdays_sunday), context.getString(p.weekdays_monday), context.getString(p.weekdays_tuesday), context.getString(p.weekdays_wednesday), context.getString(p.weekdays_thursday), context.getString(p.weekdays_friday), context.getString(p.weekdays_saturday));
        String strS = s(viewModel);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(strS)) {
            return strS;
        }
        List<Integer> wday = schedule.getWday();
        j.g(wday, "schedule.wday");
        int i11 = 0;
        for (Object obj : wday) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            Integer num = (Integer) obj;
            if (num != null && num.intValue() == 1) {
                sb2.append((String) arrayListE.get(i11));
                sb2.append(", ");
            }
            i11 = i12;
        }
        String string = context.getString(p.talkback_schedule_repeat_description, sb2.toString());
        j.g(string, "context.getString(R.stri…n, resBuilder.toString())");
        return string;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    protected final TextView getTvAction() {
        return this.tvAction;
    }

    public void y(final b listener) {
        j.h(listener, "listener");
        this.switch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: re.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                AbstractScheduleListViewHolder.z(this.f88011a, listener, compoundButton, z11);
            }
        });
    }
}
