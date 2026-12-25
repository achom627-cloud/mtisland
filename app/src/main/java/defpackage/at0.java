package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class at0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public int Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ fi5 f0;
    public /* synthetic */ Object g0;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at0(t13 t13Var, lj ljVar, boolean z, xh3 xh3Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, fi5 fi5Var, fi5 fi5Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.g0 = t13Var;
        this.a0 = ljVar;
        this.b0 = z;
        this.h0 = xh3Var;
        this.c0 = oy4Var;
        this.d0 = oy4Var2;
        this.e0 = oy4Var3;
        this.f0 = fi5Var;
        this.i0 = fi5Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((at0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((at0) v((rp1) obj2, (wr0) obj)).x(mm7Var);
            default:
                return ((at0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.i0;
        Object obj3 = this.h0;
        switch (i) {
            case 0:
                return new at0((t13) this.g0, this.a0, this.b0, (xh3) obj3, this.c0, this.d0, this.e0, this.f0, (fi5) obj2, rp1Var);
            case 1:
                oy4 oy4Var = this.e0;
                fi5 fi5Var = this.f0;
                at0 at0Var = new at0(this.a0, this.b0, (jz5) obj3, (float[]) obj2, this.c0, this.d0, oy4Var, fi5Var, rp1Var);
                at0Var.g0 = obj;
                return at0Var;
            default:
                oy4 oy4Var2 = this.e0;
                fi5 fi5Var2 = this.f0;
                return new at0((t13) this.g0, this.a0, this.b0, (jz5) obj3, (float[]) obj2, this.c0, this.d0, oy4Var2, fi5Var2, rp1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a1, code lost:
    
        if (defpackage.lj.c(r27.a0, r1, r2, null, null, r27, 12) == r8) goto L64;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at0.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at0(lj ljVar, boolean z, jz5 jz5Var, float[] fArr, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, fi5 fi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ljVar;
        this.b0 = z;
        this.h0 = jz5Var;
        this.i0 = fArr;
        this.c0 = oy4Var;
        this.d0 = oy4Var2;
        this.e0 = oy4Var3;
        this.f0 = fi5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at0(t13 t13Var, lj ljVar, boolean z, jz5 jz5Var, float[] fArr, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, fi5 fi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.g0 = t13Var;
        this.a0 = ljVar;
        this.b0 = z;
        this.h0 = jz5Var;
        this.i0 = fArr;
        this.c0 = oy4Var;
        this.d0 = oy4Var2;
        this.e0 = oy4Var3;
        this.f0 = fi5Var;
    }
}
