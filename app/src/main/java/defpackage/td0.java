package defpackage;

import android.content.Context;
import android.os.Build;
import com.pryshedko.mtisland.CallPermissionActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class td0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ Context W;

    public /* synthetic */ td0(oy4 oy4Var, Context context, int i) {
        this.U = i;
        this.V = oy4Var;
        this.W = context;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Context context = this.W;
        oy4 oy4Var = this.V;
        switch (i) {
            case 0:
                int i2 = CallPermissionActivity.z0;
                oy4Var.setValue(Boolean.valueOf(aa9.c(context)));
                break;
            case 1:
                oy4Var.setValue(Boolean.valueOf(xq7.F(context)));
                break;
            case 2:
                context.getClass();
                oy4Var.setValue(Boolean.valueOf(jz9.a(context, "android.permission.BLUETOOTH_CONNECT") == 0));
                break;
            case 3:
                oy4Var.setValue(Boolean.valueOf(xq7.F(context)));
                break;
            case 4:
                oy4Var.setValue(Boolean.FALSE);
                aa9.b(context);
                break;
            case 5:
                if (!y27.n(Build.MANUFACTURER, "samsung", true)) {
                    aa9.b(context);
                } else {
                    oy4Var.setValue(Boolean.TRUE);
                }
                break;
            default:
                oy4Var.setValue(Boolean.valueOf(xq7.F(context)));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ td0(Context context, oy4 oy4Var, int i) {
        this.U = i;
        this.W = context;
        this.V = oy4Var;
    }
}
