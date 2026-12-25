package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t86 {
    public static final s86 a = a(50);

    public static final s86 a(int i) {
        lk5 lk5VarA = y59.a(i);
        return new s86(lk5VarA, lk5VarA, lk5VarA, lk5VarA);
    }

    public static final s86 b(float f) {
        dh2 dh2Var = new dh2(f);
        return new s86(dh2Var, dh2Var, dh2Var, dh2Var);
    }

    public static final s86 c(float f, float f2, float f3, float f4) {
        return new s86(new dh2(f), new dh2(f2), new dh2(f3), new dh2(f4));
    }
}
