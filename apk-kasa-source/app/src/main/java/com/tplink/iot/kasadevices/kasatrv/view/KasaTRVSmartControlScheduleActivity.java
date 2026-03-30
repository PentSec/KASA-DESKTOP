package com.tplink.iot.kasadevices.kasatrv.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.google.android.exoplayer2.PlaybackException;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.cloud.bean.thing.result.GetScheduleRulesRequestParams;
import com.tplink.iot.cloud.bean.thing.result.Schedule;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.iot.databinding.ActivityKasaTrvSmartControlScheduleBinding;
import com.tplink.iot.kasadevices.kasatrv.adapter.RuleClockPagerAdapter;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110CopyScheduleActivity;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVSmartControlScheduleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00017B\u0007¢\u0006\u0004\b4\u00105J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\"\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004J\u0012\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0017J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0018\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002J\u0012\u0010 \u001a\u00020\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010!\u001a\u00020\u0006H\u0002J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002J\u0010\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0002R\u0018\u0010*\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00068"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSmartControlScheduleActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvSmartControlScheduleBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initView", "initData", "loadData", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "setupDataBinding", "subscribeToViewModel", FirebaseAnalytics.Param.INDEX, "Th", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "rules", "", RtspHeaders.Values.MODE, "Vh", "", "previousCan", "nextCan", "Oh", "", "Nh", "Ih", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "info", "Ph", "Lcom/tplink/iot/cloud/bean/thing/result/GetScheduleRulesRequestParams;", "params", "Eh", "b", "Lcom/tplink/iot/cloud/bean/thing/result/GetScheduleRulesRequestParams;", "mRequestParams", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "c", "Lpf0/f;", "Dh", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "mViewModel", "d", "I", "mCurrentPosition", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSmartControlScheduleActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvSmartControlScheduleBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private GetScheduleRulesRequestParams mRequestParams;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f43451e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSmartControlScheduleViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSmartControlScheduleViewModel invoke() {
            KasaTRVSmartControlScheduleActivity kasaTRVSmartControlScheduleActivity = this.this$0;
            return (TRVSmartControlScheduleViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVSmartControlScheduleActivity, new IoTViewModelFactory(kasaTRVSmartControlScheduleActivity, kasaTRVSmartControlScheduleActivity.getMDeviceIdMD5())).get(TRVSmartControlScheduleViewModel.class));
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mCurrentPosition = -1;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVSmartControlScheduleActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSmartControlScheduleActivity$a;", "", "Landroid/app/Activity;", "activity", "", "deviceIdMD5", "", "isFromBind", "Lpf0/j;", "a", "IS_FROM_BIND", "Ljava/lang/String;", "KEY_RULE_CHANGE", "", "REQUEST_CODE_EDIT_RULE", "I", "REQUEST_CODE_SELECT_SCHEDULE_DAY", "REQUEST_CODE_SYNC_RULE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String deviceIdMD5, boolean z11) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(activity, (Class<?>) KasaTRVSmartControlScheduleActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("IS_FROM_BIND", z11);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaTRVSmartControlScheduleActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/KasaTRVSmartControlScheduleActivity$b", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/RuleClockPagerAdapter$a;", "", "position", "Landroidx/fragment/app/Fragment;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RuleClockPagerAdapter.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<Schedule> f43452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KasaTRVSmartControlScheduleActivity f43453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f43454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SmartControlScheduleRules f43455d;

        b(List<Schedule> list, KasaTRVSmartControlScheduleActivity kasaTRVSmartControlScheduleActivity, String str, SmartControlScheduleRules smartControlScheduleRules) {
            this.f43452a = list;
            this.f43453b = kasaTRVSmartControlScheduleActivity;
            this.f43454c = str;
            this.f43455d = smartControlScheduleRules;
        }

        @Override // com.tplink.iot.kasadevices.kasatrv.adapter.RuleClockPagerAdapter.a
        public Fragment a(int position) {
            Schedule schedule;
            if (this.f43452a.size() <= position || (schedule = this.f43452a.get(position)) == null) {
                return null;
            }
            return KasaTRVRuleClockFragment.INSTANCE.a(this.f43453b.getMDeviceIdMD5(), position, this.f43454c, schedule, this.f43455d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TRVSmartControlScheduleViewModel Dh() {
        return (TRVSmartControlScheduleViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Eh(GetScheduleRulesRequestParams getScheduleRulesRequestParams) {
        ze0.a aVarU = Dh().z(getScheduleRulesRequestParams).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity$getScheduleRules$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.i7
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSmartControlScheduleActivity.Fh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.j7
            @Override // df0.a
            public final void run() {
                KasaTRVSmartControlScheduleActivity.Gh();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity$getScheduleRules$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.k7
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSmartControlScheduleActivity.Hh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Ih() {
        ze0.a aVarU = Dh().B().u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity$getSmartControlScheduleInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.m7
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSmartControlScheduleActivity.Jh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.n7
            @Override // df0.a
            public final void run() {
                KasaTRVSmartControlScheduleActivity.Kh();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity$getSmartControlScheduleInfo$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.o7
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSmartControlScheduleActivity.Lh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(KasaTRVSmartControlScheduleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gotoActivityByDeviceIdMD5(KasaKe110CopyScheduleActivity.class, this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CharSequence Nh(String mode) {
        if (mode != null) {
            int iHashCode = mode.hashCode();
            if (iHashCode != -66800548) {
                if (iHashCode != 281966241) {
                    if (iHashCode == 913953573 && mode.equals(SmartControlScheduleInfo.MODE_SINGLE_DAY)) {
                        String string = getString(R.string.trv_single_day_v2);
                        kotlin.jvm.internal.j.g(string, "getString(R.string.trv_single_day_v2)");
                        return string;
                    }
                } else if (mode.equals(SmartControlScheduleInfo.MODE_EVERYDAY)) {
                    String string2 = getString(R.string.trv_everyday_v2);
                    kotlin.jvm.internal.j.g(string2, "getString(R.string.trv_everyday_v2)");
                    return string2;
                }
            } else if (mode.equals(SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
                String string3 = getString(R.string.trv_weekday_sat_sun_v2);
                kotlin.jvm.internal.j.g(string3, "getString(R.string.trv_weekday_sat_sun_v2)");
                return string3;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Oh(boolean z11, boolean z12) {
        ActivityKasaTrvSmartControlScheduleBinding activityKasaTrvSmartControlScheduleBinding = (ActivityKasaTrvSmartControlScheduleBinding) getMBinding();
        if (z11) {
            activityKasaTrvSmartControlScheduleBinding.f27856p.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_trv_left_green_arrow));
        } else {
            activityKasaTrvSmartControlScheduleBinding.f27856p.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_trv_left_gray_arrow));
        }
        if (z12) {
            activityKasaTrvSmartControlScheduleBinding.f27855o.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_right_green_arrow));
        } else {
            activityKasaTrvSmartControlScheduleBinding.f27855o.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_right_gray_arrow));
        }
    }

    private final void Ph(final SmartControlScheduleInfo smartControlScheduleInfo) {
        ze0.a aVarU = Dh().I(smartControlScheduleInfo).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity$setSmartControlScheduleInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.t7
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSmartControlScheduleActivity.Qh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.g7
            @Override // df0.a
            public final void run() {
                KasaTRVSmartControlScheduleActivity.Rh(this.f43886a, smartControlScheduleInfo);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity$setSmartControlScheduleInfo$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.h7
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSmartControlScheduleActivity.Sh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(KasaTRVSmartControlScheduleActivity this$0, SmartControlScheduleInfo info) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(info, "$info");
        com.tplink.iot.Utils.extension.l.o(this$0, null, 1, null);
        f00.g.C(this$0.getMDeviceIdMD5(), kotlin.jvm.internal.j.c(info.getEnable(), Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void Uh(KasaTRVSmartControlScheduleActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        String mode;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            TPSwitchCompat tPSwitchCompat = ((ActivityKasaTrvSmartControlScheduleBinding) this$0.getMBinding()).f27860v;
            kotlin.jvm.internal.j.g(tPSwitchCompat, "mBinding.switchButton");
            com.tplink.iot.Utils.extension.z.f(tPSwitchCompat, 0L, 1, null);
            SmartControlScheduleInfo value = this$0.Dh().C().getValue();
            if (value == null || (mode = value.getMode()) == null) {
                mode = SmartControlScheduleInfo.MODE_EVERYDAY;
            }
            if (value != null) {
                this$0.Ph(new SmartControlScheduleInfo(Boolean.valueOf(z11), mode));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Vh(SmartControlScheduleRules smartControlScheduleRules, String str) {
        final List<Schedule> scheduleList = smartControlScheduleRules != null ? smartControlScheduleRules.getScheduleList() : null;
        List<Schedule> list = scheduleList;
        if (list == null || list.isEmpty()) {
            return;
        }
        ActivityKasaTrvSmartControlScheduleBinding activityKasaTrvSmartControlScheduleBinding = (ActivityKasaTrvSmartControlScheduleBinding) getMBinding();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        RuleClockPagerAdapter ruleClockPagerAdapter = new RuleClockPagerAdapter(supportFragmentManager, scheduleList);
        ruleClockPagerAdapter.a(new b(scheduleList, this, str, smartControlScheduleRules));
        activityKasaTrvSmartControlScheduleBinding.f27846a.setAdapter(ruleClockPagerAdapter);
        activityKasaTrvSmartControlScheduleBinding.f27846a.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity$setupViewPagerAndIndicator$1$2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i11, float f11, int i12) {
                this.f43456a.mCurrentPosition = i11;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i11) {
                SmartControlScheduleRules value = this.f43456a.Dh().A().getValue();
                List<Schedule> scheduleList2 = value != null ? value.getScheduleList() : null;
                List<Schedule> list2 = scheduleList2;
                if ((list2 == null || list2.isEmpty()) || scheduleList2.size() == 1) {
                    this.f43456a.Oh(false, false);
                    return;
                }
                if (i11 == 0) {
                    this.f43456a.Oh(false, true);
                } else if (i11 == scheduleList2.size() - 1) {
                    this.f43456a.Oh(true, false);
                } else {
                    this.f43456a.Oh(true, true);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i11) {
            }
        });
        activityKasaTrvSmartControlScheduleBinding.f27849d.setViewPager(activityKasaTrvSmartControlScheduleBinding.f27846a);
        int i11 = this.mCurrentPosition;
        if (i11 != -1) {
            activityKasaTrvSmartControlScheduleBinding.f27846a.setCurrentItem(i11, false);
        }
        final ActivityKasaTrvSmartControlScheduleBinding activityKasaTrvSmartControlScheduleBinding2 = (ActivityKasaTrvSmartControlScheduleBinding) getMBinding();
        if (kotlin.jvm.internal.j.c(str, SmartControlScheduleInfo.MODE_EVERYDAY)) {
            activityKasaTrvSmartControlScheduleBinding2.A.setVisibility(8);
        } else {
            activityKasaTrvSmartControlScheduleBinding2.A.setVisibility(0);
        }
        activityKasaTrvSmartControlScheduleBinding2.f27856p.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.r7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSmartControlScheduleActivity.Wh(activityKasaTrvSmartControlScheduleBinding2, this, view);
            }
        });
        activityKasaTrvSmartControlScheduleBinding2.f27855o.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.s7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSmartControlScheduleActivity.Xh(activityKasaTrvSmartControlScheduleBinding2, scheduleList, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(ActivityKasaTrvSmartControlScheduleBinding this_run, KasaTRVSmartControlScheduleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int currentItem = this_run.f27846a.getCurrentItem();
        if (currentItem > 0) {
            this$0.Th(currentItem - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(ActivityKasaTrvSmartControlScheduleBinding this_run, List list, KasaTRVSmartControlScheduleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int currentItem = this_run.f27846a.getCurrentItem();
        if (currentItem < list.size() - 1) {
            this$0.Th(currentItem + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityKasaTrvSmartControlScheduleBinding th(KasaTRVSmartControlScheduleActivity kasaTRVSmartControlScheduleActivity) {
        return (ActivityKasaTrvSmartControlScheduleBinding) kasaTRVSmartControlScheduleActivity.getMBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Th(int i11) {
        SmartControlScheduleRules value = Dh().A().getValue();
        List<Schedule> scheduleList = value != null ? value.getScheduleList() : null;
        List<Schedule> list = scheduleList;
        if (!(list == null || list.isEmpty()) && i11 >= 0 && i11 < scheduleList.size()) {
            ((ActivityKasaTrvSmartControlScheduleBinding) getMBinding()).f27846a.setCurrentItem(i11);
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43451e.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43451e;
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

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_kasa_trv_smart_control_schedule;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        setMDeviceIdMD5(stringExtra);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, ((ActivityKasaTrvSmartControlScheduleBinding) getMBinding()).f27854k);
        TextViewPlus textViewPlus = ((ActivityKasaTrvSmartControlScheduleBinding) getMBinding()).f27858r.f37318b;
        if (textViewPlus != null) {
            textViewPlus.setText(getString(R.string.trv_schedule_day));
        }
        ((ActivityKasaTrvSmartControlScheduleBinding) getMBinding()).f27847b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.l7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSmartControlScheduleActivity.Mh(this.f43945a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        boolean booleanExtra = getIntent().getBooleanExtra("FROM_GROUP", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("IS_FROM_BIND", false);
        if ((booleanExtra || booleanExtra2) && Dh().C().getValue() == null) {
            Ih();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        Bundle extras;
        super.onActivityResult(i11, i12, intent);
        switch (i11) {
            case PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED /* 5001 */:
            case PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED /* 5002 */:
            case 5003:
                if (kotlin.jvm.internal.j.c((intent == null || (extras = intent.getExtras()) == null) ? null : Boolean.valueOf(extras.getBoolean("PARAM_RULE_CHANGE")), Boolean.TRUE)) {
                    Ih();
                }
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    @CallSuper
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_faq) {
            WssAmazonInstrWebActivity.jh(this, "https://www.tp-link.com/support/faq/3597/");
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.fl_setting) {
            gotoActivityByDeviceIdMD5(KasaTRVEarlyStartActivity.class, getMDeviceIdMD5());
            f00.g.k(getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.schedule_day_item_cl) {
            Intent intent = new Intent(this, (Class<?>) KasaTRVSelectScheduleDayActivity.class);
            intent.putExtra("device_id_md5", getMDeviceIdMD5());
            startActivityForResult(intent, PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityKasaTrvSmartControlScheduleBinding activityKasaTrvSmartControlScheduleBinding = (ActivityKasaTrvSmartControlScheduleBinding) getMBinding();
        activityKasaTrvSmartControlScheduleBinding.setVariable(BR.f785vm, Dh());
        activityKasaTrvSmartControlScheduleBinding.setVariable(BR.onClickListener, this);
        activityKasaTrvSmartControlScheduleBinding.f27860v.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.f7
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                KasaTRVSmartControlScheduleActivity.Uh(this.f43874a, compoundButton, z11, z12);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<SmartControlScheduleInfo> liveDataC = Dh().C();
        final yf0.l<SmartControlScheduleInfo, pf0.j> lVar = new yf0.l<SmartControlScheduleInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleInfo smartControlScheduleInfo) {
                invoke2(smartControlScheduleInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleInfo smartControlScheduleInfo) {
                String mode;
                Boolean enable;
                Boolean enable2;
                KasaTRVSmartControlScheduleActivity.th(KasaTRVSmartControlScheduleActivity.this).f27860v.setChecked((smartControlScheduleInfo == null || (enable2 = smartControlScheduleInfo.getEnable()) == null) ? false : enable2.booleanValue());
                FrameLayout frameLayout = KasaTRVSmartControlScheduleActivity.th(KasaTRVSmartControlScheduleActivity.this).f27848c;
                kotlin.jvm.internal.j.g(frameLayout, "mBinding.flSetting");
                frameLayout.setVisibility((smartControlScheduleInfo == null || (enable = smartControlScheduleInfo.getEnable()) == null) ? false : enable.booleanValue() ? 0 : 8);
                if (!(smartControlScheduleInfo != null ? kotlin.jvm.internal.j.c(smartControlScheduleInfo.getEnable(), Boolean.TRUE) : false)) {
                    com.tplink.iot.Utils.extension.l.j();
                    return;
                }
                if (smartControlScheduleInfo == null || (mode = smartControlScheduleInfo.getMode()) == null) {
                    return;
                }
                KasaTRVSmartControlScheduleActivity kasaTRVSmartControlScheduleActivity = KasaTRVSmartControlScheduleActivity.this;
                TextViewPlus textViewPlus = KasaTRVSmartControlScheduleActivity.th(kasaTRVSmartControlScheduleActivity).f27858r.f37320d;
                if (textViewPlus != null) {
                    textViewPlus.setText(kasaTRVSmartControlScheduleActivity.Nh(mode));
                }
                if (kasaTRVSmartControlScheduleActivity.mRequestParams == null) {
                    kasaTRVSmartControlScheduleActivity.mRequestParams = new GetScheduleRulesRequestParams(mode, 0);
                } else {
                    GetScheduleRulesRequestParams getScheduleRulesRequestParams = kasaTRVSmartControlScheduleActivity.mRequestParams;
                    if (getScheduleRulesRequestParams != null) {
                        getScheduleRulesRequestParams.setScheduleMode(mode);
                    }
                    GetScheduleRulesRequestParams getScheduleRulesRequestParams2 = kasaTRVSmartControlScheduleActivity.mRequestParams;
                    if (getScheduleRulesRequestParams2 != null) {
                        getScheduleRulesRequestParams2.setStart_index(0);
                    }
                }
                GetScheduleRulesRequestParams getScheduleRulesRequestParams3 = kasaTRVSmartControlScheduleActivity.mRequestParams;
                if (getScheduleRulesRequestParams3 != null) {
                    kasaTRVSmartControlScheduleActivity.Eh(getScheduleRulesRequestParams3);
                }
            }
        };
        liveDataC.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.p7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSmartControlScheduleActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
        LiveData<SmartControlScheduleRules> liveDataA = Dh().A();
        final yf0.l<SmartControlScheduleRules, pf0.j> lVar2 = new yf0.l<SmartControlScheduleRules, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleRules smartControlScheduleRules) {
                invoke2(smartControlScheduleRules);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleRules smartControlScheduleRules) {
                String mode;
                SmartControlScheduleInfo value = KasaTRVSmartControlScheduleActivity.this.Dh().C().getValue();
                if (value == null || (mode = value.getMode()) == null) {
                    mode = SmartControlScheduleInfo.MODE_EVERYDAY;
                }
                KasaTRVSmartControlScheduleActivity.this.Vh(smartControlScheduleRules, mode);
            }
        };
        liveDataA.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.q7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSmartControlScheduleActivity.Yh(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh() {
    }
}
