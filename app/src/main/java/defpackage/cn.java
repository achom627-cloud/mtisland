package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cn extends d1 {
    public static final Parcelable.Creator<cn> CREATOR = new u28(1);
    public final List U;
    public final boolean V;
    public final String W;
    public final String X;

    public cn(ArrayList arrayList, boolean z, String str, String str2) {
        ni9.e(arrayList);
        this.U = arrayList;
        this.V = z;
        this.W = str;
        this.X = str2;
    }

    public static cn a(List list, boolean z) {
        TreeSet treeSet = new TreeSet(e53.g);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((od5) it.next()).g());
        }
        return new cn(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof cn)) {
            return false;
        }
        cn cnVar = (cn) obj;
        return this.V == cnVar.V && u69.c(this.U, cnVar.U) && u69.c(this.W, cnVar.W) && u69.c(this.X, cnVar.X);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.V), this.U, this.W, this.X});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.k(parcel, 1, this.U);
        lz9.l(parcel, 2, 4);
        parcel.writeInt(this.V ? 1 : 0);
        lz9.h(parcel, 3, this.W);
        lz9.h(parcel, 4, this.X);
        lz9.n(parcel, iM);
    }
}
