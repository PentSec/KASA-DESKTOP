package com.tplink.hellotp.features.device.detail.hubdevice.hublite;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor;
import com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import rb.b;
import rb.c;
import rb.d;
import zd0.a;

/* JADX INFO: compiled from: CameraHubLiteDetailFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0014J&\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/hubdevice/hublite/CameraHubLiteDetailFragment;", "Lcom/tplink/hellotp/features/device/detail/base/AbstractDetailFragment;", "Lrb/d;", "Lrb/c;", "Dd", "Lpf0/j;", "Od", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "<init>", "()V", "s", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubLiteDetailFragment extends AbstractDetailFragment<d, c<d>> {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f13873r = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.hubdevice.hublite.CameraHubLiteDetailFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraHubLiteDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/hubdevice/hublite/CameraHubLiteDetailFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/device/detail/hubdevice/hublite/CameraHubLiteDetailFragment;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final CameraHubLiteDetailFragment a(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            CameraHubLiteDetailFragment cameraHubLiteDetailFragment = new CameraHubLiteDetailFragment();
            cameraHubLiteDetailFragment.setArguments(bundle);
            return cameraHubLiteDetailFragment;
        }

        private Companion() {
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd */
    public c<d> i1() {
        AuthenticatingIOTDeviceInteractor iotDeviceInteractor = (AuthenticatingIOTDeviceInteractor) this.f21517a.h().get(AuthenticatingIOTDeviceInteractor.class);
        a aVarS = a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        j.g(iotDeviceInteractor, "iotDeviceInteractor");
        return new b(aVarS, iotDeviceInteractor);
    }

    public void _$_clearFindViewByIdCache() {
        this.f13873r.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_camera_hub_lite_detail, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment
    protected void Od() {
    }
}
