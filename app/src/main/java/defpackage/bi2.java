package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bi2 extends f66 implements n93 {
    public final /* synthetic */ int W;
    public int X;
    public /* synthetic */ Object Y;
    public Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ j93 b0;
    public final /* synthetic */ j93 c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi2(gg1 gg1Var, g8 g8Var, a0 a0Var, rg4 rg4Var, ip1 ip1Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.W = 0;
        this.Z = gg1Var;
        this.a0 = g8Var;
        this.b0 = a0Var;
        this.c0 = rg4Var;
        this.d0 = ip1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.W;
        mm7 mm7Var = mm7.a;
        k67 k67Var = (k67) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((bi2) v(rp1Var, k67Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.W;
        Object obj2 = this.d0;
        j93 j93Var = this.c0;
        j93 j93Var2 = this.b0;
        Object obj3 = this.a0;
        switch (i) {
            case 0:
                bi2 bi2Var = new bi2((gg1) this.Z, (g8) obj3, (a0) j93Var2, (rg4) j93Var, (ip1) obj2, rp1Var);
                bi2Var.Y = obj;
                return bi2Var;
            case 1:
                bi2 bi2Var2 = new bi2((z83) obj3, (n93) j93Var2, (x83) j93Var, (x83) obj2, rp1Var, 1);
                bi2Var2.Y = obj;
                return bi2Var2;
            default:
                bi2 bi2Var3 = new bi2((gr1) obj3, (gb7) j93Var2, (sh) j93Var, (ss5) obj2, rp1Var, 2);
                bi2Var3.Y = obj;
                return bi2Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x012a  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0091, code lost:
    
        if (r3 == r9) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0153, code lost:
    
        if (r0 == r9) goto L46;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi2.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bi2(Object obj, j93 j93Var, j93 j93Var2, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.W = i;
        this.a0 = obj;
        this.b0 = j93Var;
        this.c0 = j93Var2;
        this.d0 = obj2;
    }
}
