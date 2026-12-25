package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public boolean a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(boolean z, e6 e6Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.a0 = z;
        this.b0 = e6Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((c6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((c6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((c6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 3:
                return ((c6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 4:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((c6) v((rp1) obj2, bool)).x(mm7Var);
            case 5:
                return ((c6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 6:
                return ((c6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 7:
                return ((c6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 8:
                return ((c6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 9:
                return ((c6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 10:
                return ((c6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((c6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                return new c6(this.a0, (e6) obj2, rp1Var);
            case 1:
                return new c6((w7) obj2, this.a0, rp1Var, 1);
            case 2:
                return new c6((u10) obj2, this.a0, rp1Var, 2);
            case 3:
                return new c6((bp0) obj2, this.a0, rp1Var, 3);
            case 4:
                c6 c6Var = new c6((qx0) obj2, rp1Var, 4);
                c6Var.a0 = ((Boolean) obj).booleanValue();
                return c6Var;
            case 5:
                return new c6((h01) obj2, this.a0, rp1Var, 5);
            case 6:
                return new c6((k81) obj2, this.a0, rp1Var, 6);
            case 7:
                return new c6((tn2) obj2, this.a0, rp1Var, 7);
            case 8:
                return new c6((jo2) obj2, this.a0, rp1Var, 8);
            case 9:
                return new c6((xj4) obj2, rp1Var, 9);
            case 10:
                return new c6((fo6) obj2, this.a0, rp1Var, 10);
            default:
                return new c6((rb7) obj2, this.a0, rp1Var, 11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x02a2, code lost:
    
        if (defpackage.i70.h(1500, r1, r35) == r8) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x03b0, code lost:
    
        if (r4.b(r2, r35) == r1) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x03bb, code lost:
    
        if (r4.b(r3, r35) == r1) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f2, code lost:
    
        if (r0 == r8) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r36) {
        /*
            Method dump skipped, instruction units count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c6.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c6(Object obj, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
        this.a0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c6(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
    }
}
