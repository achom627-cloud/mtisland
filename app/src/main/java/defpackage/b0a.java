package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0a {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    public static final sf a(t13 t13Var, int i) {
        q81.g.getClass();
        int i2 = p81.b;
        if (i >= i2) {
            i2 = i;
        }
        int i3 = i2 - i;
        boolean z = t13Var instanceof s81;
        f90 f90Var = f90.U;
        if (z) {
            s81 s81Var = (s81) t13Var;
            f90 f90Var2 = s81Var.W;
            t13 t13VarH = s81Var.h();
            if (t13VarH != null) {
                int i4 = s81Var.V;
                if (i4 != -3 && i4 != -2 && i4 != 0) {
                    i3 = i4;
                } else if (f90Var2 == f90Var) {
                    if (i4 == 0) {
                        i3 = 0;
                    }
                } else if (i == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                return new sf(i3, f90Var2, s81Var.U, t13VarH);
            }
        }
        return new sf(i3, f90Var, gr2.U, t13Var);
    }

    public static final void b(String str) {
        str.getClass();
        throw new IllegalArgumentException(kq5.o("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }
}
