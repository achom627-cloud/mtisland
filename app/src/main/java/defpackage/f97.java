package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f97 extends ku4 implements m64, kj2, qk6 {
    public nm i0;
    public hd7 j0;
    public m53 k0;
    public z83 l0;
    public int m0;
    public boolean n0;
    public int o0;
    public int p0;
    public vv q0;
    public Map r0;
    public yv4 s0;
    public d97 t0;
    public e97 u0;

    @Override // defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        return Y0(ah4Var).a(i, ah4Var.getLayoutDirection());
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        if (this.h0) {
            am0 am0VarQ = w64Var.U.V.q();
            yv4 yv4VarY0 = Y0(w64Var);
            sc7 sc7Var = yv4VarY0.o;
            if (sc7Var == null) {
                e83.z(yv4VarY0, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: ");
                return;
            }
            vv4 vv4Var = sc7Var.b;
            boolean z = sc7Var.d() && this.m0 != 3;
            if (z) {
                long j = sc7Var.c;
                x16 x16VarC = nv9.c(0L, (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L));
                am0VarQ.m();
                am0.l(am0VarQ, x16VarC);
            }
            try {
                px6 px6Var = this.j0.a;
                ga7 ga7Var = px6Var.m;
                if (ga7Var == null) {
                    ga7Var = ga7.b;
                }
                ga7 ga7Var2 = ga7Var;
                io6 io6Var = px6Var.n;
                if (io6Var == null) {
                    io6Var = io6.d;
                }
                io6 io6Var2 = io6Var;
                mj2 mj2Var = px6Var.p;
                if (mj2Var == null) {
                    mj2Var = vz2.a;
                }
                mj2 mj2Var2 = mj2Var;
                x80 x80VarB = px6Var.a.b();
                if (x80VarB != null) {
                    vv4Var.k(am0VarQ, x80VarB, this.j0.a.a.c(), io6Var2, ga7Var2, mj2Var2);
                } else {
                    long jB = ef1.j;
                    if (jB == 16) {
                        jB = this.j0.b() != 16 ? this.j0.b() : ef1.b;
                    }
                    vv4.j(vv4Var, am0VarQ, jB, io6Var2, ga7Var2, mj2Var2, 0, 32);
                }
                if (z) {
                    am0VarQ.j();
                }
                e97 e97Var = this.u0;
                if (e97Var == null || !e97Var.c) {
                    nm nmVar = this.i0;
                    int length = nmVar.V.length();
                    List list = nmVar.U;
                    if (list != null) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            mm mmVar = (mm) list.get(i);
                            if ((mmVar.a instanceof ld4) && om.b(0, length, mmVar.b, mmVar.c)) {
                                w64Var.a();
                                return;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                if (!z) {
                    throw th;
                }
                am0VarQ.j();
                throw th;
            }
        }
    }

    @Override // defpackage.m64
    public final int X(ah4 ah4Var, nn4 nn4Var, int i) {
        return i9a.b(Y0(ah4Var).e(ah4Var.getLayoutDirection()).b());
    }

    public final yv4 X0() {
        if (this.s0 == null) {
            this.s0 = new yv4(this.i0, this.j0, this.k0, this.m0, this.n0, this.o0, this.p0, null, this.q0);
        }
        yv4 yv4Var = this.s0;
        yv4Var.getClass();
        return yv4Var;
    }

    public final yv4 Y0(dc2 dc2Var) {
        yv4 yv4Var;
        e97 e97Var = this.u0;
        if (e97Var != null && e97Var.c && (yv4Var = e97Var.d) != null) {
            yv4Var.d(dc2Var);
            return yv4Var;
        }
        yv4 yv4VarX0 = X0();
        yv4VarX0.d(dc2Var);
        return yv4VarX0;
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            yv4 yv4VarY0 = Y0(vn4Var);
            boolean zC = yv4VarY0.c(j, vn4Var.getLayoutDirection());
            sc7 sc7Var = yv4VarY0.o;
            if (sc7Var == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + yv4VarY0);
            }
            long j2 = sc7Var.c;
            sc7Var.b.a.c();
            if (zC) {
                x99.f(this, 2).n1();
                z83 z83Var = this.l0;
                if (z83Var != null) {
                    z83Var.n(sc7Var);
                }
                Map linkedHashMap = this.r0;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                linkedHashMap.put(s9.a, Integer.valueOf(Math.round(sc7Var.d)));
                linkedHashMap.put(s9.b, Integer.valueOf(Math.round(sc7Var.e)));
                this.r0 = linkedHashMap;
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            tl5 tl5VarE = nn4Var.e(x39.e(i, i, i2, i2));
            Map map = this.r0;
            map.getClass();
            un4 un4VarP0 = vn4Var.p0(i, i2, map, new d0(tl5VarE, 21));
            Trace.endSection();
            return un4VarP0;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // defpackage.m64
    public final int g(ah4 ah4Var, nn4 nn4Var, int i) {
        return i9a.b(Y0(ah4Var).e(ah4Var.getLayoutDirection()).i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [z83] */
    /* JADX WARN: Type inference failed for: r0v2, types: [d97] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        d97 d97Var = this.t0;
        ?? r0 = d97Var;
        if (d97Var == null) {
            final int i = 0;
            ?? r1 = new z83(this) { // from class: d97
                public final /* synthetic */ f97 V;

                {
                    this.V = this;
                }

                @Override // defpackage.z83
                public final Object n(Object obj) {
                    boolean z;
                    int i2 = i;
                    sc7 sc7Var = null;
                    f97 f97Var = this.V;
                    switch (i2) {
                        case 0:
                            List list = (List) obj;
                            sc7 sc7Var2 = f97Var.X0().o;
                            if (sc7Var2 != null) {
                                rc7 rc7Var = sc7Var2.a;
                                sc7 sc7Var3 = new sc7(new rc7(rc7Var.a, hd7.e(f97Var.j0, ef1.j, 0L, null, null, 0L, 0, 0L, 16777214), rc7Var.c, rc7Var.d, rc7Var.e, rc7Var.f, rc7Var.g, rc7Var.h, rc7Var.i, rc7Var.j), sc7Var2.b, sc7Var2.c);
                                list.add(sc7Var3);
                                sc7Var = sc7Var3;
                            }
                            return Boolean.valueOf(sc7Var != null);
                        case 1:
                            nm nmVar = (nm) obj;
                            e97 e97Var = f97Var.u0;
                            kr2 kr2Var = kr2.U;
                            if (e97Var == null) {
                                e97 e97Var2 = new e97(f97Var.i0, nmVar);
                                yv4 yv4Var = new yv4(nmVar, f97Var.j0, f97Var.k0, f97Var.m0, f97Var.n0, f97Var.o0, f97Var.p0, kr2Var, f97Var.q0);
                                yv4Var.d(f97Var.X0().k);
                                e97Var2.d = yv4Var;
                                f97Var.u0 = e97Var2;
                            } else if (!oz3.d(nmVar, e97Var.b)) {
                                e97Var.b = nmVar;
                                yv4 yv4Var2 = e97Var.d;
                                if (yv4Var2 != null) {
                                    hd7 hd7Var = f97Var.j0;
                                    m53 m53Var = f97Var.k0;
                                    int i3 = f97Var.m0;
                                    boolean z2 = f97Var.n0;
                                    int i4 = f97Var.o0;
                                    int i5 = f97Var.p0;
                                    vv vvVar = f97Var.q0;
                                    yv4Var2.a = nmVar;
                                    yv4Var2.f(hd7Var);
                                    yv4Var2.b = m53Var;
                                    yv4Var2.c = i3;
                                    yv4Var2.d = z2;
                                    yv4Var2.e = i4;
                                    yv4Var2.f = i5;
                                    yv4Var2.g = kr2Var;
                                    yv4Var2.h = vvVar;
                                    yv4Var2.s = (yv4Var2.s << 2) | 2;
                                    yv4Var2.m = null;
                                    yv4Var2.o = null;
                                    yv4Var2.q = -1;
                                    yv4Var2.p = -1;
                                    yv4Var2.r = null;
                                }
                            }
                            o1a.c(f97Var);
                            k8a.b(f97Var);
                            df9.h(f97Var);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            e97 e97Var3 = f97Var.u0;
                            if (e97Var3 == null) {
                                z = false;
                            } else {
                                if (e97Var3 != null) {
                                    e97Var3.c = zBooleanValue;
                                }
                                o1a.c(f97Var);
                                k8a.b(f97Var);
                                df9.h(f97Var);
                                z = true;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.t0 = r1;
            r0 = r1;
        }
        nm nmVar = this.i0;
        o34[] o34VarArr = xk6.a;
        zk6Var.b(wk6.C, qz8.k(nmVar));
        e97 e97Var = this.u0;
        if (e97Var != null) {
            nm nmVar2 = e97Var.b;
            yk6 yk6Var = wk6.D;
            o34[] o34VarArr2 = xk6.a;
            o34 o34Var = o34VarArr2[16];
            yk6Var.getClass();
            zk6Var.b(yk6Var, nmVar2);
            boolean z = e97Var.c;
            yk6 yk6Var2 = wk6.E;
            o34 o34Var2 = o34VarArr2[17];
            Boolean boolValueOf = Boolean.valueOf(z);
            yk6Var2.getClass();
            zk6Var.b(yk6Var2, boolValueOf);
        }
        final int i2 = 1;
        zk6Var.b(mk6.l, new l1(null, new z83(this) { // from class: d97
            public final /* synthetic */ f97 V;

            {
                this.V = this;
            }

            @Override // defpackage.z83
            public final Object n(Object obj) {
                boolean z2;
                int i3 = i2;
                sc7 sc7Var = null;
                f97 f97Var = this.V;
                switch (i3) {
                    case 0:
                        List list = (List) obj;
                        sc7 sc7Var2 = f97Var.X0().o;
                        if (sc7Var2 != null) {
                            rc7 rc7Var = sc7Var2.a;
                            sc7 sc7Var3 = new sc7(new rc7(rc7Var.a, hd7.e(f97Var.j0, ef1.j, 0L, null, null, 0L, 0, 0L, 16777214), rc7Var.c, rc7Var.d, rc7Var.e, rc7Var.f, rc7Var.g, rc7Var.h, rc7Var.i, rc7Var.j), sc7Var2.b, sc7Var2.c);
                            list.add(sc7Var3);
                            sc7Var = sc7Var3;
                        }
                        return Boolean.valueOf(sc7Var != null);
                    case 1:
                        nm nmVar3 = (nm) obj;
                        e97 e97Var2 = f97Var.u0;
                        kr2 kr2Var = kr2.U;
                        if (e97Var2 == null) {
                            e97 e97Var3 = new e97(f97Var.i0, nmVar3);
                            yv4 yv4Var = new yv4(nmVar3, f97Var.j0, f97Var.k0, f97Var.m0, f97Var.n0, f97Var.o0, f97Var.p0, kr2Var, f97Var.q0);
                            yv4Var.d(f97Var.X0().k);
                            e97Var3.d = yv4Var;
                            f97Var.u0 = e97Var3;
                        } else if (!oz3.d(nmVar3, e97Var2.b)) {
                            e97Var2.b = nmVar3;
                            yv4 yv4Var2 = e97Var2.d;
                            if (yv4Var2 != null) {
                                hd7 hd7Var = f97Var.j0;
                                m53 m53Var = f97Var.k0;
                                int i4 = f97Var.m0;
                                boolean z3 = f97Var.n0;
                                int i5 = f97Var.o0;
                                int i6 = f97Var.p0;
                                vv vvVar = f97Var.q0;
                                yv4Var2.a = nmVar3;
                                yv4Var2.f(hd7Var);
                                yv4Var2.b = m53Var;
                                yv4Var2.c = i4;
                                yv4Var2.d = z3;
                                yv4Var2.e = i5;
                                yv4Var2.f = i6;
                                yv4Var2.g = kr2Var;
                                yv4Var2.h = vvVar;
                                yv4Var2.s = (yv4Var2.s << 2) | 2;
                                yv4Var2.m = null;
                                yv4Var2.o = null;
                                yv4Var2.q = -1;
                                yv4Var2.p = -1;
                                yv4Var2.r = null;
                            }
                        }
                        o1a.c(f97Var);
                        k8a.b(f97Var);
                        df9.h(f97Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        e97 e97Var4 = f97Var.u0;
                        if (e97Var4 == null) {
                            z2 = false;
                        } else {
                            if (e97Var4 != null) {
                                e97Var4.c = zBooleanValue;
                            }
                            o1a.c(f97Var);
                            k8a.b(f97Var);
                            df9.h(f97Var);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final int i3 = 2;
        zk6Var.b(mk6.m, new l1(null, new z83(this) { // from class: d97
            public final /* synthetic */ f97 V;

            {
                this.V = this;
            }

            @Override // defpackage.z83
            public final Object n(Object obj) {
                boolean z2;
                int i4 = i3;
                sc7 sc7Var = null;
                f97 f97Var = this.V;
                switch (i4) {
                    case 0:
                        List list = (List) obj;
                        sc7 sc7Var2 = f97Var.X0().o;
                        if (sc7Var2 != null) {
                            rc7 rc7Var = sc7Var2.a;
                            sc7 sc7Var3 = new sc7(new rc7(rc7Var.a, hd7.e(f97Var.j0, ef1.j, 0L, null, null, 0L, 0, 0L, 16777214), rc7Var.c, rc7Var.d, rc7Var.e, rc7Var.f, rc7Var.g, rc7Var.h, rc7Var.i, rc7Var.j), sc7Var2.b, sc7Var2.c);
                            list.add(sc7Var3);
                            sc7Var = sc7Var3;
                        }
                        return Boolean.valueOf(sc7Var != null);
                    case 1:
                        nm nmVar3 = (nm) obj;
                        e97 e97Var2 = f97Var.u0;
                        kr2 kr2Var = kr2.U;
                        if (e97Var2 == null) {
                            e97 e97Var3 = new e97(f97Var.i0, nmVar3);
                            yv4 yv4Var = new yv4(nmVar3, f97Var.j0, f97Var.k0, f97Var.m0, f97Var.n0, f97Var.o0, f97Var.p0, kr2Var, f97Var.q0);
                            yv4Var.d(f97Var.X0().k);
                            e97Var3.d = yv4Var;
                            f97Var.u0 = e97Var3;
                        } else if (!oz3.d(nmVar3, e97Var2.b)) {
                            e97Var2.b = nmVar3;
                            yv4 yv4Var2 = e97Var2.d;
                            if (yv4Var2 != null) {
                                hd7 hd7Var = f97Var.j0;
                                m53 m53Var = f97Var.k0;
                                int i5 = f97Var.m0;
                                boolean z3 = f97Var.n0;
                                int i6 = f97Var.o0;
                                int i7 = f97Var.p0;
                                vv vvVar = f97Var.q0;
                                yv4Var2.a = nmVar3;
                                yv4Var2.f(hd7Var);
                                yv4Var2.b = m53Var;
                                yv4Var2.c = i5;
                                yv4Var2.d = z3;
                                yv4Var2.e = i6;
                                yv4Var2.f = i7;
                                yv4Var2.g = kr2Var;
                                yv4Var2.h = vvVar;
                                yv4Var2.s = (yv4Var2.s << 2) | 2;
                                yv4Var2.m = null;
                                yv4Var2.o = null;
                                yv4Var2.q = -1;
                                yv4Var2.p = -1;
                                yv4Var2.r = null;
                            }
                        }
                        o1a.c(f97Var);
                        k8a.b(f97Var);
                        df9.h(f97Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        e97 e97Var4 = f97Var.u0;
                        if (e97Var4 == null) {
                            z2 = false;
                        } else {
                            if (e97Var4 != null) {
                                e97Var4.c = zBooleanValue;
                            }
                            o1a.c(f97Var);
                            k8a.b(f97Var);
                            df9.h(f97Var);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        zk6Var.b(mk6.n, new l1(null, new fa5(26, this)));
        xk6.a(zk6Var, r0);
    }

    @Override // defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        return Y0(ah4Var).a(i, ah4Var.getLayoutDirection());
    }
}
