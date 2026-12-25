package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zy1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ nz1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zy1(nz1 nz1Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = nz1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((zy1) v((rp1) obj2, (u13) obj)).x(mm7Var);
            case 1:
                return ((zy1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((zy1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        nz1 nz1Var = this.a0;
        switch (i) {
            case 0:
                return new zy1(nz1Var, rp1Var, 0);
            case 1:
                return new zy1(nz1Var, rp1Var, 1);
            default:
                return new zy1(nz1Var, rp1Var, 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r10 == r6) goto L22;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            int r0 = r9.Y
            mm7 r1 = defpackage.mm7.a
            r2 = -1
            r3 = 2
            r4 = 0
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            hr1 r6 = defpackage.hr1.U
            nz1 r7 = r9.a0
            r8 = 1
            switch(r0) {
                case 0: goto L9d;
                case 1: goto L57;
                default: goto L11;
            }
        L11:
            oz1 r0 = r7.a0
            int r1 = r9.Z
            if (r1 == 0) goto L29
            if (r1 == r8) goto L23
            if (r1 != r3) goto L1f
            defpackage.fy9.e(r10)
            goto L4d
        L1f:
            defpackage.ev2.r(r5)
            goto L56
        L23:
            defpackage.fy9.e(r10)     // Catch: java.lang.Throwable -> L27
            goto L42
        L27:
            r9 = move-exception
            goto L51
        L29:
            defpackage.fy9.e(r10)
            mz6 r10 = r0.b()
            boolean r10 = r10 instanceof defpackage.b03
            if (r10 == 0) goto L39
            mz6 r4 = r0.b()
            goto L56
        L39:
            r9.Z = r8     // Catch: java.lang.Throwable -> L27
            java.lang.Object r10 = defpackage.nz1.d(r7, r9)     // Catch: java.lang.Throwable -> L27
            if (r10 != r6) goto L42
            goto L4b
        L42:
            r9.Z = r3
            r10 = 0
            java.lang.Object r10 = defpackage.nz1.e(r7, r10, r9)
            if (r10 != r6) goto L4d
        L4b:
            r4 = r6
            goto L56
        L4d:
            r4 = r10
            mz6 r4 = (defpackage.mz6) r4
            goto L56
        L51:
            yz5 r4 = new yz5
            r4.<init>(r9, r2)
        L56:
            return r4
        L57:
            int r0 = r9.Z
            if (r0 == 0) goto L6c
            if (r0 == r8) goto L68
            if (r0 != r3) goto L63
            defpackage.fy9.e(r10)
            goto L9c
        L63:
            defpackage.ev2.r(r5)
            r1 = r4
            goto L9c
        L68:
            defpackage.fy9.e(r10)
            goto L82
        L6c:
            defpackage.fy9.e(r10)
            gh5 r10 = r7.b0
            r9.Z = r8
            java.lang.Object r10 = r10.X
            ei1 r10 = (defpackage.ei1) r10
            java.lang.Object r10 = r10.k(r9)
            if (r10 != r6) goto L7e
            goto L7f
        L7e:
            r10 = r1
        L7f:
            if (r10 != r6) goto L82
            goto L9b
        L82:
            ys6 r10 = r7.g()
            tw0 r10 = r10.c
            t13 r10 = defpackage.pz9.c(r10, r2)
            ef r0 = new ef
            r2 = 8
            r0.<init>(r2, r7)
            r9.Z = r3
            java.lang.Object r9 = r10.a(r0, r9)
            if (r9 != r6) goto L9c
        L9b:
            r1 = r6
        L9c:
            return r1
        L9d:
            int r0 = r9.Z
            if (r0 == 0) goto Lac
            if (r0 != r8) goto La7
            defpackage.fy9.e(r10)
            goto Lb8
        La7:
            defpackage.ev2.r(r5)
            r1 = r4
            goto Lb8
        Lac:
            defpackage.fy9.e(r10)
            r9.Z = r8
            java.lang.Object r9 = defpackage.nz1.c(r7, r9)
            if (r9 != r6) goto Lb8
            r1 = r6
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy1.x(java.lang.Object):java.lang.Object");
    }
}
