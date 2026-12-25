package defpackage;

import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qt4 implements x83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ z83 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ qt4(du4 du4Var, dc2 dc2Var, z83 z83Var, yl ylVar, boolean z) {
        this.X = du4Var;
        this.Y = dc2Var;
        this.V = z83Var;
        this.Z = ylVar;
        this.W = z;
    }

    @Override // defpackage.x83
    public final Object c() throws PendingIntent.CanceledException {
        int i = this.U;
        Object obj = this.Z;
        Object obj2 = this.Y;
        Object obj3 = this.X;
        switch (i) {
            case 0:
                return new cu4((du4) obj3, (dc2) obj2, this.V, (yl) obj, this.W);
            default:
                a75 a75Var = (a75) obj3;
                Context context = (Context) obj2;
                x83 x83Var = (x83) obj;
                RemoteInput remoteInput = a75Var.c;
                if (remoteInput == null || !remoteInput.getAllowFreeFormInput()) {
                    PendingIntent pendingIntent = a75Var.b;
                    if (pendingIntent != null) {
                        e69.i(pendingIntent, context);
                    }
                    if (this.W) {
                        x83Var.c();
                    }
                } else {
                    this.V.n(a75Var);
                }
                return mm7.a;
        }
    }

    public /* synthetic */ qt4(a75 a75Var, z83 z83Var, Context context, boolean z, x83 x83Var) {
        this.X = a75Var;
        this.V = z83Var;
        this.Y = context;
        this.W = z;
        this.Z = x83Var;
    }
}
