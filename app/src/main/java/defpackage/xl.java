package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xl implements x00 {
    public float U;
    public final Object V;
    public Object W;
    public Object X;

    public xl(zz0 zz0Var, ed0 ed0Var, an0 an0Var, float f) {
        zz0Var.getClass();
        ed0Var.getClass();
        an0Var.getClass();
        this.V = zz0Var;
        this.W = ed0Var;
        this.X = an0Var;
        this.U = f;
    }

    @Override // defpackage.x00
    public float a() {
        List list = (List) this.V;
        return ((l44) list.get(list.size() - 1)).a();
    }

    @Override // defpackage.x00
    public boolean b(float f) {
        l44 l44Var = (l44) this.X;
        l44 l44Var2 = (l44) this.W;
        if (l44Var == l44Var2 && this.U == f) {
            return true;
        }
        this.X = l44Var2;
        this.U = f;
        return false;
    }

    @Override // defpackage.x00
    public float c() {
        return ((l44) ((List) this.V).get(0)).b();
    }

    @Override // defpackage.x00
    public l44 d() {
        return (l44) this.W;
    }

    @Override // defpackage.x00
    public boolean e(float f) {
        l44 l44Var = (l44) this.W;
        if (f >= l44Var.b() && f < l44Var.a()) {
            return !((l44) this.W).c();
        }
        this.W = f(f);
        return true;
    }

    public l44 f(float f) {
        List list = (List) this.V;
        l44 l44Var = (l44) list.get(list.size() - 1);
        if (f >= l44Var.b()) {
            return l44Var;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            l44 l44Var2 = (l44) list.get(size);
            if (((l44) this.W) != l44Var2 && f >= l44Var2.b() && f < l44Var2.a()) {
                return l44Var2;
            }
        }
        return (l44) list.get(0);
    }

    @Override // defpackage.x00
    public boolean isEmpty() {
        return false;
    }

    public /* synthetic */ xl(zz0 zz0Var, ed0 ed0Var, an0 an0Var) {
        this(zz0Var, ed0Var, an0Var, 0.0f);
    }

    public xl(List list) {
        this.X = null;
        this.U = -1.0f;
        this.V = list;
        this.W = f(0.0f);
    }
}
