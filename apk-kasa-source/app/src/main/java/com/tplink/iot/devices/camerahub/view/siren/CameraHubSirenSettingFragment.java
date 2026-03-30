package com.tplink.iot.devices.camerahub.view.siren;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.FragmentCameraHubSirenSettingBinding;
import com.tplink.iot.devices.camerahub.adapter.SirenDurationAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraHubSirenSettingFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\u0012\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/devices/camerahub/view/siren/CameraHubSirenSettingFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraHubSirenSettingBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "sirenConfig", "Lpf0/j;", "jd", "D3", "U5", "", "getLayoutId", "Landroid/content/Context;", "context", "onAttach", "initView", "Landroid/view/View;", "v", "onClick", "Zc", "Lcom/tplink/iot/devices/camerahub/view/siren/i;", "i", "Lcom/tplink/iot/devices/camerahub/view/siren/i;", "mHost", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubSirenSettingFragment extends IoTMVVMBaseFragment<FragmentCameraHubSirenSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private i mHost;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f39690k = new LinkedHashMap();

    private final void D3() {
        i iVar = this.mHost;
        if (iVar != null) {
            iVar.D3();
        }
    }

    private final void U5() {
        i iVar = this.mHost;
        if (iVar != null) {
            iVar.U5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jd(SirenConfig sirenConfig) {
        if (sirenConfig == null) {
            return;
        }
        FragmentCameraHubSirenSettingBinding mBinding = getMBinding();
        SirenDurationAdapter.Companion companion = SirenDurationAdapter.INSTANCE;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        mBinding.e(companion.c(contextRequireContext, sirenConfig.getDuration()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<SirenConfig> liveDataEc;
        i iVar = this.mHost;
        if (iVar == null || (liveDataEc = iVar.Ec()) == null) {
            return;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final CameraHubSirenSettingFragment$subscribeToViewModel$1 cameraHubSirenSettingFragment$subscribeToViewModel$1 = new CameraHubSirenSettingFragment$subscribeToViewModel$1(this);
        liveDataEc.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.devices.camerahub.view.siren.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubSirenSettingFragment.kd(cameraHubSirenSettingFragment$subscribeToViewModel$1, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39690k.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_hub_siren_setting;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        getMBinding().d(this);
        i iVar = this.mHost;
        if (iVar != null) {
            String string = getString(R.string.camera_alarm_sound_siren);
            kotlin.jvm.internal.j.g(string, "getString(R.string.camera_alarm_sound_siren)");
            iVar.Jb(string);
        }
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

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_custom_siren_sounds) {
            D3();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_siren_duration) {
            U5();
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
