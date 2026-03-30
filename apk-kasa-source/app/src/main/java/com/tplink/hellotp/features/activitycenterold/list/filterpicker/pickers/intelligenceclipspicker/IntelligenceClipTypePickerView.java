package com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.intelligenceclipspicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a;
import com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.intelligenceclipspicker.IntelligenceClipTypePickerView;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import gh.b;
import j9.b;
import j9.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import n9.l;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: IntelligenceClipTypePickerView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0016\u0012\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104B\u001b\b\u0016\u0012\u0006\u00102\u001a\u000201\u0012\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b3\u00107B#\b\u0016\u0012\u0006\u00102\u001a\u000201\u0012\b\u00106\u001a\u0004\u0018\u000105\u0012\u0006\u00109\u001a\u000208¢\u0006\u0004\b3\u0010:J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0014J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u0016\u0010\b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0016\u0010\u001e\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010,\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010.\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u00100\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010'¨\u0006;"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpicker/pickers/intelligenceclipspicker/IntelligenceClipTypePickerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpicker/pickers/a;", "Ln9/a;", "Ln9/l;", "intelligenceClipTypeSearchContextBuilder", "Lpf0/j;", "E0", "intelligenceClipPickerViewModel", "setupIntelligenceSearchContextBuilder", "onFinishInflate", "getViewModel", "viewModel", ExifInterface.LATITUDE_SOUTH, "Lj9/c;", "activityFilterDelegate", "setActivityFilterDelegate", "a", "Ln9/a;", "Lcom/tplink/hellotp/ui/CheckableContainerLayout;", "b", "Lcom/tplink/hellotp/ui/CheckableContainerLayout;", "showPersonDetectedClips", "c", "showMotionDetectedClips", "d", "showBabyCryDetectedClips", "e", "showSoundDetectedClips", "f", "showDoorbellPressDetectedClips", "g", "Ln9/l;", "Lj9/b;", "i", "Lj9/b;", "activityFilterBuilder", "Lgh/a;", "k", "Lgh/a;", "personDetectedViewDelegate", "o", "motionDetectedViewDelegate", "p", "babyCryDetectedViewDelegate", "q", "soundDetectedViewDelegate", "r", "doorbellPressDetectedViewDelegate", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class IntelligenceClipTypePickerView extends ConstraintLayout implements a<n9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private n9.a intelligenceClipPickerViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CheckableContainerLayout showPersonDetectedClips;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private CheckableContainerLayout showMotionDetectedClips;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private CheckableContainerLayout showBabyCryDetectedClips;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private CheckableContainerLayout showSoundDetectedClips;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private CheckableContainerLayout showDoorbellPressDetectedClips;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private l intelligenceClipTypeSearchContextBuilder;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private b activityFilterBuilder;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private gh.a personDetectedViewDelegate;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private gh.a motionDetectedViewDelegate;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private gh.a babyCryDetectedViewDelegate;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private gh.a soundDetectedViewDelegate;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private gh.a doorbellPressDetectedViewDelegate;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f11614s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntelligenceClipTypePickerView(Context context) {
        super(context);
        j.h(context, "context");
        this.f11614s = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(IntelligenceClipTypePickerView this$0, Checkable checkable, boolean z11) {
        j.h(this$0, "this$0");
        n9.a aVar = this$0.intelligenceClipPickerViewModel;
        l lVar = null;
        if (aVar == null) {
            j.y("intelligenceClipPickerViewModel");
            aVar = null;
        }
        aVar.h(z11);
        l lVar2 = this$0.intelligenceClipTypeSearchContextBuilder;
        if (lVar2 == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
            lVar2 = null;
        }
        lVar2.f(Boolean.valueOf(z11));
        l lVar3 = this$0.intelligenceClipTypeSearchContextBuilder;
        if (lVar3 == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
        } else {
            lVar = lVar3;
        }
        this$0.E0(lVar);
    }

    private final void E0(l lVar) {
        b bVar = null;
        if (lVar.d()) {
            b bVar2 = this.activityFilterBuilder;
            if (bVar2 == null) {
                j.y("activityFilterBuilder");
            } else {
                bVar = bVar2;
            }
            bVar.c(lVar);
            return;
        }
        b bVar3 = this.activityFilterBuilder;
        if (bVar3 == null) {
            j.y("activityFilterBuilder");
        } else {
            bVar = bVar3;
        }
        bVar.d(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(IntelligenceClipTypePickerView this$0, View view) {
        j.h(this$0, "this$0");
        CheckableContainerLayout checkableContainerLayout = this$0.showPersonDetectedClips;
        if (checkableContainerLayout == null) {
            j.y("showPersonDetectedClips");
            checkableContainerLayout = null;
        }
        checkableContainerLayout.toggle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(IntelligenceClipTypePickerView this$0, View view) {
        j.h(this$0, "this$0");
        CheckableContainerLayout checkableContainerLayout = this$0.showMotionDetectedClips;
        if (checkableContainerLayout == null) {
            j.y("showMotionDetectedClips");
            checkableContainerLayout = null;
        }
        checkableContainerLayout.toggle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(IntelligenceClipTypePickerView this$0, View view) {
        j.h(this$0, "this$0");
        CheckableContainerLayout checkableContainerLayout = this$0.showBabyCryDetectedClips;
        if (checkableContainerLayout == null) {
            j.y("showBabyCryDetectedClips");
            checkableContainerLayout = null;
        }
        checkableContainerLayout.toggle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(IntelligenceClipTypePickerView this$0, View view) {
        j.h(this$0, "this$0");
        CheckableContainerLayout checkableContainerLayout = this$0.showSoundDetectedClips;
        if (checkableContainerLayout == null) {
            j.y("showSoundDetectedClips");
            checkableContainerLayout = null;
        }
        checkableContainerLayout.toggle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(IntelligenceClipTypePickerView this$0, View view) {
        j.h(this$0, "this$0");
        CheckableContainerLayout checkableContainerLayout = this$0.showDoorbellPressDetectedClips;
        if (checkableContainerLayout == null) {
            j.y("showDoorbellPressDetectedClips");
            checkableContainerLayout = null;
        }
        checkableContainerLayout.toggle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(IntelligenceClipTypePickerView this$0, Checkable checkable, boolean z11) {
        j.h(this$0, "this$0");
        n9.a aVar = this$0.intelligenceClipPickerViewModel;
        l lVar = null;
        if (aVar == null) {
            j.y("intelligenceClipPickerViewModel");
            aVar = null;
        }
        aVar.j(z11);
        l lVar2 = this$0.intelligenceClipTypeSearchContextBuilder;
        if (lVar2 == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
            lVar2 = null;
        }
        lVar2.h(Boolean.valueOf(z11));
        l lVar3 = this$0.intelligenceClipTypeSearchContextBuilder;
        if (lVar3 == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
        } else {
            lVar = lVar3;
        }
        this$0.E0(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(IntelligenceClipTypePickerView this$0, Checkable checkable, boolean z11) {
        j.h(this$0, "this$0");
        n9.a aVar = this$0.intelligenceClipPickerViewModel;
        l lVar = null;
        if (aVar == null) {
            j.y("intelligenceClipPickerViewModel");
            aVar = null;
        }
        aVar.i(z11);
        l lVar2 = this$0.intelligenceClipTypeSearchContextBuilder;
        if (lVar2 == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
            lVar2 = null;
        }
        lVar2.g(Boolean.valueOf(z11));
        l lVar3 = this$0.intelligenceClipTypeSearchContextBuilder;
        if (lVar3 == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
        } else {
            lVar = lVar3;
        }
        this$0.E0(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(IntelligenceClipTypePickerView this$0, Checkable checkable, boolean z11) {
        j.h(this$0, "this$0");
        n9.a aVar = this$0.intelligenceClipPickerViewModel;
        l lVar = null;
        if (aVar == null) {
            j.y("intelligenceClipPickerViewModel");
            aVar = null;
        }
        aVar.g(z11);
        l lVar2 = this$0.intelligenceClipTypeSearchContextBuilder;
        if (lVar2 == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
            lVar2 = null;
        }
        lVar2.e(Boolean.valueOf(z11));
        l lVar3 = this$0.intelligenceClipTypeSearchContextBuilder;
        if (lVar3 == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
        } else {
            lVar = lVar3;
        }
        this$0.E0(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(IntelligenceClipTypePickerView this$0, Checkable checkable, boolean z11) {
        j.h(this$0, "this$0");
        n9.a aVar = this$0.intelligenceClipPickerViewModel;
        l lVar = null;
        if (aVar == null) {
            j.y("intelligenceClipPickerViewModel");
            aVar = null;
        }
        aVar.k(z11);
        l lVar2 = this$0.intelligenceClipTypeSearchContextBuilder;
        if (lVar2 == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
            lVar2 = null;
        }
        lVar2.i(Boolean.valueOf(z11));
        l lVar3 = this$0.intelligenceClipTypeSearchContextBuilder;
        if (lVar3 == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
        } else {
            lVar = lVar3;
        }
        this$0.E0(lVar);
    }

    private final void setupIntelligenceSearchContextBuilder(n9.a aVar) {
        l lVar = this.intelligenceClipTypeSearchContextBuilder;
        l lVar2 = null;
        if (lVar == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
            lVar = null;
        }
        lVar.c(aVar);
        l lVar3 = this.intelligenceClipTypeSearchContextBuilder;
        if (lVar3 == null) {
            j.y("intelligenceClipTypeSearchContextBuilder");
        } else {
            lVar2 = lVar3;
        }
        E0(lVar2);
    }

    public View P(int i11) {
        Map<Integer, View> map = this.f11614s;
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

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public void f(n9.a viewModel) {
        j.h(viewModel, "viewModel");
        this.intelligenceClipPickerViewModel = viewModel;
        CheckableContainerLayout checkableContainerLayout = this.showPersonDetectedClips;
        CheckableContainerLayout checkableContainerLayout2 = null;
        if (checkableContainerLayout == null) {
            j.y("showPersonDetectedClips");
            checkableContainerLayout = null;
        }
        checkableContainerLayout.setChecked(viewModel.getShowPersonDetectedClips());
        CheckableContainerLayout checkableContainerLayout3 = this.showMotionDetectedClips;
        if (checkableContainerLayout3 == null) {
            j.y("showMotionDetectedClips");
            checkableContainerLayout3 = null;
        }
        checkableContainerLayout3.setChecked(viewModel.getShowMotionDetectedClips());
        CheckableContainerLayout checkableContainerLayout4 = this.showBabyCryDetectedClips;
        if (checkableContainerLayout4 == null) {
            j.y("showBabyCryDetectedClips");
            checkableContainerLayout4 = null;
        }
        checkableContainerLayout4.setChecked(viewModel.getShowBabyCryDetectedClips());
        CheckableContainerLayout checkableContainerLayout5 = this.showSoundDetectedClips;
        if (checkableContainerLayout5 == null) {
            j.y("showSoundDetectedClips");
            checkableContainerLayout5 = null;
        }
        checkableContainerLayout5.setChecked(viewModel.getShowSoundDetectedClips());
        CheckableContainerLayout checkableContainerLayout6 = this.showDoorbellPressDetectedClips;
        if (checkableContainerLayout6 == null) {
            j.y("showDoorbellPressDetectedClips");
        } else {
            checkableContainerLayout2 = checkableContainerLayout6;
        }
        checkableContainerLayout2.setChecked(viewModel.getShowDoorbellPressDetectedClips());
        setupIntelligenceSearchContextBuilder(viewModel);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewP = P(i.view_person_clips);
        j.f(viewP, "null cannot be cast to non-null type com.tplink.hellotp.ui.CheckableContainerLayout");
        this.showPersonDetectedClips = (CheckableContainerLayout) viewP;
        View viewP2 = P(i.view_motion_clips);
        j.f(viewP2, "null cannot be cast to non-null type com.tplink.hellotp.ui.CheckableContainerLayout");
        this.showMotionDetectedClips = (CheckableContainerLayout) viewP2;
        View viewP3 = P(i.view_sound_clips);
        j.f(viewP3, "null cannot be cast to non-null type com.tplink.hellotp.ui.CheckableContainerLayout");
        this.showSoundDetectedClips = (CheckableContainerLayout) viewP3;
        View viewP4 = P(i.view_baby_cry_clips);
        j.f(viewP4, "null cannot be cast to non-null type com.tplink.hellotp.ui.CheckableContainerLayout");
        this.showBabyCryDetectedClips = (CheckableContainerLayout) viewP4;
        View viewP5 = P(i.view_doorbell_press_clips);
        j.f(viewP5, "null cannot be cast to non-null type com.tplink.hellotp.ui.CheckableContainerLayout");
        this.showDoorbellPressDetectedClips = (CheckableContainerLayout) viewP5;
        CheckableContainerLayout checkableContainerLayout = this.showPersonDetectedClips;
        CheckableContainerLayout checkableContainerLayout2 = null;
        if (checkableContainerLayout == null) {
            j.y("showPersonDetectedClips");
            checkableContainerLayout = null;
        }
        gh.a aVar = new gh.a(checkableContainerLayout);
        this.personDetectedViewDelegate = aVar;
        b.C0502b c0502bO = new b.C0502b().o(getContext().getString(p.activity_center_activity_type_person));
        int i11 = i.checkable;
        b.C0502b c0502bR = c0502bO.r(i11);
        int i12 = h.selector_check_box_teal;
        aVar.a(c0502bR.q(i12).p(new View.OnClickListener() { // from class: n9.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntelligenceClipTypePickerView.V(this.f83227a, view);
            }
        }).n());
        CheckableContainerLayout checkableContainerLayout3 = this.showMotionDetectedClips;
        if (checkableContainerLayout3 == null) {
            j.y("showMotionDetectedClips");
            checkableContainerLayout3 = null;
        }
        gh.a aVar2 = new gh.a(checkableContainerLayout3);
        this.motionDetectedViewDelegate = aVar2;
        aVar2.a(new b.C0502b().o(getContext().getString(p.activity_center_activity_type_all_other_motion)).r(i11).q(i12).p(new View.OnClickListener() { // from class: n9.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntelligenceClipTypePickerView.W(this.f83228a, view);
            }
        }).n());
        CheckableContainerLayout checkableContainerLayout4 = this.showBabyCryDetectedClips;
        if (checkableContainerLayout4 == null) {
            j.y("showBabyCryDetectedClips");
            checkableContainerLayout4 = null;
        }
        gh.a aVar3 = new gh.a(checkableContainerLayout4);
        this.babyCryDetectedViewDelegate = aVar3;
        aVar3.a(new b.C0502b().o(getContext().getString(p.activity_center_activity_type_baby_crying)).r(i11).q(i12).p(new View.OnClickListener() { // from class: n9.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntelligenceClipTypePickerView.Y(this.f83229a, view);
            }
        }).n());
        CheckableContainerLayout checkableContainerLayout5 = this.showSoundDetectedClips;
        if (checkableContainerLayout5 == null) {
            j.y("showSoundDetectedClips");
            checkableContainerLayout5 = null;
        }
        gh.a aVar4 = new gh.a(checkableContainerLayout5);
        this.soundDetectedViewDelegate = aVar4;
        aVar4.a(new b.C0502b().o(getContext().getString(p.activity_center_activity_type_all_other_sound)).r(i11).q(i12).p(new View.OnClickListener() { // from class: n9.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntelligenceClipTypePickerView.Z(this.f83230a, view);
            }
        }).n());
        CheckableContainerLayout checkableContainerLayout6 = this.showDoorbellPressDetectedClips;
        if (checkableContainerLayout6 == null) {
            j.y("showDoorbellPressDetectedClips");
            checkableContainerLayout6 = null;
        }
        gh.a aVar5 = new gh.a(checkableContainerLayout6);
        this.doorbellPressDetectedViewDelegate = aVar5;
        aVar5.a(new b.C0502b().o(getContext().getString(p.app_wide_notification_setting_doorbell_press_detected)).r(i11).q(i12).p(new View.OnClickListener() { // from class: n9.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntelligenceClipTypePickerView.a0(this.f83231a, view);
            }
        }).n());
        this.intelligenceClipTypeSearchContextBuilder = new l();
        CheckableContainerLayout checkableContainerLayout7 = this.showPersonDetectedClips;
        if (checkableContainerLayout7 == null) {
            j.y("showPersonDetectedClips");
            checkableContainerLayout7 = null;
        }
        checkableContainerLayout7.setOnCheckedChangeListener(new com.tplink.hellotp.ui.i() { // from class: n9.g
            @Override // com.tplink.hellotp.ui.i
            public final void v9(Checkable checkable, boolean z11) {
                IntelligenceClipTypePickerView.i0(this.f83232a, checkable, z11);
            }
        });
        CheckableContainerLayout checkableContainerLayout8 = this.showMotionDetectedClips;
        if (checkableContainerLayout8 == null) {
            j.y("showMotionDetectedClips");
            checkableContainerLayout8 = null;
        }
        checkableContainerLayout8.setOnCheckedChangeListener(new com.tplink.hellotp.ui.i() { // from class: n9.h
            @Override // com.tplink.hellotp.ui.i
            public final void v9(Checkable checkable, boolean z11) {
                IntelligenceClipTypePickerView.n0(this.f83233a, checkable, z11);
            }
        });
        CheckableContainerLayout checkableContainerLayout9 = this.showBabyCryDetectedClips;
        if (checkableContainerLayout9 == null) {
            j.y("showBabyCryDetectedClips");
            checkableContainerLayout9 = null;
        }
        checkableContainerLayout9.setOnCheckedChangeListener(new com.tplink.hellotp.ui.i() { // from class: n9.i
            @Override // com.tplink.hellotp.ui.i
            public final void v9(Checkable checkable, boolean z11) {
                IntelligenceClipTypePickerView.r0(this.f83234a, checkable, z11);
            }
        });
        CheckableContainerLayout checkableContainerLayout10 = this.showSoundDetectedClips;
        if (checkableContainerLayout10 == null) {
            j.y("showSoundDetectedClips");
            checkableContainerLayout10 = null;
        }
        checkableContainerLayout10.setOnCheckedChangeListener(new com.tplink.hellotp.ui.i() { // from class: n9.j
            @Override // com.tplink.hellotp.ui.i
            public final void v9(Checkable checkable, boolean z11) {
                IntelligenceClipTypePickerView.s0(this.f83235a, checkable, z11);
            }
        });
        CheckableContainerLayout checkableContainerLayout11 = this.showDoorbellPressDetectedClips;
        if (checkableContainerLayout11 == null) {
            j.y("showDoorbellPressDetectedClips");
        } else {
            checkableContainerLayout2 = checkableContainerLayout11;
        }
        checkableContainerLayout2.setOnCheckedChangeListener(new com.tplink.hellotp.ui.i() { // from class: n9.k
            @Override // com.tplink.hellotp.ui.i
            public final void v9(Checkable checkable, boolean z11) {
                IntelligenceClipTypePickerView.D0(this.f83236a, checkable, z11);
            }
        });
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a
    public void setActivityFilterDelegate(c activityFilterDelegate) {
        j.h(activityFilterDelegate, "activityFilterDelegate");
        j9.b bVarQ1 = activityFilterDelegate.q1();
        j.g(bVarQ1, "activityFilterDelegate.activityFilterBuilder");
        this.activityFilterBuilder = bVarQ1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntelligenceClipTypePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f11614s = new LinkedHashMap();
    }

    public n9.a getViewModel() {
        n9.a aVar = this.intelligenceClipPickerViewModel;
        if (aVar != null) {
            return aVar;
        }
        j.y("intelligenceClipPickerViewModel");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntelligenceClipTypePickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f11614s = new LinkedHashMap();
    }
}
