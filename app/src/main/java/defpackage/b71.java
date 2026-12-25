package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b71 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ j26 a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ z83 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b71(j26 j26Var, String str, z83 z83Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = j26Var;
        this.b0 = str;
        this.c0 = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((b71) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((b71) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((b71) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                b71 b71Var = new b71(this.a0, this.b0, this.c0, rp1Var, 0);
                b71Var.Z = obj;
                return b71Var;
            case 1:
                b71 b71Var2 = new b71(this.a0, this.b0, this.c0, rp1Var, 1);
                b71Var2.Z = obj;
                return b71Var2;
            default:
                b71 b71Var3 = new b71(this.a0, this.b0, this.c0, rp1Var, 2);
                b71Var3.Z = obj;
                return b71Var3;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.c0;
        String str = this.b0;
        j26 j26Var = this.a0;
        gr1 gr1Var = (gr1) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                if (!((String) ((oy4) j26Var.U).getValue()).equals(str)) {
                    ((oy4) j26Var.U).setValue(str);
                }
                pz9.p(new g23(pz9.i(pz9.h(a5a.o(new rz(2, j26Var)), 500L)), new sz(z83Var, (rp1) null, 1), 3), gr1Var);
                break;
            case 1:
                fy9.e(obj);
                if (!((String) ((oy4) j26Var.U).getValue()).equals(str)) {
                    ((oy4) j26Var.U).setValue(str);
                }
                pz9.p(new g23(pz9.i(pz9.h(a5a.o(new rz(3, j26Var)), 500L)), new sz(z83Var, (rp1) null, 2), 3), gr1Var);
                break;
            default:
                fy9.e(obj);
                if (!((String) ((oy4) j26Var.U).getValue()).equals(str)) {
                    ((oy4) j26Var.U).setValue(str);
                }
                pz9.p(new g23(pz9.i(pz9.h(a5a.o(new rz(4, j26Var)), 500L)), new sz(z83Var, (rp1) null, 3), 3), gr1Var);
                break;
        }
        return mm7Var;
    }
}
