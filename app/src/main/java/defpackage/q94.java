package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q94 implements xe6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xe6 b;
    public final /* synthetic */ lf6 c;

    public /* synthetic */ q94(xe6 xe6Var, lf6 lf6Var, int i) {
        this.a = i;
        this.c = lf6Var;
        this.b = xe6Var;
    }

    @Override // defpackage.xe6
    public final float a(float f) {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.a(f);
    }

    public final int b(int i) {
        Object obj;
        int i2 = this.a;
        lf6 lf6Var = this.c;
        switch (i2) {
            case 0:
                v94 v94Var = (v94) lf6Var;
                o94 o94VarJ = v94Var.j();
                if (o94VarJ.l.isEmpty()) {
                    return 0;
                }
                int iH = v94Var.h();
                if (i > e() || iH > i) {
                    return ((i - v94Var.h()) * m9a.g(o94VarJ)) - v94Var.i();
                }
                List list = o94VarJ.l;
                int size = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        obj = list.get(i3);
                        if (((p94) obj).a != i) {
                            i3++;
                        }
                    } else {
                        obj = null;
                    }
                }
                p94 p94Var = (p94) obj;
                if (p94Var != null) {
                    return p94Var.o;
                }
                return 0;
            default:
                ug5 ug5Var = (ug5) lf6Var;
                return (int) (xu9.d(l89.c(ug5Var) + ((long) ln4.i(((ug5Var.o() * (i - ug5Var.k())) - (((fi5) ug5Var.d.Y).i() * ug5Var.o())) + 0.0f)), ug5Var.h, ug5Var.g) - l89.c(ug5Var));
        }
    }

    public final int c() {
        int i = this.a;
        lf6 lf6Var = this.c;
        switch (i) {
            case 0:
                return ((v94) lf6Var).h();
            default:
                return ((ug5) lf6Var).e;
        }
    }

    public final int d() {
        int i = this.a;
        lf6 lf6Var = this.c;
        switch (i) {
            case 0:
                return ((v94) lf6Var).i();
            default:
                return ((ug5) lf6Var).f;
        }
    }

    public final int e() {
        int i = this.a;
        lf6 lf6Var = this.c;
        switch (i) {
            case 0:
                p94 p94Var = (p94) df1.Q(((v94) lf6Var).j().l);
                if (p94Var != null) {
                    return p94Var.a;
                }
                return 0;
            default:
                return ((wn4) df1.P(((ug5) lf6Var).l().a)).a;
        }
    }

    public final void f(int i, int i2) {
        int i3 = this.a;
        lf6 lf6Var = this.c;
        switch (i3) {
            case 0:
                ((v94) lf6Var).m(i, i2, true);
                break;
            default:
                ug5 ug5Var = (ug5) lf6Var;
                float fO = ug5Var.o();
                ug5Var.t(i, fO != 0.0f ? i2 / fO : 0.0f, true);
                break;
        }
    }
}
