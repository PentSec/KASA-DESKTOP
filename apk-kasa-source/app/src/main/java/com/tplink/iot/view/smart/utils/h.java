package com.tplink.iot.view.smart.utils;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartGroupAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartLog;
import com.tplink.iot.cloud.bean.smart.common.SmartLogAction;
import com.tplink.iot.cloud.bean.smart.common.SmartReferAction;
import com.tplink.iot.cloud.bean.smart.common.SmartScheduleSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplate;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import com.tplink.iot.view.smart.model.EnumDeviceSmartClassifyType;
import com.tplink.iot.widget.ListContentDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.RunShortCutResultBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartAutomationAvatarNames;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartShortcutAvatarNames;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import com.tplinkra.db.android.model.Device;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.m;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bH\u0010IJ\f\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u0002J\f\u0010\u0005\u001a\u00020\u0003*\u0004\u0018\u00010\u0002J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\t\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0007J0\u0010\u0016\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0007J\u0012\u0010\u0018\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0019\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u001a\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u001b\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u001d\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u001e\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u001f\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0007J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0007J\u0012\u0010$\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007J\u0012\u0010%\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007J\u001e\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010&\u001a\u0004\u0018\u00010\"H\u0007J\u001c\u0010+\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0002H\u0007J\u0014\u0010.\u001a\u0004\u0018\u00010-2\b\u0010,\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u00101\u001a\u00020\u00032\b\u00100\u001a\u0004\u0018\u00010/H\u0007J\u0012\u00104\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u000102H\u0007J\u0012\u00105\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u000102H\u0007J\u0012\u00106\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u000102H\u0007J\u0012\u00108\u001a\u00020\u00172\b\u00107\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u00109\u001a\u00020\u00172\b\u00107\u001a\u0004\u0018\u00010\u0007H\u0007J \u0010<\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\u0017H\u0007J#\u0010?\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010\u00172\b\u0010>\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b?\u0010@J\u001a\u0010E\u001a\u00020D2\u0006\u0010B\u001a\u00020A2\b\u0010C\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010F\u001a\u00020A2\u0006\u0010B\u001a\u00020AH\u0007J\u0012\u0010G\u001a\u00020\u00072\b\u0010B\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006J"}, d2 = {"Lcom/tplink/iot/view/smart/utils/h;", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "", "z", "q", "smartInfo", "", "i", "j", "Lcom/tplink/iot/cloud/bean/common/AsyncResult;", "asyncResult", "smartId", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/RunShortCutResultBean;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/content/Context;", "context", "", "failedDeviceNames", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, FirebaseAnalytics.Param.CONTENT, "Lpf0/j;", "C", "", "f", "c", "g", "b", "d", "e", "a", "x", "w", "v", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "s", "y", "device", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "h", SummaryConfig.STRATEGE_SMART, "other", "t", "dataType", "Lcom/tplink/iot/cloud/enumerate/StateValueDataType;", "F", "Lcom/tplink/iot/cloud/bean/smart/common/SmartTemplate;", "template", "r", "Landroid/app/Activity;", "activity", "D", ExifInterface.LONGITUDE_EAST, "B", "avatar", "p", "k", "type", "timeOffset", "o", "longitude", "latitude", "u", "(Ljava/lang/Integer;Ljava/lang/Integer;)Z", "Lcom/tplink/libtpnetwork/enumerate/EnumIoTCategory;", "category", Device.DEVICE_MODEL, "Lcom/tplink/iot/view/smart/model/EnumDeviceSmartClassifyType;", "n", "l", "m", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f57770a = new h();

    /* JADX INFO: compiled from: SmartUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57771a;

        static {
            int[] iArr = new int[EnumIoTCategory.values().length];
            try {
                iArr[EnumIoTCategory.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP_SUB_BULB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumIoTCategory.LIGHT_STRIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumIoTCategory.PLUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP_SUB_PLUG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_PLUGSWITCH_PLUG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumIoTCategory.SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumIoTCategory.KASA_SWITCH_STRIP_SUB_DIMMER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumIoTCategory.KASA_SWITCH_STRIP_SUB_FAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_PLUGSWITCH_SWITCH.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumIoTCategory.HUB.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumIoTCategory.HUB_PLUG.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumIoTCategory.CAMERA.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumIoTCategory.TAPODOORBELL.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_BUTTON.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_MOTION_SENSOR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_CONTACT_SENSOR.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_WATER_LEAK_SENSOR.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_TEMP_HMDT_SENSOR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRV.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumIoTCategory.ROBOT_VAC.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            f57771a = iArr;
        }
    }

    /* JADX INFO: compiled from: SmartUtils.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/tplink/iot/view/smart/utils/h$b", "Lcom/google/gson/reflect/a;", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartLog;", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.google.gson.reflect.a<List<? extends SmartLog>> {
        b() {
        }
    }

    private h() {
    }

    public static final RunShortCutResultBean A(AsyncResult asyncResult, String smartId) {
        List<SmartLog> listI;
        String nickname;
        j.h(asyncResult, "asyncResult");
        if (asyncResult.getCode() != 0) {
            return new RunShortCutResultBean(smartId, asyncResult.getCode());
        }
        com.google.gson.h data = asyncResult.getData();
        if (data == null) {
            return new RunShortCutResultBean(smartId, 0);
        }
        try {
            com.google.gson.e eVarE = data.f().s("logs").e();
            j.g(eVarE, "data.asJsonObject.get(\"logs\").asJsonArray");
            listI = (List) xc0.b.c(eVarE, new b().getType());
            if (listI == null) {
                listI = r.i();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            listI = r.i();
        }
        List<BaseALIoTDevice> value = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).Q0().getValue();
        if (value == null) {
            value = r.i();
        }
        ArrayList arrayList = new ArrayList();
        boolean z11 = true;
        for (SmartLog smartLog : listI) {
            if (smartLog.getCode() != 0) {
                SmartLogAction actionSetting = smartLog.getActionSetting();
                Object obj = null;
                SmartThingAction thing = actionSetting != null ? actionSetting.getThing() : null;
                if (thing != null) {
                    Iterator<T> it = value.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (j.c(((BaseALIoTDevice) next).getDeviceId(), thing.getThingName())) {
                            obj = next;
                            break;
                        }
                    }
                    BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) obj;
                    if (baseALIoTDevice != null) {
                        nickname = q.f(AppContext.f64084c, baseALIoTDevice);
                    } else {
                        nickname = thing.getNickname();
                        if (nickname == null) {
                            nickname = "";
                        }
                    }
                    j.g(nickname, "if (device != null) {\n  …                        }");
                    arrayList.add(nickname);
                }
                z11 = false;
            }
        }
        return z11 ? new RunShortCutResultBean(smartId, 0) : new RunShortCutResultBean(smartId, 0, arrayList);
    }

    public static final void B(Activity activity) {
        if (activity != null) {
            l.F(activity, null, 1, null);
        }
    }

    public static final void C(Context context, List<String> failedDeviceNames, String title, String content) {
        j.h(failedDeviceNames, "failedDeviceNames");
        j.h(title, "title");
        j.h(content, "content");
        if (context == null) {
            return;
        }
        ListContentDialog listContentDialogCreate = new ListContentDialog.Builder(context).setTitle(title).b(content).h(context.getString(R.string.common_ok)).d(failedDeviceNames).create();
        j.g(listContentDialogCreate, "Builder(context)\n       …es)\n            .create()");
        listContentDialogCreate.setCancelable(false);
        listContentDialogCreate.show();
    }

    public static final void D(Activity activity) {
        if (activity != null) {
            String string = activity.getString(R.string.smart_action_add_limit_tip, 128);
            j.g(string, "getString(R.string.smart….MAX_SMART_ACTIONS_COUNT)");
            l.t(activity, string, null, 2, null);
        }
    }

    public static final void E(Activity activity) {
        if (activity != null) {
            String string = activity.getString(R.string.smart_action_add_condition_limit_tip, 10);
            j.g(string, "getString(R.string.smart…X_TRIGGER_SETTINGS_COUNT)");
            l.t(activity, string, null, 2, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
    
        if (r1.equals("enum") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return com.tplink.iot.cloud.enumerate.StateValueDataType.STRING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r1.equals("text") == false) goto L29;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tplink.iot.cloud.enumerate.StateValueDataType F(java.lang.String r1) {
        /*
            if (r1 == 0) goto L4f
            int r0 = r1.hashCode()
            switch(r0) {
                case -1325958191: goto L43;
                case 104431: goto L37;
                case 3029738: goto L2b;
                case 3118337: goto L1f;
                case 3327612: goto L13;
                case 3556653: goto La;
                default: goto L9;
            }
        L9:
            goto L4f
        La:
            java.lang.String r0 = "text"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L28
            goto L4f
        L13:
            java.lang.String r0 = "long"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L1c
            goto L4f
        L1c:
            com.tplink.iot.cloud.enumerate.StateValueDataType r1 = com.tplink.iot.cloud.enumerate.StateValueDataType.LONG
            goto L50
        L1f:
            java.lang.String r0 = "enum"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L28
            goto L4f
        L28:
            com.tplink.iot.cloud.enumerate.StateValueDataType r1 = com.tplink.iot.cloud.enumerate.StateValueDataType.STRING
            goto L50
        L2b:
            java.lang.String r0 = "bool"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L34
            goto L4f
        L34:
            com.tplink.iot.cloud.enumerate.StateValueDataType r1 = com.tplink.iot.cloud.enumerate.StateValueDataType.BOOL
            goto L50
        L37:
            java.lang.String r0 = "int"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L40
            goto L4f
        L40:
            com.tplink.iot.cloud.enumerate.StateValueDataType r1 = com.tplink.iot.cloud.enumerate.StateValueDataType.INT
            goto L50
        L43:
            java.lang.String r0 = "double"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4c
            goto L4f
        L4c:
            com.tplink.iot.cloud.enumerate.StateValueDataType r1 = com.tplink.iot.cloud.enumerate.StateValueDataType.DOUBLE
            goto L50
        L4f:
            r1 = 0
        L50:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.utils.h.F(java.lang.String):com.tplink.iot.cloud.enumerate.StateValueDataType");
    }

    public static final int a(SmartInfo smartInfo) {
        return b(smartInfo) + d(smartInfo) + e(smartInfo);
    }

    public static final int b(SmartInfo smartInfo) {
        SmartAction actionSetting;
        List<SmartThingAction> things;
        if (smartInfo == null || (actionSetting = smartInfo.getActionSetting()) == null || (things = actionSetting.getThings()) == null) {
            return 0;
        }
        return things.size();
    }

    public static final int c(SmartInfo smartInfo) {
        SmartTrigger triggerSetting;
        List<SmartThingTrigger> things;
        if (smartInfo == null || (triggerSetting = smartInfo.getTriggerSetting()) == null || (things = triggerSetting.getThings()) == null) {
            return 0;
        }
        return things.size();
    }

    public static final int d(SmartInfo smartInfo) {
        SmartAction actionSetting;
        List<SmartGroupAction> groups;
        if (smartInfo == null || (actionSetting = smartInfo.getActionSetting()) == null || (groups = actionSetting.getGroups()) == null) {
            return 0;
        }
        return groups.size();
    }

    public static final int e(SmartInfo smartInfo) {
        SmartAction actionSetting;
        List<SmartReferAction> smarts;
        if (smartInfo == null || (actionSetting = smartInfo.getActionSetting()) == null || (smarts = actionSetting.getSmarts()) == null) {
            return 0;
        }
        return smarts.size();
    }

    public static final int f(SmartInfo smartInfo) {
        SmartTrigger triggerSetting;
        List<SmartScheduleSetting> schedules;
        if (smartInfo == null || (triggerSetting = smartInfo.getTriggerSetting()) == null || (schedules = triggerSetting.getSchedules()) == null) {
            return 0;
        }
        return schedules.size();
    }

    public static final int g(SmartInfo smartInfo) {
        return f(smartInfo) + c(smartInfo);
    }

    public static final SmartThingTrigger h(SmartInfo smartInfo, BaseALIoTDevice device) {
        SmartTrigger triggerSetting;
        List<SmartThingTrigger> things;
        Object obj = null;
        if (device == null || smartInfo == null || (triggerSetting = smartInfo.getTriggerSetting()) == null || (things = triggerSetting.getThings()) == null) {
            return null;
        }
        Iterator<T> it = things.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (j.c(((SmartThingTrigger) next).getThingName(), device.getDeviceId())) {
                obj = next;
                break;
            }
        }
        return (SmartThingTrigger) obj;
    }

    public static final String i(SmartInfo smartInfo) {
        SmartTrigger triggerSetting = smartInfo != null ? smartInfo.getTriggerSetting() : null;
        if (triggerSetting == null || triggerSetting.isManual()) {
            return "";
        }
        List<SmartScheduleSetting> schedules = triggerSetting.getSchedules();
        int size = schedules != null ? schedules.size() : 0;
        List<SmartThingTrigger> things = triggerSetting.getThings();
        int size2 = things != null ? things.size() : 0;
        List<SmartTerminalTrigger> terminals = triggerSetting.getTerminals();
        int size3 = terminals != null ? terminals.size() : 0;
        if (size + size2 + size3 >= 2) {
            String str = SmartRepository.F[2];
            j.g(str, "{\n                SmartR…_AVATARS[2]\n            }");
            return str;
        }
        if (size == 1) {
            String str2 = SmartRepository.F[0];
            j.g(str2, "{\n                SmartR…_AVATARS[0]\n            }");
            return str2;
        }
        if (size2 == 1) {
            String str3 = SmartRepository.F[1];
            j.g(str3, "{\n                SmartR…_AVATARS[1]\n            }");
            return str3;
        }
        if (size3 != 1) {
            return "";
        }
        String str4 = SmartRepository.F[3];
        j.g(str4, "{\n                SmartR…_AVATARS[3]\n            }");
        return str4;
    }

    public static final String j(SmartInfo smartInfo) {
        String strI = i(smartInfo);
        if (strI.length() > 0) {
            return strI;
        }
        String str = SmartRepository.F[0];
        j.g(str, "SmartRepository.AUTOMATION_AVATARS[0]");
        return str;
    }

    @DrawableRes
    public static final int k(String avatar) {
        String[] AUTOMATION_AVATARS = SmartRepository.F;
        j.g(AUTOMATION_AVATARS, "AUTOMATION_AVATARS");
        if (avatar == null || !m.o(AUTOMATION_AVATARS, avatar)) {
            avatar = AUTOMATION_AVATARS[0];
        }
        int iHashCode = avatar.hashCode();
        if (iHashCode == -1780422823) {
            return !avatar.equals(SmartAutomationAvatarNames.SMART_DEVICE_TRIGGER) ? R.mipmap.icon_smart_time_trigger : R.mipmap.icon_smart_device_trigger;
        }
        if (iHashCode != -87533374) {
            return (iHashCode == 1087257224 && avatar.equals(SmartAutomationAvatarNames.SMART_MULTI_TRIGGER)) ? R.mipmap.icon_smart_multi_trigger : R.mipmap.icon_smart_time_trigger;
        }
        avatar.equals(SmartAutomationAvatarNames.SMART_TIME_TRIGGER);
        return R.mipmap.icon_smart_time_trigger;
    }

    public static final EnumIoTCategory l(EnumIoTCategory category) {
        j.h(category, "category");
        switch (a.f57771a[category.ordinal()]) {
            case 2:
                return EnumIoTCategory.LIGHT;
            case 3:
            case 7:
            default:
                return category;
            case 4:
            case 5:
            case 6:
                return EnumIoTCategory.PLUG;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumIoTCategory.SWITCH;
        }
    }

    public static final String m(String category) {
        EnumIoTCategory enumIoTCategoryFromString = EnumIoTCategory.fromString(category);
        if (enumIoTCategoryFromString == null) {
            return "";
        }
        String strValue = l(enumIoTCategoryFromString).value();
        j.g(strValue, "getClassifyCategory(enumIoTCategory).value()");
        return strValue;
    }

    public static final EnumDeviceSmartClassifyType n(EnumIoTCategory category, String deviceModel) {
        j.h(category, "category");
        switch (a.f57771a[category.ordinal()]) {
            case 1:
            case 2:
                return EnumDeviceSmartClassifyType.LIGHT;
            case 3:
                return EnumDeviceSmartClassifyType.LIGHT_STRIP;
            case 4:
            case 5:
            case 6:
            case 7:
                return EnumDeviceSmartClassifyType.PLUG;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumDeviceSmartClassifyType.SWITCH;
            case 12:
            case 13:
                return EnumDeviceSmartClassifyType.HUB;
            case 14:
                return yc0.c.l(deviceModel) ? EnumDeviceSmartClassifyType.DOORBELL : EnumDeviceSmartClassifyType.CAMERA;
            case 15:
                return EnumDeviceSmartClassifyType.DOORBELL;
            case 16:
                return EnumDeviceSmartClassifyType.BUTTON;
            case 17:
                return EnumDeviceSmartClassifyType.MOTION_SENSOR;
            case 18:
                return EnumDeviceSmartClassifyType.CONTACT_SENSOR;
            case 19:
                return EnumDeviceSmartClassifyType.WATER_LEAK_SENSOR;
            case 20:
                return EnumDeviceSmartClassifyType.TEMP_HMDT_SENSOR;
            case 21:
                return EnumDeviceSmartClassifyType.TRV;
            case 22:
                return EnumDeviceSmartClassifyType.ROBOT_VAC;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final String o(Context context, int type, int timeOffset) {
        j.h(context, "context");
        if (type == 0) {
            String strA = y.a(context, timeOffset);
            j.g(strA, "{\n                TimeTr…timeOffset)\n            }");
            return strA;
        }
        if (type == 1) {
            return context.getString(R.string.sunrise) + ' ' + y.s(context, timeOffset);
        }
        if (type != 2) {
            return "";
        }
        return context.getString(R.string.sunset) + ' ' + y.s(context, timeOffset);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @DrawableRes
    public static final int p(String avatar) {
        String[] SHORTCUT_AVATARS = SmartRepository.G;
        j.g(SHORTCUT_AVATARS, "SHORTCUT_AVATARS");
        if (avatar == null || !m.o(SHORTCUT_AVATARS, avatar)) {
            avatar = SHORTCUT_AVATARS[0];
        }
        switch (avatar.hashCode()) {
            case -1936569203:
                if (!avatar.equals(SmartShortcutAvatarNames.SMART_LEAVE_HOME)) {
                }
                break;
            case -1732875190:
                if (!avatar.equals(SmartShortcutAvatarNames.SMART_BACK_TO_HOME)) {
                }
                break;
            case -867227270:
                if (!avatar.equals(SmartShortcutAvatarNames.SMART_SCANNING)) {
                }
                break;
            case 171014652:
                if (!avatar.equals(SmartShortcutAvatarNames.SMART_MUSIC)) {
                }
                break;
            case 178835282:
                if (!avatar.equals(SmartShortcutAvatarNames.SMART_VIDEO)) {
                }
                break;
            case 559348472:
                if (!avatar.equals(SmartShortcutAvatarNames.SMART_AUTO)) {
                }
                break;
            case 559507771:
                if (!avatar.equals(SmartShortcutAvatarNames.SMART_GAME)) {
                }
                break;
            case 559838943:
                if (!avatar.equals(SmartShortcutAvatarNames.SMART_READ)) {
                }
                break;
            case 559984365:
                if (!avatar.equals(SmartShortcutAvatarNames.SMART_WAKE)) {
                }
                break;
            case 684548465:
                if (!avatar.equals(SmartShortcutAvatarNames.SMART_SLEEP_MODE)) {
                }
                break;
            case 793080739:
                if (!avatar.equals(SmartShortcutAvatarNames.SMART_MISSION)) {
                }
                break;
            case 1998817163:
                avatar.equals(SmartShortcutAvatarNames.SMART_ONE_CLICK);
                break;
        }
        return R.mipmap.icon_smart_one_click;
    }

    public static final boolean r(SmartTemplate template) {
        SmartTrigger triggerSetting;
        return (template == null || (triggerSetting = template.getTriggerSetting()) == null || triggerSetting.isManual()) ? false : true;
    }

    public static final boolean s(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        return qz.a.d(baseALIoTDevice) || baseALIoTDevice.isKasaBulb() || baseALIoTDevice.isTapoRemodelKasaPlug() || baseALIoTDevice.isTapoRemodelKasaSwitch();
    }

    public static final boolean t(SmartInfo smart, SmartInfo other) {
        return j.c(smart, other);
    }

    public static final boolean u(Integer longitude, Integer latitude) {
        return longitude != null && latitude != null && -1800000 <= longitude.intValue() && longitude.intValue() <= 1800000 && -900000 <= latitude.intValue() && latitude.intValue() <= 900000;
    }

    public static final boolean v(SmartInfo smartInfo) {
        j.h(smartInfo, "smartInfo");
        SmartAction actionSetting = smartInfo.getActionSetting();
        if (actionSetting == null) {
            return true;
        }
        List<SmartReferAction> smarts = actionSetting.getSmarts();
        if (smarts == null || smarts.isEmpty()) {
            List<SmartThingAction> things = actionSetting.getThings();
            if (things == null || things.isEmpty()) {
                List<SmartGroupAction> groups = actionSetting.getGroups();
                if (groups == null || groups.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean w(SmartInfo smartInfo) {
        j.h(smartInfo, "smartInfo");
        SmartTrigger triggerSetting = smartInfo.getTriggerSetting();
        if (triggerSetting == null) {
            return true;
        }
        if (!triggerSetting.isManual()) {
            List<SmartScheduleSetting> schedules = triggerSetting.getSchedules();
            if (schedules == null || schedules.isEmpty()) {
                List<SmartThingTrigger> things = triggerSetting.getThings();
                if (things == null || things.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean x(SmartInfo smartInfo) {
        if (smartInfo == null) {
            return true;
        }
        return w(smartInfo) && v(smartInfo);
    }

    public static final boolean y(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        return qz.a.c(baseALIoTDevice) || baseALIoTDevice.isKasaBulb() || baseALIoTDevice.isTapoRemodelKasaPlug();
    }

    public final boolean q(SmartInfo smartInfo) {
        SmartTrigger triggerSetting;
        return (smartInfo == null || (triggerSetting = smartInfo.getTriggerSetting()) == null || triggerSetting.isManual()) ? false : true;
    }

    public final boolean z(SmartInfo smartInfo) {
        SmartTrigger triggerSetting;
        if (smartInfo == null || (triggerSetting = smartInfo.getTriggerSetting()) == null) {
            return false;
        }
        return triggerSetting.isManual();
    }
}
