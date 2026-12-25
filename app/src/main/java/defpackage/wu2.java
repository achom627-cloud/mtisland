package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wu2 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public float Z;
    public int a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu2(av2 av2Var, float f, boolean z, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = av2Var;
        this.Z = f;
        this.b0 = z;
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
        }
        return ((wu2) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.c0;
        boolean z = this.b0;
        switch (i) {
            case 0:
                return new wu2((av2) obj2, this.Z, z, rp1Var);
            default:
                return new wu2(z, (lj) obj2, rp1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
    
        if (defpackage.lj.c(r0, r2, r1, null, null, r16, 12) == r8) goto L25;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0068 -> B:18:0x006b). Please report as a decompilation issue!!! */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu2.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu2(boolean z, lj ljVar, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = z;
        this.c0 = ljVar;
    }
}
