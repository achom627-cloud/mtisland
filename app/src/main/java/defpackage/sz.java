package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sz extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ z83 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sz(rp1 rp1Var, z83 z83Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((sz) v((rp1) obj2, (String) obj)).x(mm7Var);
                return mm7Var;
            case 1:
                ((sz) v((rp1) obj2, (String) obj)).x(mm7Var);
                return mm7Var;
            case 2:
                ((sz) v((rp1) obj2, (String) obj)).x(mm7Var);
                return mm7Var;
            case 3:
                ((sz) v((rp1) obj2, (String) obj)).x(mm7Var);
                return mm7Var;
            case 4:
                return ((sz) v((rp1) obj2, (si5) obj)).x(mm7Var);
            case 5:
                return ((sz) v((rp1) obj2, (si5) obj)).x(mm7Var);
            default:
                ((sz) v((rp1) obj2, (String) obj)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        z83 z83Var = this.a0;
        switch (i) {
            case 0:
                sz szVar = new sz(z83Var, rp1Var, 0);
                szVar.Z = obj;
                return szVar;
            case 1:
                sz szVar2 = new sz(z83Var, rp1Var, 1);
                szVar2.Z = obj;
                return szVar2;
            case 2:
                sz szVar3 = new sz(z83Var, rp1Var, 2);
                szVar3.Z = obj;
                return szVar3;
            case 3:
                sz szVar4 = new sz(z83Var, rp1Var, 3);
                szVar4.Z = obj;
                return szVar4;
            case 4:
                sz szVar5 = new sz(rp1Var, z83Var, 4);
                szVar5.Z = obj;
                return szVar5;
            case 5:
                sz szVar6 = new sz(rp1Var, z83Var, 5);
                szVar6.Z = obj;
                return szVar6;
            default:
                sz szVar7 = new sz(z83Var, rp1Var, 6);
                szVar7.Z = obj;
                return szVar7;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.a0;
        switch (i) {
            case 0:
                String str = (String) this.Z;
                fy9.e(obj);
                z83Var.n(str);
                return mm7Var;
            case 1:
                String str2 = (String) this.Z;
                fy9.e(obj);
                z83Var.n(str2);
                return mm7Var;
            case 2:
                String str3 = (String) this.Z;
                fy9.e(obj);
                z83Var.n(str3);
                return mm7Var;
            case 3:
                String str4 = (String) this.Z;
                fy9.e(obj);
                z83Var.n(str4);
                return mm7Var;
            case 4:
                fy9.e(obj);
                si5 si5Var = (si5) this.Z;
                si5Var.getClass();
                return z83Var.n(si5Var.c());
            case 5:
                fy9.e(obj);
                si5 si5Var2 = (si5) this.Z;
                si5Var2.getClass();
                return z83Var.n(si5Var2.c());
            default:
                String str5 = (String) this.Z;
                fy9.e(obj);
                z83Var.n(str5);
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sz(z83 z83Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = z83Var;
    }
}
