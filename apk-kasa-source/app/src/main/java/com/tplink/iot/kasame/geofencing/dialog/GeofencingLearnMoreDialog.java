package com.tplink.iot.kasame.geofencing.dialog;

import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.feedback.FeedbackActivity;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.LayoutGeofencingLearnMoreDialogBinding;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingLearnMoreDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/dialog/GeofencingLearnMoreDialog;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/LayoutGeofencingLearnMoreDialogBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingLearnMoreDialog extends BaseBottomSheetFragment<LayoutGeofencingLearnMoreDialogBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f46076g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasame.geofencing.dialog.GeofencingLearnMoreDialog$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GeofencingLearnMoreDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/dialog/GeofencingLearnMoreDialog$a;", "", "Landroidx/fragment/app/FragmentManager;", "supportedFragmentManager", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(FragmentManager supportedFragmentManager) {
            kotlin.jvm.internal.j.h(supportedFragmentManager, "supportedFragmentManager");
            new GeofencingLearnMoreDialog().showSingle(supportedFragmentManager);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(GeofencingLearnMoreDialog this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(GeofencingLearnMoreDialog this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WssAmazonInstrWebActivity.jh(this$0.getActivity(), "https://www.tp-link.com/support/faq/3576/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(GeofencingLearnMoreDialog this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FeedbackActivity.Hh(this$0.getActivity(), true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f46076g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.layout_geofencing_learn_more_dialog;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().hideable(false).draggable(false).fullscreen(true).topRoundCorner(false).fullscreen(true).noDim(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().f37192a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasame.geofencing.dialog.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GeofencingLearnMoreDialog.jd(this.f46090a, view);
            }
        });
        w0.g(getMBinding().f37204r, getString(R.string.about_geofencing_message_2, getString(R.string.how_to_turn_on_precise_location)), getString(R.string.how_to_turn_on_precise_location), ContextCompat.getColor(requireContext(), R.color.common_iot_main_blue), new w0.i() { // from class: com.tplink.iot.kasame.geofencing.dialog.k
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                GeofencingLearnMoreDialog.kd(this.f46091a);
            }
        });
        getMBinding().f37205s.setText(getString(R.string.about_geofencing_message_3));
        getMBinding().f37209y.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasame.geofencing.dialog.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GeofencingLearnMoreDialog.pd(this.f46092a, view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
