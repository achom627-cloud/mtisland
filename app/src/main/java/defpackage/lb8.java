package defpackage;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lb8 {
    public static final Logger a = Logger.getLogger(lb8.class.getName());
    public static final lb8 b = new lb8();

    private lb8() {
    }

    public final lb8 a() {
        lb8 lb8VarA = fb8.a.a(this);
        return lb8VarA == null ? b : lb8VarA;
    }

    public final void b(lb8 lb8Var) {
        if (lb8Var != null) {
            fb8.a.b(this, lb8Var);
        } else {
            b66.d("toAttach");
        }
    }
}
