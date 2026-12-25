package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o38 extends d1 {
    public static final Parcelable.Creator<o38> CREATOR = new u28(3);
    public final List U;
    public final String V;

    public o38(String str, ArrayList arrayList) {
        this.U = arrayList;
        this.V = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        List<String> list = this.U;
        if (list != null) {
            int iM2 = lz9.m(parcel, 1);
            parcel.writeStringList(list);
            lz9.n(parcel, iM2);
        }
        lz9.h(parcel, 2, this.V);
        lz9.n(parcel, iM);
    }
}
