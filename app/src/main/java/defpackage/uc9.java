package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc9 {
    public static kt3 a;

    public static final void a(float f, int i, int i2, long j, ra3 ra3Var, lu4 lu4Var) {
        int i3;
        lu4 lu4Var2;
        float f2;
        long j2;
        long jB;
        float f3;
        float fB;
        ra3Var.c0(-1249392198);
        if ((i & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && ra3Var.e(j)) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= ra3Var.c(f) ? 256 : 128;
        }
        int i5 = i3 | 3072;
        if (ra3Var.R(i5 & 1, (i5 & 1171) != 1170)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                jB = (i2 & 2) != 0 ? ef1.b(0.12f, ((ef1) ((og1) ra3Var.j(qg1.a)).k.getValue()).a) : j;
                f3 = i4 != 0 ? 1.0f : f;
            } else {
                ra3Var.U();
                f3 = f;
                jB = j;
            }
            ra3Var.q();
            if (ch2.b(f3, 0.0f)) {
                ra3Var.a0(-455979798);
                fB = 1.0f / ((dc2) ra3Var.j(ol1.h)).b();
                ra3Var.p(false);
            } else {
                ra3Var.a0(-455913241);
                ra3Var.p(false);
                fB = f3;
            }
            lu4Var2 = lu4Var;
            o70.a(r48.d(nt6.e(nt6.c(lu4Var2.c(iu4.b), 1.0f), fB), jB, ej9.a), ra3Var, 0);
            j2 = jB;
            f2 = f3;
        } else {
            lu4Var2 = lu4Var;
            ra3Var.U();
            f2 = f;
            j2 = j;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new wf2(lu4Var2, j2, f2, i, i2);
        }
    }

    public static final void b(final us6 us6Var, final er3 er3Var, final boolean z, final boolean z2, final int i, final long j, final long j2, final long j3, final lu4 lu4Var, ra3 ra3Var, final int i2) {
        int i3;
        m40 m40Var;
        ra3Var.c0(-103100138);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? ra3Var.f(us6Var) : ra3Var.h(us6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.d(er3Var.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.g(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.d(i) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ra3Var.e(j) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i2) == 0) {
            i3 |= ra3Var.e(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= ra3Var.e(j3) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 67108864 : 33554432;
        }
        if (ra3Var.R(i3 & 1, (38347923 & i3) != 38347922)) {
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z3 = ra3Var.S;
            x83 x83Var = u64.M0;
            if (z3) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            int i4 = i3 >> 3;
            bu1 bu1VarB = wd5.b(er3Var, ra3Var, i4 & 14);
            xz2 xz2Var = nt6.c;
            sn4 sn4VarD2 = o70.d(ro3.Z, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, xz2Var);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            x79.a(us6Var.n, null, !z2, i, i29.c(-173600708, new h75(0, j, er3Var, bu1VarB), ra3Var), ra3Var, (i4 & 7168) | 24576, 2);
            if (z) {
                ra3Var.a0(-1840166983);
                zg5 zg5VarB = r89.b(R.drawable.ic_android_mini_24, ra3Var, 0);
                qq qqVar = us6Var.p;
                boolean z4 = (qqVar != null ? qqVar.b : null) != null;
                ye yeVar = qqVar != null ? qqVar.b : null;
                if (yeVar == null) {
                    ra3Var.a0(-1839925835);
                    ra3Var.p(false);
                    m40Var = null;
                } else {
                    ra3Var.a0(-1839925834);
                    boolean zF = ra3Var.f(yeVar);
                    Object objO = ra3Var.O();
                    if (zF || objO == wk1.a) {
                        objO = new m40(yeVar);
                        ra3Var.k0(objO);
                    }
                    m40Var = (m40) objO;
                    ra3Var.p(false);
                }
                zg5 zg5Var = m40Var != null ? m40Var : zg5VarB;
                lu4 lu4VarI = nt6.i(iu4.b, 24.0f);
                s86 s86Var = t86.a;
                lu4 lu4VarD3 = s27.d(r48.d(ln8.e(lu4VarI, s86Var), j2, ej9.a), 2.0f, j2, s86Var);
                float f = z4 ? 1.0f : 0.75f;
                e5a.b(zg5Var, null, t70.a.a(g0a.b(lu4VarD3, f, f), ro3.d0), null, z4 ? yo1.a : yo1.b, 0.0f, z4 ? null : new o40(5, j3), ra3Var, 56, 40);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1838776416);
                ra3Var.p(false);
            }
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: i75
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i2 | 1);
                    uc9.b(us6Var, er3Var, z, z2, i, j, j2, j3, lu4Var, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x024c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0258  */
    /* JADX WARN: Code duplicated, block: B:146:0x025a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0268  */
    /* JADX WARN: Code duplicated, block: B:155:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:156:0x02da  */
    /* JADX WARN: Code duplicated, block: B:159:0x030f  */
    /* JADX WARN: Code duplicated, block: B:160:0x0313  */
    /* JADX WARN: Code duplicated, block: B:163:0x0332  */
    /* JADX WARN: Code duplicated, block: B:165:0x033c  */
    /* JADX WARN: Code duplicated, block: B:166:0x033e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0351  */
    /* JADX WARN: Code duplicated, block: B:172:0x0378  */
    /* JADX WARN: Code duplicated, block: B:174:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:175:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:178:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:180:0x040c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0435  */
    /* JADX WARN: Code duplicated, block: B:186:0x0464  */
    /* JADX WARN: Code duplicated, block: B:187:0x046a  */
    /* JADX WARN: Code duplicated, block: B:190:0x049e  */
    /* JADX WARN: Code duplicated, block: B:191:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:194:0x04be  */
    /* JADX WARN: Code duplicated, block: B:195:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:198:0x0561  */
    /* JADX WARN: Code duplicated, block: B:199:0x0570  */
    /* JADX WARN: Code duplicated, block: B:203:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:205:0x0655  */
    public static final void c(final boolean z, final boolean z2, final long j, final er3 er3Var, final p11 p11Var, final boolean z3, final int i, final h21 h21Var, final us6 us6Var, final float f, float f2, final z83 z83Var, final x83 x83Var, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        int i5;
        float f3;
        ra3 ra3Var2;
        lo8 lo8Var;
        Object obj;
        String str;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objO;
        x83 x83Var2;
        int i6;
        lo8 lo8Var2;
        ij1 ij1VarC;
        h21 h21Var2;
        er3 er3Var2;
        int i7;
        e04 e04Var;
        iu4 iu4Var;
        int i8;
        Object objO2;
        e04 e04Var2;
        String str2;
        iu4 iu4Var2;
        us6 us6Var2;
        ye yeVar;
        iu4 iu4Var3;
        boolean z7;
        ra3 ra3Var3;
        ra3 ra3Var4;
        ra3 ra3Var5;
        String str3;
        ra3 ra3Var6 = ra3Var;
        us6Var.getClass();
        z83Var.getClass();
        x83Var.getClass();
        ra3Var6.c0(165364463);
        if ((i2 & 6) == 0) {
            i4 = (ra3Var6.g(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var6.g(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var6.e(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var6.d(er3Var.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var6.d(p11Var.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= ra3Var6.g(z3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= ra3Var6.d(i) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= ra3Var6.d(h21Var.ordinal()) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= (i2 & 134217728) == 0 ? ra3Var6.f(us6Var) : ra3Var6.h(us6Var) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= ra3Var6.c(f) ? 536870912 : 268435456;
        }
        int i9 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (ra3Var6.c(f2) ? 4 : 2);
        } else {
            i5 = i3;
        }
        int i10 = i5 | (ra3Var6.h(z83Var) ? 32 : 16);
        if ((i3 & 384) == 0) {
            i10 |= ra3Var6.h(x83Var) ? 256 : 128;
        }
        if (ra3Var6.R(i9 & 1, ((i9 & 306783379) == 306783378 && (i10 & 147) == 146) ? false : true)) {
            iu4 iu4Var4 = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var4, 1.0f), 3);
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var6, 0);
            int iHashCode = Long.hashCode(ra3Var6.T);
            qk5 qk5VarL = ra3Var6.l();
            lu4 lu4VarD = x29.d(ra3Var6, lu4VarP);
            qk1.h.getClass();
            ra3Var6.e0();
            boolean z8 = ra3Var6.S;
            e04 e04Var3 = u64.M0;
            if (z8) {
                ra3Var6.k(e04Var3);
            } else {
                ra3Var6.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var6, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var6, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var6, numValueOf);
            t58.d(ra3Var6);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var6, lu4VarD);
            Context context = (Context) ra3Var6.j(id.b);
            pg1 pg1Var = (pg1) ra3Var6.j(xq7.a);
            Object objO3 = ra3Var6.O();
            lo8 lo8Var3 = wk1.a;
            if (objO3 == lo8Var3) {
                vm0.a();
                objO3 = a5a.k(350);
                ra3Var6.k0(objO3);
            }
            final oy4 oy4Var = (oy4) objO3;
            hf1 hf1VarD = pg1Var.d(Long.valueOf(j));
            final qz6 qz6VarB = at6.b(hf1VarD.c(z), null, "colorOne", ra3Var6, 384, 10);
            final qz6 qz6VarB2 = at6.b(hf1VarD.d(z), null, null, ra3Var, 0, 14);
            final qz6 qz6VarB3 = at6.b(hf1VarD.b(z), null, null, ra3Var, 0, 14);
            String str4 = us6Var.h;
            int i11 = i9 & 234881024;
            boolean z9 = i11 == 67108864 || ((i9 & 134217728) != 0 && ra3Var.f(us6Var));
            Object objO4 = ra3Var.O();
            if (z9) {
                lo8Var = lo8Var3;
            } else {
                lo8Var = lo8Var3;
                obj = objO4;
                if (objO4 == lo8Var) {
                }
                str = (String) obj;
                if (i11 != 67108864 || ((i9 & 134217728) != 0 && ra3Var.h(us6Var))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zH = z4 | ra3Var.h(context);
                if ((i10 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zH | z5;
                objO = ra3Var.O();
                if (z6 || objO == lo8Var) {
                    objO = new e5(25, us6Var, context, x83Var);
                    ra3Var.k0(objO);
                }
                x83Var2 = (x83) objO;
                i6 = i10;
                lo8Var2 = lo8Var;
                ij1VarC = i29.c(-671137553, new o93() { // from class: j75
                    @Override // defpackage.o93
                    public final Object h(Object obj2, Object obj3, Object obj4) {
                        lu4 lu4Var = (lu4) obj2;
                        ra3 ra3Var7 = (ra3) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        lu4Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ra3Var7.f(lu4Var) ? 4 : 2;
                        }
                        if (ra3Var7.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                            uc9.b(us6Var, er3Var, z3, z2, ((Number) oy4Var.getValue()).intValue(), ((ef1) qz6VarB.getValue()).a, uc9.d(qz6VarB2), ((ef1) qz6VarB3.getValue()).a, lu4Var, ra3Var7, 8 | ((iIntValue << 24) & 234881024));
                        } else {
                            ra3Var7.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var);
                lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4Var4, 1.0f), 3), 0.0f, f2, 0.0f, 0.0f, 13);
                sn4 sn4VarD = o70.d(ro3.V, false);
                int iHashCode2 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL2 = ra3Var.l();
                lu4 lu4VarD2 = x29.d(ra3Var, lu4VarM);
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var3);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var, ra3Var, sn4VarD);
                t58.e(xj1Var2, ra3Var, qk5VarL2);
                hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
                t58.e(xj1Var4, ra3Var, lu4VarD2);
                lu4 lu4VarP2 = nt6.p(iu4Var4, 3);
                hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var, 0);
                int iHashCode3 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL3 = ra3Var.l();
                lu4 lu4VarD3 = x29.d(ra3Var, lu4VarP2);
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var3);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var, ra3Var, hh1VarA2);
                t58.e(xj1Var2, ra3Var, qk5VarL3);
                hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
                t58.e(xj1Var4, ra3Var, lu4VarD3);
                h21Var2 = h21.W;
                er3Var2 = er3.U;
                if (h21Var == h21Var2) {
                    ra3Var.a0(-784306436);
                    String str5 = us6Var.c;
                    if (str4 == null) {
                        str3 = "";
                    } else {
                        str3 = str4;
                    }
                    ye yeVar2 = us6Var.o;
                    long j2 = ((ef1) qz6VarB.getValue()).a;
                    long jD = d(qz6VarB2);
                    if (er3Var == er3Var2) {
                        ij1VarC = null;
                    }
                    r79.b(str5, str3, str, yeVar2, j2, jD, i, f, x83Var2, ij1VarC, ra3Var, (i9 & 3670016) | ((i9 >> 6) & 29360128));
                    ra3Var.p(false);
                    z7 = false;
                    iu4Var3 = iu4Var4;
                    ra3Var4 = ra3Var;
                    us6Var2 = us6Var;
                } else {
                    ra3Var.a0(1775841457);
                    lu4 lu4VarM2 = ze9.m(nt6.p(iu4Var4, 3), f, 0.0f, f, 0.0f, 10);
                    a30 a30Var = ro3.e0;
                    is isVar = i18.a;
                    f96 f96VarA = e96.a(isVar, a30Var, ra3Var, 0);
                    int iHashCode4 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL4 = ra3Var.l();
                    lu4 lu4VarD4 = x29.d(ra3Var, lu4VarM2);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var3);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, f96VarA);
                    t58.e(xj1Var2, ra3Var, qk5VarL4);
                    hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD4);
                    if (er3Var != er3Var2) {
                        ra3Var.a0(975510533);
                        i7 = 48;
                        e04Var = e04Var3;
                        iu4Var = iu4Var4;
                        i8 = 0;
                        ij1VarC.h(nt6.i(ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), st6.m), ra3Var, 48);
                        ra3Var.p(false);
                    } else {
                        i7 = 48;
                        e04Var = e04Var3;
                        iu4Var = iu4Var4;
                        i8 = 0;
                        ra3Var.a0(176224589);
                        ra3Var.p(false);
                    }
                    lu4 lu4VarP3 = nt6.p(nt6.c(iu4Var, 1.0f), 3);
                    objO2 = ra3Var.O();
                    if (objO2 == lo8Var2) {
                        objO2 = hi0.e(ra3Var);
                    }
                    lu4 lu4VarA = u58.a(lu4VarP3, (nx4) objO2, null, false, null, x83Var2, 28);
                    hh1 hh1VarA3 = gh1.a(jsVar, z20Var, ra3Var, i8);
                    int iHashCode5 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL5 = ra3Var.l();
                    lu4 lu4VarD5 = x29.d(ra3Var, lu4VarA);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        e04Var2 = e04Var;
                        ra3Var.k(e04Var2);
                    } else {
                        e04Var2 = e04Var;
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, hh1VarA3);
                    t58.e(xj1Var2, ra3Var, qk5VarL5);
                    hi0.r(iHashCode5, ra3Var, r3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD5);
                    lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                    f96 f96VarA2 = e96.a(isVar, ro3.g0, ra3Var, i7);
                    int iHashCode6 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL6 = ra3Var.l();
                    lu4 lu4VarD6 = x29.d(ra3Var, lu4VarC);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var2);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, f96VarA2);
                    t58.e(xj1Var2, ra3Var, qk5VarL6);
                    hi0.r(iHashCode6, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD6);
                    lu4 lu4VarC2 = hi0.c(1.0f, nt6.p(iu4Var, 3), true);
                    if (str4 == null) {
                        str2 = "";
                    } else {
                        str2 = str4;
                    }
                    i07 i07Var = jn4.a;
                    iu4Var2 = iu4Var;
                    nc7.b(str2, lu4VarC2, ((ef1) qz6VarB.getValue()).a, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ze9.n(((hn4) ra3Var.j(i07Var)).b.j, i), ra3Var, 0, 24960, 110584);
                    ra3Var.p(true);
                    nc7.b(str, nt6.c(nt6.p(ze9.m(iu4Var2, 0.0f, 4.0f, 0.0f, 0.0f, 13), 3), 1.0f), d(qz6VarB2), null, 0L, n63.a0, null, 0L, null, 0L, 2, false, 5, 0, ze9.n(((hn4) ra3Var.j(i07Var)).b.h, i), ra3Var, 1572864, 24960, 110520);
                    us6Var2 = us6Var;
                    yeVar = us6Var2.o;
                    if (yeVar == null) {
                        ra3Var.a0(-1408209643);
                        ra3Var.p(false);
                        z7 = false;
                        ra3Var3 = ra3Var;
                        iu4Var3 = iu4Var2;
                    } else {
                        ra3Var.a0(-1408209642);
                        iu4Var3 = iu4Var2;
                        z7 = false;
                        e5a.b(new m40(yeVar), null, r48.d(ln8.e(nt6.e(ze9.m(iu4Var2, 0.0f, 4.0f, 0.0f, 0.0f, 13), 72.0f), t86.b(8.0f)), ((ef1) qz6VarB.getValue()).a, ej9.a), null, yo1.a, 0.0f, null, ra3Var, 24632, 104);
                        ra3 ra3Var7 = ra3Var;
                        ra3Var7.p(false);
                        ra3Var3 = ra3Var7;
                    }
                    uq1.s(ra3Var3, true, true, z7);
                    ra3Var4 = ra3Var3;
                }
                if (us6Var2.q.isEmpty()) {
                    ra3 ra3Var8 = ra3Var4;
                    ra3Var8.a0(-779546882);
                    f3 = f2;
                    h5a.b(ra3Var8, nt6.c(nt6.e(iu4Var3, f3), 1.0f));
                    ra3Var8.p(z7);
                    ra3Var5 = ra3Var8;
                } else {
                    ra3Var4.a0(-780459460);
                    int i12 = i6 << 15;
                    r59.a(true, us6Var2.r, us6Var2.q, new b75(((ef1) qz6VarB3.getValue()).a, d(qz6VarB2), ((ef1) qz6VarB3.getValue()).a, ((ef1) qz6VarB2.getValue()).a, ((ef1) qz6VarB2.getValue()).a, ef1.b(0.5f, ((ef1) qz6VarB2.getValue()).a), ef1.b(0.5f, ((ef1) qz6VarB2.getValue()).a), p11Var, i), f, z83Var, x83Var, ra3Var, (57344 & (i9 >> 15)) | 70 | (i12 & 3670016) | (i12 & 29360128));
                    ra3 ra3Var9 = ra3Var;
                    ra3Var9.p(false);
                    f3 = f2;
                    ra3Var5 = ra3Var9;
                }
                uq1.s(ra3Var5, true, true, true);
                ra3Var2 = ra3Var5;
            }
            String str6 = us6Var.k;
            boolean zG = r27.G(str6);
            String str7 = str6;
            if (zG) {
                str7 = us6Var.j;
            }
            ra3Var.k0(str7);
            obj = str7;
            str = (String) obj;
            if (i11 != 67108864) {
                z4 = true;
            } else {
                z4 = true;
            }
            boolean zH2 = z4 | ra3Var.h(context);
            if ((i10 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = zH2 | z5;
            objO = ra3Var.O();
            if (z6) {
                objO = new e5(25, us6Var, context, x83Var);
                ra3Var.k0(objO);
            } else {
                objO = new e5(25, us6Var, context, x83Var);
                ra3Var.k0(objO);
            }
            x83Var2 = (x83) objO;
            i6 = i10;
            lo8Var2 = lo8Var;
            ij1VarC = i29.c(-671137553, new o93() { // from class: j75
                @Override // defpackage.o93
                public final Object h(Object obj2, Object obj3, Object obj4) {
                    lu4 lu4Var = (lu4) obj2;
                    ra3 ra3Var10 = (ra3) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    lu4Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var10.f(lu4Var) ? 4 : 2;
                    }
                    if (ra3Var10.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        uc9.b(us6Var, er3Var, z3, z2, ((Number) oy4Var.getValue()).intValue(), ((ef1) qz6VarB.getValue()).a, uc9.d(qz6VarB2), ((ef1) qz6VarB3.getValue()).a, lu4Var, ra3Var10, 8 | ((iIntValue << 24) & 234881024));
                    } else {
                        ra3Var10.U();
                    }
                    return mm7.a;
                }
            }, ra3Var);
            lu4 lu4VarM3 = ze9.m(nt6.p(nt6.c(iu4Var4, 1.0f), 3), 0.0f, f2, 0.0f, 0.0f, 13);
            sn4 sn4VarD2 = o70.d(ro3.V, false);
            int iHashCode7 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL7 = ra3Var.l();
            lu4 lu4VarD7 = x29.d(ra3Var, lu4VarM3);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var3);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL7);
            hi0.r(iHashCode7, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD7);
            lu4 lu4VarP4 = nt6.p(iu4Var4, 3);
            hh1 hh1VarA4 = gh1.a(jsVar, z20Var, ra3Var, 0);
            int iHashCode8 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL8 = ra3Var.l();
            lu4 lu4VarD8 = x29.d(ra3Var, lu4VarP4);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var3);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA4);
            t58.e(xj1Var2, ra3Var, qk5VarL8);
            hi0.r(iHashCode8, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD8);
            h21Var2 = h21.W;
            er3Var2 = er3.U;
            if (h21Var == h21Var2) {
                ra3Var.a0(-784306436);
                String str8 = us6Var.c;
                if (str4 == null) {
                    str3 = "";
                } else {
                    str3 = str4;
                }
                ye yeVar3 = us6Var.o;
                long j3 = ((ef1) qz6VarB.getValue()).a;
                long jD2 = d(qz6VarB2);
                if (er3Var == er3Var2) {
                    ij1VarC = null;
                }
                r79.b(str8, str3, str, yeVar3, j3, jD2, i, f, x83Var2, ij1VarC, ra3Var, (i9 & 3670016) | ((i9 >> 6) & 29360128));
                ra3Var.p(false);
                z7 = false;
                iu4Var3 = iu4Var4;
                ra3Var4 = ra3Var;
                us6Var2 = us6Var;
            } else {
                ra3Var.a0(1775841457);
                lu4 lu4VarM4 = ze9.m(nt6.p(iu4Var4, 3), f, 0.0f, f, 0.0f, 10);
                a30 a30Var2 = ro3.e0;
                is isVar2 = i18.a;
                f96 f96VarA3 = e96.a(isVar2, a30Var2, ra3Var, 0);
                int iHashCode9 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL9 = ra3Var.l();
                lu4 lu4VarD9 = x29.d(ra3Var, lu4VarM4);
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var3);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var, ra3Var, f96VarA3);
                t58.e(xj1Var2, ra3Var, qk5VarL9);
                hi0.r(iHashCode9, ra3Var, xj1Var3, ra3Var);
                t58.e(xj1Var4, ra3Var, lu4VarD9);
                if (er3Var != er3Var2) {
                    ra3Var.a0(975510533);
                    i7 = 48;
                    e04Var = e04Var3;
                    iu4Var = iu4Var4;
                    i8 = 0;
                    ij1VarC.h(nt6.i(ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), st6.m), ra3Var, 48);
                    ra3Var.p(false);
                } else {
                    i7 = 48;
                    e04Var = e04Var3;
                    iu4Var = iu4Var4;
                    i8 = 0;
                    ra3Var.a0(176224589);
                    ra3Var.p(false);
                }
                lu4 lu4VarP5 = nt6.p(nt6.c(iu4Var, 1.0f), 3);
                objO2 = ra3Var.O();
                if (objO2 == lo8Var2) {
                    objO2 = hi0.e(ra3Var);
                }
                lu4 lu4VarA2 = u58.a(lu4VarP5, (nx4) objO2, null, false, null, x83Var2, 28);
                hh1 hh1VarA5 = gh1.a(jsVar, z20Var, ra3Var, i8);
                int iHashCode10 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL10 = ra3Var.l();
                lu4 lu4VarD10 = x29.d(ra3Var, lu4VarA2);
                ra3Var.e0();
                if (ra3Var.S) {
                    e04Var2 = e04Var;
                    ra3Var.k(e04Var2);
                } else {
                    e04Var2 = e04Var;
                    ra3Var.n0();
                }
                t58.e(xj1Var, ra3Var, hh1VarA5);
                t58.e(xj1Var2, ra3Var, qk5VarL10);
                hi0.r(iHashCode10, ra3Var, r3, ra3Var);
                t58.e(xj1Var4, ra3Var, lu4VarD10);
                lu4 lu4VarC3 = nt6.c(iu4Var, 1.0f);
                f96 f96VarA4 = e96.a(isVar2, ro3.g0, ra3Var, i7);
                int iHashCode11 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL11 = ra3Var.l();
                lu4 lu4VarD11 = x29.d(ra3Var, lu4VarC3);
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var2);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var, ra3Var, f96VarA4);
                t58.e(xj1Var2, ra3Var, qk5VarL11);
                hi0.r(iHashCode11, ra3Var, xj1Var3, ra3Var);
                t58.e(xj1Var4, ra3Var, lu4VarD11);
                lu4 lu4VarC4 = hi0.c(1.0f, nt6.p(iu4Var, 3), true);
                if (str4 == null) {
                    str2 = "";
                } else {
                    str2 = str4;
                }
                i07 i07Var2 = jn4.a;
                iu4Var2 = iu4Var;
                nc7.b(str2, lu4VarC4, ((ef1) qz6VarB.getValue()).a, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ze9.n(((hn4) ra3Var.j(i07Var2)).b.j, i), ra3Var, 0, 24960, 110584);
                ra3Var.p(true);
                nc7.b(str, nt6.c(nt6.p(ze9.m(iu4Var2, 0.0f, 4.0f, 0.0f, 0.0f, 13), 3), 1.0f), d(qz6VarB2), null, 0L, n63.a0, null, 0L, null, 0L, 2, false, 5, 0, ze9.n(((hn4) ra3Var.j(i07Var2)).b.h, i), ra3Var, 1572864, 24960, 110520);
                us6Var2 = us6Var;
                yeVar = us6Var2.o;
                if (yeVar == null) {
                    ra3Var.a0(-1408209643);
                    ra3Var.p(false);
                    z7 = false;
                    ra3Var3 = ra3Var;
                    iu4Var3 = iu4Var2;
                } else {
                    ra3Var.a0(-1408209642);
                    iu4Var3 = iu4Var2;
                    z7 = false;
                    e5a.b(new m40(yeVar), null, r48.d(ln8.e(nt6.e(ze9.m(iu4Var2, 0.0f, 4.0f, 0.0f, 0.0f, 13), 72.0f), t86.b(8.0f)), ((ef1) qz6VarB.getValue()).a, ej9.a), null, yo1.a, 0.0f, null, ra3Var, 24632, 104);
                    ra3 ra3Var10 = ra3Var;
                    ra3Var10.p(false);
                    ra3Var3 = ra3Var10;
                }
                uq1.s(ra3Var3, true, true, z7);
                ra3Var4 = ra3Var3;
            }
            if (us6Var2.q.isEmpty()) {
                ra3Var4.a0(-780459460);
                int i13 = i6 << 15;
                r59.a(true, us6Var2.r, us6Var2.q, new b75(((ef1) qz6VarB3.getValue()).a, d(qz6VarB2), ((ef1) qz6VarB3.getValue()).a, ((ef1) qz6VarB2.getValue()).a, ((ef1) qz6VarB2.getValue()).a, ef1.b(0.5f, ((ef1) qz6VarB2.getValue()).a), ef1.b(0.5f, ((ef1) qz6VarB2.getValue()).a), p11Var, i), f, z83Var, x83Var, ra3Var, (57344 & (i9 >> 15)) | 70 | (i13 & 3670016) | (i13 & 29360128));
                ra3 ra3Var11 = ra3Var;
                ra3Var11.p(false);
                f3 = f2;
                ra3Var5 = ra3Var11;
            } else {
                ra3 ra3Var12 = ra3Var4;
                ra3Var12.a0(-779546882);
                f3 = f2;
                h5a.b(ra3Var12, nt6.c(nt6.e(iu4Var3, f3), 1.0f));
                ra3Var12.p(z7);
                ra3Var5 = ra3Var12;
            }
            uq1.s(ra3Var5, true, true, true);
            ra3Var2 = ra3Var5;
        } else {
            f3 = f2;
            ra3Var6.U();
            ra3Var2 = ra3Var6;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final float f4 = f3;
            m16VarT.d = new n93() { // from class: k75
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iJ = hv9.j(i2 | 1);
                    int iJ2 = hv9.j(i3);
                    uc9.c(z, z2, j, er3Var, p11Var, z3, i, h21Var, us6Var, f, f4, z83Var, x83Var, (ra3) obj2, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final long d(qz6 qz6Var) {
        return ((ef1) qz6Var.getValue()).a;
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.PlayArrow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(10.0f, 8.64f, 15.27f, 12.0f);
        bj5VarK.h(10.0f, 15.36f);
        bj5VarK.n(8.64f);
        bj5VarK.j(8.0f, 5.0f);
        bj5VarK.o(14.0f);
        j33.x(bj5VarK, 11.0f, -7.0f, 8.0f, 5.0f);
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
