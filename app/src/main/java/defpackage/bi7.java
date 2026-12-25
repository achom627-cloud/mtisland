package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface bi7 {
    default boolean b(Enum r2, Enum r3) {
        return r2.equals(c()) && r3.equals(d());
    }

    Object c();

    Object d();
}
