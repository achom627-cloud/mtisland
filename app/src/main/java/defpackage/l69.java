package defpackage;

import android.content.Context;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l69 {
    public static kt3 a;

    public static final lc0 a(xq1 xq1Var) {
        if (xq1Var.Q(m7a.d0) == null) {
            xq1Var = xq1Var.F(new v04(null));
        }
        return new lc0(xq1Var);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0453  */
    /* JADX WARN: Code duplicated, block: B:134:0x0459  */
    /* JADX WARN: Code duplicated, block: B:137:0x0490  */
    /* JADX WARN: Code duplicated, block: B:138:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:141:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:142:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:145:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:146:0x0501  */
    /* JADX WARN: Code duplicated, block: B:149:0x052e  */
    /* JADX WARN: Code duplicated, block: B:150:0x0532  */
    /* JADX WARN: Code duplicated, block: B:153:0x0554  */
    /* JADX WARN: Code duplicated, block: B:155:0x0577  */
    /* JADX WARN: Code duplicated, block: B:156:0x057b  */
    /* JADX WARN: Code duplicated, block: B:159:0x059d  */
    /* JADX WARN: Code duplicated, block: B:161:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:162:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:165:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:167:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:172:0x0623  */
    /* JADX WARN: Code duplicated, block: B:173:0x0627  */
    public static final void b(ed0 ed0Var, qx0 qx0Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        int i2;
        Object k82Var;
        gi5 gi5Var;
        oy4 oy4Var;
        char c;
        lo8 lo8Var;
        boolean z;
        e04 e04Var;
        Object objO;
        int iIntValue;
        int i3;
        int iIntValue2;
        int i4;
        boolean z2;
        long j;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        bn0 bn0Var = ed0Var.i;
        b30 b30Var = ro3.V;
        ra3Var.c0(-183713741);
        int i5 = i | (ra3Var.h(ed0Var) ? 4 : 2) | (ra3Var.h(qx0Var) ? 32 : 16);
        if (ra3Var.R(i5 & 1, (i5 & 19) != 18)) {
            j89.d(ra3Var);
            i07 i07Var = ol1.h;
            dc2 dc2Var = (dc2) ra3Var.j(i07Var);
            Context context = (Context) ra3Var.j(id.b);
            Object objO2 = ra3Var.O();
            lo8 lo8Var2 = wk1.a;
            Object obj = objO2;
            if (objO2 == lo8Var2) {
                ji5 ji5VarK = a5a.k(0);
                ra3Var.k0(ji5VarK);
                obj = ji5VarK;
            }
            oy4 oy4Var2 = (oy4) obj;
            Object objO3 = ra3Var.O();
            Object obj2 = objO3;
            if (objO3 == lo8Var2) {
                ji5 ji5VarK2 = a5a.k(0);
                ra3Var.k0(ji5VarK2);
                obj2 = ji5VarK2;
            }
            oy4 oy4Var3 = (oy4) obj2;
            Object objO4 = ra3Var.O();
            gi5 gi5Var2 = (gi5) (objO4 == lo8Var2 ? j33.h(0, ra3Var) : objO4);
            Object objO5 = ra3Var.O();
            Object objG = objO5;
            if (objO5 == lo8Var2) {
                objG = j33.g(ed0Var.g.e, ra3Var);
            }
            fi5 fi5Var = (fi5) objG;
            Object objO6 = ra3Var.O();
            Object objG2 = objO6;
            if (objO6 == lo8Var2) {
                objG2 = j33.g(ed0Var.g.f, ra3Var);
            }
            fi5 fi5Var2 = (fi5) objG2;
            Object objO7 = ra3Var.O();
            Object objG3 = objO7;
            if (objO7 == lo8Var2) {
                objG3 = j33.g(ed0Var.g.i, ra3Var);
            }
            fi5 fi5Var3 = (fi5) objG3;
            Object objO8 = ra3Var.O();
            Object objG4 = objO8;
            if (objO8 == lo8Var2) {
                objG4 = j33.g(ed0Var.g.j, ra3Var);
            }
            fi5 fi5Var4 = (fi5) objG4;
            Object objO9 = ra3Var.O();
            Object objG5 = objO9;
            if (objO9 == lo8Var2) {
                objG5 = j33.g(ed0Var.g.g, ra3Var);
            }
            fi5 fi5Var5 = (fi5) objG5;
            Object objO10 = ra3Var.O();
            Object objG6 = objO10;
            if (objO10 == lo8Var2) {
                objG6 = j33.g(ed0Var.g.b, ra3Var);
            }
            fi5 fi5Var6 = (fi5) objG6;
            Object objO11 = ra3Var.O();
            Object objG7 = objO11;
            if (objO11 == lo8Var2) {
                objG7 = j33.g(bn0Var.e, ra3Var);
            }
            fi5 fi5Var7 = (fi5) objG7;
            Object objO12 = ra3Var.O();
            Object objG8 = objO12;
            if (objO12 == lo8Var2) {
                objG8 = j33.g(bn0Var.f, ra3Var);
            }
            fi5 fi5Var8 = (fi5) objG8;
            Object objO13 = ra3Var.O();
            Object objG9 = objO13;
            if (objO13 == lo8Var2) {
                objG9 = j33.g(bn0Var.i, ra3Var);
            }
            fi5 fi5Var9 = (fi5) objG9;
            Object objO14 = ra3Var.O();
            Object objG10 = objO14;
            if (objO14 == lo8Var2) {
                objG10 = j33.g(bn0Var.j, ra3Var);
            }
            fi5 fi5Var10 = (fi5) objG10;
            Object objO15 = ra3Var.O();
            Object objG11 = objO15;
            if (objO15 == lo8Var2) {
                objG11 = j33.g(bn0Var.g, ra3Var);
            }
            fi5 fi5Var11 = (fi5) objG11;
            Object objO16 = ra3Var.O();
            Object objG12 = objO16;
            if (objO16 == lo8Var2) {
                objG12 = j33.g(bn0Var.b, ra3Var);
            }
            fi5 fi5Var12 = (fi5) objG12;
            Object objO17 = ra3Var.O();
            Object objG13 = objO17;
            if (objO17 == lo8Var2) {
                objG13 = j33.g(ed0Var.k.e, ra3Var);
            }
            fi5 fi5Var13 = (fi5) objG13;
            Object objO18 = ra3Var.O();
            Object objG14 = objO18;
            if (objO18 == lo8Var2) {
                objG14 = j33.g(ed0Var.k.f, ra3Var);
            }
            fi5 fi5Var14 = (fi5) objG14;
            Object objO19 = ra3Var.O();
            Object objG15 = objO19;
            if (objO19 == lo8Var2) {
                objG15 = j33.g(ed0Var.k.i, ra3Var);
            }
            fi5 fi5Var15 = (fi5) objG15;
            Object objO20 = ra3Var.O();
            Object objG16 = objO20;
            if (objO20 == lo8Var2) {
                objG16 = j33.g(ed0Var.k.j, ra3Var);
            }
            fi5 fi5Var16 = (fi5) objG16;
            Object objO21 = ra3Var.O();
            Object objG17 = objO21;
            if (objO21 == lo8Var2) {
                objG17 = j33.g(ed0Var.k.g, ra3Var);
            }
            Object objO22 = ra3Var.O();
            Object objG18 = objO22;
            if (objO22 == lo8Var2) {
                objG18 = j33.g(ed0Var.k.b, ra3Var);
            }
            fi5 fi5Var17 = (fi5) objG18;
            Object objO23 = ra3Var.O();
            Object objG19 = objO23;
            if (objO23 == lo8Var2) {
                objG19 = j33.g(ed0Var.m.e, ra3Var);
            }
            fi5 fi5Var18 = (fi5) objG19;
            Object objO24 = ra3Var.O();
            Object objG20 = objO24;
            if (objO24 == lo8Var2) {
                objG20 = j33.g(ed0Var.m.f, ra3Var);
            }
            fi5 fi5Var19 = (fi5) objG20;
            Object objO25 = ra3Var.O();
            Object objG21 = objO25;
            if (objO25 == lo8Var2) {
                objG21 = j33.g(ed0Var.m.i, ra3Var);
            }
            fi5 fi5Var20 = (fi5) objG21;
            Object objO26 = ra3Var.O();
            Object objG22 = objO26;
            if (objO26 == lo8Var2) {
                objG22 = j33.g(ed0Var.m.j, ra3Var);
            }
            fi5 fi5Var21 = (fi5) objG22;
            Object objO27 = ra3Var.O();
            Object objG23 = objO27;
            if (objO27 == lo8Var2) {
                objG23 = j33.g(ed0Var.m.g, ra3Var);
            }
            fi5 fi5Var22 = (fi5) objG23;
            Object objO28 = ra3Var.O();
            Object objG24 = objO28;
            if (objO28 == lo8Var2) {
                objG24 = j33.g(ed0Var.m.b, ra3Var);
            }
            fi5 fi5Var23 = (fi5) objG24;
            float fI = fi5Var6.i() + dc2Var.F0(fi5Var4.i() + fi5Var2.i());
            dc2Var.F0(fi5Var21.i() + fi5Var19.i());
            fi5Var6.i();
            float fI2 = fi5Var17.i() + dc2Var.F0(fi5Var16.i() + fi5Var14.i());
            dc2Var.F0(fi5Var10.i() + fi5Var8.i());
            fi5Var12.i();
            int i6 = ef1.k;
            boolean zH = ra3Var.h(context) | ((i5 & 112) == 32 || ra3Var.h(qx0Var)) | ((i5 & 14) == 4 || ra3Var.h(ed0Var));
            Object objO29 = ra3Var.O();
            if (zH || objO29 == lo8Var2) {
                gi5Var = gi5Var2;
                oy4Var = oy4Var3;
                c = ' ';
                k82Var = new k82(oy4Var2, oy4Var, context, qx0Var, ed0Var, gi5Var, fi5Var, fi5Var2, fi5Var3, fi5Var4, fi5Var5, fi5Var6, fi5Var7, fi5Var8, fi5Var9, fi5Var10, fi5Var11, fi5Var12, fi5Var18, fi5Var19, fi5Var20, fi5Var21, fi5Var22, fi5Var23, null);
                oy4Var2 = oy4Var2;
                ra3Var2 = ra3Var;
                ra3Var2.k0(k82Var);
            } else {
                ra3Var2 = ra3Var;
                k82Var = objO29;
                gi5Var = gi5Var2;
                oy4Var = oy4Var3;
                c = ' ';
            }
            f79.c((n93) k82Var, ra3Var2, mm7.a);
            float fA0 = ((dc2) ra3Var2.j(i07Var)).A0(gi5Var.a());
            iu4 iu4Var = iu4.b;
            lu4 lu4VarK = nt6.k(iu4Var, fA0, fA0);
            long j2 = ef1.c;
            il3 il3Var = ej9.a;
            lu4 lu4VarD = r48.d(lu4VarK, j2, il3Var);
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarD);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z3 = ra3Var2.S;
            e04 e04Var2 = u64.M0;
            if (z3) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, sn4VarD);
            t58.e(xj1Var3, ra3Var2, qk5VarL);
            hi0.r(iHashCode, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD2);
            long j3 = ef1.b;
            float fA = gi5Var.a();
            il3 il3Var2 = il3Var;
            zf zfVarA = bg.a();
            oy4 oy4Var4 = oy4Var;
            zfVarA.i(0.0f, 0.0f);
            zfVarA.h(fA, 0.0f);
            oy4 oy4Var5 = oy4Var2;
            zfVarA.h(fA + 0.0f, 0.0f);
            zfVarA.d(nv9.b(0.0f, (((long) Float.floatToRawIntBits(fA)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), 0.0f, 90.0f);
            zfVarA.d(nv9.b(fA - 0.0f, (((long) Float.floatToRawIntBits(fA)) << c) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L)), -90.0f, -90.0f);
            zfVarA.d(nv9.b(0.0f, (((long) Float.floatToRawIntBits(0.0f)) << c) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L)), 0.0f, 90.0f);
            zfVarA.h(0.0f, fA);
            zfVarA.h(0.0f, 0.0f);
            xz2 xz2Var = nt6.c;
            boolean zH2 = ra3Var2.h(zfVarA);
            Object objO30 = ra3Var2.O();
            if (zH2) {
                lo8Var = lo8Var2;
            } else {
                lo8Var = lo8Var2;
                if (objO30 != lo8Var) {
                    z = false;
                }
                naa.a(xz2Var, (z83) objO30, ra3Var2, 6);
                ra3Var2.p(true);
                lu4 lu4VarE = nt6.e(nt6.c(iu4Var, 1.0f), fI2);
                sn4 sn4VarD2 = o70.d(b30Var, z);
                int iHashCode2 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL2 = ra3Var2.l();
                lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarE);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    e04Var = e04Var2;
                    ra3Var2.k(e04Var);
                } else {
                    e04Var = e04Var2;
                    ra3Var2.n0();
                }
                t58.e(xj1Var4, ra3Var2, sn4VarD2);
                t58.e(xj1Var3, ra3Var2, qk5VarL2);
                hi0.r(iHashCode2, ra3Var2, xj1Var2, ra3Var2);
                t58.e(xj1Var, ra3Var2, lu4VarD3);
                float fF0 = dc2Var.F0(fi5Var15.i());
                float fF1 = dc2Var.F0(fi5Var16.i());
                float fF2 = dc2Var.F0(ed0Var.p);
                float fF3 = dc2Var.F0(ed0Var.q);
                objO = ra3Var2.O();
                if (objO == lo8Var) {
                    objO = new s61(11, fi5Var13, fi5Var14);
                    ra3Var2.k0(objO);
                }
                lu4 lu4VarK2 = nt6.k(bd9.c(iu4Var, (z83) objO), fF0, fF1);
                sn4 sn4VarD3 = o70.d(ro3.Z, false);
                int iHashCode3 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL3 = ra3Var2.l();
                lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarK2);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var4, ra3Var2, sn4VarD3);
                t58.e(xj1Var3, ra3Var2, qk5VarL3);
                hi0.r(iHashCode3, ra3Var2, xj1Var2, ra3Var2);
                t58.e(xj1Var, ra3Var2, lu4VarD4);
                lu4 lu4VarJ = ze9.j(xz2Var, fF3, fF2);
                sn4 sn4VarD4 = o70.d(b30Var, false);
                int iHashCode4 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL4 = ra3Var2.l();
                lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarJ);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var4, ra3Var2, sn4VarD4);
                t58.e(xj1Var3, ra3Var2, qk5VarL4);
                hi0.r(iHashCode4, ra3Var2, xj1Var2, ra3Var2);
                t58.e(xj1Var, ra3Var2, lu4VarD5);
                hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                int iHashCode5 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL5 = ra3Var2.l();
                lu4 lu4VarD6 = x29.d(ra3Var2, iu4Var);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var4, ra3Var2, hh1VarA);
                t58.e(xj1Var3, ra3Var2, qk5VarL5);
                hi0.r(iHashCode5, ra3Var2, xj1Var2, ra3Var2);
                t58.e(xj1Var, ra3Var2, lu4VarD6);
                ra3Var2.a0(-1594705491);
                iIntValue = ((Number) oy4Var4.getValue()).intValue();
                for (i3 = 0; i3 < iIntValue; i3++) {
                    f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var2, 0);
                    int iHashCode6 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL6 = ra3Var2.l();
                    lu4 lu4VarD7 = x29.d(ra3Var2, iu4Var);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var4, ra3Var2, f96VarA);
                    t58.e(xj1Var3, ra3Var2, qk5VarL6);
                    hi0.r(iHashCode6, ra3Var2, xj1Var2, ra3Var2);
                    t58.e(xj1Var, ra3Var2, lu4VarD7);
                    ra3Var2.a0(-741896984);
                    iIntValue2 = ((Number) oy4Var5.getValue()).intValue();
                    i4 = 0;
                    while (i4 < iIntValue2) {
                        if ((i4 + i3) % 2 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        lu4 lu4VarI = nt6.i(iu4Var, 72.0f);
                        if (z2) {
                            int i7 = ef1.k;
                            j = ef1.d;
                        } else {
                            int i8 = ef1.k;
                            j = ef1.e;
                        }
                        int i9 = iIntValue2;
                        int i10 = i4;
                        il3 il3Var3 = il3Var2;
                        lu4 lu4VarD8 = r48.d(lu4VarI, j, il3Var3);
                        int i11 = ef1.k;
                        o70.a(s27.d(lu4VarD8, 1.0f, ef1.c, il3Var3), ra3Var2, 0);
                        i4 = i10 + 1;
                        iIntValue2 = i9;
                        il3Var2 = il3Var3;
                    }
                    ra3Var2.p(false);
                    ra3Var2.p(true);
                }
                ra3Var2.p(false);
                ra3Var2.p(true);
                ra3Var2.p(true);
                ra3Var2.p(true);
                ra3Var2.p(true);
                lu4 lu4VarE2 = nt6.e(nt6.c(iu4Var, 1.0f), fI);
                sn4 sn4VarD5 = o70.d(b30Var, false);
                int iHashCode7 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL7 = ra3Var2.l();
                lu4 lu4VarD9 = x29.d(ra3Var2, lu4VarE2);
                qk1.h.getClass();
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var4, ra3Var2, sn4VarD5);
                t58.e(xj1Var3, ra3Var2, qk5VarL7);
                hi0.r(iHashCode7, ra3Var2, xj1Var2, ra3Var2);
                t58.e(xj1Var, ra3Var2, lu4VarD9);
                i2 = 1;
                ra3Var2.p(true);
            }
            z = false;
            objO30 = new i82(zfVarA, j3, false ? 1 : 0);
            ra3Var2.k0(objO30);
            naa.a(xz2Var, (z83) objO30, ra3Var2, 6);
            ra3Var2.p(true);
            lu4 lu4VarE3 = nt6.e(nt6.c(iu4Var, 1.0f), fI2);
            sn4 sn4VarD6 = o70.d(b30Var, z);
            int iHashCode8 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL8 = ra3Var2.l();
            lu4 lu4VarD10 = x29.d(ra3Var2, lu4VarE3);
            ra3Var2.e0();
            if (ra3Var2.S) {
                e04Var = e04Var2;
                ra3Var2.k(e04Var);
            } else {
                e04Var = e04Var2;
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, sn4VarD6);
            t58.e(xj1Var3, ra3Var2, qk5VarL8);
            hi0.r(iHashCode8, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD10);
            float fF4 = dc2Var.F0(fi5Var15.i());
            float fF5 = dc2Var.F0(fi5Var16.i());
            float fF6 = dc2Var.F0(ed0Var.p);
            float fF7 = dc2Var.F0(ed0Var.q);
            objO = ra3Var2.O();
            if (objO == lo8Var) {
                objO = new s61(11, fi5Var13, fi5Var14);
                ra3Var2.k0(objO);
            }
            lu4 lu4VarK3 = nt6.k(bd9.c(iu4Var, (z83) objO), fF4, fF5);
            sn4 sn4VarD7 = o70.d(ro3.Z, false);
            int iHashCode9 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL9 = ra3Var2.l();
            lu4 lu4VarD11 = x29.d(ra3Var2, lu4VarK3);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, sn4VarD7);
            t58.e(xj1Var3, ra3Var2, qk5VarL9);
            hi0.r(iHashCode9, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD11);
            lu4 lu4VarJ2 = ze9.j(xz2Var, fF7, fF6);
            sn4 sn4VarD8 = o70.d(b30Var, false);
            int iHashCode10 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL10 = ra3Var2.l();
            lu4 lu4VarD12 = x29.d(ra3Var2, lu4VarJ2);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, sn4VarD8);
            t58.e(xj1Var3, ra3Var2, qk5VarL10);
            hi0.r(iHashCode10, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD12);
            hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode11 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL11 = ra3Var2.l();
            lu4 lu4VarD13 = x29.d(ra3Var2, iu4Var);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, hh1VarA2);
            t58.e(xj1Var3, ra3Var2, qk5VarL11);
            hi0.r(iHashCode11, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD13);
            ra3Var2.a0(-1594705491);
            iIntValue = ((Number) oy4Var4.getValue()).intValue();
            while (i3 < iIntValue) {
                f96 f96VarA2 = e96.a(i18.a, ro3.e0, ra3Var2, 0);
                int iHashCode12 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL12 = ra3Var2.l();
                lu4 lu4VarD14 = x29.d(ra3Var2, iu4Var);
                qk1.h.getClass();
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var4, ra3Var2, f96VarA2);
                t58.e(xj1Var3, ra3Var2, qk5VarL12);
                hi0.r(iHashCode12, ra3Var2, xj1Var2, ra3Var2);
                t58.e(xj1Var, ra3Var2, lu4VarD14);
                ra3Var2.a0(-741896984);
                iIntValue2 = ((Number) oy4Var5.getValue()).intValue();
                i4 = 0;
                while (i4 < iIntValue2) {
                    if ((i4 + i3) % 2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    lu4 lu4VarI2 = nt6.i(iu4Var, 72.0f);
                    if (z2) {
                        int i12 = ef1.k;
                        j = ef1.d;
                    } else {
                        int i13 = ef1.k;
                        j = ef1.e;
                    }
                    int i14 = iIntValue2;
                    int i15 = i4;
                    il3 il3Var4 = il3Var2;
                    lu4 lu4VarD15 = r48.d(lu4VarI2, j, il3Var4);
                    int i16 = ef1.k;
                    o70.a(s27.d(lu4VarD15, 1.0f, ef1.c, il3Var4), ra3Var2, 0);
                    i4 = i15 + 1;
                    iIntValue2 = i14;
                    il3Var2 = il3Var4;
                }
                ra3Var2.p(false);
                ra3Var2.p(true);
            }
            ra3Var2.p(false);
            ra3Var2.p(true);
            ra3Var2.p(true);
            ra3Var2.p(true);
            ra3Var2.p(true);
            lu4 lu4VarE4 = nt6.e(nt6.c(iu4Var, 1.0f), fI);
            sn4 sn4VarD9 = o70.d(b30Var, false);
            int iHashCode13 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL13 = ra3Var2.l();
            lu4 lu4VarD16 = x29.d(ra3Var2, lu4VarE4);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, sn4VarD9);
            t58.e(xj1Var3, ra3Var2, qk5VarL13);
            hi0.r(iHashCode13, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD16);
            i2 = 1;
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            i2 = 1;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new m81(ed0Var, qx0Var, i, i2);
        }
    }

    public static final void c(gr1 gr1Var, CancellationException cancellationException) {
        t04 t04Var = (t04) gr1Var.g().Q(m7a.d0);
        if (t04Var != null) {
            t04Var.m(cancellationException);
        } else {
            ev2.i(gr1Var, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static final Object d(n93 n93Var, rp1 rp1Var) {
        cc6 cc6Var = new cc6(rp1Var, rp1Var.i());
        return f58.B(cc6Var, true, cc6Var, n93Var);
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.NotificationsOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 22.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.g(-4.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 6.5f);
        bj5VarI.e(2.49f, 0.0f, 4.0f, 2.02f, 4.0f, 4.5f);
        bj5VarI.o(0.1f);
        bj5VarI.i(2.0f, 2.0f);
        bj5VarI.h(18.0f, 11.0f);
        bj5VarI.e(0.0f, -3.07f, -1.63f, -5.64f, -4.5f, -6.32f);
        bj5VarI.h(13.5f, 4.0f);
        bj5VarI.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        bj5VarI.m(-1.5f, 0.67f, -1.5f, 1.5f);
        bj5VarI.o(0.68f);
        bj5VarI.e(-0.24f, 0.06f, -0.47f, 0.15f, -0.69f, 0.23f);
        bj5VarI.i(1.64f, 1.64f);
        bj5VarI.e(0.18f, -0.02f, 0.36f, -0.05f, 0.55f, -0.05f);
        hi0.y(bj5VarI, 5.41f, 3.35f, 4.0f, 4.76f);
        bj5VarI.i(2.81f, 2.81f);
        bj5VarI.d(6.29f, 8.57f, 6.0f, 9.74f, 6.0f, 11.0f);
        bj5VarI.o(5.0f);
        bj5VarI.i(-2.0f, 2.0f);
        bj5VarI.o(1.0f);
        bj5VarI.g(14.24f);
        bj5VarI.i(1.74f, 1.74f);
        j33.x(bj5VarI, 1.41f, -1.41f, 5.41f, 3.35f);
        bj5VarI.j(16.0f, 17.0f);
        bj5VarI.h(8.0f, 17.0f);
        bj5VarI.o(-6.0f);
        bj5VarI.e(0.0f, -0.68f, 0.12f, -1.32f, 0.34f, -1.9f);
        hi0.A(bj5VarI, 16.0f, 16.76f, 16.0f, 17.0f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final boolean f(gr1 gr1Var) {
        t04 t04Var = (t04) gr1Var.g().Q(m7a.d0);
        if (t04Var != null) {
            return t04Var.h();
        }
        return true;
    }

    public static boolean g(byte b) {
        return b > -65;
    }
}
