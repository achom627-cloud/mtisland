package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gv3 {
    public boolean a;
    public int b;
    public Object c;
    public Object d;

    public gv3 a() {
        ni9.a("execute parameter required", ((g36) this.c) != null);
        my2[] my2VarArr = (my2[]) this.d;
        boolean z = this.a;
        int i = this.b;
        gv3 gv3Var = new gv3();
        gv3Var.d = this;
        gv3Var.c = my2VarArr;
        boolean z2 = false;
        if (my2VarArr != null && z) {
            z2 = true;
        }
        gv3Var.a = z2;
        gv3Var.b = i;
        return gv3Var;
    }
}
