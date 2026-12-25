package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zg6 {
    public final Object a;
    public final o93 b;
    public final o93 c;
    public final Object d;
    public final e67 e;
    public final o93 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ bh6 i;

    public zg6(bh6 bh6Var, Object obj, o93 o93Var, o93 o93Var2, v2 v2Var, e67 e67Var, o93 o93Var3) {
        this.i = bh6Var;
        this.a = obj;
        this.b = o93Var;
        this.c = o93Var2;
        this.d = v2Var;
        this.e = e67Var;
        this.f = o93Var3;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof og6) {
            ((og6) obj).m(this.h, this.i.U);
            return;
        }
        mf2 mf2Var = obj instanceof mf2 ? (mf2) obj : null;
        if (mf2Var != null) {
            mf2Var.a();
        }
    }
}
