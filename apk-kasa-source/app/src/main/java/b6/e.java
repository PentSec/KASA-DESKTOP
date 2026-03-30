package b6;

import i6.g;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.HashMap;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: DefaultC3P0ConfigFinder.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final g f1039b = i6.d.e(e.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f1040a;

    public e(boolean z11) {
        this.f1040a = z11;
    }

    private boolean b() {
        String strN = a.n("com.mchange.v2.c3p0.cfg.xml.expandEntityReferences");
        boolean z11 = strN != null && strN.trim().equalsIgnoreCase("true");
        if (z11) {
            g gVar = f1039b;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar)) {
                gVar.h(cVar, "Configuration property 'com.mchange.v2.c3p0.cfg.xml.expandEntityReferences' is set to 'true'. Entity references will be resolved in XML c3p0 configuration files. This may be a security hazard. Be sure you understand your XML config files, including the full transitive closure of entity references. See CVE-2018-20433, https://nvd.nist.gov/vuln/detail/CVE-2018-20433");
            }
        }
        return z11;
    }

    private void c(HashMap map, a aVar) {
        map.putAll(aVar.f1029a.f1041a);
        aVar.f1029a.f1041a = map;
    }

    private void d(String str, String str2) {
        if (this.f1040a) {
            g gVar = f1039b;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar)) {
                gVar.h(cVar, "Configuation defined in " + str + "'" + str2 + "' overrides all other c3p0 config.");
            }
        }
    }

    @Override // b6.b
    public a a() throws Exception {
        InputStream resourceAsStream;
        a aVarF;
        HashMap mapD = c.d();
        mapD.putAll(c.c());
        String strN = a.n("com.mchange.v2.c3p0.cfg.xml");
        boolean zB = b();
        if (strN == null) {
            aVarF = d.e(zB);
            if (aVarF != null) {
                c(mapD, aVarF);
                d("resource", "/c3p0-config.xml");
            } else {
                aVarF = c.a(mapD);
            }
        } else {
            String strTrim = strN.trim();
            BufferedInputStream bufferedInputStream = null;
            try {
                if (strTrim.startsWith("classloader:")) {
                    ClassLoader classLoader = getClass().getClassLoader();
                    String strSubstring = strTrim.substring(12);
                    if (strSubstring.startsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
                        strSubstring = strSubstring.substring(1);
                    }
                    resourceAsStream = classLoader.getResourceAsStream(strSubstring);
                    if (resourceAsStream == null) {
                        throw new FileNotFoundException("Specified ClassLoader resource '" + strSubstring + "' could not be found. [ Found in configuration: com.mchange.v2.c3p0.cfg.xml=" + strTrim + " ]");
                    }
                    d("resource", strSubstring);
                } else {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(strTrim));
                    try {
                        d("file", strTrim);
                        resourceAsStream = bufferedInputStream2;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                aVarF = d.f(resourceAsStream, zB);
                c(mapD, aVarF);
                try {
                    resourceAsStream.close();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        aVarF.f1029a.f1041a.putAll(c.g());
        return aVarF;
    }

    public e() {
        this(false);
    }
}
