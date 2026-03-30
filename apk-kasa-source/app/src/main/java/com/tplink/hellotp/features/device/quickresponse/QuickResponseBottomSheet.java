package com.tplink.hellotp.features.device.quickresponse;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.hellotp.features.device.quickresponse.QuickResponseBottomSheet;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.QuickResponseFile;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.h;
import u7.q;
import x7.i;

/* JADX INFO: compiled from: QuickResponseBottomSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J&\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lcom/tplinkra/iot/devices/DeviceContext;", "a", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseMessageAdapter;", "b", "Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseMessageAdapter;", "quickResponseMessageAdapter", "<init>", "()V", "d", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class QuickResponseBottomSheet extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f15440e = QuickResponseBottomSheet.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private QuickResponseMessageAdapter quickResponseMessageAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f15443c = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.quickresponse.QuickResponseBottomSheet$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: QuickResponseBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseBottomSheet$a;", "", "", "deviceId", "Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseBottomSheet;", "b", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "EXTRA_KEY_DEVICE_ID", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return QuickResponseBottomSheet.f15440e;
        }

        public final QuickResponseBottomSheet b(String deviceId) {
            j.h(deviceId, "deviceId");
            Bundle bundle = new Bundle();
            QuickResponseBottomSheet quickResponseBottomSheet = new QuickResponseBottomSheet();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceId);
            quickResponseBottomSheet.setArguments(bundle);
            return quickResponseBottomSheet;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pc(QuickResponseBottomSheet this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    public void _$_clearFindViewByIdCache() {
        this.f15443c.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f15443c;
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.BottomSheetDialogTheme);
        AppManager appManagerC = i.u().c();
        Bundle arguments = getArguments();
        DeviceContext deviceContextZ = appManagerC.z(arguments != null ? arguments.getString("EXTRA_KEY_DEVICE_ID") : null);
        j.g(deviceContextZ, "instance().appManager\n  …ing(EXTRA_KEY_DEVICE_ID))");
        this.deviceContext = deviceContextZ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_quick_response_bottom_sheet, container, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        View viewFindViewById = dialog != null ? dialog.findViewById(u7.i.design_bottom_sheet) : null;
        ViewGroup.LayoutParams layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = (int) (((double) getResources().getDisplayMetrics().heightPixels) * 0.55d);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        ImageView imageView = (ImageView) view.findViewById(u7.i.drag_view);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: ke.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    QuickResponseBottomSheet.Pc(this.f80775a, view2);
                }
            });
        }
        Context context = getContext();
        DeviceContext deviceContext = this.deviceContext;
        QuickResponseMessageAdapter quickResponseMessageAdapter = null;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        DeviceContext deviceContext2 = this.deviceContext;
        if (deviceContext2 == null) {
            j.y("deviceContext");
            deviceContext2 = null;
        }
        List<QuickResponseFile> quickResponseFiles = deviceContext2.getQuickResponseFiles();
        j.g(quickResponseFiles, "deviceContext.quickResponseFiles");
        this.quickResponseMessageAdapter = new QuickResponseMessageAdapter(context, deviceContext, quickResponseFiles);
        int i11 = u7.i.rv_quick_response_message;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(i11);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(i11);
        if (recyclerView2 != null) {
            QuickResponseMessageAdapter quickResponseMessageAdapter2 = this.quickResponseMessageAdapter;
            if (quickResponseMessageAdapter2 == null) {
                j.y("quickResponseMessageAdapter");
            } else {
                quickResponseMessageAdapter = quickResponseMessageAdapter2;
            }
            recyclerView2.setAdapter(quickResponseMessageAdapter);
        }
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(i11);
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new DividerItemDecoration(getContext(), 1, h.divider_transparent_16));
        }
    }
}
