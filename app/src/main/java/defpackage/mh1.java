package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mh1 extends e67 implements n93 {
    public Object[] Y;
    public q81 Z;
    public byte[] a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public /* synthetic */ Object f0;
    public final /* synthetic */ t13[] g0;
    public final /* synthetic */ x83 h0;
    public final /* synthetic */ o93 i0;
    public final /* synthetic */ u13 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh1(rp1 rp1Var, u13 u13Var, x83 x83Var, o93 o93Var, t13[] t13VarArr) {
        super(2, rp1Var);
        this.g0 = t13VarArr;
        this.h0 = x83Var;
        this.i0 = o93Var;
        this.j0 = u13Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((mh1) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        mh1 mh1Var = new mh1(rp1Var, this.j0, this.h0, this.i0, this.g0);
        mh1Var.f0 = obj;
        return mh1Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x00be  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ce A[LOOP:0: B:29:0x00ce->B:37:0x00ef, LOOP_START, PHI: r2 r14
      0x00ce: PHI (r2v4 int) = (r2v3 int), (r2v5 int) binds: [B:26:0x00c9, B:37:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r14v6 lu3) = (r14v5 lu3), (r14v10 lu3) binds: [B:26:0x00c9, B:37:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x0101  */
    /* JADX WARN: Code duplicated, block: B:45:0x011a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0138  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f1 A[EDGE_INSN: B:51:0x00f1->B:38:0x00f1 BREAK  A[LOOP:0: B:29:0x00ce->B:37:0x00ef], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0133 -> B:8:0x002e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0138 -> B:44:0x0118). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh1.x(java.lang.Object):java.lang.Object");
    }
}
