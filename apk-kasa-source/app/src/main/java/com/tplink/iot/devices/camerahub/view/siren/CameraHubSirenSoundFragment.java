package com.tplink.iot.devices.camerahub.view.siren;

import android.content.Context;
import android.view.View;
import android.widget.SeekBar;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.extension.w;
import com.tplink.iot.databinding.FragmentCameraHubSirenSoundBinding;
import com.tplink.iot.devices.camerahub.adapter.SirenTypeAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.camerahub.SetSirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtapocameranetwork.model.camerahub.SirenTypeList;
import com.tplink.libtapocameranetwork.model.camerahub.SirenVolume;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.s;
import vq.SirenTypeItem;
import ze0.q;

/* JADX INFO: compiled from: CameraHubSirenSoundFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001@B\u0007¢\u0006\u0004\b=\u0010>J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0002J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\b\u0010\u001c\u001a\u00020\u0007H\u0016J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016J\"\u0010%\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H\u0016J\u0012\u0010&\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\u0012\u0010'\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\b\u0010(\u001a\u00020#H\u0016R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006A"}, d2 = {"Lcom/tplink/iot/devices/camerahub/view/siren/CameraHubSirenSoundFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraHubSirenSoundBinding;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Lcom/tplink/iot/devices/camerahub/adapter/SirenTypeAdapter$a;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;", "sirenTypeList", "Lpf0/j;", "me", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "sirenConfig", "Ld", "Lvq/a;", "item", "", "timeLeft", "Dd", "de", "", "volume", "Cd", NotificationCompat.CATEGORY_PROGRESS, "Od", "Gd", "Landroid/content/Context;", "context", "onAttach", "getLayoutId", "initView", "Zc", "D7", "i8", "d9", "Landroid/widget/SeekBar;", "seekBar", "", "fromUser", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "onBackPressed", "Lcom/tplink/iot/devices/camerahub/view/siren/i;", "i", "Lcom/tplink/iot/devices/camerahub/view/siren/i;", "mHost", "Lcom/tplink/iot/devices/camerahub/adapter/SirenTypeAdapter;", "k", "Lcom/tplink/iot/devices/camerahub/adapter/SirenTypeAdapter;", "mSirenTypeAdapter", "o", "Z", "mSirenTypeListLoaded", "p", "Ljava/lang/String;", "mPendingSelectSirenType", "q", "mPreSirenTypeToListen", "Lio/reactivex/disposables/b;", "r", "Lio/reactivex/disposables/b;", "mPlaySirenDisposable", "<init>", "()V", "v", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubSirenSoundFragment extends IoTMVVMBaseFragment<FragmentCameraHubSirenSoundBinding> implements SeekBar.OnSeekBarChangeListener, SirenTypeAdapter.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private i mHost;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private SirenTypeAdapter mSirenTypeAdapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mSirenTypeListLoaded;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String mPendingSelectSirenType;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String mPreSirenTypeToListen;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mPlaySirenDisposable;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f39698s = new LinkedHashMap();

    private final int Cd(String volume) {
        if (kotlin.jvm.internal.j.c(volume, SirenVolume.LOW.getValue())) {
            return 0;
        }
        if (kotlin.jvm.internal.j.c(volume, SirenVolume.NORMAL.getValue())) {
            return 30;
        }
        return kotlin.jvm.internal.j.c(volume, SirenVolume.HIGH.getValue()) ? 60 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd(final SirenTypeItem sirenTypeItem, int i11) {
        qb0.a.q("CameraHub", "countdownToStopSiren timeLeft: " + i11);
        io.reactivex.disposables.b bVar = this.mPlaySirenDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
        q<Long> qVarO0 = q.f1(i11, TimeUnit.SECONDS).o0(bf0.a.a());
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenSoundFragment$countdownToStopSiren$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                qb0.a.q("CameraHub", "countdownToStopSiren doOnNext");
                sirenTypeItem.d(false);
                SirenTypeAdapter sirenTypeAdapter = this.mSirenTypeAdapter;
                if (sirenTypeAdapter == null) {
                    kotlin.jvm.internal.j.y("mSirenTypeAdapter");
                    sirenTypeAdapter = null;
                }
                sirenTypeAdapter.x(sirenTypeItem);
            }
        };
        this.mPlaySirenDisposable = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devices.camerahub.view.siren.p
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSirenSoundFragment.Ed(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final String Gd() {
        int iOd = Od(getMBinding().f31708b.getProgress());
        return iOd != 0 ? iOd != 30 ? iOd != 60 ? "" : SirenVolume.HIGH.getValue() : SirenVolume.NORMAL.getValue() : SirenVolume.LOW.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ld(SirenConfig sirenConfig) {
        if (sirenConfig == null) {
            return;
        }
        int iCd = Cd(sirenConfig.getVolume());
        w.b(getMBinding().f31708b, iCd);
        getMBinding().d(Integer.valueOf(iCd));
        if (!this.mSirenTypeListLoaded) {
            this.mPendingSelectSirenType = sirenConfig.getSirenType();
            return;
        }
        SirenTypeAdapter sirenTypeAdapter = null;
        this.mPendingSelectSirenType = null;
        SirenTypeAdapter sirenTypeAdapter2 = this.mSirenTypeAdapter;
        if (sirenTypeAdapter2 == null) {
            kotlin.jvm.internal.j.y("mSirenTypeAdapter");
        } else {
            sirenTypeAdapter = sirenTypeAdapter2;
        }
        sirenTypeAdapter.u(sirenConfig.getSirenType());
    }

    private final int Od(int progress) {
        if (progress >= 0 && progress < 16) {
            return 0;
        }
        if (16 <= progress && progress < 45) {
            return 30;
        }
        return 45 <= progress && progress < 61 ? 60 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(CameraHubSirenSoundFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mPreSirenTypeToListen = null;
    }

    private final void de() {
        String str = this.mPreSirenTypeToListen;
        if (str != null) {
            SirenTypeAdapter sirenTypeAdapter = this.mSirenTypeAdapter;
            if (sirenTypeAdapter == null) {
                kotlin.jvm.internal.j.y("mSirenTypeAdapter");
                sirenTypeAdapter = null;
            }
            sirenTypeAdapter.z(str, false);
        }
        i iVar = this.mHost;
        if (iVar == null) {
            return;
        }
        io.reactivex.disposables.b bVar = this.mPlaySirenDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
        String str2 = this.mPreSirenTypeToListen;
        if (str2 != null) {
            iVar.Id(OptionSwitch.OFF.getRaw(), str2).A(new df0.a() { // from class: com.tplink.iot.devices.camerahub.view.siren.l
                @Override // df0.a
                public final void run() {
                    CameraHubSirenSoundFragment.fe(this.f39709a);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(CameraHubSirenSoundFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mPreSirenTypeToListen = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void me(SirenTypeList sirenTypeList) {
        if (sirenTypeList == null) {
            return;
        }
        this.mSirenTypeListLoaded = true;
        List<String> sirenTypeList2 = sirenTypeList.getSirenTypeList();
        ArrayList arrayList = new ArrayList(s.s(sirenTypeList2, 10));
        Iterator<T> it = sirenTypeList2.iterator();
        while (it.hasNext()) {
            arrayList.add(new SirenTypeItem((String) it.next()));
        }
        SirenTypeAdapter sirenTypeAdapter = this.mSirenTypeAdapter;
        if (sirenTypeAdapter == null) {
            kotlin.jvm.internal.j.y("mSirenTypeAdapter");
            sirenTypeAdapter = null;
        }
        sirenTypeAdapter.y(arrayList);
        String str = this.mPendingSelectSirenType;
        if (str != null) {
            SirenTypeAdapter sirenTypeAdapter2 = this.mSirenTypeAdapter;
            if (sirenTypeAdapter2 == null) {
                kotlin.jvm.internal.j.y("mSirenTypeAdapter");
                sirenTypeAdapter2 = null;
            }
            sirenTypeAdapter2.u(str);
            this.mPendingSelectSirenType = null;
        }
    }

    @Override // com.tplink.iot.devices.camerahub.adapter.SirenTypeAdapter.a
    public void D7(final SirenTypeItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        qb0.a.q("CameraHub", "onPlay siren: " + item + ". preSiren: " + this.mPreSirenTypeToListen);
        i iVar = this.mHost;
        if (iVar == null) {
            return;
        }
        String str = this.mPreSirenTypeToListen;
        if (str != null) {
            if (!kotlin.jvm.internal.j.c(str, item.getTypeName())) {
                SirenTypeAdapter sirenTypeAdapter = this.mSirenTypeAdapter;
                if (sirenTypeAdapter == null) {
                    kotlin.jvm.internal.j.y("mSirenTypeAdapter");
                    sirenTypeAdapter = null;
                }
                sirenTypeAdapter.z(str, false);
            }
            io.reactivex.disposables.b bVar = this.mPlaySirenDisposable;
            if (bVar != null) {
                com.tplink.iot.Utils.extension.m.a(bVar);
            }
        }
        this.mPreSirenTypeToListen = item.getTypeName();
        q<SetSirenStatusResult> qVarO0 = iVar.Id(OptionSwitch.ON.getRaw(), item.getTypeName()).o0(bf0.a.a());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenSoundFragment$onPlay$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                item.d(false);
                SirenTypeAdapter sirenTypeAdapter2 = this.mSirenTypeAdapter;
                if (sirenTypeAdapter2 == null) {
                    kotlin.jvm.internal.j.y("mSirenTypeAdapter");
                    sirenTypeAdapter2 = null;
                }
                sirenTypeAdapter2.x(item);
            }
        };
        q<SetSirenStatusResult> qVarE = qVarO0.E(new df0.g() { // from class: com.tplink.iot.devices.camerahub.view.siren.m
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSirenSoundFragment.Sd(lVar, obj);
            }
        });
        final yf0.l<SetSirenStatusResult, pf0.j> lVar2 = new yf0.l<SetSirenStatusResult, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenSoundFragment$onPlay$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SetSirenStatusResult setSirenStatusResult) {
                invoke2(setSirenStatusResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SetSirenStatusResult setSirenStatusResult) {
                this.this$0.mPreSirenTypeToListen = item.getTypeName();
                CameraHubSirenSoundFragment cameraHubSirenSoundFragment = this.this$0;
                SirenTypeItem sirenTypeItem = item;
                Integer timeLeft = setSirenStatusResult.getTimeLeft();
                cameraHubSirenSoundFragment.Dd(sirenTypeItem, timeLeft != null ? timeLeft.intValue() : 5);
            }
        };
        this.mPlaySirenDisposable = qVarE.G(new df0.g() { // from class: com.tplink.iot.devices.camerahub.view.siren.n
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSirenSoundFragment.Wd(lVar2, obj);
            }
        }).L0();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<SirenConfig> liveDataEc;
        LiveData<SirenTypeList> liveDataH2;
        i iVar = this.mHost;
        if (iVar != null && (liveDataH2 = iVar.h2()) != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            final CameraHubSirenSoundFragment$subscribeToViewModel$1 cameraHubSirenSoundFragment$subscribeToViewModel$1 = new CameraHubSirenSoundFragment$subscribeToViewModel$1(this);
            liveDataH2.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.devices.camerahub.view.siren.j
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CameraHubSirenSoundFragment.je(cameraHubSirenSoundFragment$subscribeToViewModel$1, obj);
                }
            });
        }
        i iVar2 = this.mHost;
        if (iVar2 == null || (liveDataEc = iVar2.Ec()) == null) {
            return;
        }
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final CameraHubSirenSoundFragment$subscribeToViewModel$2 cameraHubSirenSoundFragment$subscribeToViewModel$2 = new CameraHubSirenSoundFragment$subscribeToViewModel$2(this);
        liveDataEc.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.devices.camerahub.view.siren.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubSirenSoundFragment.le(cameraHubSirenSoundFragment$subscribeToViewModel$2, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39698s.clear();
    }

    @Override // com.tplink.iot.devices.camerahub.adapter.SirenTypeAdapter.a
    public void d9(SirenTypeItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        de();
        i iVar = this.mHost;
        if (iVar != null) {
            iVar.a7(item.getTypeName());
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_hub_siren_sound;
    }

    @Override // com.tplink.iot.devices.camerahub.adapter.SirenTypeAdapter.a
    public void i8(SirenTypeItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        qb0.a.q("CameraHub", "onStop siren: " + item + ". preSiren: " + this.mPreSirenTypeToListen);
        i iVar = this.mHost;
        if (iVar == null) {
            return;
        }
        io.reactivex.disposables.b bVar = this.mPlaySirenDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
        iVar.Id(OptionSwitch.OFF.getRaw(), item.getTypeName()).A(new df0.a() { // from class: com.tplink.iot.devices.camerahub.view.siren.o
            @Override // df0.a
            public final void run() {
                CameraHubSirenSoundFragment.ce(this.f39712a);
            }
        }).L0();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        i iVar = this.mHost;
        if (iVar != null) {
            String string = getString(R.string.camera_hub_siren_sound_settings);
            kotlin.jvm.internal.j.g(string, "getString(R.string.camer…hub_siren_sound_settings)");
            iVar.Jb(string);
        }
        getMBinding().f31708b.setOnSeekBarChangeListener(this);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.j.g(viewLifecycleOwner, "viewLifecycleOwner");
        SirenTypeAdapter sirenTypeAdapter = new SirenTypeAdapter(contextRequireContext, viewLifecycleOwner);
        i iVar2 = this.mHost;
        sirenTypeAdapter.w(iVar2 != null ? iVar2.Of() : false);
        sirenTypeAdapter.v(this);
        this.mSirenTypeAdapter = sirenTypeAdapter;
        RecyclerView recyclerView = getMBinding().f31707a;
        SirenTypeAdapter sirenTypeAdapter2 = this.mSirenTypeAdapter;
        if (sirenTypeAdapter2 == null) {
            kotlin.jvm.internal.j.y("mSirenTypeAdapter");
            sirenTypeAdapter2 = null;
        }
        recyclerView.setAdapter(sirenTypeAdapter2);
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
        de();
        return super.onBackPressed();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        getMBinding().d(Integer.valueOf(Od(i11)));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (kotlin.jvm.internal.j.c(seekBar, getMBinding().f31708b)) {
            w.b(getMBinding().f31708b, Od(seekBar.getProgress()));
            de();
            i iVar = this.mHost;
            if (iVar != null) {
                iVar.U1(Gd());
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }
}
