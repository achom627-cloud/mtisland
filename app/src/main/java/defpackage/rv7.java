package defpackage;

import android.icu.util.ULocale;
import android.os.LocaleList;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rv7 {
    public static volatile String c;
    public static final rv7 a = new rv7();
    public static final ez4 b = new ez4();
    public static final HashMap d = new HashMap();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(nv7 nv7Var, sp1 sp1Var) {
        pv7 pv7Var;
        ez4 ez4Var;
        if (sp1Var instanceof pv7) {
            pv7Var = (pv7) sp1Var;
            int i = pv7Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                pv7Var.a0 = i - Integer.MIN_VALUE;
            } else {
                pv7Var = new pv7(sp1Var);
            }
        } else {
            pv7Var = new pv7(sp1Var);
        }
        Object obj = pv7Var.Z;
        int i2 = pv7Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            pv7Var.X = nv7Var;
            ez4Var = b;
            pv7Var.Y = ez4Var;
            pv7Var.a0 = 1;
            Object objH = ez4Var.h(pv7Var);
            hr1 hr1Var = hr1.U;
            if (objH == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ez4 ez4Var2 = pv7Var.Y;
            nv7 nv7Var2 = pv7Var.X;
            fy9.e(obj);
            ez4Var = ez4Var2;
            nv7Var = nv7Var2;
        }
        try {
            Set setEntrySet = d.entrySet();
            setEntrySet.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : setEntrySet) {
                if (oz3.d(((Map.Entry) obj2).getValue(), nv7Var)) {
                    arrayList.add(obj2);
                }
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList.get(i3);
                i3++;
                int i4 = nv7Var.a;
                Locale locale = nv7Var.b;
                locale.getClass();
                ((Map.Entry) obj3).setValue(new nv7(i4, locale, true));
            }
            return mm7.a;
        } finally {
            ez4Var.g(null);
        }
    }

    public static List b(Locale locale) {
        Object g66Var;
        Locale localeStripExtensions = locale.stripExtensions();
        try {
            ULocale uLocaleAddLikelySubtags = ULocale.addLikelySubtags(ULocale.forLanguageTag(localeStripExtensions.getLanguage()));
            g66Var = new Locale.Builder().setLanguage(uLocaleAddLikelySubtags.getLanguage()).setRegion(uLocaleAddLikelySubtags.getCountry()).build();
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (g66Var instanceof g66) {
            g66Var = null;
        }
        Locale locale2 = (Locale) g66Var;
        String country = localeStripExtensions.getCountry();
        country.getClass();
        if (country.length() <= 0) {
            localeStripExtensions = null;
        }
        return df1.m0(df1.q0(bt.w(new Locale[]{localeStripExtensions, locale2})));
    }

    public static File d(String str) {
        return new File(uq1.k(str, ".transcribed"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(sp1 sp1Var) {
        ov7 ov7Var;
        if (sp1Var instanceof ov7) {
            ov7Var = (ov7) sp1Var;
            int i = ov7Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ov7Var.Z = i - Integer.MIN_VALUE;
            } else {
                ov7Var = new ov7(this, sp1Var);
            }
        } else {
            ov7Var = new ov7(this, sp1Var);
        }
        Object objF = ov7Var.X;
        int i2 = ov7Var.Z;
        if (i2 == 0) {
            fy9.e(objF);
            ov7Var.Z = 1;
            objF = f(ov7Var);
            Object obj = hr1.U;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objF);
        }
        nv7 nv7Var = (nv7) objF;
        if (nv7Var != null) {
            return new mv7(nv7Var.b, nv7Var.c);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b8 A[Catch: all -> 0x015f, TRY_LEAVE, TryCatch #6 {all -> 0x015f, blocks: (B:54:0x0142, B:57:0x014c, B:59:0x0154, B:62:0x015a, B:72:0x0175, B:74:0x0195, B:32:0x00b2, B:34:0x00b8), top: B:91:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0154 A[Catch: all -> 0x015f, TryCatch #6 {all -> 0x015f, blocks: (B:54:0x0142, B:57:0x014c, B:59:0x0154, B:62:0x015a, B:72:0x0175, B:74:0x0195, B:32:0x00b2, B:34:0x00b8), top: B:91:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0159  */
    /* JADX WARN: Code duplicated, block: B:65:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ac -> B:32:0x00b2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00fa -> B:40:0x0104). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0129 -> B:48:0x0133). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0138 -> B:83:0x0139). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(java.util.Locale r18, defpackage.sp1 r19) {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv7.e(java.util.Locale, sp1):java.lang.Object");
    }

    public final Object f(sp1 sp1Var) {
        Object obj;
        Locale localeBuild;
        String str = c;
        if (str == null) {
            localeBuild = Locale.getDefault();
            localeBuild.getClass();
        } else {
            LocaleList localeList = LocaleList.getDefault();
            localeList.getClass();
            int i = 0;
            ox3 ox3VarI = xu9.i(0, localeList.size());
            ArrayList arrayList = new ArrayList(ye1.r(ox3VarI, 10));
            Iterator it = ox3VarI.iterator();
            while (((nx3) it).X) {
                arrayList.add(localeList.get(((m91) it).nextInt()));
            }
            int size = arrayList.size();
            do {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i);
                i++;
            } while (!oz3.d(((Locale) obj).getLanguage(), str));
            Locale locale = (Locale) obj;
            if (locale == null) {
                localeBuild = new Locale.Builder().setLanguage(str).build();
                localeBuild.getClass();
            } else {
                localeBuild = locale;
            }
        }
        return e(localeBuild, sp1Var);
    }
}
