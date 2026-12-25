package defpackage;

import android.os.IBinder;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ar6 implements IBinder.DeathRecipient {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ar6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                br6 br6Var = (br6) obj;
                br6Var.U = null;
                Log.v("ShizukuRemoteProcess", "remote process is dead");
                br6.X.remove(br6Var);
                break;
            default:
                cr6 cr6Var = (cr6) obj;
                if (!cr6Var.f) {
                    cr6Var.f = true;
                    cr6.g.post(new b0(27, cr6Var));
                    break;
                }
                break;
        }
    }
}
