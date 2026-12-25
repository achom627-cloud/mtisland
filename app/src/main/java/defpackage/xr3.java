package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xr3 extends w63 {
    public final /* synthetic */ int X = 1;
    public final Object Y;

    public xr3(us3 us3Var, yr3 yr3Var) {
        super(us3Var);
        this.Y = new WeakReference(yr3Var);
        g(new wr3(0, this));
    }

    @Override // defpackage.w63, java.lang.AutoCloseable
    public void close() throws Exception {
        switch (this.X) {
            case 1:
                if (!((AtomicBoolean) this.Y).getAndSet(true)) {
                    super.close();
                }
                break;
            default:
                super.close();
                break;
        }
    }

    public xr3(us3 us3Var) {
        super(us3Var);
        this.Y = new AtomicBoolean(false);
    }
}
