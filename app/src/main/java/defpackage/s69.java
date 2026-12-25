package defpackage;

import com.pryshedko.mtisland.R;
import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s69 {
    public static final v2 a = new v2("UNDEFINED", 2);
    public static final v2 b = new v2("REUSABLE_CLAIMED", 2);

    public static final void a(x83 x83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        ra3Var2.c0(-1297655959);
        int i2 = i | (ra3Var2.h(x83Var) ? 4 : 2);
        if (ra3Var2.R(i2 & 1, (i2 & 3) != 2)) {
            int i3 = st6.a;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = nt6.e(iu4Var, 56.0f);
            a30 a30Var = ro3.f0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarE);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            lu4 lu4VarP = nt6.p(ze9.m(nt6.p(g96.b(iu4Var, 1.0f), 3), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2);
            nc7.b(p6a.c(R.string.dialog_application_intent, ra3Var2), lu4VarP, p58.f(ra3Var2).q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).g, ra3Var, 1572864, 0, 131000);
            lu4 lu4VarD2 = r48.d(ln8.e(ze9.m(nt6.e(iu4Var, st6.h), 0.0f, 0.0f, 24.0f, 0.0f, 11), t86.a(100)), p58.f(ra3Var).h, ej9.a);
            boolean z2 = (i2 & 14) == 4;
            Object objO = ra3Var.O();
            if (z2 || objO == wk1.a) {
                objO = new s1(24, x83Var);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB = u58.b(lu4VarD2, false, null, null, (x83) objO, 15);
            f96 f96VarA2 = e96.a(isVar, ro3.e0, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarB);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            nc7.b(p6a.c(R.string.intent_test_intent, ra3Var), j33.f(nt6.p(ze9.m(nt6.p(iu4Var, 3), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2)), p58.f(ra3Var).i, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).m, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            uq3.a(no8.e(R.drawable.ic_send_rounded, ra3Var2, 6), null, j33.f(ze9.k(iu4Var, 16.0f, 0.0f, 2)), p58.f(ra3Var2).i, ra3Var2, 48, 0);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, 7, x83Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:77:0x0144  */
    /* JADX WARN: Code duplicated, block: B:80:0x014e  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void b(v85 v85Var, lu4 lu4Var, a01 a01Var, ef1 ef1Var, ra3 ra3Var, int i, int i2) {
        ef1 ef1Var2;
        int i3;
        boolean z;
        ef1 ef1Var3;
        m16 m16VarT;
        ef1 ef1Var4;
        boolean zD;
        Object objO;
        pd4 pd4VarG;
        String strValueOf;
        Integer num;
        char cCharAt;
        int iDigit;
        int i4;
        v85Var.getClass();
        int i5 = v85Var.a;
        lu4Var.getClass();
        a01Var.getClass();
        ra3Var.c0(328162884);
        int i6 = (i & 6) == 0 ? (ra3Var.f(v85Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i6 |= (i & 512) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                ef1Var2 = ef1Var;
                i6 |= ra3Var.f(ef1Var2) ? 2048 : 1024;
            }
            if ((i6 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i6 & 1, z)) {
                if (i7 != 0) {
                    ef1Var4 = null;
                } else {
                    ef1Var4 = ef1Var2;
                }
                zD = ra3Var.d(i5);
                objO = ra3Var.O();
                if (zD || objO == wk1.a) {
                    pd4VarG = qz8.g();
                    strValueOf = String.valueOf(i5);
                    for (i3 = 0; i3 < strValueOf.length(); i3++) {
                        cCharAt = strValueOf.charAt(i3);
                        iDigit = Character.digit((int) cCharAt, 10);
                        if (iDigit < 0) {
                            throw new IllegalArgumentException("Char " + cCharAt + " is not a decimal digit");
                        }
                        i07 i07Var = xq7.a;
                        switch (iDigit) {
                            case 1:
                                i4 = R.drawable.ic_num_1_alt;
                                break;
                            case 2:
                                i4 = R.drawable.ic_num_2_alt;
                                break;
                            case 3:
                                i4 = R.drawable.ic_num_3_alt;
                                break;
                            case 4:
                                i4 = R.drawable.ic_num_4_alt;
                                break;
                            case 5:
                                i4 = R.drawable.ic_num_5_alt;
                                break;
                            case 6:
                                i4 = R.drawable.ic_num_6_alt;
                                break;
                            case 7:
                                i4 = R.drawable.ic_num_7_alt;
                                break;
                            case 8:
                                i4 = R.drawable.ic_num_8_alt;
                                break;
                            case 9:
                                i4 = R.drawable.ic_num_9_alt;
                                break;
                            default:
                                i4 = R.drawable.ic_num_0_alt;
                                break;
                        }
                        pd4VarG.add(Integer.valueOf(i4));
                    }
                    num = v85Var.b;
                    if (num != null) {
                        pd4VarG.add(Integer.valueOf(num.intValue()));
                    }
                    objO = qz8.f(pd4VarG);
                    ra3Var.k0(objO);
                }
                b7a.a(rv4.a(c2a.b(lu4Var, a01Var, ef1Var4, ra3Var, (i6 >> 3) & 1022, 0), null, 3), ro3.Z, i29.c(-2094438354, new h75(2, a01Var.c(ef1Var4), v85Var, (List) objO), ra3Var), ra3Var, 3120, 4);
                ef1Var3 = ef1Var4;
            } else {
                ra3Var.U();
                ef1Var3 = ef1Var2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new jg(v85Var, lu4Var, a01Var, ef1Var3, i, i2, 2);
            }
        }
        i6 |= 3072;
        ef1Var2 = ef1Var;
        if ((i6 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var.R(i6 & 1, z)) {
            if (i7 != 0) {
                ef1Var4 = null;
            } else {
                ef1Var4 = ef1Var2;
            }
            zD = ra3Var.d(i5);
            objO = ra3Var.O();
            if (zD) {
                pd4VarG = qz8.g();
                strValueOf = String.valueOf(i5);
                while (i3 < strValueOf.length()) {
                    cCharAt = strValueOf.charAt(i3);
                    iDigit = Character.digit((int) cCharAt, 10);
                    if (iDigit < 0) {
                        throw new IllegalArgumentException("Char " + cCharAt + " is not a decimal digit");
                    }
                    i07 i07Var2 = xq7.a;
                    switch (iDigit) {
                        case 1:
                            i4 = R.drawable.ic_num_1_alt;
                            break;
                        case 2:
                            i4 = R.drawable.ic_num_2_alt;
                            break;
                        case 3:
                            i4 = R.drawable.ic_num_3_alt;
                            break;
                        case 4:
                            i4 = R.drawable.ic_num_4_alt;
                            break;
                        case 5:
                            i4 = R.drawable.ic_num_5_alt;
                            break;
                        case 6:
                            i4 = R.drawable.ic_num_6_alt;
                            break;
                        case 7:
                            i4 = R.drawable.ic_num_7_alt;
                            break;
                        case 8:
                            i4 = R.drawable.ic_num_8_alt;
                            break;
                        case 9:
                            i4 = R.drawable.ic_num_9_alt;
                            break;
                        default:
                            i4 = R.drawable.ic_num_0_alt;
                            break;
                    }
                    pd4VarG.add(Integer.valueOf(i4));
                }
                num = v85Var.b;
                if (num != null) {
                    pd4VarG.add(Integer.valueOf(num.intValue()));
                }
                objO = qz8.f(pd4VarG);
                ra3Var.k0(objO);
            } else {
                pd4VarG = qz8.g();
                strValueOf = String.valueOf(i5);
                while (i3 < strValueOf.length()) {
                    cCharAt = strValueOf.charAt(i3);
                    iDigit = Character.digit((int) cCharAt, 10);
                    if (iDigit < 0) {
                        throw new IllegalArgumentException("Char " + cCharAt + " is not a decimal digit");
                    }
                    i07 i07Var3 = xq7.a;
                    switch (iDigit) {
                        case 1:
                            i4 = R.drawable.ic_num_1_alt;
                            break;
                        case 2:
                            i4 = R.drawable.ic_num_2_alt;
                            break;
                        case 3:
                            i4 = R.drawable.ic_num_3_alt;
                            break;
                        case 4:
                            i4 = R.drawable.ic_num_4_alt;
                            break;
                        case 5:
                            i4 = R.drawable.ic_num_5_alt;
                            break;
                        case 6:
                            i4 = R.drawable.ic_num_6_alt;
                            break;
                        case 7:
                            i4 = R.drawable.ic_num_7_alt;
                            break;
                        case 8:
                            i4 = R.drawable.ic_num_8_alt;
                            break;
                        case 9:
                            i4 = R.drawable.ic_num_9_alt;
                            break;
                        default:
                            i4 = R.drawable.ic_num_0_alt;
                            break;
                    }
                    pd4VarG.add(Integer.valueOf(i4));
                }
                num = v85Var.b;
                if (num != null) {
                    pd4VarG.add(Integer.valueOf(num.intValue()));
                }
                objO = qz8.f(pd4VarG);
                ra3Var.k0(objO);
            }
            b7a.a(rv4.a(c2a.b(lu4Var, a01Var, ef1Var4, ra3Var, (i6 >> 3) & 1022, 0), null, 3), ro3.Z, i29.c(-2094438354, new h75(2, a01Var.c(ef1Var4), v85Var, (List) objO), ra3Var), ra3Var, 3120, 4);
            ef1Var3 = ef1Var4;
        } else {
            ra3Var.U();
            ef1Var3 = ef1Var2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new jg(v85Var, lu4Var, a01Var, ef1Var3, i, i2, 2);
        }
    }

    public static final void c(rp1 rp1Var, Object obj) {
        if (!(rp1Var instanceof ue2)) {
            rp1Var.j(obj);
            return;
        }
        ue2 ue2Var = (ue2) rp1Var;
        zq1 zq1Var = ue2Var.X;
        sp1 sp1Var = ue2Var.Y;
        Throwable thA = j66.a(obj);
        Object hi1Var = thA == null ? obj : new hi1(thA, false);
        if (e(zq1Var, sp1Var.i())) {
            ue2Var.Z = hi1Var;
            ue2Var.W = 1;
            d(zq1Var, sp1Var.i(), ue2Var);
            return;
        }
        gv2 gv2VarA = ae7.a();
        if (gv2VarA.W >= 4294967296L) {
            ue2Var.Z = hi1Var;
            ue2Var.W = 1;
            gv2VarA.w0(ue2Var);
            return;
        }
        gv2VarA.x0(true);
        try {
            t04 t04Var = (t04) sp1Var.i().Q(m7a.d0);
            if (t04Var == null || t04Var.h()) {
                Object obj2 = ue2Var.a0;
                xq1 xq1VarI = sp1Var.i();
                Object objE = bu9.e(xq1VarI, obj2);
                cm7 cm7VarF = objE != bu9.a ? g69.f(sp1Var, xq1VarI, objE) : null;
                try {
                    sp1Var.j(obj);
                    if (cm7VarF == null || cm7VarF.C0()) {
                        bu9.c(xq1VarI, objE);
                    }
                } catch (Throwable th) {
                    if (cm7VarF == null || cm7VarF.C0()) {
                        bu9.c(xq1VarI, objE);
                    }
                    throw th;
                }
            } else {
                ue2Var.j(fy9.c(t04Var.U()));
            }
            while (gv2VarA.z0()) {
            }
        } catch (Throwable th2) {
            try {
                ue2Var.h(th2);
            } finally {
                gv2VarA.v0(true);
            }
        }
    }

    public static final void d(zq1 zq1Var, xq1 xq1Var, Runnable runnable) {
        try {
            zq1Var.T(xq1Var, runnable);
        } catch (Throwable th) {
            throw new te2(th, zq1Var, xq1Var);
        }
    }

    public static final boolean e(zq1 zq1Var, xq1 xq1Var) throws te2 {
        try {
            return zq1Var.t0(xq1Var);
        } catch (Throwable th) {
            throw new te2(th, zq1Var, xq1Var);
        }
    }

    public static List f(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
    }

    public static List g(String str, Map map) {
        List listF = f(str, map);
        if (listF == null) {
            return null;
        }
        for (int i = 0; i < listF.size(); i++) {
            if (!(listF.get(i) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", listF.get(i), Integer.valueOf(i), listF));
            }
        }
        return listF;
    }

    public static Map h(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
    }

    public static Double i(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (!(obj instanceof String)) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", obj, str, map));
        }
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", obj, str));
        }
    }

    public static Integer j(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (!(obj instanceof Double)) {
            if (!(obj instanceof String)) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
        }
        Double d = (Double) obj;
        int iIntValue = d.intValue();
        if (iIntValue == d.doubleValue()) {
            return Integer.valueOf(iIntValue);
        }
        new StringBuilder(String.valueOf(d).length() + 31);
        throw new ClassCastException("Number expected to be integer: ".concat(String.valueOf(d)));
    }

    public static String k(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
    }

    public static Long l(String str, Map map) {
        boolean z;
        int iCharAt;
        String strK = k(str, map);
        if (strK == null) {
            return null;
        }
        try {
            if (strK.isEmpty() || strK.charAt(strK.length() - 1) != 's') {
                throw new ParseException("Invalid duration string: ".concat(strK), 0);
            }
            if (strK.charAt(0) == '-') {
                strK = strK.substring(1);
                z = true;
            } else {
                z = false;
            }
            String strSubstring = strK.substring(0, strK.length() - 1);
            String strSubstring2 = "";
            int iIndexOf = strSubstring.indexOf(46);
            if (iIndexOf != -1) {
                strSubstring2 = strSubstring.substring(iIndexOf + 1);
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            long jAddExact = Long.parseLong(strSubstring);
            if (strSubstring2.isEmpty()) {
                iCharAt = 0;
            } else {
                iCharAt = 0;
                for (int i = 0; i < 9; i++) {
                    iCharAt *= 10;
                    if (i < strSubstring2.length()) {
                        if (strSubstring2.charAt(i) < '0' || strSubstring2.charAt(i) > '9') {
                            throw new ParseException("Invalid nanoseconds.", 0);
                        }
                        iCharAt = (strSubstring2.charAt(i) - '0') + iCharAt;
                    }
                }
            }
            if (jAddExact < 0) {
                throw new ParseException("Invalid duration string: ".concat(strK), 0);
            }
            if (z) {
                jAddExact = -jAddExact;
                iCharAt = -iCharAt;
            }
            if (iCharAt <= -1000000000 || iCharAt >= 1000000000) {
                try {
                    jAddExact = Math.addExact(jAddExact, iCharAt / 1000000000);
                    iCharAt %= 1000000000;
                } catch (IllegalArgumentException unused) {
                    throw new ParseException("Duration value is out of range.", 0);
                }
            }
            if (jAddExact > 0 && iCharAt < 0) {
                iCharAt += 1000000000;
                jAddExact--;
            }
            if (jAddExact < 0 && iCharAt > 0) {
                iCharAt -= 1000000000;
                jAddExact++;
            }
            if (jAddExact < -315576000000L || jAddExact > 315576000000L) {
                throw new IllegalArgumentException("Duration is not valid. See proto definition for valid values. Seconds (" + jAddExact + ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (" + iCharAt + ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
            }
            long nanos = TimeUnit.SECONDS.toNanos(jAddExact);
            long j = iCharAt;
            long j2 = nanos + j;
            if (!(((nanos ^ j2) >= 0) | ((j ^ nanos) < 0))) {
                j2 = ((j2 >>> 63) ^ 1) + Long.MAX_VALUE;
            }
            return Long.valueOf(j2);
        } catch (ParseException e) {
            e83.r(e);
            return null;
        }
    }

    public static Boolean m(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
    }

    public static void n(List list) {
        for (int i = 0; i < list.size(); i++) {
            if (!(list.get(i) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i), Integer.valueOf(i), list));
            }
        }
    }
}
