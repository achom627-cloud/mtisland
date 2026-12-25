package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ms0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ oy4 c0;
    public /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;
    public final /* synthetic */ Object f0;
    public final /* synthetic */ Object g0;
    public final /* synthetic */ Object h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms0(t13 t13Var, lj ljVar, lj ljVar2, lj ljVar3, boolean z, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = t13Var;
        this.e0 = ljVar;
        this.f0 = ljVar2;
        this.g0 = ljVar3;
        this.a0 = z;
        this.b0 = oy4Var;
        this.c0 = oy4Var2;
        this.h0 = oy4Var3;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r9.h(r6, r8) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (defpackage.lj.c(r9, r2, r3, null, null, r6, 12) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object z(boolean r8, defpackage.lj r9, defpackage.oy4 r10, float r11, defpackage.sp1 r12) {
        /*
            boolean r0 = r12 instanceof defpackage.ls0
            if (r0 == 0) goto L14
            r0 = r12
            ls0 r0 = (defpackage.ls0) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.Z = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            ls0 r0 = new ls0
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.Y
            int r0 = r6.Z
            r1 = 1
            r2 = 2
            if (r0 == 0) goto L33
            if (r0 == r1) goto L26
            if (r0 != r2) goto L2c
        L26:
            oy4 r10 = r6.X
            defpackage.fy9.e(r12)
            goto L6d
        L2c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r8)
            r8 = 0
            return r8
        L33:
            defpackage.fy9.e(r12)
            r12 = 1065353216(0x3f800000, float:1.0)
            hr1 r0 = defpackage.hr1.U
            if (r8 == 0) goto L4c
            java.lang.Float r8 = new java.lang.Float
            r8.<init>(r12)
            r6.X = r10
            r6.Z = r1
            java.lang.Object r8 = r9.h(r6, r8)
            if (r8 != r0) goto L6d
            goto L6c
        L4c:
            r8 = r2
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r12)
            r12 = 1138819072(0x43e10000, float:450.0)
            float r12 = r12 / r11
            int r11 = (int) r12
            lm2 r12 = defpackage.nm2.d
            r1 = 0
            lj7 r3 = defpackage.u2a.f(r11, r1, r12, r8)
            r6.X = r10
            r6.Z = r8
            r4 = 0
            r5 = 0
            r7 = 12
            r1 = r9
            java.lang.Object r8 = defpackage.lj.c(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r0) goto L6d
        L6c:
            return r0
        L6d:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r10.setValue(r8)
            mm7 r8 = defpackage.mm7.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms0.z(boolean, lj, oy4, float, sp1):java.lang.Object");
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((ms0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((ms0) v((rp1) obj2, (pq5) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.h0;
        Object obj3 = this.g0;
        Object obj4 = this.f0;
        Object obj5 = this.e0;
        switch (i) {
            case 0:
                return new ms0((t13) this.d0, (lj) obj5, (lj) obj4, (lj) obj3, this.a0, this.b0, this.c0, (oy4) obj2, rp1Var);
            default:
                ms0 ms0Var = new ms0(this.a0, (n93) obj5, (z83) obj4, this.b0, (gr1) obj3, this.c0, (x83) obj2, rp1Var);
                ms0Var.d0 = obj;
                return ms0Var;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        Object obj2 = this.h0;
        Object obj3 = this.g0;
        Object obj4 = this.f0;
        Object obj5 = this.e0;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    t13 t13Var = (t13) this.d0;
                    ks0 ks0Var = new ks0((lj) obj5, (lj) obj4, (lj) obj3, this.a0, this.b0, this.c0, (oy4) obj2, null);
                    this.Z = 1;
                    if (pz9.f(t13Var, ks0Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            default:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    pq5 pq5Var = (pq5) this.d0;
                    if (this.a0) {
                        n93 n93Var = (n93) obj5;
                        gr1 gr1Var = (gr1) obj3;
                        x83 x83Var = (x83) obj2;
                        oy4 oy4Var = this.b0;
                        oy4 oy4Var2 = this.c0;
                        aj2 aj2Var = new aj2((z83) obj4, oy4Var, gr1Var, oy4Var2);
                        bj2 bj2Var = new bj2(x83Var, oy4Var2, gr1Var, oy4Var, 0);
                        bj2 bj2Var2 = new bj2(x83Var, oy4Var2, gr1Var, oy4Var, 1);
                        this.Z = 1;
                        float f = hi2.a;
                        Object objB = w0a.b(pq5Var, new uf1(aj2Var, bj2Var, bj2Var2, n93Var, (rp1) null), this);
                        if (objB != hr1Var) {
                            objB = mm7Var;
                        }
                        if (objB != hr1Var) {
                            objB = mm7Var;
                        }
                        if (objB == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms0(boolean z, n93 n93Var, z83 z83Var, oy4 oy4Var, gr1 gr1Var, oy4 oy4Var2, x83 x83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = z;
        this.e0 = n93Var;
        this.f0 = z83Var;
        this.b0 = oy4Var;
        this.g0 = gr1Var;
        this.c0 = oy4Var2;
        this.h0 = x83Var;
    }
}
