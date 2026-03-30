package tm;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtpcommonstream.stream.control.common.ClientType;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: FeedbackUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static <T> String a(List<String> list, List<T> list2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        if (list != null && list.size() > 0 && list2 != null && list2.size() > 0) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                T t11 = list2.get(i11);
                if (i11 < list2.size() && list.get(i11) != null && t11 != null) {
                    sb2.append(SSLClient.DOUBLE_QUOTATION);
                    sb2.append(list.get(i11));
                    sb2.append(SSLClient.DOUBLE_QUOTATION);
                    sb2.append(SSLClient.COLON);
                    if (t11 instanceof List) {
                        sb2.append("[");
                        List list3 = (List) t11;
                        if (list3.size() > 0) {
                            for (int i12 = 0; i12 < list3.size(); i12++) {
                                Object obj = list3.get(i12);
                                if (obj instanceof String) {
                                    sb2.append(SSLClient.DOUBLE_QUOTATION);
                                    sb2.append(obj);
                                    sb2.append(SSLClient.DOUBLE_QUOTATION);
                                } else if (obj instanceof Integer) {
                                    sb2.append(String.valueOf(obj));
                                } else {
                                    sb2.append(obj.toString());
                                }
                                sb2.append(SSLClient.COMMA);
                            }
                            int iLastIndexOf = sb2.lastIndexOf(SSLClient.COMMA);
                            if (iLastIndexOf != -1) {
                                sb2.deleteCharAt(iLastIndexOf);
                            }
                        }
                        sb2.append("]");
                    } else if (t11 instanceof String) {
                        sb2.append(SSLClient.DOUBLE_QUOTATION);
                        sb2.append(t11);
                        sb2.append(SSLClient.DOUBLE_QUOTATION);
                    } else if (t11 instanceof Integer) {
                        sb2.append(String.valueOf(t11));
                    } else {
                        sb2.append(t11.toString());
                    }
                    sb2.append(SSLClient.COMMA);
                }
            }
        }
        int iLastIndexOf2 = sb2.lastIndexOf(SSLClient.COMMA);
        if (iLastIndexOf2 != -1) {
            sb2.deleteCharAt(iLastIndexOf2);
        }
        sb2.append("}");
        return sb2.toString();
    }

    public static String b(Context context, Uri uri, String str, String[] strArr) throws Throwable {
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String c(Context context, Uri uri) {
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if (f(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(SSLClient.COLON);
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    return Environment.getExternalStorageDirectory() + MqttTopic.TOPIC_LEVEL_SEPARATOR + strArrSplit[1];
                }
            } else {
                if (e(uri)) {
                    return b(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
                }
                if (h(uri)) {
                    String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(SSLClient.COLON);
                    String str = strArrSplit2[0];
                    if (ClientType.IMAGE.equals(str)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(str)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return b(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                }
            }
        } else {
            if (FirebaseAnalytics.Param.CONTENT.equalsIgnoreCase(uri.getScheme())) {
                return g(uri) ? uri.getLastPathSegment() : b(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    public static String d() {
        return "https://privacy.tp-link.com/app/Kasa/privacy#ueip";
    }

    public static boolean e(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean f(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean g(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    public static boolean h(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean i(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null || (activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isAvailable();
    }
}
