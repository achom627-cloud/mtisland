package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jk extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ kk W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jk(kk kkVar, int i) {
        super(1);
        this.V = i;
        this.W = kkVar;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.V;
        mm7 mm7Var = mm7.a;
        int i2 = 0;
        kk kkVar = this.W;
        switch (i) {
            case 0:
                sl5 sl5Var = (sl5) obj;
                tl5[] tl5VarArr = kkVar.c;
                tl5VarArr.getClass();
                int i3 = kkVar.e;
                int i4 = kkVar.g;
                int length = tl5VarArr.length;
                while (i2 < length) {
                    tl5 tl5Var = tl5VarArr[i2];
                    if (tl5Var != null) {
                        long jA = kkVar.a.b.a((((long) tl5Var.U) << 32) | (((long) tl5Var.V) & 4294967295L), (((long) i3) << 32) | (((long) i4) & 4294967295L), d64.U);
                        sl5Var.i(tl5Var, (int) (jA >> 32), (int) (jA & 4294967295L), 0.0f);
                    }
                    i2++;
                    tl5VarArr = tl5VarArr;
                }
                break;
            default:
                sl5 sl5Var2 = (sl5) obj;
                tl5[] tl5VarArr2 = kkVar.b;
                tl5VarArr2.getClass();
                int i5 = kkVar.d;
                int i6 = kkVar.f;
                int length2 = tl5VarArr2.length;
                while (i2 < length2) {
                    tl5 tl5Var2 = tl5VarArr2[i2];
                    if (tl5Var2 != null) {
                        o9 o9Var = kkVar.a.b;
                        int i7 = tl5Var2.U;
                        long jA2 = o9Var.a((((long) tl5Var2.V) & 4294967295L) | (((long) i7) << 32), (((long) i5) << 32) | (((long) i6) & 4294967295L), d64.U);
                        sl5Var2.i(tl5Var2, (int) (jA2 >> 32), (int) (jA2 & 4294967295L), 0.0f);
                    }
                    i2++;
                    mm7Var = mm7Var;
                }
                break;
        }
        return mm7Var;
    }
}
