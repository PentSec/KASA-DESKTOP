package com.tplink.iot.view.smart.actionsetup.taskdevice.common;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.smart.SmartDurationAdapter;
import com.tplink.iot.databinding.FragmentTurnOnCustomDurationBinding;
import com.tplink.iot.devicecommon.view.bottomsheet.IoTMVVMBaseBottomSheetFragment;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.time.TimeMinSecSelectView;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yf0.l;
import yf0.q;

/* JADX INFO: compiled from: TurnOnCustomDurationFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001!B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/common/TurnOnCustomDurationFragment;", "Lcom/tplink/iot/devicecommon/view/bottomsheet/IoTMVVMBaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentTurnOnCustomDurationBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "kd", "qd", "pd", "Landroid/content/Context;", "context", "onAttach", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/common/a;", "p", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/common/a;", "mHost", "Lcom/tplink/iot/adapter/smart/SmartDurationAdapter;", "q", "Lcom/tplink/iot/adapter/smart/SmartDurationAdapter;", "mDurationAdapter", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TurnOnCustomDurationFragment extends IoTMVVMBaseBottomSheetFragment<FragmentTurnOnCustomDurationBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private a mHost;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private SmartDurationAdapter mDurationAdapter;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f57533r = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.taskdevice.common.TurnOnCustomDurationFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TurnOnCustomDurationFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/common/TurnOnCustomDurationFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/common/TurnOnCustomDurationFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final TurnOnCustomDurationFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            return (TurnOnCustomDurationFragment) IoTMVVMBaseBottomSheetFragment.INSTANCE.a(new TurnOnCustomDurationFragment(), deviceIdMD5);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TurnOnCustomDurationFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57534a;

        static {
            int[] iArr = new int[SmartDurationAdapter.DurationType.values().length];
            try {
                iArr[SmartDurationAdapter.DurationType.PRESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SmartDurationAdapter.DurationType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SmartDurationAdapter.DurationType.ALWAYS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f57534a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentTurnOnCustomDurationBinding jd(TurnOnCustomDurationFragment turnOnCustomDurationFragment) {
        return (FragmentTurnOnCustomDurationBinding) turnOnCustomDurationFragment.getMBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void kd() {
        List<Integer> listI;
        a aVar = this.mHost;
        if (aVar == null || (listI = aVar.j9()) == null) {
            listI = r.i();
        }
        a aVar2 = this.mHost;
        boolean zRc = aVar2 != null ? aVar2.rc() : true;
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        SmartDurationAdapter smartDurationAdapter = new SmartDurationAdapter(contextRequireContext);
        smartDurationAdapter.B(zRc);
        smartDurationAdapter.D(listI);
        smartDurationAdapter.x(new q<SmartDurationAdapter.DurationItem, Integer, Boolean, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.common.TurnOnCustomDurationFragment$initPresetRecyclerView$1$1
            {
                super(3);
            }

            @Override // yf0.q
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartDurationAdapter.DurationItem durationItem, Integer num, Boolean bool) {
                invoke(durationItem, num.intValue(), bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(SmartDurationAdapter.DurationItem data, int i11, boolean z11) {
                j.h(data, "data");
                boolean z12 = data.getItemType() == SmartDurationAdapter.DurationType.CUSTOM;
                TimeMinSecSelectView timeMinSecSelectView = TurnOnCustomDurationFragment.jd(this.this$0).f35962c;
                j.g(timeMinSecSelectView, "mBinding.timeMinSecSelect");
                timeMinSecSelectView.setVisibility(z12 ? 0 : 8);
            }
        });
        this.mDurationAdapter = smartDurationAdapter;
        RecyclerView recyclerView = ((FragmentTurnOnCustomDurationBinding) getMBinding()).f35961b;
        SmartDurationAdapter smartDurationAdapter2 = this.mDurationAdapter;
        if (smartDurationAdapter2 == null) {
            j.y("mDurationAdapter");
            smartDurationAdapter2 = null;
        }
        recyclerView.setAdapter(smartDurationAdapter2);
        a aVar3 = this.mHost;
        if (aVar3 != null) {
            ((FragmentTurnOnCustomDurationBinding) getMBinding()).f35962c.setSecondOfTime(aVar3.j6());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void pd() {
        SmartDurationAdapter smartDurationAdapter = this.mDurationAdapter;
        if (smartDurationAdapter == null) {
            j.y("mDurationAdapter");
            smartDurationAdapter = null;
        }
        SmartDurationAdapter.DurationItem durationItemT = smartDurationAdapter.t();
        if (durationItemT == null) {
            return;
        }
        int i11 = b.f57534a[durationItemT.getItemType().ordinal()];
        if (i11 == 1) {
            a aVar = this.mHost;
            if (aVar != null) {
                aVar.u9(durationItemT.getTime());
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        int secondOfTime = ((FragmentTurnOnCustomDurationBinding) getMBinding()).f35962c.getSecondOfTime();
        a aVar2 = this.mHost;
        if (aVar2 != null) {
            aVar2.u9(secondOfTime);
        }
    }

    private final void qd() {
        a aVar = this.mHost;
        SmartDurationAdapter smartDurationAdapter = null;
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.j7()) : null;
        if (numValueOf != null) {
            SmartDurationAdapter smartDurationAdapter2 = this.mDurationAdapter;
            if (smartDurationAdapter2 == null) {
                j.y("mDurationAdapter");
            } else {
                smartDurationAdapter = smartDurationAdapter2;
            }
            smartDurationAdapter.A(numValueOf.intValue(), new l<Integer, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.common.TurnOnCustomDurationFragment$selectCurrentDuration$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                    invoke(num.intValue());
                    return pf0.j.f86523a;
                }

                public final void invoke(int i11) {
                    TurnOnCustomDurationFragment.jd(this.this$0).f35962c.setSecondOfTime(i11);
                }
            });
            return;
        }
        SmartDurationAdapter smartDurationAdapter3 = this.mDurationAdapter;
        if (smartDurationAdapter3 == null) {
            j.y("mDurationAdapter");
        } else {
            smartDurationAdapter = smartDurationAdapter3;
        }
        smartDurationAdapter.y(0);
    }

    @Override // com.tplink.iot.devicecommon.view.bottomsheet.IoTMVVMBaseBottomSheetFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f57533r.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_turn_on_custom_duration;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).skipCollapsed(true).topRoundCorner(false).noDim(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        ((FragmentTurnOnCustomDurationBinding) getMBinding()).d(this);
        kd();
        qd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        a aVar = null;
        a aVar2 = context instanceof a ? (a) context : null;
        if (aVar2 == null) {
            LifecycleOwner parentFragment = getParentFragment();
            if (parentFragment instanceof a) {
                aVar = (a) parentFragment;
            }
        } else {
            aVar = aVar2;
        }
        this.mHost = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.bottomsheet.IoTMVVMBaseBottomSheetFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        j.h(dialog, "dialog");
        super.onDismiss(dialog);
        pd();
    }
}
