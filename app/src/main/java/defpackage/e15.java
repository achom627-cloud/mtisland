package defpackage;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class e15 extends f15 {
    public final Class k;

    public e15(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            e83.g(cls, " does not implement Serializable.");
            throw null;
        }
        if (cls.isEnum()) {
            e83.g(cls, " is an Enum. You should use EnumType instead.");
            throw null;
        }
        this.k = cls;
    }

    @Override // defpackage.f15
    public final Object a(String str, Bundle bundle) {
        bundle.getClass();
        return (Serializable) bundle.get(str);
    }

    @Override // defpackage.f15
    public String b() {
        return this.k.getName();
    }

    @Override // defpackage.f15
    public final void e(Bundle bundle, String str, Object obj) {
        Serializable serializable = (Serializable) obj;
        str.getClass();
        serializable.getClass();
        this.k.cast(serializable);
        bundle.putSerializable(str, serializable);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e15)) {
            return false;
        }
        return oz3.d(this.k, ((e15) obj).k);
    }

    @Override // defpackage.f15
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Serializable d(String str) {
        throw new UnsupportedOperationException("Serializables don't support default values.");
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public e15(int i, Class cls) {
        super(false);
        if (Serializable.class.isAssignableFrom(cls)) {
            this.k = cls;
        } else {
            e83.g(cls, " does not implement Serializable.");
            throw null;
        }
    }
}
