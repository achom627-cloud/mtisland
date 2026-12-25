package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bm5 extends CancellationException {
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm5(String str, int i) {
        super(str);
        this.U = i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.U) {
            case 0:
                setStackTrace(qf9.a);
                break;
            case 1:
                setStackTrace(eg9.a);
                break;
            default:
                setStackTrace(xf9.a);
                break;
        }
        return this;
    }
}
