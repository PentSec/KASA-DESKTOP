package com.tplink.iot.robot.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.ItemRadioListWithExplainBinding;
import com.tplink.iot.databinding.LayoutRobotScheduleCleanSettingsBinding;
import com.tplink.iot.robot.detail.model.RobotCleanConfigType;
import com.tplink.iot.robot.setting.adapter.RobotSingleChoiceWithExplainAdapter;
import com.tplink.iot.robot.setting.adapter.itemdecoration.RobotSettingsItemDecoration;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.robot.widget.RobotMapShortcutListView;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanAttr;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotScheduleCleanSettingView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010%\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 z2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001>B'\b\u0007\u0012\u0006\u0010t\u001a\u00020s\u0012\n\b\u0002\u0010v\u001a\u0004\u0018\u00010u\u0012\b\b\u0002\u0010w\u001a\u00020\u000b¢\u0006\u0004\bx\u0010yJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J \u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J \u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002J\b\u0010\u001a\u001a\u00020\u0004H\u0002J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001bJ \u0010#\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020\u001bJ\u0016\u0010$\u001a\u00020\u00042\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016J\u0014\u0010(\u001a\u00020\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u001bH\u0000¢\u0006\u0004\b*\u0010+J\u000e\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u001bJ\u000e\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u001bJ\u0012\u00102\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u000101H\u0016J\u0010\u00103\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u001e\u00106\u001a\u00020\u00042\u0016\b\u0002\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u000104J\u001c\u00108\u001a\u00020\u00042\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0004\u0018\u000104J\u0017\u00109\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0011H\u0000¢\u0006\u0004\b9\u0010:J\u0006\u0010;\u001a\u00020 R\u001c\u0010@\u001a\n =*\u0004\u0018\u00010<0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\"\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010FR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0016\u0010J\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010FR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR(\u0010S\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0%0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010U\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010LR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010VR\u0016\u0010X\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010FR\u0016\u0010Y\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010FR!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010Z\u001a\u0004\b[\u0010\\R!\u0010'\u001a\b\u0012\u0004\u0012\u00020]0\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010Z\u001a\u0004\b^\u0010\\R!\u0010`\u001a\b\u0012\u0004\u0012\u00020&0\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010Z\u001a\u0004\b_\u0010\\R/\u0010d\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00160P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010Z\u001a\u0004\bb\u0010cR\u0018\u0010g\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010fR\u0018\u0010i\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010hR$\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010jR$\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010jR\u0016\u0010l\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0016\u0010)\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010DR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010DR!\u0010r\u001a\b\u0012\u0004\u0012\u00020o0%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010Z\u001a\u0004\bq\u0010\\¨\u0006{"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotScheduleCleanSettingView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/robot/widget/RobotMapShortcutListView$c;", "Lpf0/j;", "w", "t", "v", "u", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "", "cleanNumber", RobotCleanConfig.SUCTION, RobotCleanConfig.CISTERN, "z", "C", "", "deviceIdMD5", "setMapDrawableViewItem", "setMapEditOperationMode", "mapId", "", "Lcu/e;", "mapShortcutList", "s", "x", "", "offline", "setOffline", "save", "setRightSave", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "cleanAttr", "isSupportMap", "setData", "setRobotMapShortCuts", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleInfo;", "customList", "setCustomCleanConfig", "mapException", "setMapException$Kasa_2_13_101_402__20250219092900_kasaPlaystoreDistRelease", "(Z)V", "setMapException", "support", "setRobotSupportMop", "equipped", "setRobotMopEquipped", "Landroid/view/View;", "onClick", "Ff", "Lkotlin/Function1;", "onMapSelectedListener", "setOnMapSelected", "saveListener", "setSaveListener", "q", "(Ljava/lang/String;)V", "getCleanAttr", "Lcom/tplink/iot/databinding/LayoutRobotScheduleCleanSettingsBinding;", "kotlin.jvm.PlatformType", "a", "Lcom/tplink/iot/databinding/LayoutRobotScheduleCleanSettingsBinding;", "binding", "b", "Ljava/lang/String;", "c", "Z", "d", "I", "e", "f", "g", "cleanMode", "i", "Ljava/lang/Integer;", "k", "Ljava/util/List;", "roomList", "", "o", "Ljava/util/Map;", "roomMap", "p", "customRuleId", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "r", "currentModePosition", "tabIndex", "Lpf0/f;", "getMapShortcutList", "()Ljava/util/List;", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter$a;", "getCustomList", "getCustomCleanRuleInfoList", "customCleanRuleInfoList", "y", "getCustomCleanRuleInfoMap", "()Ljava/util/Map;", "customCleanRuleInfoMap", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter;", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter;", "customAdapter", "Landroid/view/View;", "viewEmpty", "Lyf0/l;", "H", "initRooms", "L", "M", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapViewItem;", "P", "getViewItemList", "viewItemList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", ExifInterface.LONGITUDE_WEST, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotScheduleCleanSettingView extends FrameLayout implements View.OnClickListener, RobotMapShortcutListView.c {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private View viewEmpty;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private yf0.l<? super Integer, pf0.j> onMapSelectedListener;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private yf0.l<? super Boolean, pf0.j> saveListener;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean initRooms;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean mapException;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private boolean offline;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final pf0.f viewItemList;
    public Map<Integer, View> Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutRobotScheduleCleanSettingsBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportMap;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int suction;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int cistern;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int cleanNumber;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int cleanMode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Integer mapId;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> roomList;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Map<Integer, List<Integer>> roomMap;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Integer customRuleId;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private CleanAttr cleanAttr;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int currentModePosition;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int tabIndex;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mapShortcutList;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f customList;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f customCleanRuleInfoList;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f customCleanRuleInfoMap;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private RobotSingleChoiceWithExplainAdapter customAdapter;

    /* JADX INFO: compiled from: RobotScheduleCleanSettingView.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/widget/RobotScheduleCleanSettingView$b", "Lua0/g;", "", "", "selectedRoomIdList", "Lpf0/j;", "j1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ua0.g {
        b() {
        }

        @Override // ua0.g
        public void j1(List<String> list) {
            List<String> listL;
            yf0.l lVar;
            if (RobotScheduleCleanSettingView.this.currentModePosition == 1 && RobotScheduleCleanSettingView.this.tabIndex == 0 && (lVar = RobotScheduleCleanSettingView.this.saveListener) != null) {
                List<String> list2 = list;
                lVar.invoke(Boolean.valueOf(!(list2 == null || list2.isEmpty())));
            }
            if (RobotScheduleCleanSettingView.this.initRooms && (listL = ra0.b.l(RobotScheduleCleanSettingView.this.deviceIdMD5, RobotScheduleCleanSettingView.this.binding.f37952b)) != null) {
                ArrayList arrayList = new ArrayList();
                for (String mapId : listL) {
                    kotlin.jvm.internal.j.g(mapId, "mapId");
                    Integer numK = kotlin.text.s.k(mapId);
                    if (numK != null) {
                        arrayList.add(numK);
                    }
                }
                RobotScheduleCleanSettingView robotScheduleCleanSettingView = RobotScheduleCleanSettingView.this;
                robotScheduleCleanSettingView.roomList.clear();
                robotScheduleCleanSettingView.roomList.addAll(arrayList);
            }
            RobotScheduleCleanSettingView.this.initRooms = true;
        }
    }

    /* JADX INFO: compiled from: RobotScheduleCleanSettingView.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/widget/RobotScheduleCleanSettingView$c", "Lua0/e;", "", "mapNotEmpty", "mapRoomFlag", "Lpf0/j;", "v3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements ua0.e {
        c() {
        }

        @Override // ua0.e
        public void v3(boolean z11, boolean z12) {
            Log.d("drawRobotMapView", "onRobotMapDrawingDone: " + z11 + ", " + z12);
            if (RobotScheduleCleanSettingView.this.offline) {
                return;
            }
            RobotScheduleCleanSettingView.this.setMapException$Kasa_2_13_101_402__20250219092900_kasaPlaystoreDistRelease(!z12);
        }
    }

    /* JADX INFO: compiled from: RobotScheduleCleanSettingView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/robot/widget/RobotScheduleCleanSettingView$d", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "Lcom/tplink/iot/robot/detail/model/RobotCleanConfigType;", "configType", "", "configValue", "Lpf0/j;", "C2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "ba", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements RobotMapCleanConfigView.a {

        /* JADX INFO: compiled from: RobotScheduleCleanSettingView.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49100a;

            static {
                int[] iArr = new int[RobotCleanConfigType.values().length];
                try {
                    iArr[RobotCleanConfigType.TYPE_CLEAN_TIMES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RobotCleanConfigType.TYPE_MOP_LEVEL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RobotCleanConfigType.TYPE_SWEEP_LEVEL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f49100a = iArr;
            }
        }

        d() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void C2(RobotCleanConfigType configType, int i11) {
            kotlin.jvm.internal.j.h(configType, "configType");
            int i12 = a.f49100a[configType.ordinal()];
            if (i12 == 1) {
                RobotScheduleCleanSettingView.this.cleanNumber = i11;
            } else if (i12 == 2) {
                RobotScheduleCleanSettingView.this.cistern = i11;
            } else if (i12 == 3) {
                RobotScheduleCleanSettingView.this.suction = i11;
            }
            yf0.l lVar = RobotScheduleCleanSettingView.this.saveListener;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void ba(RobotCleanConfig cleanConfig) {
            kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
        }
    }

    /* JADX INFO: compiled from: RobotScheduleCleanSettingView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/robot/widget/RobotScheduleCleanSettingView$e", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$b;", "Lpf0/j;", "D8", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements RobotMapCleanConfigView.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RobotMapCleanConfigView f49101a;

        e(RobotMapCleanConfigView robotMapCleanConfigView) {
            this.f49101a = robotMapCleanConfigView;
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.b
        public void D8() {
            if (this.f49101a.getContext() instanceof FragmentActivity) {
                RobotMopLevelGuidanceBottomFragment robotMopLevelGuidanceBottomFragmentA = RobotMopLevelGuidanceBottomFragment.INSTANCE.a();
                Context context = this.f49101a.getContext();
                kotlin.jvm.internal.j.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                kotlin.jvm.internal.j.g(supportFragmentManager, "context as FragmentActiv…y).supportFragmentManager");
                robotMopLevelGuidanceBottomFragmentA.Zc(supportFragmentManager);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotScheduleCleanSettingView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void A() {
        getCustomList().clear();
        List<CustomCleanRuleInfo> list = getCustomCleanRuleInfoMap().get(this.mapId);
        if (list == null) {
            return;
        }
        getMapShortcutList().size();
        boolean z11 = false;
        for (CustomCleanRuleInfo customCleanRuleInfo : list) {
            String ruleName = customCleanRuleInfo.getRuleName();
            if (ruleName != null) {
                String str = ruleName.length() > 0 ? ruleName : null;
                if (str != null) {
                    Integer numValueOf = Integer.valueOf(customCleanRuleInfo.getId());
                    Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        String strS = s(String.valueOf(this.mapId), getMapShortcutList());
                        if (strS == null) {
                            strS = getContext().getString(R.string.robot_unnamed_map);
                            kotlin.jvm.internal.j.g(strS, "context.getString(R.string.robot_unnamed_map)");
                        }
                        String str2 = strS;
                        Integer num2 = this.customRuleId;
                        boolean z12 = num2 != null && iIntValue == num2.intValue();
                        z11 = z11 || z12;
                        getCustomList().add(new RobotSingleChoiceWithExplainAdapter.Item(str, str2, z12, false, iIntValue));
                    }
                }
            }
        }
        if (z11 || !(!getCustomList().isEmpty())) {
            return;
        }
        getCustomList().get(0).f(true);
        this.customRuleId = Integer.valueOf(getCustomList().get(0).getId());
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void B() {
        /*
            r6 = this;
            r6.v()
            java.util.List r0 = r6.getCustomList()
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto L3b
            com.tplink.iot.databinding.LayoutRobotScheduleCleanSettingsBinding r0 = r6.binding
            androidx.databinding.ViewStubProxy r0 = r0.f37968y
            boolean r0 = r0.isInflated()
            if (r0 != 0) goto L46
            com.tplink.iot.databinding.LayoutRobotScheduleCleanSettingsBinding r0 = r6.binding
            androidx.databinding.ViewStubProxy r0 = r0.f37968y
            android.view.ViewStub r0 = r0.getViewStub()
            if (r0 == 0) goto L27
            android.view.View r0 = r0.inflate()
            goto L28
        L27:
            r0 = r1
        L28:
            r6.viewEmpty = r0
            if (r0 == 0) goto L46
            r2 = 2131369458(0x7f0a1df2, float:1.8358895E38)
            android.view.View r0 = r0.findViewById(r2)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r0 == 0) goto L46
            r0.setOnClickListener(r6)
            goto L46
        L3b:
            com.tplink.iot.robot.setting.adapter.RobotSingleChoiceWithExplainAdapter r0 = r6.customAdapter
            if (r0 == 0) goto L46
            java.util.List r2 = r6.getCustomList()
            r0.t(r2)
        L46:
            com.tplink.iot.robot.setting.adapter.RobotSingleChoiceWithExplainAdapter r0 = r6.customAdapter
            r2 = 8
            r3 = 0
            if (r0 == 0) goto L66
            kotlin.jvm.internal.j.e(r0)
            int r0 = r0.getItemCount()
            if (r0 != 0) goto L66
            android.view.View r0 = r6.viewEmpty
            if (r0 != 0) goto L5b
            goto L5e
        L5b:
            r0.setVisibility(r3)
        L5e:
            com.tplink.iot.databinding.LayoutRobotScheduleCleanSettingsBinding r0 = r6.binding
            androidx.recyclerview.widget.RecyclerView r0 = r0.f37960o
            r0.setVisibility(r2)
            goto L75
        L66:
            android.view.View r0 = r6.viewEmpty
            if (r0 != 0) goto L6b
            goto L6e
        L6b:
            r0.setVisibility(r2)
        L6e:
            com.tplink.iot.databinding.LayoutRobotScheduleCleanSettingsBinding r0 = r6.binding
            androidx.recyclerview.widget.RecyclerView r0 = r0.f37960o
            r0.setVisibility(r3)
        L75:
            int r0 = r6.currentModePosition
            r2 = 1
            if (r0 != r2) goto Lac
            int r0 = r6.tabIndex
            if (r0 != r2) goto Lac
            yf0.l<? super java.lang.Boolean, pf0.j> r0 = r6.saveListener
            if (r0 == 0) goto Lac
            java.util.List r4 = r6.getCustomList()
            java.util.Collection r4 = (java.util.Collection) r4
            eg0.d r4 = kotlin.collections.p.j(r4)
            com.tplink.iot.robot.setting.adapter.RobotSingleChoiceWithExplainAdapter r5 = r6.customAdapter
            if (r5 == 0) goto L98
            int r1 = r5.getSelectedPosition()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L98:
            if (r1 == 0) goto La5
            int r1 = r1.intValue()
            boolean r1 = r4.g(r1)
            if (r1 == 0) goto La5
            r3 = r2
        La5:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            r0.invoke(r1)
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.widget.RobotScheduleCleanSettingView.B():void");
    }

    private final void C() {
        setMapDrawableViewItem(this.deviceIdMD5);
        setMapEditOperationMode(this.deviceIdMD5);
        String str = this.deviceIdMD5;
        FrameLayout frameLayout = this.binding.f37952b;
        List<Integer> list = this.roomList;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        ra0.b.c0(str, frameLayout, arrayList);
    }

    private final List<CustomCleanRuleInfo> getCustomCleanRuleInfoList() {
        return (List) this.customCleanRuleInfoList.getValue();
    }

    private final Map<Integer, List<CustomCleanRuleInfo>> getCustomCleanRuleInfoMap() {
        return (Map) this.customCleanRuleInfoMap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RobotSingleChoiceWithExplainAdapter.Item> getCustomList() {
        return (List) this.customList.getValue();
    }

    private final List<cu.e> getMapShortcutList() {
        return (List) this.mapShortcutList.getValue();
    }

    private final List<RobotMapViewItem> getViewItemList() {
        return (List) this.viewItemList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(RobotScheduleCleanSettingView this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.C();
        this$0.binding.e(Integer.valueOf(this$0.getMapShortcutList().size()));
    }

    private final String s(String mapId, List<cu.e> mapShortcutList) {
        for (cu.e eVar : mapShortcutList) {
            if (kotlin.jvm.internal.j.c(eVar.getMapId(), mapId)) {
                return eVar.getMapName();
            }
        }
        return null;
    }

    public static /* synthetic */ void setData$default(RobotScheduleCleanSettingView robotScheduleCleanSettingView, CleanAttr cleanAttr, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        robotScheduleCleanSettingView.setData(cleanAttr, str, z11);
    }

    private final void setMapDrawableViewItem(String str) {
        ra0.b.M(str, this.binding.f37952b, getViewItemList());
    }

    private final void setMapEditOperationMode(String str) {
        ra0.b.N(str, this.binding.f37952b, RobotMapEditOperation.OPERATION_UPDATE_ROOM_ORDER);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setOnMapSelected$default(RobotScheduleCleanSettingView robotScheduleCleanSettingView, yf0.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lVar = null;
        }
        robotScheduleCleanSettingView.setOnMapSelected(lVar);
    }

    private final void t() {
        RobotMapCleanConfigView robotMapCleanConfigView = this.binding.f37967x;
        robotMapCleanConfigView.setRobotCleanConfigChangedListener(new d());
        robotMapCleanConfigView.setRobotCleanConfig(new RobotCleanConfig(this.cleanNumber, this.suction, this.cistern, null, 8, null));
        robotMapCleanConfigView.setCleanTimesSettingTipsVisibility(false);
        robotMapCleanConfigView.setShowMopQuestionIcon(true, new e(robotMapCleanConfigView));
    }

    private final void u() {
        ItemRadioListWithExplainBinding itemRadioListWithExplainBinding = this.binding.f37959k;
        itemRadioListWithExplainBinding.e(this);
        itemRadioListWithExplainBinding.f36496e.setText(getContext().getString(R.string.robot_everywhere_cleaning));
        itemRadioListWithExplainBinding.f36495d.setVisibility(8);
        AppCompatImageView ivCheck = itemRadioListWithExplainBinding.f36492a;
        kotlin.jvm.internal.j.g(ivCheck, "ivCheck");
        ivCheck.setVisibility(this.currentModePosition == 0 ? 0 : 8);
        ItemRadioListWithExplainBinding itemRadioListWithExplainBinding2 = this.binding.f37957g;
        itemRadioListWithExplainBinding2.e(this);
        itemRadioListWithExplainBinding2.d(Boolean.TRUE);
        itemRadioListWithExplainBinding2.f36496e.setText(getContext().getString(R.string.robot_room_cleaning));
        AppCompatTextView tvItemExplain = itemRadioListWithExplainBinding2.f36495d;
        kotlin.jvm.internal.j.g(tvItemExplain, "tvItemExplain");
        tvItemExplain.setVisibility(0);
        itemRadioListWithExplainBinding2.f36495d.setText(getContext().getString(R.string.robot_feature_unavailable));
        itemRadioListWithExplainBinding2.f36493b.setVisibility(8);
        AppCompatImageView ivCheck2 = itemRadioListWithExplainBinding2.f36492a;
        kotlin.jvm.internal.j.g(ivCheck2, "ivCheck");
        ivCheck2.setVisibility(this.currentModePosition != 0 && !this.mapException ? 0 : 8);
        if (this.offline) {
            setOffline(true);
        }
    }

    private final void v() {
        if (this.customAdapter != null) {
            return;
        }
        Context context = getContext();
        kotlin.jvm.internal.j.g(context, "context");
        RobotSettingsItemDecoration robotSettingsItemDecoration = new RobotSettingsItemDecoration(context, 1);
        robotSettingsItemDecoration.setDrawable(new ColorDrawable(ContextCompat.getColor(getContext(), R.color.common_iot_divider)));
        RecyclerView recyclerView = this.binding.f37960o;
        recyclerView.addItemDecoration(robotSettingsItemDecoration);
        RobotSingleChoiceWithExplainAdapter robotSingleChoiceWithExplainAdapter = new RobotSingleChoiceWithExplainAdapter(getCustomList(), new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.widget.RobotScheduleCleanSettingView$initCustom$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                RobotScheduleCleanSettingView robotScheduleCleanSettingView = this.this$0;
                robotScheduleCleanSettingView.customRuleId = Integer.valueOf(((RobotSingleChoiceWithExplainAdapter.Item) robotScheduleCleanSettingView.getCustomList().get(i11)).getId());
                yf0.l lVar = this.this$0.saveListener;
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                }
            }
        });
        this.customAdapter = robotSingleChoiceWithExplainAdapter;
        recyclerView.setAdapter(robotSingleChoiceWithExplainAdapter);
    }

    private final void w() {
        LinearLayout linearLayout = this.binding.f37955e;
        kotlin.jvm.internal.j.g(linearLayout, "binding.layoutCleaningMode");
        linearLayout.setVisibility(8);
        t();
    }

    private final void x() {
        Context context = getContext();
        kotlin.jvm.internal.j.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "context as FragmentActiv…y).supportFragmentManager");
        new TPLongMaterialDialogV2.Builder(getContext()).setMessage(R.string.robot_map_schedule_require_room_tips).m(R.string.view_details, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.widget.a0
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotScheduleCleanSettingView.y(supportFragmentManager, view);
            }
        }).i(R.string.common_ok, R.color.common_iot_main_blue, null).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(FragmentManager fragmentManager, View view) {
        kotlin.jvm.internal.j.h(fragmentManager, "$fragmentManager");
        RobotMapExceptionBottomFragment.INSTANCE.a().kd(fragmentManager);
    }

    private final void z(int i11, int i12, int i13) {
        this.binding.f37967x.setRobotCleanConfig(new RobotCleanConfig(i11, i12, i13, null, 8, null));
    }

    @Override // com.tplink.iot.robot.widget.RobotMapShortcutListView.c
    public void Ff(String mapId) {
        kotlin.jvm.internal.j.h(mapId, "mapId");
        this.binding.f37965v.setText(s(mapId, getMapShortcutList()));
        this.roomMap.put(this.mapId, new ArrayList(this.roomList));
        Integer numK = kotlin.text.s.k(mapId);
        if (numK != null) {
            int iIntValue = numK.intValue();
            this.mapId = Integer.valueOf(iIntValue);
            yf0.l<? super Integer, pf0.j> lVar = this.onMapSelectedListener;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(iIntValue));
            }
            this.roomList.clear();
            List<Integer> list = this.roomMap.get(Integer.valueOf(iIntValue));
            if (list != null) {
                this.roomList.addAll(list);
            }
        }
        q(mapId);
        A();
        if (this.tabIndex != 0) {
            B();
            return;
        }
        yf0.l<? super Boolean, pf0.j> lVar2 = this.saveListener;
        if (lVar2 != null) {
            lVar2.invoke(Boolean.valueOf(!this.roomList.isEmpty()));
        }
    }

    public final CleanAttr getCleanAttr() {
        Object next;
        if (!this.isSupportMap) {
            return new CleanAttr(this.cistern, 0, this.suction, this.cleanNumber, null, null, null, null, null, null, PointerIconCompat.TYPE_ALIAS, null);
        }
        if (this.currentModePosition == 0) {
            if (this.tabIndex == 0) {
                return new CleanAttr(this.cistern, 0, this.suction, this.cleanNumber, 0, null, Boolean.FALSE, null, null, null, 930, null);
            }
            return new CleanAttr(this.cistern, 0, this.suction, this.cleanNumber, 3, this.mapId, Boolean.TRUE, null, null, 0, 386, null);
        }
        if (this.tabIndex == 0) {
            FrameLayout frameLayout = this.binding.f37952b;
            this.roomList.clear();
            List<String> listL = ra0.b.l(this.deviceIdMD5, frameLayout);
            if (listL != null) {
                ArrayList arrayList = new ArrayList();
                for (String it : listL) {
                    kotlin.jvm.internal.j.g(it, "it");
                    Integer numK = kotlin.text.s.k(it);
                    if (numK != null) {
                        arrayList.add(numK);
                    }
                }
                this.roomList.addAll(arrayList);
            }
            return new CleanAttr(this.cistern, 0, this.suction, this.cleanNumber, 3, this.mapId, Boolean.TRUE, this.roomList, null, null, 770, null);
        }
        int i11 = this.cistern;
        int i12 = this.suction;
        int i13 = this.cleanNumber;
        Iterator<T> it2 = getCustomCleanRuleInfoList().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            int id2 = ((CustomCleanRuleInfo) next).getId();
            Integer num = this.customRuleId;
            if (num != null && id2 == num.intValue()) {
                break;
            }
        }
        CustomCleanRuleInfo customCleanRuleInfo = (CustomCleanRuleInfo) next;
        return new CleanAttr(i11, 0, i12, i13, 5, customCleanRuleInfo != null ? customCleanRuleInfo.getMapId() : null, null, null, null, this.customRuleId, 450, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = this.binding.f37961p.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            this.binding.i(0);
            this.tabIndex = 0;
            if (this.currentModePosition == 0) {
                yf0.l<? super Boolean, pf0.j> lVar = this.saveListener;
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                    return;
                }
                return;
            }
            C();
            yf0.l<? super Boolean, pf0.j> lVar2 = this.saveListener;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.valueOf(!this.roomList.isEmpty()));
                return;
            }
            return;
        }
        int id3 = this.binding.f37962q.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            if (this.currentModePosition == 0) {
                this.binding.i(1);
                this.tabIndex = 1;
                yf0.l<? super Boolean, pf0.j> lVar3 = this.saveListener;
                if (lVar3 != null) {
                    lVar3.invoke(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (this.mapException) {
                x();
                return;
            }
            this.binding.i(1);
            this.tabIndex = 1;
            B();
            return;
        }
        int id4 = this.binding.f37958i.getId();
        if (numValueOf != null && numValueOf.intValue() == id4) {
            RobotMapSelectorBottomFragment robotMapSelectorBottomFragmentA = RobotMapSelectorBottomFragment.INSTANCE.a(this.deviceIdMD5);
            Context context = getContext();
            kotlin.jvm.internal.j.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "context as FragmentActiv…y).supportFragmentManager");
            robotMapSelectorBottomFragmentA.jd(supportFragmentManager, getMapShortcutList(), this);
            return;
        }
        int id5 = this.binding.f37959k.f36494c.getId();
        if (numValueOf != null && numValueOf.intValue() == id5) {
            this.currentModePosition = 0;
            this.tabIndex = 0;
            this.binding.d(0);
            this.binding.i(Integer.valueOf(this.tabIndex));
            this.binding.f37957g.f36492a.setVisibility(8);
            this.binding.f37959k.f36492a.setVisibility(0);
            yf0.l<? super Boolean, pf0.j> lVar4 = this.saveListener;
            if (lVar4 != null) {
                lVar4.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        int id6 = this.binding.f37957g.f36494c.getId();
        if (numValueOf == null || numValueOf.intValue() != id6) {
            int id7 = this.binding.f37959k.f36493b.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                if (this.mapException) {
                    x();
                    return;
                }
                return;
            } else {
                if (numValueOf != null && numValueOf.intValue() == R.id.tv_learn_more) {
                    WssAmazonInstrWebActivity.mh(getContext(), "https://www.tapo.com/product/robot-vacuum/tapo-rv30-plus/?app=tapo");
                    return;
                }
                return;
            }
        }
        if (this.mapException) {
            x();
            return;
        }
        C();
        yf0.l<? super Boolean, pf0.j> lVar5 = this.saveListener;
        if (lVar5 != null) {
            lVar5.invoke(Boolean.valueOf(!this.roomList.isEmpty()));
        }
        this.currentModePosition = 1;
        this.tabIndex = 0;
        this.binding.d(1);
        this.binding.i(Integer.valueOf(this.tabIndex));
        this.binding.f37957g.f36492a.setVisibility(0);
        this.binding.f37959k.f36492a.setVisibility(8);
    }

    public final void q(String mapId) {
        kotlin.jvm.internal.j.h(mapId, "mapId");
        ra0.b.g(this.deviceIdMD5, this.binding.f37952b, mapId, getViewItemList(), false, kotlin.collections.r.l(new b(), new c())).l(new df0.a() { // from class: com.tplink.iot.robot.widget.z
            @Override // df0.a
            public final void run() {
                RobotScheduleCleanSettingView.r(this.f49242a);
            }
        }).C();
    }

    public final void setCustomCleanConfig(List<CustomCleanRuleInfo> customList) {
        kotlin.jvm.internal.j.h(customList, "customList");
        getCustomCleanRuleInfoList().clear();
        getCustomCleanRuleInfoList().addAll(customList);
        getCustomCleanRuleInfoMap().clear();
        for (CustomCleanRuleInfo customCleanRuleInfo : getCustomCleanRuleInfoList()) {
            if (getCustomCleanRuleInfoMap().containsKey(customCleanRuleInfo.getMapId())) {
                List<CustomCleanRuleInfo> list = getCustomCleanRuleInfoMap().get(customCleanRuleInfo.getMapId());
                if (list != null) {
                    list.add(customCleanRuleInfo);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(customCleanRuleInfo);
                getCustomCleanRuleInfoMap().put(customCleanRuleInfo.getMapId(), arrayList);
            }
        }
        A();
        B();
    }

    public final void setData(CleanAttr cleanAttr, String deviceIdMD5, boolean z11) {
        kotlin.jvm.internal.j.h(cleanAttr, "cleanAttr");
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        this.cleanAttr = cleanAttr;
        this.cistern = cleanAttr.getCistern();
        this.suction = cleanAttr.getSuction();
        int cleanNumber = cleanAttr.getCleanNumber();
        this.cleanNumber = cleanNumber;
        z(cleanNumber, this.suction, this.cistern);
        if (z11) {
            this.deviceIdMD5 = deviceIdMD5;
            this.isSupportMap = z11;
            this.mapId = cleanAttr.getMapId();
            Integer cleanMode = cleanAttr.getCleanMode();
            this.cleanMode = cleanMode != null ? cleanMode.intValue() : 0;
            this.customRuleId = cleanAttr.getCustomRuleId();
            List<Integer> roomList = cleanAttr.getRoomList();
            if (roomList != null) {
                this.roomList.clear();
                this.roomList.addAll(roomList);
            }
            int i11 = this.cleanMode;
            if (i11 == 0) {
                this.currentModePosition = 0;
                this.tabIndex = 0;
            } else if (i11 == 3) {
                Integer customRuleId = cleanAttr.getCustomRuleId();
                if (customRuleId != null && customRuleId.intValue() == 0) {
                    this.currentModePosition = 0;
                    this.tabIndex = 1;
                } else {
                    this.currentModePosition = 1;
                    this.tabIndex = 0;
                    C();
                }
            } else if (i11 != 5) {
                this.currentModePosition = 0;
                this.tabIndex = 0;
            } else {
                this.currentModePosition = 1;
                this.tabIndex = 1;
                if (getCustomList().isEmpty()) {
                    A();
                }
                B();
            }
            this.binding.i(Integer.valueOf(this.tabIndex));
            this.binding.d(Integer.valueOf(this.currentModePosition));
            this.binding.f(this);
            this.binding.h(Boolean.valueOf(z11));
            this.binding.e(Integer.valueOf(getMapShortcutList().size()));
            u();
        }
    }

    public final void setMapException$Kasa_2_13_101_402__20250219092900_kasaPlaystoreDistRelease(boolean mapException) {
        this.mapException = mapException;
        ItemRadioListWithExplainBinding itemRadioListWithExplainBinding = this.binding.f37957g;
        itemRadioListWithExplainBinding.d(Boolean.valueOf(mapException));
        if (!mapException) {
            itemRadioListWithExplainBinding.f36495d.setText((CharSequence) null);
            itemRadioListWithExplainBinding.f36495d.setVisibility(8);
            itemRadioListWithExplainBinding.f36493b.setVisibility(8);
        } else {
            itemRadioListWithExplainBinding.f36495d.setText(getContext().getString(R.string.robot_feature_unavailable));
            itemRadioListWithExplainBinding.f36495d.setVisibility(0);
            itemRadioListWithExplainBinding.f36493b.setVisibility(0);
            if (this.currentModePosition == 1) {
                itemRadioListWithExplainBinding.f36492a.setVisibility(4);
            }
        }
    }

    public final void setOffline(boolean z11) {
        this.offline = z11;
        ItemRadioListWithExplainBinding itemRadioListWithExplainBinding = this.binding.f37957g;
        itemRadioListWithExplainBinding.d(Boolean.TRUE);
        if (z11) {
            itemRadioListWithExplainBinding.f36495d.setText(getContext().getString(R.string.robot_sa_device_offline));
            itemRadioListWithExplainBinding.f36495d.setVisibility(0);
            itemRadioListWithExplainBinding.f36493b.setVisibility(8);
            if (this.currentModePosition == 1) {
                itemRadioListWithExplainBinding.f36492a.setVisibility(4);
            }
            itemRadioListWithExplainBinding.getRoot().setEnabled(false);
        }
    }

    public final void setOnMapSelected(yf0.l<? super Integer, pf0.j> lVar) {
        this.onMapSelectedListener = lVar;
    }

    public final void setRightSave(boolean z11) {
        yf0.l<? super Boolean, pf0.j> lVar = this.saveListener;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z11));
        }
    }

    public final void setRobotMapShortCuts(List<cu.e> list) {
        boolean z11;
        if (list == null || list.size() == 0) {
            this.binding.e(0);
            return;
        }
        getMapShortcutList().clear();
        getMapShortcutList().addAll(list);
        Iterator<cu.e> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            }
            cu.e next = it.next();
            String mapId = next.getMapId();
            Integer num = this.mapId;
            if (kotlin.jvm.internal.j.c(mapId, num != null ? num.toString() : null)) {
                this.binding.f37965v.setText(next.getMapName());
                q(next.getMapId());
                this.mapId = kotlin.text.s.k(next.getMapId());
                z11 = true;
                break;
            }
        }
        if (z11) {
            return;
        }
        String strA = ra0.b.A(this.deviceIdMD5);
        if (strA == null) {
            strA = list.get(0).getMapId();
        }
        kotlin.jvm.internal.j.g(strA, "TPRobotMapAPI.getUsingMa… mapShortcutList[0].mapId");
        this.mapId = kotlin.text.s.k(strA);
        q(strA);
    }

    public final void setRobotMopEquipped(boolean z11) {
        this.binding.f37967x.setRobotMopEquipped(z11);
    }

    public final void setRobotSupportMop(boolean z11) {
        this.binding.f37967x.setRobotSupportMop(z11);
    }

    public final void setSaveListener(yf0.l<? super Boolean, pf0.j> lVar) {
        this.saveListener = lVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotScheduleCleanSettingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotScheduleCleanSettingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.Q = new LinkedHashMap();
        this.binding = (LayoutRobotScheduleCleanSettingsBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_robot_schedule_clean_settings, this, true);
        this.deviceIdMD5 = "";
        this.suction = 2;
        this.cistern = 2;
        this.cleanNumber = 1;
        this.roomList = new ArrayList();
        this.roomMap = new LinkedHashMap();
        this.mapShortcutList = kotlin.b.b(new yf0.a<List<cu.e>>() { // from class: com.tplink.iot.robot.widget.RobotScheduleCleanSettingView$mapShortcutList$2
            @Override // yf0.a
            public final List<cu.e> invoke() {
                return new ArrayList();
            }
        });
        this.customList = kotlin.b.b(new yf0.a<List<RobotSingleChoiceWithExplainAdapter.Item>>() { // from class: com.tplink.iot.robot.widget.RobotScheduleCleanSettingView$customList$2
            @Override // yf0.a
            public final List<RobotSingleChoiceWithExplainAdapter.Item> invoke() {
                return new ArrayList();
            }
        });
        this.customCleanRuleInfoList = kotlin.b.b(new yf0.a<List<CustomCleanRuleInfo>>() { // from class: com.tplink.iot.robot.widget.RobotScheduleCleanSettingView$customCleanRuleInfoList$2
            @Override // yf0.a
            public final List<CustomCleanRuleInfo> invoke() {
                return new ArrayList();
            }
        });
        this.customCleanRuleInfoMap = kotlin.b.b(new yf0.a<Map<Integer, List<CustomCleanRuleInfo>>>() { // from class: com.tplink.iot.robot.widget.RobotScheduleCleanSettingView$customCleanRuleInfoMap$2
            @Override // yf0.a
            public final Map<Integer, List<CustomCleanRuleInfo>> invoke() {
                return new LinkedHashMap();
            }
        });
        this.mapException = true;
        this.viewItemList = kotlin.b.b(new yf0.a<List<? extends RobotMapViewItem>>() { // from class: com.tplink.iot.robot.widget.RobotScheduleCleanSettingView$viewItemList$2
            @Override // yf0.a
            public final List<? extends RobotMapViewItem> invoke() {
                return kotlin.collections.r.l(RobotMapViewItem.VIRTUAL_WALL, RobotMapViewItem.EXCLUSION_AREA, RobotMapViewItem.ROOM, RobotMapViewItem.ROOM_DIVIDER, RobotMapViewItem.ROOM_CLEAN_ORDER);
            }
        });
        w();
    }

    public /* synthetic */ RobotScheduleCleanSettingView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
