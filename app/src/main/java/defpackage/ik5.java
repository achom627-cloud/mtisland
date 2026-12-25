package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ik5 implements ix6 {
    public final s90 U;
    public final c90 V;
    public ng6 W;
    public int X;
    public boolean Y;
    public long Z;

    public ik5(s90 s90Var) {
        this.U = s90Var;
        c90 c90VarD = s90Var.d();
        this.V = c90VarD;
        ng6 ng6Var = c90VarD.U;
        this.W = ng6Var;
        this.X = ng6Var != null ? ng6Var.b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // defpackage.ix6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long K(long r9, defpackage.c90 r11) {
        /*
            r8 = this;
            r11.getClass()
            r0 = 0
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 < 0) goto L65
            boolean r3 = r8.Y
            if (r3 != 0) goto L5f
            ng6 r3 = r8.W
            c90 r4 = r8.V
            if (r3 == 0) goto L27
            ng6 r5 = r4.U
            if (r3 != r5) goto L21
            int r3 = r8.X
            r5.getClass()
            int r5 = r5.b
            if (r3 != r5) goto L21
            goto L27
        L21:
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            defpackage.ev2.r(r8)
            return r0
        L27:
            if (r2 != 0) goto L2a
            return r0
        L2a:
            long r0 = r8.Z
            r2 = 1
            long r0 = r0 + r2
            s90 r2 = r8.U
            boolean r0 = r2.e(r0)
            if (r0 != 0) goto L3a
            r8 = -1
            return r8
        L3a:
            ng6 r0 = r8.W
            if (r0 != 0) goto L48
            ng6 r0 = r4.U
            if (r0 == 0) goto L48
            r8.W = r0
            int r0 = r0.b
            r8.X = r0
        L48:
            long r0 = r4.V
            long r2 = r8.Z
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r9, r0)
            c90 r2 = r8.V
            long r4 = r8.Z
            r3 = r11
            r2.m(r3, r4, r6)
            long r9 = r8.Z
            long r9 = r9 + r6
            r8.Z = r9
            return r6
        L5f:
            java.lang.String r8 = "closed"
            defpackage.ev2.r(r8)
            return r0
        L65:
            java.lang.String r8 = "byteCount < 0: "
            java.lang.String r8 = defpackage.j33.n(r9, r8)
            defpackage.ev2.g(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik5.K(long, c90):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.Y = true;
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return this.U.j();
    }
}
