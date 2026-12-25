package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uu2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ av2 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu2(av2 av2Var, int i, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 2;
        this.a0 = av2Var;
        this.Z = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                return ((uu2) v(rp1Var, gr1Var)).x(mm7Var);
            case 1:
                return ((uu2) v(rp1Var, gr1Var)).x(mm7Var);
            case 2:
                ((uu2) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            default:
                return ((uu2) v(rp1Var, gr1Var)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        av2 av2Var = this.a0;
        switch (i) {
            case 0:
                return new uu2(av2Var, rp1Var, 0);
            case 1:
                return new uu2(av2Var, rp1Var, 1);
            case 2:
                return new uu2(av2Var, this.Z, rp1Var);
            default:
                return new uu2(av2Var, rp1Var, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c4 A[PHI: r0
      0x00c4: PHI (r0v7 s62) = (r0v6 s62), (r0v9 s62) binds: [B:42:0x00c1, B:31:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (r2.b(r0, r13) == r7) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r2.b(r0, r13) == r7) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d1, code lost:
    
        if (r0.i(1, true, false, r5, r13) == r7) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return r7;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu2.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uu2(av2 av2Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = av2Var;
    }
}
