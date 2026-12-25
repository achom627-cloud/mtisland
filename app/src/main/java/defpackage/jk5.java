package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jk5 implements vz5 {
    public final jx6 U;
    public final d90 V;
    public mg6 W;
    public int X;
    public boolean Y;
    public long Z;

    public jk5(jx6 jx6Var) {
        this.U = jx6Var;
        d90 d90VarD = jx6Var.d();
        this.V = d90VarD;
        mg6 mg6Var = d90VarD.U;
        this.W = mg6Var;
        this.X = mg6Var != null ? mg6Var.b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // defpackage.vz5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long L(defpackage.d90 r12, long r13) {
        /*
            r11 = this;
            boolean r0 = r11.Y
            r1 = 0
            if (r0 != 0) goto Lc0
            int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb4
            mg6 r3 = r11.W
            d90 r4 = r11.V
            if (r3 == 0) goto L24
            mg6 r5 = r4.U
            if (r3 != r5) goto L1e
            int r3 = r11.X
            r5.getClass()
            int r5 = r5.b
            if (r3 != r5) goto L1e
            goto L24
        L1e:
            java.lang.String r11 = "Peek source is invalid because upstream source was used"
            defpackage.ev2.r(r11)
            return r1
        L24:
            if (r0 != 0) goto L27
            return r1
        L27:
            long r5 = r11.Z
            r7 = 1
            long r5 = r5 + r7
            jx6 r0 = r11.U
            boolean r0 = r0.e(r5)
            if (r0 != 0) goto L37
            r11 = -1
            return r11
        L37:
            mg6 r0 = r11.W
            if (r0 != 0) goto L45
            mg6 r0 = r4.U
            if (r0 == 0) goto L45
            r11.W = r0
            int r0 = r0.b
            r11.X = r0
        L45:
            long r5 = r4.W
            long r7 = r11.Z
            long r5 = r5 - r7
            long r13 = java.lang.Math.min(r13, r5)
            long r7 = r11.Z
            long r9 = r7 + r13
            long r5 = r4.W
            defpackage.mw9.a(r5, r7, r9)
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 != 0) goto L5c
            goto Lae
        L5c:
            long r9 = r9 - r7
            long r5 = r12.W
            long r5 = r5 + r9
            r12.W = r5
            mg6 r0 = r4.U
        L64:
            r0.getClass()
            int r3 = r0.c
            int r4 = r0.b
            int r3 = r3 - r4
            long r3 = (long) r3
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 < 0) goto L75
            long r7 = r7 - r3
            mg6 r0 = r0.f
            goto L64
        L75:
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r3 <= 0) goto Lae
            r0.getClass()
            mg6 r3 = r0.f()
            int r4 = r3.b
            int r5 = (int) r7
            int r4 = r4 + r5
            r3.b = r4
            int r5 = (int) r9
            int r4 = r4 + r5
            int r5 = r3.c
            int r4 = java.lang.Math.min(r4, r5)
            r3.c = r4
            mg6 r4 = r12.U
            if (r4 != 0) goto L99
            r12.U = r3
            r12.V = r3
            goto La3
        L99:
            mg6 r4 = r12.V
            r4.getClass()
            r4.e(r3)
            r12.V = r3
        La3:
            int r4 = r3.c
            int r3 = r3.b
            int r4 = r4 - r3
            long r3 = (long) r4
            long r9 = r9 - r3
            mg6 r0 = r0.f
            r7 = r1
            goto L75
        Lae:
            long r0 = r11.Z
            long r0 = r0 + r13
            r11.Z = r0
            return r13
        Lb4:
            java.lang.String r11 = "byteCount ("
            java.lang.String r12 = ") < 0"
            java.lang.String r11 = defpackage.kq5.m(r13, r11, r12)
            defpackage.ev2.g(r11)
            return r1
        Lc0:
            java.lang.String r11 = "Source is closed."
            defpackage.ev2.r(r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk5.L(d90, long):long");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.Y = true;
    }
}
