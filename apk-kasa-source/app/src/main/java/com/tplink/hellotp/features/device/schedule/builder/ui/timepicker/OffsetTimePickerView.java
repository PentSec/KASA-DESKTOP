package com.tplink.hellotp.features.device.schedule.builder.ui.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.OffsetTimePickerView;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import kotlin.text.t;
import u7.h;
import u7.i;

/* JADX INFO: compiled from: OffsetTimePickerView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.B\u001b\b\u0016\u0012\u0006\u0010,\u001a\u00020+\u0012\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b-\u00101B#\b\u0016\u0012\u0006\u0010,\u001a\u00020+\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\u0006\u00102\u001a\u00020\u0012¢\u0006\u0004\b-\u00103J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0002H\u0014J\"\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0017\u001a\u00020\u0012R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u0011\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010*¨\u00064"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/OffsetTimePickerView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "n", "j", "k", "", "getRootViewDesc", "value", "g", "o", "Lwd0/a;", "getMinsArrayAdapter", "", "showText", "h", "onFinishInflate", "isSupportOffset", "", "offsetMin", "Lcom/tplinkra/iot/devices/common/Schedule$TimeOption;", "timeOption", "i", "getOffsetMins", "Lcom/tplink/hellotp/features/rules/builder/schedulepickers/views/ScheduleWheelView;", "a", "Lcom/tplink/hellotp/features/rules/builder/schedulepickers/views/ScheduleWheelView;", "minPicker", "b", "offsetPicker", "Landroid/view/View;", "c", "Landroid/view/View;", "offsetLayout", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "defaultImage", "e", "Lcom/tplinkra/iot/devices/common/Schedule$TimeOption;", "f", "I", "Z", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class OffsetTimePickerView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ScheduleWheelView minPicker;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ScheduleWheelView offsetPicker;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private View offsetLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ImageView defaultImage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Schedule.TimeOption timeOption;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int offsetMin;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportOffset;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f15611i;

    /* JADX INFO: compiled from: OffsetTimePickerView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/hellotp/features/device/schedule/builder/ui/timepicker/OffsetTimePickerView$a", "Lam/b;", "Lcom/tplink/hellotp/features/rules/builder/schedulepickers/views/ScheduleWheelView;", "wheel", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements am.b {
        a() {
        }

        @Override // am.b
        public void a(ScheduleWheelView wheel) {
            j.h(wheel, "wheel");
        }

        @Override // am.b
        public void b(ScheduleWheelView wheel) {
            j.h(wheel, "wheel");
            ScheduleWheelView scheduleWheelView = OffsetTimePickerView.this.minPicker;
            j.e(scheduleWheelView);
            p pVar = p.f81172a;
            String str = String.format("%s, %s %s", Arrays.copyOf(new Object[]{OffsetTimePickerView.this.getRootViewDesc(), OffsetTimePickerView.this.getContext().getString(u7.p.talkback_time_picker_minute_only), OffsetTimePickerView.this.getContext().getString(u7.p.talkback_double_tap_scroll_tip)}, 3));
            j.g(str, "format(format, *args)");
            scheduleWheelView.announceForAccessibility(str);
        }
    }

    /* JADX INFO: compiled from: OffsetTimePickerView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/hellotp/features/device/schedule/builder/ui/timepicker/OffsetTimePickerView$b", "Lam/b;", "Lcom/tplink/hellotp/features/rules/builder/schedulepickers/views/ScheduleWheelView;", "wheel", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements am.b {
        b() {
        }

        @Override // am.b
        public void a(ScheduleWheelView wheel) {
            j.h(wheel, "wheel");
        }

        @Override // am.b
        public void b(ScheduleWheelView wheel) {
            j.h(wheel, "wheel");
            ScheduleWheelView scheduleWheelView = OffsetTimePickerView.this.offsetPicker;
            j.e(scheduleWheelView);
            p pVar = p.f81172a;
            String str = String.format("%s, %s %s", Arrays.copyOf(new Object[]{OffsetTimePickerView.this.getRootViewDesc(), OffsetTimePickerView.this.getContext().getString(u7.p.talkback_time_picker_offset_only), OffsetTimePickerView.this.getContext().getString(u7.p.talkback_double_tap_scroll_tip)}, 3));
            j.g(str, "format(format, *args)");
            scheduleWheelView.announceForAccessibility(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OffsetTimePickerView(Context context) {
        super(context);
        j.h(context, "context");
        this.f15611i = new LinkedHashMap();
    }

    private final String g(String value) {
        String strReplaceAll = Pattern.compile("[^0-9]").matcher(value).replaceAll("");
        j.g(strReplaceAll, "m.replaceAll(\"\")");
        int length = strReplaceAll.length() - 1;
        int i11 = 0;
        boolean z11 = false;
        while (i11 <= length) {
            boolean z12 = j.j(strReplaceAll.charAt(!z11 ? i11 : length), 32) <= 0;
            if (z11) {
                if (!z12) {
                    break;
                }
                length--;
            } else if (z12) {
                i11++;
            } else {
                z11 = true;
            }
        }
        String string = strReplaceAll.subSequence(i11, length + 1).toString();
        if (string.length() == 0) {
            return value;
        }
        p pVar = p.f81172a;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{string, getContext().getString(u7.p.text_minutes)}, 2));
        j.g(str, "format(format, *args)");
        return str;
    }

    private final wd0.a<String> getMinsArrayAdapter() {
        String[] strArr = new String[60];
        for (int i11 = 0; i11 < 60; i11++) {
            if (i11 == 0) {
                Schedule.TimeOption timeOption = this.timeOption;
                strArr[i11] = timeOption != null && timeOption.equals(Schedule.TimeOption.SUNRISE) ? getResources().getString(u7.p.schedule_at_sunrise) : getResources().getString(u7.p.schedule_at_sunset);
            } else {
                p pVar = p.f81172a;
                String str = String.format("%01d", Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
                j.g(str, "format(format, *args)");
                strArr[i11] = t.y(str, "", SSLClient.WHITE_SPACE, false, 4, null) + "   " + getResources().getString(u7.p.text_min);
            }
        }
        return new wd0.a<>(strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getRootViewDesc() {
        String string;
        Schedule.TimeOption timeOption = this.timeOption;
        boolean z11 = false;
        if (timeOption != null && timeOption.equals(Schedule.TimeOption.SUNRISE)) {
            z11 = true;
        }
        if (z11) {
            string = getContext().getString(u7.p.talkback_schedule_sunrise_time);
            j.g(string, "{\n            context.ge…e_sunrise_time)\n        }");
        } else {
            string = getContext().getString(u7.p.talkback_schedule_sunset_time);
            j.g(string, "{\n            context.ge…le_sunset_time)\n        }");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(SSLClient.WHITE_SPACE);
        ScheduleWheelView scheduleWheelView = this.minPicker;
        j.e(scheduleWheelView);
        String currentValue = scheduleWheelView.getCurrentValue();
        j.g(currentValue, "minPicker!!.currentValue");
        sb2.append(g(currentValue));
        sb2.append(SSLClient.WHITE_SPACE);
        ScheduleWheelView scheduleWheelView2 = this.offsetPicker;
        j.e(scheduleWheelView2);
        sb2.append(scheduleWheelView2.getCurrentValue());
        String string2 = sb2.toString();
        j.g(string2, "timeBuilder.toString()");
        return string2;
    }

    private final wd0.a<String> h(boolean showText) {
        String[] strArr = new String[2];
        strArr[0] = showText ? getResources().getString(u7.p.text_before) : "";
        strArr[1] = showText ? getResources().getString(u7.p.text_after) : "";
        return new wd0.a<>(strArr);
    }

    private final void j() {
        View view = this.offsetLayout;
        if (view != null) {
            view.setVisibility(8);
        }
        ImageView imageView = this.defaultImage;
        boolean z11 = false;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        Schedule.TimeOption timeOption = this.timeOption;
        if (timeOption != null && timeOption.equals(Schedule.TimeOption.SUNRISE)) {
            z11 = true;
        }
        if (z11) {
            ImageView imageView2 = this.defaultImage;
            if (imageView2 != null) {
                imageView2.setImageResource(h.ic_sunrise);
            }
            ImageView imageView3 = this.defaultImage;
            if (imageView3 == null) {
                return;
            }
            imageView3.setContentDescription(getContext().getString(u7.p.sunrise));
            return;
        }
        ImageView imageView4 = this.defaultImage;
        if (imageView4 != null) {
            imageView4.setImageResource(h.ic_sunset);
        }
        ImageView imageView5 = this.defaultImage;
        if (imageView5 == null) {
            return;
        }
        imageView5.setContentDescription(getContext().getString(u7.p.sunset));
    }

    private final void k() {
        View view = this.offsetLayout;
        if (view != null) {
            view.setVisibility(0);
        }
        ImageView imageView = this.defaultImage;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ScheduleWheelView scheduleWheelView = this.minPicker;
        if (scheduleWheelView != null) {
            scheduleWheelView.setAdapter(getMinsArrayAdapter());
        }
        ScheduleWheelView scheduleWheelView2 = this.offsetPicker;
        if (scheduleWheelView2 != null) {
            scheduleWheelView2.setAdapter(h(this.offsetMin != 0));
        }
        ScheduleWheelView scheduleWheelView3 = this.minPicker;
        if (scheduleWheelView3 != null) {
            scheduleWheelView3.setValueTextSize(24.0f);
        }
        ScheduleWheelView scheduleWheelView4 = this.minPicker;
        if (scheduleWheelView4 != null) {
            scheduleWheelView4.setItemTextSize(24.0f);
        }
        ScheduleWheelView scheduleWheelView5 = this.offsetPicker;
        if (scheduleWheelView5 != null) {
            scheduleWheelView5.setValueTextSize(24.0f);
        }
        ScheduleWheelView scheduleWheelView6 = this.offsetPicker;
        if (scheduleWheelView6 != null) {
            scheduleWheelView6.setItemTextSize(24.0f);
        }
        ScheduleWheelView scheduleWheelView7 = this.minPicker;
        if (scheduleWheelView7 != null) {
            scheduleWheelView7.setCyclic(true);
        }
        ScheduleWheelView scheduleWheelView8 = this.minPicker;
        if (scheduleWheelView8 != null) {
            scheduleWheelView8.setCenterDrawable(ContextCompat.getDrawable(getContext(), h.time_picker_highlighted_bgd));
        }
        ScheduleWheelView scheduleWheelView9 = this.offsetPicker;
        if (scheduleWheelView9 != null) {
            scheduleWheelView9.setCenterDrawable(ContextCompat.getDrawable(getContext(), h.time_picker_highlighted_bgd));
        }
        ScheduleWheelView scheduleWheelView10 = this.minPicker;
        if (scheduleWheelView10 != null) {
            scheduleWheelView10.setDrawShadow(true);
        }
        ScheduleWheelView scheduleWheelView11 = this.offsetPicker;
        if (scheduleWheelView11 != null) {
            scheduleWheelView11.setDrawShadow(true);
        }
        int[] iArr = {-1996488705, -1996488705, -1996488705};
        ScheduleWheelView scheduleWheelView12 = this.minPicker;
        if (scheduleWheelView12 != null) {
            scheduleWheelView12.setShadowColor(iArr[0], iArr[1], iArr[2]);
        }
        ScheduleWheelView scheduleWheelView13 = this.offsetPicker;
        if (scheduleWheelView13 != null) {
            scheduleWheelView13.setShadowColor(iArr[0], iArr[1], iArr[2]);
        }
        ScheduleWheelView scheduleWheelView14 = this.minPicker;
        if (scheduleWheelView14 != null) {
            scheduleWheelView14.o(new am.a() { // from class: qe.a
                @Override // am.a
                public final void a6(ScheduleWheelView scheduleWheelView15, int i11, int i12) {
                    OffsetTimePickerView.l(this.f87104a, scheduleWheelView15, i11, i12);
                }
            });
        }
        ScheduleWheelView scheduleWheelView15 = this.offsetPicker;
        if (scheduleWheelView15 != null) {
            scheduleWheelView15.o(new am.a() { // from class: qe.b
                @Override // am.a
                public final void a6(ScheduleWheelView scheduleWheelView16, int i11, int i12) {
                    OffsetTimePickerView.m(this.f87105a, scheduleWheelView16, i11, i12);
                }
            });
        }
        ScheduleWheelView scheduleWheelView16 = this.minPicker;
        if (scheduleWheelView16 != null) {
            scheduleWheelView16.p(new a());
        }
        ScheduleWheelView scheduleWheelView17 = this.offsetPicker;
        if (scheduleWheelView17 != null) {
            scheduleWheelView17.p(new b());
        }
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(OffsetTimePickerView this$0, ScheduleWheelView scheduleWheelView, int i11, int i12) {
        j.h(this$0, "this$0");
        if (i12 == 0) {
            ScheduleWheelView scheduleWheelView2 = this$0.offsetPicker;
            if (scheduleWheelView2 != null) {
                scheduleWheelView2.setAdapter(this$0.h(false));
            }
        } else {
            ScheduleWheelView scheduleWheelView3 = this$0.offsetPicker;
            if (scheduleWheelView3 != null) {
                scheduleWheelView3.setAdapter(this$0.h(true));
            }
        }
        this$0.setContentDescription(this$0.getRootViewDesc());
        ScheduleWheelView scheduleWheelView4 = this$0.minPicker;
        j.e(scheduleWheelView4);
        p pVar = p.f81172a;
        ScheduleWheelView scheduleWheelView5 = this$0.minPicker;
        j.e(scheduleWheelView5);
        String currentValue = scheduleWheelView5.getCurrentValue();
        j.g(currentValue, "minPicker!!.currentValue");
        String str = String.format("%s, %s %s", Arrays.copyOf(new Object[]{this$0.g(currentValue), this$0.getResources().getString(u7.p.talkback_time_picker_offset_only), this$0.getResources().getString(u7.p.talkback_double_tap_scroll_tip)}, 3));
        j.g(str, "format(format, *args)");
        scheduleWheelView4.setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(OffsetTimePickerView this$0, ScheduleWheelView scheduleWheelView, int i11, int i12) {
        j.h(this$0, "this$0");
        this$0.setContentDescription(this$0.getRootViewDesc());
        ScheduleWheelView scheduleWheelView2 = this$0.offsetPicker;
        j.e(scheduleWheelView2);
        p pVar = p.f81172a;
        ScheduleWheelView scheduleWheelView3 = this$0.offsetPicker;
        j.e(scheduleWheelView3);
        String str = String.format("%s, %s %s", Arrays.copyOf(new Object[]{scheduleWheelView3.getCurrentValue(), this$0.getResources().getString(u7.p.talkback_time_picker_offset_only), this$0.getResources().getString(u7.p.talkback_double_tap_scroll_tip)}, 3));
        j.g(str, "format(format, *args)");
        scheduleWheelView2.setContentDescription(str);
    }

    private final void n() {
        if (this.isSupportOffset) {
            k();
        } else {
            j();
        }
    }

    private final void o() {
        ScheduleWheelView scheduleWheelView = this.minPicker;
        if (scheduleWheelView != null) {
            scheduleWheelView.setCurrentItem(Math.abs(this.offsetMin));
        }
        ScheduleWheelView scheduleWheelView2 = this.offsetPicker;
        if (scheduleWheelView2 == null) {
            return;
        }
        scheduleWheelView2.setCurrentItem(this.offsetMin < 0 ? 0 : 1);
    }

    public View c(int i11) {
        Map<Integer, View> map = this.f15611i;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public final int getOffsetMins() {
        ScheduleWheelView scheduleWheelView = this.offsetPicker;
        Integer numValueOf = scheduleWheelView != null ? Integer.valueOf(scheduleWheelView.getCurrentItem()) : null;
        ScheduleWheelView scheduleWheelView2 = this.minPicker;
        if (scheduleWheelView2 != null) {
            return (numValueOf != null && numValueOf.intValue() == 0) ? -scheduleWheelView2.getCurrentItem() : scheduleWheelView2.getCurrentItem();
        }
        return 0;
    }

    public final void i(boolean z11, int i11, Schedule.TimeOption timeOption) {
        j.h(timeOption, "timeOption");
        this.isSupportOffset = z11;
        this.offsetMin = i11;
        this.timeOption = timeOption;
        n();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.minPicker = (ScheduleWheelView) c(i.timepicker_min);
        this.offsetPicker = (ScheduleWheelView) c(i.timepicker_offset);
        this.offsetLayout = (RelativeLayout) c(i.layout_offset);
        this.defaultImage = (ImageView) c(i.iv_default_image);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OffsetTimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f15611i = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OffsetTimePickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f15611i = new LinkedHashMap();
    }
}
