package com.tplink.iot.devices.camerahub.view.siren;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.FragmentCameraHubSirenDurationBinding;
import com.tplink.iot.devices.camerahub.adapter.SirenDurationAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.s;
import yf0.q;

/* JADX INFO: compiled from: CameraHubSirenDurationFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b*\u0010+J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\u001a\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\b\u0010\u001a\u001a\u00020\u000bH\u0016R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010)\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010$¨\u0006."}, d2 = {"Lcom/tplink/iot/devices/camerahub/view/siren/CameraHubSirenDurationFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraHubSirenDurationBinding;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "sirenConfig", "Lpf0/j;", "Dd", "Ad", "le", "", "timeInSec", "", "smoothScroll", "de", "min", "Wd", "sec", "ce", "Cd", "Sd", "Landroid/content/Context;", "context", "onAttach", "getLayoutId", "initView", "Zc", "onBackPressed", "Lcom/tplink/iot/devices/camerahub/view/siren/i;", "i", "Lcom/tplink/iot/devices/camerahub/view/siren/i;", "mHost", "Lcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter;", "k", "Lcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter;", "mDurationAdapter", "o", "I", "mCustomDurationTime", "p", "mMinPickerScrollState", "q", "mSecPickerScrollState", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubSirenDurationFragment extends IoTMVVMBaseFragment<FragmentCameraHubSirenDurationBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private i mHost;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private SirenDurationAdapter mDurationAdapter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int mMinPickerScrollState;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int mSecPickerScrollState;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f39682r = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mCustomDurationTime = 300;

    /* JADX INFO: compiled from: CameraHubSirenDurationFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39683a;

        static {
            int[] iArr = new int[SirenDurationAdapter.SirenDurationType.values().length];
            try {
                iArr[SirenDurationAdapter.SirenDurationType.PRESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SirenDurationAdapter.SirenDurationType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f39683a = iArr;
        }
    }

    private final void Ad() {
        if (this.mMinPickerScrollState == 0 && this.mSecPickerScrollState == 0) {
            le();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Cd(int timeInSec) {
        if (timeInSec < 1) {
            return 1;
        }
        return timeInSec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd(SirenConfig sirenConfig) {
        if (sirenConfig == null) {
            return;
        }
        SirenDurationAdapter sirenDurationAdapter = this.mDurationAdapter;
        if (sirenDurationAdapter == null) {
            kotlin.jvm.internal.j.y("mDurationAdapter");
            sirenDurationAdapter = null;
        }
        sirenDurationAdapter.C(sirenConfig.getDuration(), new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenDurationFragment$handleSirenConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                CameraHubSirenDurationFragment cameraHubSirenDurationFragment = this.this$0;
                cameraHubSirenDurationFragment.mCustomDurationTime = cameraHubSirenDurationFragment.Cd(i11);
                CameraHubSirenDurationFragment cameraHubSirenDurationFragment2 = this.this$0;
                CameraHubSirenDurationFragment.fe(cameraHubSirenDurationFragment2, cameraHubSirenDurationFragment2.mCustomDurationTime, false, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(CameraHubSirenDurationFragment this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mMinPickerScrollState = i11;
        this$0.Ad();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(CameraHubSirenDurationFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.le();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(CameraHubSirenDurationFragment this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSecPickerScrollState = i11;
        this$0.Ad();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(CameraHubSirenDurationFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.le();
    }

    private final void Sd() {
        i iVar;
        SirenDurationAdapter sirenDurationAdapter = this.mDurationAdapter;
        if (sirenDurationAdapter == null) {
            kotlin.jvm.internal.j.y("mDurationAdapter");
            sirenDurationAdapter = null;
        }
        SirenDurationAdapter.DurationItem durationItemS = sirenDurationAdapter.s();
        int i11 = b.f39683a[durationItemS.getItemType().ordinal()];
        if (i11 != 1) {
            if (i11 == 2 && (iVar = this.mHost) != null) {
                iVar.h9(this.mCustomDurationTime, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenDurationFragment$saveSirenDuration$3
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        i iVar2 = this.this$0.mHost;
                        if (iVar2 != null) {
                            iVar2.Bb();
                        }
                    }
                }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenDurationFragment$saveSirenDuration$4
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        FragmentActivity activity = this.this$0.getActivity();
                        if (activity != null) {
                            final CameraHubSirenDurationFragment cameraHubSirenDurationFragment = this.this$0;
                            com.tplink.iot.Utils.extension.l.k(activity, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenDurationFragment$saveSirenDuration$4.1
                                {
                                    super(0);
                                }

                                @Override // yf0.a
                                public /* bridge */ /* synthetic */ pf0.j invoke() {
                                    invoke2();
                                    return pf0.j.f86523a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    i iVar2 = cameraHubSirenDurationFragment.mHost;
                                    if (iVar2 != null) {
                                        iVar2.Bb();
                                    }
                                }
                            });
                        }
                    }
                });
                return;
            }
            return;
        }
        i iVar2 = this.mHost;
        if (iVar2 != null) {
            iVar2.h9(durationItemS.getTime(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenDurationFragment$saveSirenDuration$1
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    i iVar3 = this.this$0.mHost;
                    if (iVar3 != null) {
                        iVar3.Bb();
                    }
                }
            }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenDurationFragment$saveSirenDuration$2
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    FragmentActivity activity = this.this$0.getActivity();
                    if (activity != null) {
                        final CameraHubSirenDurationFragment cameraHubSirenDurationFragment = this.this$0;
                        com.tplink.iot.Utils.extension.l.k(activity, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenDurationFragment$saveSirenDuration$2.1
                            {
                                super(0);
                            }

                            @Override // yf0.a
                            public /* bridge */ /* synthetic */ pf0.j invoke() {
                                invoke2();
                                return pf0.j.f86523a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                i iVar3 = cameraHubSirenDurationFragment.mHost;
                                if (iVar3 != null) {
                                    iVar3.Bb();
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    private final void Wd(int i11, boolean z11) {
        Integer numValueOf = Integer.valueOf(SirenDurationAdapter.INSTANCE.a().indexOf(Integer.valueOf(i11)));
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        NumberPickerView numberPickerView = getMBinding().f31692b;
        if (z11) {
            numberPickerView.a0(iIntValue, true);
        } else {
            numberPickerView.setValue(iIntValue);
        }
    }

    private final void ce(int i11, boolean z11) {
        Integer numValueOf = Integer.valueOf(SirenDurationAdapter.INSTANCE.b().indexOf(Integer.valueOf(i11)));
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 1;
        NumberPickerView numberPickerView = getMBinding().f31693c;
        if (z11) {
            numberPickerView.a0(iIntValue, true);
        } else {
            numberPickerView.setValue(iIntValue);
        }
    }

    private final void de(int i11, boolean z11) {
        int i12 = i11 / 60;
        int i13 = i11 % 60;
        Wd(i12, z11);
        ce(i13, z11);
        qb0.a.q("CameraHub", "selectTimePickerValue min: " + i12 + " sec: " + i13);
    }

    static /* synthetic */ void fe(CameraHubSirenDurationFragment cameraHubSirenDurationFragment, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        cameraHubSirenDurationFragment.de(i11, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void le() {
        String contentByCurrValue = getMBinding().f31692b.getContentByCurrValue();
        kotlin.jvm.internal.j.g(contentByCurrValue, "mBinding.npvDurationMin.contentByCurrValue");
        Integer numK = s.k(contentByCurrValue);
        if (numK != null) {
            int iIntValue = numK.intValue();
            String contentByCurrValue2 = getMBinding().f31693c.getContentByCurrValue();
            kotlin.jvm.internal.j.g(contentByCurrValue2, "mBinding.npvDurationSec.contentByCurrValue");
            Integer numK2 = s.k(contentByCurrValue2);
            if (numK2 != null) {
                int iIntValue2 = (iIntValue * 60) + numK2.intValue();
                if (iIntValue2 < 1) {
                    de(1, true);
                    iIntValue2 = 1;
                }
                this.mCustomDurationTime = iIntValue2;
                qb0.a.q("CameraHub", "setCustomAlarmTime time: " + this.mCustomDurationTime + " seconds");
            }
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<SirenConfig> liveDataEc;
        i iVar = this.mHost;
        if (iVar == null || (liveDataEc = iVar.Ec()) == null) {
            return;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final CameraHubSirenDurationFragment$subscribeToViewModel$1 cameraHubSirenDurationFragment$subscribeToViewModel$1 = new CameraHubSirenDurationFragment$subscribeToViewModel$1(this);
        liveDataEc.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.devices.camerahub.view.siren.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubSirenDurationFragment.je(cameraHubSirenDurationFragment$subscribeToViewModel$1, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39682r.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_hub_siren_duration;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        i iVar = this.mHost;
        if (iVar != null) {
            String string = getString(R.string.camera_hub_siren_duration);
            kotlin.jvm.internal.j.g(string, "getString(R.string.camera_hub_siren_duration)");
            iVar.Jb(string);
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        SirenDurationAdapter sirenDurationAdapter = new SirenDurationAdapter(contextRequireContext);
        sirenDurationAdapter.x(new q<SirenDurationAdapter.DurationItem, Integer, Boolean, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenDurationFragment$initView$1$1
            {
                super(3);
            }

            @Override // yf0.q
            public /* bridge */ /* synthetic */ pf0.j invoke(SirenDurationAdapter.DurationItem durationItem, Integer num, Boolean bool) {
                invoke(durationItem, num.intValue(), bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(SirenDurationAdapter.DurationItem data, int i11, boolean z11) {
                kotlin.jvm.internal.j.h(data, "data");
                LinearLayout linearLayout = this.this$0.getMBinding().f31691a;
                kotlin.jvm.internal.j.g(linearLayout, "mBinding.llTimePicker");
                linearLayout.setVisibility(data.getItemType() == SirenDurationAdapter.SirenDurationType.CUSTOM ? 0 : 8);
            }
        });
        this.mDurationAdapter = sirenDurationAdapter;
        RecyclerView recyclerView = getMBinding().f31694d;
        SirenDurationAdapter sirenDurationAdapter2 = this.mDurationAdapter;
        if (sirenDurationAdapter2 == null) {
            kotlin.jvm.internal.j.y("mDurationAdapter");
            sirenDurationAdapter2 = null;
        }
        recyclerView.setAdapter(sirenDurationAdapter2);
        NumberPickerView numberPickerView = getMBinding().f31692b;
        List<Integer> listA = SirenDurationAdapter.INSTANCE.a();
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        numberPickerView.S((String[]) arrayList.toArray(new String[0]));
        numberPickerView.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.iot.devices.camerahub.view.siren.a
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView2, int i11) {
                CameraHubSirenDurationFragment.Ed(this.f39699a, numberPickerView2, i11);
            }
        });
        numberPickerView.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.devices.camerahub.view.siren.b
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView2, int i11, int i12) {
                CameraHubSirenDurationFragment.Gd(this.f39700a, numberPickerView2, i11, i12);
            }
        });
        NumberPickerView numberPickerView2 = getMBinding().f31693c;
        List<Integer> listB = SirenDurationAdapter.INSTANCE.b();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(listB, 10));
        Iterator<T> it2 = listB.iterator();
        while (it2.hasNext()) {
            arrayList2.add(String.valueOf(((Number) it2.next()).intValue()));
        }
        numberPickerView2.S((String[]) arrayList2.toArray(new String[0]));
        numberPickerView2.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.iot.devices.camerahub.view.siren.c
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView3, int i11) {
                CameraHubSirenDurationFragment.Ld(this.f39701a, numberPickerView3, i11);
            }
        });
        numberPickerView2.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.devices.camerahub.view.siren.d
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView3, int i11, int i12) {
                CameraHubSirenDurationFragment.Od(this.f39702a, numberPickerView3, i11, i12);
            }
        });
        fe(this, 300, false, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        super.onAttach(context);
        i iVar = null;
        i iVar2 = context instanceof i ? (i) context : null;
        if (iVar2 == null) {
            LifecycleOwner parentFragment = getParentFragment();
            if (parentFragment instanceof i) {
                iVar = (i) parentFragment;
            }
        } else {
            iVar = iVar2;
        }
        this.mHost = iVar;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        Sd();
        return true;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
