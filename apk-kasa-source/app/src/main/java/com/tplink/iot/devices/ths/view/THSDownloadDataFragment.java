package com.tplink.iot.devices.ths.view;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.cloud.bean.thing.params.ThingHistoryDataReportParams;
import com.tplink.iot.databinding.FragmentThsDownloadDataBinding;
import com.tplink.iot.devices.ths.viewmodel.THSHistoryDataViewModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.iot.widget.calendarView.Calendar;
import com.tplink.iot.widget.calendarView.CalendarView;
import com.tplink.iot.widget.ths.THSCalendarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: THSDownloadDataFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0011\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001fB\u0007¢\u0006\u0004\bc\u0010dJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\u001a\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\u0012\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0013H\u0016J\f\u0010\u001e\u001a\u00020\u0004*\u00020\u0002H\u0016J\b\u0010\u001f\u001a\u00020\u0004H\u0016J\b\u0010 \u001a\u00020\u0004H\u0016J\u0006\u0010\"\u001a\u00020!J\u0006\u0010#\u001a\u00020\u0004R\u001b\u0010)\u001a\u00020$8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R$\u00100\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0017\u00106\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\"\u0010=\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010A\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00108\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R\"\u0010E\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u00108\u001a\u0004\bC\u0010:\"\u0004\bD\u0010<R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\n0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\n0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\n0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010HR\u001b\u0010O\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010&\u001a\u0004\bN\u0010-R\u001b\u0010R\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010&\u001a\u0004\bQ\u0010-R\u001b\u0010U\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010&\u001a\u0004\bT\u0010-R\u0016\u0010W\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u00108R\u0016\u0010Y\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010+R\u001b\u0010^\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010&\u001a\u0004\b\\\u0010]R\u0018\u0010a\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010`¨\u0006g"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSDownloadDataFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentThsDownloadDataBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "je", "de", "re", "Lcom/tplink/iot/widget/calendarView/Calendar;", "calendar", "", "Ed", "yd", "Ad", "Dd", "ud", "me", "fe", "initView", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "", "getLayoutId", "v", "onClick", "pe", "Cd", "dismiss", "Lcom/tplink/iot/cloud/bean/thing/params/ThingHistoryDataReportParams;", "td", "ne", "Lcom/tplink/iot/devices/ths/viewmodel/THSHistoryDataViewModel;", "g", "Lpf0/f;", "Gd", "()Lcom/tplink/iot/devices/ths/viewmodel/THSHistoryDataViewModel;", "mViewModel", "i", "Ljava/lang/String;", "getDeviceIdMD5", "()Ljava/lang/String;", "setDeviceIdMD5", "(Ljava/lang/String;)V", "deviceIdMD5", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "k", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "getGlobalLayoutListener", "()Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "globalLayoutListener", "o", "I", "getFoldSoftInputHeight", "()I", "setFoldSoftInputHeight", "(I)V", "foldSoftInputHeight", "p", "getExpandSoftInputHeight", "setExpandSoftInputHeight", "expandSoftInputHeight", "q", "getSoftInputHeight", "setSoftInputHeight", "softInputHeight", "", "r", "[Ljava/lang/String;", "numOfMinuteArray", "s", "numOfHourArray", "numOfDayArray", "w", "Wd", "unitMinute", "x", "Sd", "unitHour", "y", "Od", "unitDay", "z", "numOfInterval", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "unitOfInterval", "Ljava/util/Calendar;", "B", "Ld", "()Ljava/util/Calendar;", "todayCalendar", "H", "Lcom/tplink/iot/widget/calendarView/Calendar;", "startCalendar", "endCalendar", "<init>", "()V", "M", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class THSDownloadDataFragment extends BaseBottomSheetFragment<FragmentThsDownloadDataBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private String unitOfInterval;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final pf0.f todayCalendar;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private Calendar startCalendar;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private Calendar endCalendar;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int foldSoftInputHeight;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int expandSoftInputHeight;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int softInputHeight;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final String[] numOfMinuteArray;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final String[] numOfHourArray;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final String[] numOfDayArray;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f unitMinute;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f unitHour;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f unitDay;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private int numOfInterval;
    public Map<Integer, View> L = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(THSHistoryDataViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.devices.ths.view.THSDownloadDataFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.devices.ths.view.THSDownloadDataFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tplink.iot.devices.ths.view.v
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            THSDownloadDataFragment.ce(this.f41549a);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.devices.ths.view.THSDownloadDataFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: THSDownloadDataFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSDownloadDataFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/devices/ths/view/THSDownloadDataFragment;", "a", "", "CODE_EXPORT_DATA_SUCCESS", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final THSDownloadDataFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            THSDownloadDataFragment tHSDownloadDataFragment = new THSDownloadDataFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            tHSDownloadDataFragment.setArguments(bundle);
            return tHSDownloadDataFragment;
        }

        private Companion() {
        }
    }

    public THSDownloadDataFragment() {
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{1}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{15}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        String str3 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{30}, 1));
        kotlin.jvm.internal.j.g(str3, "format(format, *args)");
        this.numOfMinuteArray = new String[]{str, str2, str3};
        String str4 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{1}, 1));
        kotlin.jvm.internal.j.g(str4, "format(format, *args)");
        String str5 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{6}, 1));
        kotlin.jvm.internal.j.g(str5, "format(format, *args)");
        String str6 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{12}, 1));
        kotlin.jvm.internal.j.g(str6, "format(format, *args)");
        this.numOfHourArray = new String[]{str4, str5, str6};
        String str7 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{1}, 1));
        kotlin.jvm.internal.j.g(str7, "format(format, *args)");
        this.numOfDayArray = new String[]{str7};
        this.unitMinute = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.ths.view.THSDownloadDataFragment$unitMinute$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                return this.this$0.getString(R.string.plug_time_unit_min);
            }
        });
        this.unitHour = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.ths.view.THSDownloadDataFragment$unitHour$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                return this.this$0.getString(R.string.common_hr);
            }
        });
        this.unitDay = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.ths.view.THSDownloadDataFragment$unitDay$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                return this.this$0.getString(R.string.common_day_abbreviation);
            }
        });
        this.numOfInterval = 15;
        this.unitOfInterval = "";
        this.todayCalendar = kotlin.b.b(new yf0.a<java.util.Calendar>() { // from class: com.tplink.iot.devices.ths.view.THSDownloadDataFragment$todayCalendar$2
            {
                super(0);
            }

            @Override // yf0.a
            public final java.util.Calendar invoke() {
                java.util.Calendar calendar = java.util.Calendar.getInstance(com.tplink.libbaseui.base.utils.z.d(this.this$0.Gd().getDeviceRegion()));
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                return calendar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ad() {
        TextView textView = getMBinding().L;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvSelectDateWarning");
        textView.setVisibility(this.startCalendar == null || this.endCalendar == null ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd() {
        FragmentThsDownloadDataBinding mBinding = getMBinding();
        mBinding.f35869q.setVisibility(8);
        mBinding.f35867o.setVisibility(0);
        mBinding.f35858a.setText(R.string.common_ok);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String Ed(Calendar calendar) {
        if (n00.a.d(getContext())) {
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format("%d%s%d%s%d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.getDay()), "-", Integer.valueOf(calendar.getMonth()), "-", Integer.valueOf(calendar.getYear())}, 5));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            return str;
        }
        kotlin.jvm.internal.p pVar2 = kotlin.jvm.internal.p.f81172a;
        String str2 = String.format("%d%s%d%s%d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.getYear()), "-", Integer.valueOf(calendar.getMonth()), "-", Integer.valueOf(calendar.getDay())}, 5));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        return str2;
    }

    private final java.util.Calendar Ld() {
        Object value = this.todayCalendar.getValue();
        kotlin.jvm.internal.j.g(value, "<get-todayCalendar>(...)");
        return (java.util.Calendar) value;
    }

    private final String Od() {
        return (String) this.unitDay.getValue();
    }

    private final String Sd() {
        return (String) this.unitHour.getValue();
    }

    private final String Wd() {
        return (String) this.unitMinute.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(THSDownloadDataFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ud();
    }

    private final void de() {
        FragmentThsDownloadDataBinding mBinding = getMBinding();
        mBinding.f35874x.setOnCalendarSelectListener(new b(mBinding, this));
        mBinding.f35862e.setOnCalendarSelectListener(new c(mBinding, this));
        THSCalendarView tHSCalendarView = mBinding.f35874x;
        TimeZone timeZoneD = com.tplink.libbaseui.base.utils.z.d(Gd().getDeviceRegion());
        kotlin.jvm.internal.j.g(timeZoneD, "getDeviceTimeZone(mViewModel.deviceRegion)");
        tHSCalendarView.setTimeZone(timeZoneD);
        THSCalendarView tHSCalendarView2 = mBinding.f35862e;
        TimeZone timeZoneD2 = com.tplink.libbaseui.base.utils.z.d(Gd().getDeviceRegion());
        kotlin.jvm.internal.j.g(timeZoneD2, "getDeviceTimeZone(mViewModel.deviceRegion)");
        tHSCalendarView2.setTimeZone(timeZoneD2);
    }

    private final void fe() {
        if (this.endCalendar == null) {
            Calendar calendar = new Calendar();
            this.endCalendar = calendar;
            int i11 = Ld().get(1);
            int i12 = Ld().get(2) + 1;
            int i13 = Ld().get(5);
            calendar.setYear(i11);
            calendar.setMonth(i12);
            calendar.setDay(i13);
        }
    }

    private final void je() {
        String[] strArr = {Wd(), Sd(), Od()};
        final FragmentThsDownloadDataBinding mBinding = getMBinding();
        mBinding.f35870r.S(this.numOfMinuteArray);
        mBinding.f35870r.setValue(1);
        mBinding.P.S(strArr);
        mBinding.P.setOnValueChangeListenerInScrolling(new NumberPickerView.e() { // from class: com.tplink.iot.devices.ths.view.x
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
            public final void ag(NumberPickerView numberPickerView, int i11, int i12) {
                THSDownloadDataFragment.le(mBinding, this, numberPickerView, i11, i12);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(FragmentThsDownloadDataBinding this_apply, THSDownloadDataFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i12 == 0) {
            this_apply.f35870r.S(this$0.numOfMinuteArray);
        } else if (i12 != 1) {
            this_apply.f35870r.S(this$0.numOfDayArray);
        } else {
            this_apply.f35870r.S(this$0.numOfHourArray);
        }
    }

    private final void me() {
        if (this.startCalendar == null) {
            Calendar calendar = new Calendar();
            this.startCalendar = calendar;
            int i11 = Ld().get(1);
            int i12 = Ld().get(2) + 1;
            int i13 = Ld().get(5);
            calendar.setYear(i11);
            calendar.setMonth(i12);
            calendar.setDay(i13);
        }
    }

    private final void re() {
        MutableLiveData<p20.a<Integer>> mutableLiveDataI = Gd().I();
        final yf0.l<p20.a<Integer>, pf0.j> lVar = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSDownloadDataFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                Integer numA = aVar.a();
                if (numA != null) {
                    THSDownloadDataFragment tHSDownloadDataFragment = this.this$0;
                    com.tplink.libbaseui.base.utils.f0.j();
                    if (numA.intValue() == 0) {
                        tHSDownloadDataFragment.Dd();
                    } else {
                        com.tplink.libbaseui.base.utils.f0.A(tHSDownloadDataFragment.requireActivity(), R.string.common_operation_failed);
                    }
                }
            }
        };
        mutableLiveDataI.observe(this, new Observer() { // from class: com.tplink.iot.devices.ths.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSDownloadDataFragment.ve(lVar, obj);
            }
        });
    }

    private final void ud() {
        Rect rect = new Rect();
        getMBinding().getRoot().getWindowVisibleDisplayFrame(rect);
        if (this.softInputHeight != 0) {
            if (rect.bottom == this.foldSoftInputHeight) {
                getMBinding().f35863f.setTranslationY(0.0f);
                return;
            } else {
                getMBinding().f35863f.setTranslationY(0.0f - this.softInputHeight);
                return;
            }
        }
        int i11 = this.foldSoftInputHeight;
        if (i11 == 0) {
            this.foldSoftInputHeight = rect.bottom;
            return;
        }
        int i12 = rect.bottom;
        if (i11 == i12 || this.expandSoftInputHeight != 0) {
            return;
        }
        this.expandSoftInputHeight = i12;
        if (i11 < i12) {
            this.softInputHeight = i12;
            this.expandSoftInputHeight = i11;
            this.foldSoftInputHeight = i12;
        }
        this.softInputHeight = Math.abs(this.foldSoftInputHeight - this.expandSoftInputHeight);
        getMBinding().f35863f.setTranslationY(0.0f - this.softInputHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void yd() {
        /*
            r4 = this;
            androidx.databinding.ViewDataBinding r0 = r4.getMBinding()
            com.tplink.iot.databinding.FragmentThsDownloadDataBinding r0 = (com.tplink.iot.databinding.FragmentThsDownloadDataBinding) r0
            android.widget.Button r0 = r0.f35858a
            androidx.databinding.ViewDataBinding r1 = r4.getMBinding()
            com.tplink.iot.databinding.FragmentThsDownloadDataBinding r1 = (com.tplink.iot.databinding.FragmentThsDownloadDataBinding) r1
            com.tplink.libbaseui.base.widget.DrawableEditText r1 = r1.f35861d
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            boolean r1 = ac0.b.c(r1)
            if (r1 == 0) goto L42
            com.tplink.iot.widget.calendarView.Calendar r1 = r4.startCalendar
            if (r1 == 0) goto L42
            com.tplink.iot.widget.calendarView.Calendar r1 = r4.endCalendar
            if (r1 == 0) goto L42
            kotlin.jvm.internal.j.e(r1)
            com.tplink.iot.widget.calendarView.Calendar r2 = r4.startCalendar
            kotlin.jvm.internal.j.e(r2)
            com.tplink.iot.devices.ths.viewmodel.THSHistoryDataViewModel r3 = r4.Gd()
            java.lang.String r3 = r3.getDeviceRegion()
            java.util.TimeZone r3 = com.tplink.libbaseui.base.utils.z.d(r3)
            int r1 = r1.differ(r2, r3)
            if (r1 < 0) goto L42
            r1 = 1
            goto L43
        L42:
            r1 = 0
        L43:
            r0.setEnabled(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.ths.view.THSDownloadDataFragment.yd():void");
    }

    public void Cd() {
        THSHistoryDataViewModel.w(Gd(), td(), null, 2, null);
    }

    public THSHistoryDataViewModel Gd() {
        return (THSHistoryDataViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        getMBinding().getRoot().getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
        super.dismiss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_ths_download_data;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).noDim(false).topRoundCorner(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        Bundle arguments = getArguments();
        this.deviceIdMD5 = arguments != null ? arguments.getString("device_id_md5", "") : null;
        FragmentThsDownloadDataBinding mBinding = getMBinding();
        mBinding.d(this);
        mBinding.f35861d.setText(z70.a.a().toString());
        mBinding.f35861d.f(new d(mBinding));
        mBinding.getRoot().getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
        String unitMinute = Wd();
        kotlin.jvm.internal.j.g(unitMinute, "unitMinute");
        this.unitOfInterval = unitMinute;
        TextView textView = mBinding.H;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format("%d%s", Arrays.copyOf(new Object[]{Integer.valueOf(this.numOfInterval), this.unitOfInterval}, 2));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        textView.setText(str);
        je();
        de();
        if (com.tplink.libbaseui.base.core.m.i()) {
            ImageView imageView = getMBinding().f35866k;
            imageView.setImageResource(R.drawable.ic_export_success);
            imageView.setBackgroundResource(R.drawable.ic_export_success_background);
        }
    }

    public final void ne() {
        getMBinding().f35875y.setText(getString(R.string.set_time));
        getMBinding().f35876z.setText(getString(R.string.set_time));
        this.startCalendar = null;
        this.endCalendar = null;
        yd();
        Ad();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            dismiss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_bottom) {
            if (getMBinding().f35867o.getVisibility() == 0) {
                uo.x.i(this.deviceIdMD5);
                dismiss();
                return;
            } else {
                com.tplink.libbaseui.base.utils.f0.w(requireActivity());
                Cd();
                return;
            }
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.rl_time_interval) {
            if (numValueOf != null && numValueOf.intValue() == R.id.rl_date_start) {
                FragmentThsDownloadDataBinding mBinding = getMBinding();
                if (mBinding.f35874x.getVisibility() == 8) {
                    mBinding.f35874x.n(this.startCalendar);
                    mBinding.f35874x.setVisibility(0);
                } else {
                    me();
                    mBinding.f35874x.setVisibility(8);
                    mBinding.f35875y.setText(Ed(mBinding.f35874x.getSelectedCalendar()));
                }
                Ad();
                yd();
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == R.id.rl_date_end) {
                FragmentThsDownloadDataBinding mBinding2 = getMBinding();
                if (mBinding2.f35862e.getVisibility() == 8) {
                    mBinding2.f35862e.n(this.endCalendar);
                    mBinding2.f35862e.setVisibility(0);
                } else {
                    fe();
                    mBinding2.f35862e.setVisibility(8);
                    mBinding2.f35876z.setText(Ed(mBinding2.f35862e.getSelectedCalendar()));
                }
                Ad();
                yd();
                return;
            }
            return;
        }
        FragmentThsDownloadDataBinding mBinding3 = getMBinding();
        if (mBinding3.f35864g.getVisibility() == 8) {
            mBinding3.f35864g.setVisibility(0);
            NumberPickerView numberPickerView = mBinding3.f35870r;
            int i11 = this.numOfInterval;
            numberPickerView.setValue(i11 != 1 ? (i11 == 6 || i11 == 15) ? 1 : 2 : 0);
            NumberPickerView numberPickerView2 = mBinding3.P;
            String str = this.unitOfInterval;
            numberPickerView2.setValue(kotlin.jvm.internal.j.c(str, Wd()) ? 0 : kotlin.jvm.internal.j.c(str, Sd()) ? 1 : 2);
            return;
        }
        String contentByCurrValue = mBinding3.f35870r.getContentByCurrValue();
        kotlin.jvm.internal.j.g(contentByCurrValue, "numberPicker.contentByCurrValue");
        this.numOfInterval = Integer.parseInt(contentByCurrValue);
        String contentByCurrValue2 = mBinding3.P.getContentByCurrValue();
        kotlin.jvm.internal.j.g(contentByCurrValue2, "unitPicker.contentByCurrValue");
        this.unitOfInterval = contentByCurrValue2;
        TextView textView = mBinding3.H;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String contentByCurrValue3 = mBinding3.f35870r.getContentByCurrValue();
        kotlin.jvm.internal.j.g(contentByCurrValue3, "numberPicker.contentByCurrValue");
        String str2 = String.format("%d%s", Arrays.copyOf(new Object[]{Integer.valueOf(Integer.parseInt(contentByCurrValue3)), mBinding3.P.getContentByCurrValue()}, 2));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        textView.setText(str2);
        mBinding3.f35864g.setVisibility(8);
        if (this.numOfInterval != 1 || !kotlin.jvm.internal.j.c(this.unitOfInterval, Wd())) {
            mBinding3.I.setVisibility(8);
            pe(mBinding3);
            return;
        }
        mBinding3.I.setVisibility(0);
        THSCalendarView.Range mRange = mBinding3.f35874x.getMRange();
        THSCalendarView.Range range = THSCalendarView.Range.ONE_MONTH;
        if (mRange != range) {
            ne();
        }
        THSCalendarView startCalendarView = mBinding3.f35874x;
        kotlin.jvm.internal.j.g(startCalendarView, "startCalendarView");
        THSCalendarView.setCalendarRangeMode$default(startCalendarView, range, false, 2, null);
        THSCalendarView endCalendarView = mBinding3.f35862e;
        kotlin.jvm.internal.j.g(endCalendarView, "endCalendarView");
        THSCalendarView.setCalendarRangeMode$default(endCalendarView, range, false, 2, null);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        re();
    }

    public void pe(FragmentThsDownloadDataBinding fragmentThsDownloadDataBinding) {
        kotlin.jvm.internal.j.h(fragmentThsDownloadDataBinding, "<this>");
        THSCalendarView.Range mRange = fragmentThsDownloadDataBinding.f35874x.getMRange();
        THSCalendarView.Range range = THSCalendarView.Range.TWO_YEAR;
        if (mRange != range) {
            ne();
        }
        THSCalendarView startCalendarView = fragmentThsDownloadDataBinding.f35874x;
        kotlin.jvm.internal.j.g(startCalendarView, "startCalendarView");
        THSCalendarView.setCalendarRangeMode$default(startCalendarView, range, false, 2, null);
        THSCalendarView endCalendarView = fragmentThsDownloadDataBinding.f35862e;
        kotlin.jvm.internal.j.g(endCalendarView, "endCalendarView");
        THSCalendarView.setCalendarRangeMode$default(endCalendarView, range, false, 2, null);
    }

    public final ThingHistoryDataReportParams td() {
        long timeInMillis;
        long timeInMillis2;
        java.util.Calendar calendar = java.util.Calendar.getInstance(com.tplink.libbaseui.base.utils.z.d(Gd().getDeviceRegion()));
        int i11 = this.numOfInterval;
        String str = this.unitOfInterval;
        int i12 = i11 * (kotlin.jvm.internal.j.c(str, Wd()) ? 60 : kotlin.jvm.internal.j.c(str, Sd()) ? 3600 : 86400);
        Calendar calendar2 = this.startCalendar;
        if (calendar2 != null) {
            calendar.set(calendar2.getYear(), calendar2.getMonth() - 1, calendar2.getDay());
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            timeInMillis = calendar.getTimeInMillis() / ((long) 1000);
        } else {
            timeInMillis = 0;
        }
        Calendar calendar3 = this.endCalendar;
        if (calendar3 != null) {
            calendar.set(calendar3.getYear(), calendar3.getMonth() - 1, calendar3.getDay());
            calendar.set(11, 23);
            calendar.set(12, 59);
            calendar.set(13, 59);
            timeInMillis2 = (calendar.getTimeInMillis() / ((long) 1000)) + 1;
        } else {
            timeInMillis2 = 0;
        }
        return new ThingHistoryDataReportParams(getMBinding().f35861d.getText().toString(), g80.t.d(), timeInMillis, timeInMillis2, i12);
    }

    /* JADX INFO: compiled from: THSDownloadDataFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/devices/ths/view/THSDownloadDataFragment$b", "Lcom/tplink/iot/widget/calendarView/CalendarView$m;", "Lcom/tplink/iot/widget/calendarView/Calendar;", "calendar", "Lpf0/j;", "a", "", "isClick", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements CalendarView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentThsDownloadDataBinding f41333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ THSDownloadDataFragment f41334b;

        b(FragmentThsDownloadDataBinding fragmentThsDownloadDataBinding, THSDownloadDataFragment tHSDownloadDataFragment) {
            this.f41333a = fragmentThsDownloadDataBinding;
            this.f41334b = tHSDownloadDataFragment;
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.m
        public void b(Calendar calendar, boolean z11) {
            kotlin.jvm.internal.j.h(calendar, "calendar");
            if (z11) {
                this.f41333a.f35875y.setText(this.f41334b.Ed(calendar));
                this.f41334b.startCalendar = calendar;
                this.f41334b.Ad();
                this.f41334b.yd();
            }
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.m
        public void a(Calendar calendar) {
        }
    }

    /* JADX INFO: compiled from: THSDownloadDataFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/devices/ths/view/THSDownloadDataFragment$c", "Lcom/tplink/iot/widget/calendarView/CalendarView$m;", "Lcom/tplink/iot/widget/calendarView/Calendar;", "calendar", "Lpf0/j;", "a", "", "isClick", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements CalendarView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentThsDownloadDataBinding f41335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ THSDownloadDataFragment f41336b;

        c(FragmentThsDownloadDataBinding fragmentThsDownloadDataBinding, THSDownloadDataFragment tHSDownloadDataFragment) {
            this.f41335a = fragmentThsDownloadDataBinding;
            this.f41336b = tHSDownloadDataFragment;
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.m
        public void b(Calendar calendar, boolean z11) {
            kotlin.jvm.internal.j.h(calendar, "calendar");
            if (z11) {
                this.f41335a.f35876z.setText(this.f41336b.Ed(calendar));
                this.f41336b.endCalendar = calendar;
                this.f41336b.Ad();
                this.f41336b.yd();
            }
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.m
        public void a(Calendar calendar) {
        }
    }

    /* JADX INFO: compiled from: THSDownloadDataFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/devices/ths/view/THSDownloadDataFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FragmentThsDownloadDataBinding f41338b;

        d(FragmentThsDownloadDataBinding fragmentThsDownloadDataBinding) {
            this.f41338b = fragmentThsDownloadDataBinding;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            THSDownloadDataFragment.this.yd();
            if (ac0.b.c(String.valueOf(editable))) {
                this.f41338b.f35861d.setErrorText("");
            } else {
                this.f41338b.f35861d.setErrorText(R.string.required);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
