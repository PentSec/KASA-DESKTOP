package com.tplink.iot.kasadevices.kasatrv.view;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.FragmentKe110HistoryDataDayBinding;
import com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityLineChartView;
import com.tplink.iot.kasadevices.kasatrv.view.dialog.Past30CalendarDialogFragment;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110HistoryDataViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import es.DayHistoryDataLocal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.rx2.RxAwaitKt;

/* JADX INFO: compiled from: KasaTRVKe110DayHistoryDataFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001&B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\u0012\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016R\u001b\u0010\u0015\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R#\u0010\u001e\u001a\n \u001a*\u0004\u0018\u00010\u00160\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVKe110DayHistoryDataFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKe110HistoryDataDayBinding;", "Landroid/view/View$OnClickListener;", "", "ud", "Lpf0/j;", "td", "Ed", "", "getLayoutId", "Zc", "Landroid/view/View;", "v", "onClick", "initView", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel;", "i", "Lpf0/f;", "yd", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel;", "mViewModel", "Ljava/util/Calendar;", "k", "Ljava/util/Calendar;", "currentCalendar", "kotlin.jvm.PlatformType", "o", "Ad", "()Ljava/util/Calendar;", "todayCalendar", "Ljava/text/SimpleDateFormat;", "p", "Ljava/text/SimpleDateFormat;", "dateFormat", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVKe110DayHistoryDataFragment extends IoTMVVMBaseFragment<FragmentKe110HistoryDataDayBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Calendar currentCalendar;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f43295q = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(Ke110HistoryDataViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DayHistoryDataFragment$special$$inlined$activityViewModels$default$1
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
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DayHistoryDataFragment$special$$inlined$activityViewModels$default$2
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

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f todayCalendar = kotlin.b.b(new yf0.a<Calendar>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DayHistoryDataFragment$todayCalendar$2
        {
            super(0);
        }

        @Override // yf0.a
        public final Calendar invoke() {
            return Calendar.getInstance(com.tplink.libbaseui.base.utils.z.d(this.this$0.yd().getDeviceRegion()));
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, MMM dd", Locale.getDefault());

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DayHistoryDataFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVKe110DayHistoryDataFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVKe110DayHistoryDataFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVKe110DayHistoryDataFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final KasaTRVKe110DayHistoryDataFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            KasaTRVKe110DayHistoryDataFragment kasaTRVKe110DayHistoryDataFragment = new KasaTRVKe110DayHistoryDataFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            kasaTRVKe110DayHistoryDataFragment.setArguments(bundle);
            return kasaTRVKe110DayHistoryDataFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Calendar Ad() {
        return (Calendar) this.todayCalendar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ed() {
        TextViewPlus textViewPlus = getMBinding().f33408g;
        SimpleDateFormat simpleDateFormat = this.dateFormat;
        Calendar calendar = this.currentCalendar;
        Calendar calendar2 = null;
        if (calendar == null) {
            kotlin.jvm.internal.j.y("currentCalendar");
            calendar = null;
        }
        textViewPlus.setText(simpleDateFormat.format(calendar.getTime()));
        ImageView imageView = getMBinding().f33405d;
        Calendar calendar3 = this.currentCalendar;
        if (calendar3 == null) {
            kotlin.jvm.internal.j.y("currentCalendar");
            calendar3 = null;
        }
        imageView.setImageResource(es.n.l(calendar3) ? R.drawable.ic_right_gray_arrow : R.drawable.ic_right_green_arrow);
        ImageView imageView2 = getMBinding().f33406e;
        Calendar calendar4 = this.currentCalendar;
        if (calendar4 == null) {
            kotlin.jvm.internal.j.y("currentCalendar");
        } else {
            calendar2 = calendar4;
        }
        imageView2.setImageResource(es.n.k(calendar2) ? R.drawable.ic_trv_left_gray_arrow : R.drawable.ic_left_green_arrow);
    }

    private final void td() {
        getMBinding().f33407f.c();
        getMBinding().f33404c.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ud() {
        String tempUnit;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(getMDeviceIdMD5());
        Object localIoTDevice = baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getLocalIoTDevice() : null;
        IoTSubDevice value = yd().L().getValue();
        if (value == null || (tempUnit = value.getTempUnit()) == null) {
            tempUnit = localIoTDevice instanceof IoTSubDevice ? ((IoTSubDevice) localIoTDevice).getTempUnit() : EnumTemperatureUnit.CELSIUS.getValue();
        }
        return kotlin.jvm.internal.j.c(tempUnit, EnumTemperatureUnit.CELSIUS.getValue());
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        Calendar todayCalendar = Ad();
        kotlin.jvm.internal.j.g(todayCalendar, "todayCalendar");
        this.currentCalendar = todayCalendar;
        LiveData<Calendar> liveDataX = yd().X();
        final yf0.l<Calendar, pf0.j> lVar = new yf0.l<Calendar, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DayHistoryDataFragment$subscribeToViewModel$1

            /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DayHistoryDataFragment$subscribeToViewModel$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: KasaTRVKe110DayHistoryDataFragment.kt */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            @kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DayHistoryDataFragment$subscribeToViewModel$1$1", f = "KasaTRVKe110DayHistoryDataFragment.kt", l = {65}, m = "invokeSuspend")
            static final class AnonymousClass1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
                final /* synthetic */ Calendar $it;
                int label;
                final /* synthetic */ KasaTRVKe110DayHistoryDataFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(KasaTRVKe110DayHistoryDataFragment kasaTRVKe110DayHistoryDataFragment, Calendar calendar, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
                    super(2, cVar);
                    this.this$0 = kasaTRVKe110DayHistoryDataFragment;
                    this.$it = calendar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
                    return new AnonymousClass1(this.this$0, this.$it, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objD = kotlin.coroutines.intrinsics.b.d();
                    int i11 = this.label;
                    try {
                        if (i11 == 0) {
                            pf0.g.b(obj);
                            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
                            com.tplink.iot.Utils.extension.l.x(fragmentActivityRequireActivity, null, 1, null);
                            Ke110HistoryDataViewModel ke110HistoryDataViewModelYd = this.this$0.yd();
                            Calendar it = this.$it;
                            kotlin.jvm.internal.j.g(it, "it");
                            Calendar todayCalendar = this.this$0.Ad();
                            kotlin.jvm.internal.j.g(todayCalendar, "todayCalendar");
                            ze0.a aVarZ = ke110HistoryDataViewModelYd.Z(es.n.a(it, todayCalendar));
                            this.label = 1;
                            if (RxAwaitKt.a(aVarZ, this) == objD) {
                                return objD;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            pf0.g.b(obj);
                        }
                        com.tplink.iot.Utils.extension.l.j();
                    } catch (Exception unused) {
                        this.this$0.yd().i0();
                        FragmentActivity fragmentActivityRequireActivity2 = this.this$0.requireActivity();
                        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity2, "requireActivity()");
                        com.tplink.iot.Utils.extension.l.l(fragmentActivityRequireActivity2, null, 1, null);
                    }
                    return pf0.j.f86523a;
                }

                @Override // yf0.p
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
                    return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Calendar calendar) {
                invoke2(calendar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Calendar it) {
                Calendar calendar = this.this$0.currentCalendar;
                if (calendar == null) {
                    kotlin.jvm.internal.j.y("currentCalendar");
                    calendar = null;
                }
                if (!com.tplink.common.c.g(calendar, it)) {
                    kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this.this$0), null, null, new AnonymousClass1(this.this$0, it, null), 3, null);
                }
                KasaTRVKe110DayHistoryDataFragment kasaTRVKe110DayHistoryDataFragment = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVKe110DayHistoryDataFragment.currentCalendar = it;
                this.this$0.Ed();
            }
        };
        liveDataX.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.n0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DayHistoryDataFragment.Cd(lVar, obj);
            }
        });
        MutableLiveData<DayHistoryDataLocal> mutableLiveDataY = yd().Y();
        final yf0.l<DayHistoryDataLocal, pf0.j> lVar2 = new yf0.l<DayHistoryDataLocal, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DayHistoryDataFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DayHistoryDataLocal dayHistoryDataLocal) {
                invoke2(dayHistoryDataLocal);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DayHistoryDataLocal it) {
                TempHumidityLineChartView tempHumidityLineChartView = this.this$0.getMBinding().f33407f;
                kotlin.jvm.internal.j.g(it, "it");
                boolean zUd = this.this$0.ud();
                Calendar calendar = this.this$0.currentCalendar;
                Calendar calendar2 = null;
                if (calendar == null) {
                    kotlin.jvm.internal.j.y("currentCalendar");
                    calendar = null;
                }
                tempHumidityLineChartView.N(it, zUd, calendar);
                TempHumidityLineChartView tempHumidityLineChartView2 = this.this$0.getMBinding().f33404c;
                Calendar calendar3 = this.this$0.currentCalendar;
                if (calendar3 == null) {
                    kotlin.jvm.internal.j.y("currentCalendar");
                } else {
                    calendar2 = calendar3;
                }
                tempHumidityLineChartView2.M(it, calendar2);
                TextViewPlus textViewPlus = this.this$0.getMBinding().f33409i;
                kotlin.jvm.internal.j.g(textViewPlus, "mBinding.tvHideTargetTemp");
                if (textViewPlus.getVisibility() == 0) {
                    this.this$0.getMBinding().f33407f.L();
                }
            }
        };
        mutableLiveDataY.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.o0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DayHistoryDataFragment.Dd(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f43295q.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_ke110_history_data_day;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        getMBinding().d(this);
        TimeZone it = com.tplink.libbaseui.base.utils.z.d(yd().getDeviceRegion());
        TempHumidityLineChartView tempHumidityLineChartView = getMBinding().f33407f;
        kotlin.jvm.internal.j.g(it, "it");
        tempHumidityLineChartView.o(it);
        getMBinding().f33404c.o(it);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Calendar calendar = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.previous_iv) {
            Calendar calendar2 = this.currentCalendar;
            if (calendar2 == null) {
                kotlin.jvm.internal.j.y("currentCalendar");
            } else {
                calendar = calendar2;
            }
            if (es.n.k(calendar)) {
                return;
            }
            td();
            yd().p0();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_date) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                Past30CalendarDialogFragment.Companion companion = Past30CalendarDialogFragment.INSTANCE;
                Calendar calendar3 = this.currentCalendar;
                if (calendar3 == null) {
                    kotlin.jvm.internal.j.y("currentCalendar");
                } else {
                    calendar = calendar3;
                }
                Past30CalendarDialogFragment past30CalendarDialogFragmentA = companion.a(calendar);
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                kotlin.jvm.internal.j.g(supportFragmentManager, "it.supportFragmentManager");
                past30CalendarDialogFragmentA.showSingle(supportFragmentManager);
                td();
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.next_iv) {
            Calendar calendar4 = this.currentCalendar;
            if (calendar4 == null) {
                kotlin.jvm.internal.j.y("currentCalendar");
            } else {
                calendar = calendar4;
            }
            if (es.n.l(calendar)) {
                return;
            }
            td();
            yd().o0();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_show_target_temp) {
            getMBinding().f33407f.L();
            getMBinding().f33409i.setVisibility(0);
            getMBinding().f33410k.setVisibility(8);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_hide_target_temp) {
            getMBinding().f33407f.E();
            getMBinding().f33410k.setVisibility(0);
            getMBinding().f33409i.setVisibility(8);
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final Ke110HistoryDataViewModel yd() {
        return (Ke110HistoryDataViewModel) this.mViewModel.getValue();
    }
}
