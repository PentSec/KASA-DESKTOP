package org.xmlpull.v1;

import java.io.InputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.quartz.utils.Key;

/* JADX INFO: loaded from: classes8.dex */
public class XmlPullParserFactory {
    public static final String PROPERTY_NAME = "org.xmlpull.v1.XmlPullParserFactory";
    private static final String RESOURCE_NAME = "/META-INF/services/org.xmlpull.v1.XmlPullParserFactory";
    static final Class referenceContextClass;
    protected String classNamesLocation;
    protected Hashtable features = new Hashtable();
    protected Vector parserClasses;
    protected Vector serializerClasses;

    static {
        new XmlPullParserFactory();
        referenceContextClass = XmlPullParserFactory.class;
    }

    protected XmlPullParserFactory() {
    }

    public static XmlPullParserFactory newInstance() throws XmlPullParserException {
        return newInstance(null, null);
    }

    public boolean getFeature(String str) {
        Boolean bool = (Boolean) this.features.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean isNamespaceAware() {
        return getFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES);
    }

    public boolean isValidating() {
        return getFeature(XmlPullParser.FEATURE_VALIDATION);
    }

    public XmlPullParser newPullParser() throws XmlPullParserException {
        Vector vector = this.parserClasses;
        if (vector == null) {
            throw new XmlPullParserException("Factory initialization was incomplete - has not tried " + this.classNamesLocation);
        }
        if (vector.size() == 0) {
            throw new XmlPullParserException("No valid parser classes found in " + this.classNamesLocation);
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < this.parserClasses.size(); i11++) {
            Class cls = (Class) this.parserClasses.elementAt(i11);
            try {
                XmlPullParser xmlPullParser = (XmlPullParser) cls.newInstance();
                Enumeration enumerationKeys = this.features.keys();
                while (enumerationKeys.hasMoreElements()) {
                    String str = (String) enumerationKeys.nextElement();
                    Boolean bool = (Boolean) this.features.get(str);
                    if (bool != null && bool.booleanValue()) {
                        xmlPullParser.setFeature(str, true);
                    }
                }
                return xmlPullParser;
            } catch (Exception e11) {
                stringBuffer.append(cls.getName() + ": " + e11.toString() + "; ");
            }
        }
        throw new XmlPullParserException("could not create parser: " + ((Object) stringBuffer));
    }

    public XmlSerializer newSerializer() throws XmlPullParserException {
        Vector vector = this.serializerClasses;
        if (vector == null) {
            throw new XmlPullParserException("Factory initialization incomplete - has not tried " + this.classNamesLocation);
        }
        if (vector.size() == 0) {
            throw new XmlPullParserException("No valid serializer classes found in " + this.classNamesLocation);
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < this.serializerClasses.size(); i11++) {
            Class cls = (Class) this.serializerClasses.elementAt(i11);
            try {
                return (XmlSerializer) cls.newInstance();
            } catch (Exception e11) {
                stringBuffer.append(cls.getName() + ": " + e11.toString() + "; ");
            }
        }
        throw new XmlPullParserException("could not create serializer: " + ((Object) stringBuffer));
    }

    public void setFeature(String str, boolean z11) throws XmlPullParserException {
        this.features.put(str, new Boolean(z11));
    }

    public void setNamespaceAware(boolean z11) {
        this.features.put(XmlPullParser.FEATURE_PROCESS_NAMESPACES, new Boolean(z11));
    }

    public void setValidating(boolean z11) {
        this.features.put(XmlPullParser.FEATURE_VALIDATION, new Boolean(z11));
    }

    public static XmlPullParserFactory newInstance(String str, Class cls) throws XmlPullParserException {
        String str2;
        Class<?> cls2;
        Object objNewInstance;
        boolean z11;
        if (cls == null) {
            cls = referenceContextClass;
        }
        if (str == null || str.length() == 0 || Key.DEFAULT_GROUP.equals(str)) {
            try {
                InputStream resourceAsStream = cls.getResourceAsStream(RESOURCE_NAME);
                if (resourceAsStream == null) {
                    throw new XmlPullParserException("resource not found: /META-INF/services/org.xmlpull.v1.XmlPullParserFactory make sure that parser implementing XmlPull API is available");
                }
                StringBuffer stringBuffer = new StringBuffer();
                while (true) {
                    int i11 = resourceAsStream.read();
                    if (i11 < 0) {
                        break;
                    }
                    if (i11 > 32) {
                        stringBuffer.append((char) i11);
                    }
                }
                resourceAsStream.close();
                str = stringBuffer.toString();
                str2 = "resource /META-INF/services/org.xmlpull.v1.XmlPullParserFactory that contained '" + str + "'";
            } catch (Exception e11) {
                throw new XmlPullParserException(null, null, e11);
            }
        } else {
            str2 = "parameter classNames to newInstance() that contained '" + str + "'";
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        XmlPullParserFactory xmlPullParserFactory = null;
        int i12 = 0;
        while (i12 < str.length()) {
            int iIndexOf = str.indexOf(44, i12);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            String strSubstring = str.substring(i12, iIndexOf);
            try {
                cls2 = Class.forName(strSubstring);
            } catch (Exception unused) {
                cls2 = null;
            }
            try {
                objNewInstance = cls2.newInstance();
            } catch (Exception unused2) {
                objNewInstance = null;
            }
            if (cls2 != null) {
                boolean z12 = true;
                if (objNewInstance instanceof XmlPullParser) {
                    vector.addElement(cls2);
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (objNewInstance instanceof XmlSerializer) {
                    vector2.addElement(cls2);
                    z11 = true;
                }
                if (!(objNewInstance instanceof XmlPullParserFactory)) {
                    z12 = z11;
                } else if (xmlPullParserFactory == null) {
                    xmlPullParserFactory = (XmlPullParserFactory) objNewInstance;
                }
                if (!z12) {
                    throw new XmlPullParserException("incompatible class: " + strSubstring);
                }
            }
            i12 = iIndexOf + 1;
        }
        if (xmlPullParserFactory == null) {
            xmlPullParserFactory = new XmlPullParserFactory();
        }
        xmlPullParserFactory.parserClasses = vector;
        xmlPullParserFactory.serializerClasses = vector2;
        xmlPullParserFactory.classNamesLocation = str2;
        return xmlPullParserFactory;
    }
}
