package com.tplink.hellotp.features.device.schedule.builder.ui.timepicker;

import am.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.OffsetTimePickerViewTapoStyle;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import kotlin.text.t;
import u7.h;
import u7.i;

/* JADX INFO: compiled from: OffsetTimePickerViewTapoStyle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/B\u001b\b\u0016\u0012\u0006\u0010-\u001a\u00020,\u0012\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b.\u00102B#\b\u0016\u0012\u0006\u0010-\u001a\u00020,\u0012\b\u00101\u001a\u0004\u0018\u000100\u0012\u0006\u00103\u001a\u00020\u000f¢\u0006\u0004\b.\u00104J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\b\u0010\f\u001a\u00020\u0002H\u0014J\"\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\u000fJ\u0010\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015J\u000e\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u000fR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010&R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u0016\u0010\u0018\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00065"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/OffsetTimePickerViewTapoStyle;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "j", "f", "g", "k", "Lwd0/a;", "", "getMinsArrayAdapter", "getHoursArrayAdapter", "getOffsetAdapter", "onFinishInflate", "", "isSupportOffset", "", "offsetMin", "Lcom/tplinkra/iot/devices/common/Schedule$TimeOption;", "timeOption", "e", "getOffsetMins", "Lam/a;", "onWheelChangedListener", "d", "totalOffsetMin", "setOffset", "Lcom/tplink/hellotp/features/rules/builder/schedulepickers/views/ScheduleWheelView;", "a", "Lcom/tplink/hellotp/features/rules/builder/schedulepickers/views/ScheduleWheelView;", "hourPicker", "b", "minPicker", "c", "offsetPicker", "Landroid/view/View;", "Landroid/view/View;", "offsetLayout", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "defaultImage", "Lcom/tplinkra/iot/devices/common/Schedule$TimeOption;", "I", "i", "Z", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class OffsetTimePickerViewTapoStyle extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ScheduleWheelView hourPicker;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ScheduleWheelView minPicker;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ScheduleWheelView offsetPicker;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private View offsetLayout;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ImageView defaultImage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Schedule.TimeOption timeOption;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int totalOffsetMin;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportOffset;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f15622k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OffsetTimePickerViewTapoStyle(Context context) {
        super(context);
        j.h(context, "context");
        this.f15622k = new LinkedHashMap();
    }

    private final void f() {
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
                return;
            }
            return;
        }
        ImageView imageView3 = this.defaultImage;
        if (imageView3 != null) {
            imageView3.setImageResource(h.ic_sunset);
        }
    }

    private final void g() {
        View view = this.offsetLayout;
        if (view != null) {
            view.setVisibility(0);
        }
        ImageView imageView = this.defaultImage;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ScheduleWheelView scheduleWheelView = this.hourPicker;
        if (scheduleWheelView != null) {
            scheduleWheelView.setAdapter(getHoursArrayAdapter());
        }
        ScheduleWheelView scheduleWheelView2 = this.minPicker;
        if (scheduleWheelView2 != null) {
            scheduleWheelView2.setAdapter(getMinsArrayAdapter());
        }
        ScheduleWheelView scheduleWheelView3 = this.offsetPicker;
        if (scheduleWheelView3 != null) {
            scheduleWheelView3.setAdapter(getOffsetAdapter());
        }
        ScheduleWheelView scheduleWheelView4 = this.hourPicker;
        if (scheduleWheelView4 != null) {
            scheduleWheelView4.setValueTextSize(22.0f);
        }
        ScheduleWheelView scheduleWheelView5 = this.hourPicker;
        if (scheduleWheelView5 != null) {
            scheduleWheelView5.setItemTextSize(22.0f);
        }
        ScheduleWheelView scheduleWheelView6 = this.minPicker;
        if (scheduleWheelView6 != null) {
            scheduleWheelView6.setValueTextSize(22.0f);
        }
        ScheduleWheelView scheduleWheelView7 = this.minPicker;
        if (scheduleWheelView7 != null) {
            scheduleWheelView7.setItemTextSize(22.0f);
        }
        ScheduleWheelView scheduleWheelView8 = this.offsetPicker;
        if (scheduleWheelView8 != null) {
            scheduleWheelView8.setValueTextSize(22.0f);
        }
        ScheduleWheelView scheduleWheelView9 = this.offsetPicker;
        if (scheduleWheelView9 != null) {
            scheduleWheelView9.setItemTextSize(22.0f);
        }
        ScheduleWheelView scheduleWheelView10 = this.hourPicker;
        if (scheduleWheelView10 != null) {
            scheduleWheelView10.setCyclic(true);
        }
        ScheduleWheelView scheduleWheelView11 = this.minPicker;
        if (scheduleWheelView11 != null) {
            scheduleWheelView11.setCyclic(true);
        }
        ScheduleWheelView scheduleWheelView12 = this.hourPicker;
        if (scheduleWheelView12 != null) {
            scheduleWheelView12.setCenterDrawable(ContextCompat.getDrawable(getContext(), h.time_picker_highlighted_bgd));
        }
        ScheduleWheelView scheduleWheelView13 = this.minPicker;
        if (scheduleWheelView13 != null) {
            scheduleWheelView13.setCenterDrawable(ContextCompat.getDrawable(getContext(), h.time_picker_highlighted_bgd));
        }
        ScheduleWheelView scheduleWheelView14 = this.offsetPicker;
        if (scheduleWheelView14 != null) {
            scheduleWheelView14.setCenterDrawable(ContextCompat.getDrawable(getContext(), h.time_picker_highlighted_bgd));
        }
        ScheduleWheelView scheduleWheelView15 = this.hourPicker;
        if (scheduleWheelView15 != null) {
            scheduleWheelView15.setDrawShadow(true);
        }
        ScheduleWheelView scheduleWheelView16 = this.minPicker;
        if (scheduleWheelView16 != null) {
            scheduleWheelView16.setDrawShadow(true);
        }
        ScheduleWheelView scheduleWheelView17 = this.offsetPicker;
        if (scheduleWheelView17 != null) {
            scheduleWheelView17.setDrawShadow(true);
        }
        int[] iArr = {-1996488705, -1996488705, -1996488705};
        ScheduleWheelView scheduleWheelView18 = this.hourPicker;
        if (scheduleWheelView18 != null) {
            scheduleWheelView18.setShadowColor(iArr[0], iArr[1], iArr[2]);
        }
        ScheduleWheelView scheduleWheelView19 = this.minPicker;
        if (scheduleWheelView19 != null) {
            scheduleWheelView19.setShadowColor(iArr[0], iArr[1], iArr[2]);
        }
        ScheduleWheelView scheduleWheelView20 = this.offsetPicker;
        if (scheduleWheelView20 != null) {
            scheduleWheelView20.setShadowColor(iArr[0], iArr[1], iArr[2]);
        }
        ScheduleWheelView scheduleWheelView21 = this.hourPicker;
        if (scheduleWheelView21 != null) {
            scheduleWheelView21.o(new a() { // from class: qe.c
                @Override // am.a
                public final void a6(ScheduleWheelView scheduleWheelView22, int i11, int i12) {
                    OffsetTimePickerViewTapoStyle.h(this.f87106a, scheduleWheelView22, i11, i12);
                }
            });
        }
        ScheduleWheelView scheduleWheelView22 = this.minPicker;
        if (scheduleWheelView22 != null) {
            scheduleWheelView22.o(new a() { // from class: qe.d
                @Override // am.a
                public final void a6(ScheduleWheelView scheduleWheelView23, int i11, int i12) {
                    OffsetTimePickerViewTapoStyle.i(this.f87107a, scheduleWheelView23, i11, i12);
                }
            });
        }
        k();
    }

    private final wd0.a<String> getHoursArrayAdapter() {
        String[] strArr = new String[6];
        for (int i11 = 0; i11 < 6; i11++) {
            p pVar = p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
            j.g(str, "format(format, *args)");
            strArr[i11] = String.valueOf(t.y(str, "", "", false, 4, null));
        }
        return new wd0.a<>(strArr);
    }

    private final wd0.a<String> getMinsArrayAdapter() {
        String[] strArr = new String[60];
        for (int i11 = 0; i11 < 60; i11++) {
            p pVar = p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
            j.g(str, "format(format, *args)");
            strArr[i11] = String.valueOf(t.y(str, "", "", false, 4, null));
        }
        return new wd0.a<>(strArr);
    }

    private final wd0.a<String> getOffsetAdapter() {
        return new wd0.a<>(new String[]{getResources().getString(u7.p.text_before), getResources().getString(u7.p.text_after)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(OffsetTimePickerViewTapoStyle this$0, ScheduleWheelView scheduleWheelView, int i11, int i12) {
        j.h(this$0, "this$0");
        ScheduleWheelView scheduleWheelView2 = this$0.offsetPicker;
        if (scheduleWheelView2 == null) {
            return;
        }
        scheduleWheelView2.setAdapter(this$0.getOffsetAdapter());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(OffsetTimePickerViewTapoStyle this$0, ScheduleWheelView scheduleWheelView, int i11, int i12) {
        j.h(this$0, "this$0");
        ScheduleWheelView scheduleWheelView2 = this$0.offsetPicker;
        if (scheduleWheelView2 == null) {
            return;
        }
        scheduleWheelView2.setAdapter(this$0.getOffsetAdapter());
    }

    private final void j() {
        if (this.isSupportOffset) {
            g();
        } else {
            f();
        }
    }

    private final void k() {
        int iAbs = Math.abs(this.totalOffsetMin) % 60;
        int iAbs2 = Math.abs(this.totalOffsetMin) / 60;
        ScheduleWheelView scheduleWheelView = this.hourPicker;
        if (scheduleWheelView != null) {
            scheduleWheelView.setCurrentItem(iAbs2);
        }
        ScheduleWheelView scheduleWheelView2 = this.minPicker;
        if (scheduleWheelView2 != null) {
            scheduleWheelView2.setCurrentItem(iAbs);
        }
        ScheduleWheelView scheduleWheelView3 = this.offsetPicker;
        if (scheduleWheelView3 == null) {
            return;
        }
        scheduleWheelView3.setCurrentItem(this.totalOffsetMin < 0 ? 0 : 1);
    }

    public View c(int i11) {
        Map<Integer, View> map = this.f15622k;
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

    public final void d(a aVar) {
        ScheduleWheelView scheduleWheelView = this.hourPicker;
        if (scheduleWheelView != null) {
            scheduleWheelView.o(aVar);
        }
        ScheduleWheelView scheduleWheelView2 = this.minPicker;
        if (scheduleWheelView2 != null) {
            scheduleWheelView2.o(aVar);
        }
        ScheduleWheelView scheduleWheelView3 = this.offsetPicker;
        if (scheduleWheelView3 != null) {
            scheduleWheelView3.o(aVar);
        }
    }

    public final void e(boolean z11, int i11, Schedule.TimeOption timeOption) {
        j.h(timeOption, "timeOption");
        this.isSupportOffset = z11;
        this.totalOffsetMin = i11;
        this.timeOption = timeOption;
        j();
    }

    public final int getOffsetMins() {
        ScheduleWheelView scheduleWheelView = this.offsetPicker;
        Integer numValueOf = scheduleWheelView != null ? Integer.valueOf(scheduleWheelView.getCurrentItem()) : null;
        ScheduleWheelView scheduleWheelView2 = this.hourPicker;
        if (scheduleWheelView2 != null) {
            int currentItem = scheduleWheelView2.getCurrentItem() * 60;
            ScheduleWheelView scheduleWheelView3 = this.minPicker;
            currentItem = (scheduleWheelView3 != null ? scheduleWheelView3.getCurrentItem() : 0) + currentItem;
        }
        return (numValueOf != null && numValueOf.intValue() == 0) ? -currentItem : currentItem;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.hourPicker = (ScheduleWheelView) c(i.timepicker_hour);
        this.minPicker = (ScheduleWheelView) c(i.timepicker_min);
        this.offsetPicker = (ScheduleWheelView) c(i.timepicker_offset);
        this.offsetLayout = (RelativeLayout) c(i.layout_offset);
        this.defaultImage = (ImageView) c(i.iv_default_image);
    }

    public final void setOffset(int i11) {
        this.totalOffsetMin = i11;
        k();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OffsetTimePickerViewTapoStyle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f15622k = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OffsetTimePickerViewTapoStyle(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f15622k = new LinkedHashMap();
    }
}
