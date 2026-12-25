package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class do7 implements Runnable {
    public final /* synthetic */ io7 U;
    public final /* synthetic */ nx V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Runnable X;

    public /* synthetic */ do7(io7 io7Var, nx nxVar, int i, Runnable runnable) {
        this.U = io7Var;
        this.V = nxVar;
        this.W = i;
        this.X = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final nx nxVar = this.V;
        final int i = this.W;
        Runnable runnable = this.X;
        final io7 io7Var = this.U;
        r96 r96Var = io7Var.f;
        try {
            r96 r96Var2 = io7Var.c;
            Objects.requireNonNull(r96Var2);
            r96Var.y(new eo7(r96Var2, 1));
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) io7Var.a.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                r96Var.y(new f77() { // from class: fo7
                    @Override // defpackage.f77
                    public final Object c() {
                        io7Var.d.C(nxVar, i + 1, false);
                        return null;
                    }
                });
            } else {
                io7Var.a(nxVar, i);
            }
        } catch (e77 unused) {
            io7Var.d.C(nxVar, i + 1, false);
        } finally {
            runnable.run();
        }
    }
}
