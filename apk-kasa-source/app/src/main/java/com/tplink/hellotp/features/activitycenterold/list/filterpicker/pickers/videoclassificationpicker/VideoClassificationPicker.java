package com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.videoclassificationpicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.features.featuretutorial.appfeature.AppFeatureTutorialActivity;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import gh.b;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class VideoClassificationPicker extends ConstraintLayout implements com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a<q9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q9.a f11664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CheckableContainerLayout f11665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CheckableContainerLayout f11666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j9.b f11667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q9.b f11668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.kasacare.featurechecker.a f11669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11670g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j9.c f11671i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private jh.a f11672k;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q9.a f11673a;

        a(q9.a aVar) {
            this.f11673a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoClassificationPicker.this.f11665b.toggle();
            this.f11673a.d(VideoClassificationPicker.this.f11665b.isChecked());
            VideoClassificationPicker.this.V();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VideoClassificationPicker.this.f11670g && VideoClassificationPicker.this.N()) {
                VideoClassificationPicker.this.O();
            } else {
                VideoClassificationPicker.this.S();
            }
        }
    }

    class c implements com.tplink.hellotp.features.kasacare.featurechecker.b {
        c() {
        }

        @Override // com.tplink.hellotp.features.kasacare.featurechecker.b
        public void a(boolean z11) {
            VideoClassificationPicker.this.f11670g = z11;
        }
    }

    public VideoClassificationPicker(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N() {
        return this.f11672k.c("PERSON_DETECTION").booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        this.f11666c.toggle();
        if (this.f11666c.isChecked()) {
            this.f11664a.b().add("person");
        } else {
            this.f11664a.b().remove("person");
        }
        V();
    }

    private void P() {
        this.f11670g = this.f11669f.b("kasacare.v3.features.person-detection.v1");
        this.f11669f.a("kasacare.v3.features.person-detection.v1", new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (this.f11671i != null) {
            this.f11671i.startActivity(AppFeatureTutorialActivity.Gh(getContext(), "PERSON_DETECTION"));
            this.f11672k.d("PERSON_DETECTION");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        this.f11668e.e(this.f11664a.b());
        this.f11668e.f(this.f11664a.c());
        if (this.f11668e.d()) {
            this.f11667d.c(this.f11668e);
        } else {
            this.f11667d.d(this.f11668e);
        }
    }

    private void setAllMotionAndSoundView(q9.a aVar) {
        this.f11665b.setChecked(aVar.c());
        new gh.a(this.f11665b).a(new b.C0502b().o(getResources().getString(p.app_wide_notification_settings_all_motion_and_sound)).r(i.checkable).q(h.selector_check_box_teal).p(new a(aVar)).n());
    }

    private void setPersonCheckableView(q9.a aVar) {
        this.f11666c.setChecked(aVar.b().contains("person"));
        new gh.a(this.f11666c).a(new b.C0502b().o(getResources().getString(p.app_wide_notification_settings_people)).r(i.checkable).q(this.f11670g ? h.selector_check_box_teal : h.ic_view_more_lock).p(new b()).n());
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void f(q9.a aVar) {
        this.f11664a = aVar;
        setAllMotionAndSoundView(aVar);
        setPersonCheckableView(aVar);
        V();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11665b = (CheckableContainerLayout) findViewById(i.show_all_motion_sound);
        this.f11666c = (CheckableContainerLayout) findViewById(i.show_person_clips);
        this.f11668e = new q9.b();
        this.f11669f = (com.tplink.hellotp.features.kasacare.featurechecker.a) x7.i.u().h().get(com.tplink.hellotp.features.kasacare.featurechecker.a.class);
        P();
        this.f11672k = (jh.a) x7.i.u().h().get(jh.a.class);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a
    public void setActivityFilterDelegate(j9.c cVar) {
        this.f11667d = cVar.q1();
        this.f11671i = cVar;
    }

    public VideoClassificationPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public q9.a getViewModel() {
        return this.f11664a;
    }

    public VideoClassificationPicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
