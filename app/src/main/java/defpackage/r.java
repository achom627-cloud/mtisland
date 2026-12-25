package defpackage;

import android.view.textclassifier.TextClassifier;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ long a0;
    public Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u97 u97Var, long j, z97 z97Var, t97 t97Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 4;
        this.b0 = u97Var;
        this.a0 = j;
        this.c0 = z97Var;
        this.d0 = t97Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((r) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((r) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((r) v((rp1) obj2, (TextClassifier) obj)).x(mm7Var);
            case 3:
                return ((r) v((rp1) obj2, (vf6) obj)).x(mm7Var);
            case 4:
                return ((r) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((r) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.d0;
        Object obj3 = this.c0;
        switch (i) {
            case 0:
                return new r((t04) obj3, this.a0, (nx4) obj2, rp1Var, 0);
            case 1:
                return new r((c84) obj3, (d03) obj2, this.a0, rp1Var, 1);
            case 2:
                r rVar = new r((hm5) obj3, (CharSequence) obj2, this.a0, rp1Var, 2);
                rVar.b0 = obj;
                return rVar;
            case 3:
                r rVar2 = new r((wf6) obj3, this.a0, (g26) obj2, rp1Var, 3);
                rVar2.b0 = obj;
                return rVar2;
            case 4:
                return new r((u97) this.b0, this.a0, (z97) obj3, (t97) obj2, rp1Var);
            default:
                return new r((oy4) obj3, this.a0, (nx4) obj2, rp1Var, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r11.a(r4, r14) == r9) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
    
        if (r11.a(r0, r14) == r9) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0182, code lost:
    
        if (defpackage.lj.c(r2, r6, r2, null, r4, r14, 4) == r9) goto L87;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Object obj, long j, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = obj;
        this.a0 = j;
        this.d0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Object obj, Object obj2, long j, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = obj;
        this.d0 = obj2;
        this.a0 = j;
    }
}
