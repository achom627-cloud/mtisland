package defpackage;

import android.webkit.MimeTypeMap;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g35 implements cz2 {
    public final String a;
    public final sd5 b;
    public final m74 c;
    public final g77 d;
    public final m74 e;
    public final ov3 f;
    public final m74 g;

    public g35(String str, sd5 sd5Var, g77 g77Var, g77 g77Var2, g77 g77Var3, ov3 ov3Var, g77 g77Var4) {
        this.a = str;
        this.b = sd5Var;
        this.c = g77Var;
        this.d = g77Var2;
        this.e = g77Var3;
        this.f = ov3Var;
        this.g = g77Var4;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x0128 A[Catch: Exception -> 0x00ea, TryCatch #1 {Exception -> 0x00ea, blocks: (B:60:0x0122, B:62:0x0128, B:41:0x00a3, B:43:0x00aa, B:45:0x00b8, B:54:0x00ee, B:56:0x00fa, B:48:0x00ce, B:50:0x00d8, B:66:0x0148, B:67:0x014f), top: B:93:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0145  */
    /* JADX WARN: Code duplicated, block: B:80:0x0191 A[Catch: Exception -> 0x0043, TryCatch #4 {Exception -> 0x0043, blocks: (B:15:0x003e, B:83:0x01b1, B:22:0x0052, B:78:0x018d, B:80:0x0191, B:68:0x0150, B:70:0x0156, B:73:0x0165, B:74:0x016a, B:75:0x016b), top: B:96:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ae, code lost:
    
        if (r0 == r12) goto L82;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(defpackage.g35 r18, defpackage.rp1 r19) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g35.b(g35, rp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(g35 g35Var, ox6 ox6Var, sp1 sp1Var) {
        e35 e35Var;
        c90 c90Var;
        g35Var.getClass();
        if (sp1Var instanceof e35) {
            e35Var = (e35) sp1Var;
            int i = e35Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                e35Var.a0 = i - Integer.MIN_VALUE;
            } else {
                e35Var = new e35(g35Var, sp1Var);
            }
        } else {
            e35Var = new e35(g35Var, sp1Var);
        }
        Object obj = e35Var.Y;
        int i2 = e35Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            c90 c90Var2 = new c90();
            e35Var.X = c90Var2;
            e35Var.a0 = 1;
            ox6Var.U.c0(c90Var2);
            mm7 mm7Var = mm7.a;
            hr1 hr1Var = hr1.U;
            if (mm7Var == hr1Var) {
                return hr1Var;
            }
            c90Var = c90Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c90Var = e35Var.X;
            fy9.e(obj);
        }
        return new mx6(c90Var, g35Var.e(), null);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0240 A[Catch: Exception -> 0x0040, TryCatch #9 {Exception -> 0x0040, blocks: (B:13:0x003b, B:111:0x021a, B:118:0x0225, B:119:0x022f, B:121:0x023d, B:123:0x0240, B:127:0x024a, B:128:0x024b, B:120:0x0230), top: B:163:0x003b, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0247  */
    /* JADX WARN: Code duplicated, block: B:143:0x0268  */
    /* JADX WARN: Code duplicated, block: B:156:0x0230 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0262 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0258 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [o83] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [o83] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [o83] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32, types: [o83] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    public static final Object d(g35 g35Var, r06 r06Var, k35 k35Var, k35 k35Var2, sp1 sp1Var) throws Exception {
        f35 f35Var;
        k35 k35Var3;
        ?? o83Var;
        ?? r1;
        ?? th;
        ?? th2;
        ?? r2;
        j30 j30VarH;
        ox6 ox6Var;
        ox6 ox6Var2;
        j30 j30Var;
        se2 se2Var;
        qe2 qe2VarM;
        r06 r06Var2 = r06Var;
        k35 k35Var4 = k35Var2;
        g35Var.getClass();
        if (sp1Var instanceof f35) {
            f35Var = (f35) sp1Var;
            int i = f35Var.d0;
            if ((i & Integer.MIN_VALUE) != 0) {
                f35Var.d0 = i - Integer.MIN_VALUE;
            } else {
                f35Var = new f35(g35Var, sp1Var);
            }
        } else {
            f35Var = new f35(g35Var, sp1Var);
        }
        Object sc0Var = f35Var.b0;
        hr1 hr1Var = hr1.U;
        int i2 = f35Var.d0;
        r06 r06Var3 = null;
        if (i2 == 0) {
            fy9.e(sc0Var);
            if (!g35Var.b.h.V) {
                if (r06Var2 == null) {
                    return null;
                }
                try {
                    kq5.x(r06Var2);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
                return null;
            }
            tc0 tc0Var = (tc0) g35Var.e.getValue();
            f35Var.X = r06Var2;
            f35Var.Y = k35Var4;
            f35Var.d0 = 1;
            ((z82) tc0Var).getClass();
            int i3 = k35Var4.a;
            if (i3 != 304 || k35Var == null) {
                sc0Var = ((200 > i3 || i3 >= 300) && !z82.b.contains(new Integer(i3))) ? sc0.b : new sc0(k35Var4);
            } else {
                h35 h35Var = k35Var.d;
                h35 h35Var2 = k35Var4.d;
                h35Var.getClass();
                Map map = h35Var.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), df1.o0((Collection) entry.getValue()));
                }
                for (Map.Entry entry2 : h35Var2.a.entrySet()) {
                    String str = (String) entry2.getKey();
                    List list = (List) entry2.getValue();
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    linkedHashMap.put(lowerCase, df1.o0(list));
                }
                sc0Var = new sc0(new k35(k35Var4.a, k35Var4.b, k35Var4.c, new h35(xl4.j(linkedHashMap)), null, k35Var4.f));
            }
            if (sc0Var == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r1 = f35Var.a0;
                k35Var3 = f35Var.Z;
                k35Var4 = f35Var.Y;
                try {
                    fy9.e(sc0Var);
                    r2 = r1;
                    r1 = r2;
                    j30Var = (j30) r1.U;
                    se2Var = (se2) j30Var.e;
                    synchronized (se2Var.b0) {
                        j30Var.d(true);
                        qe2VarM = se2Var.m(((pe2) j30Var.c).a);
                    }
                    return qe2VarM != null ? new r06(qe2VarM) : r06Var3;
                } catch (Exception e2) {
                    e = e2;
                    try {
                        ((j30) r1.U).d(false);
                    } catch (Exception unused2) {
                    }
                    ox6Var = k35Var4.e;
                    if (ox6Var != null) {
                        try {
                            kq5.x(ox6Var);
                        } catch (RuntimeException e3) {
                            throw e3;
                        } catch (Exception unused3) {
                        }
                    }
                    ox6Var2 = k35Var3.e;
                    if (ox6Var2 != null) {
                        throw e;
                    }
                    try {
                        kq5.x(ox6Var2);
                        throw e;
                    } catch (RuntimeException e4) {
                        throw e4;
                    } catch (Exception unused4) {
                        throw e;
                    }
                }
            }
            k35 k35Var5 = f35Var.Y;
            r06 r06Var4 = f35Var.X;
            fy9.e(sc0Var);
            k35Var4 = k35Var5;
            r06Var2 = r06Var4;
            r06Var3 = null;
        }
        k35Var3 = ((sc0) sc0Var).a;
        if (k35Var3 == null) {
            return r06Var3;
        }
        if (r06Var2 != null) {
            qe2 qe2Var = r06Var2.U;
            se2 se2Var2 = qe2Var.W;
            synchronized (se2Var2.b0) {
                qe2Var.close();
                j30VarH = se2Var2.h(qe2Var.U.a);
            }
            if (j30VarH != null) {
                o83Var = new o83(j30VarH);
            } else {
                o83Var = r06Var3;
            }
        } else {
            s06 s06Var = (s06) g35Var.d.getValue();
            if (s06Var == null) {
                o83Var = r06Var3;
            } else {
                String str2 = g35Var.b.e;
                if (str2 == null) {
                    str2 = g35Var.a;
                }
                se2 se2Var3 = s06Var.b;
                ic0 ic0Var = ic0.X;
                j30 j30VarH2 = se2Var3.h(cn2.u(str2).c("SHA-256").e());
                if (j30VarH2 != null) {
                    o83Var = new o83(j30VarH2);
                } else {
                    o83Var = r06Var3;
                }
            }
        }
        if (o83Var == 0) {
            return r06Var3;
        }
        try {
            ft6 ft6VarR = g35Var.e().R(((j30) o83Var.U).f(0), false);
            ft6VarR.getClass();
            i06 i06Var = new i06(ft6VarR);
            try {
                m8a.d(k35Var3, i06Var);
                try {
                    i06Var.close();
                    th = r06Var3;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                try {
                    i06Var.close();
                } catch (Throwable th5) {
                    fv9.a(th4, th5);
                }
                th = th4;
            }
            if (th != 0) {
                throw th;
            }
            ox6 ox6Var3 = k35Var3.e;
            if (ox6Var3 != null) {
                tz2 tz2VarE = g35Var.e();
                aj5 aj5VarF = ((j30) o83Var.U).f(1);
                r06Var3 = r06Var3;
                f35Var.X = r06Var3;
                f35Var.Y = k35Var4;
                f35Var.Z = k35Var3;
                f35Var.a0 = o83Var;
                f35Var.d0 = 2;
                s90 s90Var = ox6Var3.U;
                ft6 ft6VarR2 = tz2VarE.R(aj5VarF, false);
                ft6VarR2.getClass();
                i06 i06Var2 = new i06(ft6VarR2);
                try {
                    new Long(s90Var.c0(i06Var2));
                    try {
                        i06Var2.close();
                        th2 = r06Var3;
                    } catch (Throwable th6) {
                        th2 = th6;
                    }
                } catch (Throwable th7) {
                    try {
                        i06Var2.close();
                    } catch (Throwable th8) {
                        fv9.a(th7, th8);
                    }
                    th2 = th7;
                }
                if (th2 != 0) {
                    throw th2;
                }
                mm7 mm7Var = mm7.a;
                if (mm7Var == hr1Var) {
                    return hr1Var;
                }
                r2 = o83Var;
                sc0Var = mm7Var;
                r1 = r2;
            } else {
                r06Var3 = r06Var3;
                r1 = o83Var;
            }
            j30Var = (j30) r1.U;
            se2Var = (se2) j30Var.e;
            synchronized (se2Var.b0) {
                j30Var.d(true);
                qe2VarM = se2Var.m(((pe2) j30Var.c).a);
                if (qe2VarM != null) {
                }
            }
        } catch (Exception e5) {
            e = e5;
            r1 = o83Var;
            ((j30) r1.U).d(false);
            ox6Var = k35Var4.e;
            if (ox6Var != null) {
                kq5.x(ox6Var);
            }
            ox6Var2 = k35Var3.e;
            if (ox6Var2 != null) {
                throw e;
            }
            kq5.x(ox6Var2);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    public static String f(String str, String str2) {
        String mimeTypeFromExtension;
        if (str2 == null || y27.t(str2, "text/plain", false)) {
            if (r27.G(str)) {
                mimeTypeFromExtension = null;
            } else {
                String strW = r27.W(r27.W(str, '#'), '?');
                String strU = r27.U('.', r27.U('/', strW, strW), "");
                if (r27.G(strU)) {
                    mimeTypeFromExtension = null;
                } else {
                    String lowerCase = strU.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    mimeTypeFromExtension = (String) sr4.a.get(lowerCase);
                    if (mimeTypeFromExtension == null) {
                        mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                    }
                }
            }
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        if (str2 != null) {
            return r27.V(str2, ';');
        }
        return null;
    }

    public static void h(k35 k35Var) {
        int i = k35Var.a;
        if ((200 > i || i >= 300) && i != 304) {
            throw new ii1(kq5.n("HTTP ", i));
        }
    }

    @Override // defpackage.cz2
    public final Object a(fs2 fs2Var) {
        bm7 bm7Var = (bm7) this.g.getValue();
        String str = this.b.e;
        bm7Var.getClass();
        return b(this, fs2Var);
    }

    public final tz2 e() {
        tz2 tz2Var;
        s06 s06Var = (s06) this.d.getValue();
        return (s06Var == null || (tz2Var = s06Var.a) == null) ? this.b.f : tz2Var;
    }

    public final j35 g() {
        yx2 yx2Var = dt3.b;
        sd5 sd5Var = this.b;
        h35 h35Var = (h35) gx9.c(sd5Var, yx2Var);
        h35Var.getClass();
        qv3 qv3Var = new qv3(h35Var);
        qc0 qc0Var = sd5Var.h;
        boolean z = qc0Var.U;
        boolean z2 = sd5Var.i.U && ((wm1) this.f.U).a();
        if (!z2 && z) {
            qv3Var.c("only-if-cached, max-stale=2147483647");
        } else if (!z2 || z) {
            if (!z2 && !z) {
                qv3Var.c("no-cache, only-if-cached");
            }
        } else if (qc0Var.V) {
            qv3Var.c("no-cache");
        } else {
            qv3Var.c("no-cache, no-store");
        }
        String str = (String) gx9.c(sd5Var, dt3.a);
        h35 h35Var2 = new h35(xl4.j(qv3Var.a));
        if (gx9.c(sd5Var, dt3.c) == null) {
            return new j35(this.a, str, h35Var2, sd5Var.j);
        }
        e83.s();
        return null;
    }

    public final jz2 i(r06 r06Var) {
        qe2 qe2Var = r06Var.U;
        if (qe2Var.V) {
            ev2.r("snapshot is closed");
            return null;
        }
        aj5 aj5Var = (aj5) qe2Var.U.c.get(1);
        tz2 tz2VarE = e();
        String str = this.b.e;
        if (str == null) {
            str = this.a;
        }
        return i5a.b(aj5Var, tz2VarE, str, r06Var, 16);
    }

    public final k35 j(r06 r06Var) throws Throwable {
        Throwable th;
        k35 k35VarC;
        try {
            tz2 tz2VarE = e();
            qe2 qe2Var = r06Var.U;
            if (qe2Var.V) {
                throw new IllegalStateException("snapshot is closed");
            }
            k06 k06VarH = f79.h(tz2VarE.T((aj5) qe2Var.U.c.get(0)));
            try {
                k35VarC = m8a.c(k06VarH);
                try {
                    k06VarH.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    k06VarH.close();
                } catch (Throwable th4) {
                    fv9.a(th3, th4);
                }
                th = th3;
                k35VarC = null;
            }
            if (th == null) {
                return k35VarC;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }
}
