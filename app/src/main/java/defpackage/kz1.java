package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kz1 extends e67 implements z83 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public final /* synthetic */ Object a0;
    public Object b0;
    public Object c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz1(j26 j26Var, nz1 nz1Var, h26 h26Var, rp1 rp1Var) {
        super(1, rp1Var);
        this.c0 = j26Var;
        this.a0 = nz1Var;
        this.d0 = h26Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = (rp1) obj;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((kz1) u(rp1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        int i = this.Y;
        Object obj = this.d0;
        Object obj2 = this.a0;
        switch (i) {
            case 0:
                return new kz1((j26) this.c0, (nz1) obj2, (h26) obj, rp1Var);
            case 1:
                return new kz1((nz1) obj2, (xq1) this.c0, (n93) obj, rp1Var);
            default:
                return new kz1((uz2) obj2, obj, rp1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00df  */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0150, code lost:
    
        if (r12 == r6) goto L90;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r12) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz1.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz1(uz2 uz2Var, Object obj, rp1 rp1Var) {
        super(1, rp1Var);
        this.a0 = uz2Var;
        this.d0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz1(nz1 nz1Var, xq1 xq1Var, n93 n93Var, rp1 rp1Var) {
        super(1, rp1Var);
        this.a0 = nz1Var;
        this.c0 = xq1Var;
        this.d0 = n93Var;
    }
}
