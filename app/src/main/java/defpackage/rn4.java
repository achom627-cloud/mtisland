package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rn4 extends tl5 implements nn4, t9, dv4 {
    public boolean A0;
    public z83 B0;
    public tg3 C0;
    public float E0;
    public final qn4 F0;
    public boolean G0;
    public final y64 Z;
    public boolean a0;
    public boolean d0;
    public boolean e0;
    public boolean g0;
    public z83 i0;
    public tg3 j0;
    public float k0;
    public Object m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public boolean v0;
    public final qn4 x0;
    public final qn4 y0;
    public float z0;
    public int b0 = Integer.MAX_VALUE;
    public int c0 = Integer.MAX_VALUE;
    public s64 f0 = s64.W;
    public long h0 = 0;
    public boolean l0 = true;
    public final v64 s0 = new v64(this, 0);
    public final ty4 t0 = new ty4(new rn4[16]);
    public boolean u0 = true;
    public long w0 = jn1.b(0, 0, 0, 0, 15);
    public long D0 = 0;

    /* JADX WARN: Type inference failed for: r2v3, types: [qn4] */
    /* JADX WARN: Type inference failed for: r2v4, types: [qn4] */
    /* JADX WARN: Type inference failed for: r7v4, types: [qn4] */
    public rn4(y64 y64Var) {
        this.Z = y64Var;
        final int i = 1;
        final int i2 = 0;
        this.x0 = new x83(this) { // from class: qn4
            public final /* synthetic */ rn4 V;

            {
                this.V = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x0124  */
            @Override // defpackage.x83
            public final Object c() {
                boolean z;
                sl5 placementScope;
                int i3 = i2;
                yx4 yx4Var = null;
                mm7 mm7Var = mm7.a;
                rn4 rn4Var = this.V;
                switch (i3) {
                    case 0:
                        rn4Var.Z.a().e(rn4Var.w0);
                        break;
                    case 1:
                        y64 y64Var2 = rn4Var.Z;
                        y64Var2.i = 0;
                        u64 u64Var = y64Var2.a;
                        ty4 ty4VarZ = u64Var.z();
                        Object[] objArr = ty4VarZ.U;
                        int i4 = ty4VarZ.W;
                        for (int i5 = 0; i5 < i4; i5++) {
                            rn4 rn4Var2 = ((u64) objArr[i5]).A0.p;
                            rn4Var2.b0 = rn4Var2.c0;
                            rn4Var2.c0 = Integer.MAX_VALUE;
                            rn4Var2.o0 = false;
                            if (rn4Var2.f0 == s64.V) {
                                rn4Var2.f0 = s64.W;
                            }
                        }
                        ty4 ty4VarZ2 = u64Var.z();
                        Object[] objArr2 = ty4VarZ2.U;
                        int i6 = ty4VarZ2.W;
                        for (int i7 = 0; i7 < i6; i7++) {
                            ((u64) objArr2[i7]).A0.p.s0.d = false;
                        }
                        wx4 wx4Var = (wx4) u64Var.n();
                        int i8 = ((ty4) wx4Var.V).W;
                        for (int i9 = 0; i9 < i8; i9++) {
                            u64 u64Var2 = (u64) wx4Var.get(i9);
                            if (((z35) u64Var2.z0.e).i0) {
                                if (yx4Var == null) {
                                    yx4Var = new yx4();
                                }
                                yx4Var.a(u64Var2);
                            }
                            ((z35) u64Var2.z0.e).i0 = rn4Var.r().i0;
                        }
                        rn4Var.r().M0().d();
                        wx4 wx4Var2 = (wx4) u64Var.n();
                        int i10 = ((ty4) wx4Var2.V).W;
                        for (int i11 = 0; i11 < i10; i11++) {
                            u64 u64Var3 = (u64) wx4Var2.get(i11);
                            if (yx4Var != null) {
                                z = true;
                                if (!yx4Var.e(u64Var3)) {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            ((z35) u64Var3.z0.e).i0 = z;
                        }
                        ty4 ty4VarZ3 = u64Var.z();
                        Object[] objArr3 = ty4VarZ3.U;
                        int i12 = ty4VarZ3.W;
                        for (int i13 = 0; i13 < i12; i13++) {
                            u64 u64Var4 = (u64) objArr3[i13];
                            y64 y64Var3 = u64Var4.A0;
                            if (y64Var3.p.b0 != u64Var4.v()) {
                                u64Var.P();
                                u64Var.C();
                                if (u64Var4.v() == Integer.MAX_VALUE) {
                                    if (y64Var3.c || m8a.b(u64Var4)) {
                                        gh4 gh4Var = y64Var3.q;
                                        gh4Var.getClass();
                                        gh4Var.w0(false);
                                    }
                                    y64Var3.p.y0();
                                }
                            }
                        }
                        ty4 ty4VarZ4 = u64Var.z();
                        Object[] objArr4 = ty4VarZ4.U;
                        int i14 = ty4VarZ4.W;
                        for (int i15 = 0; i15 < i14; i15++) {
                            v64 v64Var = ((u64) objArr4[i15]).A0.p.s0;
                            v64Var.e = v64Var.d;
                        }
                        break;
                    default:
                        y64 y64Var4 = rn4Var.Z;
                        z35 z35Var = y64Var4.a().q0;
                        if (z35Var == null || (placementScope = z35Var.j0) == null) {
                            placementScope = ((uc) x64.a(y64Var4.a)).getPlacementScope();
                        }
                        z83 z83Var = rn4Var.B0;
                        tg3 tg3Var = rn4Var.C0;
                        if (tg3Var != null) {
                            z35 z35VarA = y64Var4.a();
                            long j = rn4Var.D0;
                            float f = rn4Var.E0;
                            placementScope.getClass();
                            sl5.a(placementScope, z35VarA);
                            z35VarA.o0(lx3.d(j, z35VarA.Y), f, tg3Var);
                        } else if (z83Var == null) {
                            z35 z35VarA2 = y64Var4.a();
                            long j2 = rn4Var.D0;
                            float f2 = rn4Var.E0;
                            placementScope.getClass();
                            sl5.a(placementScope, z35VarA2);
                            z35VarA2.n0(lx3.d(j2, z35VarA2.Y), f2, null);
                        } else {
                            z35 z35VarA3 = y64Var4.a();
                            long j3 = rn4Var.D0;
                            float f3 = rn4Var.E0;
                            placementScope.getClass();
                            sl5.a(placementScope, z35VarA3);
                            z35VarA3.n0(lx3.d(j3, z35VarA3.Y), f3, z83Var);
                        }
                        break;
                }
                return mm7Var;
            }
        };
        this.y0 = new x83(this) { // from class: qn4
            public final /* synthetic */ rn4 V;

            {
                this.V = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x0124  */
            @Override // defpackage.x83
            public final Object c() {
                boolean z;
                sl5 placementScope;
                int i3 = i;
                yx4 yx4Var = null;
                mm7 mm7Var = mm7.a;
                rn4 rn4Var = this.V;
                switch (i3) {
                    case 0:
                        rn4Var.Z.a().e(rn4Var.w0);
                        break;
                    case 1:
                        y64 y64Var2 = rn4Var.Z;
                        y64Var2.i = 0;
                        u64 u64Var = y64Var2.a;
                        ty4 ty4VarZ = u64Var.z();
                        Object[] objArr = ty4VarZ.U;
                        int i4 = ty4VarZ.W;
                        for (int i5 = 0; i5 < i4; i5++) {
                            rn4 rn4Var2 = ((u64) objArr[i5]).A0.p;
                            rn4Var2.b0 = rn4Var2.c0;
                            rn4Var2.c0 = Integer.MAX_VALUE;
                            rn4Var2.o0 = false;
                            if (rn4Var2.f0 == s64.V) {
                                rn4Var2.f0 = s64.W;
                            }
                        }
                        ty4 ty4VarZ2 = u64Var.z();
                        Object[] objArr2 = ty4VarZ2.U;
                        int i6 = ty4VarZ2.W;
                        for (int i7 = 0; i7 < i6; i7++) {
                            ((u64) objArr2[i7]).A0.p.s0.d = false;
                        }
                        wx4 wx4Var = (wx4) u64Var.n();
                        int i8 = ((ty4) wx4Var.V).W;
                        for (int i9 = 0; i9 < i8; i9++) {
                            u64 u64Var2 = (u64) wx4Var.get(i9);
                            if (((z35) u64Var2.z0.e).i0) {
                                if (yx4Var == null) {
                                    yx4Var = new yx4();
                                }
                                yx4Var.a(u64Var2);
                            }
                            ((z35) u64Var2.z0.e).i0 = rn4Var.r().i0;
                        }
                        rn4Var.r().M0().d();
                        wx4 wx4Var2 = (wx4) u64Var.n();
                        int i10 = ((ty4) wx4Var2.V).W;
                        for (int i11 = 0; i11 < i10; i11++) {
                            u64 u64Var3 = (u64) wx4Var2.get(i11);
                            if (yx4Var != null) {
                                z = true;
                                if (!yx4Var.e(u64Var3)) {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            ((z35) u64Var3.z0.e).i0 = z;
                        }
                        ty4 ty4VarZ3 = u64Var.z();
                        Object[] objArr3 = ty4VarZ3.U;
                        int i12 = ty4VarZ3.W;
                        for (int i13 = 0; i13 < i12; i13++) {
                            u64 u64Var4 = (u64) objArr3[i13];
                            y64 y64Var3 = u64Var4.A0;
                            if (y64Var3.p.b0 != u64Var4.v()) {
                                u64Var.P();
                                u64Var.C();
                                if (u64Var4.v() == Integer.MAX_VALUE) {
                                    if (y64Var3.c || m8a.b(u64Var4)) {
                                        gh4 gh4Var = y64Var3.q;
                                        gh4Var.getClass();
                                        gh4Var.w0(false);
                                    }
                                    y64Var3.p.y0();
                                }
                            }
                        }
                        ty4 ty4VarZ4 = u64Var.z();
                        Object[] objArr4 = ty4VarZ4.U;
                        int i14 = ty4VarZ4.W;
                        for (int i15 = 0; i15 < i14; i15++) {
                            v64 v64Var = ((u64) objArr4[i15]).A0.p.s0;
                            v64Var.e = v64Var.d;
                        }
                        break;
                    default:
                        y64 y64Var4 = rn4Var.Z;
                        z35 z35Var = y64Var4.a().q0;
                        if (z35Var == null || (placementScope = z35Var.j0) == null) {
                            placementScope = ((uc) x64.a(y64Var4.a)).getPlacementScope();
                        }
                        z83 z83Var = rn4Var.B0;
                        tg3 tg3Var = rn4Var.C0;
                        if (tg3Var != null) {
                            z35 z35VarA = y64Var4.a();
                            long j = rn4Var.D0;
                            float f = rn4Var.E0;
                            placementScope.getClass();
                            sl5.a(placementScope, z35VarA);
                            z35VarA.o0(lx3.d(j, z35VarA.Y), f, tg3Var);
                        } else if (z83Var == null) {
                            z35 z35VarA2 = y64Var4.a();
                            long j2 = rn4Var.D0;
                            float f2 = rn4Var.E0;
                            placementScope.getClass();
                            sl5.a(placementScope, z35VarA2);
                            z35VarA2.n0(lx3.d(j2, z35VarA2.Y), f2, null);
                        } else {
                            z35 z35VarA3 = y64Var4.a();
                            long j3 = rn4Var.D0;
                            float f3 = rn4Var.E0;
                            placementScope.getClass();
                            sl5.a(placementScope, z35VarA3);
                            z35VarA3.n0(lx3.d(j3, z35VarA3.Y), f3, z83Var);
                        }
                        break;
                }
                return mm7Var;
            }
        };
        final int i3 = 2;
        this.F0 = new x83(this) { // from class: qn4
            public final /* synthetic */ rn4 V;

            {
                this.V = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x0124  */
            @Override // defpackage.x83
            public final Object c() {
                boolean z;
                sl5 placementScope;
                int i4 = i3;
                yx4 yx4Var = null;
                mm7 mm7Var = mm7.a;
                rn4 rn4Var = this.V;
                switch (i4) {
                    case 0:
                        rn4Var.Z.a().e(rn4Var.w0);
                        break;
                    case 1:
                        y64 y64Var2 = rn4Var.Z;
                        y64Var2.i = 0;
                        u64 u64Var = y64Var2.a;
                        ty4 ty4VarZ = u64Var.z();
                        Object[] objArr = ty4VarZ.U;
                        int i5 = ty4VarZ.W;
                        for (int i6 = 0; i6 < i5; i6++) {
                            rn4 rn4Var2 = ((u64) objArr[i6]).A0.p;
                            rn4Var2.b0 = rn4Var2.c0;
                            rn4Var2.c0 = Integer.MAX_VALUE;
                            rn4Var2.o0 = false;
                            if (rn4Var2.f0 == s64.V) {
                                rn4Var2.f0 = s64.W;
                            }
                        }
                        ty4 ty4VarZ2 = u64Var.z();
                        Object[] objArr2 = ty4VarZ2.U;
                        int i7 = ty4VarZ2.W;
                        for (int i8 = 0; i8 < i7; i8++) {
                            ((u64) objArr2[i8]).A0.p.s0.d = false;
                        }
                        wx4 wx4Var = (wx4) u64Var.n();
                        int i9 = ((ty4) wx4Var.V).W;
                        for (int i10 = 0; i10 < i9; i10++) {
                            u64 u64Var2 = (u64) wx4Var.get(i10);
                            if (((z35) u64Var2.z0.e).i0) {
                                if (yx4Var == null) {
                                    yx4Var = new yx4();
                                }
                                yx4Var.a(u64Var2);
                            }
                            ((z35) u64Var2.z0.e).i0 = rn4Var.r().i0;
                        }
                        rn4Var.r().M0().d();
                        wx4 wx4Var2 = (wx4) u64Var.n();
                        int i11 = ((ty4) wx4Var2.V).W;
                        for (int i12 = 0; i12 < i11; i12++) {
                            u64 u64Var3 = (u64) wx4Var2.get(i12);
                            if (yx4Var != null) {
                                z = true;
                                if (!yx4Var.e(u64Var3)) {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            ((z35) u64Var3.z0.e).i0 = z;
                        }
                        ty4 ty4VarZ3 = u64Var.z();
                        Object[] objArr3 = ty4VarZ3.U;
                        int i13 = ty4VarZ3.W;
                        for (int i14 = 0; i14 < i13; i14++) {
                            u64 u64Var4 = (u64) objArr3[i14];
                            y64 y64Var3 = u64Var4.A0;
                            if (y64Var3.p.b0 != u64Var4.v()) {
                                u64Var.P();
                                u64Var.C();
                                if (u64Var4.v() == Integer.MAX_VALUE) {
                                    if (y64Var3.c || m8a.b(u64Var4)) {
                                        gh4 gh4Var = y64Var3.q;
                                        gh4Var.getClass();
                                        gh4Var.w0(false);
                                    }
                                    y64Var3.p.y0();
                                }
                            }
                        }
                        ty4 ty4VarZ4 = u64Var.z();
                        Object[] objArr4 = ty4VarZ4.U;
                        int i15 = ty4VarZ4.W;
                        for (int i16 = 0; i16 < i15; i16++) {
                            v64 v64Var = ((u64) objArr4[i16]).A0.p.s0;
                            v64Var.e = v64Var.d;
                        }
                        break;
                    default:
                        y64 y64Var4 = rn4Var.Z;
                        z35 z35Var = y64Var4.a().q0;
                        if (z35Var == null || (placementScope = z35Var.j0) == null) {
                            placementScope = ((uc) x64.a(y64Var4.a)).getPlacementScope();
                        }
                        z83 z83Var = rn4Var.B0;
                        tg3 tg3Var = rn4Var.C0;
                        if (tg3Var != null) {
                            z35 z35VarA = y64Var4.a();
                            long j = rn4Var.D0;
                            float f = rn4Var.E0;
                            placementScope.getClass();
                            sl5.a(placementScope, z35VarA);
                            z35VarA.o0(lx3.d(j, z35VarA.Y), f, tg3Var);
                        } else if (z83Var == null) {
                            z35 z35VarA2 = y64Var4.a();
                            long j2 = rn4Var.D0;
                            float f2 = rn4Var.E0;
                            placementScope.getClass();
                            sl5.a(placementScope, z35VarA2);
                            z35VarA2.n0(lx3.d(j2, z35VarA2.Y), f2, null);
                        } else {
                            z35 z35VarA3 = y64Var4.a();
                            long j3 = rn4Var.D0;
                            float f3 = rn4Var.E0;
                            placementScope.getClass();
                            sl5.a(placementScope, z35VarA3);
                            z35VarA3.n0(lx3.d(j3, z35VarA3.Y), f3, z83Var);
                        }
                        break;
                }
                return mm7Var;
            }
        };
    }

    public final void B0() {
        this.A0 = true;
        y64 y64Var = this.Z;
        u64 u64VarU = y64Var.a.u();
        float f = r().A0;
        u64 u64Var = y64Var.a;
        gb gbVar = u64Var.z0;
        z35 z35Var = (z35) gbVar.e;
        bw3 bw3Var = (bw3) gbVar.d;
        while (z35Var != bw3Var) {
            z35Var.getClass();
            o64 o64Var = (o64) z35Var;
            f += o64Var.A0;
            z35Var = o64Var.p0;
        }
        if (f != this.z0) {
            this.z0 = f;
            if (u64VarU != null) {
                u64VarU.P();
            }
            if (u64VarU != null) {
                u64VarU.C();
            }
        }
        if (!r().i0) {
            boolean z = this.n0;
            if (!z || this.s0.d()) {
                w0();
            }
            if (z) {
                ((bw3) u64Var.z0.d).r1();
            } else {
                if (u64VarU != null) {
                    u64VarU.C();
                }
                if (this.a0 && u64VarU != null) {
                    u64VarU.V(false);
                }
            }
        }
        if (u64VarU != null) {
            y64 y64Var2 = u64VarU.A0;
            if (!this.a0 && y64Var2.d == q64.W) {
                if (this.c0 != Integer.MAX_VALUE) {
                    vv3.b("Place was called on a node which was placed already");
                }
                int i = y64Var2.i;
                this.c0 = i;
                y64Var2.i = i + 1;
            }
        } else {
            this.c0 = 0;
        }
        t();
    }

    public final void C0(long j, float f, z83 z83Var, tg3 tg3Var) {
        y64 y64Var = this.Z;
        u64 u64Var = y64Var.a;
        u64 u64Var2 = y64Var.a;
        if (u64Var.K0) {
            vv3.a("place is called on a deactivated node");
        }
        y64Var.d = q64.W;
        this.h0 = j;
        this.k0 = f;
        this.i0 = z83Var;
        this.j0 = tg3Var;
        this.A0 = false;
        of5 of5VarA = x64.a(u64Var2);
        if (this.q0 || !this.n0) {
            this.s0.g = false;
            y64Var.f(false);
            this.B0 = z83Var;
            this.D0 = j;
            this.E0 = f;
            this.C0 = tg3Var;
            qf5 snapshotObserver = ((uc) of5VarA).getSnapshotObserver();
            snapshotObserver.a.d(u64Var2, snapshotObserver.f, this.F0);
        } else {
            z35 z35VarA = y64Var.a();
            z35VarA.w1(lx3.d(j, z35VarA.Y), f, z83Var, tg3Var);
            B0();
        }
        y64Var.d = q64.Y;
        if (y64Var.a().i0 && (y64Var.k || y64Var.j)) {
            requestLayout();
        }
        this.e0 = true;
    }

    public final void E0(long j, float f, z83 z83Var, tg3 tg3Var) throws Throwable {
        sl5 placementScope;
        y64 y64Var = this.Z;
        u64 u64Var = y64Var.a;
        u64 u64Var2 = y64Var.a;
        try {
            this.o0 = true;
            if (!lx3.b(j, this.h0) || z83Var != this.i0 || this.G0) {
                if (y64Var.k || y64Var.j || this.G0) {
                    this.q0 = true;
                    this.G0 = false;
                }
            }
            gh4 gh4Var = y64Var.q;
            if (gh4Var != null) {
                y64 y64Var2 = gh4Var.Z;
                if (gh4Var.l0 == fh4.W && !m8a.b(y64Var2.a)) {
                    y64Var2.c = true;
                }
            }
            gh4 gh4Var2 = y64Var.q;
            if (gh4Var2 != null && gh4Var2.v0()) {
                z35 z35Var = y64Var.a().q0;
                if (z35Var == null || (placementScope = z35Var.j0) == null) {
                    placementScope = ((uc) x64.a(u64Var2)).getPlacementScope();
                }
                gh4 gh4Var3 = y64Var.q;
                gh4Var3.getClass();
                u64 u64VarU = u64Var2.u();
                if (u64VarU != null) {
                    u64VarU.A0.h = 0;
                }
                gh4Var3.c0 = Integer.MAX_VALUE;
                placementScope.i(gh4Var3, (int) (j >> 32), (int) (4294967295L & j), 0.0f);
            }
            gh4 gh4Var4 = y64Var.q;
            if (gh4Var4 != null && !gh4Var4.f0) {
                vv3.b("Error: Placement happened before lookahead.");
            }
            C0(j, f, z83Var, tg3Var);
        } catch (Throwable th) {
            u64Var.Z(th);
            throw null;
        }
    }

    public final boolean L0(long j) throws Throwable {
        y64 y64Var = this.Z;
        u64 u64Var = y64Var.a;
        u64 u64Var2 = y64Var.a;
        try {
            if (u64Var.K0) {
                vv3.a("measure is called on a deactivated node");
            }
            of5 of5VarA = x64.a(u64Var2);
            u64 u64VarU = u64Var2.u();
            boolean z = true;
            u64Var2.y0 = u64Var2.y0 || (u64VarU != null && u64VarU.y0);
            if (!u64Var2.q() && in1.b(this.X, j)) {
                ((uc) of5VarA).g(u64Var2, false);
                u64Var2.Y();
                return false;
            }
            this.s0.f = false;
            ty4 ty4VarZ = u64Var2.z();
            Object[] objArr = ty4VarZ.U;
            int i = ty4VarZ.W;
            for (int i2 = 0; i2 < i; i2++) {
                ((u64) objArr[i2]).A0.p.s0.c = false;
            }
            this.d0 = true;
            long j2 = y64Var.a().W;
            u0(j);
            q64 q64Var = y64Var.d;
            q64 q64Var2 = q64.Y;
            if (q64Var != q64Var2) {
                vv3.b("layout state is not idle before measure starts");
            }
            this.w0 = j;
            q64 q64Var3 = q64.U;
            y64Var.d = q64Var3;
            this.p0 = false;
            qf5 snapshotObserver = ((uc) x64.a(u64Var2)).getSnapshotObserver();
            snapshotObserver.a.d(u64Var2, snapshotObserver.c, this.x0);
            if (y64Var.d == q64Var3) {
                this.q0 = true;
                this.r0 = true;
                y64Var.d = q64Var2;
            }
            if (tx3.a(y64Var.a().W, j2) && y64Var.a().U == this.U && y64Var.a().V == this.V) {
                z = false;
            }
            q0((((long) y64Var.a().V) & 4294967295L) | (((long) y64Var.a().U) << 32));
            return z;
        } catch (Throwable th) {
            u64Var.Z(th);
            throw null;
        }
    }

    public final void M0() {
        y64 y64Var = this.Z;
        u64 u64Var = y64Var.a;
        u64 u64Var2 = y64Var.a;
        if (!u64Var.J() || y64Var.l <= 0) {
            return;
        }
        y64 y64Var2 = u64Var2.A0;
        if ((y64Var2.j || y64Var2.k) && !y64Var2.p.q0) {
            u64Var2.V(false);
        }
        ty4 ty4VarZ = u64Var2.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            ((u64) objArr[i2]).A0.p.M0();
        }
    }

    @Override // defpackage.nn4
    public final int X(int i) {
        y64 y64Var = this.Z;
        if (!m8a.b(y64Var.a)) {
            z0();
            return y64Var.a().X(i);
        }
        gh4 gh4Var = y64Var.q;
        gh4Var.getClass();
        return gh4Var.X(i);
    }

    @Override // defpackage.t9
    public final int Z() {
        return this.c0;
    }

    @Override // defpackage.t9
    public final v64 a() {
        return this.s0;
    }

    @Override // defpackage.t9
    public final void b0() {
        u64.W(this.Z.a, false, 7);
    }

    @Override // defpackage.nn4
    public final int c0(int i) {
        y64 y64Var = this.Z;
        if (!m8a.b(y64Var.a)) {
            z0();
            return y64Var.a().c0(i);
        }
        gh4 gh4Var = y64Var.q;
        gh4Var.getClass();
        return gh4Var.c0(i);
    }

    @Override // defpackage.nn4
    public final tl5 e(long j) throws Throwable {
        s64 s64Var;
        y64 y64Var = this.Z;
        u64 u64Var = y64Var.a;
        u64 u64Var2 = y64Var.a;
        s64 s64Var2 = u64Var.w0;
        s64 s64Var3 = s64.W;
        if (s64Var2 == s64Var3) {
            u64Var.c();
        }
        if (m8a.b(u64Var2)) {
            gh4 gh4Var = y64Var.q;
            gh4Var.getClass();
            gh4Var.d0 = s64Var3;
            gh4Var.e(j);
        }
        u64 u64VarU = u64Var2.u();
        if (u64VarU != null) {
            y64 y64Var2 = u64VarU.A0;
            if (this.f0 != s64Var3 && !u64Var2.y0) {
                vv3.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = y64Var2.d.ordinal();
            if (iOrdinal == 0) {
                s64Var = s64.U;
            } else {
                if (iOrdinal != 2) {
                    e83.x(y64Var2.d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                s64Var = s64.V;
            }
            this.f0 = s64Var;
        } else {
            this.f0 = s64Var3;
        }
        L0(j);
        return this;
    }

    @Override // defpackage.nn4
    public final int e0(int i) {
        y64 y64Var = this.Z;
        if (!m8a.b(y64Var.a)) {
            z0();
            return y64Var.a().e0(i);
        }
        gh4 gh4Var = y64Var.q;
        gh4Var.getClass();
        return gh4Var.e0(i);
    }

    @Override // defpackage.nn4
    public final int g(int i) {
        y64 y64Var = this.Z;
        if (!m8a.b(y64Var.a)) {
            z0();
            return y64Var.a().g(i);
        }
        gh4 gh4Var = y64Var.q;
        gh4Var.getClass();
        return gh4Var.g(i);
    }

    @Override // defpackage.tl5
    public final int i0(p9 p9Var) {
        y64 y64Var = this.Z;
        u64 u64VarU = y64Var.a.u();
        q64 q64Var = u64VarU != null ? u64VarU.A0.d : null;
        q64 q64Var2 = q64.U;
        v64 v64Var = this.s0;
        if (q64Var == q64Var2) {
            v64Var.c = true;
        } else {
            u64 u64VarU2 = y64Var.a.u();
            if ((u64VarU2 != null ? u64VarU2.A0.d : null) == q64.W) {
                v64Var.d = true;
            }
        }
        this.g0 = true;
        int iI0 = y64Var.a().i0(p9Var);
        this.g0 = false;
        return iI0;
    }

    @Override // defpackage.t9
    public final void j(x xVar) {
        ty4 ty4VarZ = this.Z.a.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            xVar.n(((u64) objArr[i2]).A0.p);
        }
    }

    @Override // defpackage.tl5
    public final int j0() {
        return this.Z.a().j0();
    }

    @Override // defpackage.tl5, defpackage.nn4
    public final Object l() {
        return this.m0;
    }

    @Override // defpackage.tl5
    public final int l0() {
        return this.Z.a().l0();
    }

    @Override // defpackage.tl5
    public final void n0(long j, float f, z83 z83Var) throws Throwable {
        E0(j, f, z83Var, null);
    }

    @Override // defpackage.tl5
    public final void o0(long j, float f, tg3 tg3Var) throws Throwable {
        E0(j, f, null, tg3Var);
    }

    @Override // defpackage.dv4
    public final void p(boolean z) {
        y64 y64Var = this.Z;
        if (z != y64Var.a().f0) {
            y64Var.a().f0 = z;
            this.G0 = true;
        }
    }

    @Override // defpackage.t9
    public final bw3 r() {
        return (bw3) this.Z.a.z0.d;
    }

    @Override // defpackage.t9
    public final void requestLayout() {
        this.Z.a.V(false);
    }

    @Override // defpackage.t9
    public final t9 s() {
        y64 y64Var;
        u64 u64VarU = this.Z.a.u();
        if (u64VarU == null || (y64Var = u64VarU.A0) == null) {
            return null;
        }
        return y64Var.p;
    }

    @Override // defpackage.t9
    public final void t() {
        boolean zL0;
        this.v0 = true;
        v64 v64Var = this.s0;
        v64Var.h();
        boolean z = this.q0;
        y64 y64Var = this.Z;
        if (z) {
            ty4 ty4VarZ = y64Var.a.z();
            Object[] objArr = ty4VarZ.U;
            int i = ty4VarZ.W;
            for (int i2 = 0; i2 < i; i2++) {
                u64 u64Var = (u64) objArr[i2];
                boolean zQ = u64Var.q();
                y64 y64Var2 = u64Var.A0;
                if (zQ && u64Var.r() == s64.U) {
                    rn4 rn4Var = y64Var2.p;
                    in1 in1Var = rn4Var.d0 ? new in1(rn4Var.X) : null;
                    if (in1Var != null) {
                        if (u64Var.w0 == s64.W) {
                            u64Var.c();
                        }
                        zL0 = y64Var2.p.L0(in1Var.a);
                    } else {
                        zL0 = false;
                    }
                    if (zL0) {
                        u64.W(y64Var.a, false, 7);
                    }
                }
            }
        }
        if (this.r0 || (!this.g0 && !r().i0 && this.q0)) {
            this.q0 = false;
            q64 q64Var = y64Var.d;
            y64Var.d = q64.W;
            y64Var.g(false);
            u64 u64Var2 = y64Var.a;
            qf5 snapshotObserver = ((uc) x64.a(u64Var2)).getSnapshotObserver();
            snapshotObserver.a.d(u64Var2, snapshotObserver.e, this.y0);
            y64Var.d = q64Var;
            this.r0 = false;
        }
        if (v64Var.d) {
            v64Var.e = true;
        }
        if (v64Var.b && v64Var.e()) {
            v64Var.g();
        }
        this.v0 = false;
    }

    public final List v0() {
        y64 y64Var = this.Z;
        y64Var.a.g0();
        boolean z = this.u0;
        ty4 ty4Var = this.t0;
        if (!z) {
            return ty4Var.i();
        }
        u64 u64Var = y64Var.a;
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var2 = (u64) objArr[i2];
            if (ty4Var.W <= i2) {
                ty4Var.c(u64Var2.A0.p);
            } else {
                rn4 rn4Var = u64Var2.A0.p;
                Object[] objArr2 = ty4Var.U;
                Object obj = objArr2[i2];
                objArr2[i2] = rn4Var;
            }
        }
        ty4Var.o(((ty4) ((wx4) u64Var.n()).V).W, ty4Var.W);
        this.u0 = false;
        return ty4Var.i();
    }

    public final void w0() {
        boolean z = this.n0;
        this.n0 = true;
        y64 y64Var = this.Z;
        u64 u64Var = y64Var.a;
        gb gbVar = u64Var.z0;
        if (!z) {
            ((bw3) gbVar.d).r1();
            ((uc) x64.a(u64Var)).getRectManager().h(y64Var.a);
            if (u64Var.q()) {
                u64.W(u64Var, true, 6);
            } else if (u64Var.A0.e) {
                u64.U(u64Var, true, 6);
            }
        }
        z35 z35Var = ((bw3) gbVar.d).p0;
        for (z35 z35Var2 = (z35) gbVar.e; !oz3.d(z35Var2, z35Var) && z35Var2 != null; z35Var2 = z35Var2.p0) {
            if (z35Var2.M0) {
                z35Var2.n1();
            }
        }
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var2 = (u64) objArr[i2];
            if (u64Var2.v() != Integer.MAX_VALUE) {
                u64Var2.A0.p.w0();
                u64.X(u64Var2);
            }
        }
    }

    public final void y0() {
        if (this.n0) {
            this.n0 = false;
            y64 y64Var = this.Z;
            u64 u64Var = y64Var.a;
            u64 u64Var2 = y64Var.a;
            ((uc) x64.a(u64Var)).getRectManager().i(u64Var2);
            gb gbVar = u64Var2.z0;
            z35 z35Var = ((bw3) gbVar.d).p0;
            for (z35 z35Var2 = (z35) gbVar.e; !oz3.d(z35Var2, z35Var) && z35Var2 != null; z35Var2 = z35Var2.p0) {
                z35Var2.t1();
                z35Var2.y1();
            }
            ty4 ty4VarZ = u64Var2.z();
            Object[] objArr = ty4VarZ.U;
            int i = ty4VarZ.W;
            for (int i2 = 0; i2 < i; i2++) {
                ((u64) objArr[i2]).A0.p.y0();
            }
        }
    }

    public final void z0() {
        s64 s64Var;
        y64 y64Var = this.Z;
        u64.W(y64Var.a, false, 7);
        u64 u64Var = y64Var.a;
        u64 u64VarU = u64Var.u();
        if (u64VarU == null || u64Var.w0 != s64.W) {
            return;
        }
        int iOrdinal = u64VarU.A0.d.ordinal();
        if (iOrdinal != 0) {
            s64Var = iOrdinal != 2 ? u64VarU.w0 : s64.V;
        } else {
            s64Var = s64.U;
        }
        u64Var.w0 = s64Var;
    }
}
