package com.tplink.iot.view.ipcamera.setting.floodlight;

import android.view.View;
import com.tplink.iot.databinding.ActivityFloodlightAutoOnHelpBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightAutoOnSettingHelpFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/floodlight/FloodLightAutoOnSettingHelpFragment;", "Lcom/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog;", "Lcom/tplink/iot/databinding/ActivityFloodlightAutoOnHelpBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightAutoOnSettingHelpFragment extends BaseBottomSheetDialog<ActivityFloodlightAutoOnHelpBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<Integer, View> f54254a = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pc(FloodLightAutoOnSettingHelpFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rc(FloodLightAutoOnSettingHelpFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void _$_clearFindViewByIdCache() {
        this.f54254a.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f54254a;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.activity_floodlight_auto_on_help;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).topSpacedPixels(wb0.a.a(getContext(), 44.0f)).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void initView() {
        getMBinding().f26829b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FloodLightAutoOnSettingHelpFragment.Pc(this.f54320a, view);
            }
        });
        getMBinding().f26828a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FloodLightAutoOnSettingHelpFragment.Rc(this.f54321a, view);
            }
        });
        getMBinding().f26830c.setIsTeachPagePic();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
