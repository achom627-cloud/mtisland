package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class of0 extends e67 implements z83 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ of0(Object obj, rp1 rp1Var, int i) {
        super(1, rp1Var);
        this.Y = i;
        this.a0 = obj;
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
            case 2:
                break;
            case 3:
                break;
        }
        return ((of0) u(rp1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        int i = this.Y;
        Object obj = this.a0;
        switch (i) {
            case 0:
                return new of0((nf0) obj, rp1Var, 0);
            case 1:
                return new of0((kz1) obj, rp1Var, 1);
            case 2:
                return new of0((rb7) obj, rp1Var, 2);
            case 3:
                return new of0((xg7) obj, rp1Var, 3);
            default:
                return new of0((ip7) obj, rp1Var, 4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0101, code lost:
    
        if (r0 == r5) goto L68;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of0.x(java.lang.Object):java.lang.Object");
    }
}
