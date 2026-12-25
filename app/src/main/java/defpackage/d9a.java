package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d9a {
    public static final void a(final boolean z, final float f, final float f2, final k21 k21Var, final jd0 jd0Var, x83 x83Var, final z83 z83Var, final x83 x83Var2, ra3 ra3Var, final int i) {
        int i2;
        Object g66Var;
        String str;
        String str2;
        int i3;
        final x83 x83Var3 = x83Var;
        ra3 ra3Var2 = ra3Var;
        k21Var.getClass();
        long j = k21Var.Y;
        boolean z2 = k21Var.c0;
        boolean z3 = k21Var.a0;
        String str3 = jd0Var.a;
        boolean z4 = jd0Var.f;
        String str4 = jd0Var.c;
        x83Var3.getClass();
        z83Var.getClass();
        x83Var2.getClass();
        ra3Var2.c0(-198431528);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.c(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.c(f2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? ra3Var2.f(k21Var) : ra3Var2.h(k21Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? ra3Var2.f(jd0Var) : ra3Var2.h(jd0Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var2.h(x83Var3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var2.h(z83Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= ra3Var2.h(x83Var2) ? 8388608 : 4194304;
        }
        int i4 = i2;
        if (ra3Var2.R(i4 & 1, (i4 & 4793491) != 4793490)) {
            pg1 pg1Var = (pg1) ra3Var2.j(xq7.a);
            boolean zE = ra3Var2.e(k21Var.Z) | ra3Var2.g(z3);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zE || objO == lo8Var) {
                objO = pg1Var.b(Boolean.valueOf(z3), Long.valueOf(k21Var.Z));
                ra3Var2.k0(objO);
            }
            if1 if1Var = (if1) objO;
            boolean zE2 = ra3Var2.e(k21Var.b0) | ra3Var2.g(z2);
            Object objO2 = ra3Var2.O();
            if (zE2 || objO2 == lo8Var) {
                objO2 = pg1Var.b(Boolean.valueOf(z2), Long.valueOf(k21Var.b0));
                ra3Var2.k0(objO2);
            }
            if1 if1Var2 = (if1) objO2;
            boolean zE3 = ((i4 & 14) == 4) | ra3Var2.e(j);
            Object objO3 = ra3Var2.O();
            if (zE3 || objO3 == lo8Var) {
                objO3 = j33.b(pg1Var.f(Long.valueOf(j)).b(z), ra3Var2);
            }
            qz6 qz6VarB = at6.b(((ef1) objO3).a, null, null, ra3Var2, 0, 14);
            qz6 qz6VarB2 = at6.b(if1Var.b(z), null, null, ra3Var, 0, 14);
            qz6 qz6VarB3 = at6.b(if1Var.c(z), null, null, ra3Var, 0, 14);
            qz6 qz6VarB4 = at6.b(if1Var2.b(z), null, null, ra3Var, 0, 14);
            qz6 qz6VarB5 = at6.b(if1Var2.c(z), null, null, ra3Var, 0, 14);
            boolean zD = ra3Var.d(k21Var.c.ordinal()) | ra3Var.e(k21Var.J0);
            Object objO4 = ra3Var.O();
            if (zD || objO4 == lo8Var) {
                dm1 dm1VarH = ym1.h(k21Var);
                objO4 = Integer.valueOf(dm1VarH.c == iu0.Z ? dm1VarH.e : 15);
                ra3Var.k0(objO4);
            }
            int iIntValue = ((Number) objO4).intValue();
            Context context = (Context) ra3Var.j(id.b);
            boolean zF = ra3Var.f(str4) | ra3Var.g(z4);
            Object objO5 = ra3Var.O();
            if (zF || objO5 == lo8Var) {
                if (z4 || str4.length() == 0) {
                    objO5 = null;
                } else {
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        g66Var = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str4, 0)).toString();
                    } catch (Throwable th) {
                        g66Var = new g66(th);
                    }
                    if (g66Var instanceof g66) {
                        g66Var = null;
                    }
                    objO5 = (String) g66Var;
                }
                ra3Var.k0(objO5);
            }
            String str5 = (String) objO5;
            if (z4) {
                str = str3;
            } else {
                str = str3.length() > 0 ? str5 : null;
            }
            if (z4) {
                str2 = null;
            } else {
                if (str3.length() != 0) {
                    str5 = str3;
                } else if (str5 == null) {
                    str5 = "";
                }
                str2 = str5;
            }
            lu4 lu4VarC = nt6.c(nt6.p(ze9.m(iu4.b, 0.0f, f, 0.0f, 0.0f, 13), 3), 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            boolean zF2 = ra3Var.f(str4) | ra3Var.e(jd0Var.b) | ra3Var.f(jd0Var.d);
            Object objO6 = ra3Var.O();
            if (zF2 || objO6 == lo8Var) {
                objO6 = new tc1(td1.U, jd0Var.b, jd0Var.c, jd0Var.d, kr2.U, false);
                ra3Var.k0(objO6);
            }
            tc1 tc1Var = (tc1) objO6;
            ui4 ui4VarF = r48.f(((ef1) qz6VarB.getValue()).a, ra3Var);
            oy4 oy4VarF = kw9.f(iIntValue, ra3Var, 0);
            String str6 = str;
            x83 x83VarB = g9a.b((ji4) oy4VarF.getValue(), 0.0f, null, ra3Var, 0, 6);
            long j2 = ((ef1) qz6VarB.getValue()).a;
            int i5 = k21Var.j0;
            int i6 = i4 & 29360128;
            boolean z5 = ((i4 & 458752) == 131072) | (i6 == 8388608);
            Object objO7 = ra3Var.O();
            if (z5 || objO7 == lo8Var) {
                x83Var3 = x83Var;
                i3 = 0;
                objO7 = new ld0(x83Var3, x83Var2, 0);
                ra3Var.k0(objO7);
            } else {
                x83Var3 = x83Var;
                i3 = 0;
            }
            int i7 = 57344 & (i4 << 6);
            iw9.a(tc1Var, j2, str6, i5, f2, (x83) objO7, str2, i29.c(380277261, new md0(x83VarB, ui4VarF, oy4VarF, i3), ra3Var), ra3Var, 12582920 | i7, 0);
            fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
            List list = jd0Var.e;
            long j3 = ((ef1) qz6VarB2.getValue()).a;
            long j4 = ((ef1) qz6VarB3.getValue()).a;
            long j5 = ((ef1) qz6VarB4.getValue()).a;
            long j6 = ((ef1) qz6VarB5.getValue()).a;
            long j7 = fg1Var.a;
            r59.a(false, null, list, new b75(j3, j4, j5, j6, j7, ef1.b(0.5f, j7), ef1.b(0.5f, fg1Var.a), k21Var.W0, k21Var.j0), f2, z83Var, x83Var2, ra3Var, 54 | i7 | (i4 & 3670016) | i6);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: nd0
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    d9a.a(z, f, f2, k21Var, jd0Var, x83Var3, z83Var, x83Var2, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0130  */
    /* JADX WARN: Code duplicated, block: B:58:0x013a  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public static final void b(k21 k21Var, boolean z, ra3 ra3Var, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        boolean z4;
        m16 m16VarT;
        boolean z5;
        qx0 qx0Var;
        Object obj;
        oy4 oy4VarC;
        jd0 jd0Var;
        boolean z6;
        boolean zF;
        Object erVar;
        boolean zH;
        Object objO;
        boolean zH2;
        Object objO2;
        boolean zH3;
        Object objO3;
        k21Var.getClass();
        ra3Var.c0(437698476);
        int i4 = i | (ra3Var.h(k21Var) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i4 |= ra3Var.g(z2) ? 32 : 16;
            }
            i3 = 1;
            if ((i4 & 19) != 18) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i4 & 1, z3)) {
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                qx0Var = (qx0) ra3Var.j(xq7.b);
                ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
                obj = (Context) ra3Var.j(id.b);
                int i6 = i4;
                boolean zD = j89.d(ra3Var);
                oy4VarC = a5a.c(qx0Var.F, ra3Var);
                jd0Var = (jd0) oy4VarC.getValue();
                if (jd0Var == null) {
                    jd0Var = new jd0("", 0L, "", null, kr2.U, true);
                }
                if (oy4VarC.getValue() == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z6);
                zF = ra3Var.f(oy4VarC) | ((i6 & 112) == 32) | ra3Var.h(qx0Var);
                Object objO4 = ra3Var.O();
                lo8 lo8Var = wk1.a;
                if (!zF || objO4 == lo8Var) {
                    erVar = new er(oy4VarC, z5, qx0Var, null, 1);
                    ra3Var.k0(erVar);
                } else {
                    erVar = objO4;
                }
                f79.c((n93) erVar, ra3Var, boolValueOf);
                float f = ed0Var.r;
                float f2 = ed0Var.s;
                zH = ra3Var.h(jd0Var) | ra3Var.h(obj) | ra3Var.h(qx0Var);
                objO = ra3Var.O();
                if (zH || objO == lo8Var) {
                    objO = new e5(6, jd0Var, obj, qx0Var);
                    ra3Var.k0(objO);
                }
                x83 x83Var = (x83) objO;
                zH2 = ra3Var.h(qx0Var);
                objO2 = ra3Var.O();
                if (zH2 || objO2 == lo8Var) {
                    objO2 = new zq(qx0Var, i3);
                    ra3Var.k0(objO2);
                }
                z83 z83Var = (z83) objO2;
                zH3 = ra3Var.h(qx0Var);
                objO3 = ra3Var.O();
                if (zH3 || objO3 == lo8Var) {
                    objO3 = new oz(qx0Var, i3);
                    ra3Var.k0(objO3);
                }
                g77 g77Var = k21.h1;
                a(zD, f, f2, k21Var, jd0Var, x83Var, z83Var, (x83) objO3, ra3Var, ((i6 << 9) & 7168) | 36864);
                z4 = z5;
            } else {
                ra3Var.U();
                z4 = z2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new kd0(k21Var, z4, i, i2, 0);
            }
        }
        i4 |= 48;
        z2 = z;
        i3 = 1;
        if ((i4 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i4 & 1, z3)) {
            if (i5 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            qx0Var = (qx0) ra3Var.j(xq7.b);
            ed0 ed0Var2 = (ed0) ra3Var.j(xq7.c);
            obj = (Context) ra3Var.j(id.b);
            int i7 = i4;
            boolean zD2 = j89.d(ra3Var);
            oy4VarC = a5a.c(qx0Var.F, ra3Var);
            jd0Var = (jd0) oy4VarC.getValue();
            if (jd0Var == null) {
                jd0Var = new jd0("", 0L, "", null, kr2.U, true);
            }
            if (oy4VarC.getValue() == null) {
                z6 = true;
            } else {
                z6 = false;
            }
            Boolean boolValueOf2 = Boolean.valueOf(z6);
            zF = ra3Var.f(oy4VarC) | ((i7 & 112) == 32) | ra3Var.h(qx0Var);
            Object objO5 = ra3Var.O();
            lo8 lo8Var2 = wk1.a;
            if (zF) {
                erVar = new er(oy4VarC, z5, qx0Var, null, 1);
                ra3Var.k0(erVar);
            } else {
                erVar = new er(oy4VarC, z5, qx0Var, null, 1);
                ra3Var.k0(erVar);
            }
            f79.c((n93) erVar, ra3Var, boolValueOf2);
            float f3 = ed0Var2.r;
            float f4 = ed0Var2.s;
            zH = ra3Var.h(jd0Var) | ra3Var.h(obj) | ra3Var.h(qx0Var);
            objO = ra3Var.O();
            if (zH) {
                objO = new e5(6, jd0Var, obj, qx0Var);
                ra3Var.k0(objO);
            } else {
                objO = new e5(6, jd0Var, obj, qx0Var);
                ra3Var.k0(objO);
            }
            x83 x83Var2 = (x83) objO;
            zH2 = ra3Var.h(qx0Var);
            objO2 = ra3Var.O();
            if (zH2) {
                objO2 = new zq(qx0Var, i3);
                ra3Var.k0(objO2);
            } else {
                objO2 = new zq(qx0Var, i3);
                ra3Var.k0(objO2);
            }
            z83 z83Var2 = (z83) objO2;
            zH3 = ra3Var.h(qx0Var);
            objO3 = ra3Var.O();
            if (zH3) {
                objO3 = new oz(qx0Var, i3);
                ra3Var.k0(objO3);
            } else {
                objO3 = new oz(qx0Var, i3);
                ra3Var.k0(objO3);
            }
            g77 g77Var2 = k21.h1;
            a(zD2, f3, f4, k21Var, jd0Var, x83Var2, z83Var2, (x83) objO3, ra3Var, ((i7 << 9) & 7168) | 36864);
            z4 = z5;
        } else {
            ra3Var.U();
            z4 = z2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new kd0(k21Var, z4, i, i2, 0);
        }
    }

    public static final void c(s70 s70Var, boolean z, x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        int i2;
        s70Var.getClass();
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var.c0(-657233491);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(s70Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.d(R.string.gesture_test_gesture) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(x83Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(x83Var2) ? 16384 : 8192;
        }
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarG = x79.g(s70Var.a(nt6.q(iu4Var, 3), ro3.c0));
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarG);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, f96VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            int i3 = 7;
            t2a.a(z, x79.f(j33.e(ra3Var, lu4VarD, m7a.Y, 1.0f, false), 0.0f, 0.0f, 16.0f, 7), i29.c(681146603, new kq0(13, x83Var), ra3Var), ra3Var, ((i2 >> 3) & 14) | 3456);
            String strC = p6a.c(R.string.accessibility_save, ra3Var);
            boolean zF = ra3Var.f(strC);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                objO = new bq5(strC, i3);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB = pk6.b(iu4Var, false, (z83) objO);
            boolean z2 = (i2 & 57344) == 16384;
            Object objO2 = ra3Var.O();
            if (z2 || objO2 == obj) {
                objO2 = new v07(4, x83Var2);
                ra3Var.k0(objO2);
            }
            cl8.a(lu4VarB, (x83) objO2, ra3Var, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new u07(s70Var, z, x83Var, x83Var2, i, 1);
        }
    }

    public Object d(int i) {
        cz3 cz3VarI = e().i(i);
        return cz3VarI.c.a().n(Integer.valueOf(i - cz3VarI.a));
    }

    public abstract cf e();

    public Object f(int i) {
        Object objN;
        cz3 cz3VarI = e().i(i);
        int i2 = i - cz3VarI.a;
        z83 key = cz3VarI.c.getKey();
        return (key == null || (objN = key.n(Integer.valueOf(i2))) == null) ? new p92(i) : objN;
    }
}
