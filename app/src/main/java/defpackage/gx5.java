package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gx5 {
    public final dx5 a;
    public final boolean b;
    public final pw6 c;
    public final z83 d;
    public final boolean e;
    public final Object f;
    public boolean g = true;

    public gx5(dx5 dx5Var, Object obj, boolean z, pw6 pw6Var, z83 z83Var, boolean z2) {
        this.a = dx5Var;
        this.b = z;
        this.c = pw6Var;
        this.d = z83Var;
        this.e = z2;
        this.f = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        Object obj = this.f;
        if (obj != null) {
            return obj;
        }
        al1.b("Unexpected form of a provided value");
        ev2.q();
        return null;
    }
}
