package defpackage;

import android.os.IBinder;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jg8 extends mg8 {
    public static final Logger d = Logger.getLogger(jg8.class.getName());
    public final nn8 c;

    public jg8(IBinder iBinder, Executor executor) {
        super(iBinder);
        this.c = new nn8(executor);
    }

    @Override // defpackage.ng8
    public final void a(int i, pg8 pg8Var) {
        this.c.execute(new wp(this, i, pg8Var.h()));
        pg8Var.h();
        pg8Var.U = null;
    }
}
