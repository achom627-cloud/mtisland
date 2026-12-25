package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ol8 {
    public final tc8 a;
    public db8 b;
    public boolean c = false;
    public eb8 d;

    public ol8(tc8 tc8Var) {
        db8 db8Var = db8.X;
        this.d = eb8.a(db8Var);
        this.a = tc8Var;
        this.b = db8Var;
    }

    public final /* synthetic */ void a(db8 db8Var) {
        boolean z;
        this.b = db8Var;
        if (db8Var == db8.V || db8Var == db8.W) {
            z = true;
        } else if (db8Var != db8.X) {
            return;
        } else {
            z = false;
        }
        this.c = z;
    }
}
