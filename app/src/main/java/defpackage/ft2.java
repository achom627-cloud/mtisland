package defpackage;

import java.io.Serializable;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ft2 extends l0 implements et2, RandomAccess, Serializable {
    public final Enum[] U;

    public ft2(Enum[] enumArr) {
        this.U = enumArr;
    }

    @Override // defpackage.y
    public final int b() {
        return this.U.length;
    }

    @Override // defpackage.y, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r2 = (Enum) obj;
        return ((Enum) bt.A(r2.ordinal(), this.U)) == r2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.U;
        int length = enumArr.length;
        if (i >= 0 && i < length) {
            return enumArr[i];
        }
        ev2.j(hi0.i(i, length, "index: ", ", size: "));
        return null;
    }

    @Override // defpackage.l0, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) bt.A(iOrdinal, this.U)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // defpackage.l0, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) bt.A(iOrdinal, this.U)) == r3) {
            return iOrdinal;
        }
        return -1;
    }
}
