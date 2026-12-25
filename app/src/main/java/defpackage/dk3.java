package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dk3 implements gu7 {
    public static final z09 d = new z09(16);
    public final o74 a;
    public final gu7 b;
    public final l4 c;

    public dk3(o74 o74Var, gu7 gu7Var, ic1 ic1Var) {
        this.a = o74Var;
        this.b = gu7Var;
        this.c = new l4(1, ic1Var);
    }

    @Override // defpackage.gu7
    public final cu7 a(Class cls) {
        if (!this.a.containsKey(cls)) {
            return this.b.a(cls);
        }
        b66.o("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
        return null;
    }

    @Override // defpackage.gu7
    public final cu7 b(Class cls, gx4 gx4Var) {
        return this.a.containsKey(cls) ? this.c.b(cls, gx4Var) : this.b.b(cls, gx4Var);
    }
}
