package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qd7 {
    static {
        hg1.c(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535);
        hg1.f(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0220  */
    /* JADX WARN: Code duplicated, block: B:105:0x0340  */
    /* JADX WARN: Code duplicated, block: B:108:0x034f  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:71:0x0100  */
    /* JADX WARN: Code duplicated, block: B:74:0x010f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0112  */
    /* JADX WARN: Code duplicated, block: B:77:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0118  */
    /* JADX WARN: Code duplicated, block: B:81:0x012b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0137  */
    /* JADX WARN: Code duplicated, block: B:83:0x0143  */
    /* JADX WARN: Code duplicated, block: B:87:0x016d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0188  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01de  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:99:0x0208  */
    public static final void a(int i, int i2, Window window, boolean z, boolean z2, final ij1 ij1Var, ra3 ra3Var, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        Window window2;
        int i8;
        boolean z3;
        boolean z4;
        final int i9;
        final boolean z5;
        final boolean z6;
        final int i10;
        final Window window3;
        m16 m16VarT;
        int i11;
        boolean z7;
        Context context;
        Context context2;
        boolean zF;
        Object objO;
        lo8 lo8Var;
        Object objO2;
        boolean z8;
        Object objO3;
        boolean z9;
        boolean zD;
        Configuration configuration;
        dc2 dc2Var;
        boolean zC;
        Object objO4;
        fg1 fg1VarB;
        boolean zH;
        Object objO5;
        ra3Var.c0(917085068);
        int i12 = i4 & 1;
        if (i12 != 0) {
            i5 = i3 | 6;
        } else {
            i5 = (ra3Var.d(i) ? 4 : 2) | i3;
        }
        int i13 = i4 & 2;
        if (i13 != 0) {
            i7 = i5 | 48;
            i6 = i2;
        } else {
            i6 = i2;
            i7 = i5 | (ra3Var.d(i6) ? 32 : 16);
        }
        int i14 = i4 & 4;
        if (i14 != 0) {
            i8 = i7 | 384;
            window2 = window;
        } else {
            window2 = window;
            i8 = i7 | (ra3Var.h(window2) ? 256 : 128);
        }
        int i15 = i8 | 3072;
        int i16 = i4 & 16;
        if (i16 == 0) {
            if ((i3 & 24576) == 0) {
                z3 = z2;
                i15 |= ra3Var.g(z3) ? 16384 : 8192;
            }
            if ((74899 & i15) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (ra3Var.R(i15 & 1, z4)) {
                if (i12 != 0) {
                    i11 = 0;
                } else {
                    i11 = i;
                }
                if (i13 != 0) {
                    i6 = 0;
                }
                if (i14 != 0) {
                    window2 = null;
                }
                if (i16 != 0) {
                    z7 = true;
                } else {
                    z7 = z3;
                }
                i07 i07Var = id.b;
                context = (Context) ra3Var.j(i07Var);
                i07 i07Var2 = xq7.a;
                context2 = (Context) ra3Var.j(i07Var);
                ql1 ql1Var = id.a;
                zF = ra3Var.f((Configuration) ra3Var.j(ql1Var));
                objO = ra3Var.O();
                lo8Var = wk1.a;
                if (zF || objO == lo8Var) {
                    Context applicationContext = context2.getApplicationContext();
                    applicationContext.getClass();
                    objO = new sd6(applicationContext);
                    ra3Var.k0(objO);
                }
                sd6 sd6Var = (sd6) objO;
                objO2 = ra3Var.O();
                if (objO2 == lo8Var) {
                    objO2 = new dk5();
                    ra3Var.k0(objO2);
                }
                dk5 dk5Var = (dk5) objO2;
                int i17 = i15 >> 9;
                context.getClass();
                z8 = (((i17 & 112) ^ 48) <= 32 && ra3Var.g(z7)) || (i17 & 48) == 32;
                objO3 = ra3Var.O();
                if (z8 || objO3 == lo8Var) {
                    objO3 = new dt7(context, z7);
                    ra3Var.k0(objO3);
                }
                dt7 dt7Var = (dt7) objO3;
                if (i11 == 3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (i11 != 0) {
                    ra3Var.a0(850476545);
                    zD = j89.d(ra3Var);
                    ra3Var.p(false);
                } else if (i11 != 1) {
                    ra3Var.a0(595004580);
                    ra3Var.p(false);
                    zD = false;
                } else if (i11 != 2 || i11 == 3) {
                    ra3Var.a0(595026367);
                    ra3Var.p(false);
                    zD = true;
                } else {
                    ra3Var.a0(850479041);
                    zD = j89.d(ra3Var);
                    ra3Var.p(false);
                }
                configuration = (Configuration) ra3Var.j(ql1Var);
                dc2Var = (dc2) ra3Var.j(ol1.h);
                zC = ra3Var.c(configuration.fontScale);
                objO4 = ra3Var.O();
                if (zC || objO4 == lo8Var) {
                    objO4 = new fc2(dc2Var.b(), Math.min(configuration.fontScale, 1.4f));
                    ra3Var.k0(objO4);
                }
                dc2 dc2Var2 = (dc2) objO4;
                if (z9) {
                    fg1 fg1VarA = sh9.a(context);
                    long j = ef1.b;
                    fg1VarB = fg1.a(fg1VarA, 0L, j, j, 0L, hw4.h(fg1VarA.r, j, 0.3f), 0L, 0L, hw4.h(fg1VarA.D, j, 0.35f), j, j, hw4.h(fg1VarA.G, j, 0.2f), hw4.h(fg1VarA.H, j, 0.3f), hw4.h(fg1VarA.I, j, 0.6f), j, 536698879, 65520);
                } else if (zD) {
                    fg1VarB = sh9.a(context);
                } else {
                    fg1VarB = sh9.b(context);
                }
                ft1.V.getClass();
                ft1 ft1VarE = fa6.e(i6);
                if (window2 != null) {
                    ra3Var.a0(850503561);
                    Boolean boolValueOf = Boolean.valueOf(zD);
                    zH = ra3Var.h(window2) | ra3Var.g(zD);
                    objO5 = ra3Var.O();
                    if (zH || objO5 == lo8Var) {
                        objO5 = new o5(window2, zD, null, 15);
                        ra3Var.k0(objO5);
                    }
                    f79.c((n93) objO5, ra3Var, boolValueOf);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(596203510);
                    ra3Var.p(false);
                }
                boolean z10 = zD;
                fg1 fg1Var = fg1VarB;
                ev4 ev4Var = ev4.a;
                ft1VarE.getClass();
                n53 n53Var = ft1VarE.U;
                n63 n63Var = n63.a0;
                hd7 hd7Var = new hd7(0L, jaa.f(16), n63Var, n53Var, 0L, 0, jaa.f(20), new om5(), 66307, 9830361);
                n63 n63Var2 = n63.b0;
                jn4.a(fg1Var, ev4Var, null, new ck7(new hd7(0L, jaa.f(28), n63Var, n53Var, 0L, 0, jaa.e(30.0d), null, 0, 16646105), new hd7(0L, jaa.f(24), n63Var, n53Var, 0L, 0, jaa.e(32.0d), null, 0, 16646105), new hd7(0L, jaa.f(18), n63Var2, n53Var, 0L, 0, jaa.f(22), null, 0, 16646105), new hd7(0L, jaa.f(14), n63Var2, n53Var, jaa.f(0), 0, jaa.f(16), new om5(), 0, 16121689), hd7Var, new hd7(0L, jaa.f(16), n63Var2, n53Var, 0L, 0, jaa.f(20), null, 0, 16646105), new hd7(0L, jaa.f(14), n63Var2, n53Var, jaa.f(0), 0, jaa.f(18), null, 0, 16645977), new hd7(0L, jaa.f(12), n63Var2, n53Var, 0L, 0, jaa.e(16.0d), null, 0, 16646105), new hd7(0L, jaa.f(12), n63Var2, n53Var, 0L, 0, jaa.e(16.0d), null, 0, 16646105), 2319), i29.c(1283003833, new rr6(dc2Var2, sd6Var, dk5Var, dt7Var, z10, z9, ij1Var), ra3Var), ra3Var, 24576, 4);
                z6 = z7;
                z5 = true;
                i9 = i11;
            } else {
                ra3Var.U();
                i9 = i;
                z5 = z;
                z6 = z3;
            }
            i10 = i6;
            window3 = window2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: pd7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        qd7.a(i9, i10, window3, z5, z6, ij1Var, (ra3) obj, hv9.j(i3 | 1), i4);
                        return mm7.a;
                    }
                };
            }
        }
        i15 = i8 | 27648;
        z3 = z2;
        if ((74899 & i15) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (ra3Var.R(i15 & 1, z4)) {
            if (i12 != 0) {
                i11 = 0;
            } else {
                i11 = i;
            }
            if (i13 != 0) {
                i6 = 0;
            }
            if (i14 != 0) {
                window2 = null;
            }
            if (i16 != 0) {
                z7 = true;
            } else {
                z7 = z3;
            }
            i07 i07Var3 = id.b;
            context = (Context) ra3Var.j(i07Var3);
            i07 i07Var4 = xq7.a;
            context2 = (Context) ra3Var.j(i07Var3);
            ql1 ql1Var2 = id.a;
            zF = ra3Var.f((Configuration) ra3Var.j(ql1Var2));
            objO = ra3Var.O();
            lo8Var = wk1.a;
            if (zF) {
                Context applicationContext2 = context2.getApplicationContext();
                applicationContext2.getClass();
                objO = new sd6(applicationContext2);
                ra3Var.k0(objO);
            } else {
                Context applicationContext3 = context2.getApplicationContext();
                applicationContext3.getClass();
                objO = new sd6(applicationContext3);
                ra3Var.k0(objO);
            }
            sd6 sd6Var2 = (sd6) objO;
            objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new dk5();
                ra3Var.k0(objO2);
            }
            dk5 dk5Var2 = (dk5) objO2;
            int i18 = i15 >> 9;
            context.getClass();
            if (((i18 & 112) ^ 48) <= 32) {
            }
            objO3 = ra3Var.O();
            if (z8) {
                objO3 = new dt7(context, z7);
                ra3Var.k0(objO3);
            } else {
                objO3 = new dt7(context, z7);
                ra3Var.k0(objO3);
            }
            dt7 dt7Var2 = (dt7) objO3;
            if (i11 == 3) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (i11 != 0) {
                ra3Var.a0(850476545);
                zD = j89.d(ra3Var);
                ra3Var.p(false);
            } else if (i11 != 1) {
                ra3Var.a0(595004580);
                ra3Var.p(false);
                zD = false;
            } else if (i11 != 2) {
                ra3Var.a0(595026367);
                ra3Var.p(false);
                zD = true;
            } else {
                ra3Var.a0(595026367);
                ra3Var.p(false);
                zD = true;
            }
            configuration = (Configuration) ra3Var.j(ql1Var2);
            dc2Var = (dc2) ra3Var.j(ol1.h);
            zC = ra3Var.c(configuration.fontScale);
            objO4 = ra3Var.O();
            if (zC) {
                objO4 = new fc2(dc2Var.b(), Math.min(configuration.fontScale, 1.4f));
                ra3Var.k0(objO4);
            } else {
                objO4 = new fc2(dc2Var.b(), Math.min(configuration.fontScale, 1.4f));
                ra3Var.k0(objO4);
            }
            dc2 dc2Var3 = (dc2) objO4;
            if (z9) {
                fg1 fg1VarA2 = sh9.a(context);
                long j2 = ef1.b;
                fg1VarB = fg1.a(fg1VarA2, 0L, j2, j2, 0L, hw4.h(fg1VarA2.r, j2, 0.3f), 0L, 0L, hw4.h(fg1VarA2.D, j2, 0.35f), j2, j2, hw4.h(fg1VarA2.G, j2, 0.2f), hw4.h(fg1VarA2.H, j2, 0.3f), hw4.h(fg1VarA2.I, j2, 0.6f), j2, 536698879, 65520);
            } else if (zD) {
                fg1VarB = sh9.a(context);
            } else {
                fg1VarB = sh9.b(context);
            }
            ft1.V.getClass();
            ft1 ft1VarE2 = fa6.e(i6);
            if (window2 != null) {
                ra3Var.a0(850503561);
                Boolean boolValueOf2 = Boolean.valueOf(zD);
                zH = ra3Var.h(window2) | ra3Var.g(zD);
                objO5 = ra3Var.O();
                if (zH) {
                    objO5 = new o5(window2, zD, null, 15);
                    ra3Var.k0(objO5);
                } else {
                    objO5 = new o5(window2, zD, null, 15);
                    ra3Var.k0(objO5);
                }
                f79.c((n93) objO5, ra3Var, boolValueOf2);
                ra3Var.p(false);
            } else {
                ra3Var.a0(596203510);
                ra3Var.p(false);
            }
            boolean z11 = zD;
            fg1 fg1Var2 = fg1VarB;
            ev4 ev4Var2 = ev4.a;
            ft1VarE2.getClass();
            n53 n53Var2 = ft1VarE2.U;
            n63 n63Var3 = n63.a0;
            hd7 hd7Var2 = new hd7(0L, jaa.f(16), n63Var3, n53Var2, 0L, 0, jaa.f(20), new om5(), 66307, 9830361);
            n63 n63Var4 = n63.b0;
            jn4.a(fg1Var2, ev4Var2, null, new ck7(new hd7(0L, jaa.f(28), n63Var3, n53Var2, 0L, 0, jaa.e(30.0d), null, 0, 16646105), new hd7(0L, jaa.f(24), n63Var3, n53Var2, 0L, 0, jaa.e(32.0d), null, 0, 16646105), new hd7(0L, jaa.f(18), n63Var4, n53Var2, 0L, 0, jaa.f(22), null, 0, 16646105), new hd7(0L, jaa.f(14), n63Var4, n53Var2, jaa.f(0), 0, jaa.f(16), new om5(), 0, 16121689), hd7Var2, new hd7(0L, jaa.f(16), n63Var4, n53Var2, 0L, 0, jaa.f(20), null, 0, 16646105), new hd7(0L, jaa.f(14), n63Var4, n53Var2, jaa.f(0), 0, jaa.f(18), null, 0, 16645977), new hd7(0L, jaa.f(12), n63Var4, n53Var2, 0L, 0, jaa.e(16.0d), null, 0, 16646105), new hd7(0L, jaa.f(12), n63Var4, n53Var2, 0L, 0, jaa.e(16.0d), null, 0, 16646105), 2319), i29.c(1283003833, new rr6(dc2Var3, sd6Var2, dk5Var2, dt7Var2, z11, z9, ij1Var), ra3Var), ra3Var, 24576, 4);
            z6 = z7;
            z5 = true;
            i9 = i11;
        } else {
            ra3Var.U();
            i9 = i;
            z5 = z;
            z6 = z3;
        }
        i10 = i6;
        window3 = window2;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: pd7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    qd7.a(i9, i10, window3, z5, z6, ij1Var, (ra3) obj, hv9.j(i3 | 1), i4);
                    return mm7.a;
                }
            };
        }
    }
}
