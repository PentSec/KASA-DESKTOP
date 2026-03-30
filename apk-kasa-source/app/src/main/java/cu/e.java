package cu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotMapShortcutBean.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0006B;\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010!\u001a\u00020\u001c\u0012\u0006\u0010\"\u001a\u00020\u001c¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0007\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010\"\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u000f\u0010\u001e¨\u0006%"}, d2 = {"Lcu/e;", "", "Landroid/content/Context;", "context", "", "f", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "mapId", "b", "g", "(Ljava/lang/String;)V", "mapName", "Landroid/graphics/drawable/Drawable;", "c", "Landroid/graphics/drawable/Drawable;", "e", "()Landroid/graphics/drawable/Drawable;", "i", "(Landroid/graphics/drawable/Drawable;)V", "mapThumbnail", "", "d", "Ljava/lang/Long;", "getMapTimestamp", "()Ljava/lang/Long;", "mapTimestamp", "", "Z", "()Z", "h", "(Z)V", "mapSelected", "mapSaved", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/Long;ZZ)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mapId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mapName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Drawable mapThumbnail;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Long mapTimestamp;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mapSelected;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean mapSaved;

    /* JADX INFO: renamed from: cu.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotMapShortcutBean.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcu/e$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapInfo;", "mapInfo", "", "mapSelected", "Lcu/e;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final cu.e a(android.content.Context r9, com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapInfo r10, boolean r11) {
            /*
                r8 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.j.h(r9, r0)
                java.lang.String r0 = "mapInfo"
                kotlin.jvm.internal.j.h(r10, r0)
                java.lang.String r0 = r10.getMapName()
                if (r0 == 0) goto L1f
                int r1 = r0.length()
                if (r1 <= 0) goto L18
                r1 = 1
                goto L19
            L18:
                r1 = 0
            L19:
                if (r1 == 0) goto L1c
                goto L1d
            L1c:
                r0 = 0
            L1d:
                if (r0 != 0) goto L3a
            L1f:
                boolean r0 = r10.getSaved()
                if (r0 == 0) goto L2d
                r0 = 2131960038(0x7f1320e6, float:1.9556733E38)
                java.lang.String r9 = r9.getString(r0)
                goto L34
            L2d:
                r0 = 2131960039(0x7f1320e7, float:1.9556735E38)
                java.lang.String r9 = r9.getString(r0)
            L34:
                r0 = r9
                java.lang.String r9 = "if (mapInfo.saved) {\n   …nsaved_map)\n            }"
                kotlin.jvm.internal.j.g(r0, r9)
            L3a:
                r3 = r0
                cu.e r9 = new cu.e
                int r0 = r10.getMapId()
                java.lang.String r2 = java.lang.String.valueOf(r0)
                r4 = 0
                java.lang.Long r5 = r10.getMapTimestamp()
                boolean r7 = r10.getSaved()
                r1 = r9
                r6 = r11
                r1.<init>(r2, r3, r4, r5, r6, r7)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: cu.e.Companion.a(android.content.Context, com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapInfo, boolean):cu.e");
        }

        private Companion() {
        }
    }

    public e(String mapId, String mapName, Drawable drawable, Long l11, boolean z11, boolean z12) {
        j.h(mapId, "mapId");
        j.h(mapName, "mapName");
        this.mapId = mapId;
        this.mapName = mapName;
        this.mapThumbnail = drawable;
        this.mapTimestamp = l11;
        this.mapSelected = z11;
        this.mapSaved = z12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMapName() {
        return this.mapName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getMapSaved() {
        return this.mapSaved;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getMapSelected() {
        return this.mapSelected;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Drawable getMapThumbnail() {
        return this.mapThumbnail;
    }

    public final String f(Context context) {
        String strA;
        j.h(context, "context");
        Long l11 = this.mapTimestamp;
        if (l11 == null || (strA = e00.a.a(context, l11.longValue() * 1000)) == null) {
            return null;
        }
        return context.getString(R.string.robot_map_manage_update_time, strA);
    }

    public final void g(String str) {
        j.h(str, "<set-?>");
        this.mapName = str;
    }

    public final void h(boolean z11) {
        this.mapSelected = z11;
    }

    public final void i(Drawable drawable) {
        this.mapThumbnail = drawable;
    }
}
