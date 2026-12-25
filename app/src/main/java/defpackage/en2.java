package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class en2 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ ln2 Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ boolean e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en2(ln2 ln2Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = ln2Var;
        this.a0 = z;
        this.b0 = z2;
        this.c0 = z3;
        this.d0 = z4;
        this.e0 = z5;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((en2) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new en2(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060 A[PHI: r13
      0x0060: PHI (r13v2 en2) = (r13v1 en2), (r13v1 en2), (r13v4 en2) binds: [B:16:0x0055, B:18:0x005d, B:10:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r14.b(defpackage.kl7.a, r13) == r5) goto L22;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            r14 = this;
            int r0 = r14.Y
            r1 = 3
            r2 = 2
            r3 = 1
            ln2 r4 = r14.Z
            hr1 r5 = defpackage.hr1.U
            if (r0 == 0) goto L26
            if (r0 == r3) goto L21
            if (r0 == r2) goto L1c
            if (r0 != r1) goto L15
            defpackage.fy9.e(r15)
            goto L6d
        L15:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r14)
            r14 = 0
            return r14
        L1c:
            defpackage.fy9.e(r15)
            r13 = r14
            goto L60
        L21:
            defpackage.fy9.e(r15)
            r13 = r14
            goto L53
        L26:
            defpackage.fy9.e(r15)
            s62 r6 = r4.b
            g06 r15 = r4.k
            rz6 r15 = r15.U
            java.lang.Object r15 = r15.getValue()
            r7 = r15
            nv2 r7 = (defpackage.nv2) r7
            g06 r15 = r4.m
            rz6 r15 = r15.U
            java.lang.Object r15 = r15.getValue()
            r8 = r15
            java.util.List r8 = (java.util.List) r8
            r14.Y = r3
            boolean r9 = r14.a0
            boolean r10 = r14.b0
            boolean r11 = r14.c0
            boolean r12 = r14.d0
            r13 = r14
            java.lang.Object r14 = r6.a(r7, r8, r9, r10, r11, r12, r13)
            if (r14 != r5) goto L53
            goto L6c
        L53:
            boolean r14 = r13.e0
            if (r14 == 0) goto L60
            r13.Y = r2
            java.lang.Object r14 = defpackage.ln2.e(r4, r13)
            if (r14 != r5) goto L60
            goto L6c
        L60:
            dq6 r14 = r4.f
            r13.Y = r1
            kl7 r15 = defpackage.kl7.a
            java.lang.Object r14 = r14.b(r15, r13)
            if (r14 != r5) goto L6d
        L6c:
            return r5
        L6d:
            mm7 r14 = defpackage.mm7.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en2.x(java.lang.Object):java.lang.Object");
    }
}
