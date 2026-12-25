package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ct extends l0 implements RandomAccess {
    public final /* synthetic */ int[] U;

    public ct(int[] iArr) {
        this.U = iArr;
    }

    @Override // defpackage.y
    public final int b() {
        return this.U.length;
    }

    @Override // defpackage.y, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return bt.e(this.U, ((Number) obj).intValue());
    }

    @Override // java.util.List
    public final Object get(int i) {
        return Integer.valueOf(this.U[i]);
    }

    @Override // defpackage.l0, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        return bt.B(this.U, ((Number) obj).intValue());
    }

    @Override // defpackage.y, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.U.length == 0;
    }

    @Override // defpackage.l0, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Number) obj).intValue();
            int[] iArr = this.U;
            int length = iArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (iIntValue == iArr[length]) {
                        return length;
                    }
                    if (i >= 0) {
                        length = i;
                    }
                }
            }
        }
        return -1;
    }
}
