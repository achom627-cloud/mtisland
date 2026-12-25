package defpackage;

import java.io.IOException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class am3 extends yl3 {
    public long Y;
    public boolean Z;
    public final /* synthetic */ dm3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am3(dm3 dm3Var, op3 op3Var) {
        super(dm3Var, op3Var);
        op3Var.getClass();
        this.a0 = dm3Var;
        this.Y = -1L;
        this.Z = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c9, code lost:
    
        if (r18.Z == false) goto L48;
     */
    @Override // defpackage.yl3, defpackage.ix6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long K(long r19, defpackage.c90 r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am3.K(long, c90):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zF;
        if (this.W) {
            return;
        }
        if (this.Z) {
            TimeZone timeZone = n18.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zF = n18.f(this, 100);
            } catch (IOException unused) {
                zF = false;
            }
            if (!zF) {
                this.a0.b.h();
                g(dm3.f);
            }
        }
        this.W = true;
    }
}
