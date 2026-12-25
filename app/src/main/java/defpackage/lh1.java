package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lh1 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public int Z;
    public int a0;
    public Object b0;
    public /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh1(int i, List list, ug5 ug5Var, boolean[] zArr, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = i;
        this.b0 = list;
        this.c0 = ug5Var;
        this.d0 = zArr;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((lh1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((lh1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((lh1) v((rp1) obj2, (bv5) obj)).x(mm7Var);
            default:
                return ((lh1) v((rp1) obj2, (u13) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.d0;
        switch (i) {
            case 0:
                return new lh1((t13[]) this.b0, this.a0, (AtomicInteger) this.c0, (o90) obj2, rp1Var);
            case 1:
                return new lh1(this.a0, (List) this.b0, (ug5) this.c0, (boolean[]) obj2, rp1Var);
            case 2:
                lh1 lh1Var = new lh1((Context) obj2, this.a0, rp1Var);
                lh1Var.c0 = obj;
                return lh1Var;
            default:
                lh1 lh1Var2 = new lh1((ky6) obj2, rp1Var);
                lh1Var2.c0 = obj;
                return lh1Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00df  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:47:0x0102  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b5, code lost:
    
        if (r12.U != false) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v20, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh1.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh1(ky6 ky6Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = ky6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh1(Context context, int i, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = context;
        this.a0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh1(t13[] t13VarArr, int i, AtomicInteger atomicInteger, o90 o90Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = t13VarArr;
        this.a0 = i;
        this.c0 = atomicInteger;
        this.d0 = o90Var;
    }
}
