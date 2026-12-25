package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fp4 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public ez4 Z;
    public j26 a0;
    public cv5 b0;
    public j26 c0;
    public j26 d0;
    public int e0;
    public final /* synthetic */ ez4 f0;
    public final /* synthetic */ j26 g0;
    public final /* synthetic */ cv5 h0;
    public final /* synthetic */ j26 i0;
    public final /* synthetic */ j26 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp4(ez4 ez4Var, j26 j26Var, cv5 cv5Var, j26 j26Var2, j26 j26Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 1;
        this.f0 = ez4Var;
        this.g0 = j26Var;
        this.h0 = cv5Var;
        this.i0 = j26Var2;
        this.j0 = j26Var3;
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
            case 1:
                break;
        }
        return ((fp4) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new fp4(this.f0, this.g0, this.i0, this.h0, this.j0, rp1Var, 0);
            case 1:
                return new fp4(this.f0, this.g0, this.h0, this.i0, this.j0, rp1Var);
            default:
                return new fp4(this.f0, this.g0, this.i0, this.h0, this.j0, rp1Var, 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d0, code lost:
    
        if (r6.h(r14) == r8) goto L44;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp4.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fp4(ez4 ez4Var, j26 j26Var, j26 j26Var2, cv5 cv5Var, j26 j26Var3, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.f0 = ez4Var;
        this.g0 = j26Var;
        this.i0 = j26Var2;
        this.h0 = cv5Var;
        this.j0 = j26Var3;
    }
}
