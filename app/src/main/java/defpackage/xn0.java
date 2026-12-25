package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xn0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ z83 c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xn0(boolean z, int i, z83 z83Var, int i2, int i3, rp1 rp1Var, int i4) {
        super(2, rp1Var);
        this.Y = i4;
        this.a0 = z;
        this.b0 = i;
        this.c0 = z83Var;
        this.d0 = i2;
        this.e0 = i3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((xn0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new xn0(this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var, 0);
            default:
                return new xn0(this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (defpackage.u99.b(r3, r14) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
    
        if (defpackage.u99.b(r2, r14) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a1, code lost:
    
        if (defpackage.u99.b(r3, r14) == r8) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b1, code lost:
    
        if (defpackage.u99.b(r2, r14) == r8) goto L54;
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
            mm7 r1 = defpackage.mm7.a
            int r2 = r14.e0
            int r3 = r14.d0
            int r4 = r14.b0
            boolean r5 = r14.a0
            r6 = 0
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            hr1 r8 = defpackage.hr1.U
            z83 r9 = r14.c0
            r10 = 1
            r11 = 2
            r12 = 3
            et7 r13 = defpackage.et7.Y
            switch(r0) {
                case 0: goto L6b;
                default: goto L1b;
            }
        L1b:
            int r0 = r14.Z
            if (r0 == 0) goto L36
            if (r0 == r10) goto L32
            if (r0 == r11) goto L2e
            if (r0 != r12) goto L29
            defpackage.fy9.e(r15)
            goto L65
        L29:
            defpackage.ev2.r(r7)
            r1 = r6
            goto L6a
        L2e:
            defpackage.fy9.e(r15)
            goto L54
        L32:
            defpackage.fy9.e(r15)
            goto L45
        L36:
            defpackage.fy9.e(r15)
            if (r5 == 0) goto L5a
            long r4 = (long) r4
            r14.Z = r10
            java.lang.Object r15 = defpackage.u99.b(r4, r14)
            if (r15 != r8) goto L45
            goto L63
        L45:
            if (r9 == 0) goto L4a
            r9.n(r13)
        L4a:
            long r2 = (long) r3
            r14.Z = r11
            java.lang.Object r14 = defpackage.u99.b(r2, r14)
            if (r14 != r8) goto L54
            goto L63
        L54:
            if (r9 == 0) goto L6a
            r9.n(r13)
            goto L6a
        L5a:
            long r2 = (long) r2
            r14.Z = r12
            java.lang.Object r14 = defpackage.u99.b(r2, r14)
            if (r14 != r8) goto L65
        L63:
            r1 = r8
            goto L6a
        L65:
            if (r9 == 0) goto L6a
            r9.n(r13)
        L6a:
            return r1
        L6b:
            int r0 = r14.Z
            if (r0 == 0) goto L86
            if (r0 == r10) goto L82
            if (r0 == r11) goto L7e
            if (r0 != r12) goto L79
            defpackage.fy9.e(r15)
            goto Lb5
        L79:
            defpackage.ev2.r(r7)
            r1 = r6
            goto Lba
        L7e:
            defpackage.fy9.e(r15)
            goto La4
        L82:
            defpackage.fy9.e(r15)
            goto L95
        L86:
            defpackage.fy9.e(r15)
            if (r5 == 0) goto Laa
            long r4 = (long) r4
            r14.Z = r10
            java.lang.Object r15 = defpackage.u99.b(r4, r14)
            if (r15 != r8) goto L95
            goto Lb3
        L95:
            if (r9 == 0) goto L9a
            r9.n(r13)
        L9a:
            long r2 = (long) r3
            r14.Z = r11
            java.lang.Object r14 = defpackage.u99.b(r2, r14)
            if (r14 != r8) goto La4
            goto Lb3
        La4:
            if (r9 == 0) goto Lba
            r9.n(r13)
            goto Lba
        Laa:
            long r2 = (long) r2
            r14.Z = r12
            java.lang.Object r14 = defpackage.u99.b(r2, r14)
            if (r14 != r8) goto Lb5
        Lb3:
            r1 = r8
            goto Lba
        Lb5:
            if (r9 == 0) goto Lba
            r9.n(r13)
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn0.x(java.lang.Object):java.lang.Object");
    }
}
