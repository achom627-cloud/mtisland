package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cz3 {
    public final int a;
    public final int b;
    public final z74 c;

    public cz3(int i, int i2, z74 z74Var) {
        this.a = i;
        this.b = i2;
        this.c = z74Var;
        if (i < 0) {
            yv3.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        yv3.a("size should be > 0");
    }
}
