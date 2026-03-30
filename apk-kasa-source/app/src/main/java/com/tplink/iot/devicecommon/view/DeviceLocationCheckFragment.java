package com.tplink.iot.devicecommon.view;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.iot.base.BaseLocationFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceLocationCheckFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000f2\u00020\u0001:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment;", "Lcom/tplink/iot/base/BaseLocationFragment;", "Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment$b;", "callback", "Lpf0/j;", "qd", "Yc", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "pd", "d", "Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment$b;", "mCallback", "<init>", "()V", "f", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceLocationCheckFragment extends BaseLocationFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private b mCallback;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f39137e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.view.DeviceLocationCheckFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceLocationCheckFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment$a;", "", "Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment$b;", "callback", "Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final DeviceLocationCheckFragment a(b callback) {
            kotlin.jvm.internal.j.h(callback, "callback");
            DeviceLocationCheckFragment deviceLocationCheckFragment = new DeviceLocationCheckFragment();
            deviceLocationCheckFragment.qd(callback);
            return deviceLocationCheckFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DeviceLocationCheckFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment$b;", "", "Lpf0/j;", "C1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void C1();
    }

    @Override // com.tplink.iot.base.BaseLocationFragment
    public void Yc() {
        b bVar = this.mCallback;
        if (bVar != null) {
            bVar.C1();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f39137e.clear();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void pd(AppCompatActivity activity) {
        kotlin.jvm.internal.j.h(activity, "activity");
        if (activity.getSupportFragmentManager().findFragmentByTag("DeviceLocationCheckFragment") != null) {
            return;
        }
        activity.getSupportFragmentManager().beginTransaction().add(this, "DeviceLocationCheckFragment").commitAllowingStateLoss();
    }

    public final void qd(b callback) {
        kotlin.jvm.internal.j.h(callback, "callback");
        this.mCallback = callback;
    }
}
