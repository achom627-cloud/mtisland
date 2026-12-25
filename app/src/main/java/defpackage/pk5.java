package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pk5 extends tk5 {
    public qk5 a0;

    @Override // defpackage.tk5, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof dx5) {
            return super.containsKey((dx5) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof hr7) {
            return super.containsValue((hr7) obj);
        }
        return false;
    }

    @Override // defpackage.tk5
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final qk5 b() {
        ui7 ui7Var = this.W;
        qk5 qk5Var = this.a0;
        if (ui7Var != qk5Var.U) {
            this.V = new sv4(19);
            qk5Var = new qk5(this.W, this.Z);
        }
        this.a0 = qk5Var;
        return qk5Var;
    }

    @Override // defpackage.tk5, java.util.AbstractMap, java.util.Map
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

    @Override // defpackage.tk5, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof dx5) {
            return (hr7) super.remove((dx5) obj);
        }
        return null;
    }
}
