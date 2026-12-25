package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gu3 implements eu3 {
    public final /* synthetic */ int U;
    public final ArrayList V;
    public final Object W;

    public gu3() {
        this.U = 0;
        this.W = new Object();
        this.V = new ArrayList();
    }

    public void a(Object obj, String str) {
        int length = str.length();
        String strValueOf = String.valueOf(obj);
        this.V.add(kq5.r(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
    }

    @Override // defpackage.eu3
    public void d() {
        synchronized (this.W) {
            try {
                ArrayList arrayList = this.V;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    fu3 fu3Var = (fu3) obj;
                    fu3Var.c.m(fu3Var.a, null);
                    fu3Var.b.a();
                }
                this.V.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.eu3
    public void e(db2 db2Var) {
        synchronized (this.W) {
            ArrayList arrayList = this.V;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fu3 fu3Var = (fu3) obj;
                fu3Var.getClass();
                if (oz3.d(fu3Var.b, db2Var)) {
                    db2Var.a();
                }
            }
        }
    }

    @Override // defpackage.eu3
    public void i(int i, db2 db2Var, ci0 ci0Var) {
        db2Var.getClass();
        synchronized (this.W) {
            this.V.add(new fu3(i, db2Var, ci0Var));
        }
    }

    public String toString() {
        switch (this.U) {
            case 1:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.W.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = this.V;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ gu3(Object obj) {
        this.U = 1;
        this.W = obj;
        this.V = new ArrayList();
    }
}
