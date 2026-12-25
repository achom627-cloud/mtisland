package defpackage;

import android.content.res.Resources;
import android.os.Build;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x1a {
    public static kt3 a;

    public static final void a(int i, ra3 ra3Var) {
        float f;
        oy4 oy4Var;
        Object sp2Var;
        lj ljVar;
        gr1 gr1Var;
        Object kd3Var;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-290648447);
        if (ra3Var2.R(i & 1, (i & 3) != 2)) {
            Resources resources = (Resources) ra3Var2.j(id.c);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(null);
                ra3Var2.k0(objO);
            }
            oy4 oy4Var2 = (oy4) objO;
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k((ch5) oy4Var2.getValue());
                ra3Var2.k0(objO2);
            }
            oy4 oy4Var3 = (oy4) objO2;
            if (((ch5) oy4Var2.getValue()) != null) {
                oy4Var3.setValue((ch5) oy4Var2.getValue());
            }
            ch5 ch5Var = (ch5) oy4Var2.getValue();
            Object objO3 = ra3Var2.O();
            if (objO3 == lo8Var) {
                objO3 = new v71(oy4Var2, null, 1);
                ra3Var2.k0(objO3);
            }
            f79.c((n93) objO3, ra3Var2, ch5Var);
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            Object objO4 = ra3Var2.O();
            if (objO4 == lo8Var) {
                objO4 = f79.j(ra3Var2);
                ra3Var2.k0(objO4);
            }
            gr1 gr1Var2 = (gr1) objO4;
            Object objO5 = ra3Var2.O();
            if (objO5 == lo8Var) {
                objO5 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO5);
            }
            oy4 oy4Var4 = (oy4) objO5;
            Object objO6 = ra3Var2.O();
            if (objO6 == lo8Var) {
                objO6 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO6);
            }
            oy4 oy4Var5 = (oy4) objO6;
            Object objO7 = ra3Var2.O();
            if (objO7 == lo8Var) {
                objO7 = pk4.a(0.0f);
                ra3Var2.k0(objO7);
            }
            lj ljVar2 = (lj) objO7;
            xy6 xy6VarE = u2a.e(0.5f, 400.0f, null, 4);
            if (((Boolean) oy4Var5.getValue()).booleanValue()) {
                f = 0.85f;
            } else {
                f = ((Boolean) oy4Var4.getValue()).booleanValue() ? 0.92f : 1.0f;
            }
            qz6 qz6VarB = wj.b(f, xy6VarE, "catPress", ra3Var2, 3120, 20);
            sn4 sn4VarD = o70.d(ro3.c0, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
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
            t58.e(xj1Var, ra3Var2, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            lu4 lu4VarI = nt6.i(iu4Var, 190.0f);
            boolean zH = ra3Var2.h(dt7Var);
            Object objO8 = ra3Var2.O();
            if (zH || objO8 == lo8Var) {
                oy4Var = oy4Var2;
                ljVar = ljVar2;
                gr1Var = gr1Var2;
                sp2Var = new sp2(dt7Var, oy4Var, oy4Var3, oy4Var5, oy4Var4, 1);
                ra3Var2.k0(sp2Var);
            } else {
                sp2Var = objO8;
                ljVar = ljVar2;
                oy4Var = oy4Var2;
                gr1Var = gr1Var2;
            }
            mm7 mm7Var = mm7.a;
            lu4 lu4VarA = h67.a(lu4VarI, mm7Var, (PointerInputEventHandler) sp2Var);
            boolean zH2 = ra3Var2.h(gr1Var) | ra3Var2.h(ljVar) | ra3Var2.h(dt7Var);
            lj ljVar3 = ljVar;
            Object objO9 = ra3Var2.O();
            if (zH2 || objO9 == lo8Var) {
                oy4 oy4Var6 = oy4Var;
                kd3Var = new kd3(oy4Var4, ljVar3, dt7Var, oy4Var6, oy4Var3, gr1Var, xy6VarE);
                ljVar3 = ljVar3;
                oy4Var = oy4Var6;
                oy4Var3 = oy4Var3;
                ra3Var2.k0(kd3Var);
            } else {
                kd3Var = objO9;
            }
            lu4 lu4VarA2 = h67.a(lu4VarA, mm7Var, (PointerInputEventHandler) kd3Var);
            sn4 sn4VarD2 = o70.d(ro3.Z, false);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarA2);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD2);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            hw4.a.s(Float.valueOf(((Number) qz6VarB.getValue()).floatValue()), Float.valueOf(((Number) ljVar3.e()).floatValue() * 0.33f), ra3Var2, 384);
            ra3Var2.p(true);
            do4.d(((ch5) oy4Var.getValue()) != null, null, em7.a, em7.b, null, i29.c(-772147105, new d71(22, oy4Var3, resources), ra3Var2), ra3Var2, 196608, 18);
            ra3Var2 = ra3Var2;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xj1(i);
        }
    }

    public static final void b(final float f, final float f2, ra3 ra3Var, final int i) {
        int i2;
        ra3Var.c0(-1932271454);
        if ((i & 6) == 0) {
            i2 = (ra3Var.c(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.c(f2) ? 32 : 16;
        }
        int i3 = i2;
        int i4 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            jv3 jv3VarA = q5a.a(q5a.d("catBackdrop", ra3Var, 0), 0.0f, 360.0f, u2a.b(u2a.f(40000, 0, nm2.d, 2), null, 0L, 6), "catBackdropTurn", ra3Var, 29112, 0);
            z09 z09Var = en4.a;
            fn4 fn4VarG = n58.g(z09.r(), ra3Var);
            lu4 lu4VarI = nt6.i(iu4.b, 190.0f);
            boolean zF = ra3Var.f(jv3VarA) | ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new nf1(f, f2, jv3VarA, i4);
                ra3Var.k0(objO);
            }
            o70.a(r48.d(j89.b(lu4VarI, (z83) objO), ((hn4) ra3Var.j(jn4.a)).a.h, fn4VarG), ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: fd3
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    x1a.b(f, f2, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(final lu4 lu4Var, final int i, final int i2, final int i3, final long j, final long j2, final boolean z, boolean z2, final boolean z3, final z83 z83Var, z83 z83Var2, ra3 ra3Var, final int i4) {
        ra3 ra3Var2;
        float f;
        boolean z4;
        long j3;
        boolean z5;
        final boolean z6 = z2;
        final z83 z83Var3 = z83Var2;
        lu4Var.getClass();
        z83Var.getClass();
        z83Var3.getClass();
        ra3Var.c0(941576918);
        int i5 = i4 | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | (ra3Var.d(i2) ? 256 : 128) | (ra3Var.d(i3) ? 2048 : 1024) | (ra3Var.e(j) ? 16384 : 8192) | (ra3Var.e(j2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.g(z) ? 1048576 : 524288) | (ra3Var.g(z6) ? 8388608 : 4194304) | (ra3Var.g(z3) ? 67108864 : 33554432) | (ra3Var.h(z83Var) ? 536870912 : 268435456);
        char c = ra3Var.h(z83Var3) ? (char) 4 : (char) 2;
        if (ra3Var.R(i5 & 1, ((i5 & 306783379) == 306783378 && (c & 3) == 2) ? false : true)) {
            mo6 mo6Var = sq1.Y.U;
            if (!z6 || z) {
                float f2 = gn1.a;
                f = 0.5f;
            } else {
                float f3 = gn1.a;
                f = 1.0f;
            }
            qz6 qz6VarB = wj.b(f, null, null, ra3Var, 0, 30);
            lu4 lu4VarE = ln8.e(lu4Var, mo6Var);
            v76 v76VarA = k76.a(0L, null, 255);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = hi0.e(ra3Var);
            }
            nx4 nx4Var = (nx4) objO;
            int i6 = i5 & 29360128;
            boolean z7 = (i6 == 8388608) | ((i5 & 1879048192) == 536870912);
            Object objO2 = ra3Var.O();
            if (z7 || objO2 == lo8Var) {
                objO2 = new ia1(3, z83Var, z6);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarM = ze9.m(r48.d(u58.a(lu4VarE, nx4Var, v76VarA, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z8 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z8) {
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
            t58.e(xj1Var4, ra3Var, lu4VarD);
            float fFloatValue = ((Number) qz6VarB.getValue()).floatValue();
            iu4 iu4Var = iu4.b;
            s4a.b(s1a.a(iu4Var, fFloatValue), j, j2, i, ra3Var, ((i5 >> 9) & 1008) | ((i5 << 6) & 7168));
            lu4 lu4VarC = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB.getValue()).floatValue()), true);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            nc7.b(p6a.c(i2, ra3Var), nt6.p(iu4Var, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
            lu4 lu4VarP = nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2);
            nc7.b(p6a.c(i3, ra3Var), lu4VarP, p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
            int i7 = i5 >> 21;
            do4.b(ih1.a, z3, x79.e(iu4Var, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, hw4.c, ra3Var, 1572870 | (i7 & 112), 28);
            ra3Var.p(true);
            if (z2) {
                ra3Var.a0(-1536677344);
                j3 = p58.f(ra3Var).B;
                z4 = false;
            } else {
                z4 = false;
                ra3Var.a0(-1536675879);
                j3 = p58.f(ra3Var).A;
            }
            ra3Var.p(z4);
            qz6 qz6VarB2 = at6.b(j3, null, null, ra3Var, 0, 14);
            ra3Var2 = ra3Var;
            if (z) {
                ra3Var2.a0(-391943184);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-392257431);
                m7a m7aVar = m7a.h0;
                long j4 = ((ef1) qz6VarB2.getValue()).a;
                int i8 = st6.a;
                m7aVar.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j4, ra3Var, 3072);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            }
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            lu4 lu4VarB = nt6.b(iu4Var, 1.0f);
            Object objO3 = ra3Var2.O();
            if (objO3 == lo8Var) {
                objO3 = hi0.e(ra3Var2);
            }
            nx4 nx4Var2 = (nx4) objO3;
            int i9 = c & 14;
            boolean zH = (i6 == 8388608) | (i9 == 4) | ra3Var2.h(dt7Var);
            Object objO4 = ra3Var2.O();
            if (zH || objO4 == lo8Var) {
                objO4 = new yv2(z83Var3, z2, dt7Var);
                ra3Var2.k0(objO4);
            }
            lu4 lu4VarK = ze9.k(u58.a(lu4VarB, nx4Var2, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
            b30 b30Var = ro3.Z;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarK);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD);
            t58.e(xj1Var2, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD3);
            if (z) {
                ra3Var2.a0(-1209120507);
                int i10 = st6.a;
                lu4 lu4VarD4 = r48.d(nt6.i(iu4Var, 24.0f), p58.f(ra3Var2).c, t86.a);
                sn4 sn4VarD2 = o70.d(ro3.V, false);
                int iHashCode4 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL4 = ra3Var2.l();
                lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarD4);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, sn4VarD2);
                t58.e(xj1Var2, ra3Var2, qk5VarL4);
                hi0.r(iHashCode4, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD5);
                ra3 ra3Var3 = ra3Var2;
                uq3.b(r89.b(R.drawable.ic_crown_2, ra3Var2, 0), null, g0a.b(t70.a.a(iu4Var, b30Var), 0.9f, 0.9f), p58.f(ra3Var2).d, ra3Var3, 56, 0);
                ra3Var2 = ra3Var3;
                ra3Var2.p(true);
                ra3Var2.p(false);
                z6 = z2;
                z83Var3 = z83Var2;
            } else {
                ra3Var2.a0(-1208540838);
                boolean z9 = (i6 == 8388608) | (i9 == 4);
                Object objO5 = ra3Var2.O();
                if (z9 || objO5 == lo8Var) {
                    z6 = z2;
                    z83Var3 = z83Var2;
                    z5 = false;
                    objO5 = new dd3(0, z83Var3, z6);
                    ra3Var2.k0(objO5);
                } else {
                    z6 = z2;
                    z83Var3 = z83Var2;
                    z5 = false;
                }
                y2a.a(z6, (z83) objO5, ra3Var2, i7 & 14);
                ra3Var2.p(z5);
            }
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(i, i2, i3, j, j2, z, z6, z3, z83Var, z83Var3, i4) { // from class: ed3
                public final /* synthetic */ int V;
                public final /* synthetic */ int W;
                public final /* synthetic */ int X;
                public final /* synthetic */ long Y;
                public final /* synthetic */ long Z;
                public final /* synthetic */ boolean a0;
                public final /* synthetic */ boolean b0;
                public final /* synthetic */ boolean c0;
                public final /* synthetic */ z83 d0;
                public final /* synthetic */ z83 e0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    x1a.c(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void d(qd3 qd3Var, q05 q05Var, ra3 ra3Var, int i) {
        q05 q05Var2;
        ra3Var.c0(-683293309);
        int i2 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                qd3Var = (qd3) fz8.c(m26.a(qd3.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
            }
            int i3 = i2 & (-15);
            qd3 qd3Var2 = qd3Var;
            ra3Var.q();
            xl4.b(qd3Var2.d, q05Var, ra3Var, i3 & 112);
            q05Var2 = q05Var;
            g69.b(i29.c(-988967477, new cd3(q05Var2, qd3Var2, a5a.c(qd3Var2.g, ra3Var), ((Boolean) ra3Var.j(xq7.g)).booleanValue(), a5a.c(qd3Var2.f, ra3Var), a5a.c(qd3Var2.e, ra3Var)), ra3Var), ra3Var, 6);
            qd3Var = qd3Var2;
        } else {
            q05Var2 = q05Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, qd3Var, q05Var2, 13);
        }
    }

    public static final void e(List list, lu4 lu4Var, ra3 ra3Var, int i) {
        ra3Var.c0(-477650341);
        int i2 = (ra3Var.f(list) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            lu4 lu4VarQ = nt6.q(lu4Var, 3);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarQ);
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
            ra3Var.a0(-477029011);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ch5 ch5Var = (ch5) it.next();
                e5a.b(do8.d(no8.e(((Number) ch5Var.U).intValue(), ra3Var, 6), ra3Var), "", iu4.b, null, null, 0.0f, new o40(5, ((ef1) ch5Var.V).a), ra3Var, 440, 56);
            }
            ra3Var.p(false);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, list, lu4Var, 12);
        }
    }

    public static final void f(dt7 dt7Var, oy4 oy4Var, oy4 oy4Var2, j21 j21Var) {
        dt7Var.d();
        ch5 ch5Var = (ch5) oy4Var.getValue();
        oy4Var.setValue(new ch5(j21Var, Integer.valueOf(((ch5Var == null && (ch5Var = (ch5) oy4Var2.getValue()) == null) ? 0 : ((Number) ch5Var.V).intValue()) + 1)));
    }

    public static final kt3 g() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Sensors", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(7.76f, 16.24f);
        bj5VarI.d(6.67f, 15.16f, 6.0f, 13.66f, 6.0f, 12.0f);
        bj5VarI.m(0.67f, -3.16f, 1.76f, -4.24f);
        bj5VarI.i(1.42f, 1.42f);
        bj5VarI.d(8.45f, 9.9f, 8.0f, 10.9f, 8.0f, 12.0f);
        bj5VarI.e(0.0f, 1.1f, 0.45f, 2.1f, 1.17f, 2.83f);
        hi0.z(bj5VarI, 7.76f, 16.24f, 16.24f, 16.24f);
        bj5VarI.d(17.33f, 15.16f, 18.0f, 13.66f, 18.0f, 12.0f);
        bj5VarI.m(-0.67f, -3.16f, -1.76f, -4.24f);
        bj5VarI.i(-1.42f, 1.42f);
        bj5VarI.d(15.55f, 9.9f, 16.0f, 10.9f, 16.0f, 12.0f);
        bj5VarI.e(0.0f, 1.1f, -0.45f, 2.1f, -1.17f, 2.83f);
        hi0.z(bj5VarI, 16.24f, 16.24f, 12.0f, 10.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.m(0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.m(2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.l(13.1f, 10.0f, 12.0f, 10.0f);
        bj5VarI.c();
        bj5VarI.j(20.0f, 12.0f);
        bj5VarI.e(0.0f, 2.21f, -0.9f, 4.21f, -2.35f, 5.65f);
        bj5VarI.i(1.42f, 1.42f);
        bj5VarI.d(20.88f, 17.26f, 22.0f, 14.76f, 22.0f, 12.0f);
        bj5VarI.m(-1.12f, -5.26f, -2.93f, -7.07f);
        bj5VarI.i(-1.42f, 1.42f);
        bj5VarI.d(19.1f, 7.79f, 20.0f, 9.79f, 20.0f, 12.0f);
        hi0.y(bj5VarI, 6.35f, 6.35f, 4.93f, 4.93f);
        bj5VarI.d(3.12f, 6.74f, 2.0f, 9.24f, 2.0f, 12.0f);
        bj5VarI.m(1.12f, 5.26f, 2.93f, 7.07f);
        bj5VarI.i(1.42f, -1.42f);
        bj5VarI.d(4.9f, 16.21f, 4.0f, 14.21f, 4.0f, 12.0f);
        bj5VarI.l(4.9f, 7.79f, 6.35f, 6.35f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final long h(long j) {
        long j2 = 63 & j;
        int i = (int) j2;
        if (i <= 15) {
            return j;
        }
        if (i == kg1.u.c) {
            return hw4.j(j);
        }
        if ((i == kg1.v.c || i == kg1.w.c) && Build.VERSION.SDK_INT < 34) {
            return hw4.j(j);
        }
        return (i != kg1.x.c || Build.VERSION.SDK_INT >= 36) ? (j & (-64)) | (j2 - 1) : hw4.j(j);
    }

    public static final long i(long j) {
        int i = (int) (63 & j);
        return (i == kg1.x.c || i == kg1.s.c || i == kg1.t.c) ? h(ef1.a(j, kg1.e)) : h(j);
    }
}
