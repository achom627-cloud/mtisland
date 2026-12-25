package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qi extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ boolean a0;
    public long b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi(boolean z, ri riVar, long j, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.a0 = z;
        this.c0 = riVar;
        this.b0 = j;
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
            case 2:
                break;
        }
        return ((qi) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.c0;
        switch (i) {
            case 0:
                long j = this.b0;
                return new qi(this.a0, (ri) obj2, j, rp1Var);
            case 1:
                return new qi((u10) obj2, this.a0, this.b0, rp1Var, 1);
            case 2:
                return new qi((m85) obj2, this.a0, this.b0, rp1Var, 2);
            default:
                return new qi(this.a0, (fi5) obj2, rp1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r0 == r8) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0122, code lost:
    
        if (r0 == r8) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0137, code lost:
    
        if (r0 == r8) goto L63;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qi(cu7 cu7Var, boolean z, long j, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = cu7Var;
        this.a0 = z;
        this.b0 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi(boolean z, fi5 fi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 3;
        this.a0 = z;
        this.c0 = fi5Var;
    }
}
