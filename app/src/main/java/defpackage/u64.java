package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u64 implements fk1, pf5, qk1 {
    public static final h86 L0 = new h86("Undefined intrinsics block and it is required", 1);
    public static final e04 M0 = new e04(7);
    public static final p64 N0 = new p64();
    public static final qg O0 = new qg(4);
    public final y64 A0;
    public i74 B0;
    public z35 C0;
    public boolean D0;
    public lu4 E0;
    public lu4 F0;
    public li G0;
    public ki H0;
    public boolean I0;
    public int J0;
    public boolean K0;
    public final boolean U;
    public int V;
    public boolean W;
    public long X;
    public boolean Y;
    public boolean Z;
    public int a0;
    public u64 b0;
    public int c0;
    public final ds1 d0;
    public ty4 e0;
    public boolean f0;
    public u64 g0;
    public of5 h0;
    public zt7 i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public nk6 m0;
    public boolean n0;
    public final ty4 o0;
    public boolean p0;
    public sn4 q0;
    public ds1 r0;
    public dc2 s0;
    public d64 t0;
    public yt7 u0;
    public ml1 v0;
    public s64 w0;
    public s64 x0;
    public boolean y0;
    public final gb z0;

    public u64(int i, boolean z) {
        this.U = z;
        this.V = i;
        this.X = 9223372034707292159L;
        this.Y = true;
        this.Z = true;
        this.a0 = -4;
        this.d0 = new ds1(21, new ty4(new u64[16]), new nz2(14, this));
        this.o0 = new ty4(new u64[16]);
        this.p0 = true;
        this.q0 = L0;
        this.s0 = x64.a;
        this.t0 = d64.U;
        this.u0 = N0;
        ml1.i.getClass();
        this.v0 = ll1.b;
        s64 s64Var = s64.W;
        this.w0 = s64Var;
        this.x0 = s64Var;
        this.z0 = new gb(this);
        this.A0 = new y64(this);
        this.D0 = true;
        this.E0 = iu4.b;
    }

    public static void U(u64 u64Var, boolean z, int i) {
        u64 u64VarU;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (u64Var.b0 == null) {
            vv3.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        of5 of5Var = u64Var.h0;
        if (of5Var == null || u64Var.k0 || u64Var.U) {
            return;
        }
        ((uc) of5Var).w(u64Var, true, z, z2);
        if (z3) {
            gh4 gh4Var = u64Var.A0.q;
            gh4Var.getClass();
            y64 y64Var = gh4Var.Z;
            u64 u64VarU2 = y64Var.a.u();
            s64 s64Var = y64Var.a.w0;
            if (u64VarU2 == null || s64Var == s64.W) {
                return;
            }
            while (u64VarU2.w0 == s64Var && (u64VarU = u64VarU2.u()) != null) {
                u64VarU2 = u64VarU;
            }
            int iOrdinal = s64Var.ordinal();
            if (iOrdinal == 0) {
                if (u64VarU2.b0 != null) {
                    U(u64VarU2, z, 6);
                    return;
                } else {
                    W(u64VarU2, z, 6);
                    return;
                }
            }
            if (iOrdinal != 1) {
                ev2.r("Intrinsics isn't used by the parent");
            } else if (u64VarU2.b0 != null) {
                u64VarU2.T(z);
            } else {
                u64VarU2.V(z);
            }
        }
    }

    public static void W(u64 u64Var, boolean z, int i) {
        of5 of5Var;
        u64 u64VarU;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (u64Var.k0 || u64Var.U || (of5Var = u64Var.h0) == null) {
            return;
        }
        ((uc) of5Var).w(u64Var, false, z, z2);
        if (z3) {
            y64 y64Var = u64Var.A0.p.Z;
            u64 u64VarU2 = y64Var.a.u();
            s64 s64Var = y64Var.a.w0;
            if (u64VarU2 == null || s64Var == s64.W) {
                return;
            }
            while (u64VarU2.w0 == s64Var && (u64VarU = u64VarU2.u()) != null) {
                u64VarU2 = u64VarU;
            }
            int iOrdinal = s64Var.ordinal();
            if (iOrdinal == 0) {
                W(u64VarU2, z, 6);
            } else if (iOrdinal == 1) {
                u64VarU2.V(z);
            } else {
                ev2.r("Intrinsics isn't used by the parent");
            }
        }
    }

    public static void X(u64 u64Var) {
        int i = t64.a[u64Var.A0.d.ordinal()];
        y64 y64Var = u64Var.A0;
        if (i != 1) {
            e83.x(y64Var.d, "Unexpected state ");
            return;
        }
        if (y64Var.e) {
            U(u64Var, true, 6);
            return;
        }
        if (y64Var.f) {
            u64Var.T(true);
        }
        if (u64Var.q()) {
            W(u64Var, true, 6);
        } else if (u64Var.p()) {
            u64Var.V(true);
        }
    }

    private final String j(u64 u64Var) {
        String strF = f(0);
        u64 u64Var2 = u64Var.g0;
        return "Cannot insert " + u64Var + " because it already has a parent or an owner. This tree: " + strF + " Other tree: " + (u64Var2 != null ? u64Var2.f(0) : null);
    }

    public final void A(long j, jk3 jk3Var, int i, boolean z) {
        gb gbVar = this.z0;
        z35 z35Var = (z35) gbVar.e;
        i35 i35Var = z35.P0;
        ((z35) gbVar.e).l1(z35.U0, z35Var.c1(j), jk3Var, i, z);
    }

    public final void B(int i, u64 u64Var) {
        if (u64Var.g0 != null && u64Var.h0 != null) {
            vv3.b(j(u64Var));
        }
        u64Var.g0 = this;
        ds1 ds1Var = this.d0;
        ((ty4) ds1Var.V).b(i, u64Var);
        ((nz2) ds1Var.W).c();
        P();
        if (u64Var.U) {
            this.c0++;
        }
        H();
        of5 of5Var = this.h0;
        if (of5Var != null) {
            u64Var.b(of5Var);
        }
        if (u64Var.A0.l > 0) {
            y64 y64Var = this.A0;
            y64Var.d(y64Var.l + 1);
        }
        if (u64Var.J0 > 0) {
            b0(this.J0 + 1);
        }
    }

    public final void C() {
        if (this.D0) {
            gb gbVar = this.z0;
            z35 z35Var = (bw3) gbVar.d;
            z35 z35Var2 = ((z35) gbVar.e).q0;
            this.C0 = null;
            while (!oz3.d(z35Var, z35Var2)) {
                if ((z35Var != null ? z35Var.N0 : null) != null) {
                    this.C0 = z35Var;
                    break;
                }
                z35Var = z35Var != null ? z35Var.q0 : null;
            }
            this.D0 = false;
        }
        z35 z35Var3 = this.C0;
        if (z35Var3 != null && z35Var3.N0 == null) {
            throw uq1.f("layer was not set. This error is usually caused by operating off of the UI thread. Did you call invalidate() instead of postInvalidate()?");
        }
        if (z35Var3 != null) {
            z35Var3.n1();
            return;
        }
        u64 u64VarU = u();
        if (u64VarU != null) {
            u64VarU.C();
            return;
        }
        of5 of5Var = this.h0;
        if (of5Var != null) {
            ((uc) of5Var).invalidate();
        }
    }

    @Override // defpackage.pf5
    public final boolean D() {
        return I();
    }

    public final void E() {
        gb gbVar = this.z0;
        z35 z35Var = (z35) gbVar.e;
        bw3 bw3Var = (bw3) gbVar.d;
        while (z35Var != bw3Var) {
            z35Var.getClass();
            o64 o64Var = (o64) z35Var;
            nf5 nf5Var = o64Var.N0;
            if (nf5Var != null) {
                ((vg3) nf5Var).c();
            }
            z35Var = o64Var.p0;
        }
        nf5 nf5Var2 = ((bw3) gbVar.d).N0;
        if (nf5Var2 != null) {
            ((vg3) nf5Var2).c();
        }
    }

    public final void F() {
        if (this.U) {
            u64 u64VarU = u();
            if (u64VarU != null) {
                u64VarU.F();
                return;
            }
            return;
        }
        if (this.b0 != null) {
            U(this, false, 7);
        } else {
            W(this, false, 7);
        }
    }

    public final void G() {
        if (this.n0) {
            return;
        }
        if (((v35) this.z0.c).Z != null || this.F0 != null) {
            this.l0 = true;
            return;
        }
        nk6 nk6Var = this.m0;
        this.n0 = true;
        j26 j26Var = new j26();
        j26Var.U = new nk6();
        qf5 snapshotObserver = ((uc) x64.a(this)).getSnapshotObserver();
        zy2 zy2Var = new zy2(13, this, j26Var);
        snapshotObserver.a.d(this, snapshotObserver.d, zy2Var);
        this.n0 = false;
        this.m0 = (nk6) j26Var.U;
        this.l0 = false;
        uc ucVar = (uc) x64.a(this);
        ucVar.getSemanticsOwner().b(this, nk6Var);
        ucVar.y();
    }

    public final void H() {
        u64 u64Var;
        if (this.c0 > 0) {
            this.f0 = true;
        }
        if (!this.U || (u64Var = this.g0) == null) {
            return;
        }
        u64Var.H();
    }

    public final boolean I() {
        return this.h0 != null;
    }

    public final boolean J() {
        return this.A0.p.n0;
    }

    public final Boolean K() {
        gh4 gh4Var = this.A0.q;
        if (gh4Var != null) {
            return Boolean.valueOf(gh4Var.l0 != fh4.W);
        }
        return null;
    }

    public final void L() {
        u64 u64VarU;
        if (this.w0 == s64.W) {
            d();
        }
        gh4 gh4Var = this.A0.q;
        gh4Var.getClass();
        boolean z = true;
        try {
            gh4Var.a0 = true;
            if (!gh4Var.f0) {
                vv3.b("replace() called on item that was not placed");
            }
            gh4Var.w0 = false;
            if (gh4Var.l0 == fh4.W) {
                z = false;
            }
            gh4Var.E0(gh4Var.i0, gh4Var.j0, gh4Var.k0);
            if (z && !gh4Var.w0 && (u64VarU = gh4Var.Z.a.u()) != null) {
                u64VarU.T(false);
            }
        } finally {
            gh4Var.a0 = false;
        }
    }

    public final void M(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            ds1 ds1Var = this.d0;
            ty4 ty4Var = (ty4) ds1Var.V;
            nz2 nz2Var = (nz2) ds1Var.W;
            Object objN = ty4Var.n(i5);
            nz2Var.c();
            ((ty4) ds1Var.V).b(i6, (u64) objN);
            nz2Var.c();
        }
        P();
        H();
        F();
    }

    public final void N(u64 u64Var) {
        if (u64Var.A0.l > 0) {
            y64 y64Var = this.A0;
            y64Var.d(y64Var.l - 1);
        }
        if (this.h0 != null) {
            u64Var.h();
        }
        u64Var.g0 = null;
        if (u64Var.J0 > 0) {
            b0(this.J0 - 1);
        }
        ((z35) u64Var.z0.e).q0 = null;
        if (u64Var.U) {
            this.c0--;
            ty4 ty4Var = (ty4) u64Var.d0.V;
            Object[] objArr = ty4Var.U;
            int i = ty4Var.W;
            for (int i2 = 0; i2 < i; i2++) {
                ((z35) ((u64) objArr[i2]).z0.e).q0 = null;
            }
        }
        H();
        P();
    }

    public final void O(z35 z35Var) {
        of5 of5Var = this.h0;
        z16 rectManager = of5Var != null ? ((uc) of5Var).getRectManager() : null;
        y64 y64Var = this.A0;
        boolean z = y64Var.d != q64.Y || q() || p();
        if (this.a0 != -4 && rectManager != null) {
            if (z35Var == ((z35) this.z0.e)) {
                this.Z = true;
                if (!z) {
                    rectManager.h(this);
                }
            } else {
                this.Y = true;
                ty4 ty4VarZ = z();
                Object[] objArr = ty4VarZ.U;
                int i = ty4VarZ.W;
                for (int i2 = 0; i2 < i; i2++) {
                    u64 u64Var = (u64) objArr[i2];
                    u64Var.Z = true;
                    if (!z) {
                        rectManager.h(u64Var);
                    }
                }
                if (this.a0 != -4) {
                    rectManager.f = true;
                    int iE = rectManager.e(this);
                    long[] jArr = (long[]) rectManager.c.W;
                    int i3 = iE + 2;
                    long j = jArr[i3];
                    jArr[i3] = j | (((j >> 63) & 1) << 60);
                }
                rectManager.k();
            }
        }
        y64Var.p.M0();
    }

    public final void P() {
        if (!this.U) {
            this.p0 = true;
            return;
        }
        u64 u64VarU = u();
        if (u64VarU != null) {
            u64VarU.P();
        }
    }

    public final void Q() {
        ds1 ds1Var = this.d0;
        int i = ((ty4) ds1Var.V).W;
        while (true) {
            i--;
            ty4 ty4Var = (ty4) ds1Var.V;
            if (-1 >= i) {
                ty4Var.j();
                ((nz2) ds1Var.W).c();
                return;
            }
            N((u64) ty4Var.U[i]);
        }
    }

    public final void R(int i, int i2) {
        if (i2 < 0) {
            vv3.a("count (" + i2 + ") must be greater than 0");
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            ds1 ds1Var = this.d0;
            N((u64) ((ty4) ds1Var.V).U[i3]);
            Object objN = ((ty4) ds1Var.V).n(i3);
            ((nz2) ds1Var.W).c();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void S() {
        u64 u64VarU;
        if (this.w0 == s64.W) {
            d();
        }
        rn4 rn4Var = this.A0.p;
        y64 y64Var = rn4Var.Z;
        try {
            rn4Var.a0 = true;
            if (!rn4Var.e0) {
                vv3.b("replace called on unplaced item");
            }
            boolean z = rn4Var.n0;
            rn4Var.C0(rn4Var.h0, rn4Var.k0, rn4Var.i0, rn4Var.j0);
            if (z && !rn4Var.A0 && (u64VarU = y64Var.a.u()) != null) {
                u64VarU.V(false);
            }
            rn4Var.a0 = false;
        } catch (Throwable th) {
            try {
                y64Var.a.Z(th);
                throw null;
            } catch (Throwable th2) {
                rn4Var.a0 = false;
                throw th2;
            }
        }
    }

    public final void T(boolean z) {
        of5 of5Var;
        if (this.U || (of5Var = this.h0) == null) {
            return;
        }
        ((uc) of5Var).x(this, true, z);
    }

    public final void V(boolean z) {
        of5 of5Var;
        if (this.U || (of5Var = this.h0) == null) {
            return;
        }
        ((uc) of5Var).x(this, false, z);
    }

    public final void Y() {
        ty4 ty4VarZ = z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var = (u64) objArr[i2];
            s64 s64Var = u64Var.x0;
            u64Var.w0 = s64Var;
            if (s64Var != s64.W) {
                u64Var.Y();
            }
        }
    }

    public final void Z(Throwable th) throws Throwable {
        ml1 ml1Var = this.v0;
        i07 i07Var = hl1.a;
        qk5 qk5Var = (qk5) ml1Var;
        qk5Var.getClass();
        gl1 gl1Var = (gl1) h39.c(qk5Var, i07Var);
        if (gl1Var == null) {
            throw th;
        }
        t29.c(th, new up0(13, gl1Var, this));
        throw th;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6031. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void a(defpackage.lu4 r24) {
        /*
            Method dump skipped, instruction units count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u64.a(lu4):void");
    }

    public final void a0(dc2 dc2Var) {
        if (oz3.d(this.s0, dc2Var)) {
            return;
        }
        this.s0 = dc2Var;
        F();
        u64 u64VarU = u();
        if (u64VarU != null) {
            u64VarU.C();
        } else {
            of5 of5Var = this.h0;
            if (of5Var != null) {
                ((uc) of5Var).invalidate();
            }
        }
        E();
        for (ku4 ku4Var = (ku4) this.z0.g; ku4Var != null; ku4Var = ku4Var.Z) {
            ku4Var.a();
        }
    }

    public final void b(of5 of5Var) {
        u64 u64Var;
        nk6 nk6VarW;
        if (this.h0 != null) {
            vv3.b("Cannot attach " + this + " as it already is attached.  Tree: " + f(0));
        }
        u64 u64Var2 = this.g0;
        if (u64Var2 != null && !oz3.d(u64Var2.h0, of5Var)) {
            u64 u64VarU = u();
            of5 of5Var2 = u64VarU != null ? u64VarU.h0 : null;
            String strF = f(0);
            u64 u64Var3 = this.g0;
            vv3.b("Attaching to a different owner(" + of5Var + ") than the parent's owner(" + of5Var2 + "). This tree: " + strF + " Parent tree: " + (u64Var3 != null ? u64Var3.f(0) : null));
        }
        u64 u64VarU2 = u();
        y64 y64Var = this.A0;
        if (u64VarU2 == null) {
            y64Var.p.n0 = true;
            ((uc) of5Var).getRectManager().h(this);
            gh4 gh4Var = y64Var.q;
            if (gh4Var != null) {
                gh4Var.l0 = fh4.U;
            }
        }
        gb gbVar = this.z0;
        ((z35) gbVar.e).q0 = u64VarU2 != null ? (bw3) u64VarU2.z0.d : null;
        this.h0 = of5Var;
        this.j0 = (u64VarU2 != null ? u64VarU2.j0 : -1) + 1;
        lu4 lu4Var = this.F0;
        if (lu4Var != null) {
            a(lu4Var);
        }
        this.F0 = null;
        ((uc) of5Var).getLayoutNodes().i(this.V, this);
        u64 u64Var4 = this.g0;
        if (u64Var4 == null || (u64Var = u64Var4.b0) == null) {
            u64Var = this.b0;
        }
        c0(u64Var);
        if (this.b0 == null && gbVar.j(512)) {
            c0(this);
        }
        if (!this.K0) {
            for (ku4 ku4Var = (ku4) gbVar.g; ku4Var != null; ku4Var = ku4Var.Z) {
                ku4Var.N0();
            }
        }
        ty4 ty4Var = (ty4) this.d0.V;
        Object[] objArr = ty4Var.U;
        int i = ty4Var.W;
        for (int i2 = 0; i2 < i; i2++) {
            ((u64) objArr[i2]).b(of5Var);
        }
        if (!this.K0) {
            gbVar.n();
        }
        F();
        if (u64VarU2 != null) {
            u64VarU2.F();
        }
        li liVar = this.G0;
        if (liVar != null) {
            liVar.n(of5Var);
        }
        y64Var.j();
        if (!this.K0 && gbVar.j(8)) {
            G();
        }
        qb autofillManager = ((uc) of5Var).m19getAutofillManager();
        if (autofillManager == null || (nk6VarW = w()) == null || !nk6VarW.U.b(wk6.r)) {
            return;
        }
        autofillManager.b0.a(this.V);
        autofillManager.U.Q(autofillManager.W, this.V, true);
    }

    public final void b0(int i) {
        u64 u64VarU;
        u64 u64VarU2;
        int i2 = this.J0;
        if (i2 != i) {
            if (i > 0 && i2 == 0 && (u64VarU2 = u()) != null) {
                u64VarU2.b0(u64VarU2.J0 + 1);
            }
            if (i == 0 && this.J0 > 0 && (u64VarU = u()) != null) {
                u64VarU.b0(u64VarU.J0 - 1);
            }
            this.J0 = i;
        }
    }

    public final void c() {
        this.x0 = this.w0;
        s64 s64Var = s64.W;
        this.w0 = s64Var;
        ty4 ty4VarZ = z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var = (u64) objArr[i2];
            if (u64Var.w0 != s64Var) {
                u64Var.c();
            }
        }
    }

    public final void c0(u64 u64Var) {
        if (oz3.d(u64Var, this.b0)) {
            return;
        }
        this.b0 = u64Var;
        y64 y64Var = this.A0;
        if (u64Var != null) {
            if (y64Var.q == null) {
                y64Var.q = new gh4(y64Var);
            }
            gb gbVar = this.z0;
            z35 z35Var = ((bw3) gbVar.d).p0;
            for (z35 z35Var2 = (z35) gbVar.e; !oz3.d(z35Var2, z35Var) && z35Var2 != null; z35Var2 = z35Var2.p0) {
                z35Var2.a1();
            }
        } else {
            y64Var.q = null;
            y64Var.f = false;
            y64Var.e = false;
        }
        F();
    }

    public final void d() {
        this.x0 = this.w0;
        this.w0 = s64.W;
        ty4 ty4VarZ = z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var = (u64) objArr[i2];
            if (u64Var.w0 == s64.V) {
                u64Var.d();
            }
        }
    }

    public final void d0(sn4 sn4Var) {
        if (oz3.d(this.q0, sn4Var)) {
            return;
        }
        this.q0 = sn4Var;
        ds1 ds1Var = this.r0;
        if (ds1Var != null) {
            ((ji5) ds1Var.W).setValue(sn4Var);
        }
        F();
    }

    @Override // defpackage.fk1
    public final void e() {
        zt7 zt7Var = this.i0;
        if (zt7Var != null) {
            zt7Var.e();
        }
        i74 i74Var = this.B0;
        if (i74Var != null) {
            i74Var.e();
        }
        gb gbVar = this.z0;
        z35 z35Var = ((bw3) gbVar.d).p0;
        for (z35 z35Var2 = (z35) gbVar.e; !oz3.d(z35Var2, z35Var) && z35Var2 != null; z35Var2 = z35Var2.p0) {
            z35Var2.s1();
        }
    }

    public final void e0(lu4 lu4Var) {
        if (this.U && this.E0 != iu4.b) {
            vv3.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.K0) {
            vv3.a("modifier is updated when deactivated");
        }
        if (!I()) {
            this.F0 = lu4Var;
            return;
        }
        a(lu4Var);
        if (this.l0) {
            G();
        }
    }

    public final String f(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        ty4 ty4VarZ = z();
        Object[] objArr = ty4VarZ.U;
        int i3 = ty4VarZ.W;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(((u64) objArr[i4]).f(i + 1));
        }
        String string = sb.toString();
        return i == 0 ? string.substring(0, string.length() - 1) : string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [ku4] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final void f0(yt7 yt7Var) {
        if (oz3.d(this.u0, yt7Var)) {
            return;
        }
        this.u0 = yt7Var;
        ku4 ku4Var = (ku4) this.z0.g;
        if ((ku4Var.X & 16) != 0) {
            while (ku4Var != null) {
                if ((ku4Var.W & 16) != 0) {
                    ?? B = ku4Var;
                    ?? ty4Var = 0;
                    while (B != 0) {
                        if (B instanceof oq5) {
                            ((oq5) B).i0();
                        } else if ((B.W & 16) != 0 && (B instanceof qb2)) {
                            ku4 ku4Var2 = ((qb2) B).j0;
                            int i = 0;
                            B = B;
                            ty4Var = ty4Var;
                            while (ku4Var2 != null) {
                                if ((ku4Var2.W & 16) != 0) {
                                    i++;
                                    ty4Var = ty4Var;
                                    if (i == 1) {
                                        B = ku4Var2;
                                    } else {
                                        if (ty4Var == 0) {
                                            ty4Var = new ty4(new ku4[16]);
                                        }
                                        if (B != 0) {
                                            ty4Var.c(B);
                                            B = 0;
                                        }
                                        ty4Var.c(ku4Var2);
                                    }
                                }
                                ku4Var2 = ku4Var2.Z;
                                B = B;
                                ty4Var = ty4Var;
                            }
                            if (i == 1) {
                            }
                        }
                        B = x99.b(ty4Var);
                    }
                }
                if ((ku4Var.X & 16) == 0) {
                    return;
                } else {
                    ku4Var = ku4Var.Z;
                }
            }
        }
    }

    @Override // defpackage.fk1
    public final void g() {
        qb autofillManager;
        zt7 zt7Var = this.i0;
        if (zt7Var != null) {
            zt7Var.g();
        }
        i74 i74Var = this.B0;
        if (i74Var != null) {
            i74Var.i(true);
        }
        this.K0 = true;
        ku4 ku4Var = (w77) this.z0.f;
        for (ku4 ku4Var2 = ku4Var; ku4Var2 != null; ku4Var2 = ku4Var2.Y) {
            if (ku4Var2.h0) {
                ku4Var2.S0();
            }
        }
        for (ku4 ku4Var3 = ku4Var; ku4Var3 != null; ku4Var3 = ku4Var3.Y) {
            if (ku4Var3.h0) {
                ku4Var3.U0();
            }
        }
        while (ku4Var != null) {
            if (ku4Var.h0) {
                ku4Var.O0();
            }
            ku4Var = ku4Var.Y;
        }
        if (I()) {
            this.m0 = null;
            this.l0 = false;
        }
        of5 of5Var = this.h0;
        if (of5Var == null || (autofillManager = ((uc) of5Var).m19getAutofillManager()) == null || !autofillManager.b0.g(this.V)) {
            return;
        }
        autofillManager.U.Q(autofillManager.W, this.V, false);
    }

    public final void g0() {
        if (this.c0 <= 0 || !this.f0) {
            return;
        }
        this.f0 = false;
        ty4 ty4Var = this.e0;
        if (ty4Var == null) {
            ty4Var = new ty4(new u64[16]);
            this.e0 = ty4Var;
        }
        ty4Var.j();
        ty4 ty4Var2 = (ty4) this.d0.V;
        Object[] objArr = ty4Var2.U;
        int i = ty4Var2.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var = (u64) objArr[i2];
            if (u64Var.U) {
                ty4Var.e(ty4Var.W, u64Var.z());
            } else {
                ty4Var.c(u64Var);
            }
        }
        y64 y64Var = this.A0;
        y64Var.p.u0 = true;
        gh4 gh4Var = y64Var.q;
        if (gh4Var != null) {
            gh4Var.o0 = true;
        }
    }

    public final void h() {
        v64 v64Var;
        of5 of5Var = this.h0;
        if (of5Var == null) {
            u64 u64VarU = u();
            vv3.c("Cannot detach node that is already detached!  Tree: " + (u64VarU != null ? u64VarU.f(0) : null));
            ev2.q();
            return;
        }
        u64 u64VarU2 = u();
        y64 y64Var = this.A0;
        if (u64VarU2 != null) {
            u64VarU2.C();
            u64VarU2.F();
            rn4 rn4Var = y64Var.p;
            s64 s64Var = s64.W;
            rn4Var.f0 = s64Var;
            gh4 gh4Var = y64Var.q;
            if (gh4Var != null) {
                gh4Var.d0 = s64Var;
            }
        }
        v64 v64Var2 = y64Var.p.s0;
        v64Var2.b = true;
        v64Var2.c = false;
        v64Var2.e = false;
        v64Var2.d = false;
        v64Var2.f = false;
        v64Var2.g = false;
        v64Var2.h = null;
        gh4 gh4Var2 = y64Var.q;
        if (gh4Var2 != null && (v64Var = gh4Var2.m0) != null) {
            v64Var.b = true;
            v64Var.c = false;
            v64Var.e = false;
            v64Var.d = false;
            v64Var.f = false;
            v64Var.g = false;
            v64Var.h = null;
        }
        gb gbVar = this.z0;
        ku4 ku4Var = (w77) gbVar.f;
        z35 z35Var = ((bw3) gbVar.d).p0;
        for (z35 z35Var2 = (z35) gbVar.e; !oz3.d(z35Var2, z35Var) && z35Var2 != null; z35Var2 = z35Var2.p0) {
            z35Var2.y1();
            if (z35Var2.o0.J()) {
                z35Var2.t1();
            }
        }
        ki kiVar = this.H0;
        if (kiVar != null) {
            kiVar.n(of5Var);
        }
        for (ku4 ku4Var2 = ku4Var; ku4Var2 != null; ku4Var2 = ku4Var2.Y) {
            if (ku4Var2.h0) {
                ku4Var2.U0();
            }
        }
        this.k0 = true;
        ty4 ty4Var = (ty4) this.d0.V;
        Object[] objArr = ty4Var.U;
        int i = ty4Var.W;
        for (int i2 = 0; i2 < i; i2++) {
            ((u64) objArr[i2]).h();
        }
        this.k0 = false;
        while (ku4Var != null) {
            if (ku4Var.h0) {
                ku4Var.O0();
            }
            ku4Var = ku4Var.Y;
        }
        uc ucVar = (uc) of5Var;
        ucVar.getLayoutNodes().g(this.V);
        pn4 pn4Var = ucVar.M0;
        ic1 ic1Var = pn4Var.b;
        ((i86) ic1Var.V).u(this);
        ((i86) ic1Var.W).u(this);
        ((i86) ic1Var.X).u(this);
        ((ty4) pn4Var.e.V).m(this);
        ucVar.H0 = true;
        qb autofillManager = ucVar.m19getAutofillManager();
        if (autofillManager != null && autofillManager.b0.g(this.V)) {
            autofillManager.U.Q(autofillManager.W, this.V, false);
        }
        ucVar.getRectManager().i(this);
        this.h0 = null;
        c0(null);
        this.j0 = 0;
        rn4 rn4Var2 = y64Var.p;
        rn4Var2.c0 = Integer.MAX_VALUE;
        rn4Var2.b0 = Integer.MAX_VALUE;
        rn4Var2.n0 = false;
        gh4 gh4Var3 = y64Var.q;
        if (gh4Var3 != null) {
            gh4Var3.c0 = Integer.MAX_VALUE;
            gh4Var3.b0 = Integer.MAX_VALUE;
            gh4Var3.l0 = fh4.W;
        }
        if (gbVar.j(8)) {
            nk6 nk6Var = this.m0;
            this.m0 = null;
            this.l0 = false;
            ucVar.getSemanticsOwner().b(this, nk6Var);
            ucVar.y();
        }
    }

    public final void i(am0 am0Var, tg3 tg3Var) throws Throwable {
        try {
            ((z35) this.z0.e).Y0(am0Var, tg3Var);
        } catch (Throwable th) {
            Z(th);
            throw null;
        }
    }

    public final void k() {
        if (this.b0 != null) {
            U(this, false, 5);
        } else {
            W(this, false, 5);
        }
        rn4 rn4Var = this.A0.p;
        in1 in1Var = rn4Var.d0 ? new in1(rn4Var.X) : null;
        of5 of5Var = this.h0;
        if (in1Var != null) {
            if (of5Var != null) {
                ((uc) of5Var).s(this, in1Var.a);
            }
        } else if (of5Var != null) {
            ((uc) of5Var).q(true);
        }
    }

    public final List l() {
        gh4 gh4Var = this.A0.q;
        gh4Var.getClass();
        ty4 ty4Var = gh4Var.n0;
        y64 y64Var = gh4Var.Z;
        y64Var.a.n();
        if (!gh4Var.o0) {
            return ty4Var.i();
        }
        u64 u64Var = y64Var.a;
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var2 = (u64) objArr[i2];
            if (ty4Var.W <= i2) {
                gh4 gh4Var2 = u64Var2.A0.q;
                gh4Var2.getClass();
                ty4Var.c(gh4Var2);
            } else {
                gh4 gh4Var3 = u64Var2.A0.q;
                gh4Var3.getClass();
                Object[] objArr2 = ty4Var.U;
                Object obj = objArr2[i2];
                objArr2[i2] = gh4Var3;
            }
        }
        ty4Var.o(((ty4) ((wx4) u64Var.n()).V).W, ty4Var.W);
        gh4Var.o0 = false;
        return ty4Var.i();
    }

    public final List m() {
        return this.A0.p.v0();
    }

    public final List n() {
        return z().i();
    }

    public final List o() {
        return ((ty4) this.d0.V).i();
    }

    public final boolean p() {
        return this.A0.p.q0;
    }

    public final boolean q() {
        return this.A0.p.p0;
    }

    public final s64 r() {
        return this.A0.p.f0;
    }

    public final s64 s() {
        s64 s64Var;
        gh4 gh4Var = this.A0.q;
        return (gh4Var == null || (s64Var = gh4Var.d0) == null) ? s64.W : s64Var;
    }

    public final ds1 t() {
        ds1 ds1Var = this.r0;
        if (ds1Var != null) {
            return ds1Var;
        }
        ds1 ds1Var2 = new ds1(this, this.q0);
        this.r0 = ds1Var2;
        return ds1Var2;
    }

    public final String toString() {
        return z6a.f(this) + " children: " + ((ty4) ((wx4) n()).V).W + " measurePolicy: " + this.q0 + " deactivated: " + this.K0 + " isVirtual: " + this.U + " isPlaced: " + J();
    }

    public final u64 u() {
        u64 u64Var = this.g0;
        while (u64Var != null && u64Var.U) {
            u64Var = u64Var.g0;
        }
        return u64Var;
    }

    public final int v() {
        return this.A0.p.c0;
    }

    public final nk6 w() {
        if (I() && !this.K0 && this.z0.j(8)) {
            return this.m0;
        }
        return null;
    }

    public final float x() {
        return this.A0.p.z0;
    }

    public final ty4 y() {
        boolean z = this.p0;
        ty4 ty4Var = this.o0;
        if (z) {
            ty4Var.j();
            ty4Var.e(ty4Var.W, z());
            Arrays.sort(ty4Var.U, 0, ty4Var.W, O0);
            this.p0 = false;
        }
        return ty4Var;
    }

    public final ty4 z() {
        g0();
        if (this.c0 == 0) {
            return (ty4) this.d0.V;
        }
        ty4 ty4Var = this.e0;
        ty4Var.getClass();
        return ty4Var;
    }

    public u64(int i) {
        this(pk6.a.addAndGet(1), (i & 1) == 0);
    }
}
