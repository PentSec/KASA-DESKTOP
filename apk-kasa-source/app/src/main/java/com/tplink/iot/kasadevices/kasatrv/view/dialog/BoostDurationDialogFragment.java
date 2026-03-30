package com.tplink.iot.kasadevices.kasatrv.view.dialog;

import android.content.DialogInterface;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.FragmentBoostDurationDialogBinding;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel;
import com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import es.ScheduleRule;
import java.util.Arrays;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BoostDurationDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001*B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BoostDurationDialogFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentBoostDurationDialogBinding;", "Lcom/tplink/iot/kasadevices/kasatrv/widget/DiscreteSeekBar$b;", "Lpf0/j;", "td", "", "durationSeconds", "ud", "", "pd", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "initView", "Landroid/content/DialogInterface;", "dialog", "onDismiss", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, ExifInterface.LONGITUDE_EAST, "j3", "Ka", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/KasaTrvKe110ViewModel;", "g", "Lpf0/f;", "qd", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/KasaTrvKe110ViewModel;", "mViewModel", "Landroidx/lifecycle/Observer;", "", "i", "Landroidx/lifecycle/Observer;", "boostCountdownObserver", "k", "I", "boostDurationUntilNextSchedule", "o", "Ljava/lang/Integer;", "choiceResult", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BoostDurationDialogFragment extends BaseBottomSheetFragment<FragmentBoostDurationDialogBinding> implements DiscreteSeekBar.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Observer<String> boostCountdownObserver;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int boostDurationUntilNextSchedule;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Integer choiceResult;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f43799p = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(KasaTrvKe110ViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.BoostDurationDialogFragment$special$$inlined$activityViewModels$default$1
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
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.BoostDurationDialogFragment$special$$inlined$activityViewModels$default$2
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

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.dialog.BoostDurationDialogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BoostDurationDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BoostDurationDialogFragment$a;", "", "Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BoostDurationDialogFragment;", "a", "", "BOOST_MAX_DURATION", "I", "BOOST_MIN_DURATION", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final BoostDurationDialogFragment a() {
            return new BoostDurationDialogFragment();
        }

        private Companion() {
        }
    }

    private final List<Integer> pd() {
        return kotlin.collections.r.n(600, 1200, 1800, 2700, 3600, 7200);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KasaTrvKe110ViewModel qd() {
        return (KasaTrvKe110ViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(BoostDurationDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(BoostDurationDialogFragment this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f31468c.setText(str);
    }

    private final void td() {
        int iIntValue;
        Integer num = this.choiceResult;
        if (num == null || (iIntValue = num.intValue()) == this.boostDurationUntilNextSchedule) {
            return;
        }
        qd().C3(iIntValue);
    }

    private final void ud(int i11) {
        String string;
        TextViewPlus textViewPlus = getMBinding().f31470e;
        if (i11 == this.boostDurationUntilNextSchedule) {
            string = getString(R.string.until_the_next_smart_control_time_block);
        } else {
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String string2 = getString(R.string.until_to_time_str);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.until_to_time_str)");
            string = String.format(string2, Arrays.copyOf(new Object[]{es.n.g(i11)}, 1));
            kotlin.jvm.internal.j.g(string, "format(format, *args)");
        }
        textViewPlus.setText(string);
        getMBinding().f31468c.setText(es.n.i(i11));
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar.b
    public void E(int i11) {
        ud(i11);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar.b
    public void Ka() {
        LiveData<String> liveDataN1 = qd().N1();
        Observer<String> observer = this.boostCountdownObserver;
        if (observer == null) {
            kotlin.jvm.internal.j.y("boostCountdownObserver");
            observer = null;
        }
        liveDataN1.removeObserver(observer);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f43799p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_boost_duration_dialog;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        BottomSheetOptions bottomSheetOptions = new BottomSheetOptions();
        bottomSheetOptions.fullscreen(false);
        bottomSheetOptions.cancelable(true);
        bottomSheetOptions.skipCollapsed(true);
        bottomSheetOptions.draggable(false);
        return bottomSheetOptions;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().f31467b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BoostDurationDialogFragment.rd(this.f43837a, view);
            }
        });
        int iY1 = qd().Y1();
        getMBinding().f31466a.setProgressCallback(this);
        DiscreteSeekBar discreteSeekBar = getMBinding().f31466a;
        discreteSeekBar.setDefaultTimes(pd());
        if (kotlin.jvm.internal.j.c(qd().x2().getValue(), Boolean.TRUE)) {
            ScheduleRule scheduleRuleQ2 = qd().q2();
            Integer numValueOf = scheduleRuleQ2 != null ? Integer.valueOf(scheduleRuleQ2.getStartMin()) : null;
            if (numValueOf != null) {
                numValueOf.intValue();
                Calendar calendar = Calendar.getInstance(z.d(qd().getDeviceRegion()));
                int iIntValue = numValueOf.intValue();
                kotlin.jvm.internal.j.g(calendar, "calendar");
                int iA = es.k.a(iIntValue, calendar);
                this.boostDurationUntilNextSchedule = iA;
                boolean z11 = false;
                if (600 <= iA && iA < 7201) {
                    z11 = true;
                }
                if (z11) {
                    discreteSeekBar.c(iA);
                }
            }
        }
        discreteSeekBar.setUpWithSeekBar(iY1);
        ud(iY1);
        this.boostCountdownObserver = new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BoostDurationDialogFragment.sd(this.f43838a, (String) obj);
            }
        };
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar.b
    public void j3(int i11) {
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new BoostDurationDialogFragment$onStopTrackingTouch$1(this, i11, null), 3, null);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.j.h(dialog, "dialog");
        super.onDismiss(dialog);
        td();
    }
}
