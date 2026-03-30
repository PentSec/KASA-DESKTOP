package com.tplink.iot.view.smart.actionsetup.taskdevice.camera.alarm;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.RadioGroup;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.smart.SmartDurationAdapter;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.databinding.FragmentCameraSoundAlarmDurationBinding;
import com.tplink.iot.devicecommon.view.bottomsheet.IoTMVVMBaseBottomSheetFragment;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.smart.taskdevice.camera.CameraControlViewModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import eg0.d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.m;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import pf0.f;
import yf0.l;
import yf0.q;

/* JADX INFO: compiled from: CameraSoundAlarmDurationFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001<B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\nH\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\nH\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\u001a\u0010\u001a\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\nH\u0016J\u0012\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010\"\u001a\u00020!H\u0016R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u00105R\u0014\u00108\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u00105¨\u0006="}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/alarm/CameraSoundAlarmDurationFragment;", "Lcom/tplink/iot/devicecommon/view/bottomsheet/IoTMVVMBaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentCameraSoundAlarmDurationBinding;", "Landroid/view/View$OnClickListener;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "Lpf0/j;", "rd", "sd", "Ad", "Dd", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Cd", "seconds", "Ed", "td", "yd", "ud", "Landroid/content/Context;", "context", "onAttach", "getLayoutId", "initView", "Landroid/widget/RadioGroup;", MigrationParams.Trait.GROUP, "checkedId", "onCheckedChanged", "Landroid/view/View;", "v", "onClick", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/tplink/iot/viewmodel/smart/taskdevice/camera/CameraControlViewModel;", "p", "Lpf0/f;", "qd", "()Lcom/tplink/iot/viewmodel/smart/taskdevice/camera/CameraControlViewModel;", "mViewModel", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/alarm/a;", "q", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/alarm/a;", "mHost", "", "r", "[Ljava/lang/Integer;", "mCustomDurations", "Lcom/tplink/iot/adapter/smart/SmartDurationAdapter;", "s", "Lcom/tplink/iot/adapter/smart/SmartDurationAdapter;", "mDurationAdapter", "I", "mDefaultId", "w", "mCustomId", "<init>", "()V", "y", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraSoundAlarmDurationFragment extends IoTMVVMBaseBottomSheetFragment<FragmentCameraSoundAlarmDurationBinding> implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private a mHost;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private SmartDurationAdapter mDurationAdapter;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f57487x = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel = kotlin.b.b(new yf0.a<CameraControlViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.alarm.CameraSoundAlarmDurationFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CameraControlViewModel invoke() {
            CameraSoundAlarmDurationFragment cameraSoundAlarmDurationFragment = this.this$0;
            return (CameraControlViewModel) ((AndroidViewModel) new ViewModelProvider(cameraSoundAlarmDurationFragment, new CameraViewModelFactory(cameraSoundAlarmDurationFragment, cameraSoundAlarmDurationFragment.getMDeviceIdMD5())).get(CameraControlViewModel.class));
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Integer[] mCustomDurations = (Integer[]) CollectionsKt___CollectionsKt.o0(new d(5, 30)).toArray(new Integer[0]);

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultId = R.id.rb_default;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int mCustomId = R.id.rb_custom;

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.alarm.CameraSoundAlarmDurationFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraSoundAlarmDurationFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/alarm/CameraSoundAlarmDurationFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/alarm/CameraSoundAlarmDurationFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final CameraSoundAlarmDurationFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            return (CameraSoundAlarmDurationFragment) IoTMVVMBaseBottomSheetFragment.INSTANCE.a(new CameraSoundAlarmDurationFragment(), deviceIdMD5);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CameraSoundAlarmDurationFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57488a;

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
            f57488a = iArr;
        }
    }

    private final void Ad() {
        a aVar = this.mHost;
        int iQ8 = aVar != null ? aVar.Q8() : 5;
        if (!qd().getIsSupportDefaultSirenDuration()) {
            Cd(iQ8);
        } else if (iQ8 == 0) {
            Dd();
        } else {
            Cd(iQ8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Cd(int i11) {
        ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31848d.check(this.mCustomId);
        SmartDurationAdapter smartDurationAdapter = this.mDurationAdapter;
        if (smartDurationAdapter == null) {
            j.y("mDurationAdapter");
            smartDurationAdapter = null;
        }
        smartDurationAdapter.A(i11, new l<Integer, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.alarm.CameraSoundAlarmDurationFragment$selectCustomDuration$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i12) {
                this.this$0.Ed(i12);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Dd() {
        ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31848d.check(this.mDefaultId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Ed(int i11) {
        int iY = m.y(this.mCustomDurations, Integer.valueOf(i11));
        if (iY >= 0) {
            ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31852i.setValue(iY);
        } else {
            ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31852i.setValue(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentCameraSoundAlarmDurationBinding jd(CameraSoundAlarmDurationFragment cameraSoundAlarmDurationFragment) {
        return (FragmentCameraSoundAlarmDurationBinding) cameraSoundAlarmDurationFragment.getMBinding();
    }

    private final CameraControlViewModel qd() {
        return (CameraControlViewModel) this.mViewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void rd() {
        boolean isSupportDefaultSirenDuration = qd().getIsSupportDefaultSirenDuration();
        View view = ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31845a;
        j.g(view, "mBinding.dividerCustom");
        view.setVisibility(isSupportDefaultSirenDuration ? 0 : 8);
        if (isSupportDefaultSirenDuration) {
            RadioGroup initAlarmDurationOptions$lambda$0 = ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31848d;
            j.g(initAlarmDurationOptions$lambda$0, "initAlarmDurationOptions$lambda$0");
            initAlarmDurationOptions$lambda$0.setVisibility(0);
            initAlarmDurationOptions$lambda$0.setOnCheckedChangeListener(this);
            initAlarmDurationOptions$lambda$0.check(this.mDefaultId);
            return;
        }
        RadioGroup initAlarmDurationOptions$lambda$1 = ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31848d;
        j.g(initAlarmDurationOptions$lambda$1, "initAlarmDurationOptions$lambda$1");
        initAlarmDurationOptions$lambda$1.setVisibility(8);
        initAlarmDurationOptions$lambda$1.check(this.mCustomId);
        NestedScrollView nestedScrollView = ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31847c;
        j.g(nestedScrollView, "mBinding.layoutCustom");
        nestedScrollView.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sd() {
        List<Integer> listL = r.l(5, 10, 30);
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        SmartDurationAdapter smartDurationAdapter = new SmartDurationAdapter(contextRequireContext);
        smartDurationAdapter.D(listL);
        smartDurationAdapter.y(0);
        smartDurationAdapter.x(new q<SmartDurationAdapter.DurationItem, Integer, Boolean, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.alarm.CameraSoundAlarmDurationFragment$initPresetsRecyclerView$1$1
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
                NumberPickerView numberPickerView = CameraSoundAlarmDurationFragment.jd(this.this$0).f31852i;
                j.g(numberPickerView, "mBinding.secPicker");
                numberPickerView.setVisibility(z12 ? 0 : 8);
            }
        });
        this.mDurationAdapter = smartDurationAdapter;
        RecyclerView recyclerView = ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31851g;
        SmartDurationAdapter smartDurationAdapter2 = this.mDurationAdapter;
        if (smartDurationAdapter2 == null) {
            j.y("mDurationAdapter");
            smartDurationAdapter2 = null;
        }
        recyclerView.setAdapter(smartDurationAdapter2);
        Integer[] numArr = this.mCustomDurations;
        ArrayList arrayList = new ArrayList(numArr.length);
        for (Integer num : numArr) {
            arrayList.add(String.valueOf(num.intValue()));
        }
        ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31852i.S((String[]) arrayList.toArray(new String[0]));
        Ad();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void td() {
        if (!qd().getIsSupportDefaultSirenDuration()) {
            ud();
            return;
        }
        int checkedRadioButtonId = ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31848d.getCheckedRadioButtonId();
        if (checkedRadioButtonId == this.mDefaultId) {
            yd();
        } else if (checkedRadioButtonId == this.mCustomId) {
            ud();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ud() {
        SmartDurationAdapter smartDurationAdapter = this.mDurationAdapter;
        if (smartDurationAdapter == null) {
            j.y("mDurationAdapter");
            smartDurationAdapter = null;
        }
        SmartDurationAdapter.DurationItem durationItemT = smartDurationAdapter.t();
        if (durationItemT == null) {
            return;
        }
        int i11 = b.f57488a[durationItemT.getItemType().ordinal()];
        if (i11 == 1) {
            a aVar = this.mHost;
            if (aVar != null) {
                aVar.g5(durationItemT.getTime());
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        int iIntValue = this.mCustomDurations[((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31852i.getValue()].intValue();
        a aVar2 = this.mHost;
        if (aVar2 != null) {
            aVar2.g5(iIntValue);
        }
    }

    private final void yd() {
        a aVar = this.mHost;
        if (aVar != null) {
            aVar.g5(0);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.bottomsheet.IoTMVVMBaseBottomSheetFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f57487x.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_sound_alarm_duration;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).skipCollapsed(true).topRoundCorner(false).noDim(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).d(this);
        rd();
        sd();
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        if (j.c(radioGroup, ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31848d)) {
            NestedScrollView nestedScrollView = ((FragmentCameraSoundAlarmDurationBinding) getMBinding()).f31847c;
            j.g(nestedScrollView, "mBinding.layoutCustom");
            nestedScrollView.setVisibility(i11 == this.mCustomId ? 0 : 8);
        }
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
        td();
    }
}
