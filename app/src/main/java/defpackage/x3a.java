package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x3a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(int i, k21 k21Var, x83 x83Var, ra3 ra3Var, boolean z) {
        ra3Var.c0(258347634);
        int i2 = (ra3Var.h(k21Var) ? 4 : 2) | i | (ra3Var.g(z) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            boolean zBooleanValue = ((Boolean) ed0Var.T.getValue()).booleanValue();
            boolean zG = ra3Var.g(zBooleanValue) | ((i2 & 14) == 4 || ra3Var.f(k21Var));
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zG || objO == lo8Var) {
                k21 k21VarO = k21Var.c == x31.k0 ? ym1.o(k21Var) : k21Var;
                if (zBooleanValue) {
                    gr3 gr3Var = k21VarO.H0;
                    gr3 gr3Var2 = gr3.W;
                    if (gr3Var != gr3Var2 || k21VarO.I0 != gr3Var2) {
                        k21VarO = k21.a(k21VarO, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, gr3Var2, gr3Var2, 0L, 0L, null, null, null, null, null, -1, -1, -6291457, 32767);
                    }
                }
                objO = ym1.e(k21VarO, new fs4(false, null, null, null, null, false, 63));
                ra3Var.k0(objO);
            }
            fr0 fr0Var = (fr0) objO;
            float fIntBitsToFloat = (((Boolean) ed0Var.T.getValue()).booleanValue() ? 0.8f : 1.0f) * Float.intBitsToFloat((int) (((ap1) a5a.c(ed0Var.x, ra3Var).getValue()).a & 4294967295L));
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new ri6(12);
                ra3Var.k0(objO2);
            }
            x79.b(fr0Var, (z83) objO2, false, i29.c(1729814707, new c75(fIntBitsToFloat, ed0Var, dc2Var, x83Var, z), ra3Var), ra3Var, fr0.h | 25008, 8);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new h6(k21Var, x83Var, z, i);
        }
    }

    public static final void b(os6 os6Var, x83 x83Var, boolean z, ra3 ra3Var, int i) {
        ra3Var.c0(204843849);
        int i2 = (ra3Var.f(os6Var) ? 4 : 2) | i | (ra3Var.g(z) ? 256 : 128);
        if (!ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            ra3Var.U();
        } else if (os6Var instanceof ms6) {
            ra3Var.a0(-713552262);
            k21 k21Var = ((ms6) os6Var).a;
            g77 g77Var = k21.h1;
            a((i2 & 896) | 56, k21Var, x83Var, ra3Var, z);
            ra3Var.p(false);
        } else {
            if (!(os6Var instanceof ns6)) {
                throw j33.c(-713553475, ra3Var, false);
            }
            ra3Var.a0(-713549513);
            c(((ns6) os6Var).a, x83Var, ra3Var, 56);
            ra3Var.p(false);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new j8(os6Var, x83Var, z, i);
        }
    }

    public static final void c(hr0 hr0Var, x83 x83Var, ra3 ra3Var, int i) {
        ra3Var.c0(692298885);
        int i2 = (ra3Var.h(hr0Var) ? 4 : 2) | i;
        boolean z = true;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            Context context = (Context) ra3Var.j(id.b);
            boolean zD = j89.d(ra3Var);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            float fIntBitsToFloat = (((Boolean) ed0Var.T.getValue()).booleanValue() ? 0.8f : 1.0f) * Float.intBitsToFloat((int) (((ap1) a5a.c(ed0Var.x, ra3Var).getValue()).a & 4294967295L));
            boolean zC = ra3Var.c(fIntBitsToFloat) | ra3Var.f(dc2Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zC || objO == obj) {
                objO = g(fIntBitsToFloat, ed0Var, dc2Var, x83Var, true);
                ra3Var.k0(objO);
            }
            ht0 ht0Var = (ht0) objO;
            int i3 = i2 & 14;
            boolean zG = (i3 == 4 || ra3Var.f(hr0Var)) | ra3Var.g(zD) | ra3Var.f(pg1Var);
            Object objO2 = ra3Var.O();
            if (zG || objO2 == obj) {
                a01 a01VarB = hr0Var.b(context, zD, pg1Var);
                if (a01VarB.a == iu0.H0) {
                    a01VarB = a01.a(a01VarB, 0, 8190);
                }
                objO2 = a01VarB;
                ra3Var.k0(objO2);
            }
            a01 a01Var = (a01) objO2;
            if (i3 != 4 && !ra3Var.f(hr0Var)) {
                z = false;
            }
            boolean zG2 = ra3Var.g(zD) | z | ra3Var.f(pg1Var);
            Object objO3 = ra3Var.O();
            if (zG2 || objO3 == obj) {
                objO3 = hr0Var.c(context, zD, pg1Var);
                ra3Var.k0(objO3);
            }
            a01 a01Var2 = (a01) objO3;
            us6 us6Var = hr0Var.b;
            qq qqVar = us6Var.p;
            a69.a(a01Var, a01Var2, ht0Var, qqVar != null ? qqVar.b : null, us6Var.n, us6Var.c, us6Var.h, us6Var.b(), ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ds6(i, hr0Var, x83Var, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:190:0x031a  */
    /* JADX WARN: Code duplicated, block: B:191:0x031d  */
    /* JADX WARN: Code duplicated, block: B:194:0x0337 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:195:0x0339  */
    /* JADX WARN: Code duplicated, block: B:200:0x0357  */
    /* JADX WARN: Code duplicated, block: B:203:0x0372  */
    /* JADX WARN: Code duplicated, block: B:205:0x0378  */
    /* JADX WARN: Code duplicated, block: B:206:0x0396  */
    /* JADX WARN: Code duplicated, block: B:208:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:209:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:212:0x03b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:213:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:216:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:219:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:222:0x0409  */
    /* JADX WARN: Code duplicated, block: B:223:0x040c  */
    /* JADX WARN: Code duplicated, block: B:226:0x041b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:0x0423  */
    /* JADX WARN: Code duplicated, block: B:232:0x043a  */
    /* JADX WARN: Code duplicated, block: B:235:0x0455  */
    /* JADX WARN: Code duplicated, block: B:236:0x0462  */
    /* JADX WARN: Code duplicated, block: B:239:0x0470  */
    /* JADX WARN: Code duplicated, block: B:240:0x0473  */
    /* JADX WARN: Code duplicated, block: B:243:0x047b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x047d  */
    /* JADX WARN: Code duplicated, block: B:247:0x0494  */
    /* JADX WARN: Code duplicated, block: B:248:0x0497  */
    /* JADX WARN: Code duplicated, block: B:251:0x04aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:252:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:255:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:256:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:259:0x04e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:260:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:266:0x0507  */
    /* JADX WARN: Code duplicated, block: B:269:0x051c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:272:0x0521  */
    /* JADX WARN: Code duplicated, block: B:279:? A[RETURN, SYNTHETIC] */
    public static final void d(final int i, final os6 os6Var, final x83 x83Var, final x83 x83Var2, final hp0 hp0Var, final boolean z, final z83 z83Var, final b90 b90Var, final x83 x83Var3, final boolean z2, ra3 ra3Var, final int i2) {
        int i3;
        final boolean z3;
        m16 m16VarT;
        n93 n93Var;
        os6 os6Var2;
        final ed0 ed0Var;
        int i4;
        Object objE;
        oy4 oy4Var;
        Object obj;
        os6 os6Var3;
        boolean z4;
        boolean z5;
        boolean zH;
        Object is6Var;
        Object objO;
        int i5;
        boolean z6;
        boolean zF;
        Object objO2;
        qz6 qz6Var;
        Object objO3;
        float fC;
        Object objO4;
        Object obj2;
        a90 a90Var;
        boolean z7;
        boolean z8;
        Object objO5;
        qz6 qz6Var2;
        Object objO6;
        Object objO7;
        boolean z9;
        Object objO8;
        boolean z10;
        boolean zH2;
        Object objO9;
        boolean z11;
        boolean zC;
        Object nt1Var;
        lj ljVar;
        qz6 qz6Var3;
        boolean z12;
        boolean zH3;
        Object objO10;
        int i6;
        ra3Var.c0(631818653);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? ra3Var.f(os6Var) : ra3Var.h(os6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.h(x83Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.h(x83Var2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? ra3Var.f(hp0Var) : ra3Var.h(hp0Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ra3Var.g(z) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i2) == 0) {
            i3 |= ra3Var.h(z83Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= ra3Var.h(b90Var) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= ra3Var.h(x83Var3) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            z3 = z2;
            i3 |= ra3Var.g(z3) ? 536870912 : 268435456;
        } else {
            z3 = z2;
        }
        int i7 = i3;
        if (ra3Var.R(i7 & 1, (i7 & 306783379) != 306783378)) {
            ed0 ed0Var2 = (ed0) ra3Var.j(xq7.c);
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            int i8 = i7 >> 6;
            final oy4 oy4VarN = a5a.n(x83Var, ra3Var);
            oy4 oy4VarN2 = a5a.n(x83Var2, ra3Var);
            oy4 oy4VarN3 = a5a.n(x83Var3, ra3Var);
            Object objO11 = ra3Var.O();
            Object obj3 = wk1.a;
            if (objO11 == obj3) {
                objO11 = a5a.k(os6Var);
                ra3Var.k0(objO11);
            }
            oy4 oy4Var2 = (oy4) objO11;
            int i9 = i7 & 112;
            boolean z13 = i9 == 32 || ((i7 & 64) != 0 && ra3Var.h(os6Var));
            Object objO12 = ra3Var.O();
            if (z13 || objO12 == obj3) {
                objO12 = new ga5(18, os6Var, oy4Var2);
                ra3Var.k0(objO12);
            }
            f79.g((x83) objO12, ra3Var);
            if (os6Var == null) {
                os6 os6Var4 = (os6) oy4Var2.getValue();
                if (os6Var4 == null) {
                    m16VarT = ra3Var.t();
                    if (m16VarT == null) {
                        return;
                    }
                    final int i10 = 1;
                    n93Var = new n93() { // from class: es6
                        @Override // defpackage.n93
                        public final Object k(Object obj4, Object obj5) {
                            int i11 = i10;
                            mm7 mm7Var = mm7.a;
                            int i12 = i2;
                            switch (i11) {
                                case 0:
                                    ((Integer) obj5).intValue();
                                    int iJ = hv9.j(i12 | 1);
                                    x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z3, (ra3) obj4, iJ);
                                    break;
                                case 1:
                                    ((Integer) obj5).intValue();
                                    int iJ2 = hv9.j(i12 | 1);
                                    x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z3, (ra3) obj4, iJ2);
                                    break;
                                default:
                                    ((Integer) obj5).intValue();
                                    int iJ3 = hv9.j(i12 | 1);
                                    x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z3, (ra3) obj4, iJ3);
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                } else {
                    os6Var2 = os6Var4;
                }
                m16VarT.d = n93Var;
            }
            os6Var2 = os6Var;
            Object objO13 = ra3Var.O();
            if (objO13 == obj3) {
                objO13 = a5a.e(new tn6(oy4VarN2, 4));
                ra3Var.k0(objO13);
            }
            boolean z14 = os6Var != null && ((Boolean) ((qz6) objO13).getValue()).booleanValue();
            Object objO14 = ra3Var.O();
            if (objO14 == obj3) {
                objO14 = pk4.a(0.0f);
                ra3Var.k0(objO14);
            }
            final lj ljVar2 = (lj) objO14;
            Object objO15 = ra3Var.O();
            if (objO15 == obj3) {
                objO15 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO15);
            }
            oy4 oy4Var3 = (oy4) objO15;
            Object objO16 = ra3Var.O();
            if (objO16 == obj3) {
                objO16 = a5a.k(null);
                ra3Var.k0(objO16);
            }
            final oy4 oy4Var4 = (oy4) objO16;
            Object objO17 = ra3Var.O();
            if (objO17 == obj3) {
                objO17 = pk4.a(0.0f);
                ra3Var.k0(objO17);
            }
            lj ljVar3 = (lj) objO17;
            int i11 = i7 & 14;
            boolean zF2 = (i11 == 4) | ra3Var.f(ed0Var2);
            Object objO18 = ra3Var.O();
            if (zF2 || objO18 == obj3) {
                ed0Var = ed0Var2;
                i4 = i11;
                objE = a5a.e(new x83() { // from class: fs6
                    @Override // defpackage.x83
                    public final Object c() {
                        rs1 rs1Var = (rs1) oy4Var4.getValue();
                        if (rs1Var == null) {
                            rs1Var = (rs1) ((x83) oy4VarN.getValue()).c();
                        }
                        ed0 ed0Var3 = ed0Var;
                        float fB = ed0Var3.B();
                        long jC = ed0Var3.C(i, rs1Var.a, rs1Var.b, rs1Var.c, rs1Var.d, ((Number) ljVar2.e()).floatValue());
                        boolean z15 = ed0Var3.m.h > 0.0f;
                        return new rs1(Float.intBitsToFloat((int) (jC >> 32)), Float.intBitsToFloat((int) (jC & 4294967295L)), fB, fB, z15 ? gn1.d * fB : fB / 2.0f, z15 ? gn1.e : 0.0f, false, 192);
                    }
                });
                ra3Var.k0(objE);
            } else {
                ed0Var = ed0Var2;
                objE = objO18;
                i4 = i11;
            }
            qz6 qz6Var4 = (qz6) objE;
            Object objO19 = ra3Var.O();
            if (objO19 == obj3) {
                objO19 = a5a.e(new fq0(qz6Var4, 29));
                ra3Var.k0(objO19);
            }
            qz6 qz6Var5 = (qz6) objO19;
            Boolean boolValueOf = Boolean.valueOf(z14);
            int i12 = i7 & 458752;
            boolean zG = (i12 == 131072) | ra3Var.g(z14) | ra3Var.h(ed0Var) | ra3Var.f(oy4VarN3) | ra3Var.h(ljVar2) | (i4 == 4) | ra3Var.f(oy4VarN) | ((i7 & 1879048192) == 536870912);
            Object objO20 = ra3Var.O();
            if (zG || objO20 == obj3) {
                ed0 ed0Var3 = ed0Var;
                oy4Var = oy4VarN;
                obj = obj3;
                Object hs6Var = new hs6(z14, oy4Var4, oy4Var3, ljVar2, z, i, z2, ed0Var3, oy4VarN3, oy4Var, null);
                ed0Var = ed0Var3;
                oy4Var3 = oy4Var3;
                ra3Var.k0(hs6Var);
                objO20 = hs6Var;
            } else {
                oy4Var = oy4VarN;
                obj = obj3;
            }
            f79.c((n93) objO20, ra3Var, boolValueOf);
            Object objO21 = ra3Var.O();
            if (objO21 == obj) {
                objO21 = a5a.k(os6Var != null ? Long.valueOf(os6Var.getId()) : null);
                ra3Var.k0(objO21);
            }
            oy4 oy4Var5 = (oy4) objO21;
            Long lValueOf = os6Var != null ? Long.valueOf(os6Var.getId()) : null;
            if (i9 != 32) {
                if ((i7 & 64) != 0) {
                    os6Var3 = os6Var;
                    if (ra3Var.h(os6Var3)) {
                    }
                    if (i12 == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zH = z4 | z5 | ra3Var.h(ljVar2) | ra3Var.h(ljVar3) | ra3Var.h(ed0Var);
                    Object objO22 = ra3Var.O();
                    if (!zH || objO22 == obj) {
                        ed0 ed0Var4 = ed0Var;
                        is6Var = new is6(os6Var3, oy4Var5, z, ljVar2, ljVar3, ed0Var4, null);
                        ed0Var = ed0Var4;
                        ra3Var.k0(is6Var);
                    } else {
                        is6Var = objO22;
                    }
                    f79.c((n93) is6Var, ra3Var, lValueOf);
                    objO = ra3Var.O();
                    if (objO == obj) {
                        objO = a5a.e(new nz0(ljVar2, 7));
                        ra3Var.k0(objO);
                    }
                    if (((Boolean) ((qz6) objO).getValue()).booleanValue()) {
                        m16VarT = ra3Var.t();
                        if (m16VarT == null) {
                            return;
                        }
                        final int i13 = 2;
                        n93Var = new n93() { // from class: es6
                            @Override // defpackage.n93
                            public final Object k(Object obj4, Object obj5) {
                                int i14 = i13;
                                mm7 mm7Var = mm7.a;
                                int i15 = i2;
                                switch (i14) {
                                    case 0:
                                        ((Integer) obj5).intValue();
                                        int iJ = hv9.j(i15 | 1);
                                        x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ);
                                        break;
                                    case 1:
                                        ((Integer) obj5).intValue();
                                        int iJ2 = hv9.j(i15 | 1);
                                        x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ2);
                                        break;
                                    default:
                                        ((Integer) obj5).intValue();
                                        int iJ3 = hv9.j(i15 | 1);
                                        x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ3);
                                        break;
                                }
                                return mm7Var;
                            }
                        };
                    } else {
                        i5 = i4;
                        if (i5 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        zF = z6 | ra3Var.f(ed0Var);
                        objO2 = ra3Var.O();
                        if (zF || objO2 == obj) {
                            objO2 = a5a.e(new ct2(ed0Var, i, oy4Var, 4));
                            ra3Var.k0(objO2);
                        }
                        qz6Var = (qz6) objO2;
                        objO3 = ra3Var.O();
                        if (objO3 == obj) {
                            objO3 = a5a.e(new ga5(17, ljVar2, oy4Var3));
                            ra3Var.k0(objO3);
                        }
                        qz6 qz6Var6 = (qz6) objO3;
                        ns1 ns1Var = mn1.a;
                        fC = dc2Var.C(8.0f);
                        objO4 = ra3Var.O();
                        obj2 = objO4;
                        if (objO4 == obj) {
                            a90 a90Var2 = new a90();
                            a90Var2.a = -1.0f;
                            ra3Var.k0(a90Var2);
                            obj2 = a90Var2;
                        }
                        a90Var = (a90) obj2;
                        ic1 ic1VarY = f58.y(ra3Var);
                        Integer numValueOf = Integer.valueOf(i);
                        boolean zH4 = ra3Var.h(b90Var);
                        if (i5 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = zH4 | z7;
                        objO5 = ra3Var.O();
                        if (!z8 || objO5 == obj) {
                            qz6Var2 = qz6Var5;
                            objO5 = new i00(b90Var, i, qz6Var2, 6);
                            ra3Var.k0(objO5);
                        } else {
                            qz6Var2 = qz6Var5;
                        }
                        f79.b(b90Var, numValueOf, (z83) objO5, ra3Var);
                        objO6 = ra3Var.O();
                        if (objO6 == obj) {
                            objO6 = new fq0(qz6Var2, 27);
                            ra3Var.k0(objO6);
                        }
                        x83 x83Var4 = (x83) objO6;
                        lu4 lu4VarC = nt6.c(iu4.b, 1.0f);
                        objO7 = ra3Var.O();
                        if (objO7 == obj) {
                            objO7 = new fq0(qz6Var2, 28);
                            ra3Var.k0(objO7);
                        }
                        x83 x83Var5 = (x83) objO7;
                        if ((i7 & 3670016) == 1048576) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO8 = ra3Var.O();
                        if (z9 || objO8 == obj) {
                            objO8 = new ga5(16, z83Var, qz6Var2);
                            ra3Var.k0(objO8);
                        }
                        lu4 lu4VarW = f58.w(lu4VarC, x83Var5, (x83) objO8);
                        boolean zF3 = ra3Var.f(oy4Var);
                        if (i5 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zH2 = zF3 | z10 | ra3Var.h(ed0Var) | ra3Var.h(b90Var);
                        objO9 = ra3Var.O();
                        if (zH2 || objO9 == obj) {
                            objO9 = new f01(i, ed0Var, b90Var, oy4Var);
                            ra3Var.k0(objO9);
                        }
                        lu4 lu4VarD = d79.d(lu4VarW, (z83) objO9);
                        boolean zH5 = ra3Var.h(ljVar2) | ra3Var.f(qz6Var);
                        if (i12 == 131072) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zC = zH5 | z11 | ra3Var.c(fC) | ra3Var.h(a90Var);
                        Object objO23 = ra3Var.O();
                        if (!zC || objO23 == obj) {
                            ljVar = ljVar2;
                            qz6Var3 = qz6Var2;
                            nt1Var = new nt1(ljVar, z, fC, a90Var, qz6Var);
                            z12 = z;
                            ra3Var.k0(nt1Var);
                        } else {
                            qz6Var3 = qz6Var2;
                            nt1Var = objO23;
                            ljVar = ljVar2;
                            z12 = z;
                        }
                        lu4 lu4VarB = j89.b(lu4VarD, (z83) nt1Var);
                        zH3 = (i12 == 131072) | ra3Var.h(ljVar) | ra3Var.h(ljVar3);
                        objO10 = ra3Var.O();
                        if (!zH3 || objO10 == obj) {
                            i6 = 6;
                            objO10 = new lq0(z12, ljVar, ljVar3, 6);
                            ra3Var.k0(objO10);
                        } else {
                            i6 = 6;
                        }
                        f58.j(x83Var4, null, hp0Var, ic1VarY, z12, lu4VarB, false, false, false, (x83) objO10, null, null, null, null, null, i29.c(2094851491, new v21(13, os6Var2, qz6Var3, qz6Var6), ra3Var), ra3Var, i6 | (i8 & 896) | (57344 & (i7 >> 3)), 196608, 32194);
                    }
                    m16VarT.d = n93Var;
                }
                os6Var3 = os6Var;
                z4 = false;
                if (i12 == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zH = z4 | z5 | ra3Var.h(ljVar2) | ra3Var.h(ljVar3) | ra3Var.h(ed0Var);
                Object objO24 = ra3Var.O();
                if (zH) {
                    ed0 ed0Var5 = ed0Var;
                    is6Var = new is6(os6Var3, oy4Var5, z, ljVar2, ljVar3, ed0Var5, null);
                    ed0Var = ed0Var5;
                    ra3Var.k0(is6Var);
                } else {
                    ed0 ed0Var6 = ed0Var;
                    is6Var = new is6(os6Var3, oy4Var5, z, ljVar2, ljVar3, ed0Var6, null);
                    ed0Var = ed0Var6;
                    ra3Var.k0(is6Var);
                }
                f79.c((n93) is6Var, ra3Var, lValueOf);
                objO = ra3Var.O();
                if (objO == obj) {
                    objO = a5a.e(new nz0(ljVar2, 7));
                    ra3Var.k0(objO);
                }
                if (((Boolean) ((qz6) objO).getValue()).booleanValue()) {
                    m16VarT = ra3Var.t();
                    if (m16VarT == null) {
                        return;
                    }
                    final int i14 = 2;
                    n93Var = new n93() { // from class: es6
                        @Override // defpackage.n93
                        public final Object k(Object obj4, Object obj5) {
                            int i15 = i14;
                            mm7 mm7Var = mm7.a;
                            int i16 = i2;
                            switch (i15) {
                                case 0:
                                    ((Integer) obj5).intValue();
                                    int iJ = hv9.j(i16 | 1);
                                    x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ);
                                    break;
                                case 1:
                                    ((Integer) obj5).intValue();
                                    int iJ2 = hv9.j(i16 | 1);
                                    x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ2);
                                    break;
                                default:
                                    ((Integer) obj5).intValue();
                                    int iJ3 = hv9.j(i16 | 1);
                                    x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ3);
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                } else {
                    i5 = i4;
                    if (i5 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zF = z6 | ra3Var.f(ed0Var);
                    objO2 = ra3Var.O();
                    if (zF) {
                        objO2 = a5a.e(new ct2(ed0Var, i, oy4Var, 4));
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = a5a.e(new ct2(ed0Var, i, oy4Var, 4));
                        ra3Var.k0(objO2);
                    }
                    qz6Var = (qz6) objO2;
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = a5a.e(new ga5(17, ljVar2, oy4Var3));
                        ra3Var.k0(objO3);
                    }
                    qz6 qz6Var7 = (qz6) objO3;
                    ns1 ns1Var2 = mn1.a;
                    fC = dc2Var.C(8.0f);
                    objO4 = ra3Var.O();
                    obj2 = objO4;
                    if (objO4 == obj) {
                        a90 a90Var3 = new a90();
                        a90Var3.a = -1.0f;
                        ra3Var.k0(a90Var3);
                        obj2 = a90Var3;
                    }
                    a90Var = (a90) obj2;
                    ic1 ic1VarY2 = f58.y(ra3Var);
                    Integer numValueOf2 = Integer.valueOf(i);
                    boolean zH6 = ra3Var.h(b90Var);
                    if (i5 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = zH6 | z7;
                    objO5 = ra3Var.O();
                    if (z8) {
                        qz6Var2 = qz6Var5;
                        objO5 = new i00(b90Var, i, qz6Var2, 6);
                        ra3Var.k0(objO5);
                    } else {
                        qz6Var2 = qz6Var5;
                        objO5 = new i00(b90Var, i, qz6Var2, 6);
                        ra3Var.k0(objO5);
                    }
                    f79.b(b90Var, numValueOf2, (z83) objO5, ra3Var);
                    objO6 = ra3Var.O();
                    if (objO6 == obj) {
                        objO6 = new fq0(qz6Var2, 27);
                        ra3Var.k0(objO6);
                    }
                    x83 x83Var6 = (x83) objO6;
                    lu4 lu4VarC2 = nt6.c(iu4.b, 1.0f);
                    objO7 = ra3Var.O();
                    if (objO7 == obj) {
                        objO7 = new fq0(qz6Var2, 28);
                        ra3Var.k0(objO7);
                    }
                    x83 x83Var7 = (x83) objO7;
                    if ((i7 & 3670016) == 1048576) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO8 = ra3Var.O();
                    if (z9) {
                        objO8 = new ga5(16, z83Var, qz6Var2);
                        ra3Var.k0(objO8);
                    } else {
                        objO8 = new ga5(16, z83Var, qz6Var2);
                        ra3Var.k0(objO8);
                    }
                    lu4 lu4VarW2 = f58.w(lu4VarC2, x83Var7, (x83) objO8);
                    boolean zF4 = ra3Var.f(oy4Var);
                    if (i5 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH2 = zF4 | z10 | ra3Var.h(ed0Var) | ra3Var.h(b90Var);
                    objO9 = ra3Var.O();
                    if (zH2) {
                        objO9 = new f01(i, ed0Var, b90Var, oy4Var);
                        ra3Var.k0(objO9);
                    } else {
                        objO9 = new f01(i, ed0Var, b90Var, oy4Var);
                        ra3Var.k0(objO9);
                    }
                    lu4 lu4VarD2 = d79.d(lu4VarW2, (z83) objO9);
                    boolean zH7 = ra3Var.h(ljVar2) | ra3Var.f(qz6Var);
                    if (i12 == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zC = zH7 | z11 | ra3Var.c(fC) | ra3Var.h(a90Var);
                    Object objO25 = ra3Var.O();
                    if (zC) {
                        ljVar = ljVar2;
                        qz6Var3 = qz6Var2;
                        nt1Var = new nt1(ljVar, z, fC, a90Var, qz6Var);
                        z12 = z;
                        ra3Var.k0(nt1Var);
                    } else {
                        ljVar = ljVar2;
                        qz6Var3 = qz6Var2;
                        nt1Var = new nt1(ljVar, z, fC, a90Var, qz6Var);
                        z12 = z;
                        ra3Var.k0(nt1Var);
                    }
                    lu4 lu4VarB2 = j89.b(lu4VarD2, (z83) nt1Var);
                    zH3 = (i12 == 131072) | ra3Var.h(ljVar) | ra3Var.h(ljVar3);
                    objO10 = ra3Var.O();
                    if (zH3) {
                        i6 = 6;
                        objO10 = new lq0(z12, ljVar, ljVar3, 6);
                        ra3Var.k0(objO10);
                    } else {
                        i6 = 6;
                        objO10 = new lq0(z12, ljVar, ljVar3, 6);
                        ra3Var.k0(objO10);
                    }
                    f58.j(x83Var6, null, hp0Var, ic1VarY2, z12, lu4VarB2, false, false, false, (x83) objO10, null, null, null, null, null, i29.c(2094851491, new v21(13, os6Var2, qz6Var3, qz6Var7), ra3Var), ra3Var, i6 | (i8 & 896) | (57344 & (i7 >> 3)), 196608, 32194);
                }
                m16VarT.d = n93Var;
            }
            os6Var3 = os6Var;
            z4 = true;
            if (i12 == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            zH = z4 | z5 | ra3Var.h(ljVar2) | ra3Var.h(ljVar3) | ra3Var.h(ed0Var);
            Object objO26 = ra3Var.O();
            if (zH) {
                ed0 ed0Var7 = ed0Var;
                is6Var = new is6(os6Var3, oy4Var5, z, ljVar2, ljVar3, ed0Var7, null);
                ed0Var = ed0Var7;
                ra3Var.k0(is6Var);
            } else {
                ed0 ed0Var8 = ed0Var;
                is6Var = new is6(os6Var3, oy4Var5, z, ljVar2, ljVar3, ed0Var8, null);
                ed0Var = ed0Var8;
                ra3Var.k0(is6Var);
            }
            f79.c((n93) is6Var, ra3Var, lValueOf);
            objO = ra3Var.O();
            if (objO == obj) {
                objO = a5a.e(new nz0(ljVar2, 7));
                ra3Var.k0(objO);
            }
            if (((Boolean) ((qz6) objO).getValue()).booleanValue()) {
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                }
                final int i15 = 2;
                n93Var = new n93() { // from class: es6
                    @Override // defpackage.n93
                    public final Object k(Object obj4, Object obj5) {
                        int i16 = i15;
                        mm7 mm7Var = mm7.a;
                        int i17 = i2;
                        switch (i16) {
                            case 0:
                                ((Integer) obj5).intValue();
                                int iJ = hv9.j(i17 | 1);
                                x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ);
                                break;
                            case 1:
                                ((Integer) obj5).intValue();
                                int iJ2 = hv9.j(i17 | 1);
                                x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ2);
                                break;
                            default:
                                ((Integer) obj5).intValue();
                                int iJ3 = hv9.j(i17 | 1);
                                x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ3);
                                break;
                        }
                        return mm7Var;
                    }
                };
            } else {
                i5 = i4;
                if (i5 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zF = z6 | ra3Var.f(ed0Var);
                objO2 = ra3Var.O();
                if (zF) {
                    objO2 = a5a.e(new ct2(ed0Var, i, oy4Var, 4));
                    ra3Var.k0(objO2);
                } else {
                    objO2 = a5a.e(new ct2(ed0Var, i, oy4Var, 4));
                    ra3Var.k0(objO2);
                }
                qz6Var = (qz6) objO2;
                objO3 = ra3Var.O();
                if (objO3 == obj) {
                    objO3 = a5a.e(new ga5(17, ljVar2, oy4Var3));
                    ra3Var.k0(objO3);
                }
                qz6 qz6Var8 = (qz6) objO3;
                ns1 ns1Var3 = mn1.a;
                fC = dc2Var.C(8.0f);
                objO4 = ra3Var.O();
                obj2 = objO4;
                if (objO4 == obj) {
                    a90 a90Var4 = new a90();
                    a90Var4.a = -1.0f;
                    ra3Var.k0(a90Var4);
                    obj2 = a90Var4;
                }
                a90Var = (a90) obj2;
                ic1 ic1VarY3 = f58.y(ra3Var);
                Integer numValueOf3 = Integer.valueOf(i);
                boolean zH8 = ra3Var.h(b90Var);
                if (i5 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zH8 | z7;
                objO5 = ra3Var.O();
                if (z8) {
                    qz6Var2 = qz6Var5;
                    objO5 = new i00(b90Var, i, qz6Var2, 6);
                    ra3Var.k0(objO5);
                } else {
                    qz6Var2 = qz6Var5;
                    objO5 = new i00(b90Var, i, qz6Var2, 6);
                    ra3Var.k0(objO5);
                }
                f79.b(b90Var, numValueOf3, (z83) objO5, ra3Var);
                objO6 = ra3Var.O();
                if (objO6 == obj) {
                    objO6 = new fq0(qz6Var2, 27);
                    ra3Var.k0(objO6);
                }
                x83 x83Var8 = (x83) objO6;
                lu4 lu4VarC3 = nt6.c(iu4.b, 1.0f);
                objO7 = ra3Var.O();
                if (objO7 == obj) {
                    objO7 = new fq0(qz6Var2, 28);
                    ra3Var.k0(objO7);
                }
                x83 x83Var9 = (x83) objO7;
                if ((i7 & 3670016) == 1048576) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO8 = ra3Var.O();
                if (z9) {
                    objO8 = new ga5(16, z83Var, qz6Var2);
                    ra3Var.k0(objO8);
                } else {
                    objO8 = new ga5(16, z83Var, qz6Var2);
                    ra3Var.k0(objO8);
                }
                lu4 lu4VarW3 = f58.w(lu4VarC3, x83Var9, (x83) objO8);
                boolean zF5 = ra3Var.f(oy4Var);
                if (i5 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zH2 = zF5 | z10 | ra3Var.h(ed0Var) | ra3Var.h(b90Var);
                objO9 = ra3Var.O();
                if (zH2) {
                    objO9 = new f01(i, ed0Var, b90Var, oy4Var);
                    ra3Var.k0(objO9);
                } else {
                    objO9 = new f01(i, ed0Var, b90Var, oy4Var);
                    ra3Var.k0(objO9);
                }
                lu4 lu4VarD3 = d79.d(lu4VarW3, (z83) objO9);
                boolean zH9 = ra3Var.h(ljVar2) | ra3Var.f(qz6Var);
                if (i12 == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zC = zH9 | z11 | ra3Var.c(fC) | ra3Var.h(a90Var);
                Object objO27 = ra3Var.O();
                if (zC) {
                    ljVar = ljVar2;
                    qz6Var3 = qz6Var2;
                    nt1Var = new nt1(ljVar, z, fC, a90Var, qz6Var);
                    z12 = z;
                    ra3Var.k0(nt1Var);
                } else {
                    ljVar = ljVar2;
                    qz6Var3 = qz6Var2;
                    nt1Var = new nt1(ljVar, z, fC, a90Var, qz6Var);
                    z12 = z;
                    ra3Var.k0(nt1Var);
                }
                lu4 lu4VarB3 = j89.b(lu4VarD3, (z83) nt1Var);
                zH3 = (i12 == 131072) | ra3Var.h(ljVar) | ra3Var.h(ljVar3);
                objO10 = ra3Var.O();
                if (zH3) {
                    i6 = 6;
                    objO10 = new lq0(z12, ljVar, ljVar3, 6);
                    ra3Var.k0(objO10);
                } else {
                    i6 = 6;
                    objO10 = new lq0(z12, ljVar, ljVar3, 6);
                    ra3Var.k0(objO10);
                }
                f58.j(x83Var8, null, hp0Var, ic1VarY3, z12, lu4VarB3, false, false, false, (x83) objO10, null, null, null, null, null, i29.c(2094851491, new v21(13, os6Var2, qz6Var3, qz6Var8), ra3Var), ra3Var, i6 | (i8 & 896) | (57344 & (i7 >> 3)), 196608, 32194);
            }
            m16VarT.d = n93Var;
        }
        ra3Var.U();
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final int i16 = 0;
            n93Var = new n93() { // from class: es6
                @Override // defpackage.n93
                public final Object k(Object obj4, Object obj5) {
                    int i17 = i16;
                    mm7 mm7Var = mm7.a;
                    int i18 = i2;
                    switch (i17) {
                        case 0:
                            ((Integer) obj5).intValue();
                            int iJ = hv9.j(i18 | 1);
                            x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ);
                            break;
                        case 1:
                            ((Integer) obj5).intValue();
                            int iJ2 = hv9.j(i18 | 1);
                            x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ2);
                            break;
                        default:
                            ((Integer) obj5).intValue();
                            int iJ3 = hv9.j(i18 | 1);
                            x3a.d(i, os6Var, x83Var, x83Var2, hp0Var, z, z83Var, b90Var, x83Var3, z2, (ra3) obj4, iJ3);
                            break;
                    }
                    return mm7Var;
                }
            };
            m16VarT.d = n93Var;
        }
    }

    public static final float e(ed0 ed0Var) {
        float f = ed0Var.N + 1.0f;
        if (f < 0.2f) {
            return 0.2f;
        }
        return f;
    }

    public static final void f(x83 x83Var, x83 x83Var2, hp0 hp0Var, boolean z, z83 z83Var, x83 x83Var3, boolean z2, ra3 ra3Var, int i) {
        x83Var.getClass();
        x83Var2.getClass();
        hp0Var.getClass();
        z83Var.getClass();
        ra3Var.c0(-113396687);
        z83 z83Var2 = z83Var;
        int i2 = i | (ra3Var.h(x83Var) ? 4 : 2) | (ra3Var.h(x83Var2) ? 32 : 16) | (ra3Var.f(hp0Var) ? 256 : 128) | (ra3Var.g(z) ? 2048 : 1024) | (ra3Var.h(z83Var2) ? 16384 : 8192) | (ra3Var.g(z2) ? 1048576 : 524288);
        if (ra3Var.R(i2 & 1, (599187 & i2) != 599186)) {
            oy4 oy4VarC = a5a.c(((qx0) ra3Var.j(xq7.b)).B0, ra3Var);
            boolean z3 = (i2 & 896) == 256;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z3 || objO == lo8Var) {
                long j = hp0Var.a;
                long j2 = hp0Var.b;
                long j3 = hp0Var.c;
                long j4 = hp0Var.d;
                long j5 = hp0Var.e;
                w76 w76Var = hp0Var.f;
                float f = hp0Var.g;
                boolean z4 = hp0Var.h;
                boolean z5 = hp0Var.k;
                boolean z6 = hp0Var.l;
                boolean z7 = hp0Var.m;
                w76Var.getClass();
                hp0 hp0Var2 = new hp0(j, j2, j3, j4, j5, w76Var, f, z4, false, false, z5, z6, z7, false);
                ra3Var.k0(hp0Var2);
                objO = hp0Var2;
            }
            hp0 hp0Var3 = (hp0) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new b90();
                ra3Var.k0(objO2);
            }
            b90 b90Var = (b90) objO2;
            int i3 = 1;
            while (-1 < i3) {
                ra3Var.Y(-1599998279, Integer.valueOf(i3));
                d(i3, (os6) df1.I(i3, (List) oy4VarC.getValue()), x83Var, x83Var2, hp0Var3, z, z83Var2, b90Var, x83Var3, z2, ra3Var, ((i2 << 6) & 4136832) | 100663296 | ((i2 << 9) & 1879048192));
                ra3Var.p(false);
                i3--;
                z83Var2 = z83Var;
            }
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new rr6(x83Var, x83Var2, hp0Var, z, z83Var, x83Var3, z2, i);
        }
    }

    public static final ht0 g(float f, ed0 ed0Var, dc2 dc2Var, x83 x83Var, boolean z) {
        cq0 cq0Var = new cq0(7, x83Var);
        iu4 iu4Var = iu4.b;
        int i = 11;
        lu4 lu4VarD = ia9.d(bd9.c(iu4Var, cq0Var), new kq0(i, x83Var));
        float f2 = gn1.a;
        int i2 = ln4.i(ed0Var.B());
        int i3 = ln4.i(0.68666667f * f);
        if ((i2 - i3) % 2 != 0) {
            i3++;
        }
        lu4 lu4VarI = nt6.i(iu4Var, dc2Var.F0(i3));
        lu4 lu4VarD2 = ia9.d(iu4Var, new kq0(i, x83Var));
        b30 b30Var = ro3.Z;
        return new ht0(lu4VarD, lu4VarD, b30Var, b30Var, lu4VarI, lu4VarI, lu4VarD2, lu4VarD2, dc2Var.s0(0.46f * f), dc2Var.F0(gn1.a * f), dc2Var.F0(gn1.b * f), z, !z, false);
    }

    public static final kt3 h() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ArrowUpward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(13.0f, 19.0f);
        bj5Var.n(7.83f);
        bj5Var.i(4.88f, 4.88f);
        bj5Var.e(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        bj5Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5Var.i(-6.59f, -6.59f);
        bj5Var.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5Var.i(-6.6f, 6.58f);
        bj5Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5Var.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5Var.h(11.0f, 7.83f);
        bj5Var.n(19.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 i() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.HourglassEmpty", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(8.0f, 2.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.o(3.17f);
        bj5VarI.e(0.0f, 0.53f, 0.21f, 1.04f, 0.59f, 1.42f);
        bj5VarI.h(10.0f, 12.0f);
        bj5VarI.i(-3.42f, 3.42f);
        bj5VarI.e(-0.37f, 0.38f, -0.58f, 0.89f, -0.58f, 1.42f);
        bj5VarI.h(6.0f, 20.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(8.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.o(-3.16f);
        bj5VarI.e(0.0f, -0.53f, -0.21f, -1.04f, -0.58f, -1.41f);
        bj5VarI.h(14.0f, 12.0f);
        bj5VarI.i(3.41f, -3.4f);
        bj5VarI.e(0.38f, -0.38f, 0.59f, -0.89f, 0.59f, -1.42f);
        bj5VarI.h(18.0f, 4.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.z(bj5VarI, 8.0f, 2.0f, 16.0f, 16.5f);
        bj5VarI.h(16.0f, 19.0f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.h(9.0f, 20.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.o(-2.5f);
        j33.t(bj5VarI, 4.0f, -4.0f, 4.0f, 4.0f);
        bj5VarI.j(12.0f, 11.5f);
        bj5VarI.i(-4.0f, -4.0f);
        bj5VarI.h(8.0f, 5.0f);
        bj5VarI.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.g(6.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.o(2.5f);
        bj5VarI.i(-4.0f, 4.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
