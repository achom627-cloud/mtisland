package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zk8 extends dc8 {
    public final al8 b;

    public /* synthetic */ zk8(al8 al8Var) {
        this.b = al8Var;
    }

    @Override // defpackage.dc8
    public final i58 a() {
        cc8 cc8Var = new cc8();
        al8 al8Var = this.b;
        cc8Var.a = al8Var;
        c89.k("config is not set", al8Var != null);
        pe8 pe8Var = pe8.e;
        Object obj = cc8Var.a;
        i58 i58Var = new i58();
        c89.n(pe8Var, "status");
        i58Var.U = pe8Var;
        i58Var.V = obj;
        return i58Var;
    }
}
