package defpackage;

import com.pryshedko.mtisland.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g89 {
    public static kt3 a;

    public static final void a(lu4 lu4Var, dh6 dh6Var, boolean z, x83 x83Var, ra3 ra3Var, int i) {
        long j;
        long j2;
        boolean z2;
        String strC;
        boolean z3;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-30274212);
        int i2 = i | (ra3Var2.f(lu4Var) ? 4 : 2) | (ra3Var2.h(dh6Var) ? 32 : 16) | (ra3Var2.g(z) ? 256 : 128) | (ra3Var2.h(x83Var) ? 2048 : 1024);
        if (ra3Var2.R(i2 & 1, (i2 & 1171) != 1170)) {
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            if (z) {
                ra3Var2.a0(971261838);
                j = ((hn4) ra3Var2.j(jn4.a)).a.h;
            } else {
                ra3Var2.a0(971263433);
                j = ((hn4) ra3Var2.j(jn4.a)).a.D;
            }
            ra3Var2.p(false);
            qz6 qz6VarB = at6.b(j, null, null, ra3Var, 0, 14);
            if (z) {
                ra3Var.a0(971266147);
                j2 = ((hn4) ra3Var.j(jn4.a)).a.a;
            } else {
                ra3Var.a0(971267397);
                j2 = ((hn4) ra3Var.j(jn4.a)).a.q;
            }
            ra3Var.p(false);
            long j3 = j2;
            lu4 lu4VarD = r48.d(ln8.e(nt6.f(nt6.c(lu4Var, 1.0f), 52.0f, Float.NaN), sq1.Y.U), ((ef1) qz6VarB.getValue()).a, ej9.a);
            y76 y76Var = new y76(3);
            boolean zH = ((i2 & 7168) == 2048) | ra3Var.h(dt7Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new b51(dt7Var, x83Var, 3);
                ra3Var.k0(objO);
            }
            lu4 lu4VarJ = ze9.j(lu4VarD.c(new wj6(z, y76Var, (x83) objO)), 16.0f, 10.0f);
            f96 f96VarA = e96.a(new ls(16.0f, true, new ev2(2)), ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarJ);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z4 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z4) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            uq3.a(no8.e(dh6Var.b, ra3Var, 6), null, null, j3, ra3Var, 48, 4);
            k74 k74Var = new k74(1.0f, true);
            Integer num = dh6Var.c;
            if (num == null) {
                ra3Var.a0(940960303);
                z2 = false;
                ra3Var.p(false);
                strC = null;
            } else {
                z2 = false;
                ra3Var.a0(940960304);
                strC = p6a.c(num.intValue(), ra3Var);
                ra3Var.p(false);
            }
            if (strC == null) {
                strC = "";
            }
            String strR = y27.r(y27.r(strC, "-\n", "-"), "\n", " ");
            i07 i07Var = jn4.a;
            boolean z5 = z2;
            nc7.b(strR, k74Var, j3, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            if (dh6Var.d) {
                ra3Var2.a0(-108185323);
                int i3 = st6.a;
                iu4 iu4Var = iu4.b;
                lu4 lu4VarD3 = r48.d(nt6.i(iu4Var, 24.0f), ((hn4) ra3Var2.j(i07Var)).a.c, t86.a);
                sn4 sn4VarD = o70.d(ro3.V, z5);
                int iHashCode2 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL2 = ra3Var2.l();
                lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarD3);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, sn4VarD);
                t58.e(xj1Var2, ra3Var2, qk5VarL2);
                hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD4);
                uq3.b(r89.b(R.drawable.ic_crown_2, ra3Var2, z5 ? 1 : 0), null, g0a.b(t70.a.a(iu4Var, ro3.Z), 0.9f, 0.9f), ((hn4) ra3Var2.j(i07Var)).a.d, ra3Var2, 56, 0);
                z3 = true;
                ra3Var2.p(true);
                ra3Var2.p(z5);
            } else {
                z3 = true;
                ra3Var2.a0(941711434);
                ra3Var2.p(z5);
            }
            ra3Var2.p(z3);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new g71(lu4Var, dh6Var, z, x83Var, i);
        }
    }

    public static final void b(int i, ra3 ra3Var, boolean z) {
        ra3Var.c0(-953978622);
        int i2 = 2;
        int i3 = (ra3Var.g(z) ? 4 : 2) | i;
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            xz2 xz2Var = nt6.c;
            int i4 = st6.a;
            do4.d(z, ze9.m(xz2Var, 0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 76.0f, 7), ts2.e(null, 3), ts2.g(null, 3), null, qz8.a, ra3Var, (i3 & 14) | 200064, 16);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new io2(i, i2, z);
        }
    }

    public static final void c(final eh6 eh6Var, final int i, boolean z, x83 x83Var, final z83 z83Var, final ij1 ij1Var, final ij1 ij1Var2, ij1 ij1Var3, z83 z83Var2, ij1 ij1Var4, ra3 ra3Var, final int i2) {
        final ij1 ij1Var5;
        ij1 ij1Var6;
        ra3 ra3Var2;
        boolean z2;
        boolean z3;
        long j;
        final x83 x83Var2 = x83Var;
        final z83 z83Var3 = z83Var2;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        z20 z20Var = ro3.h0;
        eh6Var.getClass();
        x83Var2.getClass();
        z83Var.getClass();
        z83Var3.getClass();
        ra3Var.c0(-280550389);
        int i3 = i2 | (ra3Var.h(eh6Var) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128) | (ra3Var.h(x83Var2) ? 2048 : 1024) | (ra3Var.h(z83Var) ? 16384 : 8192) | (ra3Var.h(z83Var3) ? 67108864 : 33554432);
        if (ra3Var.R(i3 & 1, (i3 & 306783379) != 306783378)) {
            lu4 lu4VarJ = gf5.j(ra3Var, nt6.c);
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarJ);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z4 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z4) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var4, ra3Var, f96VarA);
            t58.e(xj1Var3, ra3Var, qk5VarL);
            hi0.r(iHashCode, ra3Var, xj1Var2, ra3Var);
            t58.e(xj1Var, ra3Var, lu4VarD);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarB = nt6.b(g96.b(iu4Var, 1.0f), 1.0f);
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarB);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var4, ra3Var, hh1VarA);
            t58.e(xj1Var3, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var2, ra3Var);
            t58.e(xj1Var, ra3Var, lu4VarD2);
            ij1Var.k(ra3Var, 6);
            ij1Var2.k(ra3Var, 6);
            Iterator it = eh6Var.c.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                } else if (((dh6) it.next()).a == i) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 < 0) {
                i4 = 0;
            }
            v94 v94VarA = y94.a(i4, 0, 2, ra3Var);
            int i5 = (i3 >> 3) & 1008;
            lu4 lu4VarH = gf5.h(i5, x83Var, ra3Var, ln8.f(nt6.c(new k74(1.0f, true), 1.0f)), z);
            wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 14.0f, 7);
            boolean z5 = ((i3 & 112) == 32) | ((i3 & 14) == 4 || ra3Var.h(eh6Var)) | ((i3 & 57344) == 16384);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z5 || objO == lo8Var) {
                z3 = true;
                objO = new i00(eh6Var, i, z83Var, 1 == true ? 1 : 0);
                ra3Var.k0(objO);
            } else {
                z3 = true;
            }
            s8a.a(lu4VarH, v94VarA, wf5VarD, null, null, null, false, null, (z83) objO, ra3Var, 0, 504);
            ra3Var.p(z3);
            boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.h)).booleanValue();
            if (zBooleanValue) {
                ra3Var.a0(-1514767625);
                j = ((hn4) ra3Var.j(jn4.a)).a.F;
            } else {
                ra3Var.a0(-1514766086);
                j = ((hn4) ra3Var.j(jn4.a)).a.I;
            }
            ra3Var.p(false);
            long j2 = j;
            long j3 = ((hn4) ra3Var.j(jn4.a)).a.B;
            WeakHashMap weakHashMap = cz7.w;
            xi xiVar = g68.f(ra3Var).f;
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            float fA0 = dc2Var.A0(xiVar.b(dc2Var));
            lu4 lu4VarB2 = nt6.b(g96.b(iu4Var, 1.0f), 1.0f);
            boolean zC = ra3Var.c(fA0) | ra3Var.e(j2) | ra3Var.g(zBooleanValue) | ra3Var.e(j3);
            Object objO2 = ra3Var.O();
            if (zC || objO2 == lo8Var) {
                ac3 ac3Var = new ac3(fA0, j2, zBooleanValue, j3, 0);
                ra3Var.k0(ac3Var);
                objO2 = ac3Var;
            }
            lu4 lu4VarB3 = d79.b(lu4VarB2, (z83) objO2);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarB3);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var4, ra3Var, sn4VarD);
            t58.e(xj1Var3, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var2, ra3Var);
            t58.e(xj1Var, ra3Var, lu4VarD3);
            int i6 = 3;
            v94 v94VarA2 = y94.a(0, 0, 3, ra3Var);
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.e(new fj2(v94VarA2, i6));
                ra3Var.k0(objO3);
            }
            qz6 qz6Var = (qz6) objO3;
            xz2 xz2Var = nt6.c;
            hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var, 0);
            int iHashCode4 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL4 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, xz2Var);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var4, ra3Var, hh1VarA2);
            t58.e(xj1Var3, ra3Var, qk5VarL4);
            hi0.r(iHashCode4, ra3Var, xj1Var2, ra3Var);
            t58.e(xj1Var, ra3Var, lu4VarD4);
            ij1Var5 = ij1Var3;
            ij1Var5.k(ra3Var, 6);
            z2 = z;
            x83Var2 = x83Var;
            lu4 lu4VarH2 = gf5.h(i5, x83Var2, ra3Var, ln8.f(nt6.c(new k74(1.0f, true), 1.0f)), z2);
            int i7 = st6.a;
            wf5 wf5VarD2 = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 98.0f, 7);
            z20 z20Var2 = ro3.i0;
            boolean z6 = (i3 & 234881024) == 67108864;
            Object objO4 = ra3Var.O();
            if (z6 || objO4 == lo8Var) {
                z83Var3 = z83Var2;
                objO4 = new u4(27, z83Var3);
                ra3Var.k0(objO4);
            } else {
                z83Var3 = z83Var2;
            }
            s8a.a(lu4VarH2, v94VarA2, wf5VarD2, null, z20Var2, null, false, null, (z83) objO4, ra3Var, 196608, 472);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            b(0, ra3Var2, ((Boolean) qz6Var.getValue()).booleanValue());
            ij1Var6 = ij1Var4;
            ij1Var6.h(t70.a, ra3Var2, 54);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ij1Var5 = ij1Var3;
            ij1Var6 = ij1Var4;
            ra3Var2 = ra3Var;
            z2 = z;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final boolean z7 = z2;
            final ij1 ij1Var7 = ij1Var6;
            m16VarT.d = new n93(i, z7, x83Var2, z83Var, ij1Var, ij1Var2, ij1Var5, z83Var3, ij1Var7, i2) { // from class: bc3
                public final /* synthetic */ int V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ x83 X;
                public final /* synthetic */ z83 Y;
                public final /* synthetic */ ij1 Z;
                public final /* synthetic */ ij1 a0;
                public final /* synthetic */ ij1 b0;
                public final /* synthetic */ z83 c0;
                public final /* synthetic */ ij1 d0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(819658761);
                    g89.c(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:44:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:75:0x0103  */
    /* JADX WARN: Code duplicated, block: B:78:0x0114  */
    /* JADX WARN: Code duplicated, block: B:80:0x0121  */
    /* JADX WARN: Code duplicated, block: B:82:0x0176  */
    /* JADX WARN: Code duplicated, block: B:85:0x0188  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void d(final ug5 ug5Var, final lu4 lu4Var, final wf5 wf5Var, zf5 zf5Var, final float f, final a30 a30Var, xv6 xv6Var, boolean z, final z83 z83Var, y15 y15Var, g68 g68Var, ie ieVar, final ij1 ij1Var, ra3 ra3Var, final int i, final int i2, final int i3) {
        wf5 wf5Var2;
        zf5 zf5Var2;
        int i4;
        xv6 xv6Var2;
        int i5;
        int i6;
        int i7;
        ie ieVar2;
        boolean z2;
        final boolean z3;
        final y15 y15Var2;
        final ie ieVar3;
        final zf5 zf5Var3;
        final xv6 xv6Var3;
        final g68 g68Var2;
        m16 m16VarT;
        int i8;
        vd5 vd5Var;
        zf5 zf5Var4;
        xv6 xv6VarD;
        y15 y15VarF;
        int i9;
        ie ieVarB;
        int i10;
        g68 g68Var3;
        boolean z4;
        ra3Var.c0(1860873769);
        int i11 = (ra3Var.f(ug5Var) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16);
        if ((i & 384) == 0) {
            wf5Var2 = wf5Var;
            i11 |= ra3Var.f(wf5Var2) ? 256 : 128;
        } else {
            wf5Var2 = wf5Var;
        }
        int i12 = i3 & 8;
        if (i12 != 0) {
            i4 = i11 | 3072;
            zf5Var2 = zf5Var;
        } else {
            zf5Var2 = zf5Var;
            i4 = i11 | (ra3Var.f(zf5Var2) ? 2048 : 1024);
        }
        int i13 = i4 | 24576;
        if ((i3 & 128) == 0) {
            xv6Var2 = xv6Var;
            int i14 = ra3Var.f(xv6Var2) ? 8388608 : 4194304;
            i5 = i13 | i14 | 905969664;
            if (ra3Var.h(z83Var)) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            i7 = i2 | i6 | 400;
            if ((i2 & 3072) == 0) {
                if ((i3 & 8192) == 0) {
                    ieVar2 = ieVar;
                    int i15 = ra3Var.f(ieVar2) ? 2048 : 1024;
                    i7 |= i15;
                } else {
                    ieVar2 = ieVar;
                }
                i7 |= i15;
            } else {
                ieVar2 = ieVar;
            }
            if ((306783379 & i5) == 306783378 || (i7 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i5 & 1, z2)) {
                ra3Var.W();
                i8 = i & 1;
                vd5Var = vd5.V;
                if (i8 != 0 || ra3Var.A()) {
                    if (i12 != 0) {
                        zf5Var4 = g68.a0;
                    } else {
                        zf5Var4 = zf5Var2;
                    }
                    if ((i3 & 128) != 0) {
                        xv6VarD = f89.d(ug5Var, null, ra3Var, (i5 & 14) | 196608, 30);
                        i5 &= -29360129;
                    } else {
                        xv6VarD = xv6Var2;
                    }
                    y15VarF = f89.f(ug5Var, vd5Var, ra3Var, (i5 & 14) | 432);
                    i9 = i7 & (-113);
                    g68 g68Var4 = g68.c0;
                    if ((i3 & 8192) != 0) {
                        i10 = i7 & (-7281);
                        ieVarB = kf5.b(ra3Var);
                    } else {
                        ieVarB = ieVar2;
                        i10 = i9;
                    }
                    g68Var3 = g68Var4;
                    z4 = true;
                } else {
                    ra3Var.U();
                    if ((i3 & 128) != 0) {
                        i5 &= -29360129;
                    }
                    int i16 = i7 & (-113);
                    if ((i3 & 8192) != 0) {
                        i16 = i7 & (-7281);
                    }
                    i5 = i5;
                    i10 = i16;
                    ieVarB = ieVar2;
                    zf5Var4 = zf5Var2;
                    xv6VarD = xv6Var2;
                    z4 = z;
                    y15VarF = y15Var;
                    g68Var3 = g68Var;
                }
                ra3Var.q();
                wf5 wf5Var3 = wf5Var2;
                zf5 zf5Var5 = zf5Var4;
                y15Var2 = y15VarF;
                i9a.a(lu4Var, ug5Var, wf5Var3, vd5Var, xv6VarD, z4, ieVarB, 0, f, zf5Var5, y15Var2, z83Var, ro3.i0, a30Var, g68Var3, ij1Var, ra3Var, ((i5 >> 3) & 14) | 24576 | ((i5 << 3) & 112) | (i5 & 896) | 3072 | ((i5 >> 6) & 458752) | 1572864 | ((i10 << 12) & 29360128) | 905969664, ((i5 >> 9) & 14) | 3072 | ((i10 << 6) & 896) | 1794048);
                xv6Var3 = xv6VarD;
                z3 = z4;
                ieVar3 = ieVarB;
                zf5Var3 = zf5Var5;
                g68Var2 = g68Var3;
            } else {
                ra3Var.U();
                z3 = z;
                y15Var2 = y15Var;
                ieVar3 = ieVar2;
                zf5Var3 = zf5Var2;
                xv6Var3 = xv6Var2;
                g68Var2 = g68Var;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: fg5
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iJ = hv9.j(i | 1);
                        int iJ2 = hv9.j(i2);
                        g89.d(ug5Var, lu4Var, wf5Var, zf5Var3, f, a30Var, xv6Var3, z3, z83Var, y15Var2, g68Var2, ieVar3, ij1Var, (ra3) obj, iJ, iJ2, i3);
                        return mm7.a;
                    }
                };
            }
        }
        xv6Var2 = xv6Var;
        i5 = i13 | i14 | 905969664;
        if (ra3Var.h(z83Var)) {
            i6 = 4;
        } else {
            i6 = 2;
        }
        i7 = i2 | i6 | 400;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8192) == 0) {
                ieVar2 = ieVar;
                if (ra3Var.f(ieVar2)) {
                }
                i7 |= i15;
            } else {
                ieVar2 = ieVar;
            }
            i7 |= i15;
        } else {
            ieVar2 = ieVar;
        }
        if ((306783379 & i5) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (ra3Var.R(i5 & 1, z2)) {
            ra3Var.W();
            i8 = i & 1;
            vd5Var = vd5.V;
            if (i8 != 0) {
                if (i12 != 0) {
                    zf5Var4 = g68.a0;
                } else {
                    zf5Var4 = zf5Var2;
                }
                if ((i3 & 128) != 0) {
                    xv6VarD = f89.d(ug5Var, null, ra3Var, (i5 & 14) | 196608, 30);
                    i5 &= -29360129;
                } else {
                    xv6VarD = xv6Var2;
                }
                y15VarF = f89.f(ug5Var, vd5Var, ra3Var, (i5 & 14) | 432);
                i9 = i7 & (-113);
                g68 g68Var5 = g68.c0;
                if ((i3 & 8192) != 0) {
                    i10 = i7 & (-7281);
                    ieVarB = kf5.b(ra3Var);
                } else {
                    ieVarB = ieVar2;
                    i10 = i9;
                }
                g68Var3 = g68Var5;
                z4 = true;
            } else {
                if (i12 != 0) {
                    zf5Var4 = g68.a0;
                } else {
                    zf5Var4 = zf5Var2;
                }
                if ((i3 & 128) != 0) {
                    xv6VarD = f89.d(ug5Var, null, ra3Var, (i5 & 14) | 196608, 30);
                    i5 &= -29360129;
                } else {
                    xv6VarD = xv6Var2;
                }
                y15VarF = f89.f(ug5Var, vd5Var, ra3Var, (i5 & 14) | 432);
                i9 = i7 & (-113);
                g68 g68Var6 = g68.c0;
                if ((i3 & 8192) != 0) {
                    i10 = i7 & (-7281);
                    ieVarB = kf5.b(ra3Var);
                } else {
                    ieVarB = ieVar2;
                    i10 = i9;
                }
                g68Var3 = g68Var6;
                z4 = true;
            }
            ra3Var.q();
            wf5 wf5Var4 = wf5Var2;
            zf5 zf5Var6 = zf5Var4;
            y15Var2 = y15VarF;
            i9a.a(lu4Var, ug5Var, wf5Var4, vd5Var, xv6VarD, z4, ieVarB, 0, f, zf5Var6, y15Var2, z83Var, ro3.i0, a30Var, g68Var3, ij1Var, ra3Var, ((i5 >> 3) & 14) | 24576 | ((i5 << 3) & 112) | (i5 & 896) | 3072 | ((i5 >> 6) & 458752) | 1572864 | ((i10 << 12) & 29360128) | 905969664, ((i5 >> 9) & 14) | 3072 | ((i10 << 6) & 896) | 1794048);
            xv6Var3 = xv6VarD;
            z3 = z4;
            ieVar3 = ieVarB;
            zf5Var3 = zf5Var6;
            g68Var2 = g68Var3;
        } else {
            ra3Var.U();
            z3 = z;
            y15Var2 = y15Var;
            ieVar3 = ieVar2;
            zf5Var3 = zf5Var2;
            xv6Var3 = xv6Var2;
            g68Var2 = g68Var;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: fg5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    int iJ2 = hv9.j(i2);
                    g89.d(ug5Var, lu4Var, wf5Var, zf5Var3, f, a30Var, xv6Var3, z3, z83Var, y15Var2, g68Var2, ieVar3, ij1Var, (ra3) obj, iJ, iJ2, i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final void e(final v92 v92Var, final lu4 lu4Var, wf5 wf5Var, zf5 zf5Var, final int i, final float f, z20 z20Var, xv6 xv6Var, final boolean z, y15 y15Var, g68 g68Var, final ie ieVar, final ij1 ij1Var, ra3 ra3Var, final int i2) {
        final wf5 wf5Var2;
        final zf5 zf5Var2;
        final z20 z20Var2;
        final xv6 xv6Var2;
        final y15 y15Var2;
        final g68 g68Var2;
        int i3;
        zf5 zf5Var3;
        g68 g68Var3;
        z20 z20Var3;
        wf5 wf5Var3;
        xv6 xv6Var3;
        ra3Var.c0(-1590376023);
        int i4 = i2 | (ra3Var.f(v92Var) ? 4 : 2) | (ra3Var.f(lu4Var) ? 32 : 16) | 3456 | (ra3Var.d(i) ? 16384 : 8192) | 5767168 | (ra3Var.g(z) ? 67108864 : 33554432) | 805306368;
        if (ra3Var.R(i4 & 1, (306783379 & i4) != 306783378)) {
            ra3Var.W();
            int i5 = i2 & 1;
            vd5 vd5Var = vd5.U;
            if (i5 == 0 || ra3Var.A()) {
                wf5 wf5Var4 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                g68 g68Var4 = g68.a0;
                z20 z20Var4 = ro3.i0;
                xv6 xv6VarD = f89.d(v92Var, null, ra3Var, (i4 & 14) | 196608, 30);
                i3 = (-29360129) & i4;
                u92 u92VarF = f89.f(v92Var, vd5Var, ra3Var, (i4 & 14) | 432);
                zf5Var3 = g68Var4;
                g68Var3 = g68.c0;
                z20Var3 = z20Var4;
                y15Var2 = u92VarF;
                wf5Var3 = wf5Var4;
                xv6Var3 = xv6VarD;
            } else {
                ra3Var.U();
                zf5Var3 = zf5Var;
                z20Var3 = z20Var;
                y15Var2 = y15Var;
                g68Var3 = g68Var;
                i3 = i4 & (-29360129);
                wf5Var3 = wf5Var;
                xv6Var3 = xv6Var;
            }
            ra3Var.q();
            i9a.a(lu4Var, v92Var, wf5Var3, vd5Var, xv6Var3, z, ieVar, i, f, zf5Var3, y15Var2, null, z20Var3, ro3.f0, g68Var3, ij1Var, ra3Var, ((i3 << 12) & 234881024) | ((i3 >> 3) & 14) | 24576 | ((i3 << 3) & 112) | 3456 | ((i3 >> 6) & 3670016) | 12582912 | 805306368, 1797510);
            wf5Var2 = wf5Var3;
            xv6Var2 = xv6Var3;
            zf5Var2 = zf5Var3;
            z20Var2 = z20Var3;
            g68Var2 = g68Var3;
        } else {
            ra3Var.U();
            wf5Var2 = wf5Var;
            zf5Var2 = zf5Var;
            z20Var2 = z20Var;
            xv6Var2 = xv6Var;
            y15Var2 = y15Var;
            g68Var2 = g68Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(lu4Var, wf5Var2, zf5Var2, i, f, z20Var2, xv6Var2, z, y15Var2, g68Var2, ieVar, ij1Var, i2) { // from class: gg5
                public final /* synthetic */ lu4 V;
                public final /* synthetic */ wf5 W;
                public final /* synthetic */ zf5 X;
                public final /* synthetic */ int Y;
                public final /* synthetic */ float Z;
                public final /* synthetic */ z20 a0;
                public final /* synthetic */ xv6 b0;
                public final /* synthetic */ boolean c0;
                public final /* synthetic */ y15 d0;
                public final /* synthetic */ g68 e0;
                public final /* synthetic */ ie f0;
                public final /* synthetic */ ij1 g0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(196609);
                    g89.e(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 f() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.DarkMode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(11.01f, 3.05f);
        bj5VarI.d(6.51f, 3.54f, 3.0f, 7.36f, 3.0f, 12.0f);
        bj5VarI.e(0.0f, 4.97f, 4.03f, 9.0f, 9.0f, 9.0f);
        bj5VarI.e(4.63f, 0.0f, 8.45f, -3.5f, 8.95f, -8.0f);
        bj5VarI.e(0.09f, -0.79f, -0.78f, -1.42f, -1.54f, -0.95f);
        bj5VarI.e(-0.84f, 0.54f, -1.84f, 0.85f, -2.91f, 0.85f);
        bj5VarI.e(-2.98f, 0.0f, -5.4f, -2.42f, -5.4f, -5.4f);
        bj5VarI.e(0.0f, -1.06f, 0.31f, -2.06f, 0.84f, -2.89f);
        bj5VarI.d(12.39f, 3.94f, 11.9f, 2.98f, 11.01f, 3.05f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static int g(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    public static boolean h(to8 to8Var, Collection collection) {
        collection.getClass();
        if (collection instanceof qu8) {
            collection = ((qu8) collection).zza();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= to8Var.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= to8Var.remove(it.next());
            }
            return zRemove;
        }
        Iterator<E> it2 = to8Var.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                zRemove = true;
            }
        }
        return zRemove;
    }
}
