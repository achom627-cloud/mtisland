package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nt0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public long a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt0(long j, oy4 oy4Var, oy4 oy4Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.a0 = j;
        this.b0 = oy4Var;
        this.c0 = oy4Var2;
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((nt0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.c0;
        switch (i) {
            case 0:
                return new nt0(this.a0, (oy4) this.b0, (oy4) obj2, rp1Var);
            case 1:
                nt0 nt0Var = new nt0(this.a0, (m11) obj2, rp1Var);
                nt0Var.b0 = obj;
                return nt0Var;
            case 2:
                nt0 nt0Var2 = new nt0((ej2) obj2, this.a0, rp1Var, 2);
                nt0Var2.b0 = obj;
                return nt0Var2;
            case 3:
                nt0 nt0Var3 = new nt0((q65) obj2, this.a0, rp1Var, 3);
                nt0Var3.b0 = obj;
                return nt0Var3;
            case 4:
                return new nt0((yv5) this.b0, (z83) obj2, rp1Var);
            case 5:
                return new nt0((jt6) this.b0, this.a0, (lt6) obj2, rp1Var);
            default:
                return new nt0((he7) this.b0, (z83) obj2, this.a0, rp1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e7, code lost:
    
        if (r1.e(r15, r14) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0130, code lost:
    
        if (r15.b(r4, r14) == r0) goto L52;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt0.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt0(long j, m11 m11Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 1;
        this.a0 = j;
        this.c0 = m11Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt0(yv5 yv5Var, z83 z83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 4;
        this.b0 = yv5Var;
        this.c0 = z83Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt0(jt6 jt6Var, long j, lt6 lt6Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 5;
        this.b0 = jt6Var;
        this.a0 = j;
        this.c0 = lt6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt0(he7 he7Var, z83 z83Var, long j, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 6;
        this.b0 = he7Var;
        this.c0 = z83Var;
        this.a0 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nt0(Object obj, long j, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = obj;
        this.a0 = j;
    }
}
