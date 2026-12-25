package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pn4 {
    public final u64 a;
    public boolean c;
    public boolean d;
    public in1 i;
    public final ic1 b = new ic1(17);
    public final ds1 e = new ds1(25);
    public final ty4 f = new ty4(new u64[16]);
    public final long g = 1;
    public final ty4 h = new ty4(new on4[16]);

    public pn4(u64 u64Var) {
        this.a = u64Var;
    }

    public static final boolean a(pn4 pn4Var, u64 u64Var, boolean z) {
        in1 in1Var;
        sl5 placementScope;
        bw3 bw3Var;
        u64 u64VarU;
        u64 u64Var2 = pn4Var.a;
        boolean z2 = u64Var.K0;
        y64 y64Var = u64Var.A0;
        boolean zC = false;
        if (!z2 && k(u64Var)) {
            if (u64Var == u64Var2) {
                in1Var = pn4Var.i;
                in1Var.getClass();
            } else {
                in1Var = null;
            }
            if (z) {
                zC = y64Var.e ? c(u64Var, in1Var) : false;
                if ((zC || y64Var.f) && oz3.d(u64Var.K(), Boolean.TRUE)) {
                    u64Var.L();
                }
            } else {
                boolean zD = u64Var.q() ? d(u64Var, in1Var) : false;
                if (u64Var.p() && (u64Var == u64Var2 || ((u64VarU = u64Var.u()) != null && u64VarU.J() && y64Var.p.o0))) {
                    if (u64Var == u64Var2) {
                        if (u64Var.w0 == s64.W) {
                            u64Var.d();
                        }
                        u64 u64VarU2 = u64Var.u();
                        if (u64VarU2 == null || (bw3Var = (bw3) u64VarU2.z0.d) == null || (placementScope = bw3Var.j0) == null) {
                            placementScope = ((uc) x64.a(u64Var)).getPlacementScope();
                        }
                        sl5.l(placementScope, y64Var.p, 0, 0);
                    } else {
                        u64Var.S();
                    }
                    ds1 ds1Var = pn4Var.e;
                    ds1Var.getClass();
                    if (u64Var.J0 > 0) {
                        ((ty4) ds1Var.V).c(u64Var);
                        u64Var.I0 = true;
                    }
                }
                zC = zD;
            }
            pn4Var.e();
        }
        return zC;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static boolean c(u64 u64Var, in1 in1Var) throws Throwable {
        boolean zL0;
        u64 u64Var2 = u64Var.b0;
        y64 y64Var = u64Var.A0;
        if (u64Var2 == null) {
            return false;
        }
        if (in1Var == null) {
            gh4 gh4Var = y64Var.q;
            in1 in1Var2 = gh4Var != null ? gh4Var.h0 : null;
            if (in1Var2 == null || u64Var2 == null) {
                zL0 = false;
            } else {
                gh4Var.getClass();
                zL0 = gh4Var.L0(in1Var2.a);
            }
        } else if (u64Var2 != null) {
            gh4 gh4Var2 = y64Var.q;
            gh4Var2.getClass();
            zL0 = gh4Var2.L0(in1Var.a);
        } else {
            zL0 = false;
        }
        u64 u64VarU = u64Var.u();
        if (zL0 && u64VarU != null) {
            if (u64VarU.b0 == null) {
                u64.W(u64VarU, false, 3);
                return zL0;
            }
            if (u64Var.s() == s64.U) {
                u64.U(u64VarU, false, 3);
                return zL0;
            }
            if (u64Var.s() == s64.V) {
                u64VarU.T(false);
            }
        }
        return zL0;
    }

    public static boolean d(u64 u64Var, in1 in1Var) throws Throwable {
        boolean zL0;
        s64 s64Var = s64.W;
        if (in1Var != null) {
            if (u64Var.w0 == s64Var) {
                u64Var.c();
            }
            zL0 = u64Var.A0.p.L0(in1Var.a);
        } else {
            rn4 rn4Var = u64Var.A0.p;
            in1 in1Var2 = rn4Var.d0 ? new in1(rn4Var.X) : null;
            if (in1Var2 != null) {
                if (u64Var.w0 == s64Var) {
                    u64Var.c();
                }
                zL0 = u64Var.A0.p.L0(in1Var2.a);
            } else {
                u64Var.getClass();
                zL0 = false;
            }
        }
        u64 u64VarU = u64Var.u();
        if (zL0 && u64VarU != null) {
            if (u64Var.r() == s64.U) {
                u64.W(u64VarU, false, 3);
                return zL0;
            }
            if (u64Var.r() == s64.V) {
                u64VarU.V(false);
            }
        }
        return zL0;
    }

    public static boolean i(u64 u64Var) {
        gh4 gh4Var;
        v64 v64Var;
        if (u64Var.A0.e) {
            return (u64Var.s() == s64.W && ((gh4Var = u64Var.A0.q) == null || (v64Var = gh4Var.m0) == null || !v64Var.e())) ? false : true;
        }
        return false;
    }

    public static boolean j(u64 u64Var) {
        if (!u64Var.q()) {
            return false;
        }
        do {
            if (u64Var.r() == s64.W && !u64Var.A0.p.s0.e()) {
                u64 u64VarU = u64Var.u();
                if ((u64VarU != null ? u64VarU.A0.d : null) != q64.U) {
                    return false;
                }
            }
            u64Var = u64Var.u();
            if (u64Var == null) {
                return false;
            }
        } while (!u64Var.J());
        return true;
    }

    public static boolean k(u64 u64Var) {
        gh4 gh4Var;
        v64 v64Var;
        y64 y64Var = u64Var.A0;
        return u64Var.J() || y64Var.p.o0 || j(u64Var) || oz3.d(u64Var.K(), Boolean.TRUE) || i(u64Var) || y64Var.p.s0.e() || !((gh4Var = y64Var.q) == null || (v64Var = gh4Var.m0) == null || !v64Var.e());
    }

    public final void b(boolean z) {
        ds1 ds1Var = this.e;
        if (z) {
            ty4 ty4Var = (ty4) ds1Var.V;
            u64 u64Var = this.a;
            if (u64Var.J0 > 0) {
                ty4Var.j();
                ty4Var.c(u64Var);
                u64Var.I0 = true;
            }
        }
        if (((ty4) ds1Var.V).W != 0) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                ds1Var.w();
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void e() {
        ty4 ty4Var = this.h;
        int i = ty4Var.W;
        if (i != 0) {
            Object[] objArr = ty4Var.U;
            for (int i2 = 0; i2 < i; i2++) {
                on4 on4Var = (on4) objArr[i2];
                if (on4Var.a.I()) {
                    boolean z = on4Var.b;
                    u64 u64Var = on4Var.a;
                    boolean z2 = on4Var.c;
                    if (z) {
                        u64.U(u64Var, z2, 2);
                    } else {
                        u64.W(u64Var, z2, 2);
                    }
                }
            }
            ty4Var.j();
        }
    }

    public final void f(u64 u64Var) {
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var2 = (u64) objArr[i2];
            if (oz3.d(u64Var2.K(), Boolean.TRUE) && !u64Var2.K0) {
                if (this.b.k(u64Var2)) {
                    u64Var2.L();
                }
                f(u64Var2);
            }
        }
    }

    public final void g(u64 u64Var, boolean z) {
        if (!this.c) {
            vv3.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? u64Var.A0.e : u64Var.q()) {
            vv3.a("node not yet measured");
        }
        h(u64Var, z);
    }

    public final void h(u64 u64Var, boolean z) throws Throwable {
        gh4 gh4Var;
        v64 v64Var;
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var2 = (u64) objArr[i2];
            s64 s64Var = s64.U;
            if ((!z && (u64Var2.r() == s64Var || u64Var2.A0.p.s0.e())) || (z && (u64Var2.s() == s64Var || ((gh4Var = u64Var2.A0.q) != null && (v64Var = gh4Var.m0) != null && v64Var.e())))) {
                boolean zB = m8a.b(u64Var2);
                y64 y64Var = u64Var2.A0;
                if (zB && !z) {
                    if (y64Var.e && this.b.k(u64Var2)) {
                        o(u64Var2, true);
                    } else {
                        g(u64Var2, true);
                    }
                }
                if (z ? y64Var.e : u64Var2.q()) {
                    o(u64Var2, z);
                }
                if (!(z ? y64Var.e : u64Var2.q())) {
                    h(u64Var2, z);
                }
            }
        }
        if (z ? u64Var.A0.e : u64Var.q()) {
            o(u64Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [ku4] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [ku4] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [ty4] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [ty4] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final boolean l(x83 x83Var) {
        boolean z;
        ku4 ku4Var;
        ?? B;
        boolean z2;
        u64 u64Var;
        boolean z3;
        boolean zO;
        ic1 ic1Var = this.b;
        u64 u64Var2 = this.a;
        if (!u64Var2.I()) {
            vv3.a("performMeasureAndLayout called with unattached root");
        }
        if (!u64Var2.J()) {
            vv3.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.c) {
            vv3.a("performMeasureAndLayout called during measure layout");
        }
        int i = 0;
        if (this.i != null) {
            this.c = true;
            this.d = true;
            try {
                boolean zA = ic1Var.A();
                i86 i86Var = (i86) ic1Var.V;
                if (zA) {
                    z = false;
                    while (true) {
                        i86 i86Var2 = (i86) ic1Var.X;
                        i86 i86Var3 = (i86) ic1Var.W;
                        if (!((gx6) i86Var.V).isEmpty()) {
                            u64Var = (u64) ((gx6) i86Var.V).first();
                            i86Var.u(u64Var);
                            z3 = u64Var.b0 != null;
                            z2 = false;
                        } else if (!((gx6) i86Var3.V).isEmpty()) {
                            u64Var = (u64) ((gx6) i86Var3.V).first();
                            i86Var3.u(u64Var);
                            z3 = u64Var.b0 != null;
                            z2 = true;
                        } else {
                            if (((gx6) i86Var2.V).isEmpty()) {
                                break;
                            }
                            u64 u64Var3 = (u64) ((gx6) i86Var2.V).first();
                            i86Var2.u(u64Var3);
                            z2 = true;
                            u64Var = u64Var3;
                            z3 = false;
                        }
                        if (z2) {
                            zO = a(this, u64Var, z3);
                        } else {
                            zO = o(u64Var, z3);
                            if (u64Var.A0.f) {
                                ic1Var.g(u64Var, b04.V);
                            }
                            if (u64Var.p()) {
                                ic1Var.g(u64Var, b04.X);
                            }
                        }
                        if (u64Var == u64Var2 && zO) {
                            z = true;
                        }
                    }
                    if (x83Var != null) {
                        x83Var.c();
                    }
                } else {
                    z = false;
                }
                this.c = false;
                this.d = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.c = false;
                    this.d = false;
                    throw th2;
                }
            }
        } else {
            z = false;
        }
        ty4 ty4Var = this.f;
        Object[] objArr = ty4Var.U;
        int i2 = ty4Var.W;
        int i3 = 0;
        while (i3 < i2) {
            gb gbVar = ((u64) objArr[i3]).z0;
            bw3 bw3Var = (bw3) gbVar.d;
            boolean zG = a45.g(4194304);
            if (zG) {
                ku4Var = bw3Var.W0;
            } else {
                ku4Var = bw3Var.W0.Y;
                if (ku4Var == null) {
                }
                i3++;
                i = 0;
            }
            i35 i35Var = z35.P0;
            ku4 ku4VarI1 = bw3Var.i1(zG);
            while (ku4VarI1 != null && (ku4VarI1.X & 4194304) != 0) {
                if ((ku4VarI1.W & 4194304) != 0) {
                    ?? r12 = ku4VarI1;
                    ?? ty4Var2 = 0;
                    while (r12 != 0) {
                        if (r12 instanceof a64) {
                            ((a64) r12).s((bw3) gbVar.d);
                        } else {
                            if ((r12.W & 4194304) != 0 && (r12 instanceof qb2)) {
                                ku4 ku4Var2 = ((qb2) r12).j0;
                                int i4 = i;
                                B = r12;
                                ty4Var2 = ty4Var2;
                                while (ku4Var2 != null) {
                                    if ((ku4Var2.W & 4194304) != 0) {
                                        i4++;
                                        ty4Var2 = ty4Var2;
                                        if (i4 == 1) {
                                            B = ku4Var2;
                                        } else {
                                            if (ty4Var2 == 0) {
                                                ty4Var2 = new ty4(new ku4[16]);
                                            }
                                            if (B != 0) {
                                                ty4Var2.c(B);
                                                B = 0;
                                            }
                                            ty4Var2.c(ku4Var2);
                                        }
                                    }
                                    ku4Var2 = ku4Var2.Z;
                                    B = B;
                                    ty4Var2 = ty4Var2;
                                }
                                if (i4 == 1) {
                                }
                            }
                            i = 0;
                            r12 = B;
                            ty4Var2 = ty4Var2;
                        }
                        B = x99.b(ty4Var2);
                        i = 0;
                        r12 = B;
                        ty4Var2 = ty4Var2;
                    }
                }
                if (ku4VarI1 == ku4Var) {
                    break;
                }
                ku4VarI1 = ku4VarI1.Z;
                i = 0;
            }
            i3++;
            i = 0;
        }
        ty4Var.j();
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [ku4] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [ku4] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public final void m(u64 u64Var, long j) {
        ku4 ku4Var;
        boolean z = u64Var.K0;
        y64 y64Var = u64Var.A0;
        if (z) {
            return;
        }
        u64 u64Var2 = this.a;
        if (u64Var == u64Var2) {
            vv3.a("measureAndLayout called on root");
        }
        if (!u64Var2.I()) {
            vv3.a("performMeasureAndLayout called with unattached root");
        }
        if (!u64Var2.J()) {
            vv3.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.c) {
            vv3.a("performMeasureAndLayout called during measure layout");
        }
        if (this.i != null) {
            this.c = true;
            this.d = false;
            try {
                ic1 ic1Var = this.b;
                ((i86) ic1Var.V).u(u64Var);
                ((i86) ic1Var.W).u(u64Var);
                ((i86) ic1Var.X).u(u64Var);
                if (c(u64Var, new in1(j)) || y64Var.f) {
                    if (oz3.d(u64Var.K(), Boolean.TRUE)) {
                        u64Var.L();
                    }
                }
                f(u64Var);
                if (u64Var.w0 == s64.W) {
                    u64Var.c();
                }
                boolean zL0 = y64Var.p.L0(j);
                u64 u64VarU = u64Var.u();
                if (zL0 && u64VarU != null) {
                    if (u64Var.r() == s64.U) {
                        u64.W(u64VarU, false, 3);
                    } else if (u64Var.r() == s64.V) {
                        u64VarU.V(false);
                    }
                }
                if (u64Var.p() && u64Var.J()) {
                    u64Var.S();
                    ds1 ds1Var = this.e;
                    ds1Var.getClass();
                    if (u64Var.J0 > 0) {
                        ((ty4) ds1Var.V).c(u64Var);
                        u64Var.I0 = true;
                    }
                }
                e();
                this.c = false;
                this.d = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.c = false;
                    this.d = false;
                    throw th2;
                }
            }
        }
        ty4 ty4Var = this.f;
        Object[] objArr = ty4Var.U;
        int i = ty4Var.W;
        for (int i2 = 0; i2 < i; i2++) {
            gb gbVar = ((u64) objArr[i2]).z0;
            bw3 bw3Var = (bw3) gbVar.d;
            boolean zG = a45.g(4194304);
            if (zG) {
                ku4Var = bw3Var.W0;
            } else {
                ku4Var = bw3Var.W0.Y;
                if (ku4Var == null) {
                }
            }
            i35 i35Var = z35.P0;
            for (ku4 ku4VarI1 = bw3Var.i1(zG); ku4VarI1 != null && (ku4VarI1.X & 4194304) != 0; ku4VarI1 = ku4VarI1.Z) {
                if ((ku4VarI1.W & 4194304) != 0) {
                    ?? B = ku4VarI1;
                    ?? ty4Var2 = 0;
                    while (B != 0) {
                        if (B instanceof a64) {
                            ((a64) B).s((bw3) gbVar.d);
                        } else if ((B.W & 4194304) != 0 && (B instanceof qb2)) {
                            ku4 ku4Var2 = ((qb2) B).j0;
                            int i3 = 0;
                            B = B;
                            ty4Var2 = ty4Var2;
                            while (ku4Var2 != null) {
                                if ((ku4Var2.W & 4194304) != 0) {
                                    i3++;
                                    ty4Var2 = ty4Var2;
                                    if (i3 == 1) {
                                        B = ku4Var2;
                                    } else {
                                        if (ty4Var2 == 0) {
                                            ty4Var2 = new ty4(new ku4[16]);
                                        }
                                        if (B != 0) {
                                            ty4Var2.c(B);
                                            B = 0;
                                        }
                                        ty4Var2.c(ku4Var2);
                                    }
                                }
                                ku4Var2 = ku4Var2.Z;
                                B = B;
                                ty4Var2 = ty4Var2;
                            }
                            if (i3 == 1) {
                            }
                        }
                        B = x99.b(ty4Var2);
                    }
                }
                if (ku4VarI1 == ku4Var) {
                    break;
                }
            }
        }
        ty4Var.j();
    }

    public final void n() {
        ic1 ic1Var = this.b;
        if (ic1Var.A()) {
            u64 u64Var = this.a;
            if (!u64Var.I()) {
                vv3.a("performMeasureAndLayout called with unattached root");
            }
            if (!u64Var.J()) {
                vv3.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.c) {
                vv3.a("performMeasureAndLayout called during measure layout");
            }
            if (this.i != null) {
                this.c = true;
                this.d = false;
                try {
                    if ((((gx6) ((i86) ic1Var.X).V).isEmpty() || ((gx6) ((i86) ic1Var.V).V).isEmpty()) ? false : true) {
                        if (u64Var.b0 != null) {
                            q(u64Var, true);
                        } else {
                            p(u64Var);
                        }
                    }
                    q(u64Var, false);
                    this.c = false;
                    this.d = false;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.c = false;
                        this.d = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public final boolean o(u64 u64Var, boolean z) throws Throwable {
        in1 in1Var;
        boolean zD = false;
        if (!u64Var.K0 && k(u64Var)) {
            if (u64Var == this.a) {
                in1Var = this.i;
                in1Var.getClass();
            } else {
                in1Var = null;
            }
            if (z) {
                if (u64Var.A0.e) {
                    zD = c(u64Var, in1Var);
                }
            } else if (u64Var.q()) {
                zD = d(u64Var, in1Var);
            }
            e();
        }
        return zD;
    }

    public final void p(u64 u64Var) throws Throwable {
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var2 = (u64) objArr[i2];
            if (u64Var2.r() == s64.U || u64Var2.A0.p.s0.e()) {
                if (m8a.b(u64Var2)) {
                    q(u64Var2, true);
                } else {
                    p(u64Var2);
                }
            }
        }
    }

    public final void q(u64 u64Var, boolean z) throws Throwable {
        in1 in1Var;
        if (u64Var.K0) {
            return;
        }
        if (u64Var == this.a) {
            in1Var = this.i;
            in1Var.getClass();
        } else {
            in1Var = null;
        }
        if (z) {
            c(u64Var, in1Var);
        } else {
            d(u64Var, in1Var);
        }
    }

    public final boolean r(u64 u64Var, boolean z) {
        int iOrdinal = u64Var.A0.d.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                this.h.c(new on4(u64Var, false, z));
            } else {
                if (iOrdinal != 4) {
                    ev2.m();
                    return false;
                }
                if (!u64Var.q() || z) {
                    u64Var.A0.p.p0 = true;
                    if (!u64Var.K0 && (u64Var.J() || j(u64Var))) {
                        u64 u64VarU = u64Var.u();
                        if (u64VarU == null || !u64VarU.q()) {
                            this.b.g(u64Var, b04.W);
                        }
                        if (!this.d) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void s(long j) {
        in1 in1Var = this.i;
        if (in1Var == null ? false : in1.b(in1Var.a, j)) {
            return;
        }
        if (this.c) {
            vv3.a("updateRootConstraints called while measuring");
        }
        this.i = new in1(j);
        u64 u64Var = this.a;
        boolean zI = u64Var.I();
        y64 y64Var = u64Var.A0;
        if (zI) {
            u64 u64Var2 = u64Var.b0;
            if (u64Var2 != null) {
                y64Var.e = true;
            }
            y64Var.p.p0 = true;
            this.b.g(u64Var, u64Var2 != null ? b04.U : b04.W);
        }
    }
}
