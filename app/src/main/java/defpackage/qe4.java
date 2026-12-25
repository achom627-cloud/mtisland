package defpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qe4 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ ic1 V;

    public /* synthetic */ qe4(ic1 ic1Var, int i) {
        this.U = i;
        this.V = ic1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        final ic1 ic1Var = this.V;
        switch (i) {
            case 0:
                re4 re4Var = (re4) ic1Var.X;
                if (re4Var != null) {
                    ((ox4) ic1Var.V).e(re4Var);
                }
                break;
            default:
                if (((re4) ic1Var.X) == null) {
                    ic1Var.X = new k95() { // from class: re4
                        @Override // defpackage.k95
                        public final void a(Object obj) {
                            HashMap map;
                            ic1 ic1Var2 = ic1Var;
                            se4 se4Var = (se4) obj;
                            synchronized (((HashMap) ic1Var2.W)) {
                                map = new HashMap((HashMap) ic1Var2.W);
                            }
                            for (Map.Entry entry : map.entrySet()) {
                                ((Executor) entry.getValue()).execute(new kd(23, entry, se4Var));
                            }
                        }
                    };
                }
                ((ox4) ic1Var.V).d((re4) ic1Var.X);
                break;
        }
    }
}
