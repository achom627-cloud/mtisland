package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h60 extends f66 implements n93 {
    public final /* synthetic */ int W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ oy4 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h60(oy4 oy4Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.W = i;
        this.Z = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.W;
        mm7 mm7Var = mm7.a;
        k67 k67Var = (k67) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((h60) v(rp1Var, k67Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.W;
        oy4 oy4Var = this.Z;
        switch (i) {
            case 0:
                h60 h60Var = new h60(oy4Var, rp1Var, 0);
                h60Var.Y = obj;
                return h60Var;
            case 1:
                h60 h60Var2 = new h60(oy4Var, rp1Var, 1);
                h60Var2.Y = obj;
                return h60Var2;
            default:
                h60 h60Var3 = new h60(oy4Var, rp1Var, 2);
                h60Var3.Y = obj;
                return h60Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (defpackage.i87.a(r0, false, r2, r11) == r5) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r12 == r5) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c2, code lost:
    
        if (r12 == r5) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f8, code lost:
    
        if (defpackage.i87.b(r0, r11, 2) == r5) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0108, code lost:
    
        if (r12 == r5) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0051 -> B:21:0x0055). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0108 -> B:66:0x010c). Please report as a decompilation issue!!! */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h60.x(java.lang.Object):java.lang.Object");
    }
}
