package com.tplink.hellotp.features.cvrsetting;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplink.hellotp.features.cvrsetting.SDCardStatusPrompter;
import com.tplink.hellotp.features.cvrsetting.enablecvr.EnableCVRFragment;
import com.tplink.hellotp.features.cvrsetting.formatsdcard.FormatSDCardFragment;
import com.tplink.hellotp.features.cvrsetting.howtoinsertsdcard.InsertSdCardFragment;
import com.tplink.hellotp.features.cvrsetting.howtoinsertsdcard.RemoveDoorbellFragment;
import com.tplink.hellotp.features.cvrsetting.imcompatiblesdcard.IncompatibleSDCardFragment;
import com.tplink.hellotp.features.cvrsetting.sdcardrequired.SDCardRequiredFragment;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: CVRSettingActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 E2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0001'B\u0007¢\u0006\u0004\bC\u0010DJ\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\n\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\b\u0010\u0014\u001a\u00020\u000bH\u0002J\b\u0010\u0015\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0012\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\u0006\u0010\u001d\u001a\u00020\u000bJ\b\u0010\u001e\u001a\u00020\u000bH\u0016J\b\u0010\u001f\u001a\u00020\u000bH\u0016J\b\u0010 \u001a\u00020\u000bH\u0016J\b\u0010!\u001a\u00020\u000bH\u0016J\b\u0010\"\u001a\u00020\u000bH\u0016J\u0010\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0016J\u0010\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0010H\u0016J\b\u0010(\u001a\u00020\u000bH\u0016J\b\u0010)\u001a\u00020\u000bH\u0016J\b\u0010*\u001a\u00020\u000bH\u0016J\b\u0010+\u001a\u00020\u000bH\u0016J\b\u0010,\u001a\u00020\u000bH\u0016J\b\u0010-\u001a\u00020\u000bH\u0016J\b\u0010.\u001a\u00020\u000bH\u0016J\b\u0010/\u001a\u00020\u000bH\u0016J\b\u00100\u001a\u00020\u000bH\u0016J\b\u00101\u001a\u00020\u000bH\u0016J\b\u00102\u001a\u00020\u000bH\u0016J\b\u00103\u001a\u00020\u000bH\u0016R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006F"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/CVRSettingActivity;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpActivity;", "Lcom/tplink/hellotp/features/cvrsetting/b;", "Lcom/tplink/hellotp/features/cvrsetting/a;", "Lcom/tplink/hellotp/features/cvrsetting/sdcardrequired/SDCardRequiredFragment$b;", "Lcom/tplink/hellotp/features/cvrsetting/SDCardStatusPrompter$b;", "Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardFragment$b;", "Lcom/tplink/hellotp/features/cvrsetting/imcompatiblesdcard/IncompatibleSDCardFragment$b;", "Lcom/tplink/hellotp/features/cvrsetting/enablecvr/EnableCVRFragment$b;", "Lcom/tplink/hellotp/features/cvrsetting/howtoinsertsdcard/RemoveDoorbellFragment$b;", "Lcom/tplink/hellotp/features/cvrsetting/howtoinsertsdcard/InsertSdCardFragment$b;", "Lpf0/j;", "yh", "uh", "Lcom/tplink/hellotp/features/onboarding/flow/OnboardingFlowControlState;", "xh", "", "fragmentTag", "Ch", "Bh", "Ah", "zh", "", "show", "L", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "vh", "wh", "onBackPressed", StreamFinish.StreamFinishReason.FINISH, "w3", "L4", "xb", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "sdCardStatus", "w2", "errorMsg", "a", "Md", "K9", "uc", "Tc", "Y", "M2", "P1", "p3", "I8", "pg", "v9", "sb", "Lon/c;", "k", "Lon/c;", "activityDelegate", "Lcom/tplinkra/iot/devices/DeviceContext;", "o", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/onboarding/b;", "p", "Lcom/tplink/hellotp/features/onboarding/b;", "onboardingContext", "q", "Z", "isOnbarding", "<init>", "()V", "s", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVRSettingActivity extends AbstractMvpActivity<b, a> implements b, SDCardRequiredFragment.b, SDCardStatusPrompter.b, FormatSDCardFragment.b, IncompatibleSDCardFragment.b, EnableCVRFragment.b, RemoveDoorbellFragment.b, InsertSdCardFragment.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f12481v = pn.a.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private on.c activityDelegate;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.features.onboarding.b<?> onboardingContext;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isOnbarding;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f12486r = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.cvrsetting.CVRSettingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CVRSettingActivity.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b \u0010!J(\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\rR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0014R\u0014\u0010\u001f\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019¨\u0006\""}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/CVRSettingActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplink/hellotp/features/onboarding/b;", "onboardingContext", "Lcom/tplink/hellotp/features/onboarding/flow/OnboardingFlowControlState;", "flowControlState", "Lpf0/j;", "d", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "e", "Landroid/content/Intent;", "b", "intent", "", "a", "", "REQUEST_CODE", "I", "c", "()I", "", "COMMON_PAGE_FRAGMENT_TAG", "Ljava/lang/String;", "EXTRA_CONTEXT_IS_ONBOARDING", "EXTRA_DEVICE_ID", "EXTRA_RESPONSE_CODE", "RESPONSE_CODE_FAILED", "RESPONSE_CODE_SUCCEED", "TAG_PROGRESS_DIALOG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final boolean a(Intent intent) {
            Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("COMMON_PAGE_FRAGMENT_TAGEXTRA_RESPONSE_CODE", -1)) : null;
            return numValueOf != null && numValueOf.intValue() == 100;
        }

        public final Intent b(Activity activity, DeviceContext deviceContext) {
            j.h(activity, "activity");
            j.h(deviceContext, "deviceContext");
            Intent intent = new Intent(activity, (Class<?>) CVRSettingActivity.class);
            intent.putExtra("EXTRA_DEVICE_ID", deviceContext.getDeviceId());
            return intent;
        }

        public final int c() {
            return CVRSettingActivity.f12481v;
        }

        public final void d(Activity activity, com.tplink.hellotp.features.onboarding.b<?> bVar, OnboardingFlowControlState onboardingFlowControlState) {
            if (activity == null || bVar == null) {
                return;
            }
            Intent intent = new Intent(activity, (Class<?>) CVRSettingActivity.class);
            com.tplink.hellotp.features.onboarding.d.c(intent, bVar);
            if (onboardingFlowControlState != null) {
                OnboardingFlowControlState.setFor(intent, onboardingFlowControlState);
            }
            intent.putExtra("EXTRA_CONTEXT_IS_ONBOARDING", true);
            activity.startActivityForResult(intent, c());
        }

        public final void e(Activity activity, DeviceContext deviceContext) {
            j.h(activity, "activity");
            j.h(deviceContext, "deviceContext");
            activity.startActivity(b(activity, deviceContext));
        }

        private Companion() {
        }
    }

    private final void Ah() {
        Bh();
    }

    private final void Bh() {
        if (!this.isOnbarding) {
            Intent intent = new Intent();
            intent.putExtra("COMMON_PAGE_FRAGMENT_TAGEXTRA_RESPONSE_CODE", 100);
            setResult(-1, intent);
            finish();
            return;
        }
        if (this.onboardingContext != null) {
            Intent intent2 = new Intent();
            com.tplink.hellotp.features.onboarding.d.c(intent2, this.onboardingContext);
            setResult(-1, intent2);
        }
        super.finish();
    }

    private final void Ch(String str) {
        Fragment fragmentB;
        SDCardRequiredFragment.Companion aVar = SDCardRequiredFragment.INSTANCE;
        on.c cVar = null;
        if (j.c(str, aVar.a())) {
            fragmentB = aVar.b(this.deviceContext, this);
        } else {
            FormatSDCardFragment.Companion aVar2 = FormatSDCardFragment.INSTANCE;
            if (j.c(str, aVar2.a())) {
                fragmentB = aVar2.b(this.deviceContext, this);
            } else {
                IncompatibleSDCardFragment.Companion companion = IncompatibleSDCardFragment.INSTANCE;
                if (j.c(str, companion.a())) {
                    fragmentB = companion.b(this);
                } else {
                    EnableCVRFragment.Companion companion2 = EnableCVRFragment.INSTANCE;
                    if (j.c(str, companion2.a())) {
                        fragmentB = companion2.b(this);
                    } else {
                        RemoveDoorbellFragment.Companion aVar3 = RemoveDoorbellFragment.INSTANCE;
                        if (j.c(str, aVar3.a())) {
                            fragmentB = aVar3.b(this);
                        } else {
                            InsertSdCardFragment.Companion aVar4 = InsertSdCardFragment.INSTANCE;
                            fragmentB = j.c(str, aVar4.a()) ? aVar4.b(this) : null;
                        }
                    }
                }
            }
        }
        if (fragmentB != null) {
            on.c cVar2 = this.activityDelegate;
            if (cVar2 == null) {
                j.y("activityDelegate");
            } else {
                cVar = cVar2;
            }
            cVar.o(fragmentB, str);
        }
    }

    private final void L(boolean z11) {
        if (z11) {
            ln.b.b(this, "COMMON_PAGE_FRAGMENT_TAG_PROGRESS_DIALOG");
        } else {
            ln.b.g(this, "COMMON_PAGE_FRAGMENT_TAG_PROGRESS_DIALOG");
        }
    }

    private final void uh() {
        if (!this.isOnbarding) {
            Ch(FormatSDCardFragment.INSTANCE.a());
        } else if (OnboardingFlowControlState.NAVIGATE_END_OF_STEP == xh()) {
            zh();
        } else {
            Ch(EnableCVRFragment.INSTANCE.a());
        }
    }

    private final OnboardingFlowControlState xh() {
        return OnboardingFlowControlState.extractFrom(getIntent());
    }

    private final void yh() {
        wh();
        uh();
    }

    private final void zh() {
        Ch(EnableCVRFragment.INSTANCE.a());
    }

    @Override // com.tplink.hellotp.features.cvrsetting.b
    public void I8() {
        L(false);
        Ch(IncompatibleSDCardFragment.INSTANCE.a());
    }

    @Override // com.tplink.hellotp.features.cvrsetting.SDCardStatusPrompter.b
    public void K9() {
        Ch(IncompatibleSDCardFragment.INSTANCE.a());
    }

    @Override // com.tplink.hellotp.features.cvrsetting.sdcardrequired.SDCardRequiredFragment.b
    public void L4() {
        onBackPressed();
    }

    @Override // com.tplink.hellotp.features.cvrsetting.enablecvr.EnableCVRFragment.b
    public void M2() {
        Ch(SDCardRequiredFragment.INSTANCE.a());
    }

    @Override // com.tplink.hellotp.features.cvrsetting.SDCardStatusPrompter.b
    public void Md() {
        Ch(FormatSDCardFragment.INSTANCE.a());
    }

    @Override // com.tplink.hellotp.features.cvrsetting.imcompatiblesdcard.IncompatibleSDCardFragment.b, com.tplink.hellotp.features.cvrsetting.enablecvr.EnableCVRFragment.b
    public void P1() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            getPresenter().i1(false, deviceContext);
        }
        Ah();
    }

    @Override // com.tplink.hellotp.features.cvrsetting.formatsdcard.FormatSDCardFragment.b
    public void Tc() {
        if (this.isOnbarding) {
            Ch(IncompatibleSDCardFragment.INSTANCE.a());
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("COMMON_PAGE_FRAGMENT_TAGEXTRA_RESPONSE_CODE", -100);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.hellotp.features.cvrsetting.imcompatiblesdcard.IncompatibleSDCardFragment.b
    public void Y() {
        L(true);
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            getPresenter().Q(deviceContext);
        }
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f12486r;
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

    @Override // com.tplink.hellotp.features.cvrsetting.b
    public void a(String errorMsg) {
        j.h(errorMsg, "errorMsg");
        String string = getString(p.summary_generic_error_text);
        j.g(string, "getString(R.string.summary_generic_error_text)");
        Snackbar.make((FrameLayout) _$_findCachedViewById(i.content), string, -1).show();
    }

    @Override // android.app.Activity
    public void finish() {
        on.c cVar = this.activityDelegate;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        if (cVar.f()) {
            return;
        }
        super.finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        on.c cVar = this.activityDelegate;
        on.c cVar2 = null;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        if (cVar.j(i.content)) {
            return;
        }
        on.c cVar3 = this.activityDelegate;
        if (cVar3 == null) {
            j.y("activityDelegate");
        } else {
            cVar2 = cVar3;
        }
        cVar2.n();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        on.c cVar = new on.c(this, "COMMON_PAGE_FRAGMENT_TAG");
        this.activityDelegate = cVar;
        cVar.i();
        setContentView(u7.j.activity_base_layout);
        yh();
    }

    @Override // com.tplink.hellotp.features.cvrsetting.enablecvr.EnableCVRFragment.b
    public void p3() {
        Intent intent = OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_END_OF_PREV_STEP);
        j.g(intent, "setFor(intent, Onboardin…AVIGATE_END_OF_PREV_STEP)");
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.tplink.hellotp.features.cvrsetting.b
    public void pg() {
        L(false);
    }

    @Override // com.tplink.hellotp.features.cvrsetting.howtoinsertsdcard.InsertSdCardFragment.b
    public void sb() {
        on.c cVar = this.activityDelegate;
        on.c cVar2 = null;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        cVar.n();
        on.c cVar3 = this.activityDelegate;
        if (cVar3 == null) {
            j.y("activityDelegate");
        } else {
            cVar2 = cVar3;
        }
        cVar2.n();
    }

    @Override // com.tplink.hellotp.features.cvrsetting.formatsdcard.FormatSDCardFragment.b
    public void uc() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            getPresenter().i1(true, deviceContext);
        }
        Ah();
    }

    @Override // com.tplink.hellotp.features.cvrsetting.howtoinsertsdcard.RemoveDoorbellFragment.b
    public void v9() {
        Ch(InsertSdCardFragment.INSTANCE.a());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    /* JADX INFO: renamed from: vh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a i1() {
        x7.i iVarU = x7.i.u();
        com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a querySDCardSettingInterActor = (com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a) iVarU.h().get(com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a.class);
        com.tplink.hellotp.domain.cvr.onoffswitch.a cvrSwitchInteractor = (com.tplink.hellotp.domain.cvr.onoffswitch.a) iVarU.h().get(com.tplink.hellotp.domain.cvr.onoffswitch.a.class);
        j.g(querySDCardSettingInterActor, "querySDCardSettingInterActor");
        j.g(cvrSwitchInteractor, "cvrSwitchInteractor");
        return new CVRSettingPresenter(querySDCardSettingInterActor, cvrSwitchInteractor);
    }

    @Override // com.tplink.hellotp.features.cvrsetting.b
    public void w2(SDCardStatus sdCardStatus) {
        DeviceContext deviceContext;
        j.h(sdCardStatus, "sdCardStatus");
        L(false);
        if (sdCardStatus == SDCardStatus.OK) {
            if (this.isOnbarding && (deviceContext = this.deviceContext) != null) {
                getPresenter().i1(true, deviceContext);
            }
            Ah();
            return;
        }
        Resources resources = getResources();
        j.g(resources, "resources");
        SDCardStatusPrompter sDCardStatusPrompter = new SDCardStatusPrompter(resources);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        j.g(supportFragmentManager, "supportFragmentManager");
        sDCardStatusPrompter.i(sdCardStatus, supportFragmentManager, this, this, this.deviceContext);
    }

    @Override // com.tplink.hellotp.features.cvrsetting.sdcardrequired.SDCardRequiredFragment.b
    public void w3() {
        L(true);
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            getPresenter().Q(deviceContext);
        }
    }

    public final void wh() {
        if (getIntent().hasExtra("EXTRA_CONTEXT_IS_ONBOARDING")) {
            this.isOnbarding = getIntent().getBooleanExtra("EXTRA_CONTEXT_IS_ONBOARDING", false);
        }
        if (getIntent().hasExtra("EXTRA_DEVICE_ID")) {
            this.deviceContext = this.f10589a.c().z(getIntent().getStringExtra("EXTRA_DEVICE_ID"));
        }
        com.tplink.hellotp.features.onboarding.b<?> bVarA = com.tplink.hellotp.features.onboarding.d.a(getIntent());
        this.onboardingContext = bVarA;
        Object data = bVarA != null ? bVarA.getData() : null;
        DeviceContext deviceContext = data instanceof DeviceContext ? (DeviceContext) data : null;
        if (deviceContext != null) {
            this.deviceContext = deviceContext;
        }
    }

    @Override // com.tplink.hellotp.features.cvrsetting.sdcardrequired.SDCardRequiredFragment.b
    public void xb() {
        Ch(RemoveDoorbellFragment.INSTANCE.a());
    }
}
