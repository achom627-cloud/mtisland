package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qg2 {
    public final ix4 a;
    public final ix4 b;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        ch5 ch5Var = new ch5(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(0.5f);
        new qg2(ch5Var, new ch5(fValueOf2, fValueOf2));
    }

    public qg2(ch5... ch5VarArr) {
        this.a = new ix4(ch5VarArr.length);
        this.b = new ix4(ch5VarArr.length);
        int length = ch5VarArr.length;
        int i = 0;
        while (true) {
            ix4 ix4Var = this.a;
            if (i >= length) {
                jz9.s(ix4Var);
                jz9.s(this.b);
                return;
            } else {
                ix4Var.a(((Number) ch5VarArr[i].U).floatValue());
                this.b.a(((Number) ch5VarArr[i].V).floatValue());
                i++;
            }
        }
    }
}
