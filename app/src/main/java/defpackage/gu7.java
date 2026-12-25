package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface gu7 {
    default cu7 a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default cu7 b(Class cls, gx4 gx4Var) {
        return a(cls);
    }

    default cu7 c(pb1 pb1Var, gx4 gx4Var) {
        return b(a7a.b(pb1Var), gx4Var);
    }
}
