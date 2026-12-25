package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wp2 extends e67 implements n93 {
    public i26 Y;
    public long Z;
    public long a0;
    public int b0;
    public /* synthetic */ boolean c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ lj e0;
    public final /* synthetic */ yp2 f0;
    public final /* synthetic */ lj g0;
    public final /* synthetic */ float h0;
    public final /* synthetic */ float i0;
    public final /* synthetic */ oy4 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp2(float f, float f2, lj ljVar, lj ljVar2, lj ljVar3, rp1 rp1Var, yp2 yp2Var, oy4 oy4Var) {
        super(2, rp1Var);
        this.d0 = ljVar;
        this.e0 = ljVar2;
        this.f0 = yp2Var;
        this.g0 = ljVar3;
        this.h0 = f;
        this.i0 = f2;
        this.j0 = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((wp2) v((rp1) obj2, bool)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        wp2 wp2Var = new wp2(this.h0, this.i0, this.d0, this.e0, this.g0, rp1Var, this.f0, this.j0);
        wp2Var.c0 = ((Boolean) obj).booleanValue();
        return wp2Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0088 A[PHI: r2 r12
      0x0088: PHI (r2v10 java.lang.Object) = (r2v19 java.lang.Object), (r2v22 java.lang.Object) binds: [B:19:0x0084, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r12v1 i26) = (r12v2 i26), (r12v4 i26) binds: [B:19:0x0084, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x00ac  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c6, code lost:
    
        if (r6.h(r22, r3) == r10) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ff, code lost:
    
        if (defpackage.l69.d(r3, r22) == r10) goto L35;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00c6 -> B:12:0x0030). Please report as a decompilation issue!!! */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp2.x(java.lang.Object):java.lang.Object");
    }
}
