package com.tplink.iot.devices.camerahub.view.siren;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityCameraHubSirenSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.camerahub.utils.RxJavaTransformersKt;
import com.tplink.iot.devices.camerahub.viewmodel.siren.CameraHubSirenSettingViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtapocameranetwork.model.camerahub.SetSirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.camerahub.SirenTypeList;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import ze0.q;

/* JADX INFO: compiled from: CameraHubSirenSettingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001&B\u0007¢\u0006\u0004\b7\u00108J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006H\u0016J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J0\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\t2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001c2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001cH\u0016J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010$\u001a\u00020\u0010H\u0016R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001c\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00102¨\u0006:"}, d2 = {"Lcom/tplink/iot/devices/camerahub/view/siren/CameraHubSirenSettingActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityCameraHubSirenSettingBinding;", "Lcom/tplink/iot/devices/camerahub/view/siren/i;", "Lpf0/j;", "ih", "", "tag", "kh", "", "getLayoutId", "initView", "subscribeToViewModel", "loadData", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Jb", "D3", "U5", "Bb", "volume", "U1", "sirenType", "a7", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Lkotlin/Function0;", "onSuccess", "onFailure", "h9", "status", "Lze0/q;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SetSirenStatusResult;", "Id", "Of", "Lcom/tplink/iot/devices/camerahub/viewmodel/siren/CameraHubSirenSettingViewModel;", "a", "Lpf0/f;", "hh", "()Lcom/tplink/iot/devices/camerahub/viewmodel/siren/CameraHubSirenSettingViewModel;", "mViewModel", "Lcom/tplink/iot/devices/camerahub/view/siren/CameraHubSirenSettingFragment;", "b", "Lcom/tplink/iot/devices/camerahub/view/siren/CameraHubSirenSettingFragment;", "mSettingFragment", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "Ec", "()Landroidx/lifecycle/LiveData;", "sirenConfigLiveData", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;", ApplicationProtocolNames.HTTP_2, "sirenTypeListLiveData", "<init>", "()V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubSirenSettingActivity extends IoTMVVMBaseActivity<ActivityCameraHubSirenSettingBinding> implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CameraHubSirenSettingFragment mSettingFragment;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f39687c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<CameraHubSirenSettingViewModel>() { // from class: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenSettingActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CameraHubSirenSettingViewModel invoke() {
            CameraHubSirenSettingActivity cameraHubSirenSettingActivity = this.this$0;
            return (CameraHubSirenSettingViewModel) ((AndroidViewModel) new ViewModelProvider(cameraHubSirenSettingActivity, new CameraViewModelFactory(cameraHubSirenSettingActivity, cameraHubSirenSettingActivity.getMDeviceIdMD5())).get(CameraHubSirenSettingViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenSettingActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: CameraHubSirenSettingActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements yf0.l<p20.a<Integer>, pf0.j> {
        AnonymousClass1(Object obj) {
            super(1, obj, RxJavaTransformersKt.class, "showDialogForRequestEvent", "showDialogForRequestEvent(Landroid/app/Activity;Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;Lkotlin/jvm/functions/Function0;)V", 1);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Integer> aVar) {
            RxJavaTransformersKt.k((CameraHubSirenSettingActivity) this.receiver, aVar, null, 2, null);
        }
    }

    private final CameraHubSirenSettingViewModel hh() {
        return (CameraHubSirenSettingViewModel) this.mViewModel.getValue();
    }

    private final void ih() {
        this.mSettingFragment = (CameraHubSirenSettingFragment) IoTMVVMBaseFragment.INSTANCE.b(new CameraHubSirenSettingFragment(), getMDeviceIdMD5());
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        CameraHubSirenSettingFragment cameraHubSirenSettingFragment = this.mSettingFragment;
        if (cameraHubSirenSettingFragment == null) {
            kotlin.jvm.internal.j.y("mSettingFragment");
            cameraHubSirenSettingFragment = null;
        }
        fragmentTransactionBeginTransaction.add(R.id.fragment_container, cameraHubSirenSettingFragment, "CameraHubSirenSettingFragment").commit();
        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: com.tplink.iot.devices.camerahub.view.siren.g
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                CameraHubSirenSettingActivity.jh(this.f39705a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(CameraHubSirenSettingActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CameraHubSirenSettingFragment cameraHubSirenSettingFragment = this$0.mSettingFragment;
        if (cameraHubSirenSettingFragment == null) {
            kotlin.jvm.internal.j.y("mSettingFragment");
            cameraHubSirenSettingFragment = null;
        }
        if (cameraHubSirenSettingFragment.isVisible()) {
            this$0.setToolbarTitle(R.string.camera_alarm_sound_siren);
        }
    }

    private final void kh(String str) {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(str);
        CameraHubSirenSettingFragment cameraHubSirenSettingFragment = null;
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = kotlin.jvm.internal.j.c(str, "CameraHubSirenSoundFragment") ? new CameraHubSirenSoundFragment() : kotlin.jvm.internal.j.c(str, "CameraHubSirenDurationFragment") ? new CameraHubSirenDurationFragment() : null;
        }
        if (fragmentFindFragmentByTag == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", getMDeviceIdMD5());
        fragmentFindFragmentByTag.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right);
        CameraHubSirenSettingFragment cameraHubSirenSettingFragment2 = this.mSettingFragment;
        if (cameraHubSirenSettingFragment2 == null) {
            kotlin.jvm.internal.j.y("mSettingFragment");
        } else {
            cameraHubSirenSettingFragment = cameraHubSirenSettingFragment2;
        }
        fragmentTransactionBeginTransaction.hide(cameraHubSirenSettingFragment);
        if (fragmentFindFragmentByTag.isAdded()) {
            fragmentTransactionBeginTransaction.show(fragmentFindFragmentByTag);
        } else {
            fragmentTransactionBeginTransaction.add(R.id.fragment_container, fragmentFindFragmentByTag, str);
        }
        fragmentTransactionBeginTransaction.addToBackStack(str);
        fragmentTransactionBeginTransaction.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void Bb() {
        getSupportFragmentManager().popBackStack();
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void D3() {
        kh("CameraHubSirenSoundFragment");
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public LiveData<SirenConfig> Ec() {
        return hh().u();
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public q<SetSirenStatusResult> Id(String status, String sirenType) {
        kotlin.jvm.internal.j.h(status, "status");
        kotlin.jvm.internal.j.h(sirenType, "sirenType");
        SirenConfig sirenConfigS = hh().s();
        return hh().w(new SirenStatusParams(status, sirenType, sirenConfigS != null ? sirenConfigS.getVolume() : null, 0));
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void Jb(String title) {
        kotlin.jvm.internal.j.h(title, "title");
        setToolbarTitle(title);
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public boolean Of() {
        return false;
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void U1(String volume) {
        SirenConfig sirenConfigS;
        SirenConfig sirenConfigCopy$default;
        kotlin.jvm.internal.j.h(volume, "volume");
        if (!(!kotlin.jvm.internal.j.c(hh().s() != null ? r0.getVolume() : null, volume)) || (sirenConfigS = hh().s()) == null || (sirenConfigCopy$default = SirenConfig.copy$default(sirenConfigS, null, volume, 0, 5, null)) == null) {
            return;
        }
        CameraHubSirenSettingViewModel.z(hh(), sirenConfigCopy$default, null, null, 6, null);
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void U5() {
        kh("CameraHubSirenDurationFragment");
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f39687c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f39687c;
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

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void a7(String sirenType) {
        SirenConfig sirenConfigCopy$default;
        kotlin.jvm.internal.j.h(sirenType, "sirenType");
        SirenConfig sirenConfigS = hh().s();
        if (sirenConfigS == null || (sirenConfigCopy$default = SirenConfig.copy$default(sirenConfigS, sirenType, null, 0, 6, null)) == null) {
            return;
        }
        CameraHubSirenSettingViewModel.z(hh(), sirenConfigCopy$default, null, null, 6, null);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_camera_hub_siren_setting;
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public LiveData<SirenTypeList> h2() {
        return hh().v();
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void h9(int i11, yf0.a<pf0.j> aVar, yf0.a<pf0.j> aVar2) {
        SirenConfig sirenConfigCopy$default;
        SirenConfig sirenConfigS = hh().s();
        boolean z11 = false;
        if (sirenConfigS != null && i11 == sirenConfigS.getDuration()) {
            z11 = true;
        }
        if (z11) {
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        SirenConfig sirenConfigS2 = hh().s();
        if (sirenConfigS2 != null && (sirenConfigCopy$default = SirenConfig.copy$default(sirenConfigS2, null, null, i11, 3, null)) != null) {
            hh().y(sirenConfigCopy$default, aVar, aVar2);
        } else if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.camera_alarm_sound_siren);
        ih();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        hh().t();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MutableLiveData<p20.a<Integer>> mutableLiveDataR = hh().r();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        mutableLiveDataR.observe(this, new Observer() { // from class: com.tplink.iot.devices.camerahub.view.siren.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubSirenSettingActivity.lh(anonymousClass1, obj);
            }
        });
    }
}
