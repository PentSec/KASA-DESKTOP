package com.tplink.iot.view.cloudvideo.filter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.cloudvideo.CloudVideoTypeFilterAdapter;
import com.tplink.iot.view.cloudvideo.filter.CloudVideoFilterDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import com.tplink.libiotcloud.bean.cloudvideo.EnumVideoEventType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CloudVideoFilterDialog.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 62\u00020\u0001:\u000278B\u0007¢\u0006\u0004\b3\u00104B\u001b\b\u0016\u0012\u0006\u0010.\u001a\u00020+\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b3\u00105J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0014J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014R&\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R&\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R&\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0016j\b\u0012\u0004\u0012\u00020\u000f`\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010&\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010!R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101¨\u00069"}, d2 = {"Lcom/tplink/iot/view/cloudvideo/filter/CloudVideoFilterDialog;", "Lcom/tplink/libbaseui/base/view/colorbulb/BaseBottomSheetDialogFragment;", "Landroid/view/View;", "view", "Lpf0/j;", "jd", "Yc", "qd", "pd", "", "kd", "", "getLayoutId", "Lc", "Ljava/util/HashSet;", "Lcom/tplink/libiotcloud/bean/cloudvideo/EnumVideoEventType;", "Lkotlin/collections/HashSet;", "d", "Ljava/util/HashSet;", "cloudVideoFilter", "e", "cloudVideoFilterLater", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "eventTypeList", "Lcom/tplink/iot/view/cloudvideo/filter/CloudVideoFilterDialog$b;", "g", "Lcom/tplink/iot/view/cloudvideo/filter/CloudVideoFilterDialog$b;", "filterCallBack", "Landroid/widget/TextView;", "i", "Landroid/widget/TextView;", "tv_apply", "k", "tv_back", "o", "tv_clear", "Landroidx/recyclerview/widget/RecyclerView;", "p", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "q", "Ljava/lang/String;", "deviceId", "Lcom/tplink/iot/adapter/cloudvideo/CloudVideoTypeFilterAdapter;", "r", "Lcom/tplink/iot/adapter/cloudvideo/CloudVideoTypeFilterAdapter;", "mAdapter", "<init>", "()V", "(Ljava/lang/String;Lcom/tplink/iot/view/cloudvideo/filter/CloudVideoFilterDialog$b;)V", "v", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudVideoFilterDialog extends BaseBottomSheetDialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private HashSet<EnumVideoEventType> cloudVideoFilter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private HashSet<EnumVideoEventType> cloudVideoFilterLater;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ArrayList<EnumVideoEventType> eventTypeList;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b filterCallBack;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TextView tv_apply;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextView tv_back;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TextView tv_clear;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private RecyclerView recyclerView;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String deviceId;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private CloudVideoTypeFilterAdapter mAdapter;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f49726s;

    /* JADX INFO: compiled from: CloudVideoFilterDialog.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/cloudvideo/filter/CloudVideoFilterDialog$b;", "", "Ljava/util/HashSet;", "Lcom/tplink/libiotcloud/bean/cloudvideo/EnumVideoEventType;", "Lkotlin/collections/HashSet;", "filter", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(HashSet<EnumVideoEventType> hashSet);
    }

    /* JADX INFO: compiled from: CloudVideoFilterDialog.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/cloudvideo/filter/CloudVideoFilterDialog$c", "Lcom/tplink/iot/adapter/cloudvideo/CloudVideoTypeFilterAdapter$a;", "Lcom/tplink/libiotcloud/bean/cloudvideo/EnumVideoEventType;", "eventType", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements CloudVideoTypeFilterAdapter.a {
        c() {
        }

        @Override // com.tplink.iot.adapter.cloudvideo.CloudVideoTypeFilterAdapter.a
        public void a(EnumVideoEventType eventType) {
            j.h(eventType, "eventType");
            CloudVideoFilterDialog.this.qd();
        }
    }

    public CloudVideoFilterDialog() {
        this.f49726s = new LinkedHashMap();
        this.cloudVideoFilter = new HashSet<>();
        this.cloudVideoFilterLater = new HashSet<>();
        this.eventTypeList = new ArrayList<>();
    }

    private final void Yc() {
        TextView textView = this.tv_apply;
        TextView textView2 = null;
        if (textView == null) {
            j.y("tv_apply");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: zu.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CloudVideoFilterDialog.Zc(this.f94004a, view);
            }
        });
        TextView textView3 = this.tv_back;
        if (textView3 == null) {
            j.y("tv_back");
            textView3 = null;
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: zu.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CloudVideoFilterDialog.cd(this.f94005a, view);
            }
        });
        TextView textView4 = this.tv_clear;
        if (textView4 == null) {
            j.y("tv_clear");
        } else {
            textView2 = textView4;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: zu.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CloudVideoFilterDialog.gd(this.f94006a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zc(CloudVideoFilterDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.pd();
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(CloudVideoFilterDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(CloudVideoFilterDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.cloudVideoFilterLater.clear();
        CloudVideoTypeFilterAdapter cloudVideoTypeFilterAdapter = this$0.mAdapter;
        if (cloudVideoTypeFilterAdapter == null) {
            j.y("mAdapter");
            cloudVideoTypeFilterAdapter = null;
        }
        cloudVideoTypeFilterAdapter.notifyDataSetChanged();
        this$0.qd();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void jd(android.view.View r7) {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.cloudvideo.filter.CloudVideoFilterDialog.jd(android.view.View):void");
    }

    private final boolean kd() {
        if (this.cloudVideoFilter.size() == this.cloudVideoFilterLater.size()) {
            return this.cloudVideoFilter.containsAll(this.cloudVideoFilterLater);
        }
        return false;
    }

    private final void pd() {
        this.cloudVideoFilter.clear();
        this.cloudVideoFilter.addAll(this.cloudVideoFilterLater);
        b bVar = this.filterCallBack;
        if (bVar != null) {
            bVar.a(this.cloudVideoFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qd() {
        TextView textView = this.tv_apply;
        if (textView == null) {
            j.y("tv_apply");
            textView = null;
        }
        textView.setEnabled(!kd());
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        j.h(view, "view");
        Rc(false);
        jd(view);
        Yc();
    }

    public void _$_clearFindViewByIdCache() {
        this.f49726s.clear();
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return R.layout.activity_cloud_video_filter;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CloudVideoFilterDialog(String deviceId, b bVar) {
        this();
        j.h(deviceId, "deviceId");
        this.filterCallBack = bVar;
        this.deviceId = deviceId;
    }
}
