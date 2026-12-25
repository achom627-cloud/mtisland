package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mi1 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ui1 V;

    public /* synthetic */ mi1(ui1 ui1Var, int i) {
        this.U = i;
        this.V = ui1Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        int i2 = 0;
        ui1 ui1Var = this.V;
        switch (i) {
            case 0:
                ui1Var.reportFullyDrawn();
                return mm7.a;
            case 1:
                return new w83(ui1Var.Z, new mi1(ui1Var, i2));
            case 2:
                le2 le2Var = new le2();
                ui1Var.a().g(le2Var);
                return le2Var;
            case 3:
                return new bb6(ui1Var.getApplication(), ui1Var, ui1Var.getIntent() != null ? ui1Var.getIntent().getExtras() : null);
            default:
                eb5 eb5Var = new eb5(new li1(ui1Var, 0));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (oz3.d(Looper.myLooper(), Looper.getMainLooper())) {
                        ui1Var.U.a(new ni1(i2, eb5Var, ui1Var));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new kd(12, ui1Var, eb5Var));
                    }
                }
                return eb5Var;
        }
    }
}
