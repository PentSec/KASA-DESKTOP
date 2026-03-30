package com.tplink.hellotp.features.device.deviceavailability.base;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.PromiscuousSetupActivity;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.deviceavailability.RouterNeededBottomSheet;
import com.tplink.hellotp.features.device.deviceavailability.device.AddDeviceFragment;
import com.tplink.hellotp.features.device.deviceavailability.thirdparty.WorksWithKasaPositionFragment;
import com.tplink.hellotp.features.device.googledeeplink.GoogleDeepLinkActivity;
import com.tplink.hellotp.features.device.psecertification.PSECertificationJPActivity;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.features.onboarding.OnboardingCriteria;
import com.tplink.hellotp.features.onboarding.OnboardingDeviceActivity;
import com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlActivity;
import com.tplink.hellotp.features.setup.SoftAPSetupActivity;
import com.tplink.hellotp.features.setup.iotdevice.IOTDeviceSetupActivity;
import com.tplink.hellotp.features.thirdpartyintegration.Ifttt.IFTTTSetupActivity;
import com.tplink.hellotp.features.thirdpartyintegration.ThirdPartyIntegrationWebInstructionsFragment;
import com.tplink.hellotp.fragment.InstallInfoFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.s;
import com.tplink.hellotp.util.u;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import l00.c;
import od.a;
import u7.h;
import u7.p;

/* JADX INFO: compiled from: AbstractAddNewDeviceFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 A2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001BB\u0007¢\u0006\u0004\b?\u0010@J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u001c\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u0011\u001a\u00020\u0010H&J&\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\u001a\u0010\u001d\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0004J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0016J\u0010\u0010$\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0016J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\tH\u0016JQ\u0010.\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\t2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010*\u001a\u0004\u0018\u00010!2\u0006\u0010\r\u001a\u00020\f2\u001a\u0010-\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010+j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`,H\u0016¢\u0006\u0004\b.\u0010/J\u0010\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020!H\u0016J\u0010\u00103\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020!R\u0016\u00106\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006C"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/base/AbstractAddNewDeviceFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lod/b;", "Lod/a;", "Lpf0/j;", "Sd", "fe", "Lcom/tplink/hellotp/model/DeviceType;", "deviceType", "", "modelNumber", "ce", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "le", "Wd", "", "Ld", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Ed", "Cd", "de", "Od", "jb", "", "show", "f1", "Se", "h5", HitTask.PushType.MESSAGE, "B2", "authorizationUrl", "appToAppLinkUrl", AbstractAuthentication.isLinked, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "integrationIds", "Fa", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;Ljava/util/ArrayList;)V", "linked", "V7", "fromIntroduction", "je", "i", "I", "userNumDevices", "Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "k", "Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "Gd", "()Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "setKasaUserFormFactors", "(Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;)V", "kasaUserFormFactors", "<init>", "()V", "p", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractAddNewDeviceFragment extends AbstractMvpFragment<od.b, a> implements od.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f14732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f14733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f14734s;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int userNumDevices;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private KasaUserFormFactors kasaUserFormFactors;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f14737o = new LinkedHashMap();

    /* JADX INFO: compiled from: AbstractAddNewDeviceFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14738a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            try {
                iArr[AddDeviceViewType.AMAZON_ALEXA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AddDeviceViewType.GOOGLE_ASSISTANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_IFTTT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AddDeviceViewType.SAMSUNG_SMARTTHINGS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_ROUTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AddDeviceViewType.THIRD_PARTY_CONTACT_SENSOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AddDeviceViewType.THIRD_PARTY_DOOR_LOCK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AddDeviceViewType.THIRD_PARTY_MOTION_SENSOR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AddDeviceViewType.THIRD_PARTY_SMART_BULB.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_MOTION_SENSOR_100_ENABLED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_CONTACT_SENSOR_100_ENABLED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_RANGE_EXTENDER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_EXTENDER_SMART_PLUG.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_HUB_KH100.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE100.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE110.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_PLUG_KP125M.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_PLUG_EP25.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_SWITCH_KS205.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_SWITCH_KS225.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_SWITCH_KS240.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_SWITCH_HS200.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_SWITCH_HS220.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            f14738a = iArr;
        }
    }

    static {
        String simpleName = AbstractAddNewDeviceFragment.class.getSimpleName();
        j.g(simpleName, "AbstractAddNewDeviceFrag…nt::class.java.simpleName");
        f14732q = simpleName;
        f14733r = simpleName + ".TAG_TOO_MANY_DEVICES_FRAGMENT";
        String simpleName2 = u.class.getSimpleName();
        j.g(simpleName2, "ProgressDialogUtils::class.java.simpleName");
        f14734s = simpleName2;
    }

    public static /* synthetic */ void Dd(AbstractAddNewDeviceFragment abstractAddNewDeviceFragment, AddDeviceViewType addDeviceViewType, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addIOTDevice");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        abstractAddNewDeviceFragment.Cd(addDeviceViewType, str);
    }

    private final void Sd() {
        List<DeviceContext> savedDevices = this.f21517a.c().getSavedDevices();
        this.userNumDevices = savedDevices != null ? savedDevices.size() : 0;
    }

    private final void Wd(AddDeviceViewType addDeviceViewType) {
        if (addDeviceViewType != null) {
            int i11 = b.f14738a[addDeviceViewType.ordinal()];
            if (i11 == 1) {
                c.a();
                return;
            }
            if (i11 == 2) {
                c.e();
            } else if (i11 == 3) {
                c.f();
            } else {
                if (i11 != 4) {
                    return;
                }
                c.i();
            }
        }
    }

    private final void ce(DeviceType deviceType, String str) {
        Intent intent = new Intent(getContext(), (Class<?>) IOTDeviceSetupActivity.class);
        intent.putExtra("IOTDeviceSetupActivity.EXTRA_DEVICE_TYPE", deviceType.toString());
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("IOTDeviceSetupActivity.EXTRA_DEVICE_MODEL_NUMBER", str);
        }
        startActivity(intent);
    }

    private final void fe() {
        if (this.f21519c) {
            FragmentManager fragmentManager = getFragmentManager();
            Fragment fragmentFindFragmentByTag = fragmentManager != null ? fragmentManager.findFragmentByTag(f14733r) : null;
            if (fragmentFindFragmentByTag == null || !(fragmentFindFragmentByTag instanceof InstallInfoFragment)) {
                Bundle bundle = new Bundle();
                bundle.putString("InstallInfoFragment.ARGS_TITLE", getString(p.too_many_devices_title));
                bundle.putString("InstallInfoFragment.ARGS_MESSAGE", getString(p.too_many_devices_message));
                bundle.putInt("InstallInfoFragment.ARGS_RES_ID", h.too_many_devices);
                String string = getString(p.button_exit_setup);
                j.g(string, "getString(R.string.button_exit_setup)");
                String upperCase = string.toUpperCase();
                j.g(upperCase, "this as java.lang.String).toUpperCase()");
                bundle.putString("InstallInfoFragment.ARGS_BUTTON_TEXT", upperCase);
                InstallInfoFragment installInfoFragmentUd = InstallInfoFragment.ud(bundle);
                on.a aVar = (on.a) getActivity();
                if (aVar != null) {
                    aVar.L2(installInfoFragmentUd, AddDeviceFragment.INSTANCE.a());
                }
            }
        }
    }

    private final void le(AddDeviceViewType addDeviceViewType) {
        String strI = AnalyticsUtil.i(addDeviceViewType);
        if (TextUtils.isEmpty(strI) && addDeviceViewType.getPrimaryDisplayStringResId() != 0) {
            strI = getString(addDeviceViewType.getPrimaryDisplayStringResId());
        }
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("onboarding_begin").e("category", strI).h());
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("onboarding_end").e("category", strI).h());
    }

    @Override // od.b
    public void B2(String message) {
        j.h(message, "message");
        Toast.makeText(getContext(), message, 1).show();
    }

    public final void Cd(AddDeviceViewType addDeviceViewType, String str) {
        j.h(addDeviceViewType, "addDeviceViewType");
        if (this.userNumDevices >= 150) {
            fe();
            return;
        }
        if (td0.b.R(getContext())) {
            DeviceType deviceType = addDeviceViewType.getDeviceType();
            j.g(deviceType, "addDeviceViewType.deviceType");
            ce(deviceType, str);
        } else {
            DeviceType deviceType2 = addDeviceViewType.getDeviceType();
            j.g(deviceType2, "addDeviceViewType.deviceType");
            de(deviceType2);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a td() {
        rh.b userConsentPersistence = rh.b.f(getContext());
        e9.c accountSettingPersistence = e9.c.d(getContext());
        FragmentManager fragmentManager = getFragmentManager();
        zd0.a aVarT = zd0.a.t(this.f21517a);
        j.g(aVarT, "getAppConfig(app)");
        j.g(userConsentPersistence, "userConsentPersistence");
        j.g(accountSettingPersistence, "accountSettingPersistence");
        return new od.h(fragmentManager, aVarT, userConsentPersistence, accountSettingPersistence);
    }

    @Override // od.b
    public void Fa(String authorizationUrl, String appToAppLinkUrl, Boolean isLinked, AddDeviceViewType addDeviceViewType, ArrayList<String> integrationIds) {
        j.h(addDeviceViewType, "addDeviceViewType");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AccountlessControlActivity.INSTANCE.b(activity, authorizationUrl, appToAppLinkUrl, addDeviceViewType, integrationIds);
        }
    }

    /* JADX INFO: renamed from: Gd, reason: from getter */
    protected final KasaUserFormFactors getKasaUserFormFactors() {
        return this.kasaUserFormFactors;
    }

    public abstract int Ld();

    protected final void Od(AddDeviceViewType addDeviceViewType) {
        j.h(addDeviceViewType, "addDeviceViewType");
        ((a) this.f22611g).d6(getContext(), addDeviceViewType);
        Wd(addDeviceViewType);
    }

    @Override // od.b
    public void Se(boolean z11) {
        if (z11) {
            u.b(getActivity(), getFragmentManager(), getString(p.toast_waiting), f14734s);
        } else {
            u.a(getFragmentManager(), f14734s);
        }
    }

    @Override // od.b
    public void V7(boolean z11) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            GoogleDeepLinkActivity.INSTANCE.a(activity, z11);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f14737o.clear();
    }

    public final void de(DeviceType deviceType) {
        FragmentManager supportFragmentManager;
        j.h(deviceType, "deviceType");
        if (this.f21519c) {
            Bundle bundle = new Bundle();
            RouterNeededBottomSheet.Companion companion = RouterNeededBottomSheet.INSTANCE;
            bundle.putString(companion.a(), deviceType.getValue());
            RouterNeededBottomSheet routerNeededBottomSheetC = companion.c(bundle);
            FragmentActivity activity = getActivity();
            if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
                return;
            }
            routerNeededBottomSheetC.show(supportFragmentManager, companion.b());
        }
    }

    @Override // od.b
    public void f1(boolean z11) {
        if (z11) {
            u.b(getActivity(), getFragmentManager(), getString(p.connect_to_your_wifi_check_status), f14734s);
        } else {
            u.a(getFragmentManager(), f14734s);
        }
    }

    @Override // od.b
    public void h5(AddDeviceViewType addDeviceViewType) {
        FragmentActivity activity;
        j.h(addDeviceViewType, "addDeviceViewType");
        le(addDeviceViewType);
        switch (b.f14738a[addDeviceViewType.ordinal()]) {
            case 3:
                IFTTTSetupActivity.sh(getActivity());
                break;
            case 4:
                ThirdPartyIntegrationWebInstructionsFragment.Companion companion = ThirdPartyIntegrationWebInstructionsFragment.INSTANCE;
                ThirdPartyIntegrationWebInstructionsFragment thirdPartyIntegrationWebInstructionsFragmentD = companion.d(addDeviceViewType, false);
                FragmentManager fragmentManager = getFragmentManager();
                if (fragmentManager != null) {
                    thirdPartyIntegrationWebInstructionsFragmentD.show(fragmentManager, companion.c());
                }
                break;
            case 5:
                Intent intent = new Intent(getContext(), (Class<?>) SoftAPSetupActivity.class);
                intent.putExtra("SoftAPSetupActivity.EXTRA_DEVICE_TYPE", DeviceType.SMART_ROUTER.toString());
                startActivity(intent);
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                Dd(this, addDeviceViewType, null, 2, null);
                break;
            case 10:
                Cd(addDeviceViewType, DeviceRegistry.Sensor.MS100);
                break;
            case 11:
                Cd(addDeviceViewType, DeviceRegistry.Sensor.CS100);
                break;
            case 12:
                Intent intent2 = new Intent(getContext(), (Class<?>) PromiscuousSetupActivity.class);
                intent2.putExtra("PromiscuousSetupActivity.ARGS_CONFIG_FILE_TAG", "onboarding.json");
                startActivity(intent2);
                break;
            case 13:
                Intent intent3 = new Intent(getContext(), (Class<?>) SoftAPSetupActivity.class);
                intent3.putExtra("SoftAPSetupActivity.EXTRA_DEVICE_TYPE", DeviceType.EXTENDER_SMART_PLUG.toString());
                startActivity(intent3);
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
                i10.b.f77678b.u(getActivity(), addDeviceViewType.getModel());
                break;
            default:
                OnboardingDeviceActivity.zh(getActivity(), new OnboardingCriteria(addDeviceViewType.getValue(), false, false, null, null, 30, null));
                if (s.g(addDeviceViewType) && (activity = getActivity()) != null) {
                    activity.finish();
                    break;
                }
                break;
        }
    }

    @Override // od.b
    public void jb(AddDeviceViewType addDeviceViewType) {
        j.h(addDeviceViewType, "addDeviceViewType");
        startActivityForResult(PSECertificationJPActivity.xh(getContext(), addDeviceViewType), PSECertificationJPActivity.f15403p);
    }

    public final void je(boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("FROM_INTRODUCTION", z11);
        on.a aVar = (on.a) getActivity();
        if (aVar != null) {
            WorksWithKasaPositionFragment.Companion companion = WorksWithKasaPositionFragment.INSTANCE;
            aVar.L2(companion.b(bundle), companion.a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(Ld(), container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        if (getContext() != null) {
            KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) this.f21517a.h().get(KasaUserFormFactors.class);
            this.kasaUserFormFactors = kasaUserFormFactors;
            if (kasaUserFormFactors != null) {
                kasaUserFormFactors.init();
            }
        }
        Sd();
    }
}
