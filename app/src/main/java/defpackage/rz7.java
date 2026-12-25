package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rz7 implements cc4 {
    public final /* synthetic */ lc0 U;
    public final /* synthetic */ fi V;
    public final /* synthetic */ s16 W;
    public final /* synthetic */ j26 X;

    public rz7(lc0 lc0Var, fi fiVar, s16 s16Var, j26 j26Var) {
        this.U = lc0Var;
        this.V = fiVar;
        this.W = s16Var;
        this.X = j26Var;
    }

    @Override // defpackage.cc4
    public final void r(fc4 fc4Var, rb4 rb4Var) {
        boolean z;
        ul0 ul0VarY = null;
        switch (qz7.a[rb4Var.ordinal()]) {
            case 1:
                t7a.e(this.U, null, jr1.X, new fp7(this.X, this.W, fc4Var, this, null, 2), 1);
                return;
            case 2:
                fi fiVar = this.V;
                if (fiVar != null) {
                    j30 j30Var = (j30) fiVar.W;
                    synchronized (j30Var.c) {
                        try {
                            synchronized (j30Var.c) {
                                z = j30Var.b;
                            }
                            if (!z) {
                                ArrayList arrayList = (ArrayList) j30Var.e;
                                j30Var.e = (ArrayList) j30Var.d;
                                j30Var.d = arrayList;
                                j30Var.b = true;
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    ((rp1) arrayList.get(i)).j(mm7.a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                s16 s16Var = this.W;
                synchronized (s16Var.c) {
                    if (s16Var.t) {
                        s16Var.t = false;
                        ul0VarY = s16Var.y();
                    }
                    break;
                }
                if (ul0VarY != null) {
                    ((wl0) ul0VarY).j(mm7.a);
                    return;
                }
                return;
            case 3:
                s16 s16Var2 = this.W;
                synchronized (s16Var2.c) {
                    s16Var2.t = true;
                }
                return;
            case 4:
                this.W.x();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                ev2.m();
                return;
        }
    }
}
