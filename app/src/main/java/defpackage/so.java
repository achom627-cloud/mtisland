package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class so extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ so(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((x1) obj).p();
                break;
            case 1:
                ((x83) obj).c();
                break;
            case 2:
                context.getClass();
                intent.getClass();
                cv5 cv5Var = (cv5) obj;
                boolean z = true;
                int intExtra = intent.getIntExtra("status", 1);
                if (intExtra != 2 && intExtra != 5) {
                    z = false;
                }
                cv5Var.c(Boolean.valueOf(z));
                break;
            case 3:
                gi5 gi5Var = (gi5) obj;
                context.getClass();
                intent.getClass();
                int intExtra2 = intent.getIntExtra("level", -1);
                int intExtra3 = intent.getIntExtra("scale", -1);
                if (intExtra2 >= 0 && intExtra3 > 0 && gi5Var.a() != (i = (int) ((intExtra2 * 100.0f) / intExtra3))) {
                    gi5Var.i(i);
                    break;
                }
                break;
            default:
                eg8 eg8Var = (eg8) obj;
                Objects.requireNonNull(eg8Var);
                ag8 ag8Var = new ag8(eg8Var, 3);
                we8 we8Var = eg8Var.g;
                we8Var.b(ag8Var);
                eg8Var.e.execute(new rc(19, we8Var));
                break;
        }
    }
}
