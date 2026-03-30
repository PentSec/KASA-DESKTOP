package com.tplink.iot.kasadevices.kasatrv.view;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.cloud.bean.thing.result.EditSchedule;
import com.tplink.iot.cloud.bean.thing.result.Rule;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.databinding.ActivityKasaTrvSyncRuleBinding;
import com.tplink.iot.databinding.LayoutItemTrvLeftTextRightCheckmarkBinding;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVSyncRuleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b.\u0010/J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u001e\u0010\r\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0014R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010!R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u00062"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSyncRuleActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvSyncRuleBinding;", "Lpf0/j;", "uh", "", "dayId", "th", "vh", "", "remainDayIds", "", FirebaseAnalytics.Param.INDEX, "rh", "", "ph", "Lcom/tplink/iot/cloud/bean/thing/result/EditSchedule;", "edit", "kh", "getLayoutId", "initView", "initData", "loadData", "setupDataBinding", "onDestroy", "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "mCount", "c", "Lcom/tplink/iot/cloud/bean/thing/result/EditSchedule;", "mSyncEditSchedule", "d", "Ljava/util/List;", "mWeekDaySatSunDayId", "e", "mSingleDayId", "", "f", "mSelectDayList", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "g", "Lpf0/f;", "oh", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "mViewModel", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSyncRuleActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvSyncRuleBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private EditSchedule mSyncEditSchedule;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f43464i = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AtomicInteger mCount = new AtomicInteger(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<String> mWeekDaySatSunDayId = kotlin.collections.r.l(Rule.RULE_ID_WEEKDAY_SUN, Rule.RULE_ID_WEEKDAY, Rule.RULE_ID_WEEKDAY_SAT);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<String> mSingleDayId = kotlin.collections.r.l(Rule.RULE_ID_SUN, Rule.RULE_ID_MON, Rule.RULE_ID_TUE, Rule.RULE_ID_WED, Rule.RULE_ID_THU, Rule.RULE_ID_FRI, Rule.RULE_ID_SAT);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<String> mSelectDayList = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSmartControlScheduleViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSyncRuleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSmartControlScheduleViewModel invoke() {
            KasaTRVSyncRuleActivity kasaTRVSyncRuleActivity = this.this$0;
            return (TRVSmartControlScheduleViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVSyncRuleActivity, new IoTViewModelFactory(kasaTRVSyncRuleActivity, kasaTRVSyncRuleActivity.getMDeviceIdMD5())).get(TRVSmartControlScheduleViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSyncRuleActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVSyncRuleActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSyncRuleActivity$a;", "", "Landroid/app/Activity;", "activity", "", "deviceIdMD5", "Lcom/tplink/iot/cloud/bean/thing/result/EditSchedule;", "editSchedule", "Lpf0/j;", "a", "PARAM_COPY_SCHEDULE", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String deviceIdMD5, EditSchedule editSchedule) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(activity, (Class<?>) KasaTRVSyncRuleActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("PARAM_COPY_SCHEDULE", editSchedule);
            activity.startActivityForResult(intent, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        }

        private Companion() {
        }
    }

    private final void kh(EditSchedule editSchedule) {
        ze0.a aVarU = oh().s(editSchedule).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSyncRuleActivity$editScheduleRule$1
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
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.v7
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSyncRuleActivity.lh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.w7
            @Override // df0.a
            public final void run() {
                KasaTRVSyncRuleActivity.mh(this.f44114a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSyncRuleActivity$editScheduleRule$3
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
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.x7
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSyncRuleActivity.nh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(KasaTRVSyncRuleActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.mCount.decrementAndGet() == 0) {
            com.tplink.iot.Utils.extension.l.j();
            Intent intent = new Intent();
            intent.putExtra("PARAM_RULE_CHANGE", true);
            this$0.setResult(-1, intent);
            this$0.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final TRVSmartControlScheduleViewModel oh() {
        return (TRVSmartControlScheduleViewModel) this.mViewModel.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r2.equals(com.tplink.iot.cloud.bean.thing.result.Rule.RULE_ID_SAT) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        if (r2.equals(com.tplink.iot.cloud.bean.thing.result.Rule.RULE_ID_WEEKDAY_SAT) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (r2.equals(com.tplink.iot.cloud.bean.thing.result.Rule.RULE_ID_WEEKDAY_SUN) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        if (r2.equals(com.tplink.iot.cloud.bean.thing.result.Rule.RULE_ID_SUN) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return getString(com.tplink.kasa_android.R.string.weekdays_saturday);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return getString(com.tplink.kasa_android.R.string.weekdays_sunday);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.CharSequence ph(java.lang.String r2) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSyncRuleActivity.ph(java.lang.String):java.lang.CharSequence");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(KasaTRVSyncRuleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mCount = new AtomicInteger(this$0.mSelectDayList.size());
        for (String str : this$0.mSelectDayList) {
            EditSchedule editSchedule = this$0.mSyncEditSchedule;
            if (editSchedule != null) {
                this$0.kh(new EditSchedule(editSchedule.getScheduleMode(), str, editSchedule.getRuleList()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void rh(List<String> list, int i11) {
        View root;
        ActivityKasaTrvSyncRuleBinding activityKasaTrvSyncRuleBinding = (ActivityKasaTrvSyncRuleBinding) getMBinding();
        try {
            final String str = list.get(i11);
            CharSequence charSequencePh = ph(str);
            final LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding = i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? null : activityKasaTrvSyncRuleBinding.f27880f : activityKasaTrvSyncRuleBinding.f27879e : activityKasaTrvSyncRuleBinding.f27878d : activityKasaTrvSyncRuleBinding.f27877c : activityKasaTrvSyncRuleBinding.f27876b : activityKasaTrvSyncRuleBinding.f27875a;
            TextViewPlus textViewPlus = layoutItemTrvLeftTextRightCheckmarkBinding != null ? layoutItemTrvLeftTextRightCheckmarkBinding.f37312b : null;
            if (textViewPlus != null) {
                textViewPlus.setText(charSequencePh);
            }
            ImageView imageView = layoutItemTrvLeftTextRightCheckmarkBinding != null ? layoutItemTrvLeftTextRightCheckmarkBinding.f37311a : null;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            if (layoutItemTrvLeftTextRightCheckmarkBinding == null || (root = layoutItemTrvLeftTextRightCheckmarkBinding.getRoot()) == null) {
                return;
            }
            root.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.y7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaTRVSyncRuleActivity.sh(this.f44135a, str, layoutItemTrvLeftTextRightCheckmarkBinding, view);
                }
            });
            pf0.j jVar = pf0.j.f86523a;
        } catch (Exception e11) {
            e11.printStackTrace();
            pf0.j jVar2 = pf0.j.f86523a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(KasaTRVSyncRuleActivity this$0, String dayId, LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(dayId, "$dayId");
        if (this$0.mSelectDayList.contains(dayId)) {
            this$0.mSelectDayList.remove(dayId);
            layoutItemTrvLeftTextRightCheckmarkBinding.f37311a.setVisibility(4);
        } else {
            this$0.mSelectDayList.add(dayId);
            layoutItemTrvLeftTextRightCheckmarkBinding.f37311a.setVisibility(0);
        }
    }

    private final void th(String str) {
        ActivityKasaTrvSyncRuleBinding activityKasaTrvSyncRuleBinding = (ActivityKasaTrvSyncRuleBinding) getMBinding();
        TextViewPlus textViewPlus = activityKasaTrvSyncRuleBinding.f27882i;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = getString(R.string.trv_sync_rule_to);
        kotlin.jvm.internal.j.g(string, "getString(R.string.trv_sync_rule_to)");
        int i11 = 0;
        String str2 = String.format(string, Arrays.copyOf(new Object[]{ph(str)}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        textViewPlus.setText(str2);
        activityKasaTrvSyncRuleBinding.f27877c.getRoot().setVisibility(0);
        activityKasaTrvSyncRuleBinding.f27878d.getRoot().setVisibility(0);
        activityKasaTrvSyncRuleBinding.f27879e.getRoot().setVisibility(0);
        activityKasaTrvSyncRuleBinding.f27880f.getRoot().setVisibility(0);
        List<String> list = this.mSingleDayId;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!kotlin.jvm.internal.j.c((String) obj, str)) {
                arrayList.add(obj);
            }
        }
        for (Object obj2 : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            rh(arrayList, i11);
            i11 = i12;
        }
    }

    private final void uh() {
        EditSchedule editSchedule = this.mSyncEditSchedule;
        if (editSchedule != null) {
            if (kotlin.jvm.internal.j.c(editSchedule.getScheduleMode(), SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
                String id2 = editSchedule.getId();
                if (id2 != null) {
                    vh(id2);
                    return;
                }
                return;
            }
            String id3 = editSchedule.getId();
            if (id3 != null) {
                th(id3);
            }
        }
    }

    private final void vh(String str) {
        ActivityKasaTrvSyncRuleBinding activityKasaTrvSyncRuleBinding = (ActivityKasaTrvSyncRuleBinding) getMBinding();
        TextViewPlus textViewPlus = activityKasaTrvSyncRuleBinding.f27882i;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = getString(R.string.trv_sync_rule_to);
        kotlin.jvm.internal.j.g(string, "getString(R.string.trv_sync_rule_to)");
        int i11 = 0;
        String str2 = String.format(string, Arrays.copyOf(new Object[]{ph(str)}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        textViewPlus.setText(str2);
        activityKasaTrvSyncRuleBinding.f27877c.getRoot().setVisibility(8);
        activityKasaTrvSyncRuleBinding.f27878d.getRoot().setVisibility(8);
        activityKasaTrvSyncRuleBinding.f27879e.getRoot().setVisibility(8);
        activityKasaTrvSyncRuleBinding.f27880f.getRoot().setVisibility(8);
        List<String> list = this.mWeekDaySatSunDayId;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!kotlin.jvm.internal.j.c((String) obj, str)) {
                arrayList.add(obj);
            }
        }
        for (Object obj2 : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            rh(arrayList, i11);
            i11 = i12;
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43464i.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43464i;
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
        return R.layout.activity_kasa_trv_sync_rule;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        setMDeviceIdMD5(stringExtra);
        Intent intent2 = getIntent();
        this.mSyncEditSchedule = (EditSchedule) (intent2 != null ? intent2.getSerializableExtra("PARAM_COPY_SCHEDULE") : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_sync_rules);
        ((ActivityKasaTrvSyncRuleBinding) getMBinding()).f27883k.f38328b.setVisibility(4);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        com.tplink.iot.Utils.extension.l.j();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityKasaTrvSyncRuleBinding activityKasaTrvSyncRuleBinding = (ActivityKasaTrvSyncRuleBinding) getMBinding();
        activityKasaTrvSyncRuleBinding.setVariable(BR.f785vm, oh());
        activityKasaTrvSyncRuleBinding.f27881g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.u7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSyncRuleActivity.qh(this.f44092a, view);
            }
        });
        uh();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
    }
}
