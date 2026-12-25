package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xd0 {
    public static final xd0 b = new xd0(0);
    public static final xd0 c = new xd0(1);
    public static final xd0 d = new xd0(2);
    public final /* synthetic */ int a;

    public /* synthetic */ xd0(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0127  */
    /* JADX WARN: Code duplicated, block: B:102:0x012e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0143  */
    /* JADX WARN: Code duplicated, block: B:111:0x0164  */
    /* JADX WARN: Code duplicated, block: B:114:0x0171  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:99:0x011f  */
    public static l46 a(w56 w56Var, fw2 fw2Var, z06 z06Var) throws ProtocolException {
        String strB;
        l46 l46Var;
        np3 np3Var;
        op3 op3VarA;
        kf1 kf1VarA;
        int i;
        p46 p46Var;
        w56 w56Var2;
        z86 z86Var = fw2Var != null ? fw2Var.c().c : null;
        int i2 = w56Var.X;
        l46 l46Var2 = w56Var.U;
        String str = l46Var2.b;
        boolean z = false;
        if (i2 == 307 || i2 == 308) {
            if (z06Var.a.U.h) {
                strB = w56Var.Z.b("Location");
                if (strB == null) {
                    strB = null;
                }
                l46Var = w56Var.U;
                if (strB != null) {
                    op3 op3Var = l46Var.a;
                    op3Var.getClass();
                    try {
                        np3Var = new np3();
                        np3Var.c(op3Var, strB);
                    } catch (IllegalArgumentException unused) {
                        np3Var = null;
                    }
                    if (np3Var != null) {
                        op3VarA = np3Var.a();
                    } else {
                        op3VarA = null;
                    }
                    if (op3VarA != null && (oz3.d(op3VarA.a, l46Var.a.a) || z06Var.a.U.i)) {
                        kf1VarA = l46Var.a();
                        if (m4a.d(str)) {
                            i = w56Var.X;
                            if (i == 303) {
                                z = !str.equals("PROPFIND");
                            } else if (i != 307 && i != 308 && !str.equals("PROPFIND") && !str.equals("QUERY")) {
                                z = true;
                            }
                            if (z) {
                                kf1VarA.H("GET", null);
                                ((oj) kf1VarA.X).c("Transfer-Encoding");
                                ((oj) kf1VarA.X).c("Content-Length");
                                ((oj) kf1VarA.X).c("Content-Type");
                            } else {
                                kf1VarA.H(str, l46Var.d);
                            }
                        }
                        if (!n18.a(l46Var.a, op3VarA)) {
                            ((oj) kf1VarA.X).c("Authorization");
                        }
                        kf1VarA.V = op3VarA;
                        return new l46(kf1VarA);
                    }
                }
            }
        } else {
            if (i2 == 401) {
                z06Var.i.getClass();
                return null;
            }
            if (i2 == 421) {
                p46 p46Var2 = l46Var2.d;
                if ((p46Var2 == null || !(p46Var2 instanceof v17)) && fw2Var != null && !oz3.d(fw2Var.b.h().i.h.d, fw2Var.c.g().f().a.h.d)) {
                    p06 p06VarC = fw2Var.c();
                    synchronized (p06VarC) {
                        p06VarC.k = true;
                    }
                    return w56Var.U;
                }
            } else if (i2 == 503) {
                w56 w56Var3 = w56Var.e0;
                if ((w56Var3 == null || w56Var3.X != 503) && e(w56Var, Integer.MAX_VALUE) == 0) {
                    return w56Var.U;
                }
            } else {
                if (i2 == 407) {
                    z86Var.getClass();
                    if (z86Var.b.type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    z06Var.o.getClass();
                    return null;
                }
                if (i2 != 408) {
                    switch (i2) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            if (z06Var.a.U.h) {
                                strB = w56Var.Z.b("Location");
                                if (strB == null) {
                                    strB = null;
                                }
                                l46Var = w56Var.U;
                                if (strB != null) {
                                    op3 op3Var2 = l46Var.a;
                                    op3Var2.getClass();
                                    np3Var = new np3();
                                    np3Var.c(op3Var2, strB);
                                    if (np3Var != null) {
                                        op3VarA = np3Var.a();
                                    } else {
                                        op3VarA = null;
                                    }
                                    if (op3VarA != null) {
                                        kf1VarA = l46Var.a();
                                        if (m4a.d(str)) {
                                            i = w56Var.X;
                                            if (i == 303) {
                                                z = !str.equals("PROPFIND");
                                            } else if (i != 307) {
                                                z = true;
                                            }
                                            if (z) {
                                                kf1VarA.H("GET", null);
                                                ((oj) kf1VarA.X).c("Transfer-Encoding");
                                                ((oj) kf1VarA.X).c("Content-Length");
                                                ((oj) kf1VarA.X).c("Content-Type");
                                            } else {
                                                kf1VarA.H(str, l46Var.d);
                                            }
                                        }
                                        if (!n18.a(l46Var.a, op3VarA)) {
                                            ((oj) kf1VarA.X).c("Authorization");
                                        }
                                        kf1VarA.V = op3VarA;
                                        return new l46(kf1VarA);
                                    }
                                }
                            }
                        default:
                            return null;
                    }
                } else if (z06Var.q && (((p46Var = l46Var2.d) == null || !(p46Var instanceof v17)) && (((w56Var2 = w56Var.e0) == null || w56Var2.X != 408) && e(w56Var, 0) <= 0))) {
                    return w56Var.U;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0084 A[EDGE_INSN: B:179:0x0084->B:24:0x0084 BREAK  A[LOOP:2: B:18:0x0068->B:22:0x0079], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0079 A[LOOP:2: B:18:0x0068->B:22:0x0079, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0110  */
    /* JADX WARN: Code duplicated, block: B:56:0x011c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0123  */
    /* JADX WARN: Code duplicated, block: B:60:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0136  */
    /* JADX WARN: Code duplicated, block: B:64:0x013c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0145  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0152  */
    /* JADX WARN: Code duplicated, block: B:70:0x0155  */
    /* JADX WARN: Code duplicated, block: B:72:0x015d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0160  */
    /* JADX WARN: Code duplicated, block: B:75:0x0168  */
    /* JADX WARN: Code duplicated, block: B:76:0x016b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0173  */
    /* JADX WARN: Code duplicated, block: B:79:0x017b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0183  */
    /* JADX WARN: Code duplicated, block: B:82:0x0189  */
    /* JADX WARN: Code duplicated, block: B:84:0x0192  */
    /* JADX WARN: Code duplicated, block: B:85:0x0195  */
    /* JADX WARN: Code duplicated, block: B:87:0x019d  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a9  */
    private final w56 c(z06 z06Var) {
        fw3 fw3Var;
        fw3 fw3Var2;
        w56 w56Var;
        int i;
        int i2;
        int length;
        int length2;
        fw3 fw3Var3;
        String string;
        String string2;
        System.currentTimeMillis();
        l46 l46Var = z06Var.e;
        l46Var.getClass();
        fw3 fw3Var4 = new fw3(17, l46Var, (Object) null);
        mc0 mc0Var = l46Var.f;
        if (mc0Var == null) {
            int i3 = mc0.n;
            gj3 gj3Var = l46Var.c;
            gj3Var.getClass();
            int size = gj3Var.size();
            String str = null;
            int i4 = 0;
            boolean z = true;
            boolean z2 = false;
            boolean z3 = false;
            int iN = -1;
            int iN2 = -1;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            int iN3 = -1;
            int iN4 = -1;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            while (i4 < size) {
                String strC = gj3Var.c(i4);
                String strH = gj3Var.h(i4);
                if (strC.equalsIgnoreCase("Cache-Control")) {
                    if (str == null) {
                        str = strH;
                    }
                    i2 = 0;
                    while (i2 < strH.length()) {
                        length = strH.length();
                        length2 = i2;
                        while (true) {
                            if (length2 < length) {
                                fw3Var3 = fw3Var4;
                                length2 = strH.length();
                                break;
                            }
                            fw3Var3 = fw3Var4;
                            if (r27.x("=,;", strH.charAt(length2))) {
                                break;
                            }
                            length2++;
                            fw3Var4 = fw3Var3;
                        }
                        string = r27.Z(strH.substring(i2, length2)).toString();
                        if (length2 != strH.length() || strH.charAt(length2) == ',' || strH.charAt(length2) == ';') {
                            i2 = length2 + 1;
                            string2 = null;
                        } else {
                            int length3 = length2 + 1;
                            byte[] bArr = l18.a;
                            int length4 = strH.length();
                            while (true) {
                                if (length3 >= length4) {
                                    length3 = strH.length();
                                    break;
                                }
                                char cCharAt = strH.charAt(length3);
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length3++;
                            }
                            if (length3 >= strH.length() || strH.charAt(length3) != '\"') {
                                int length5 = strH.length();
                                int length6 = length3;
                                while (true) {
                                    if (length6 >= length5) {
                                        length6 = strH.length();
                                        break;
                                    }
                                    int i5 = length5;
                                    if (r27.x(",;", strH.charAt(length6))) {
                                        break;
                                    }
                                    length6++;
                                    length5 = i5;
                                }
                                string2 = r27.Z(strH.substring(length3, length6)).toString();
                                i2 = length6;
                            } else {
                                int i6 = length3 + 1;
                                int iD = r27.D(strH, '\"', i6, 4);
                                string2 = strH.substring(i6, iD);
                                i2 = iD + 1;
                            }
                        }
                        if ("no-cache".equalsIgnoreCase(string)) {
                            z2 = true;
                        } else if ("no-store".equalsIgnoreCase(string)) {
                            z3 = true;
                        } else if ("max-age".equalsIgnoreCase(string)) {
                            iN = l18.n(string2, -1);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iN2 = l18.n(string2, -1);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z4 = true;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z5 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z6 = true;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iN3 = l18.n(string2, Integer.MAX_VALUE);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iN4 = l18.n(string2, -1);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z7 = true;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z8 = true;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z9 = true;
                        }
                        fw3Var4 = fw3Var3;
                    }
                    i4++;
                    fw3Var4 = fw3Var4;
                } else {
                    if (strC.equalsIgnoreCase("Pragma")) {
                    }
                    i4++;
                    fw3Var4 = fw3Var4;
                }
                z = false;
                i2 = 0;
                while (i2 < strH.length()) {
                    length = strH.length();
                    length2 = i2;
                    while (true) {
                        if (length2 < length) {
                            fw3Var3 = fw3Var4;
                            length2 = strH.length();
                            break;
                        }
                        fw3Var3 = fw3Var4;
                        if (r27.x("=,;", strH.charAt(length2))) {
                            break;
                            break;
                        }
                        length2++;
                        fw3Var4 = fw3Var3;
                    }
                    string = r27.Z(strH.substring(i2, length2)).toString();
                    if (length2 != strH.length()) {
                        i2 = length2 + 1;
                        string2 = null;
                    } else {
                        i2 = length2 + 1;
                        string2 = null;
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z3 = true;
                    } else if ("max-age".equalsIgnoreCase(string)) {
                        iN = l18.n(string2, -1);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iN2 = l18.n(string2, -1);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z4 = true;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iN3 = l18.n(string2, Integer.MAX_VALUE);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iN4 = l18.n(string2, -1);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z8 = true;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z9 = true;
                    }
                    fw3Var4 = fw3Var3;
                }
                i4++;
                fw3Var4 = fw3Var4;
            }
            fw3Var = fw3Var4;
            mc0 mc0Var2 = new mc0(z2, z3, iN, iN2, z4, z5, z6, iN3, iN4, z7, z8, z9, !z ? null : str);
            l46Var.f = mc0Var2;
            mc0Var = mc0Var2;
        } else {
            fw3Var = fw3Var4;
        }
        if (mc0Var.j) {
            Object obj = null;
            fw3Var2 = new fw3(17, obj, obj);
        } else {
            fw3Var2 = fw3Var;
        }
        l46 l46Var2 = (l46) fw3Var2.V;
        w56 w56Var2 = (w56) fw3Var2.W;
        if (l46Var2 == null && w56Var2 == null) {
            y56 y56Var = z56.U;
            cn2 cn2Var = jh7.B;
            ArrayList arrayList = new ArrayList(20);
            l46 l46Var3 = z06Var.e;
            l46Var3.getClass();
            w56 w56Var3 = new w56(l46Var3, cx5.X, "Unsatisfiable Request (only-if-cached)", 504, null, new gj3((String[]) arrayList.toArray(new String[0])), y56Var, null, null, null, null, -1L, System.currentTimeMillis(), null, cn2Var);
            z06Var.a.Y.getClass();
            return w56Var3;
        }
        if (l46Var2 == null) {
            w56Var2.getClass();
            v56 v56VarG = w56Var2.g();
            w56 w56VarE = n58.e(w56Var2);
            v56.b("cacheResponse", w56VarE);
            v56VarG.j = w56VarE;
            w56 w56VarA = v56VarG.a();
            z06Var.a.Y.getClass();
            return w56VarA;
        }
        if (w56Var2 != null) {
            z06Var.a.Y.getClass();
        }
        w56 w56VarB = z06Var.b(l46Var2);
        if (w56Var2 == null) {
            w56Var = null;
        } else {
            if (w56VarB.X == 304) {
                v56 v56VarG2 = w56Var2.g();
                gj3 gj3Var2 = w56Var2.Z;
                gj3 gj3Var3 = w56VarB.Z;
                ArrayList arrayList2 = new ArrayList(20);
                int i7 = 0;
                for (int size2 = gj3Var2.size(); i7 < size2; size2 = i) {
                    String strC2 = gj3Var2.c(i7);
                    String strH2 = gj3Var2.h(i7);
                    if ("Warning".equalsIgnoreCase(strC2)) {
                        i = size2;
                        if (y27.t(strH2, "1", false)) {
                        }
                        i7++;
                    } else {
                        i = size2;
                    }
                    if ("Content-Length".equalsIgnoreCase(strC2) || "Content-Encoding".equalsIgnoreCase(strC2) || "Content-Type".equalsIgnoreCase(strC2) || !k8a.c(strC2) || gj3Var3.b(strC2) == null) {
                        arrayList2.add(strC2);
                        arrayList2.add(r27.Z(strH2).toString());
                    }
                    i7++;
                }
                int size3 = gj3Var3.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    String strC3 = gj3Var3.c(i8);
                    if (!"Content-Length".equalsIgnoreCase(strC3) && !"Content-Encoding".equalsIgnoreCase(strC3) && !"Content-Type".equalsIgnoreCase(strC3) && k8a.c(strC3)) {
                        String strH3 = gj3Var3.h(i8);
                        arrayList2.add(strC3);
                        arrayList2.add(r27.Z(strH3).toString());
                    }
                }
                v56VarG2.f = new gj3((String[]) arrayList2.toArray(new String[0])).e();
                v56VarG2.l = w56VarB.f0;
                v56VarG2.m = w56VarB.g0;
                w56 w56VarE2 = n58.e(w56Var2);
                v56.b("cacheResponse", w56VarE2);
                v56VarG2.j = w56VarE2;
                w56 w56VarE3 = n58.e(w56VarB);
                v56.b("networkResponse", w56VarE3);
                v56VarG2.i = w56VarE3;
                v56VarG2.a();
                w56VarB.a0.close();
                throw null;
            }
            w56Var = null;
            l18.b(w56Var2.a0);
        }
        v56 v56VarG3 = w56VarB.g();
        w56 w56VarE4 = w56Var2 != null ? n58.e(w56Var2) : w56Var;
        v56.b("cacheResponse", w56VarE4);
        v56VarG3.j = w56VarE4;
        w56 w56VarE5 = n58.e(w56VarB);
        v56.b("networkResponse", w56VarE5);
        v56VarG3.i = w56VarE5;
        return v56VarG3.a();
    }

    public static boolean d(IOException iOException, o06 o06Var, z06 z06Var, l46 l46Var) {
        p46 p46Var;
        boolean z = iOException instanceof om1;
        if (!z06Var.q) {
            return false;
        }
        if ((!z && (((p46Var = l46Var.d) != null && (p46Var instanceof v17)) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException)) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || !z) {
                return false;
            }
        } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        fw2 fw2Var = o06Var.m0;
        if (fw2Var == null || !fw2Var.e) {
            return false;
        }
        iw2 iw2Var = o06Var.c0;
        iw2Var.getClass();
        d16 d16VarH = iw2Var.h();
        fw2 fw2Var2 = o06Var.m0;
        return d16VarH.a(fw2Var2 != null ? fw2Var2.c() : null);
    }

    public static int e(w56 w56Var, int i) {
        String strB = w56Var.Z.b("Retry-After");
        if (strB == null) {
            strB = null;
        }
        if (strB == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (!patternCompile.matcher(strB).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strB);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:250:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:254:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:257:0x04b2 A[Catch: IOException -> 0x04bc, TryCatch #19 {IOException -> 0x04bc, blocks: (B:255:0x04a9, B:257:0x04b2, B:260:0x04bf, B:269:0x04e6, B:271:0x04ef, B:272:0x04f6, B:273:0x050f, B:278:0x0521, B:284:0x0530, B:285:0x0537, B:287:0x053a, B:290:0x0543, B:296:0x0550, B:298:0x0589, B:300:0x059a, B:304:0x05a5, B:311:0x05bc, B:314:0x05c9, B:315:0x05ed, B:306:0x05ab, B:297:0x0572), top: B:353:0x04a9 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x04ef A[Catch: IOException -> 0x04bc, TryCatch #19 {IOException -> 0x04bc, blocks: (B:255:0x04a9, B:257:0x04b2, B:260:0x04bf, B:269:0x04e6, B:271:0x04ef, B:272:0x04f6, B:273:0x050f, B:278:0x0521, B:284:0x0530, B:285:0x0537, B:287:0x053a, B:290:0x0543, B:296:0x0550, B:298:0x0589, B:300:0x059a, B:304:0x05a5, B:311:0x05bc, B:314:0x05c9, B:315:0x05ed, B:306:0x05ab, B:297:0x0572), top: B:353:0x04a9 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x051b  */
    /* JADX WARN: Code duplicated, block: B:276:0x051e  */
    /* JADX WARN: Code duplicated, block: B:278:0x0521 A[Catch: IOException -> 0x04bc, TryCatch #19 {IOException -> 0x04bc, blocks: (B:255:0x04a9, B:257:0x04b2, B:260:0x04bf, B:269:0x04e6, B:271:0x04ef, B:272:0x04f6, B:273:0x050f, B:278:0x0521, B:284:0x0530, B:285:0x0537, B:287:0x053a, B:290:0x0543, B:296:0x0550, B:298:0x0589, B:300:0x059a, B:304:0x05a5, B:311:0x05bc, B:314:0x05c9, B:315:0x05ed, B:306:0x05ab, B:297:0x0572), top: B:353:0x04a9 }] */
    /* JADX WARN: Code duplicated, block: B:280:0x0529  */
    /* JADX WARN: Code duplicated, block: B:281:0x052c  */
    /* JADX WARN: Code duplicated, block: B:283:0x052f  */
    /* JADX WARN: Code duplicated, block: B:284:0x0530 A[Catch: IOException -> 0x04bc, TryCatch #19 {IOException -> 0x04bc, blocks: (B:255:0x04a9, B:257:0x04b2, B:260:0x04bf, B:269:0x04e6, B:271:0x04ef, B:272:0x04f6, B:273:0x050f, B:278:0x0521, B:284:0x0530, B:285:0x0537, B:287:0x053a, B:290:0x0543, B:296:0x0550, B:298:0x0589, B:300:0x059a, B:304:0x05a5, B:311:0x05bc, B:314:0x05c9, B:315:0x05ed, B:306:0x05ab, B:297:0x0572), top: B:353:0x04a9 }] */
    /* JADX WARN: Code duplicated, block: B:287:0x053a A[Catch: IOException -> 0x04bc, TryCatch #19 {IOException -> 0x04bc, blocks: (B:255:0x04a9, B:257:0x04b2, B:260:0x04bf, B:269:0x04e6, B:271:0x04ef, B:272:0x04f6, B:273:0x050f, B:278:0x0521, B:284:0x0530, B:285:0x0537, B:287:0x053a, B:290:0x0543, B:296:0x0550, B:298:0x0589, B:300:0x059a, B:304:0x05a5, B:311:0x05bc, B:314:0x05c9, B:315:0x05ed, B:306:0x05ab, B:297:0x0572), top: B:353:0x04a9 }] */
    /* JADX WARN: Code duplicated, block: B:289:0x0542  */
    /* JADX WARN: Code duplicated, block: B:292:0x0549  */
    /* JADX WARN: Code duplicated, block: B:293:0x054a  */
    /* JADX WARN: Code duplicated, block: B:297:0x0572 A[Catch: IOException -> 0x04bc, TryCatch #19 {IOException -> 0x04bc, blocks: (B:255:0x04a9, B:257:0x04b2, B:260:0x04bf, B:269:0x04e6, B:271:0x04ef, B:272:0x04f6, B:273:0x050f, B:278:0x0521, B:284:0x0530, B:285:0x0537, B:287:0x053a, B:290:0x0543, B:296:0x0550, B:298:0x0589, B:300:0x059a, B:304:0x05a5, B:311:0x05bc, B:314:0x05c9, B:315:0x05ed, B:306:0x05ab, B:297:0x0572), top: B:353:0x04a9 }] */
    /* JADX WARN: Code duplicated, block: B:300:0x059a A[Catch: IOException -> 0x04bc, TryCatch #19 {IOException -> 0x04bc, blocks: (B:255:0x04a9, B:257:0x04b2, B:260:0x04bf, B:269:0x04e6, B:271:0x04ef, B:272:0x04f6, B:273:0x050f, B:278:0x0521, B:284:0x0530, B:285:0x0537, B:287:0x053a, B:290:0x0543, B:296:0x0550, B:298:0x0589, B:300:0x059a, B:304:0x05a5, B:311:0x05bc, B:314:0x05c9, B:315:0x05ed, B:306:0x05ab, B:297:0x0572), top: B:353:0x04a9 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:303:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:306:0x05ab A[Catch: IOException -> 0x04bc, TryCatch #19 {IOException -> 0x04bc, blocks: (B:255:0x04a9, B:257:0x04b2, B:260:0x04bf, B:269:0x04e6, B:271:0x04ef, B:272:0x04f6, B:273:0x050f, B:278:0x0521, B:284:0x0530, B:285:0x0537, B:287:0x053a, B:290:0x0543, B:296:0x0550, B:298:0x0589, B:300:0x059a, B:304:0x05a5, B:311:0x05bc, B:314:0x05c9, B:315:0x05ed, B:306:0x05ab, B:297:0x0572), top: B:353:0x04a9 }] */
    /* JADX WARN: Code duplicated, block: B:321:0x05f6 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:345:0x047a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x04f6 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v14 */
    /* JADX WARN: Type inference failed for: r22v19 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v20 */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v22 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v23, types: [hw2] */
    public final w56 b(z06 z06Var) throws Throwable {
        v56 v56VarE;
        boolean z;
        ?? r22;
        IOException iOException;
        ?? r23;
        w56 w56VarA;
        int i;
        boolean z2;
        ?? r24;
        w56 w56VarA2;
        l46 l46Var;
        String strB;
        String str;
        String strB2;
        boolean z3;
        v56 v56Var;
        ?? C;
        boolean z4;
        boolean z5;
        hw2 dm3Var;
        boolean z6;
        List list;
        boolean z7;
        boolean z8;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        b61 b61Var;
        switch (this.a) {
            case 0:
                fw2 fw2Var = z06Var.d;
                fw2Var.getClass();
                l46 l46Var2 = z06Var.e;
                p46 p46Var = l46Var2.d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z9 = m4a.d(l46Var2.b) && p46Var != null;
                boolean zEqualsIgnoreCase = "upgrade".equalsIgnoreCase(l46Var2.c.b("Connection"));
                try {
                    try {
                        fw2Var.a.Y.getClass();
                        fw2Var.c.b(l46Var2);
                        fw2Var.a.Y.getClass();
                        if (z9) {
                            try {
                                try {
                                    if ("100-continue".equalsIgnoreCase(l46Var2.c.b("Expect"))) {
                                        try {
                                            fw2Var.c.e();
                                            v56VarE = fw2Var.e(true);
                                            try {
                                                fw2Var.a.Y.getClass();
                                                v56Var = v56VarE;
                                                z = false;
                                            } catch (IOException e) {
                                                e = e;
                                                z = true;
                                                r22 = 1;
                                                if (e instanceof om1) {
                                                    throw e;
                                                }
                                                throw e;
                                            }
                                        } catch (IOException e2) {
                                            fw2Var.a.Y.getClass();
                                            fw2Var.f(e2);
                                            throw e2;
                                        }
                                    } else {
                                        v56Var = null;
                                        z = true;
                                    }
                                    if (v56Var != null) {
                                        r22 = 1;
                                        z5 = true;
                                        z5 = true;
                                        try {
                                            fw2Var.a.h(fw2Var, true, false, false, false, null);
                                            if (!(fw2Var.c().i != null)) {
                                                fw2Var.c.g().h();
                                            }
                                        } catch (IOException e3) {
                                            e = e3;
                                            v56VarE = v56Var;
                                            if (e instanceof om1) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                        break;
                                    } else {
                                        try {
                                            C = p46Var.c();
                                            try {
                                                if (C != 0) {
                                                    try {
                                                        C = fw2Var.c;
                                                        C.e();
                                                        z4 = true;
                                                        p46Var.d(new i06(fw2Var.b(l46Var2, true)));
                                                    } catch (IOException e4) {
                                                        fw2Var.a.Y.getClass();
                                                        fw2Var.f(e4);
                                                        throw e4;
                                                    }
                                                } else {
                                                    z4 = true;
                                                    i06 i06Var = new i06(fw2Var.b(l46Var2, false));
                                                    p46Var.d(i06Var);
                                                    i06Var.close();
                                                }
                                                z5 = z4;
                                            } catch (IOException e5) {
                                                e = e5;
                                                r22 = C;
                                                v56VarE = v56Var;
                                                if (e instanceof om1) {
                                                    throw e;
                                                }
                                                throw e;
                                            }
                                        } catch (IOException e6) {
                                            e = e6;
                                            C = 1;
                                        }
                                    }
                                    v56VarE = v56Var;
                                    r22 = z5;
                                } catch (IOException e7) {
                                    e = e7;
                                    v56VarE = null;
                                }
                            } catch (IOException e8) {
                                e = e8;
                                r22 = 1;
                                v56VarE = null;
                                z = true;
                                if ((e instanceof om1) || !fw2Var.e) {
                                    throw e;
                                }
                                iOException = e;
                                r23 = r22;
                                if (v56VarE == null) {
                                    try {
                                        v56VarE = fw2Var.e(false);
                                        v56VarE.getClass();
                                        if (z) {
                                            fw2Var.a.Y.getClass();
                                            z = false;
                                        }
                                    } catch (IOException e9) {
                                        if (iOException == null) {
                                            throw e9;
                                        }
                                        fv9.a(iOException, e9);
                                        throw iOException;
                                    }
                                }
                                v56VarE.a = l46Var2;
                                v56VarE.e = fw2Var.c().f;
                                v56VarE.l = jCurrentTimeMillis;
                                v56VarE.m = System.currentTimeMillis();
                                w56VarA = v56VarE.a();
                                i = w56VarA.X;
                                while (true) {
                                    if (i != 100) {
                                        fw2Var.a.Y.getClass();
                                        if (i == 101) {
                                            z2 = r23 == true ? 1 : 0;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            if (fw2Var.c().i != null) {
                                                z3 = r23 == true ? 1 : 0;
                                            } else {
                                                z3 = false;
                                            }
                                            if (!z3) {
                                                throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
                                            }
                                        }
                                        if (z2) {
                                            strB2 = w56VarA.Z.b("Connection");
                                            if (strB2 == null) {
                                                strB2 = null;
                                            }
                                            if ("upgrade".equalsIgnoreCase(strB2)) {
                                                r24 = r23;
                                            } else {
                                                r24 = 0;
                                            }
                                        } else {
                                            r24 = 0;
                                        }
                                        if (zEqualsIgnoreCase) {
                                            c16 c16VarD = fw2Var.d(w56VarA);
                                            v56 v56VarG = w56VarA.g();
                                            v56VarG.g = c16VarD;
                                            v56VarG.o = new g68(12);
                                            w56VarA2 = v56VarG.a();
                                        } else {
                                            c16 c16VarD2 = fw2Var.d(w56VarA);
                                            v56 v56VarG2 = w56VarA.g();
                                            v56VarG2.g = c16VarD2;
                                            v56VarG2.o = new g68(12);
                                            w56VarA2 = v56VarG2.a();
                                        }
                                        l46Var = w56VarA2.U;
                                        l46Var.getClass();
                                        if ("close".equalsIgnoreCase(l46Var.c.b("Connection"))) {
                                            fw2Var.c.g().h();
                                        } else {
                                            strB = w56VarA2.Z.b("Connection");
                                            if (strB == null) {
                                                str = null;
                                            } else {
                                                str = strB;
                                            }
                                            if ("close".equalsIgnoreCase(str)) {
                                                fw2Var.c.g().h();
                                            }
                                        }
                                        if (i == 204) {
                                            throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + w56VarA2.a0.g());
                                        }
                                        throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + w56VarA2.a0.g());
                                        return w56VarA2;
                                    }
                                    v56 v56VarE2 = fw2Var.e(false);
                                    v56VarE2.getClass();
                                    if (z) {
                                        fw2Var.a.Y.getClass();
                                    }
                                    v56VarE2.a = l46Var2;
                                    v56VarE2.e = fw2Var.c().f;
                                    v56VarE2.l = jCurrentTimeMillis;
                                    v56VarE2.m = System.currentTimeMillis();
                                    w56VarA = v56VarE2.a();
                                    i = w56VarA.X;
                                }
                            }
                        } else {
                            r22 = 1;
                            fw2Var.a.h(fw2Var, true, false, false, false, null);
                            v56VarE = null;
                            z = true;
                        }
                        if (p46Var != null) {
                            try {
                                if (!p46Var.c()) {
                                    try {
                                        fw2Var.c.c();
                                    } catch (IOException e10) {
                                        fw2Var.a.Y.getClass();
                                        fw2Var.f(e10);
                                        throw e10;
                                    }
                                }
                                iOException = null;
                                r23 = r22;
                            } catch (IOException e11) {
                                e = e11;
                                if (e instanceof om1) {
                                    throw e;
                                }
                                throw e;
                            }
                        } else {
                            fw2Var.c.c();
                            iOException = null;
                            r23 = r22;
                        }
                        while (true) {
                            if (i != 100 && (102 > i || i >= 200)) {
                            }
                            v56 v56VarE3 = fw2Var.e(false);
                            v56VarE3.getClass();
                            if (z) {
                                fw2Var.a.Y.getClass();
                            }
                            v56VarE3.a = l46Var2;
                            v56VarE3.e = fw2Var.c().f;
                            v56VarE3.l = jCurrentTimeMillis;
                            v56VarE3.m = System.currentTimeMillis();
                            w56VarA = v56VarE3.a();
                            i = w56VarA.X;
                        }
                    } catch (IOException e12) {
                        fw2Var.a.Y.getClass();
                        fw2Var.f(e12);
                        throw e12;
                    }
                    break;
                } catch (IOException e13) {
                    e = e13;
                }
                if (v56VarE == null) {
                    v56VarE = fw2Var.e(false);
                    v56VarE.getClass();
                    if (z) {
                        fw2Var.a.Y.getClass();
                        z = false;
                    }
                }
                v56VarE.a = l46Var2;
                v56VarE.e = fw2Var.c().f;
                v56VarE.l = jCurrentTimeMillis;
                v56VarE.m = System.currentTimeMillis();
                w56VarA = v56VarE.a();
                i = w56VarA.X;
                fw2Var.a.Y.getClass();
                if (i == 101) {
                    z2 = r23 == true ? 1 : 0;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (fw2Var.c().i != null) {
                        z3 = r23 == true ? 1 : 0;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
                    }
                }
                if (z2) {
                    r24 = 0;
                } else {
                    strB2 = w56VarA.Z.b("Connection");
                    if (strB2 == null) {
                        strB2 = null;
                    }
                    if ("upgrade".equalsIgnoreCase(strB2)) {
                        r24 = r23;
                    } else {
                        r24 = 0;
                    }
                }
                if (zEqualsIgnoreCase || r24 == 0) {
                    c16 c16VarD3 = fw2Var.d(w56VarA);
                    v56 v56VarG3 = w56VarA.g();
                    v56VarG3.g = c16VarD3;
                    v56VarG3.o = new g68(12);
                    w56VarA2 = v56VarG3.a();
                } else {
                    v56 v56VarG4 = w56VarA.g();
                    v56VarG4.g = new jn7(w56VarA.a0.h(), w56VarA.a0.g());
                    v56VarG4.h = fw2Var.g();
                    w56VarA2 = v56VarG4.a();
                }
                l46Var = w56VarA2.U;
                l46Var.getClass();
                if ("close".equalsIgnoreCase(l46Var.c.b("Connection"))) {
                    fw2Var.c.g().h();
                } else {
                    strB = w56VarA2.Z.b("Connection");
                    if (strB == null) {
                        str = null;
                    } else {
                        str = strB;
                    }
                    if ("close".equalsIgnoreCase(str)) {
                        fw2Var.c.g().h();
                    }
                }
                if ((i == 204 && i != 205) || w56VarA2.a0.g() <= 0) {
                    return w56VarA2;
                }
                throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + w56VarA2.a0.g());
            case 1:
                o06 o06Var = z06Var.a;
                synchronized (o06Var) {
                    if (!o06Var.k0) {
                        throw new IllegalStateException("released");
                    }
                    if (o06Var.h0 || o06Var.g0 || o06Var.j0 || o06Var.i0) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                iw2 iw2Var = o06Var.c0;
                iw2Var.getClass();
                p06 p06VarD = iw2Var.d();
                z95 z95Var = o06Var.U;
                p06VarD.getClass();
                int i2 = z06Var.g;
                ic1 ic1Var = p06VarD.h;
                km3 km3Var = p06VarD.i;
                if (km3Var != null) {
                    dm3Var = new lm3(z95Var, p06VarD, z06Var, km3Var);
                } else {
                    p06VarD.e.setSoTimeout(i2);
                    cf7 cf7VarJ = ((k06) ic1Var.W).U.j();
                    long j = i2;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    cf7VarJ.g(j, timeUnit);
                    ((i06) ic1Var.X).U.j().g(z06Var.h, timeUnit);
                    dm3Var = new dm3(z95Var, p06VarD, ic1Var);
                }
                fw2 fw2Var2 = new fw2(o06Var, iw2Var, dm3Var);
                o06Var.f0 = fw2Var2;
                o06Var.m0 = fw2Var2;
                synchronized (o06Var) {
                    o06Var.g0 = true;
                    o06Var.h0 = true;
                }
                if (!o06Var.l0) {
                    return z06.a(z06Var, 0, fw2Var2, null, 2097149).b(z06Var.e);
                }
                e83.i("Canceled");
                return null;
            case 2:
                l46 l46Var3 = z06Var.e;
                try {
                    return z06Var.b(l46Var3);
                } catch (IllegalArgumentException e14) {
                    throw new IOException(hi0.k("Bad route for ", l46Var3.a.d), e14);
                }
            case 3:
                fa6 fa6Var = z06Var.l;
                l46 l46Var4 = z06Var.e;
                kf1 kf1VarA = l46Var4.a();
                op3 op3Var = l46Var4.a;
                gj3 gj3Var = l46Var4.c;
                p46 p46Var2 = l46Var4.d;
                if (p46Var2 != null) {
                    qp4 qp4VarB = p46Var2.b();
                    if (qp4VarB != null) {
                        kf1VarA.F("Content-Type", qp4VarB.a);
                    }
                    long jA = p46Var2.a();
                    if (jA != -1) {
                        kf1VarA.F("Content-Length", String.valueOf(jA));
                        ((oj) kf1VarA.X).c("Transfer-Encoding");
                    } else {
                        kf1VarA.F("Transfer-Encoding", "chunked");
                        ((oj) kf1VarA.X).c("Content-Length");
                    }
                }
                if (gj3Var.b("Host") == null) {
                    kf1VarA.F("Host", n18.h(op3Var, false));
                }
                if (gj3Var.b("Connection") == null) {
                    kf1VarA.F("Connection", "Keep-Alive");
                }
                if (gj3Var.b("Accept-Encoding") == null && gj3Var.b("Range") == null) {
                    kf1VarA.F("Accept-Encoding", "gzip");
                    z6 = true;
                } else {
                    z6 = false;
                }
                fa6Var.getClass();
                op3Var.getClass();
                if (gj3Var.b("User-Agent") == null) {
                    kf1VarA.F("User-Agent", "okhttp/5.5.0");
                }
                l46 l46Var5 = new l46(kf1VarA);
                w56 w56VarB = z06Var.b(l46Var5);
                gj3 gj3Var2 = w56VarB.Z;
                rn3.b(fa6Var, l46Var5.a, gj3Var2);
                v56 v56VarG5 = w56VarB.g();
                v56VarG5.a = l46Var5;
                if (z6) {
                    String strB3 = gj3Var2.b("Content-Encoding");
                    if (strB3 == null) {
                        strB3 = null;
                    }
                    if ("gzip".equalsIgnoreCase(strB3) && rn3.a(w56VarB)) {
                        th3 th3Var = new th3(w56VarB.a0.k0());
                        oj ojVarE = gj3Var2.e();
                        ojVarE.c("Content-Encoding");
                        ojVarE.c("Content-Length");
                        v56VarG5.f = ojVarE.b().e();
                        String strB4 = gj3Var2.b("Content-Type");
                        if (strB4 == null) {
                            strB4 = null;
                        }
                        v56VarG5.g = new c16(strB4, -1L, new k06(th3Var));
                    }
                }
                return v56VarG5.a();
            case 4:
                return c(z06Var);
            default:
                l46 l46Var6 = z06Var.e;
                o06 o06Var2 = z06Var.a;
                List listV = kr2.U;
                w56 w56Var = null;
                int i3 = 0;
                l46 l46VarA = l46Var6;
                while (true) {
                    boolean z10 = true;
                    while (true) {
                        l46VarA.getClass();
                        if (o06Var2.f0 != null) {
                            ev2.r("Check failed.");
                            return null;
                        }
                        synchronized (o06Var2) {
                            if (o06Var2.h0) {
                                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                            }
                            if (o06Var2.g0 || o06Var2.j0 || o06Var2.i0) {
                                throw new IllegalStateException("Check failed.");
                            }
                        }
                        if (z10) {
                            z95 z95Var2 = o06Var2.U;
                            List list2 = listV;
                            t87 t87Var = z95Var2.B;
                            zp2 zp2Var = (zp2) z06Var.k.V;
                            int i4 = z06Var.g;
                            int i5 = z06Var.h;
                            int i6 = z06Var.f;
                            boolean z11 = z06Var.q;
                            boolean z12 = z95Var2.f;
                            op3 op3Var2 = l46VarA.a;
                            op3Var2.getClass();
                            if (oz3.d(op3Var2.a, "https")) {
                                SSLSocketFactory sSLSocketFactory2 = z06Var.s;
                                HostnameVerifier hostnameVerifier2 = z06Var.n;
                                b61Var = z06Var.j;
                                sSLSocketFactory = sSLSocketFactory2;
                                hostnameVerifier = hostnameVerifier2;
                            } else {
                                sSLSocketFactory = null;
                                hostnameVerifier = null;
                                b61Var = null;
                            }
                            String str2 = op3Var2.d;
                            int i7 = op3Var2.e;
                            cg2 cg2Var = z06Var.m;
                            SocketFactory socketFactory = z06Var.r;
                            sv4 sv4Var = z06Var.o;
                            z95 z95Var3 = z06Var.a.U;
                            list = list2;
                            l46 l46Var7 = l46VarA;
                            d16 d16Var = new d16(t87Var, zp2Var, i4, i5, i6, i4, z11, z12, new m8(str2, i7, cg2Var, socketFactory, sSLSocketFactory, hostnameVerifier, b61Var, sv4Var, z95Var3.r, z95Var3.q, z06Var.p), o06Var2.U.A, o06Var2, l46Var7);
                            l46VarA = l46Var7;
                            z95 z95Var4 = o06Var2.U;
                            o06Var2.c0 = z95Var4.f ? new hy2(d16Var, z95Var4.B) : new o83(d16Var);
                        } else {
                            list = listV;
                        }
                        try {
                            if (o06Var2.l0) {
                                throw new IOException("Canceled");
                            }
                            try {
                            } catch (IOException e15) {
                                boolean zD = d(e15, o06Var2, z06Var, l46VarA);
                                o06Var2.Y.getClass();
                                if (!zD) {
                                    byte[] bArr = l18.a;
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        fv9.a(e15, (Exception) it.next());
                                    }
                                    throw e15;
                                }
                                listV = df1.V(list, e15);
                                o06Var2.f(true);
                                z10 = false;
                            }
                            break;
                        } catch (Throwable th) {
                            th = th;
                            z7 = true;
                        }
                        o06Var2.f(z7);
                        throw th;
                    }
                    v56 v56VarG6 = z06Var.b(l46VarA).g();
                    v56VarG6.a = l46VarA;
                    v56VarG6.k = w56Var != null ? n58.e(w56Var) : null;
                    w56 w56VarA3 = v56VarG6.a();
                    fw2 fw2Var3 = o06Var2.f0;
                    l46VarA = a(w56VarA3, fw2Var3, z06Var);
                    try {
                        if (l46VarA == null) {
                            if (fw2Var3 != null && fw2Var3.d) {
                                if (o06Var2.e0) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                o06Var2.e0 = true;
                                o06Var2.Z.i();
                            }
                            o06Var2.Y.getClass();
                            z8 = false;
                        } else {
                            p46 p46Var3 = l46VarA.d;
                            if (p46Var3 == null || !(p46Var3 instanceof v17)) {
                                l18.b(w56VarA3.a0);
                                int i8 = i3 + 1;
                                fv2 fv2Var = o06Var2.Y;
                                if (i8 > 20) {
                                    fv2Var.getClass();
                                    throw new ProtocolException("Too many follow-up requests: " + i8);
                                }
                                fv2Var.getClass();
                                o06Var2.f(true);
                                w56Var = w56VarA3;
                                listV = list;
                                i3 = i8;
                            } else {
                                o06Var2.Y.getClass();
                                z8 = false;
                            }
                        }
                        o06Var2.f(z8);
                        return w56VarA3;
                    } catch (Throwable th2) {
                        th = th2;
                        z7 = false;
                    }
                }
                break;
        }
    }
}
