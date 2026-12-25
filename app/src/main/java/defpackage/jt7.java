package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jt7 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ kt7 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jt7(kt7 kt7Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = kt7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                return ((jt7) v(rp1Var, gr1Var)).x(mm7Var);
            default:
                ((jt7) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1.U;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        kt7 kt7Var = this.a0;
        switch (i) {
            case 0:
                return new jt7(kt7Var, rp1Var, 0);
            default:
                return new jt7(kt7Var, rp1Var, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f A[PHI: r3
      0x006f: PHI (r3v8 int) = (r3v10 int), (r3v6 int) binds: [B:24:0x006c, B:14:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[PHI: r17
      0x0091: PHI (r17v0 int) = (r17v1 int), (r17v3 int) binds: [B:27:0x008e, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
    
        if (defpackage.u99.b(5000, r18) == r9) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e8, code lost:
    
        if (defpackage.lj.c(r0, r3, r2, null, null, r18, 12) == r9) goto L46;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0099 -> B:33:0x009d). Please report as a decompilation issue!!! */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt7.x(java.lang.Object):java.lang.Object");
    }
}
