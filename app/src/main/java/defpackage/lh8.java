package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lh8 extends xh8 {
    public final /* synthetic */ int V = 2;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh8(uu4 uu4Var) {
        super(((mh8) uu4Var.X).e);
        this.W = uu4Var;
    }

    @Override // defpackage.xh8
    public final void a() {
        List list;
        switch (this.V) {
            case 0:
                uu4 uu4Var = (uu4) this.W;
                int i = ko8.a;
                if (((pe8) uu4Var.W) == null) {
                    try {
                        ((ra8) uu4Var.V).d();
                        return;
                    } catch (Throwable th) {
                        pe8 pe8VarE = pe8.f.d(th).e("Failed to call onReady.");
                        uu4Var.W = pe8VarE;
                        ((mh8) uu4Var.X).i.v(pe8VarE);
                        return;
                    }
                }
                return;
            case 1:
                ((mk8) this.W).k();
                return;
            default:
                ci8 ci8Var = (ci8) this.W;
                ci8Var.getClass();
                List arrayList = new ArrayList();
                while (true) {
                    synchronized (ci8Var) {
                        try {
                            if (ci8Var.e.isEmpty()) {
                                ci8Var.e = null;
                                ci8Var.c = true;
                                return;
                            } else {
                                list = ci8Var.e;
                                ci8Var.e = arrayList;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    list.clear();
                    arrayList = list;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh8(mk8 mk8Var, lb8 lb8Var) {
        super(lb8Var);
        Objects.requireNonNull(mk8Var);
        this.W = mk8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh8(mk8 mk8Var, ci8 ci8Var) {
        super(mk8Var.d);
        this.W = ci8Var;
    }
}
