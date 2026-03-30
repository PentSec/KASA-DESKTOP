package com.tplink.hellotp.features.devicesettings.camera.soptlight;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.SpotlightTime;
import dg.a;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pn.d;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: SpotlightSettingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 82\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u0004:\u00019B\u0007¢\u0006\u0004\b6\u00107J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J&\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0006\u0010\u0017\u001a\u00020\bJ\b\u0010\u0018\u001a\u00020\bH\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\nH\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\nH\u0016R\u0016\u0010!\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u0016\u0010#\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010%\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010 R\u0016\u0010'\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010 R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u0006:"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/soptlight/SpotlightSettingFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Ldg/b;", "Ldg/a;", "Lpn/d;", "Lcom/tplinkra/iot/devices/camera/SpotlightTime;", "Dd", "time", "Lpf0/j;", "Gd", "", "show", "L6", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Ed", "onStart", "Cd", "onBackPressed", "Fb", "i", "succeed", "Eg", "Lcom/tplink/hellotp/ui/CheckableContainerLayout;", "Lcom/tplink/hellotp/ui/CheckableContainerLayout;", "forceTime5", "k", "forceTime10", "o", "forceTime15", "p", "forceTime30", "Lcom/tplink/hellotp/ui/c;", "q", "Lcom/tplink/hellotp/ui/c;", "checkableRadioGroup", "Lcom/tplinkra/iot/devices/DeviceContext;", "r", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "s", "Z", "consumed", "v", "Lcom/tplinkra/iot/devices/camera/SpotlightTime;", "spotlightTime", "<init>", "()V", "x", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SpotlightSettingFragment extends AbstractMvpFragment<dg.b, a> implements dg.b, d {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private CheckableContainerLayout forceTime5;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private CheckableContainerLayout forceTime10;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private CheckableContainerLayout forceTime15;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private CheckableContainerLayout forceTime30;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private c checkableRadioGroup;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean consumed;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private SpotlightTime spotlightTime;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f16792w = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.soptlight.SpotlightSettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SpotlightSettingFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/soptlight/SpotlightSettingFragment$a;", "", "", "deviceId", "Lcom/tplinkra/iot/devices/camera/SpotlightTime;", "spotlightTime", "Lcom/tplink/hellotp/features/devicesettings/camera/soptlight/SpotlightSettingFragment;", "a", "EXTRA_DEVICE_ID", "Ljava/lang/String;", "EXTRA_SPOTLIGHT_TIME", "", "FORCE_LAMP_TIME_10", "I", "FORCE_LAMP_TIME_15", "FORCE_LAMP_TIME_30", "FORCE_LAMP_TIME_5", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SpotlightSettingFragment a(String deviceId, SpotlightTime spotlightTime) {
            j.h(deviceId, "deviceId");
            SpotlightSettingFragment spotlightSettingFragment = new SpotlightSettingFragment();
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_DEVICE_ID", deviceId);
            if (spotlightTime != null) {
                bundle.putSerializable("EXTRA_SPOTLIGHT_TIME", spotlightTime);
            }
            spotlightSettingFragment.setArguments(bundle);
            return spotlightSettingFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SpotlightSettingFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16793a;

        static {
            int[] iArr = new int[SpotlightTime.values().length];
            try {
                iArr[SpotlightTime.FIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpotlightTime.TEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SpotlightTime.FIF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SpotlightTime.SIXTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f16793a = iArr;
        }
    }

    private final SpotlightTime Dd() {
        c cVar = this.checkableRadioGroup;
        if (cVar == null) {
            j.y("checkableRadioGroup");
            cVar = null;
        }
        int iD = cVar.d();
        return iD == i.force_time_5 ? SpotlightTime.FIVE : iD == i.force_time_10 ? SpotlightTime.TEN : iD == i.force_time_15 ? SpotlightTime.FIF : iD == i.force_time_30 ? SpotlightTime.SIXTY : SpotlightTime.FIVE;
    }

    private final void Gd(SpotlightTime spotlightTime) {
        int i11 = b.f16793a[spotlightTime.ordinal()];
        CheckableContainerLayout checkableContainerLayout = null;
        if (i11 == 1) {
            CheckableContainerLayout checkableContainerLayout2 = this.forceTime5;
            if (checkableContainerLayout2 == null) {
                j.y("forceTime5");
            } else {
                checkableContainerLayout = checkableContainerLayout2;
            }
            checkableContainerLayout.setChecked(true);
            return;
        }
        if (i11 == 2) {
            CheckableContainerLayout checkableContainerLayout3 = this.forceTime10;
            if (checkableContainerLayout3 == null) {
                j.y("forceTime10");
            } else {
                checkableContainerLayout = checkableContainerLayout3;
            }
            checkableContainerLayout.setChecked(true);
            return;
        }
        if (i11 == 3) {
            CheckableContainerLayout checkableContainerLayout4 = this.forceTime15;
            if (checkableContainerLayout4 == null) {
                j.y("forceTime15");
            } else {
                checkableContainerLayout = checkableContainerLayout4;
            }
            checkableContainerLayout.setChecked(true);
            return;
        }
        if (i11 != 4) {
            return;
        }
        CheckableContainerLayout checkableContainerLayout5 = this.forceTime30;
        if (checkableContainerLayout5 == null) {
            j.y("forceTime30");
        } else {
            checkableContainerLayout = checkableContainerLayout5;
        }
        checkableContainerLayout.setChecked(true);
    }

    private final void L6(boolean z11) {
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG", true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG");
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        Bundle arguments = getArguments();
        boolean z11 = false;
        if (arguments != null && arguments.containsKey("EXTRA_DEVICE_ID")) {
            z11 = true;
        }
        if (z11) {
            Bundle arguments2 = getArguments();
            this.deviceContext = this.f21517a.c().z(arguments2 != null ? arguments2.getString("EXTRA_DEVICE_ID") : null);
        }
        IOTContext iotContext = td0.c.i(zd0.a.s(getContext()), this.deviceContext);
        DeviceContext deviceContext = this.deviceContext;
        j.g(iotContext, "iotContext");
        return new dg.c(deviceContext, iotContext);
    }

    public final void Ed() {
        CheckableContainerLayout checkableContainerLayout = this.forceTime5;
        CheckableContainerLayout checkableContainerLayout2 = null;
        if (checkableContainerLayout == null) {
            j.y("forceTime5");
            checkableContainerLayout = null;
        }
        gh.a aVar = new gh.a(checkableContainerLayout);
        b.C0502b c0502b = new b.C0502b();
        Resources resources = getResources();
        int i11 = p.dimmer_settings_min;
        aVar.a(c0502b.o(resources.getString(i11, "5")).n());
        CheckableContainerLayout checkableContainerLayout3 = this.forceTime10;
        if (checkableContainerLayout3 == null) {
            j.y("forceTime10");
            checkableContainerLayout3 = null;
        }
        new gh.a(checkableContainerLayout3).a(new b.C0502b().o(getResources().getString(i11, "10")).n());
        CheckableContainerLayout checkableContainerLayout4 = this.forceTime15;
        if (checkableContainerLayout4 == null) {
            j.y("forceTime15");
            checkableContainerLayout4 = null;
        }
        new gh.a(checkableContainerLayout4).a(new b.C0502b().o(getResources().getString(i11, "15")).n());
        CheckableContainerLayout checkableContainerLayout5 = this.forceTime30;
        if (checkableContainerLayout5 == null) {
            j.y("forceTime30");
            checkableContainerLayout5 = null;
        }
        new gh.a(checkableContainerLayout5).a(new b.C0502b().o(getResources().getString(i11, "30")).n());
        View[] viewArr = new View[4];
        CheckableContainerLayout checkableContainerLayout6 = this.forceTime5;
        if (checkableContainerLayout6 == null) {
            j.y("forceTime5");
            checkableContainerLayout6 = null;
        }
        viewArr[0] = checkableContainerLayout6;
        CheckableContainerLayout checkableContainerLayout7 = this.forceTime10;
        if (checkableContainerLayout7 == null) {
            j.y("forceTime10");
            checkableContainerLayout7 = null;
        }
        viewArr[1] = checkableContainerLayout7;
        CheckableContainerLayout checkableContainerLayout8 = this.forceTime15;
        if (checkableContainerLayout8 == null) {
            j.y("forceTime15");
            checkableContainerLayout8 = null;
        }
        viewArr[2] = checkableContainerLayout8;
        CheckableContainerLayout checkableContainerLayout9 = this.forceTime30;
        if (checkableContainerLayout9 == null) {
            j.y("forceTime30");
        } else {
            checkableContainerLayout2 = checkableContainerLayout9;
        }
        viewArr[3] = checkableContainerLayout2;
        this.checkableRadioGroup = new c(viewArr);
    }

    @Override // dg.b
    public void Eg(boolean z11) {
        this.consumed = true;
        L6(false);
        if (!z11 && getActivity() != null) {
            Toast.makeText(getActivity(), getString(p.error_try_again_later), 0).show();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // dg.b
    public void Fb(SpotlightTime time) {
        j.h(time, "time");
        qb.a.b().c(time);
        L6(false);
        Gd(time);
    }

    public void _$_clearFindViewByIdCache() {
        this.f16792w.clear();
    }

    @Override // dg.b
    public void i() {
        View view = getView();
        if (view != null) {
            L6(false);
            Snackbar.make(view, getString(p.text_something_went_wrong), 0).show();
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (this.f22611g != 0 && !this.consumed) {
            L6(true);
            getPresenter().P3(Dd());
        }
        return !this.consumed;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_layout_spotlight_setting, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.spotlightTime == null) {
            L6(true);
            ((a) this.f22611g).y5();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(i.force_time_5);
        j.g(viewFindViewById, "view.findViewById(R.id.force_time_5)");
        this.forceTime5 = (CheckableContainerLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(i.force_time_10);
        j.g(viewFindViewById2, "view.findViewById(R.id.force_time_10)");
        this.forceTime10 = (CheckableContainerLayout) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(i.force_time_15);
        j.g(viewFindViewById3, "view.findViewById(R.id.force_time_15)");
        this.forceTime15 = (CheckableContainerLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(i.force_time_30);
        j.g(viewFindViewById4, "view.findViewById(R.id.force_time_30)");
        this.forceTime30 = (CheckableContainerLayout) viewFindViewById4;
        Ed();
        Bundle arguments = getArguments();
        boolean z11 = false;
        if (arguments != null && arguments.containsKey("EXTRA_SPOTLIGHT_TIME")) {
            z11 = true;
        }
        if (z11) {
            Bundle arguments2 = getArguments();
            this.spotlightTime = (SpotlightTime) (arguments2 != null ? arguments2.getSerializable("EXTRA_SPOTLIGHT_TIME") : null);
        }
        SpotlightTime spotlightTime = this.spotlightTime;
        if (spotlightTime != null) {
            Gd(spotlightTime);
        }
    }
}
