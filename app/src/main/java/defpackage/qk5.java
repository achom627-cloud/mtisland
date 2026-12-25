package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qk5 extends rk5 implements ml1 {
    public static final qk5 X = new qk5(ui7.e, 0);

    @Override // defpackage.rk5
    public final tk5 a() {
        pk5 pk5Var = new pk5(this);
        pk5Var.a0 = this;
        return pk5Var;
    }

    @Override // defpackage.rk5
    public final tk5 b() {
        pk5 pk5Var = new pk5(this);
        pk5Var.a0 = this;
        return pk5Var;
    }

    @Override // defpackage.rk5, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof dx5) {
            return super.containsKey((dx5) obj);
        }
        return false;
    }

    @Override // defpackage.rk5, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof hr7) {
            return super.containsValue((hr7) obj);
        }
        return false;
    }

    public final qk5 d(dx5 dx5Var, hr7 hr7Var) {
        ts8 ts8VarU = this.U.u(dx5Var.hashCode(), dx5Var, hr7Var, 0);
        return ts8VarU == null ? this : new qk5((ui7) ts8VarU.c, this.V + ts8VarU.b);
    }

    @Override // defpackage.rk5, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof dx5) {
            return (hr7) super.get((dx5) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof dx5) ? obj2 : (hr7) super.getOrDefault((dx5) obj, (hr7) obj2);
    }
}
