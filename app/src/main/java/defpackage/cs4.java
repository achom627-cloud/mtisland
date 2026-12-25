package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cs4 {
    public static final List a = qz8.l(Float.valueOf(0.35f), Float.valueOf(0.7f), Float.valueOf(0.5f), Float.valueOf(0.8f), Float.valueOf(0.3f));

    public static final void a(er0 er0Var, boolean z, ht0 ht0Var, ra3 ra3Var, int i) {
        int i2;
        boolean z2;
        ra3 ra3Var2 = ra3Var;
        er0Var.getClass();
        ht0Var.getClass();
        ra3Var2.c0(265835510);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var2.f(er0Var) : ra3Var2.h(er0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var2.f(ht0Var) : ra3Var2.h(ht0Var) ? 256 : 128;
        }
        if (ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) ra3Var2.j(id.b);
            pg1 pg1Var = (pg1) ra3Var2.j(xq7.a);
            a01 a01VarB = er0Var.b(context, z, pg1Var);
            iu0 iu0Var = a01VarB.a;
            a01 a01VarC = er0Var.c(context, z, pg1Var);
            List listL = qz8.l(iu0Var, Integer.valueOf(a01VarB.g), a01VarC.a, Integer.valueOf(a01VarC.g));
            final String strO = df1.O(df1.U(listL, qz8.l(Float.valueOf(a01VarB.j), Float.valueOf(a01VarC.j), Boolean.valueOf(a01VarB.e()), Boolean.valueOf(a01VarC.e()))), null, null, null, null, 63);
            Object[] objArr = new Object[0];
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new e04(20);
                ra3Var2.k0(objO);
            }
            final gi5 gi5Var = (gi5) iw9.c(objArr, (x83) objO, ra3Var2, 48);
            Object[] objArr2 = new Object[0];
            boolean zF = ra3Var2.f(strO);
            Object objO2 = ra3Var2.O();
            if (zF || objO2 == lo8Var) {
                objO2 = new k54(strO, 1);
                ra3Var2.k0(objO2);
            }
            final oy4 oy4Var = (oy4) iw9.c(objArr2, (x83) objO2, ra3Var2, 0);
            Object[] objArr3 = new Object[0];
            Object objO3 = ra3Var2.O();
            if (objO3 == lo8Var) {
                objO3 = new e04(21);
                ra3Var2.k0(objO3);
            }
            gi5 gi5Var2 = (gi5) iw9.c(objArr3, (x83) objO3, ra3Var2, 48);
            boolean zEquals = strO.equals((String) oy4Var.getValue());
            final boolean z3 = !zEquals;
            int iA = !zEquals ? gi5Var.a() + 1 : gi5Var.a();
            boolean zG = ra3Var2.g(z3) | ra3Var2.f(oy4Var) | ra3Var2.f(strO) | ra3Var2.f(gi5Var) | ra3Var2.d(iA);
            Object objO4 = ra3Var2.O();
            if (zG || objO4 == lo8Var) {
                final int i3 = iA;
                objO4 = new x83() { // from class: xr4
                    @Override // defpackage.x83
                    public final Object c() {
                        if (z3) {
                            oy4Var.setValue(strO);
                            gi5Var.i(i3);
                        }
                        return mm7.a;
                    }
                };
                ra3Var2.k0(objO4);
            }
            f79.g((x83) objO4, ra3Var2);
            Integer numValueOf = Integer.valueOf(iA);
            boolean zF2 = ra3Var2.f(gi5Var2) | ra3Var2.d(iA);
            Object objO5 = ra3Var2.O();
            if (zF2 || objO5 == lo8Var) {
                objO5 = new yr4(iA, gi5Var2, (rp1) null);
                ra3Var2.k0(objO5);
            }
            f79.c((n93) objO5, ra3Var2, numValueOf);
            hs4 hs4Var = new hs4(iA, gi5Var2.a());
            ra3Var2.Y(2064894135, listL);
            if (er0Var instanceof gr0) {
                ra3Var2.a0(2064893571);
                ju9.b(hs4Var, z, a01VarB, a01VarC, ht0Var, Integer.valueOf(c(ra3Var2)), ra3Var2, (i2 & 112) | ((i2 << 6) & 57344), 0);
                z2 = false;
                ra3Var2.p(false);
            } else if (er0Var instanceof hr0) {
                ra3Var2.a0(2064897996);
                us6 us6Var = ((hr0) er0Var).b;
                a69.a(a01VarB, a01VarC, ht0Var, null, null, us6Var.c, us6Var.h, us6Var.b(), ra3Var, 27648 | (i2 & 896));
                ra3Var2 = ra3Var;
                z2 = false;
                ra3Var2.p(false);
            } else {
                if (!(er0Var instanceof fr0)) {
                    throw j33.c(2064894811, ra3Var2, false);
                }
                ra3Var2.a0(-412293827);
                fr0 fr0Var = (fr0) er0Var;
                k21 k21Var = fr0Var.a;
                int iOrdinal = k21Var.c.ordinal();
                if (iOrdinal != 2) {
                    mm7 mm7Var = mm7.a;
                    if (iOrdinal == 3 || iOrdinal == 4) {
                        ra3Var2.a0(2064928573);
                        Object objO6 = ra3Var2.O();
                        if (objO6 == lo8Var) {
                            objO6 = j33.h(0, ra3Var2);
                        }
                        gi5 gi5Var3 = (gi5) objO6;
                        Object objO7 = ra3Var2.O();
                        if (objO7 == lo8Var) {
                            objO7 = new yr4(gi5Var3, (rp1) null, 2);
                            ra3Var2.k0(objO7);
                        }
                        f79.c((n93) objO7, ra3Var2, mm7Var);
                        hz9.a(a01VarB, a01VarC, ht0Var, ((Number) a.get(gi5Var3.a())).floatValue(), ra3Var2, i2 & 896);
                        z2 = false;
                        ra3Var2.p(false);
                    } else if (iOrdinal == 5) {
                        ra3Var2.a0(2064932542);
                        Object objO8 = ra3Var2.O();
                        if (objO8 == lo8Var) {
                            objO8 = j33.g(0.3f, ra3Var2);
                        }
                        fi5 fi5Var = (fi5) objO8;
                        Object objO9 = ra3Var2.O();
                        if (objO9 == lo8Var) {
                            objO9 = new al2(fi5Var, null, 1);
                            ra3Var2.k0(objO9);
                        }
                        f79.c((n93) objO9, ra3Var2, mm7Var);
                        os9.a(a01VarB, a01VarC, ht0Var, fi5Var.i(), null, null, null, p6a.c(R.string.capsule_demo_chip_text, ra3Var2), r89.b(R.drawable.ic_demo_chip_car, ra3Var2, 0), ra3Var, (i2 & 896) | 136011776, 0);
                        ra3Var2 = ra3Var;
                        ra3Var2.p(false);
                        z2 = false;
                    } else if (iOrdinal == 14) {
                        z2 = false;
                        ra3Var2.a0(2064970811);
                        l25 l25VarD = d(ra3Var2);
                        x39.a(a01VarB, a01VarC, ht0Var, Math.max(l25VarD.a, l25VarD.b), k21Var.g1, ra3Var2, i2 & 896);
                        ra3Var2.p(false);
                    } else if (iOrdinal != 15) {
                        switch (iOrdinal) {
                            case 9:
                                z2 = false;
                                ra3Var2.a0(2064943868);
                                k58.b(hs4Var, a01VarB, a01VarC, ht0Var, c(ra3Var2), ra3Var2, (i2 << 3) & 7168);
                                ra3Var2 = ra3Var2;
                                ra3Var2.p(false);
                                break;
                            case 10:
                                ra3Var2.a0(-411132412);
                                long jF = f(ra3Var2);
                                td1 td1Var = td1.V;
                                int iD = xo8.d(iu0Var, td1Var);
                                boolean zE = ra3Var2.e(jF);
                                Object objO10 = ra3Var2.O();
                                if (zE || objO10 == lo8Var) {
                                    objO10 = ow9.b(jF, d.U);
                                    ra3Var2.k0(objO10);
                                }
                                v85 v85Var = (v85) objO10;
                                boolean zE2 = ra3Var2.e(jF);
                                Object objO11 = ra3Var2.O();
                                if (zE2 || objO11 == lo8Var) {
                                    objO11 = po8.f(jF);
                                    ra3Var2.k0(objO11);
                                }
                                xo8.b(a01VarB, a01VarC, ht0Var, iD, td1Var, jF, false, v85Var, (String) objO11, ra3Var2, 1597440 | (i2 & 896));
                                ra3Var2 = ra3Var2;
                                z2 = false;
                                ra3Var2.p(false);
                                break;
                            case 11:
                                ra3Var2.a0(2064966825);
                                Object objO12 = ra3Var2.O();
                                if (objO12 == lo8Var) {
                                    objO12 = new hi5(52000L);
                                    ra3Var2.k0(objO12);
                                }
                                hi5 hi5Var = (hi5) objO12;
                                Object objO13 = ra3Var2.O();
                                if (objO13 == lo8Var) {
                                    objO13 = new zr4(hi5Var, null, 0);
                                    ra3Var2.k0(objO13);
                                }
                                f79.c((n93) objO13, ra3Var2, mm7Var);
                                w8a.c(hs4Var, a01VarB, a01VarC, ht0Var, hi5Var.i(), fr0Var.d, false, ra3Var, (i2 << 3) & 7168, 64);
                                ra3Var2 = ra3Var;
                                z2 = false;
                                ra3Var2.p(false);
                                break;
                            default:
                                ra3Var2.a0(2064985594);
                                z2 = false;
                                ra3Var2.p(false);
                                break;
                        }
                    } else {
                        z2 = false;
                        ra3Var2.a0(2064978531);
                        iv7.f(a01VarB, a01VarC, ht0Var, f(ra3Var2), iv7.j(ra3Var2), ra3Var2, i2 & 896);
                        ra3Var2.p(false);
                    }
                } else {
                    z2 = false;
                    ra3Var2.a0(2064910219);
                    me9.b(a01VarB, a01VarC, ht0Var, null, true, null, e(ra3Var), a01VarB.b, a01VarC.b, 0, false, (((long) e(ra3Var)) * 210000) / 100, false, fr0Var.c, ra3Var, 805530624 | (i2 & 896), 6, 4096);
                    ra3Var2 = ra3Var;
                    ra3Var2.p(false);
                }
                ra3Var2.p(z2);
            }
            ra3Var2.p(z2);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new fl(er0Var, z, ht0Var, i, 3);
        }
    }

    public static final void b(t13 t13Var, long j, boolean z, ra3 ra3Var, int i) {
        float f;
        float f2;
        boolean z2;
        ra3 ra3Var2 = ra3Var;
        t13Var.getClass();
        ra3Var2.c0(195680473);
        int i2 = i | (ra3Var2.f(t13Var) ? 32 : 16) | (ra3Var2.e(j) ? 256 : 128) | (ra3Var2.g(z) ? 2048 : 1024);
        if (ra3Var2.R(i2 & 1, (i2 & 1171) != 1170)) {
            dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(new tx3(0L));
                ra3Var2.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            boolean zE = ((i2 & 896) == 256) | ra3Var2.e(((tx3) oy4Var.getValue()).a) | ra3Var2.f(dc2Var) | ((i2 & 7168) == 2048);
            Object objO2 = ra3Var2.O();
            if (zE || objO2 == lo8Var) {
                float fC = dc2Var.C(fh2.b(j));
                float fC2 = dc2Var.C(fh2.a(j));
                float f3 = (((int) (((tx3) oy4Var.getValue()).a >> 32)) - fC) / 2.0f;
                float f4 = (((int) (((tx3) oy4Var.getValue()).a & 4294967295L)) - fC2) / 2.0f;
                if (z) {
                    float f5 = gn1.d;
                    f = 0.40661335f * fC2;
                } else {
                    f = fC2 / 2.0f;
                }
                float f6 = f;
                if (z) {
                    float f7 = gn1.e;
                    f2 = 0.06079483f;
                } else {
                    f2 = 0.0f;
                }
                objO2 = new rs1(f3, f4, fC, fC2, f6, f2, !z, 64);
                ra3Var2.k0(objO2);
            }
            rs1 rs1Var = (rs1) objO2;
            boolean zH = ra3Var2.h(rs1Var);
            Object objO3 = ra3Var2.O();
            if (zH || objO3 == lo8Var) {
                objO3 = new qs1(rs1Var, 1);
                ra3Var2.k0(objO3);
            }
            x83 x83Var = (x83) objO3;
            lu4 lu4VarB = t70.a.b(iu4.b);
            ra3Var2.a0(265509626);
            if (((Boolean) ra3Var2.j(ww3.a)).booleanValue()) {
                ra3Var2.p(false);
                z2 = false;
            } else {
                Context applicationContext = ((Context) ra3Var2.j(id.b)).getApplicationContext();
                boolean zF = ra3Var2.f(applicationContext);
                Object objO4 = ra3Var2.O();
                if (zF || objO4 == lo8Var) {
                    applicationContext.getClass();
                    objO4 = pz9.i(new xv0(((ov1) ((zm4) q72.a(applicationContext)).U).v(), 21));
                    ra3Var2.k0(objO4);
                }
                ra3Var2 = ra3Var;
                boolean zBooleanValue = ((Boolean) a5a.b((t13) objO4, Boolean.FALSE, null, ra3Var, 48, 2).getValue()).booleanValue();
                ra3Var2.p(false);
                z2 = zBooleanValue;
            }
            Object objO5 = ra3Var2.O();
            if (objO5 == lo8Var) {
                objO5 = new sh(oy4Var, 12);
                ra3Var2.k0(objO5);
            }
            lu4 lu4VarC = ld9.c(lu4VarB, (z83) objO5);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarC);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, sn4VarD);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            int i3 = (i2 << 3) & 896;
            o70.a(vz0.d(lu4VarB, x83Var, t13Var, z2, ra3Var2, i3, 236), ra3Var2, 0);
            o70.a(hu0.a(lu4VarB, x83Var, t13Var, z2, ra3Var2, i3, 492), ra3Var2, 0);
            o70.a(n01.d(lu4VarB, x83Var, t13Var, z2, ra3Var2, i3, 116), ra3Var2, 0);
            o70.a(gt0.b(lu4VarB, x83Var, t13Var, z2, ra3Var2, i3, 244), ra3Var2, 0);
            o70.a(waa.e(lu4VarB, x83Var, t13Var, z2, ra3Var2, i3, 236), ra3Var2, 0);
            o70.a(uaa.b(lu4VarB, x83Var, t13Var, z2, ra3Var2, i3, 20), ra3Var2, 0);
            o70.a(d01.a(lu4VarB, x83Var, t13Var, z2, ra3Var2, i3, 8), ra3Var2, 0);
            o70.a(hs0.a(lu4VarB, x83Var, t13Var, z2, ra3Var2, i3, 8), ra3Var2, 0);
            o70.a(ws0.b(lu4VarB, x83Var, t13Var, z2, ra3Var2, i3, 44), ra3Var2, 0);
            o70.a(tt0.a(lu4VarB, x83Var, t13Var, z2, ra3Var2, i3, 20), ra3Var2, 0);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new zu(t13Var, j, z, i);
        }
    }

    public static final int c(ra3 ra3Var) {
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = j33.h(30, ra3Var);
        }
        gi5 gi5Var = (gi5) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = new yr4(gi5Var, (rp1) null, 1);
            ra3Var.k0(objO2);
        }
        f79.c((n93) objO2, ra3Var, mm7.a);
        return gi5Var.a();
    }

    public static final l25 d(ra3 ra3Var) {
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = j33.h(0, ra3Var);
        }
        gi5 gi5Var = (gi5) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = new yr4(gi5Var, (rp1) null, 3);
            ra3Var.k0(objO2);
        }
        f79.c((n93) objO2, ra3Var, mm7.a);
        boolean zD = ra3Var.d(gi5Var.a());
        Object objO3 = ra3Var.O();
        if (zD || objO3 == lo8Var) {
            int iA = gi5Var.a();
            ArrayList arrayList = new ArrayList(40);
            for (int i = 0; i < 40; i++) {
                arrayList.add(Long.valueOf(n39.d(i + iA, 38.0d, 12.0d)));
            }
            ArrayList arrayList2 = new ArrayList(40);
            for (int i2 = 0; i2 < 40; i2++) {
                arrayList2.add(Long.valueOf(n39.d(i2 + iA + 7, 6.0d, 3.0d)));
            }
            l25 l25Var = new l25(((Number) df1.P(arrayList)).longValue(), ((Number) df1.P(arrayList2)).longValue(), arrayList, arrayList2);
            ra3Var.k0(l25Var);
            objO3 = l25Var;
        }
        return (l25) objO3;
    }

    public static final int e(ra3 ra3Var) {
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = j33.h(30, ra3Var);
        }
        gi5 gi5Var = (gi5) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = new yr4(gi5Var, (rp1) null, 4);
            ra3Var.k0(objO2);
        }
        f79.c((n93) objO2, ra3Var, mm7.a);
        return gi5Var.a();
    }

    public static final long f(ra3 ra3Var) {
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = new hi5(65000L);
            ra3Var.k0(objO);
        }
        hi5 hi5Var = (hi5) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = new zr4(hi5Var, null, 1);
            ra3Var.k0(objO2);
        }
        f79.c((n93) objO2, ra3Var, mm7.a);
        return hi5Var.i();
    }

    public static final ly4 g(er0 er0Var, boolean z, ra3 ra3Var) {
        er0Var.getClass();
        Context context = (Context) ra3Var.j(id.b);
        pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (objO == obj) {
            objO = es9.b(1, 5, null);
            ra3Var.k0(objO);
        }
        ly4 ly4Var = (ly4) objO;
        wr0 wr0VarA = wr0.a(er0Var.a(context, z, pg1Var), z);
        Object ch5Var = new ch5(wr0VarA.a, new ef1(wr0VarA.b));
        Object objO2 = ra3Var.O();
        if (objO2 == obj) {
            objO2 = a5a.k(ch5Var);
            ra3Var.k0(objO2);
        }
        oy4 oy4Var = (oy4) objO2;
        boolean zF = ra3Var.f(ch5Var) | ra3Var.h(ly4Var) | ra3Var.h(wr0VarA);
        Object objO3 = ra3Var.O();
        if (zF || objO3 == obj) {
            Object hfVar = new hf(ch5Var, ly4Var, wr0VarA, oy4Var, null, 15);
            ra3Var.k0(hfVar);
            objO3 = hfVar;
        }
        f79.c((n93) objO3, ra3Var, ch5Var);
        return ly4Var;
    }
}
