package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ey4 extends sw5 implements n34, o34 {
    public ey4(Class cls, String str, String str2, int i) {
        super(de0.U, cls, str, str2, i);
    }

    @Override // defpackage.ee0
    public final f34 b() {
        m26.a.getClass();
        return this;
    }

    @Override // defpackage.n34
    public Object get(Object obj) {
        m();
        throw null;
    }

    @Override // defpackage.n34
    public final void m() {
        if (this.a0) {
            b66.o("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return;
        }
        f34 f34VarI = i();
        if (f34VarI == this) {
            throw new w44("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((ey4) ((o34) f34VarI)).m();
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        return get(obj);
    }
}
