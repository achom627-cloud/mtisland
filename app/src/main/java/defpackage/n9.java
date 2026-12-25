package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n9 {
    public static final wf5 a = ze9.d(0.0f, 0.0f, 0.0f, 16.0f, 7);
    public static final wf5 b = ze9.d(0.0f, 0.0f, 0.0f, 16.0f, 7);

    public static final void a(final ij1 ij1Var, lu4 lu4Var, final n93 n93Var, final n93 n93Var2, final n93 n93Var3, final mo6 mo6Var, final long j, final long j2, final long j3, final long j4, final long j5, ra3 ra3Var, final int i) {
        final lu4 lu4Var2;
        ra3Var.c0(1378716401);
        int i2 = i | 48 | (ra3Var.h(n93Var) ? 256 : 128) | (ra3Var.h(n93Var2) ? 2048 : 1024) | (ra3Var.h(n93Var3) ? 16384 : 8192) | (ra3Var.f(mo6Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.e(j) ? 1048576 : 524288) | (ra3Var.c(0.0f) ? 8388608 : 4194304) | (ra3Var.e(j2) ? 67108864 : 33554432) | (ra3Var.e(j3) ? 536870912 : 268435456);
        if (ra3Var.R(i2 & 1, ((i2 & 306783379) == 306783378 && (((ra3Var.e(j4) ? (char) 4 : (char) 2) | (ra3Var.e(j5) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            ij1 ij1VarC = i29.c(-652798794, new n93() { // from class: l9
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    hd7 hd7VarG;
                    ra3 ra3Var2 = (ra3) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    int i3 = 1;
                    byte b2 = 0;
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        ji5 ji5Var = sr5.a;
                        float f = ((Boolean) ji5Var.getValue()).booleanValue() ? 20.0f : 24.0f;
                        lu4 lu4VarH = ze9.h(iu4.b, new wf5(f, f, f, f));
                        hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        lu4 lu4VarD = x29.d(ra3Var2, lu4VarH);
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
                        t58.e(xj1Var, ra3Var2, hh1VarA);
                        xj1 xj1Var2 = m7a.Z;
                        t58.e(xj1Var2, ra3Var2, qk5VarL);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        xj1 xj1Var3 = m7a.b0;
                        t58.e(xj1Var3, ra3Var2, numValueOf);
                        t58.d(ra3Var2);
                        xj1 xj1Var4 = m7a.Y;
                        t58.e(xj1Var4, ra3Var2, lu4VarD);
                        n93 n93Var4 = n93Var;
                        if (n93Var4 == null) {
                            ra3Var2.a0(346092326);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(346092327);
                            e39.a(ao1.a.a(new ef1(j3)), i29.c(-1128150638, new f9(n93Var4, i3, b2), ra3Var2), ra3Var2, 56);
                            ra3Var2.p(false);
                        }
                        n93 n93Var5 = n93Var2;
                        if (n93Var5 == null) {
                            ra3Var2.a0(346408309);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(346408310);
                            if (((Boolean) ji5Var.getValue()).booleanValue()) {
                                ra3Var2.a0(1812109189);
                                hd7VarG = hd7.a(((hn4) ra3Var2.j(jn4.a)).b.f, 0L, jaa.f(20), null, null, 0L, jaa.f(26), null, null, 0, 16646141);
                                ra3Var2.p(false);
                            } else {
                                ra3Var2.a0(1812321322);
                                hd7VarG = xu9.g(8, ra3Var2);
                                ra3Var2.p(false);
                            }
                            ys9.a(j4, hd7VarG, i29.c(71284337, new e9(n93Var4, n93Var5, b2), ra3Var2), ra3Var2, 384);
                            ra3Var2.p(false);
                        }
                        n93 n93Var6 = n93Var3;
                        if (n93Var6 == null) {
                            ra3Var2.a0(347551589);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(347551590);
                            ys9.a(j5, xu9.g(1, ra3Var2), i29.c(705583346, new f9(n93Var6, b2, b2), ra3Var2), ra3Var2, 384);
                            ra3Var2.p(false);
                        }
                        bl3 bl3Var = new bl3(ro3.j0);
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode2 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL2 = ra3Var2.l();
                        lu4 lu4VarD2 = x29.d(ra3Var2, bl3Var);
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var, ra3Var2, sn4VarD);
                        t58.e(xj1Var2, ra3Var2, qk5VarL2);
                        hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                        t58.e(xj1Var4, ra3Var2, lu4VarD2);
                        ys9.a(j2, xu9.g(9, ra3Var2), ij1Var, ra3Var2, 0);
                        ra3Var2.p(true);
                        ra3Var2.p(true);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var);
            int i3 = i2 >> 12;
            int i4 = (i3 & 896) | (i3 & 112) | 12582918 | ((i2 >> 9) & 57344);
            iu4 iu4Var = iu4.b;
            l57.a(iu4Var, mo6Var, j, 0L, 0.0f, 0.0f, null, ij1VarC, ra3Var, i4, 104);
            lu4Var2 = iu4Var;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(lu4Var2, n93Var, n93Var2, n93Var3, mo6Var, j, j2, j3, j4, j5, i) { // from class: m9
                public final /* synthetic */ lu4 V;
                public final /* synthetic */ n93 W;
                public final /* synthetic */ n93 X;
                public final /* synthetic */ n93 Y;
                public final /* synthetic */ mo6 Z;
                public final /* synthetic */ long a0;
                public final /* synthetic */ long b0;
                public final /* synthetic */ long c0;
                public final /* synthetic */ long d0;
                public final /* synthetic */ long e0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(7);
                    n9.a(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final float f, final ij1 ij1Var, ra3 ra3Var, final int i) {
        d64 d64Var;
        ra3Var.c0(-917637668);
        int i2 = (ra3Var.c(8.0f) ? 4 : 2) | i | (ra3Var.c(f) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            i07 i07Var = ol1.n;
            d64 d64Var2 = (d64) ra3Var.j(i07Var);
            int iOrdinal = d64Var2.ordinal();
            if (iOrdinal == 0) {
                d64Var = d64.V;
            } else {
                if (iOrdinal != 1) {
                    ev2.m();
                    return;
                }
                d64Var = d64.U;
            }
            e39.a(i07Var.a(d64Var), i29.c(-1986402020, new g9(f, d64Var2, ij1Var), ra3Var), ra3Var, 56);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(f, ij1Var, i) { // from class: h9
                public final /* synthetic */ float U;
                public final /* synthetic */ ij1 V;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(385);
                    n9.b(this.U, this.V, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(final x83 x83Var, final ij1 ij1Var, final lu4 lu4Var, final n93 n93Var, final n93 n93Var2, final n93 n93Var3, final n93 n93Var4, final mo6 mo6Var, final long j, final long j2, final long j3, final long j4, final qd2 qd2Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        ij1 ij1Var2;
        n93 n93Var5;
        int i4;
        ra3Var.c0(-867616355);
        if ((i & 6) == 0) {
            i3 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            ij1Var2 = ij1Var;
            i3 |= ra3Var.h(ij1Var2) ? 32 : 16;
        } else {
            ij1Var2 = ij1Var;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            n93Var5 = n93Var;
            i3 |= ra3Var.h(n93Var5) ? 2048 : 1024;
        } else {
            n93Var5 = n93Var;
        }
        if ((i & 24576) == 0) {
            i3 |= ra3Var.h(n93Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= ra3Var.h(n93Var3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i & 1572864) == 0) {
            i3 |= ra3Var.h(n93Var4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= ra3Var.f(mo6Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= ra3Var.e(j) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ra3Var.e(j2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (ra3Var.e(j3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.e(j4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.c(0.0f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.f(qd2Var) ? 2048 : 1024;
        }
        int i5 = i4;
        if (ra3Var.R(i3 & 1, ((i3 & 306783379) == 306783378 && (i5 & 1171) == 1170) ? false : true)) {
            final ij1 ij1Var3 = ij1Var2;
            final n93 n93Var6 = n93Var5;
            d(x83Var, lu4Var, qd2Var, i29.c(527420759, new n93() { // from class: d9
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ra3 ra3Var2 = (ra3) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    int i6 = 0;
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        n9.a(i29.c(1367541877, new j9(ij1Var3, n93Var6, i6), ra3Var2), null, n93Var2, n93Var3, n93Var4, mo6Var, j, hg1.e(25, ra3Var2), j2, j3, j4, ra3Var2, 6);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, (i3 & 14) | 3072 | ((i3 >> 3) & 112) | ((i5 >> 3) & 896));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: i9
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    int iJ2 = hv9.j(i2);
                    n9.c(x83Var, ij1Var, lu4Var, n93Var, n93Var2, n93Var3, n93Var4, mo6Var, j, j2, j3, j4, qd2Var, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void d(x83 x83Var, lu4 lu4Var, qd2 qd2Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(24925658);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(qd2Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            f2a.a(x83Var, qd2Var, i29.c(784693091, new af5(lu4Var, ij1Var, 1), ra3Var), ra3Var, ((i2 >> 3) & 112) | (i2 & 14) | 384);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k9(x83Var, lu4Var, qd2Var, ij1Var, i, 0);
        }
    }
}
