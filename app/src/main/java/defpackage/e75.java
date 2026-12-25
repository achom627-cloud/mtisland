package defpackage;

import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e75 implements x83 {
    public final /* synthetic */ a75 U;
    public final /* synthetic */ z83 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ x83 Y;

    public e75(a75 a75Var, z83 z83Var, Context context, boolean z, x83 x83Var) {
        this.U = a75Var;
        this.V = z83Var;
        this.W = context;
        this.X = z;
        this.Y = x83Var;
    }

    @Override // defpackage.x83
    public final Object c() throws PendingIntent.CanceledException {
        a75 a75Var = this.U;
        RemoteInput remoteInput = a75Var.c;
        if (remoteInput == null || !remoteInput.getAllowFreeFormInput()) {
            PendingIntent pendingIntent = a75Var.b;
            if (pendingIntent != null) {
                e69.i(pendingIntent, this.W);
            }
            if (this.X) {
                this.Y.c();
            }
        } else {
            this.V.n(a75Var);
        }
        return mm7.a;
    }
}
