package com.tplink.iot.view.ipcamera.preview.mode;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.iot.databinding.ModeSettingFooterViewBinding;
import com.tplink.iot.view.home.DeviceOfflineTroubleshootingActivity;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaModeDetectSettingActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModeSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 P2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\bN\u0010OJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\b\u001a\u00020\u00022\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0003J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0002H\u0002J\u0012\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u001c\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016R\u0016\u0010\"\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R&\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R&\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0004j\b\u0012\u0004\u0012\u00020\u0012`\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010*\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R&\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0004j\b\u0012\u0004\u0012\u00020\f`\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010$R*\u00101\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010-j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R&\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u0010$R&\u00105\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0004j\b\u0012\u0004\u0012\u00020\f`\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010$R&\u00107\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0004j\b\u0012\u0004\u0012\u00020\u0012`\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010$R&\u00109\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0004j\b\u0012\u0004\u0012\u00020\u0014`\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010$R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010DR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010D¨\u0006Q"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/ModeSettingActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "qh", "Ljava/util/ArrayList;", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "Lkotlin/collections/ArrayList;", "list", "Fh", "nh", "ph", "wh", "", "visible", "Eh", "zh", "xh", "previewInfo", "", "rh", "", "oh", "yh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "a", "Z", "inHomeMode", "b", "Ljava/util/ArrayList;", "previewInfoList", "c", "locationList", "d", "Landroid/view/MenuItem;", "editItem", "e", "isEditMode", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "f", "Ljava/util/HashSet;", "canShowDevice", "g", "deviceAddedList", "i", "isSelected", "k", "bottomLocationList", "o", "bottomFirstOfflinePosition", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "p", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "bottomSheetDialog", "Landroidx/recyclerview/widget/RecyclerView;", "q", "Landroidx/recyclerview/widget/RecyclerView;", "bottomRecyclerView", "Landroid/widget/TextView;", "r", "Landroid/widget/TextView;", "bottomAdd", "s", "bottomTitle", "Landroid/widget/ImageView;", "v", "Landroid/widget/ImageView;", "bottomIv", "w", "bottomTip", "<init>", "()V", "y", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ModeSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean inHomeMode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ArrayList<CameraPreviewInfo> previewInfoList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private MenuItem editItem;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ArrayList<CameraPreviewInfo> deviceAddedList;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private BottomSheetDialog bottomSheetDialog;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private RecyclerView bottomRecyclerView;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private TextView bottomAdd;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private TextView bottomTitle;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private ImageView bottomIv;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private TextView bottomTip;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f52966x = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ArrayList<String> locationList = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ArrayList<Boolean> isEditMode = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private HashSet<String> canShowDevice = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ArrayList<Boolean> isSelected = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ArrayList<String> bottomLocationList = new ArrayList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private ArrayList<Integer> bottomFirstOfflinePosition = new ArrayList<>();

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.mode.ModeSettingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ModeSettingActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/ModeSettingActivity$a;", "", "Landroid/content/Context;", "context", "", "inHomeMode", "Ljava/util/ArrayList;", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "Lkotlin/collections/ArrayList;", "previewInfoList", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, boolean z11, ArrayList<CameraPreviewInfo> previewInfoList) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(previewInfoList, "previewInfoList");
            Intent intent = new Intent(context, (Class<?>) ModeSettingActivity.class);
            intent.putExtra("detection_home_mode", z11);
            intent.putParcelableArrayListExtra("preview_info_list", previewInfoList);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(ModeSettingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        BottomSheetDialog bottomSheetDialog = this$0.bottomSheetDialog;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(ModeSettingActivity this$0, View view) {
        MenuItem menuItem;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int size = this$0.isSelected.size() - 1;
        while (true) {
            menuItem = null;
            ArrayList<CameraPreviewInfo> arrayList = null;
            if (-1 >= size) {
                break;
            }
            Boolean bool = this$0.isSelected.get(size);
            kotlin.jvm.internal.j.g(bool, "isSelected[i]");
            if (bool.booleanValue()) {
                ArrayList<CameraPreviewInfo> arrayList2 = this$0.previewInfoList;
                if (arrayList2 == null) {
                    kotlin.jvm.internal.j.y("previewInfoList");
                    arrayList2 = null;
                }
                ArrayList<CameraPreviewInfo> arrayList3 = this$0.deviceAddedList;
                if (arrayList3 == null) {
                    kotlin.jvm.internal.j.y("deviceAddedList");
                    arrayList3 = null;
                }
                arrayList2.add(arrayList3.get(size));
                HashSet<String> hashSet = this$0.canShowDevice;
                if (hashSet != null) {
                    ArrayList<CameraPreviewInfo> arrayList4 = this$0.deviceAddedList;
                    if (arrayList4 == null) {
                        kotlin.jvm.internal.j.y("deviceAddedList");
                        arrayList4 = null;
                    }
                    hashSet.add(arrayList4.get(size).getDeviceIdMD5());
                }
                ArrayList<CameraPreviewInfo> arrayList5 = this$0.deviceAddedList;
                if (arrayList5 == null) {
                    kotlin.jvm.internal.j.y("deviceAddedList");
                } else {
                    arrayList = arrayList5;
                }
                arrayList.remove(size);
                this$0.isSelected.remove(size);
            }
            size--;
        }
        ArrayList<CameraPreviewInfo> arrayList6 = this$0.previewInfoList;
        if (arrayList6 == null) {
            kotlin.jvm.internal.j.y("previewInfoList");
            arrayList6 = null;
        }
        this$0.Fh(arrayList6);
        this$0.locationList.clear();
        this$0.isEditMode.clear();
        ArrayList<CameraPreviewInfo> arrayList7 = this$0.previewInfoList;
        if (arrayList7 == null) {
            kotlin.jvm.internal.j.y("previewInfoList");
            arrayList7 = null;
        }
        for (CameraPreviewInfo previewInfo : arrayList7) {
            ArrayList<String> arrayList8 = this$0.locationList;
            kotlin.jvm.internal.j.g(previewInfo, "previewInfo");
            arrayList8.add(this$0.rh(previewInfo));
            this$0.isEditMode.add(Boolean.FALSE);
        }
        this$0.yh();
        this$0.wh();
        this$0.xh();
        RecyclerView.Adapter adapter = ((RecyclerView) this$0._$_findCachedViewById(oo.a.recycler_view)).getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        RecyclerView recyclerView = this$0.bottomRecyclerView;
        if (recyclerView == null) {
            kotlin.jvm.internal.j.y("bottomRecyclerView");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        this$0.setNavigationEnabled(true);
        BottomSheetDialog bottomSheetDialog = this$0.bottomSheetDialog;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
        MenuItem menuItem2 = this$0.editItem;
        if (menuItem2 == null) {
            kotlin.jvm.internal.j.y("editItem");
            menuItem2 = null;
        }
        menuItem2.setIcon(R.drawable.menu_nav_black_edit);
        MenuItem menuItem3 = this$0.editItem;
        if (menuItem3 == null) {
            kotlin.jvm.internal.j.y("editItem");
        } else {
            menuItem = menuItem3;
        }
        menuItem.setEnabled(true);
        this$0.Eh(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(final ModeSettingActivity this$0, View view, int i11) {
        String string;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ArrayList<CameraPreviewInfo> arrayList = this$0.deviceAddedList;
        RecyclerView recyclerView = null;
        if (arrayList == null) {
            kotlin.jvm.internal.j.y("deviceAddedList");
            arrayList = null;
        }
        if (!arrayList.get(i11).getOnline()) {
            ArrayList<CameraPreviewInfo> arrayList2 = this$0.deviceAddedList;
            if (arrayList2 == null) {
                kotlin.jvm.internal.j.y("deviceAddedList");
                arrayList2 = null;
            }
            final BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(arrayList2.get(i11).getDeviceIdMD5());
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this$0);
            final TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            kotlin.jvm.internal.j.g(tPMaterialDialogV2Create, "dialogBuilder.create()");
            builder.setTitle(R.string.device_unreachable);
            builder.setMessage(R.string.device_offline_desc);
            builder.c(false);
            builder.setCancelable(false);
            builder.l(R.string.common_cancel, R.color.common_iot_light_black, null);
            builder.o(R.string.common_details, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.ipcamera.preview.mode.y
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                public final void onClick(View view2) {
                    ModeSettingActivity.Dh(tPMaterialDialogV2Create, this$0, baseALIoTDeviceW0, view2);
                }
            });
            builder.g(8, 8);
            Window window = tPMaterialDialogV2Create.getWindow();
            if (window != null) {
                window.clearFlags(2);
            }
            tPMaterialDialogV2Create.show();
            return;
        }
        this$0.isSelected.set(i11, Boolean.valueOf(!r6.get(i11).booleanValue()));
        this$0.xh();
        int iOh = this$0.oh();
        TextView textView = this$0.bottomTitle;
        if (textView == null) {
            kotlin.jvm.internal.j.y("bottomTitle");
            textView = null;
        }
        if (iOh == 1) {
            string = this$0.getString(R.string.memory_filter_select, "" + iOh);
        } else {
            string = this$0.getString(R.string.memory_filter_selects, "" + iOh);
        }
        textView.setText(string);
        RecyclerView recyclerView2 = this$0.bottomRecyclerView;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.j.y("bottomRecyclerView");
        } else {
            recyclerView = recyclerView2;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(TPMaterialDialogV2 offlineDialog, ModeSettingActivity this$0, BaseALIoTDevice baseALIoTDevice, View view) {
        kotlin.jvm.internal.j.h(offlineDialog, "$offlineDialog");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        offlineDialog.dismiss();
        DeviceOfflineTroubleshootingActivity.Ih(this$0, baseALIoTDevice != null ? baseALIoTDevice.getDeviceType() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceHwVer() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceIdMD5() : null);
    }

    private final void Eh(boolean z11) {
        if (z11) {
            ((RecyclerView) _$_findCachedViewById(oo.a.recycler_view)).setVisibility(8);
            ((RelativeLayout) _$_findCachedViewById(oo.a.rl_no_camera)).setVisibility(0);
            _$_findCachedViewById(oo.a.divide_line0).setVisibility(8);
        } else {
            ((RecyclerView) _$_findCachedViewById(oo.a.recycler_view)).setVisibility(0);
            ((RelativeLayout) _$_findCachedViewById(oo.a.rl_no_camera)).setVisibility(8);
            _$_findCachedViewById(oo.a.divide_line0).setVisibility(0);
        }
    }

    private final void Fh(ArrayList<CameraPreviewInfo> arrayList) {
        final ModeSettingActivity$sortList$1 modeSettingActivity$sortList$1 = new yf0.p<CameraPreviewInfo, CameraPreviewInfo, Integer>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.ModeSettingActivity$sortList$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Integer mo6invoke(CameraPreviewInfo cameraPreviewInfo, CameraPreviewInfo cameraPreviewInfo2) {
                return Integer.valueOf(cameraPreviewInfo.getName().compareTo(cameraPreviewInfo2.getName()));
            }
        };
        kotlin.collections.v.w(arrayList, new Comparator() { // from class: com.tplink.iot.view.ipcamera.preview.mode.x
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ModeSettingActivity.Gh(modeSettingActivity$sortList$1, obj, obj2);
            }
        });
        int i11 = 0;
        int i12 = 0;
        while (i11 < arrayList.size() - i12) {
            CameraPreviewInfo cameraPreviewInfo = arrayList.get(i11);
            kotlin.jvm.internal.j.g(cameraPreviewInfo, "list[i]");
            CameraPreviewInfo cameraPreviewInfo2 = cameraPreviewInfo;
            if (cameraPreviewInfo2.getOnline()) {
                i11++;
            } else {
                arrayList.remove(i11);
                arrayList.add(cameraPreviewInfo2);
                i12++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Gh(yf0.p tmp0, Object obj, Object obj2) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Number) tmp0.mo6invoke(obj, obj2)).intValue();
    }

    private final void nh() {
        int size = this.isEditMode.size();
        for (int i11 = 0; i11 < size; i11++) {
            ArrayList<Boolean> arrayList = this.isEditMode;
            arrayList.set(i11, Boolean.valueOf(true ^ arrayList.get(i11).booleanValue()));
        }
        RecyclerView.Adapter adapter = ((RecyclerView) _$_findCachedViewById(oo.a.recycler_view)).getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        boolean z11 = !this.isEditMode.isEmpty();
        int i12 = R.drawable.menu_nav_black_edit;
        MenuItem menuItem = null;
        if (!z11) {
            MenuItem menuItem2 = this.editItem;
            if (menuItem2 == null) {
                kotlin.jvm.internal.j.y("editItem");
                menuItem2 = null;
            }
            menuItem2.setIcon(R.drawable.menu_nav_black_edit);
            MenuItem menuItem3 = this.editItem;
            if (menuItem3 == null) {
                kotlin.jvm.internal.j.y("editItem");
            } else {
                menuItem = menuItem3;
            }
            menuItem.setEnabled(false);
            return;
        }
        MenuItem menuItem4 = this.editItem;
        if (menuItem4 == null) {
            kotlin.jvm.internal.j.y("editItem");
            menuItem4 = null;
        }
        Boolean bool = this.isEditMode.get(0);
        kotlin.jvm.internal.j.g(bool, "isEditMode[0]");
        if (bool.booleanValue()) {
            i12 = 0;
        }
        menuItem4.setIcon(i12);
        MenuItem menuItem5 = this.editItem;
        if (menuItem5 == null) {
            kotlin.jvm.internal.j.y("editItem");
        } else {
            menuItem = menuItem5;
        }
        menuItem.setEnabled(true);
        setNavigationEnabled(!this.isEditMode.get(0).booleanValue());
    }

    private final int oh() {
        int size = this.isSelected.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Boolean bool = this.isSelected.get(i12);
            kotlin.jvm.internal.j.g(bool, "isSelected[i]");
            if (bool.booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    private final void ph() {
        HashSet<String> hashSet = this.inHomeMode ? (HashSet) w10.c.u() : (HashSet) w10.c.c();
        this.canShowDevice = hashSet;
        ArrayList<CameraPreviewInfo> arrayList = null;
        if (hashSet == null) {
            this.canShowDevice = new HashSet<>();
            ArrayList<CameraPreviewInfo> arrayList2 = this.previewInfoList;
            if (arrayList2 == null) {
                kotlin.jvm.internal.j.y("previewInfoList");
                arrayList2 = null;
            }
            Object objClone = arrayList2.clone();
            kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo> }");
            this.deviceAddedList = (ArrayList) objClone;
            ArrayList<CameraPreviewInfo> arrayList3 = this.previewInfoList;
            if (arrayList3 == null) {
                kotlin.jvm.internal.j.y("previewInfoList");
            } else {
                arrayList = arrayList3;
            }
            arrayList.clear();
            this.locationList.clear();
            this.isEditMode.clear();
            return;
        }
        ArrayList<CameraPreviewInfo> arrayList4 = this.previewInfoList;
        if (arrayList4 == null) {
            kotlin.jvm.internal.j.y("previewInfoList");
            arrayList4 = null;
        }
        int size = arrayList4.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            HashSet<String> hashSet2 = this.canShowDevice;
            kotlin.jvm.internal.j.e(hashSet2);
            ArrayList<CameraPreviewInfo> arrayList5 = this.previewInfoList;
            if (arrayList5 == null) {
                kotlin.jvm.internal.j.y("previewInfoList");
                arrayList5 = null;
            }
            if (!hashSet2.contains(arrayList5.get(size).getDeviceIdMD5())) {
                ArrayList<CameraPreviewInfo> arrayList6 = this.deviceAddedList;
                if (arrayList6 == null) {
                    kotlin.jvm.internal.j.y("deviceAddedList");
                    arrayList6 = null;
                }
                ArrayList<CameraPreviewInfo> arrayList7 = this.previewInfoList;
                if (arrayList7 == null) {
                    kotlin.jvm.internal.j.y("previewInfoList");
                    arrayList7 = null;
                }
                arrayList6.add(arrayList7.get(size));
                ArrayList<CameraPreviewInfo> arrayList8 = this.previewInfoList;
                if (arrayList8 == null) {
                    kotlin.jvm.internal.j.y("previewInfoList");
                    arrayList8 = null;
                }
                arrayList8.remove(size);
                this.locationList.remove(size);
                this.isEditMode.remove(size);
            }
        }
    }

    private final void qh() {
        ArrayList<CameraPreviewInfo> arrayList = this.previewInfoList;
        if (arrayList == null) {
            kotlin.jvm.internal.j.y("previewInfoList");
            arrayList = null;
        }
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            ArrayList<CameraPreviewInfo> arrayList2 = this.previewInfoList;
            if (arrayList2 == null) {
                kotlin.jvm.internal.j.y("previewInfoList");
                arrayList2 = null;
            }
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(arrayList2.get(size).getDeviceIdMD5());
            boolean z11 = false;
            if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isUserRoleTypeDevice()) {
                z11 = true;
            }
            if (z11) {
                ArrayList<CameraPreviewInfo> arrayList3 = this.previewInfoList;
                if (arrayList3 == null) {
                    kotlin.jvm.internal.j.y("previewInfoList");
                    arrayList3 = null;
                }
                arrayList3.remove(size);
            }
        }
    }

    private final String rh(CameraPreviewInfo previewInfo) {
        return previewInfo.getLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(final ModeSettingActivity this$0, View view, final int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.isEditMode.get(0).booleanValue()) {
            if (view.getId() == R.id.iv_delete) {
                new TPMaterialDialogV2.Builder(this$0).i(R.string.home_away_mode_remove_message, R.color.common_iot_dark_black).l(R.string.action_cancel, R.color.common_iot_main_blue, null).o(R.string.common_remove, R.color.common_iot_red, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.ipcamera.preview.mode.t
                    @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                    public final void onClick(View view2) {
                        ModeSettingActivity.th(this.f53142a, i11, view2);
                    }
                }).setCancelable(false).c(false).g(8, 8).show();
                return;
            }
            return;
        }
        ArrayList<CameraPreviewInfo> arrayList = this$0.previewInfoList;
        if (arrayList == null) {
            kotlin.jvm.internal.j.y("previewInfoList");
            arrayList = null;
        }
        CameraPreviewInfo cameraPreviewInfo = arrayList.get(i11);
        kotlin.jvm.internal.j.g(cameraPreviewInfo, "previewInfoList[position]");
        CameraPreviewInfo cameraPreviewInfo2 = cameraPreviewInfo;
        if (!cameraPreviewInfo2.getOnline()) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(cameraPreviewInfo2.getDeviceIdMD5());
            if (baseALIoTDeviceW0 != null) {
                com.tplink.iot.viewmodel.home.m.m(this$0, baseALIoTDeviceW0.getDeviceType(), baseALIoTDeviceW0.getDeviceModel(), baseALIoTDeviceW0.getDeviceHwVer(), baseALIoTDeviceW0.getDeviceIdMD5());
                return;
            }
            return;
        }
        if (!(TPIoTClientManager.W0(cameraPreviewInfo2.getDeviceIdMD5()) instanceof ALKasaDevice)) {
            ModeDetectSettingActivity.mh(this$0, cameraPreviewInfo2.getDeviceIdMD5(), this$0.inHomeMode);
        } else {
            BaseALIoTDevice baseALIoTDeviceW02 = TPIoTClientManager.W0(cameraPreviewInfo2.getDeviceIdMD5());
            KasaModeDetectSettingActivity.hh(this$0, cameraPreviewInfo2.getDeviceIdMD5(), baseALIoTDeviceW02 != null ? baseALIoTDeviceW02.getDeviceId() : null, this$0.inHomeMode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(ModeSettingActivity this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        HashSet<String> hashSet = this$0.canShowDevice;
        MenuItem menuItem = null;
        if (hashSet != null) {
            ArrayList<CameraPreviewInfo> arrayList = this$0.previewInfoList;
            if (arrayList == null) {
                kotlin.jvm.internal.j.y("previewInfoList");
                arrayList = null;
            }
            hashSet.remove(arrayList.get(i11).getDeviceIdMD5());
        }
        ArrayList<CameraPreviewInfo> arrayList2 = this$0.deviceAddedList;
        if (arrayList2 == null) {
            kotlin.jvm.internal.j.y("deviceAddedList");
            arrayList2 = null;
        }
        ArrayList<CameraPreviewInfo> arrayList3 = this$0.previewInfoList;
        if (arrayList3 == null) {
            kotlin.jvm.internal.j.y("previewInfoList");
            arrayList3 = null;
        }
        arrayList2.add(arrayList3.get(i11));
        ArrayList<CameraPreviewInfo> arrayList4 = this$0.previewInfoList;
        if (arrayList4 == null) {
            kotlin.jvm.internal.j.y("previewInfoList");
            arrayList4 = null;
        }
        arrayList4.remove(i11);
        this$0.locationList.remove(i11);
        this$0.isEditMode.remove(i11);
        RecyclerView.Adapter adapter = ((RecyclerView) this$0._$_findCachedViewById(oo.a.recycler_view)).getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        if (this$0.isEditMode.isEmpty()) {
            MenuItem menuItem2 = this$0.editItem;
            if (menuItem2 == null) {
                kotlin.jvm.internal.j.y("editItem");
                menuItem2 = null;
            }
            menuItem2.setIcon(R.drawable.menu_nav_black_edit);
            MenuItem menuItem3 = this$0.editItem;
            if (menuItem3 == null) {
                kotlin.jvm.internal.j.y("editItem");
            } else {
                menuItem = menuItem3;
            }
            menuItem.setEnabled(false);
            this$0.setNavigationEnabled(true);
            this$0.Eh(true);
        }
        this$0.wh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(ModeSettingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(ModeSettingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.zh();
    }

    private final void wh() {
        if (this.inHomeMode) {
            HashSet<String> hashSet = this.canShowDevice;
            w10.c.M0(hashSet != null && hashSet.isEmpty() ? new HashSet<>(kotlin.collections.q.d("0")) : this.canShowDevice);
        } else {
            HashSet<String> hashSet2 = this.canShowDevice;
            w10.c.n0(hashSet2 != null && hashSet2.isEmpty() ? new HashSet<>(kotlin.collections.q.d("0")) : this.canShowDevice);
        }
    }

    private final void xh() {
        TextView textView = null;
        if (!(!this.isSelected.isEmpty())) {
            TextView textView2 = this.bottomAdd;
            if (textView2 == null) {
                kotlin.jvm.internal.j.y("bottomAdd");
            } else {
                textView = textView2;
            }
            textView.setEnabled(false);
            return;
        }
        int size = this.isSelected.size();
        boolean zBooleanValue = false;
        for (int i11 = 0; i11 < size; i11++) {
            Boolean bool = this.isSelected.get(i11);
            kotlin.jvm.internal.j.g(bool, "isSelected[i]");
            zBooleanValue |= bool.booleanValue();
        }
        TextView textView3 = this.bottomAdd;
        if (textView3 == null) {
            kotlin.jvm.internal.j.y("bottomAdd");
        } else {
            textView = textView3;
        }
        textView.setEnabled(zBooleanValue);
    }

    private final void yh() {
        ArrayList<CameraPreviewInfo> arrayList = this.deviceAddedList;
        ArrayList<CameraPreviewInfo> arrayList2 = null;
        if (arrayList == null) {
            kotlin.jvm.internal.j.y("deviceAddedList");
            arrayList = null;
        }
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            }
            ArrayList<CameraPreviewInfo> arrayList3 = this.deviceAddedList;
            if (arrayList3 == null) {
                kotlin.jvm.internal.j.y("deviceAddedList");
                arrayList3 = null;
            }
            if (!arrayList3.get(i11).getOnline()) {
                break;
            } else {
                i11++;
            }
        }
        this.bottomFirstOfflinePosition.clear();
        ArrayList<CameraPreviewInfo> arrayList4 = this.deviceAddedList;
        if (arrayList4 == null) {
            kotlin.jvm.internal.j.y("deviceAddedList");
        } else {
            arrayList2 = arrayList4;
        }
        int size2 = arrayList2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            this.bottomFirstOfflinePosition.add(Integer.valueOf(i11));
        }
    }

    @SuppressLint({"CutPasteId"})
    private final void zh() {
        ImageView imageView;
        View childAt;
        RecyclerView recyclerView = null;
        if (this.bottomSheetDialog == null) {
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
            this.bottomSheetDialog = bottomSheetDialog;
            bottomSheetDialog.setContentView(R.layout.dialog_add_camera_device);
            BottomSheetDialog bottomSheetDialog2 = this.bottomSheetDialog;
            ViewGroup viewGroup = bottomSheetDialog2 != null ? (ViewGroup) bottomSheetDialog2.findViewById(R.id.design_bottom_sheet) : null;
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(0);
            }
            ViewGroup.LayoutParams layoutParams = (viewGroup == null || (childAt = viewGroup.getChildAt(0)) == null) ? null : childAt.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (getResources().getDisplayMetrics().heightPixels * 9) / 10;
            }
            BottomSheetDialog bottomSheetDialog3 = this.bottomSheetDialog;
            RecyclerView recyclerView2 = bottomSheetDialog3 != null ? (RecyclerView) bottomSheetDialog3.findViewById(R.id.rv_cameras) : null;
            kotlin.jvm.internal.j.e(recyclerView2);
            this.bottomRecyclerView = recyclerView2;
            BottomSheetDialog bottomSheetDialog4 = this.bottomSheetDialog;
            TextView textView = bottomSheetDialog4 != null ? (TextView) bottomSheetDialog4.findViewById(R.id.tv_add_device) : null;
            kotlin.jvm.internal.j.e(textView);
            this.bottomAdd = textView;
            BottomSheetDialog bottomSheetDialog5 = this.bottomSheetDialog;
            TextView textView2 = bottomSheetDialog5 != null ? (TextView) bottomSheetDialog5.findViewById(R.id.tv_camera_numbers) : null;
            kotlin.jvm.internal.j.e(textView2);
            this.bottomTitle = textView2;
            BottomSheetDialog bottomSheetDialog6 = this.bottomSheetDialog;
            TextView textView3 = bottomSheetDialog6 != null ? (TextView) bottomSheetDialog6.findViewById(R.id.tv_no_camera) : null;
            kotlin.jvm.internal.j.e(textView3);
            this.bottomTip = textView3;
            BottomSheetDialog bottomSheetDialog7 = this.bottomSheetDialog;
            ImageView imageView2 = bottomSheetDialog7 != null ? (ImageView) bottomSheetDialog7.findViewById(R.id.iv_no_camera) : null;
            kotlin.jvm.internal.j.e(imageView2);
            this.bottomIv = imageView2;
            BottomSheetDialog bottomSheetDialog8 = this.bottomSheetDialog;
            View viewFindViewById = bottomSheetDialog8 != null ? bottomSheetDialog8.findViewById(R.id.design_bottom_sheet) : null;
            kotlin.jvm.internal.j.e(viewFindViewById);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            kotlin.jvm.internal.j.g(bottomSheetBehaviorFrom, "from(bottomSheetDialog?.…d.design_bottom_sheet)!!)");
            bottomSheetBehaviorFrom.setPeekHeight((getResources().getDisplayMetrics().heightPixels * 9) / 10);
            BottomSheetDialog bottomSheetDialog9 = this.bottomSheetDialog;
            if (bottomSheetDialog9 != null && (imageView = (ImageView) bottomSheetDialog9.findViewById(R.id.iv_close)) != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.u
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ModeSettingActivity.Ah(this.f53144a, view);
                    }
                });
            }
            TextView textView4 = this.bottomAdd;
            if (textView4 == null) {
                kotlin.jvm.internal.j.y("bottomAdd");
                textView4 = null;
            }
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ModeSettingActivity.Bh(this.f53145a, view);
                }
            });
            gp.d dVar = new gp.d() { // from class: com.tplink.iot.view.ipcamera.preview.mode.w
                @Override // gp.d
                public final void c(View view, int i11) {
                    ModeSettingActivity.Ch(this.f53146a, view, i11);
                }
            };
            RecyclerView recyclerView3 = this.bottomRecyclerView;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.j.y("bottomRecyclerView");
                recyclerView3 = null;
            }
            int[] iArr = {gp.a.f76753p, gp.a.f76754q, gp.a.f76752o, gp.a.f76756s, gp.a.f76757t};
            int[] iArr2 = {gp.a.f76753p};
            Object[] objArr = new Object[5];
            ArrayList<CameraPreviewInfo> arrayList = this.deviceAddedList;
            if (arrayList == null) {
                kotlin.jvm.internal.j.y("deviceAddedList");
                arrayList = null;
            }
            objArr[0] = arrayList;
            objArr[1] = this.bottomLocationList;
            objArr[2] = dVar;
            objArr[3] = this.isSelected;
            objArr[4] = this.bottomFirstOfflinePosition;
            recyclerView3.setAdapter(new DataBindingListAdapter(R.layout.item_mode_add_camera, iArr, iArr2, objArr));
        }
        TextView textView5 = this.bottomTitle;
        if (textView5 == null) {
            kotlin.jvm.internal.j.y("bottomTitle");
            textView5 = null;
        }
        textView5.setText(getString(R.string.memory_filter_selects, "0"));
        this.isSelected.clear();
        this.bottomLocationList.clear();
        xh();
        ArrayList<CameraPreviewInfo> arrayList2 = this.deviceAddedList;
        if (arrayList2 == null) {
            kotlin.jvm.internal.j.y("deviceAddedList");
            arrayList2 = null;
        }
        Fh(arrayList2);
        ArrayList<CameraPreviewInfo> arrayList3 = this.deviceAddedList;
        if (arrayList3 == null) {
            kotlin.jvm.internal.j.y("deviceAddedList");
            arrayList3 = null;
        }
        int size = arrayList3.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.isSelected.add(Boolean.FALSE);
            ArrayList<String> arrayList4 = this.bottomLocationList;
            ArrayList<CameraPreviewInfo> arrayList5 = this.deviceAddedList;
            if (arrayList5 == null) {
                kotlin.jvm.internal.j.y("deviceAddedList");
                arrayList5 = null;
            }
            CameraPreviewInfo cameraPreviewInfo = arrayList5.get(i11);
            kotlin.jvm.internal.j.g(cameraPreviewInfo, "deviceAddedList[i]");
            arrayList4.add(rh(cameraPreviewInfo));
        }
        yh();
        ImageView imageView3 = this.bottomIv;
        if (imageView3 == null) {
            kotlin.jvm.internal.j.y("bottomIv");
            imageView3 = null;
        }
        ArrayList<CameraPreviewInfo> arrayList6 = this.deviceAddedList;
        if (arrayList6 == null) {
            kotlin.jvm.internal.j.y("deviceAddedList");
            arrayList6 = null;
        }
        imageView3.setVisibility(arrayList6.isEmpty() ? 0 : 8);
        TextView textView6 = this.bottomTip;
        if (textView6 == null) {
            kotlin.jvm.internal.j.y("bottomTip");
            textView6 = null;
        }
        ArrayList<CameraPreviewInfo> arrayList7 = this.deviceAddedList;
        if (arrayList7 == null) {
            kotlin.jvm.internal.j.y("deviceAddedList");
            arrayList7 = null;
        }
        textView6.setVisibility(arrayList7.isEmpty() ? 0 : 8);
        RecyclerView recyclerView4 = this.bottomRecyclerView;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.j.y("bottomRecyclerView");
        } else {
            recyclerView = recyclerView4;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        BottomSheetDialog bottomSheetDialog10 = this.bottomSheetDialog;
        if (bottomSheetDialog10 != null) {
            bottomSheetDialog10.show();
        }
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f52966x;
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

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_mode_setting);
        this.inHomeMode = getIntent().getBooleanExtra("detection_home_mode", true);
        ArrayList<CameraPreviewInfo> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("preview_info_list");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList<>();
        }
        this.previewInfoList = parcelableArrayListExtra;
        this.deviceAddedList = new ArrayList<>();
        qh();
        ArrayList<CameraPreviewInfo> arrayList = this.previewInfoList;
        ArrayList<CameraPreviewInfo> arrayList2 = null;
        if (arrayList == null) {
            kotlin.jvm.internal.j.y("previewInfoList");
            arrayList = null;
        }
        Fh(arrayList);
        setTitle(this.inHomeMode ? R.string.camera_home_mode_settings : R.string.camera_away_mode_settings);
        ArrayList arrayList3 = new ArrayList();
        ArrayList<CameraPreviewInfo> arrayList4 = this.previewInfoList;
        if (arrayList4 == null) {
            kotlin.jvm.internal.j.y("previewInfoList");
            arrayList4 = null;
        }
        for (CameraPreviewInfo previewInfo : arrayList4) {
            ArrayList<String> arrayList5 = this.locationList;
            kotlin.jvm.internal.j.g(previewInfo, "previewInfo");
            arrayList5.add(rh(previewInfo));
            this.isEditMode.add(Boolean.FALSE);
            if (previewInfo.getOnline()) {
                arrayList3.add(previewInfo.getDeviceIdMD5());
            }
        }
        ph();
        gp.d dVar = new gp.d() { // from class: com.tplink.iot.view.ipcamera.preview.mode.q
            @Override // gp.d
            public final void c(View view, int i11) {
                ModeSettingActivity.sh(this.f53139a, view, i11);
            }
        };
        int i11 = oo.a.recycler_view;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(i11);
        int[] iArr = {gp.a.f76753p, gp.a.f76754q, gp.a.f76752o, gp.a.f76755r};
        int[] iArr2 = {gp.a.f76753p};
        Object[] objArr = new Object[4];
        ArrayList<CameraPreviewInfo> arrayList6 = this.previewInfoList;
        if (arrayList6 == null) {
            kotlin.jvm.internal.j.y("previewInfoList");
        } else {
            arrayList2 = arrayList6;
        }
        objArr[0] = arrayList2;
        objArr[1] = this.locationList;
        objArr[2] = dVar;
        objArr[3] = this.isEditMode;
        recyclerView.setAdapter(new DataBindingListAdapter(R.layout.item_mode_setting, iArr, iArr2, objArr));
        ModeSettingFooterViewBinding modeSettingFooterViewBinding = (ModeSettingFooterViewBinding) DataBindingUtil.inflate(getLayoutInflater(), R.layout.mode_setting_footer_view, (RecyclerView) _$_findCachedViewById(i11), false);
        modeSettingFooterViewBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ModeSettingActivity.uh(this.f53140a, view);
            }
        });
        RecyclerView.Adapter adapter = ((RecyclerView) _$_findCachedViewById(i11)).getAdapter();
        kotlin.jvm.internal.j.f(adapter, "null cannot be cast to non-null type com.tplink.iot.adapter.databinding.DataBindingListAdapter");
        ((DataBindingListAdapter) adapter).y(modeSettingFooterViewBinding.getRoot());
        ((Button) _$_findCachedViewById(oo.a.btn_bottom)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ModeSettingActivity.vh(this.f53141a, view);
            }
        });
        Eh(this.isEditMode.isEmpty());
        setNavigationIcon(R.drawable.menu_black_white_back);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_remove_device, menu);
        kotlin.jvm.internal.j.e(menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.action_remove_device);
        kotlin.jvm.internal.j.g(menuItemFindItem, "menu!!.findItem(R.id.action_remove_device)");
        this.editItem = menuItemFindItem;
        ArrayList<CameraPreviewInfo> arrayList = null;
        if (menuItemFindItem == null) {
            kotlin.jvm.internal.j.y("editItem");
            menuItemFindItem = null;
        }
        ArrayList<CameraPreviewInfo> arrayList2 = this.previewInfoList;
        if (arrayList2 == null) {
            kotlin.jvm.internal.j.y("previewInfoList");
        } else {
            arrayList = arrayList2;
        }
        menuItemFindItem.setEnabled(!arrayList.isEmpty());
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.action_remove_device) {
            nh();
        }
        return super.onOptionsItemSelected(item);
    }
}
