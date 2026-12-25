package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qs2 extends t54 implements x83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ fq6 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs2(fq6 fq6Var, int i) {
        super(0);
        this.V = i;
        this.W = fq6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.V;
        fq6 fq6Var = this.W;
        switch (i) {
            case 0:
                return fq6Var;
            default:
                ji5 ji5Var = fq6Var.b;
                Boolean bool = Boolean.FALSE;
                ji5Var.setValue(bool);
                fq6Var.c(false);
                kk0 kk0Var = fq6Var.c;
                ((ji5) kk0Var.a).setValue(bool);
                ((ji5) kk0Var.c).setValue(bool);
                ((ji5) kk0Var.e).setValue(bool);
                ((ji5) kk0Var.g).setValue(bool);
                fq6Var.e = ef1.i;
                fq6Var.f = 1.0f;
                fq6Var.g = 1.0f;
                qs7 qs7Var = fq6Var.j;
                if (qs7Var != null) {
                    mv1[] mv1VarArr = qs7Var.d;
                    bt.s(0, mv1VarArr.length, null, mv1VarArr);
                    qs7Var.e = 0;
                }
                fq6Var.h = qh7.b;
                fq6Var.i = 0L;
                return mm7.a;
        }
    }
}
