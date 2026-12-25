package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gh4 extends tl5 implements nn4, t9, dv4 {
    public final y64 Z;
    public boolean a0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public in1 h0;
    public z83 j0;
    public tg3 k0;
    public boolean p0;
    public final eh4 q0;
    public Object s0;
    public final eh4 u0;
    public final eh4 v0;
    public boolean w0;
    public int b0 = Integer.MAX_VALUE;
    public int c0 = Integer.MAX_VALUE;
    public s64 d0 = s64.W;
    public long i0 = 0;
    public fh4 l0 = fh4.W;
    public final v64 m0 = new v64(this, 1);
    public final ty4 n0 = new ty4(new gh4[16]);
    public boolean o0 = true;
    public boolean r0 = true;
    public long t0 = jn1.b(0, 0, 0, 0, 15);

    /* JADX WARN: Type inference failed for: r0v6, types: [eh4] */
    /* JADX WARN: Type inference failed for: r5v4, types: [eh4] */
    /* JADX WARN: Type inference failed for: r5v5, types: [eh4] */
    public gh4(y64 y64Var) {
        this.Z = y64Var;
        final int i = 1;
        final int i2 = 0;
        this.q0 = new x83(this) { // from class: eh4
            public final /* synthetic */ gh4 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                ch4 ch4VarD1;
                int i3 = i2;
                mm7 mm7Var = mm7.a;
                yx4 yx4Var = null;
                placementScope = null;
                placementScope = null;
                sl5 placementScope = null;
                gh4 gh4Var = this.V;
                switch (i3) {
                    case 0:
                        y64 y64Var2 = gh4Var.Z;
                        y64Var2.h = 0;
                        u64 u64Var = y64Var2.a;
                        ty4 ty4VarZ = u64Var.z();
                        Object[] objArr = ty4VarZ.U;
                        int i4 = ty4VarZ.W;
                        for (int i5 = 0; i5 < i4; i5++) {
                            gh4 gh4Var2 = ((u64) objArr[i5]).A0.q;
                            gh4Var2.getClass();
                            gh4Var2.b0 = gh4Var2.c0;
                            gh4Var2.c0 = Integer.MAX_VALUE;
                            if (gh4Var2.d0 == s64.V) {
                                gh4Var2.d0 = s64.W;
                            }
                        }
                        ty4 ty4VarZ2 = u64Var.z();
                        Object[] objArr2 = ty4VarZ2.U;
                        int i6 = ty4VarZ2.W;
                        for (int i7 = 0; i7 < i6; i7++) {
                            gh4 gh4Var3 = ((u64) objArr2[i7]).A0.q;
                            gh4Var3.getClass();
                            gh4Var3.m0.d = false;
                        }
                        aw3 aw3Var = gh4Var.r().X0;
                        if (aw3Var == null) {
                            ev2.r("Expected lookahead delegate");
                            return null;
                        }
                        wx4 wx4Var = (wx4) u64Var.n();
                        int i8 = ((ty4) wx4Var.V).W;
                        for (int i9 = 0; i9 < i8; i9++) {
                            u64 u64Var2 = (u64) wx4Var.get(i9);
                            ch4 ch4VarD2 = ((z35) u64Var2.z0.e).d1();
                            if (ch4VarD2 != null) {
                                if (ch4VarD2.i0) {
                                    if (yx4Var == null) {
                                        yx4Var = new yx4();
                                    }
                                    yx4Var.a(u64Var2);
                                }
                                ch4VarD2.i0 = aw3Var.i0;
                            }
                        }
                        aw3Var.M0().d();
                        wx4 wx4Var2 = (wx4) u64Var.n();
                        int i10 = ((ty4) wx4Var2.V).W;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= i10) {
                                ty4 ty4VarZ3 = u64Var.z();
                                Object[] objArr3 = ty4VarZ3.U;
                                int i12 = ty4VarZ3.W;
                                for (int i13 = 0; i13 < i12; i13++) {
                                    gh4 gh4Var4 = ((u64) objArr3[i13]).A0.q;
                                    gh4Var4.getClass();
                                    int i14 = gh4Var4.b0;
                                    int i15 = gh4Var4.c0;
                                    if (i14 != i15 && i15 == Integer.MAX_VALUE) {
                                        gh4Var4.w0(true);
                                    }
                                }
                                ty4 ty4VarZ4 = u64Var.z();
                                Object[] objArr4 = ty4VarZ4.U;
                                int i16 = ty4VarZ4.W;
                                for (int i17 = 0; i17 < i16; i17++) {
                                    gh4 gh4Var5 = ((u64) objArr4[i17]).A0.q;
                                    gh4Var5.getClass();
                                    v64 v64Var = gh4Var5.m0;
                                    v64Var.e = v64Var.d;
                                }
                                return mm7Var;
                            }
                            u64 u64Var3 = (u64) wx4Var2.get(i11);
                            boolean z = yx4Var != null && yx4Var.e(u64Var3);
                            ch4 ch4VarD3 = ((z35) u64Var3.z0.e).d1();
                            if (ch4VarD3 != null) {
                                ch4VarD3.i0 = z;
                            }
                            i11++;
                        }
                        break;
                    case 1:
                        ch4 ch4VarD4 = gh4Var.Z.a().d1();
                        ch4VarD4.getClass();
                        ch4VarD4.e(gh4Var.t0);
                        return mm7Var;
                    default:
                        y64 y64Var3 = gh4Var.Z;
                        if (m8a.b(y64Var3.a) || y64Var3.c) {
                            z35 z35Var = y64Var3.a().q0;
                            if (z35Var != null) {
                                placementScope = z35Var.j0;
                            }
                        } else {
                            z35 z35Var2 = y64Var3.a().q0;
                            if (z35Var2 != null && (ch4VarD1 = z35Var2.d1()) != null) {
                                placementScope = ch4VarD1.j0;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((uc) x64.a(y64Var3.a)).getPlacementScope();
                        }
                        ch4 ch4VarD5 = y64Var3.a().d1();
                        ch4VarD5.getClass();
                        sl5.k(placementScope, ch4VarD5, gh4Var.i0);
                        return mm7Var;
                }
            }
        };
        this.s0 = y64Var.p.m0;
        this.u0 = new x83(this) { // from class: eh4
            public final /* synthetic */ gh4 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                ch4 ch4VarD1;
                int i3 = i;
                mm7 mm7Var = mm7.a;
                yx4 yx4Var = null;
                placementScope = null;
                placementScope = null;
                sl5 placementScope = null;
                gh4 gh4Var = this.V;
                switch (i3) {
                    case 0:
                        y64 y64Var2 = gh4Var.Z;
                        y64Var2.h = 0;
                        u64 u64Var = y64Var2.a;
                        ty4 ty4VarZ = u64Var.z();
                        Object[] objArr = ty4VarZ.U;
                        int i4 = ty4VarZ.W;
                        for (int i5 = 0; i5 < i4; i5++) {
                            gh4 gh4Var2 = ((u64) objArr[i5]).A0.q;
                            gh4Var2.getClass();
                            gh4Var2.b0 = gh4Var2.c0;
                            gh4Var2.c0 = Integer.MAX_VALUE;
                            if (gh4Var2.d0 == s64.V) {
                                gh4Var2.d0 = s64.W;
                            }
                        }
                        ty4 ty4VarZ2 = u64Var.z();
                        Object[] objArr2 = ty4VarZ2.U;
                        int i6 = ty4VarZ2.W;
                        for (int i7 = 0; i7 < i6; i7++) {
                            gh4 gh4Var3 = ((u64) objArr2[i7]).A0.q;
                            gh4Var3.getClass();
                            gh4Var3.m0.d = false;
                        }
                        aw3 aw3Var = gh4Var.r().X0;
                        if (aw3Var == null) {
                            ev2.r("Expected lookahead delegate");
                            return null;
                        }
                        wx4 wx4Var = (wx4) u64Var.n();
                        int i8 = ((ty4) wx4Var.V).W;
                        for (int i9 = 0; i9 < i8; i9++) {
                            u64 u64Var2 = (u64) wx4Var.get(i9);
                            ch4 ch4VarD2 = ((z35) u64Var2.z0.e).d1();
                            if (ch4VarD2 != null) {
                                if (ch4VarD2.i0) {
                                    if (yx4Var == null) {
                                        yx4Var = new yx4();
                                    }
                                    yx4Var.a(u64Var2);
                                }
                                ch4VarD2.i0 = aw3Var.i0;
                            }
                        }
                        aw3Var.M0().d();
                        wx4 wx4Var2 = (wx4) u64Var.n();
                        int i10 = ((ty4) wx4Var2.V).W;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= i10) {
                                ty4 ty4VarZ3 = u64Var.z();
                                Object[] objArr3 = ty4VarZ3.U;
                                int i12 = ty4VarZ3.W;
                                for (int i13 = 0; i13 < i12; i13++) {
                                    gh4 gh4Var4 = ((u64) objArr3[i13]).A0.q;
                                    gh4Var4.getClass();
                                    int i14 = gh4Var4.b0;
                                    int i15 = gh4Var4.c0;
                                    if (i14 != i15 && i15 == Integer.MAX_VALUE) {
                                        gh4Var4.w0(true);
                                    }
                                }
                                ty4 ty4VarZ4 = u64Var.z();
                                Object[] objArr4 = ty4VarZ4.U;
                                int i16 = ty4VarZ4.W;
                                for (int i17 = 0; i17 < i16; i17++) {
                                    gh4 gh4Var5 = ((u64) objArr4[i17]).A0.q;
                                    gh4Var5.getClass();
                                    v64 v64Var = gh4Var5.m0;
                                    v64Var.e = v64Var.d;
                                }
                                return mm7Var;
                            }
                            u64 u64Var3 = (u64) wx4Var2.get(i11);
                            boolean z = yx4Var != null && yx4Var.e(u64Var3);
                            ch4 ch4VarD3 = ((z35) u64Var3.z0.e).d1();
                            if (ch4VarD3 != null) {
                                ch4VarD3.i0 = z;
                            }
                            i11++;
                        }
                        break;
                    case 1:
                        ch4 ch4VarD4 = gh4Var.Z.a().d1();
                        ch4VarD4.getClass();
                        ch4VarD4.e(gh4Var.t0);
                        return mm7Var;
                    default:
                        y64 y64Var3 = gh4Var.Z;
                        if (m8a.b(y64Var3.a) || y64Var3.c) {
                            z35 z35Var = y64Var3.a().q0;
                            if (z35Var != null) {
                                placementScope = z35Var.j0;
                            }
                        } else {
                            z35 z35Var2 = y64Var3.a().q0;
                            if (z35Var2 != null && (ch4VarD1 = z35Var2.d1()) != null) {
                                placementScope = ch4VarD1.j0;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((uc) x64.a(y64Var3.a)).getPlacementScope();
                        }
                        ch4 ch4VarD5 = y64Var3.a().d1();
                        ch4VarD5.getClass();
                        sl5.k(placementScope, ch4VarD5, gh4Var.i0);
                        return mm7Var;
                }
            }
        };
        final int i3 = 2;
        this.v0 = new x83(this) { // from class: eh4
            public final /* synthetic */ gh4 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                ch4 ch4VarD1;
                int i4 = i3;
                mm7 mm7Var = mm7.a;
                yx4 yx4Var = null;
                placementScope = null;
                placementScope = null;
                sl5 placementScope = null;
                gh4 gh4Var = this.V;
                switch (i4) {
                    case 0:
                        y64 y64Var2 = gh4Var.Z;
                        y64Var2.h = 0;
                        u64 u64Var = y64Var2.a;
                        ty4 ty4VarZ = u64Var.z();
                        Object[] objArr = ty4VarZ.U;
                        int i5 = ty4VarZ.W;
                        for (int i6 = 0; i6 < i5; i6++) {
                            gh4 gh4Var2 = ((u64) objArr[i6]).A0.q;
                            gh4Var2.getClass();
                            gh4Var2.b0 = gh4Var2.c0;
                            gh4Var2.c0 = Integer.MAX_VALUE;
                            if (gh4Var2.d0 == s64.V) {
                                gh4Var2.d0 = s64.W;
                            }
                        }
                        ty4 ty4VarZ2 = u64Var.z();
                        Object[] objArr2 = ty4VarZ2.U;
                        int i7 = ty4VarZ2.W;
                        for (int i8 = 0; i8 < i7; i8++) {
                            gh4 gh4Var3 = ((u64) objArr2[i8]).A0.q;
                            gh4Var3.getClass();
                            gh4Var3.m0.d = false;
                        }
                        aw3 aw3Var = gh4Var.r().X0;
                        if (aw3Var == null) {
                            ev2.r("Expected lookahead delegate");
                            return null;
                        }
                        wx4 wx4Var = (wx4) u64Var.n();
                        int i9 = ((ty4) wx4Var.V).W;
                        for (int i10 = 0; i10 < i9; i10++) {
                            u64 u64Var2 = (u64) wx4Var.get(i10);
                            ch4 ch4VarD2 = ((z35) u64Var2.z0.e).d1();
                            if (ch4VarD2 != null) {
                                if (ch4VarD2.i0) {
                                    if (yx4Var == null) {
                                        yx4Var = new yx4();
                                    }
                                    yx4Var.a(u64Var2);
                                }
                                ch4VarD2.i0 = aw3Var.i0;
                            }
                        }
                        aw3Var.M0().d();
                        wx4 wx4Var2 = (wx4) u64Var.n();
                        int i11 = ((ty4) wx4Var2.V).W;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= i11) {
                                ty4 ty4VarZ3 = u64Var.z();
                                Object[] objArr3 = ty4VarZ3.U;
                                int i13 = ty4VarZ3.W;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    gh4 gh4Var4 = ((u64) objArr3[i14]).A0.q;
                                    gh4Var4.getClass();
                                    int i15 = gh4Var4.b0;
                                    int i16 = gh4Var4.c0;
                                    if (i15 != i16 && i16 == Integer.MAX_VALUE) {
                                        gh4Var4.w0(true);
                                    }
                                }
                                ty4 ty4VarZ4 = u64Var.z();
                                Object[] objArr4 = ty4VarZ4.U;
                                int i17 = ty4VarZ4.W;
                                for (int i18 = 0; i18 < i17; i18++) {
                                    gh4 gh4Var5 = ((u64) objArr4[i18]).A0.q;
                                    gh4Var5.getClass();
                                    v64 v64Var = gh4Var5.m0;
                                    v64Var.e = v64Var.d;
                                }
                                return mm7Var;
                            }
                            u64 u64Var3 = (u64) wx4Var2.get(i12);
                            boolean z = yx4Var != null && yx4Var.e(u64Var3);
                            ch4 ch4VarD3 = ((z35) u64Var3.z0.e).d1();
                            if (ch4VarD3 != null) {
                                ch4VarD3.i0 = z;
                            }
                            i12++;
                        }
                        break;
                    case 1:
                        ch4 ch4VarD4 = gh4Var.Z.a().d1();
                        ch4VarD4.getClass();
                        ch4VarD4.e(gh4Var.t0);
                        return mm7Var;
                    default:
                        y64 y64Var3 = gh4Var.Z;
                        if (m8a.b(y64Var3.a) || y64Var3.c) {
                            z35 z35Var = y64Var3.a().q0;
                            if (z35Var != null) {
                                placementScope = z35Var.j0;
                            }
                        } else {
                            z35 z35Var2 = y64Var3.a().q0;
                            if (z35Var2 != null && (ch4VarD1 = z35Var2.d1()) != null) {
                                placementScope = ch4VarD1.j0;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((uc) x64.a(y64Var3.a)).getPlacementScope();
                        }
                        ch4 ch4VarD5 = y64Var3.a().d1();
                        ch4VarD5.getClass();
                        sl5.k(placementScope, ch4VarD5, gh4Var.i0);
                        return mm7Var;
                }
            }
        };
    }

    public final void B0() {
        s64 s64Var;
        y64 y64Var = this.Z;
        u64.U(y64Var.a, false, 7);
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

    public final void C0() {
        q64 q64Var;
        this.w0 = true;
        y64 y64Var = this.Z;
        u64 u64VarU = y64Var.a.u();
        fh4 fh4Var = this.l0;
        if ((fh4Var != fh4.U && !y64Var.c) || (fh4Var != fh4.V && y64Var.c)) {
            y0();
            if (this.a0 && u64VarU != null) {
                u64VarU.T(false);
            }
        }
        if (u64VarU != null) {
            y64 y64Var2 = u64VarU.A0;
            if (!this.a0 && ((q64Var = y64Var2.d) == q64.W || q64Var == q64.X)) {
                if (this.c0 != Integer.MAX_VALUE) {
                    vv3.b("Place was called on a node which was placed already");
                }
                int i = y64Var2.h;
                this.c0 = i;
                y64Var2.h = i + 1;
            }
        } else {
            this.c0 = 0;
        }
        t();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0007, B:5:0x000d, B:7:0x0013, B:9:0x0018, B:12:0x001e, B:14:0x0022, B:15:0x0027, B:17:0x0036, B:19:0x003a, B:22:0x0040, B:21:0x003e, B:23:0x0043, B:25:0x004d, B:30:0x0057, B:32:0x0085, B:31:0x006f), top: B:36:0x0007 }] */
    public final void E0(long j, z83 z83Var, tg3 tg3Var) throws Throwable {
        y64 y64Var = this.Z;
        u64 u64Var = y64Var.a;
        u64 u64Var2 = y64Var.a;
        try {
            u64 u64VarU = u64Var.u();
            q64 q64Var = u64VarU != null ? u64VarU.A0.d : null;
            q64 q64Var2 = q64.X;
            if (q64Var == q64Var2) {
                y64Var.c = false;
            }
            if (u64Var2.K0) {
                vv3.a("place is called on a deactivated node");
            }
            y64Var.d = q64Var2;
            boolean z = true;
            this.f0 = true;
            this.w0 = false;
            if (!lx3.b(j, this.i0)) {
                if (y64Var.n || y64Var.m) {
                    y64Var.f = true;
                }
                z0();
            }
            of5 of5VarA = x64.a(u64Var2);
            this.i0 = j;
            if (y64Var.f) {
                y64Var.h(false);
                this.m0.g = false;
                qf5 snapshotObserver = ((uc) of5VarA).getSnapshotObserver();
                snapshotObserver.a.d(u64Var2, snapshotObserver.g, this.v0);
            } else {
                if (this.l0 == fh4.W) {
                    z = false;
                }
                if (z) {
                    ch4 ch4VarD1 = y64Var.a().d1();
                    ch4VarD1.getClass();
                    ch4VarD1.W0(lx3.d(j, ch4VarD1.Y));
                    C0();
                } else {
                    y64Var.h(false);
                    this.m0.g = false;
                    qf5 snapshotObserver2 = ((uc) of5VarA).getSnapshotObserver();
                    snapshotObserver2.a.d(u64Var2, snapshotObserver2.g, this.v0);
                }
            }
            this.j0 = z83Var;
            this.k0 = tg3Var;
            y64Var.d = q64.Y;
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
            u64 u64VarU = u64Var2.u();
            u64Var2.y0 = u64Var2.y0 || (u64VarU != null && u64VarU.y0);
            if (!u64Var2.A0.e) {
                in1 in1Var = this.h0;
                if (in1Var == null ? false : in1.b(in1Var.a, j)) {
                    of5 of5Var = u64Var2.h0;
                    if (of5Var != null) {
                        ((uc) of5Var).g(u64Var2, true);
                    }
                    u64Var2.Y();
                    return false;
                }
            }
            this.h0 = new in1(j);
            u0(j);
            this.m0.f = false;
            ty4 ty4VarZ = u64Var2.z();
            Object[] objArr = ty4VarZ.U;
            int i = ty4VarZ.W;
            for (int i2 = 0; i2 < i; i2++) {
                gh4 gh4Var = ((u64) objArr[i2]).A0.q;
                gh4Var.getClass();
                gh4Var.m0.c = false;
            }
            long j2 = this.g0 ? this.W : -9223372034707292160L;
            this.g0 = true;
            ch4 ch4VarD1 = y64Var.a().d1();
            if (ch4VarD1 == null) {
                vv3.b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            y64Var.c(j);
            q0((((long) ch4VarD1.U) << 32) | (((long) ch4VarD1.V) & 4294967295L));
            return (((int) (j2 >> 32)) == ch4VarD1.U && ((int) (j2 & 4294967295L)) == ch4VarD1.V) ? false : true;
        } catch (Throwable th) {
            u64Var.Z(th);
            throw null;
        }
    }

    @Override // defpackage.nn4
    public final int X(int i) {
        B0();
        ch4 ch4VarD1 = this.Z.a().d1();
        ch4VarD1.getClass();
        return ch4VarD1.X(i);
    }

    @Override // defpackage.t9
    public final int Z() {
        return this.c0;
    }

    @Override // defpackage.t9
    public final v64 a() {
        return this.m0;
    }

    @Override // defpackage.t9
    public final void b0() {
        u64.U(this.Z.a, false, 7);
    }

    @Override // defpackage.nn4
    public final int c0(int i) {
        B0();
        ch4 ch4VarD1 = this.Z.a().d1();
        ch4VarD1.getClass();
        return ch4VarD1.c0(i);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // defpackage.nn4
    public final tl5 e(long j) {
        s64 s64Var;
        y64 y64Var = this.Z;
        u64 u64Var = y64Var.a;
        u64 u64Var2 = y64Var.a;
        u64 u64VarU = u64Var.u();
        if ((u64VarU != null ? u64VarU.A0.d : null) == q64.V) {
            y64Var.b = false;
        } else {
            u64 u64VarU2 = u64Var2.u();
            if ((u64VarU2 != null ? u64VarU2.A0.d : null) == q64.X) {
                y64Var.b = false;
            }
        }
        u64 u64VarU3 = u64Var2.u();
        s64 s64Var2 = s64.W;
        if (u64VarU3 != null) {
            y64 y64Var2 = u64VarU3.A0;
            if (this.d0 != s64Var2 && !u64Var2.y0) {
                vv3.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = y64Var2.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                s64Var = s64.U;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    e83.x(y64Var2.d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                s64Var = s64.V;
            }
            this.d0 = s64Var;
        } else {
            this.d0 = s64Var2;
        }
        if (u64Var2.w0 == s64Var2) {
            u64Var2.c();
        }
        L0(j);
        return this;
    }

    @Override // defpackage.nn4
    public final int e0(int i) {
        B0();
        ch4 ch4VarD1 = this.Z.a().d1();
        ch4VarD1.getClass();
        return ch4VarD1.e0(i);
    }

    @Override // defpackage.nn4
    public final int g(int i) {
        B0();
        ch4 ch4VarD1 = this.Z.a().d1();
        ch4VarD1.getClass();
        return ch4VarD1.g(i);
    }

    @Override // defpackage.tl5
    public final int i0(p9 p9Var) {
        y64 y64Var = this.Z;
        u64 u64VarU = y64Var.a.u();
        q64 q64Var = u64VarU != null ? u64VarU.A0.d : null;
        q64 q64Var2 = q64.V;
        v64 v64Var = this.m0;
        if (q64Var == q64Var2) {
            v64Var.c = true;
        } else {
            u64 u64VarU2 = y64Var.a.u();
            if ((u64VarU2 != null ? u64VarU2.A0.d : null) == q64.X) {
                v64Var.d = true;
            }
        }
        this.e0 = true;
        ch4 ch4VarD1 = y64Var.a().d1();
        ch4VarD1.getClass();
        int iI0 = ch4VarD1.i0(p9Var);
        this.e0 = false;
        return iI0;
    }

    @Override // defpackage.t9
    public final void j(x xVar) {
        ty4 ty4VarZ = this.Z.a.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            gh4 gh4Var = ((u64) objArr[i2]).A0.q;
            gh4Var.getClass();
            xVar.n(gh4Var);
        }
    }

    @Override // defpackage.tl5
    public final int j0() {
        ch4 ch4VarD1 = this.Z.a().d1();
        ch4VarD1.getClass();
        return ch4VarD1.j0();
    }

    @Override // defpackage.tl5, defpackage.nn4
    public final Object l() {
        return this.s0;
    }

    @Override // defpackage.tl5
    public final int l0() {
        ch4 ch4VarD1 = this.Z.a().d1();
        ch4VarD1.getClass();
        return ch4VarD1.l0();
    }

    @Override // defpackage.tl5
    public final void n0(long j, float f, z83 z83Var) throws Throwable {
        E0(j, z83Var, null);
    }

    @Override // defpackage.tl5
    public final void o0(long j, float f, tg3 tg3Var) throws Throwable {
        E0(j, null, tg3Var);
    }

    @Override // defpackage.dv4
    public final void p(boolean z) {
        ch4 ch4VarD1;
        y64 y64Var = this.Z;
        ch4 ch4VarD2 = y64Var.a().d1();
        if (Boolean.valueOf(z).equals(ch4VarD2 != null ? Boolean.valueOf(ch4VarD2.f0) : null) || (ch4VarD1 = y64Var.a().d1()) == null) {
            return;
        }
        ch4VarD1.f0 = z;
    }

    @Override // defpackage.t9
    public final bw3 r() {
        return (bw3) this.Z.a.z0.d;
    }

    @Override // defpackage.t9
    public final void requestLayout() {
        this.Z.a.T(false);
    }

    @Override // defpackage.t9
    public final t9 s() {
        y64 y64Var;
        u64 u64VarU = this.Z.a.u();
        if (u64VarU == null || (y64Var = u64VarU.A0) == null) {
            return null;
        }
        return y64Var.q;
    }

    @Override // defpackage.t9
    public final void t() {
        this.p0 = true;
        v64 v64Var = this.m0;
        v64Var.h();
        y64 y64Var = this.Z;
        boolean z = y64Var.f;
        u64 u64Var = y64Var.a;
        if (z) {
            ty4 ty4VarZ = u64Var.z();
            Object[] objArr = ty4VarZ.U;
            int i = ty4VarZ.W;
            for (int i2 = 0; i2 < i; i2++) {
                u64 u64Var2 = (u64) objArr[i2];
                y64 y64Var2 = u64Var2.A0;
                if (y64Var2.e && u64Var2.s() == s64.U) {
                    gh4 gh4Var = y64Var2.q;
                    gh4Var.getClass();
                    gh4 gh4Var2 = y64Var2.q;
                    in1 in1Var = gh4Var2 != null ? gh4Var2.h0 : null;
                    in1Var.getClass();
                    if (gh4Var.L0(in1Var.a)) {
                        u64.U(u64Var, false, 7);
                    }
                }
            }
        }
        aw3 aw3Var = r().X0;
        aw3Var.getClass();
        if (y64Var.g || (!this.e0 && !aw3Var.i0 && y64Var.f)) {
            y64Var.f = false;
            q64 q64Var = y64Var.d;
            y64Var.d = q64.X;
            y64Var.i(false);
            qf5 snapshotObserver = ((uc) x64.a(u64Var)).getSnapshotObserver();
            snapshotObserver.a.d(u64Var, snapshotObserver.h, this.q0);
            y64Var.d = q64Var;
            if (y64Var.m && aw3Var.i0) {
                requestLayout();
            }
            y64Var.g = false;
        }
        if (v64Var.d) {
            v64Var.e = true;
        }
        if (v64Var.b && v64Var.e()) {
            v64Var.g();
        }
        this.p0 = false;
    }

    public final boolean v0() {
        y64 y64Var = this.Z;
        return m8a.b(y64Var.a) || y64Var.c;
    }

    public final void w0(boolean z) {
        if (z && v0()) {
            return;
        }
        if (z || v0()) {
            this.l0 = fh4.W;
            ty4 ty4VarZ = this.Z.a.z();
            Object[] objArr = ty4VarZ.U;
            int i = ty4VarZ.W;
            for (int i2 = 0; i2 < i; i2++) {
                gh4 gh4Var = ((u64) objArr[i2]).A0.q;
                gh4Var.getClass();
                gh4Var.w0(true);
            }
        }
    }

    public final void y0() {
        fh4 fh4Var = this.l0;
        y64 y64Var = this.Z;
        boolean z = y64Var.c;
        u64 u64Var = y64Var.a;
        fh4 fh4Var2 = fh4.U;
        if (z) {
            this.l0 = fh4.V;
        } else {
            this.l0 = fh4Var2;
        }
        if (fh4Var != fh4Var2 && y64Var.e) {
            u64.U(u64Var, true, 6);
        }
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var2 = (u64) objArr[i2];
            gh4 gh4Var = u64Var2.A0.q;
            if (gh4Var == null) {
                ev2.o("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                return;
            }
            if (gh4Var.c0 != Integer.MAX_VALUE) {
                gh4Var.y0();
                u64.X(u64Var2);
            }
        }
    }

    public final void z0() {
        y64 y64Var = this.Z;
        if (y64Var.o > 0) {
            ty4 ty4VarZ = y64Var.a.z();
            Object[] objArr = ty4VarZ.U;
            int i = ty4VarZ.W;
            for (int i2 = 0; i2 < i; i2++) {
                u64 u64Var = (u64) objArr[i2];
                y64 y64Var2 = u64Var.A0;
                if ((y64Var2.m || y64Var2.n) && !y64Var2.f) {
                    u64Var.T(false);
                }
                gh4 gh4Var = y64Var2.q;
                if (gh4Var != null) {
                    gh4Var.z0();
                }
            }
        }
    }
}
