package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ld5 {
    public final int a;
    public final int b;

    public /* synthetic */ ld5(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public abstract void a(vz vzVar, yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var);

    public ma3 b(vz vzVar) {
        return null;
    }

    public final String toString() {
        String strD = m26.a(getClass()).d();
        return strD == null ? "" : strD;
    }

    public ld5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
