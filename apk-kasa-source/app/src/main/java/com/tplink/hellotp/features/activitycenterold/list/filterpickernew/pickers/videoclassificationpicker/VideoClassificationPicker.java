package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.videoclassificationpicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplinkra.iot.events.EventConstants;
import gh.b;
import java.util.ArrayList;
import r9.b;
import r9.c;
import u7.p;
import x7.i;
import x9.VideoClassificationModel;

/* JADX INFO: loaded from: classes3.dex */
public class VideoClassificationPicker extends ConstraintLayout implements com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a<w9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w9.a f11790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private gh.a f11791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f11792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f11793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private w9.b f11794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f11795f;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w9.a f11796a;

        a(w9.a aVar) {
            this.f11796a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VideoClassificationPicker.this.f11795f != null) {
                VideoClassificationPicker.this.f11795f.ba(this.f11796a);
            }
        }
    }

    public VideoClassificationPicker(Context context) {
        super(context);
    }

    private void A(w9.a aVar) {
        boolean zB = ((com.tplink.hellotp.features.kasacare.featurechecker.a) i.u().h().get(com.tplink.hellotp.features.kasacare.featurechecker.a.class)).b("kasacare.v3.features.person-detection.v1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new x9.a(new VideoClassificationModel(getResources().getString(p.loc_kasa_care_person_detection), "person", true, zB)));
        arrayList.add(new x9.a(new VideoClassificationModel(getResources().getString(p.activity_center_filter_motion_detection), EventConstants.Device.MOTION_TRIGGERED.name(), false, true)));
        arrayList.add(new x9.a(new VideoClassificationModel(getResources().getString(p.activity_center_filter_sound_detection), EventConstants.Device.SOUND_TRIGGERED.name(), false, true)));
        aVar.h(arrayList);
    }

    private void B() {
        this.f11794e.e(this.f11790a.g());
        this.f11794e.f(this.f11790a.c());
        if (this.f11794e.d()) {
            this.f11793d.c(this.f11794e);
        } else {
            this.f11793d.d(this.f11794e);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f11792c = findViewById(u7.i.motion_filter_row_view);
        this.f11794e = new w9.b();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a
    public void setActivityFilterDelegate(c cVar) {
        this.f11793d = cVar.q1();
        this.f11795f = cVar;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void d(w9.a aVar) {
        this.f11790a = aVar;
        A(aVar);
        String strValueOf = !aVar.b() ? String.valueOf(aVar.d()) : getResources().getString(p.activity_center_device_picker_all);
        gh.a aVar2 = new gh.a(this.f11792c);
        this.f11791b = aVar2;
        aVar2.a(new b.C0502b().o(getResources().getString(p.notification_motion_states)).v(strValueOf).p(new a(aVar)).n());
        B();
    }

    public VideoClassificationPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public w9.a getViewModel() {
        return this.f11790a;
    }

    public VideoClassificationPicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
