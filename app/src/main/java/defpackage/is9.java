package defpackage;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class is9 {
    public static final /* synthetic */ int a = 0;

    public static final void a(int i, x83 x83Var, ra3 ra3Var, lu4 lu4Var, boolean z) {
        int i2;
        lu4 lu4Var2;
        float f;
        long j;
        long j2;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        x83Var.getClass();
        ra3Var2.c0(-1666861551);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.h(x83Var) ? 256 : 128;
        }
        if (ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            String strC = p6a.c(z ? R.string.accessibility_enable : R.string.accessibility_disable, ra3Var2);
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                f = 12.0f;
            } else {
                int i3 = st6.a;
                f = 40.0f;
            }
            ns1 ns1Var = nm2.a;
            qz6 qz6VarA = wj.a(f, u2a.f(400, 0, ns1Var, 2), "corner", ra3Var, 384, 8);
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                ra3Var.a0(168873178);
                j = ((hn4) ra3Var.j(jn4.a)).a.f;
                ra3Var.p(false);
            } else if (z) {
                ra3Var.a0(168875128);
                j = ((hn4) ra3Var.j(jn4.a)).a.a;
                ra3Var.p(false);
            } else {
                ra3Var.a0(168877032);
                j = ((hn4) ra3Var.j(jn4.a)).a.H;
                ra3Var.p(false);
            }
            qz6 qz6VarB = at6.b(j, u2a.f(400, 0, ns1Var, 2), "bg", ra3Var, 384, 8);
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                ra3Var.a0(168884988);
                j2 = ((hn4) ra3Var.j(jn4.a)).a.g;
                ra3Var.p(false);
            } else if (z) {
                ra3Var.a0(168887002);
                j2 = ((hn4) ra3Var.j(jn4.a)).a.b;
                ra3Var.p(false);
            } else {
                ra3Var.a0(168888954);
                j2 = ((hn4) ra3Var.j(jn4.a)).a.q;
                ra3Var.p(false);
            }
            qz6 qz6VarB2 = at6.b(j2, u2a.f(400, 0, ns1Var, 2), "fg", ra3Var, 384, 8);
            s86 s86VarB = t86.b(((ch2) qz6VarA.getValue()).U);
            int i4 = st6.a;
            lu4Var2 = lu4Var;
            lu4 lu4VarE = ln8.e(r48.d(nt6.i(lu4Var2, 40.0f), ((ef1) qz6VarB.getValue()).a, s86VarB), s86VarB);
            boolean zH = ((i2 & 896) == 256) | ra3Var.h(dt7Var);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new ot0(dt7Var, oy4Var, x83Var);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarA = h67.a(lu4VarE, mm7.a, (PointerInputEventHandler) objO2);
            boolean zF = ra3Var.f(strC);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == lo8Var) {
                objO3 = new m5(strC, 12);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarB = pk6.b(lu4VarA, false, (z83) objO3);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarB);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            uq3.a(no8.e(R.drawable.ic_power_on, ra3Var, 6), null, t70.a.a(iu4.b, ro3.Z), ((ef1) qz6VarB2.getValue()).a, ra3Var, 48, 0);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            lu4Var2 = lu4Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ch(lu4Var2, z, x83Var, i, 2);
        }
    }

    public static final void b(final boolean z, final y31 y31Var, final boolean z2, final boolean z3, final pg1 pg1Var, final if1 if1Var, final x83 x83Var, final n93 n93Var, final x83 x83Var2, ra3 ra3Var, final int i) {
        int i2;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        Iterator it;
        xj1 xj1Var;
        ck5 ck5Var;
        b30 b30Var;
        b30 b30Var2;
        iu4 iu4Var;
        float f;
        float f2;
        jr3 jr3Var;
        qz6 qz6Var;
        boolean z7;
        boolean z8;
        zg5 zg5VarB;
        ra3 ra3Var2 = ra3Var;
        b30 b30Var3 = ro3.V;
        xj1 xj1Var2 = m7a.Y;
        xj1 xj1Var3 = m7a.b0;
        xj1 xj1Var4 = m7a.Z;
        xj1 xj1Var5 = m7a.a0;
        b30 b30Var4 = ro3.Z;
        y31Var.getClass();
        k21 k21Var = y31Var.a;
        List list = y31Var.b;
        pg1Var.getClass();
        n93Var.getClass();
        x83Var2.getClass();
        ra3Var2.c0(1643278477);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var2.f(y31Var) : ra3Var2.h(y31Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var2.g(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? ra3Var2.f(pg1Var) : ra3Var2.h(pg1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? ra3Var2.f(if1Var) : ra3Var2.h(if1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var2.h(x83Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= ra3Var2.h(n93Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= ra3Var2.h(x83Var2) ? 67108864 : 33554432;
        }
        if (ra3Var2.R(i2 & 1, (i2 & 38347923) != 38347922)) {
            dk5 dk5Var = (dk5) ra3Var2.j(xq7.e);
            Context context = (Context) ra3Var2.j(id.b);
            int i4 = ln4.i(((dc2) ra3Var2.j(ol1.h)).C(st6.m));
            er3 er3Var = k21Var.q;
            dk5Var.getClass();
            ck5 ck5Var2 = new ck5(dk5.a(er3Var, i4));
            zf zfVarA = dk5.a(k21Var.q, i4);
            jr3 jr3Var2 = k21Var.o;
            boolean z9 = jr3Var2 == jr3.U;
            float f3 = k21Var.p;
            int i5 = 458752 & i2;
            int i6 = i2 & 896;
            int i7 = i2;
            boolean zG = (i6 == 256) | ra3Var2.g(z9) | ra3Var2.g(k21Var.s) | ra3Var2.e(k21Var.r) | (i5 == 131072 || ((i2 & 262144) != 0 && ra3Var2.f(if1Var)));
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zG || objO == lo8Var) {
                objO = j33.b(z9 ? sh9.b(context).q : c(y31Var, if1Var, pg1Var).b(z2), ra3Var2);
            }
            long j = ((ef1) objO).a;
            boolean zE = ra3Var2.e(k21Var.r) | ra3Var2.g(k21Var.s) | ra3Var2.g(z9) | (i5 == 131072 || ((i7 & 262144) != 0 && ra3Var2.f(if1Var))) | (i6 == 256);
            Object objO2 = ra3Var2.O();
            if (zE || objO2 == lo8Var) {
                objO2 = j33.b(z9 ? sh9.b(context).p : c(y31Var, if1Var, pg1Var).c(z2), ra3Var2);
            }
            long j2 = ((ef1) objO2).a;
            xj1 xj1Var6 = xj1Var3;
            jr3 jr3Var3 = jr3Var2;
            xj1 xj1Var7 = xj1Var2;
            zf zfVar = zfVarA;
            b30 b30Var5 = b30Var4;
            qz6 qz6VarB = at6.b(j, null, null, ra3Var, 0, 14);
            qz6 qz6VarB2 = at6.b(j2, null, null, ra3Var, 0, 14);
            ra3Var2 = ra3Var;
            pq3 pq3Var = k21Var.d1;
            float f4 = (f3 + 100.0f) / 100.0f;
            xz2 xz2Var = nt6.c;
            sn4 sn4VarD = o70.d(b30Var5, false);
            ck5 ck5Var3 = ck5Var2;
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, xz2Var);
            qk1.h.getClass();
            ra3Var2.e0();
            qz6 qz6Var2 = qz6VarB2;
            boolean z10 = ra3Var2.S;
            b30 b30Var6 = b30Var3;
            e04 e04Var = u64.M0;
            if (z10) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var5, ra3Var2, sn4VarD);
            t58.e(xj1Var4, ra3Var2, qk5VarL);
            hi0.r(iHashCode, ra3Var2, xj1Var6, ra3Var2);
            t58.e(xj1Var7, ra3Var2, lu4VarD);
            int size = list.size();
            iu4 iu4Var2 = iu4.b;
            if (size != 0 || z3) {
                ra3Var2.a0(-1461228825);
                float f5 = list.size() == 6 ? 0.8f : 1.0f;
                lu4 lu4VarK = ze9.k(xz2Var, 20.0f, 0.0f, 2);
                f96 f96VarA = e96.a(list.size() > 2 ? i18.f : i18.e, ro3.e0, ra3Var2, 0);
                int iHashCode2 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL2 = ra3Var2.l();
                lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarK);
                ra3Var2.e0();
                float f6 = f4;
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var5, ra3Var2, f96VarA);
                t58.e(xj1Var4, ra3Var2, qk5VarL2);
                hi0.r(iHashCode2, ra3Var2, xj1Var6, ra3Var2);
                t58.e(xj1Var7, ra3Var2, lu4VarD2);
                ra3Var2.a0(-1552060547);
                Iterator it2 = list.iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    t70 t70Var = t70.a;
                    if (!zHasNext) {
                        xj1 xj1Var8 = xj1Var7;
                        xj1 xj1Var9 = xj1Var6;
                        iu4 iu4Var3 = iu4Var2;
                        ck5 ck5Var4 = ck5Var3;
                        b30 b30Var7 = b30Var6;
                        b30 b30Var8 = b30Var5;
                        ra3Var2.p(false);
                        if (list.size() > 5 || !z3) {
                            z4 = true;
                            z5 = false;
                            ra3Var2.a0(-859542937);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(-862097275);
                            if (z) {
                                z6 = false;
                                i3 = 4;
                            } else {
                                i3 = 4;
                                z6 = list.size() >= 4;
                            }
                            String strC = p6a.c(R.string.accessibility_create, ra3Var2);
                            int i8 = st6.a;
                            lu4 lu4VarF = j33.f(nt6.i(iu4Var3, 48.0f));
                            boolean zF = ra3Var2.f(strC);
                            Object objO3 = ra3Var2.O();
                            if (zF || objO3 == lo8Var) {
                                objO3 = new bq5(strC, i3);
                                ra3Var2.k0(objO3);
                            }
                            lu4 lu4VarB = pk6.b(lu4VarF, false, (z83) objO3);
                            sn4 sn4VarD2 = o70.d(b30Var7, false);
                            int iHashCode3 = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL3 = ra3Var2.l();
                            lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarB);
                            qk1.h.getClass();
                            ra3Var2.e0();
                            if (ra3Var2.S) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            t58.e(xj1Var5, ra3Var2, sn4VarD2);
                            t58.e(xj1Var4, ra3Var2, qk5VarL3);
                            hi0.r(iHashCode3, ra3Var2, xj1Var9, ra3Var2);
                            t58.e(xj1Var8, ra3Var2, lu4VarD3);
                            long j3 = sh9.a(context).h;
                            long j4 = sh9.a(context).i;
                            i07 i07Var = jn4.a;
                            lq3 lq3Var = new lq3(j3, j4, ((hn4) ra3Var2.j(i07Var)).a.F, ((hn4) ra3Var2.j(i07Var)).a.s);
                            lu4 lu4VarE = ln8.e(nt6.i(s1a.a(iu4Var3, z6 ? 0.5f : 1.0f), 48.0f), ck5Var4);
                            boolean zG2 = ra3Var2.g(z6) | ((i7 & 234881024) == 67108864) | ((i7 & 3670016) == 1048576);
                            Object objO4 = ra3Var2.O();
                            if (zG2 || objO4 == lo8Var) {
                                objO4 = new en6(z6, x83Var2, x83Var, 1);
                                ra3Var2.k0(objO4);
                            }
                            boolean z11 = z6;
                            ra3 ra3Var3 = ra3Var2;
                            r4a.b((x83) objO4, lu4VarE, false, lq3Var, null, ck5Var4, u49.a, ra3Var3, 1572864, 20);
                            ra3Var2 = ra3Var3;
                            if (z11) {
                                ra3Var2.a0(648967099);
                                lu4 lu4VarA = t70Var.a(r48.d(nt6.i(iu4Var3, 24.0f), ((hn4) ra3Var2.j(i07Var)).a.c, t86.a), ro3.d0);
                                sn4 sn4VarD3 = o70.d(b30Var7, false);
                                int iHashCode4 = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL4 = ra3Var2.l();
                                lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarA);
                                ra3Var2.e0();
                                if (ra3Var2.S) {
                                    ra3Var2.k(e04Var);
                                } else {
                                    ra3Var2.n0();
                                }
                                t58.e(xj1Var5, ra3Var2, sn4VarD3);
                                t58.e(xj1Var4, ra3Var2, qk5VarL4);
                                hi0.r(iHashCode4, ra3Var2, xj1Var9, ra3Var2);
                                t58.e(xj1Var8, ra3Var2, lu4VarD4);
                                uq3.b(r89.b(R.drawable.ic_crown_2, ra3Var2, 0), "system", g0a.b(t70Var.a(iu4Var3, b30Var8), 0.9f, 0.9f), ((hn4) ra3Var2.j(i07Var)).a.d, ra3Var2, 56, 0);
                                z4 = true;
                                ra3Var2.p(true);
                                z5 = false;
                                ra3Var2.p(false);
                            } else {
                                z4 = true;
                                z5 = false;
                                ra3Var2.a0(-1356180826);
                                ra3Var2.p(false);
                            }
                            ra3Var2.p(z4);
                            ra3Var2.p(z5);
                        }
                        ra3Var2.p(z4);
                        ra3Var2.p(z5);
                        break;
                    }
                    mr6 mr6Var = (mr6) it2.next();
                    int iOrdinal = mr6Var.d.ordinal();
                    mm7 mm7Var = mm7.a;
                    if (iOrdinal != 0) {
                        it = it2;
                        il3 il3Var = ej9.a;
                        if (iOrdinal == 1) {
                            float f7 = f5;
                            iu4Var = iu4Var2;
                            float f8 = f6;
                            ck5 ck5Var5 = ck5Var3;
                            qz6 qz6Var3 = qz6Var2;
                            ra3Var2.a0(35910104);
                            b30 b30Var9 = b30Var5;
                            xj1 xj1Var10 = xj1Var7;
                            lu4 lu4VarF2 = j33.f(r48.d(ln8.e(nt6.i(g0a.b(iu4Var, f7, f7), st6.m).c(qq3.a(pq3Var, iu4Var, 0)), ck5Var5), ((ef1) qz6Var3.getValue()).a, il3Var));
                            boolean zH = ((i7 & 29360128) == 8388608) | ra3Var2.h(mr6Var);
                            Object objO5 = ra3Var2.O();
                            if (zH || objO5 == lo8Var) {
                                z8 = false;
                                objO5 = new vr6(n93Var, mr6Var, 0);
                                ra3Var2.k0(objO5);
                            } else {
                                z8 = false;
                            }
                            lu4 lu4VarA2 = h67.a(lu4VarF2, mm7Var, (PointerInputEventHandler) objO5);
                            b30Var = b30Var6;
                            sn4 sn4VarD4 = o70.d(b30Var, z8);
                            int iHashCode5 = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL5 = ra3Var2.l();
                            lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarA2);
                            qk1.h.getClass();
                            ra3Var2.e0();
                            if (ra3Var2.S) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            t58.e(xj1Var5, ra3Var2, sn4VarD4);
                            t58.e(xj1Var4, ra3Var2, qk5VarL5);
                            hi0.r(iHashCode5, ra3Var2, xj1Var6, ra3Var2);
                            t58.e(xj1Var10, ra3Var2, lu4VarD5);
                            lu4 lu4VarQ = nt6.q(g0a.b(t70Var.a(iu4Var, b30Var9), f8, f8), 3);
                            String str = mr6Var.l;
                            if (str == null) {
                                str = "";
                            }
                            b30Var2 = b30Var9;
                            xj1Var = xj1Var10;
                            ck5Var = ck5Var5;
                            f = f8;
                            nc7.b(str, lu4VarQ, ((ef1) qz6VarB.getValue()).a, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(jn4.a)).b.h, ra3Var, 0, 24576, 114680);
                            ra3Var2 = ra3Var;
                            ra3Var2.p(true);
                            ra3Var2.p(false);
                            f2 = f7;
                            jr3Var = jr3Var3;
                            qz6Var = qz6Var3;
                        } else if (iOrdinal != 2) {
                            ra3Var2.a0(40435360);
                            ra3Var2.p(false);
                            xj1Var = xj1Var7;
                            qz6Var = qz6Var2;
                            jr3Var = jr3Var3;
                            ck5Var = ck5Var3;
                            b30Var = b30Var6;
                            b30Var2 = b30Var5;
                            f = f6;
                            f2 = f5;
                            iu4Var = iu4Var2;
                        } else {
                            ra3Var2.a0(37935644);
                            boolean zF2 = ra3Var2.f(mr6Var.s);
                            Object objO6 = ra3Var2.O();
                            if (zF2 || objO6 == lo8Var) {
                                List list2 = xm4.a;
                                objO6 = xm4.a(mr6Var.s);
                                ra3Var2.k0(objO6);
                            }
                            wm4 wm4Var = (wm4) objO6;
                            if (wm4Var instanceof vm4) {
                                ra3Var2.a0(-414410852);
                                vm4 vm4Var = (vm4) wm4Var;
                                zg5VarB = do8.d(mr6Var.t == 0 ? vm4Var.a : vm4Var.b, ra3Var2);
                                ra3Var2.p(false);
                            } else {
                                if (!(wm4Var instanceof um4)) {
                                    throw j33.c(-414413340, ra3Var2, false);
                                }
                                ra3Var2.a0(38339202);
                                zg5VarB = r89.b(mr6Var.t == 0 ? ((um4) wm4Var).a : ((um4) wm4Var).b, ra3Var2, 0);
                                ra3Var2.p(false);
                            }
                            zg5 zg5Var = zg5VarB;
                            float f9 = f5;
                            lu4 lu4VarF3 = j33.f(r48.d(ln8.e(nt6.i(g0a.b(iu4Var2, f5, f5), st6.m).c(qq3.a(pq3Var, iu4Var2, 0)), ck5Var3), ((ef1) qz6Var2.getValue()).a, il3Var));
                            boolean zH2 = ((i7 & 29360128) == 8388608) | ra3Var2.h(mr6Var);
                            Object objO7 = ra3Var2.O();
                            if (zH2 || objO7 == lo8Var) {
                                objO7 = new vr6(n93Var, mr6Var, 1);
                                ra3Var2.k0(objO7);
                            }
                            lu4 lu4VarA3 = h67.a(lu4VarF3, mm7Var, (PointerInputEventHandler) objO7);
                            sn4 sn4VarD5 = o70.d(b30Var5, false);
                            int iHashCode6 = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL6 = ra3Var2.l();
                            lu4 lu4VarD6 = x29.d(ra3Var2, lu4VarA3);
                            qk1.h.getClass();
                            ra3Var2.e0();
                            if (ra3Var2.S) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            t58.e(xj1Var5, ra3Var2, sn4VarD5);
                            t58.e(xj1Var4, ra3Var2, qk5VarL6);
                            hi0.r(iHashCode6, ra3Var2, xj1Var6, ra3Var2);
                            t58.e(xj1Var7, ra3Var2, lu4VarD6);
                            qz6Var = qz6Var2;
                            iu4Var = iu4Var2;
                            float f10 = f6;
                            uq3.b(zg5Var, mr6Var.s, nt6.i(iu4Var2, 24.0f * f6), ((ef1) qz6VarB.getValue()).a, ra3Var2, 8, 0);
                            ra3Var2.p(true);
                            ra3Var2.p(false);
                            xj1Var = xj1Var7;
                            jr3Var = jr3Var3;
                            ck5Var = ck5Var3;
                            b30Var = b30Var6;
                            f2 = f9;
                            b30Var2 = b30Var5;
                            f = f10;
                        }
                    } else {
                        it = it2;
                        xj1Var = xj1Var7;
                        ck5Var = ck5Var3;
                        b30Var = b30Var6;
                        float f11 = f5;
                        b30Var2 = b30Var5;
                        iu4Var = iu4Var2;
                        qz6 qz6Var4 = qz6Var2;
                        f = f6;
                        ra3Var2.a0(33468296);
                        jr3 jr3Var4 = jr3Var3;
                        f2 = f11;
                        boolean z12 = jr3Var4 == jr3.V && mr6Var.x != null;
                        lu4 lu4VarC = j33.f(nt6.i(g0a.b(iu4Var, f11, f11), st6.m)).c(qq3.a(pq3Var, iu4Var, 0));
                        zfVar = zfVar;
                        jr3Var = jr3Var4;
                        qz6Var = qz6Var4;
                        boolean zH3 = ra3Var2.h(zfVar) | ra3Var2.f(qz6Var);
                        Object objO8 = ra3Var2.O();
                        if (zH3 || objO8 == lo8Var) {
                            objO8 = new qp5(13, zfVar, qz6Var);
                            ra3Var2.k0(objO8);
                        }
                        lu4 lu4VarB2 = g0a.b(d79.d(lu4VarC, (z83) objO8), f, f);
                        boolean zH4 = ((i7 & 29360128) == 8388608) | ra3Var2.h(mr6Var);
                        Object objO9 = ra3Var2.O();
                        if (zH4 || objO9 == lo8Var) {
                            objO9 = new vr6(n93Var, mr6Var, 2);
                            ra3Var2.k0(objO9);
                        }
                        lu4 lu4VarA4 = h67.a(lu4VarB2, mm7Var, (PointerInputEventHandler) objO9);
                        if (z12) {
                            ra3Var2.a0(34934658);
                            ye yeVar = mr6Var.x;
                            if (yeVar == null) {
                                ra3Var2.a0(34934657);
                                ra3Var2.p(false);
                                z7 = false;
                            } else {
                                ra3Var2.a0(34934658);
                                e5a.c(yeVar, mr6Var.c, lu4VarA4, null, new o40(5, ((ef1) qz6VarB.getValue()).a), ra3Var2, 0, 184);
                                z7 = false;
                                ra3Var2.p(false);
                            }
                            ra3Var2.p(z7);
                        } else {
                            zfVar = zfVar;
                            qz6Var = qz6Var;
                            z7 = false;
                            ra3Var2.a0(35438532);
                            ye yeVar2 = mr6Var.w;
                            if (yeVar2 == null) {
                                ra3Var2.a0(35438531);
                                ra3Var2.p(false);
                            } else {
                                ra3Var2.a0(35438532);
                                e5a.c(yeVar2, mr6Var.c, lu4VarA4, null, null, ra3Var2, 0, 248);
                                ra3Var2.p(false);
                            }
                            ra3Var2.p(false);
                        }
                        ra3Var2.p(z7);
                    }
                    iu4Var2 = iu4Var;
                    qz6Var2 = qz6Var;
                    f5 = f2;
                    pq3Var = pq3Var;
                    jr3Var3 = jr3Var;
                    xj1Var6 = xj1Var6;
                    it2 = it;
                    ck5Var3 = ck5Var;
                    f6 = f;
                    b30Var5 = b30Var2;
                    b30Var6 = b30Var;
                    xj1Var7 = xj1Var;
                }
            } else {
                ra3Var2.a0(-1462305455);
                nc7.b(p6a.c(R.string.add_shortcut_preview_no_shortcuts, ra3Var2), ze9.i(r48.d(nt6.p(ze9.i(nt6.b(nt6.q(iu4Var2, 3), 1.0f), 16.0f), 2), sh9.a(context).h, t86.a(100)), 16.0f), sh9.a(context).i, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(jn4.a)).b.n, ra3Var, 1572864, 0, 131000);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
                z4 = true;
            }
            ra3Var2.p(z4);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: tr6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    is9.b(z, y31Var, z2, z3, pg1Var, if1Var, x83Var, n93Var, x83Var2, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final if1 c(y31 y31Var, if1 if1Var, pg1 pg1Var) {
        k21 k21Var = y31Var.a;
        if (k21Var.r == -1) {
            return if1Var == null ? pg1Var.e() : if1Var;
        }
        return pg1Var.b(Boolean.valueOf(k21Var.s), Long.valueOf(y31Var.a.r));
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01df  */
    /* JADX WARN: Code duplicated, block: B:70:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:77:0x0207  */
    /* JADX WARN: Code duplicated, block: B:79:0x020d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0265  */
    /* JADX WARN: Code duplicated, block: B:84:0x0269  */
    public static final void d(lu4 lu4Var, y31 y31Var, pg1 pg1Var, ra3 ra3Var, int i) {
        int i2;
        b30 b30Var;
        xj1 xj1Var;
        long j;
        lo8 lo8Var;
        bu1 bu1Var;
        xj1 xj1Var2;
        long j2;
        boolean z;
        lo8 lo8Var2;
        wm4 wm4Var;
        int i3;
        zg5 zg5VarB;
        vm4 vm4Var;
        kt3 kt3Var;
        ra3 ra3Var2 = ra3Var;
        xj1 xj1Var3 = m7a.Y;
        xj1 xj1Var4 = m7a.b0;
        xj1 xj1Var5 = m7a.Z;
        xj1 xj1Var6 = m7a.a0;
        b30 b30Var2 = ro3.Z;
        a30 a30Var = ro3.f0;
        lu4Var.getClass();
        y31Var.getClass();
        List list = y31Var.b;
        k21 k21Var = y31Var.a;
        pg1Var.getClass();
        ra3Var2.c0(1564445805);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var2.f(y31Var) : ra3Var2.h(y31Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var2.f(pg1Var) : ra3Var2.h(pg1Var) ? 256 : 128;
        }
        int i4 = 1;
        if (ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) ra3Var2.j(id.b);
            boolean zBooleanValue = ((Boolean) ra3Var2.j(xq7.g)).booleanValue();
            Object objO = ra3Var2.O();
            lo8 lo8Var3 = wk1.a;
            if (objO == lo8Var3) {
                objO = t86.b(st6.p);
                ra3Var2.k0(objO);
            }
            List list2 = list;
            bu1 bu1VarB = wd5.b(k21Var.q, ra3Var2, 0);
            lo8 lo8Var4 = lo8Var3;
            if1 if1VarB = pg1Var.b(Boolean.valueOf(k21Var.s), Long.valueOf(k21Var.r));
            jr3 jr3Var = k21Var.o;
            float f = k21Var.p;
            long jB = if1VarB.b(zBooleanValue);
            long jC = if1VarB.c(zBooleanValue);
            bu1 bu1Var2 = bu1VarB;
            long j3 = sh9.b(context).q;
            long j4 = sh9.b(context).p;
            float f2 = (f + 100.0f) / 100.0f;
            s86 s86Var = (s86) objO;
            long j5 = jB;
            lu4 lu4VarK = ze9.k(s27.d(nt6.e(r48.d(lu4Var, ef1.b, s86Var), st6.o), st6.t, ((hn4) ra3Var2.j(jn4.a)).a.B, s86Var), 12.0f, 0.0f, 2);
            f96 f96VarA = e96.a(i18.a, a30Var, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarK);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z2 = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z2) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var6, ra3Var2, f96VarA);
            t58.e(xj1Var5, ra3Var2, qk5VarL);
            hi0.r(iHashCode, ra3Var2, xj1Var4, ra3Var2);
            xj1 xj1Var7 = xj1Var3;
            t58.e(xj1Var7, ra3Var2, lu4VarD);
            ra3Var2.a0(522121317);
            Iterator it = list2.iterator();
            int i5 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    qz8.q();
                    throw null;
                }
                mr6 mr6Var = (mr6) next;
                float f3 = i5 != list2.size() + (-1) ? 12.0f : 0.0f;
                int iOrdinal = mr6Var.d.ordinal();
                jr3 jr3Var2 = jr3.V;
                Iterator it2 = it;
                il3 il3Var = ej9.a;
                iu4 iu4Var = iu4.b;
                if (iOrdinal != 0) {
                    jr3 jr3Var3 = jr3Var;
                    if (iOrdinal == i4) {
                        long j6 = jC;
                        lo8Var = lo8Var4;
                        ra3Var2.a0(368205765);
                        boolean z3 = jr3Var3 == jr3Var2;
                        long j7 = z3 ? j6 : j4;
                        long j8 = z3 ? j5 : j3;
                        bu1 bu1Var3 = bu1Var2;
                        lu4 lu4VarB = g0a.b(r48.d(ln8.e(nt6.i(ze9.m(iu4Var, 0.0f, 0.0f, f3, 0.0f, 11), st6.s).c(new ys7()), bu1Var3), j7, il3Var), f2, f2);
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode2 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL2 = ra3Var2.l();
                        lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarB);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var6, ra3Var2, sn4VarD);
                        t58.e(xj1Var5, ra3Var2, qk5VarL2);
                        hi0.r(iHashCode2, ra3Var2, xj1Var4, ra3Var2);
                        t58.e(xj1Var7, ra3Var2, lu4VarD2);
                        lu4 lu4VarQ = nt6.q(g0a.b(t70.a.a(iu4Var, b30Var2), f2, f2), 3);
                        String str = mr6Var.l;
                        if (str == null) {
                            str = "";
                        }
                        b30 b30Var3 = b30Var2;
                        String str2 = str;
                        jr3Var = jr3Var3;
                        b30Var = b30Var3;
                        xj1Var = xj1Var5;
                        j = j5;
                        xj1Var2 = xj1Var6;
                        nc7.b(str2, lu4VarQ, j8, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, hd7.a(((hn4) ra3Var2.j(jn4.a)).b.h, 0L, jaa.f(10), null, null, 0L, jaa.f(12), null, null, 0, 16646141), ra3Var, 0, 24576, 114680);
                        ra3Var2 = ra3Var;
                        ra3Var2.p(true);
                        ra3Var2.p(false);
                        bu1Var = bu1Var3;
                        j2 = j6;
                    } else if (iOrdinal != 2) {
                        ra3Var2.a0(371104296);
                        ra3Var2.p(false);
                        j2 = jC;
                        xj1Var = xj1Var5;
                        j = j5;
                        lo8Var = lo8Var4;
                        bu1Var = bu1Var2;
                        jr3Var = jr3Var3;
                        b30Var = b30Var2;
                        xj1Var2 = xj1Var6;
                    } else {
                        ra3Var2.a0(369572555);
                        boolean zF = ra3Var2.f(mr6Var.s);
                        Object objO2 = ra3Var2.O();
                        if (zF) {
                            lo8Var2 = lo8Var4;
                        } else {
                            lo8Var2 = lo8Var4;
                            if (objO2 == lo8Var2) {
                            }
                            wm4Var = (wm4) objO2;
                            if (wm4Var instanceof vm4) {
                                ra3Var2.a0(-265165580);
                                vm4Var = (vm4) wm4Var;
                                if (mr6Var.t == 0) {
                                    kt3Var = vm4Var.a;
                                } else {
                                    kt3Var = vm4Var.b;
                                }
                                zg5VarB = do8.d(kt3Var, ra3Var2);
                                ra3Var2.p(false);
                            } else {
                                if (wm4Var instanceof um4) {
                                    throw j33.c(-265167868, ra3Var2, false);
                                }
                                ra3Var2.a0(369966410);
                                if (mr6Var.t == 0) {
                                    i3 = ((um4) wm4Var).a;
                                } else {
                                    i3 = ((um4) wm4Var).b;
                                }
                                zg5VarB = r89.b(i3, ra3Var2, 0);
                                ra3Var2.p(false);
                            }
                            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 0.0f, f3, 0.0f, 11);
                            zg5 zg5Var = zg5VarB;
                            lo8 lo8Var5 = lo8Var2;
                            float f4 = st6.s;
                            lu4 lu4VarF = j33.f(g0a.b(r48.d(ln8.e(nt6.i(lu4VarM, f4), s86Var), jC, il3Var), f2, f2));
                            sn4 sn4VarD2 = o70.d(b30Var2, false);
                            long j9 = jC;
                            int iHashCode3 = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL3 = ra3Var2.l();
                            lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarF);
                            qk1.h.getClass();
                            ra3Var2.e0();
                            if (ra3Var2.S) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            t58.e(xj1Var6, ra3Var2, sn4VarD2);
                            t58.e(xj1Var5, ra3Var2, qk5VarL3);
                            hi0.r(iHashCode3, ra3Var2, xj1Var4, ra3Var2);
                            t58.e(xj1Var7, ra3Var2, lu4VarD3);
                            lo8Var = lo8Var5;
                            uq3.b(zg5Var, mr6Var.s, nt6.i(iu4Var, 0.64f * f4), j5, ra3Var2, 8, 0);
                            ra3Var2.p(true);
                            ra3Var2.p(false);
                            b30Var = b30Var2;
                            jr3Var = jr3Var3;
                            xj1Var = xj1Var5;
                            j = j5;
                            bu1Var = bu1Var2;
                            j2 = j9;
                            xj1Var2 = xj1Var6;
                        }
                        List list3 = xm4.a;
                        objO2 = xm4.a(mr6Var.s);
                        ra3Var2.k0(objO2);
                        wm4Var = (wm4) objO2;
                        if (wm4Var instanceof vm4) {
                            ra3Var2.a0(-265165580);
                            vm4Var = (vm4) wm4Var;
                            if (mr6Var.t == 0) {
                                kt3Var = vm4Var.a;
                            } else {
                                kt3Var = vm4Var.b;
                            }
                            zg5VarB = do8.d(kt3Var, ra3Var2);
                            ra3Var2.p(false);
                        } else {
                            if (wm4Var instanceof um4) {
                                throw j33.c(-265167868, ra3Var2, false);
                            }
                            ra3Var2.a0(369966410);
                            if (mr6Var.t == 0) {
                                i3 = ((um4) wm4Var).a;
                            } else {
                                i3 = ((um4) wm4Var).b;
                            }
                            zg5VarB = r89.b(i3, ra3Var2, 0);
                            ra3Var2.p(false);
                        }
                        lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 0.0f, f3, 0.0f, 11);
                        zg5 zg5Var2 = zg5VarB;
                        lo8 lo8Var6 = lo8Var2;
                        float f5 = st6.s;
                        lu4 lu4VarF2 = j33.f(g0a.b(r48.d(ln8.e(nt6.i(lu4VarM2, f5), s86Var), jC, il3Var), f2, f2));
                        sn4 sn4VarD3 = o70.d(b30Var2, false);
                        long j10 = jC;
                        int iHashCode4 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL4 = ra3Var2.l();
                        lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarF2);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var6, ra3Var2, sn4VarD3);
                        t58.e(xj1Var5, ra3Var2, qk5VarL4);
                        hi0.r(iHashCode4, ra3Var2, xj1Var4, ra3Var2);
                        t58.e(xj1Var7, ra3Var2, lu4VarD4);
                        lo8Var = lo8Var6;
                        uq3.b(zg5Var2, mr6Var.s, nt6.i(iu4Var, 0.64f * f5), j5, ra3Var2, 8, 0);
                        ra3Var2.p(true);
                        ra3Var2.p(false);
                        b30Var = b30Var2;
                        jr3Var = jr3Var3;
                        xj1Var = xj1Var5;
                        j = j5;
                        bu1Var = bu1Var2;
                        j2 = j10;
                        xj1Var2 = xj1Var6;
                    }
                } else {
                    b30Var = b30Var2;
                    long j11 = jC;
                    xj1Var = xj1Var5;
                    j = j5;
                    lo8Var = lo8Var4;
                    bu1Var = bu1Var2;
                    xj1Var2 = xj1Var6;
                    ra3Var2.a0(366830729);
                    boolean z4 = jr3Var == jr3Var2 && mr6Var.x != null;
                    j2 = j11;
                    lu4 lu4VarB2 = g0a.b(r48.d(ln8.e(nt6.i(ze9.m(iu4Var, 0.0f, 0.0f, f3, 0.0f, 11), st6.s).c(new ys7()), bu1Var), j2, il3Var), f2, f2);
                    if (z4) {
                        ra3Var2.a0(367417652);
                        ye yeVar = mr6Var.x;
                        if (yeVar == null) {
                            ra3Var2.a0(367417651);
                            z = false;
                            ra3Var2.p(false);
                        } else {
                            z = false;
                            ra3Var2.a0(367417652);
                            e5a.c(yeVar, mr6Var.c, lu4VarB2, null, new o40(5, j), ra3Var2, 0, 184);
                            ra3Var2.p(false);
                        }
                        ra3Var2.p(z);
                    } else {
                        j2 = j2;
                        z = false;
                        ra3Var2.a0(367832773);
                        ye yeVar2 = mr6Var.w;
                        if (yeVar2 == null) {
                            ra3Var2.a0(367832772);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(367832773);
                            e5a.c(yeVar2, mr6Var.c, lu4VarB2, null, null, ra3Var2, 0, 248);
                            ra3Var2.p(false);
                        }
                        ra3Var2.p(false);
                    }
                    ra3Var2.p(z);
                }
                j5 = j;
                jC = j2;
                i5 = i6;
                list2 = list2;
                xj1Var6 = xj1Var2;
                it = it2;
                b30Var2 = b30Var;
                s86Var = s86Var;
                lo8Var4 = lo8Var;
                e04Var = e04Var;
                xj1Var7 = xj1Var7;
                i4 = 1;
                bu1Var2 = bu1Var;
                xj1Var5 = xj1Var;
            }
            ra3Var2.p(false);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 19, lu4Var, y31Var, pg1Var);
        }
    }
}
