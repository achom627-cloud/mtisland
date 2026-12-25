package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ep1 {
    public static final gp1 a;

    static {
        kr2 kr2Var = kr2.U;
        new gp1("multipart", "*", kr2Var);
        new gp1("multipart", "mixed", kr2Var);
        new gp1("multipart", "alternative", kr2Var);
        new gp1("multipart", "related", kr2Var);
        a = new gp1("multipart", "form-data", kr2Var);
        new gp1("multipart", "signed", kr2Var);
        new gp1("multipart", "encrypted", kr2Var);
        new gp1("multipart", "byteranges", kr2Var);
    }
}
