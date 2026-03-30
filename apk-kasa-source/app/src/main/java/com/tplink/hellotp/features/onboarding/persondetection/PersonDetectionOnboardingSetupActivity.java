package com.tplink.hellotp.features.onboarding.persondetection;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tplink.hellotp.domain.persondetection.PersonDetectionEnableWorker;
import com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.onboarding.persondetection.PersonDetectionOnboardingSetupActivity;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pn.a;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: PersonDetectionOnboardingSetupActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u000e\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\tH\u0002J\u0012\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0016R(\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/persondetection/PersonDetectionOnboardingSetupActivity;", "Lcom/tplink/hellotp/features/featuretutorial/AbstractFeatureTutorialActivity;", "Lpf0/j;", "Mh", "", PreviewAudio.AUDIO_ENABLE, "Hh", "Kh", "Jh", "Lcom/tplink/hellotp/features/onboarding/b;", "Ih", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "wh", "Lih/b;", "vh", "w", "Lcom/tplink/hellotp/features/onboarding/b;", "getOnboardingContext", "()Lcom/tplink/hellotp/features/onboarding/b;", "setOnboardingContext", "(Lcom/tplink/hellotp/features/onboarding/b;)V", "onboardingContext", "Lcom/tplinkra/iot/devices/DeviceContext;", "x", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "()V", "z", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PersonDetectionOnboardingSetupActivity extends AbstractFeatureTutorialActivity {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private b<?> onboardingContext;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f19158y = new LinkedHashMap();

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String A = PersonDetectionOnboardingSetupActivity.class.getSimpleName();
    private static final int B = a.a();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.persondetection.PersonDetectionOnboardingSetupActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PersonDetectionOnboardingSetupActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/persondetection/PersonDetectionOnboardingSetupActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplink/hellotp/features/onboarding/b;", "onboardingContext", "Lpf0/j;", "b", "", "REQUEST_CODE", "I", "a", "()I", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final int a() {
            return PersonDetectionOnboardingSetupActivity.B;
        }

        public final void b(Activity activity, b<?> onboardingContext) {
            j.h(activity, "activity");
            j.h(onboardingContext, "onboardingContext");
            Intent intent = new Intent(activity, (Class<?>) PersonDetectionOnboardingSetupActivity.class);
            d.c(intent, onboardingContext);
            activity.startActivityForResult(intent, a());
        }

        private Companion() {
        }
    }

    private final void Hh(boolean z11) throws Throwable {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            PersonDetectionEnableWorker.INSTANCE.a(this, deviceContext, z11);
        }
    }

    private final b<?> Ih() {
        if (getIntent() == null) {
            return null;
        }
        return d.a(getIntent());
    }

    private final void Jh() {
        w00.a.i(this);
    }

    private final void Kh() {
        TextView textView = (TextView) findViewById(i.button_link_text);
        textView.setText(getString(p.person_detection_ftt_skip_person_detection));
        textView.setOnClickListener(new View.OnClickListener() { // from class: vj.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                PersonDetectionOnboardingSetupActivity.Lh(this.f91622a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(PersonDetectionOnboardingSetupActivity this$0, View view) throws Throwable {
        j.h(this$0, "this$0");
        this$0.Hh(false);
        this$0.Jh();
    }

    private final void Mh() {
        int i11 = i.button_primary;
        ((TextViewPlus) _$_findCachedViewById(i11)).setText(getString(p.person_detection_ftt_enable_person_detection));
        ((TextViewPlus) _$_findCachedViewById(i11)).setOnClickListener(new View.OnClickListener() { // from class: vj.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                PersonDetectionOnboardingSetupActivity.Nh(this.f91621a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(PersonDetectionOnboardingSetupActivity this$0, View view) throws Throwable {
        j.h(this$0, "this$0");
        this$0.Hh(true);
        this$0.Jh();
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f19158y;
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

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b<?> bVarIh = Ih();
        this.onboardingContext = bVarIh;
        Object data = bVarIh != null ? bVarIh.getData() : null;
        this.deviceContext = data instanceof DeviceContext ? (DeviceContext) data : null;
        Ch();
        Mh();
        Kh();
    }

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity
    public ih.b vh() {
        return new jb.a();
    }

    @Override // com.tplink.hellotp.features.featuretutorial.AbstractFeatureTutorialActivity
    protected int wh() {
        return u7.j.activity_person_detection_feature_tutorial;
    }
}
