package zu;

import android.text.TextUtils;
import com.tplink.libiotcloud.bean.cloudvideo.EnumVideoEventType;
import io.netty.util.internal.StringUtil;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: FilterUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ \u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0007¨\u0006\n"}, d2 = {"Lzu/d;", "", "Ljava/util/HashSet;", "Lcom/tplink/libiotcloud/bean/cloudvideo/EnumVideoEventType;", "Lkotlin/collections/HashSet;", "mCurrentFilter", "", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f94007a = new d();

    private d() {
    }

    public static final String a(HashSet<EnumVideoEventType> mCurrentFilter) {
        j.h(mCurrentFilter, "mCurrentFilter");
        String str = "";
        for (EnumVideoEventType enumVideoEventType : mCurrentFilter) {
            EnumVideoEventType enumVideoEventType2 = EnumVideoEventType.PERSON;
            str = enumVideoEventType == enumVideoEventType2 ? str + StringUtil.COMMA + enumVideoEventType2.getEventType() + StringUtil.COMMA + EnumVideoEventType.PERSON_ENHANCED.getEventType() : str + StringUtil.COMMA + enumVideoEventType.getEventType();
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strSubstring = str.substring(1);
        j.g(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }
}
