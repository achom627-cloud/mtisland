package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w04 extends rf4 implements mf2, hu3 {
    public f14 a0;

    @Override // defpackage.mf2
    public final void a() {
        q().p0(this);
    }

    public t04 getParent() {
        return q();
    }

    @Override // defpackage.hu3
    public final boolean h() {
        return true;
    }

    @Override // defpackage.hu3
    public final b45 i() {
        return null;
    }

    public final f14 q() {
        f14 f14Var = this.a0;
        if (f14Var != null) {
            return f14Var;
        }
        oz3.i("job");
        throw null;
    }

    public abstract boolean r();

    public abstract void s(Throwable th);

    @Override // defpackage.rf4
    public final String toString() {
        return getClass().getSimpleName() + '@' + o82.c(this) + "[job@" + o82.c(q()) + ']';
    }
}
