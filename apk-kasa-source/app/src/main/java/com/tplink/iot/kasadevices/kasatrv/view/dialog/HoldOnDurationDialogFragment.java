package com.tplink.iot.kasadevices.kasatrv.view.dialog;

import android.content.DialogInterface;
import android.graphics.Color;
import android.view.View;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.FragmentHoldOnDurationDialogBinding;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel;
import com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: HoldOnDurationDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001+B\u0007¢\u0006\u0004\b(\u0010)J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0018\u0010'\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006,"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/HoldOnDurationDialogFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentHoldOnDurationDialogBinding;", "Lcom/tplink/iot/kasadevices/kasatrv/widget/DiscreteSeekBar$b;", "Lpf0/j;", "td", "", "durationMinutes", "ud", "", "pd", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "initView", "Landroid/content/DialogInterface;", "dialog", "onDismiss", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, ExifInterface.LONGITUDE_EAST, "j3", "Ka", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/KasaTrvKe110ViewModel;", "g", "Lpf0/f;", "qd", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/KasaTrvKe110ViewModel;", "mViewModel", "Landroidx/lifecycle/Observer;", "i", "Landroidx/lifecycle/Observer;", "holdOnCountdownObserver", "k", "I", "holdOnUntilNextScheduleSeekbarDuration", "o", "holdOnUntilNextScheduleRealDuration", "p", "Ljava/lang/Integer;", "choiceResult", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HoldOnDurationDialogFragment extends BaseBottomSheetFragment<FragmentHoldOnDurationDialogBinding> implements DiscreteSeekBar.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Observer<Integer> holdOnCountdownObserver;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int holdOnUntilNextScheduleSeekbarDuration;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int holdOnUntilNextScheduleRealDuration;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Integer choiceResult;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f43811q = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(KasaTrvKe110ViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.HoldOnDurationDialogFragment$special$$inlined$activityViewModels$default$1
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
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.HoldOnDurationDialogFragment$special$$inlined$activityViewModels$default$2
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

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.dialog.HoldOnDurationDialogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HoldOnDurationDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/HoldOnDurationDialogFragment$a;", "", "Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/HoldOnDurationDialogFragment;", "a", "", "HOLD_ON_MIN_DURATION", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final HoldOnDurationDialogFragment a() {
            return new HoldOnDurationDialogFragment();
        }

        private Companion() {
        }
    }

    private final List<Integer> pd() {
        ArrayList arrayList = new ArrayList();
        int i11 = 5;
        int iB = tf0.c.b(5, 60, 5);
        if (5 <= iB) {
            while (true) {
                arrayList.add(Integer.valueOf(i11));
                if (i11 == iB) {
                    break;
                }
                i11 += 5;
            }
        }
        int i12 = 75;
        int iB2 = tf0.c.b(75, 180, 15);
        if (75 <= iB2) {
            while (true) {
                arrayList.add(Integer.valueOf(i12));
                if (i12 == iB2) {
                    break;
                }
                i12 += 15;
            }
        }
        int i13 = BR.turnOnMFAClickListener;
        int iB3 = tf0.c.b(BR.turnOnMFAClickListener, 300, 30);
        if (210 <= iB3) {
            while (true) {
                arrayList.add(Integer.valueOf(i13));
                if (i13 == iB3) {
                    break;
                }
                i13 += 30;
            }
        }
        int i14 = 360;
        int iB4 = tf0.c.b(360, 720, 60);
        if (360 <= iB4) {
            while (true) {
                arrayList.add(Integer.valueOf(i14));
                if (i14 == iB4) {
                    break;
                }
                i14 += 60;
            }
        }
        arrayList.add(999);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KasaTrvKe110ViewModel qd() {
        return (KasaTrvKe110ViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(HoldOnDurationDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(HoldOnDurationDialogFragment this$0, Integer it) {
        String strI;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TextViewPlus textViewPlus = this$0.getMBinding().f32912c;
        if (it != null && 59940 == it.intValue()) {
            strI = this$0.getString(R.string.hold_on_sustained);
        } else {
            kotlin.jvm.internal.j.g(it, "it");
            strI = es.n.i(it.intValue());
        }
        textViewPlus.setText(strI);
    }

    private final void td() {
        Integer num;
        int iIntValue;
        int iZ1 = qd().Z1();
        if (iZ1 == 0 || iZ1 == 999 || (num = this.choiceResult) == null || (iIntValue = num.intValue()) == this.holdOnUntilNextScheduleSeekbarDuration) {
            return;
        }
        qd().G3(iIntValue);
    }

    private final void ud(int i11) {
        String string;
        TextViewPlus textViewPlus = getMBinding().f32914e;
        if (i11 == 999) {
            string = getString(R.string.until_smart_control_resumes);
        } else {
            if (i11 == 0 || i11 == this.holdOnUntilNextScheduleSeekbarDuration) {
                string = getString(R.string.until_the_next_smart_control_time_block);
            } else {
                kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                String string2 = getString(R.string.until_to_time_str);
                kotlin.jvm.internal.j.g(string2, "getString(R.string.until_to_time_str)");
                string = String.format(string2, Arrays.copyOf(new Object[]{es.n.g(i11 * 60)}, 1));
                kotlin.jvm.internal.j.g(string, "format(format, *args)");
            }
        }
        textViewPlus.setText(string);
        TextViewPlus textViewPlus2 = getMBinding().f32912c;
        String strI = i11 == 999 ? getString(R.string.hold_on_sustained) : (i11 == 0 || i11 == this.holdOnUntilNextScheduleSeekbarDuration) ? es.n.i(this.holdOnUntilNextScheduleRealDuration) : es.n.i(i11 * 60);
        textViewPlus2.setText(strI);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar.b
    public void E(int i11) {
        ud(i11);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar.b
    public void Ka() {
        LiveData<Integer> liveDataJ2 = qd().j2();
        Observer<Integer> observer = this.holdOnCountdownObserver;
        if (observer == null) {
            kotlin.jvm.internal.j.y("holdOnCountdownObserver");
            observer = null;
        }
        liveDataJ2.removeObserver(observer);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f43811q.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_hold_on_duration_dialog;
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
        getMBinding().f32911b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HoldOnDurationDialogFragment.rd(this.f43843a, view);
            }
        });
        int iZ1 = qd().Z1();
        getMBinding().f32910a.setProgressCallback(this);
        DiscreteSeekBar discreteSeekBar = getMBinding().f32910a;
        discreteSeekBar.setDefaultTimes(pd());
        if (kotlin.jvm.internal.j.c(qd().x2().getValue(), Boolean.TRUE)) {
            int iE2 = qd().e2();
            this.holdOnUntilNextScheduleRealDuration = iE2;
            int iMin = Math.min(iE2 / 60, 998);
            this.holdOnUntilNextScheduleSeekbarDuration = iMin;
            if (iMin > 5) {
                discreteSeekBar.c(iMin);
            }
        }
        discreteSeekBar.setLineColor(Color.parseColor("#00CCB4"));
        discreteSeekBar.setUpWithSeekBar(iZ1);
        ud(iZ1);
        this.holdOnCountdownObserver = new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HoldOnDurationDialogFragment.sd(this.f43844a, (Integer) obj);
            }
        };
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar.b
    public void j3(int i11) {
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new HoldOnDurationDialogFragment$onStopTrackingTouch$1(this, i11 == this.holdOnUntilNextScheduleSeekbarDuration ? 0 : i11, i11, null), 3, null);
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
