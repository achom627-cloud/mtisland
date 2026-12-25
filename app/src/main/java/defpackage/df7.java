package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class df7 extends CancellationException implements wp1 {
    public final transient t04 U;

    public df7(String str, t04 t04Var) {
        super(str);
        this.U = t04Var;
    }

    @Override // defpackage.wp1
    public final Throwable a() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        df7 df7Var = new df7(message, this.U);
        df7Var.initCause(this);
        return df7Var;
    }
}
