package defpackage;

import android.os.Trace;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gd7 extends ku4 implements m64, kj2, qk6 {
    public String i0;
    public hd7 j0;
    public m53 k0;
    public int l0;
    public boolean m0;
    public int n0;
    public int o0;
    public HashMap p0;
    public xh5 q0;
    public ed7 r0;
    public fd7 s0;

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        xh5 xh5VarX0;
        fd7 fd7Var = this.s0;
        if (fd7Var == null) {
            xh5VarX0 = X0();
        } else {
            if (!fd7Var.c) {
                fd7Var = null;
            }
            if (fd7Var == null || (xh5VarX0 = fd7Var.d) == null) {
                xh5VarX0 = X0();
            }
        }
        xh5VarX0.d(ah4Var);
        return xh5VarX0.a(i, ah4Var.getLayoutDirection());
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0016  */
    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        xh5 xh5VarX0;
        if (this.h0) {
            fd7 fd7Var = this.s0;
            if (fd7Var == null) {
                xh5VarX0 = X0();
            } else {
                if (!fd7Var.c) {
                    fd7Var = null;
                }
                if (fd7Var == null || (xh5VarX0 = fd7Var.d) == null) {
                    xh5VarX0 = X0();
                }
            }
            uf ufVar = xh5VarX0.j;
            if (ufVar == null) {
                yv3.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.q0 + ", textSubstitution=" + this.s0 + ")");
                ev2.q();
                return;
            }
            am0 am0VarQ = w64Var.U.V.q();
            boolean z = xh5VarX0.k;
            if (z) {
                long j = xh5VarX0.l;
                am0VarQ.m();
                am0VarQ.f(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
            }
            try {
                hd7 hd7Var = this.j0;
                px6 px6Var = hd7Var.a;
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
                    ufVar.f(am0VarQ, x80VarB, hd7Var.a.a.c(), io6Var2, ga7Var2, mj2Var2);
                } else {
                    long jB = ef1.j;
                    if (jB == 16) {
                        jB = hd7Var.b() != 16 ? hd7Var.b() : ef1.b;
                    }
                    ufVar.e(am0VarQ, jB, io6Var2, ga7Var2, mj2Var2, 3);
                }
            } finally {
                if (z) {
                    am0VarQ.j();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.m64
    public final int X(ah4 ah4Var, nn4 nn4Var, int i) {
        xh5 xh5VarX0;
        fd7 fd7Var = this.s0;
        if (fd7Var == null) {
            xh5VarX0 = X0();
        } else {
            if (!fd7Var.c) {
                fd7Var = null;
            }
            if (fd7Var == null || (xh5VarX0 = fd7Var.d) == null) {
                xh5VarX0 = X0();
            }
        }
        xh5VarX0.d(ah4Var);
        return i9a.b(xh5VarX0.e(ah4Var.getLayoutDirection()).b());
    }

    public final xh5 X0() {
        hd7 hd7Var = this.j0;
        if (this.q0 == null) {
            this.q0 = new xh5(this.i0, hd7Var, this.k0, this.l0, this.m0, this.n0, this.o0);
        }
        xh5 xh5Var = this.q0;
        xh5Var.getClass();
        return xh5Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x0005, B:5:0x0009, B:10:0x0011, B:13:0x0019, B:15:0x0028, B:16:0x002b, B:18:0x0036, B:20:0x0042, B:21:0x0049, B:22:0x0073, B:12:0x0015), top: B:28:0x0005 }] */
    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        xh5 xh5VarX0;
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            fd7 fd7Var = this.s0;
            if (fd7Var == null) {
                xh5VarX0 = X0();
            } else {
                if (!fd7Var.c) {
                    fd7Var = null;
                }
                if (fd7Var == null || (xh5VarX0 = fd7Var.d) == null) {
                    xh5VarX0 = X0();
                }
            }
            xh5VarX0.d(vn4Var);
            boolean zB = xh5VarX0.b(j, vn4Var.getLayoutDirection());
            wh5 wh5Var = xh5VarX0.n;
            if (wh5Var != null) {
                wh5Var.c();
            }
            uf ufVar = xh5VarX0.j;
            ufVar.getClass();
            qc7 qc7Var = ufVar.d;
            long j2 = xh5VarX0.l;
            if (zB) {
                x99.f(this, 2).n1();
                HashMap map = this.p0;
                if (map == null) {
                    map = new HashMap(2);
                    this.p0 = map;
                }
                map.put(s9.a, Integer.valueOf(Math.round(qc7Var.d(0) + 0.0f)));
                map.put(s9.b, Integer.valueOf(Math.round(qc7Var.d(qc7Var.g - 1) + 0.0f)));
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            tl5 tl5VarE = nn4Var.e(x39.e(i, i, i2, i2));
            HashMap map2 = this.p0;
            map2.getClass();
            return vn4Var.p0(i, i2, map2, new d0(tl5VarE, 25));
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.m64
    public final int g(ah4 ah4Var, nn4 nn4Var, int i) {
        xh5 xh5VarX0;
        fd7 fd7Var = this.s0;
        if (fd7Var == null) {
            xh5VarX0 = X0();
        } else {
            if (!fd7Var.c) {
                fd7Var = null;
            }
            if (fd7Var == null || (xh5VarX0 = fd7Var.d) == null) {
                xh5VarX0 = X0();
            }
        }
        xh5VarX0.d(ah4Var);
        return i9a.b(xh5VarX0.e(ah4Var.getLayoutDirection()).i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [z83] */
    /* JADX WARN: Type inference failed for: r0v2, types: [ed7] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        ed7 ed7Var = this.r0;
        ?? r0 = ed7Var;
        if (ed7Var == null) {
            final int i = 0;
            ?? r1 = new z83(this) { // from class: ed7
                public final /* synthetic */ gd7 V;

                {
                    this.V = this;
                }

                /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
                @Override // defpackage.z83
                public final Object n(Object obj) {
                    dc2 dc2Var;
                    sc7 sc7Var;
                    int i2 = i;
                    boolean z = true;
                    gd7 gd7Var = this.V;
                    switch (i2) {
                        case 0:
                            List list = (List) obj;
                            xh5 xh5VarX0 = gd7Var.X0();
                            hd7 hd7VarE = hd7.e(gd7Var.j0, ef1.j, 0L, null, null, 0L, 0, 0L, 16777214);
                            d64 d64Var = xh5VarX0.o;
                            sc7 sc7Var2 = null;
                            if (d64Var == null || (dc2Var = xh5VarX0.i) == null) {
                                sc7Var = null;
                            } else {
                                nm nmVar = new nm(xh5VarX0.a);
                                if (xh5VarX0.j == null || xh5VarX0.n == null) {
                                    sc7Var = null;
                                } else {
                                    long j = xh5VarX0.p & (-8589934589L);
                                    int i3 = xh5VarX0.f;
                                    boolean z2 = xh5VarX0.e;
                                    int i4 = xh5VarX0.d;
                                    m53 m53Var = xh5VarX0.c;
                                    kr2 kr2Var = kr2.U;
                                    sc7Var = new sc7(new rc7(nmVar, hd7VarE, kr2Var, i3, z2, i4, dc2Var, d64Var, m53Var, j), new vv4(new kf1(nmVar, hd7VarE, kr2Var, dc2Var, m53Var, z2), j, xh5VarX0.f, xh5VarX0.d), xh5VarX0.l);
                                }
                            }
                            if (sc7Var != null) {
                                list.add(sc7Var);
                                sc7Var2 = sc7Var;
                            }
                            return Boolean.valueOf(sc7Var2 != null);
                        case 1:
                            String str = ((nm) obj).V;
                            fd7 fd7Var = gd7Var.s0;
                            if (fd7Var == null) {
                                fd7 fd7Var2 = new fd7(gd7Var.i0, str);
                                xh5 xh5Var = new xh5(str, gd7Var.j0, gd7Var.k0, gd7Var.l0, gd7Var.m0, gd7Var.n0, gd7Var.o0);
                                xh5Var.d(gd7Var.X0().i);
                                fd7Var2.d = xh5Var;
                                gd7Var.s0 = fd7Var2;
                            } else if (!oz3.d(str, fd7Var.b)) {
                                fd7Var.b = str;
                                xh5 xh5Var2 = fd7Var.d;
                                if (xh5Var2 != null) {
                                    hd7 hd7Var = gd7Var.j0;
                                    m53 m53Var2 = gd7Var.k0;
                                    int i5 = gd7Var.l0;
                                    boolean z3 = gd7Var.m0;
                                    int i6 = gd7Var.n0;
                                    int i7 = gd7Var.o0;
                                    xh5Var2.a = str;
                                    xh5Var2.b = hd7Var;
                                    xh5Var2.c = m53Var2;
                                    xh5Var2.d = i5;
                                    xh5Var2.e = z3;
                                    xh5Var2.f = i6;
                                    xh5Var2.g = i7;
                                    xh5Var2.s = (xh5Var2.s << 2) | 2;
                                    xh5Var2.c();
                                }
                            }
                            o1a.c(gd7Var);
                            k8a.b(gd7Var);
                            df9.h(gd7Var);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            fd7 fd7Var3 = gd7Var.s0;
                            if (fd7Var3 == null) {
                                z = false;
                            } else {
                                fd7Var3.c = zBooleanValue;
                                o1a.c(gd7Var);
                                k8a.b(gd7Var);
                                df9.h(gd7Var);
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.r0 = r1;
            r0 = r1;
        }
        nm nmVar = new nm(this.i0);
        o34[] o34VarArr = xk6.a;
        zk6Var.b(wk6.C, qz8.k(nmVar));
        fd7 fd7Var = this.s0;
        if (fd7Var != null) {
            boolean z = fd7Var.c;
            yk6 yk6Var = wk6.E;
            o34[] o34VarArr2 = xk6.a;
            o34 o34Var = o34VarArr2[17];
            Boolean boolValueOf = Boolean.valueOf(z);
            yk6Var.getClass();
            zk6Var.b(yk6Var, boolValueOf);
            nm nmVar2 = new nm(fd7Var.b);
            yk6 yk6Var2 = wk6.D;
            o34 o34Var2 = o34VarArr2[16];
            yk6Var2.getClass();
            zk6Var.b(yk6Var2, nmVar2);
        }
        final int i2 = 1;
        zk6Var.b(mk6.l, new l1(null, new z83(this) { // from class: ed7
            public final /* synthetic */ gd7 V;

            {
                this.V = this;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
            @Override // defpackage.z83
            public final Object n(Object obj) {
                dc2 dc2Var;
                sc7 sc7Var;
                int i3 = i2;
                boolean z2 = true;
                gd7 gd7Var = this.V;
                switch (i3) {
                    case 0:
                        List list = (List) obj;
                        xh5 xh5VarX0 = gd7Var.X0();
                        hd7 hd7VarE = hd7.e(gd7Var.j0, ef1.j, 0L, null, null, 0L, 0, 0L, 16777214);
                        d64 d64Var = xh5VarX0.o;
                        sc7 sc7Var2 = null;
                        if (d64Var == null || (dc2Var = xh5VarX0.i) == null) {
                            sc7Var = null;
                        } else {
                            nm nmVar3 = new nm(xh5VarX0.a);
                            if (xh5VarX0.j == null || xh5VarX0.n == null) {
                                sc7Var = null;
                            } else {
                                long j = xh5VarX0.p & (-8589934589L);
                                int i4 = xh5VarX0.f;
                                boolean z3 = xh5VarX0.e;
                                int i5 = xh5VarX0.d;
                                m53 m53Var = xh5VarX0.c;
                                kr2 kr2Var = kr2.U;
                                sc7Var = new sc7(new rc7(nmVar3, hd7VarE, kr2Var, i4, z3, i5, dc2Var, d64Var, m53Var, j), new vv4(new kf1(nmVar3, hd7VarE, kr2Var, dc2Var, m53Var, z3), j, xh5VarX0.f, xh5VarX0.d), xh5VarX0.l);
                            }
                        }
                        if (sc7Var != null) {
                            list.add(sc7Var);
                            sc7Var2 = sc7Var;
                        }
                        return Boolean.valueOf(sc7Var2 != null);
                    case 1:
                        String str = ((nm) obj).V;
                        fd7 fd7Var2 = gd7Var.s0;
                        if (fd7Var2 == null) {
                            fd7 fd7Var3 = new fd7(gd7Var.i0, str);
                            xh5 xh5Var = new xh5(str, gd7Var.j0, gd7Var.k0, gd7Var.l0, gd7Var.m0, gd7Var.n0, gd7Var.o0);
                            xh5Var.d(gd7Var.X0().i);
                            fd7Var3.d = xh5Var;
                            gd7Var.s0 = fd7Var3;
                        } else if (!oz3.d(str, fd7Var2.b)) {
                            fd7Var2.b = str;
                            xh5 xh5Var2 = fd7Var2.d;
                            if (xh5Var2 != null) {
                                hd7 hd7Var = gd7Var.j0;
                                m53 m53Var2 = gd7Var.k0;
                                int i6 = gd7Var.l0;
                                boolean z4 = gd7Var.m0;
                                int i7 = gd7Var.n0;
                                int i8 = gd7Var.o0;
                                xh5Var2.a = str;
                                xh5Var2.b = hd7Var;
                                xh5Var2.c = m53Var2;
                                xh5Var2.d = i6;
                                xh5Var2.e = z4;
                                xh5Var2.f = i7;
                                xh5Var2.g = i8;
                                xh5Var2.s = (xh5Var2.s << 2) | 2;
                                xh5Var2.c();
                            }
                        }
                        o1a.c(gd7Var);
                        k8a.b(gd7Var);
                        df9.h(gd7Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        fd7 fd7Var4 = gd7Var.s0;
                        if (fd7Var4 == null) {
                            z2 = false;
                        } else {
                            fd7Var4.c = zBooleanValue;
                            o1a.c(gd7Var);
                            k8a.b(gd7Var);
                            df9.h(gd7Var);
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final int i3 = 2;
        zk6Var.b(mk6.m, new l1(null, new z83(this) { // from class: ed7
            public final /* synthetic */ gd7 V;

            {
                this.V = this;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
            @Override // defpackage.z83
            public final Object n(Object obj) {
                dc2 dc2Var;
                sc7 sc7Var;
                int i4 = i3;
                boolean z2 = true;
                gd7 gd7Var = this.V;
                switch (i4) {
                    case 0:
                        List list = (List) obj;
                        xh5 xh5VarX0 = gd7Var.X0();
                        hd7 hd7VarE = hd7.e(gd7Var.j0, ef1.j, 0L, null, null, 0L, 0, 0L, 16777214);
                        d64 d64Var = xh5VarX0.o;
                        sc7 sc7Var2 = null;
                        if (d64Var == null || (dc2Var = xh5VarX0.i) == null) {
                            sc7Var = null;
                        } else {
                            nm nmVar3 = new nm(xh5VarX0.a);
                            if (xh5VarX0.j == null || xh5VarX0.n == null) {
                                sc7Var = null;
                            } else {
                                long j = xh5VarX0.p & (-8589934589L);
                                int i5 = xh5VarX0.f;
                                boolean z3 = xh5VarX0.e;
                                int i6 = xh5VarX0.d;
                                m53 m53Var = xh5VarX0.c;
                                kr2 kr2Var = kr2.U;
                                sc7Var = new sc7(new rc7(nmVar3, hd7VarE, kr2Var, i5, z3, i6, dc2Var, d64Var, m53Var, j), new vv4(new kf1(nmVar3, hd7VarE, kr2Var, dc2Var, m53Var, z3), j, xh5VarX0.f, xh5VarX0.d), xh5VarX0.l);
                            }
                        }
                        if (sc7Var != null) {
                            list.add(sc7Var);
                            sc7Var2 = sc7Var;
                        }
                        return Boolean.valueOf(sc7Var2 != null);
                    case 1:
                        String str = ((nm) obj).V;
                        fd7 fd7Var2 = gd7Var.s0;
                        if (fd7Var2 == null) {
                            fd7 fd7Var3 = new fd7(gd7Var.i0, str);
                            xh5 xh5Var = new xh5(str, gd7Var.j0, gd7Var.k0, gd7Var.l0, gd7Var.m0, gd7Var.n0, gd7Var.o0);
                            xh5Var.d(gd7Var.X0().i);
                            fd7Var3.d = xh5Var;
                            gd7Var.s0 = fd7Var3;
                        } else if (!oz3.d(str, fd7Var2.b)) {
                            fd7Var2.b = str;
                            xh5 xh5Var2 = fd7Var2.d;
                            if (xh5Var2 != null) {
                                hd7 hd7Var = gd7Var.j0;
                                m53 m53Var2 = gd7Var.k0;
                                int i7 = gd7Var.l0;
                                boolean z4 = gd7Var.m0;
                                int i8 = gd7Var.n0;
                                int i9 = gd7Var.o0;
                                xh5Var2.a = str;
                                xh5Var2.b = hd7Var;
                                xh5Var2.c = m53Var2;
                                xh5Var2.d = i7;
                                xh5Var2.e = z4;
                                xh5Var2.f = i8;
                                xh5Var2.g = i9;
                                xh5Var2.s = (xh5Var2.s << 2) | 2;
                                xh5Var2.c();
                            }
                        }
                        o1a.c(gd7Var);
                        k8a.b(gd7Var);
                        df9.h(gd7Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        fd7 fd7Var4 = gd7Var.s0;
                        if (fd7Var4 == null) {
                            z2 = false;
                        } else {
                            fd7Var4.c = zBooleanValue;
                            o1a.c(gd7Var);
                            k8a.b(gd7Var);
                            df9.h(gd7Var);
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        zk6Var.b(mk6.n, new l1(null, new gc7(1, this)));
        xk6.a(zk6Var, r0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        xh5 xh5VarX0;
        fd7 fd7Var = this.s0;
        if (fd7Var == null) {
            xh5VarX0 = X0();
        } else {
            if (!fd7Var.c) {
                fd7Var = null;
            }
            if (fd7Var == null || (xh5VarX0 = fd7Var.d) == null) {
                xh5VarX0 = X0();
            }
        }
        xh5VarX0.d(ah4Var);
        return xh5VarX0.a(i, ah4Var.getLayoutDirection());
    }
}
