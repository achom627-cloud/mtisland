package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mf8 extends q28 implements ug8 {
    public final int i(int i, String str, String str2) {
        Parcel parcelG = g();
        parcelG.writeInt(i);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        Parcel parcelH = h(parcelG, 1);
        int i2 = parcelH.readInt();
        parcelH.recycle();
        return i2;
    }

    public final int j(int i, String str, String str2, Bundle bundle) {
        Parcel parcelG = g();
        parcelG.writeInt(i);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        int i2 = tj8.a;
        parcelG.writeInt(1);
        bundle.writeToParcel(parcelG, 0);
        Parcel parcelH = h(parcelG, 10);
        int i3 = parcelH.readInt();
        parcelH.recycle();
        return i3;
    }

    public final Bundle k(String str, String str2, Bundle bundle) {
        Parcel parcelG = g();
        parcelG.writeInt(9);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        int i = tj8.a;
        parcelG.writeInt(1);
        bundle.writeToParcel(parcelG, 0);
        Parcel parcelH = h(parcelG, 902);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) tj8.a(parcelH);
        parcelH.recycle();
        return bundle2;
    }

    public final Bundle l(String str, String str2, Bundle bundle) {
        Parcel parcelG = g();
        parcelG.writeInt(9);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        int i = tj8.a;
        parcelG.writeInt(1);
        bundle.writeToParcel(parcelG, 0);
        Parcel parcelH = h(parcelG, 12);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) tj8.a(parcelH);
        parcelH.recycle();
        return bundle2;
    }

    public final Bundle m(String str, String str2, String str3) {
        Parcel parcelG = g();
        parcelG.writeInt(3);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        parcelG.writeString(null);
        Parcel parcelH = h(parcelG, 3);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) tj8.a(parcelH);
        parcelH.recycle();
        return bundle;
    }

    public final Bundle n(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelG = g();
        parcelG.writeInt(i);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        parcelG.writeString(null);
        int i2 = tj8.a;
        parcelG.writeInt(1);
        bundle.writeToParcel(parcelG, 0);
        Parcel parcelH = h(parcelG, 8);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) tj8.a(parcelH);
        parcelH.recycle();
        return bundle2;
    }

    public final Bundle o(String str, String str2, String str3) {
        Parcel parcelG = g();
        parcelG.writeInt(3);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        Parcel parcelH = h(parcelG, 4);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) tj8.a(parcelH);
        parcelH.recycle();
        return bundle;
    }

    public final Bundle p(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelG = g();
        parcelG.writeInt(i);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        int i2 = tj8.a;
        parcelG.writeInt(1);
        bundle.writeToParcel(parcelG, 0);
        Parcel parcelH = h(parcelG, 11);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) tj8.a(parcelH);
        parcelH.recycle();
        return bundle2;
    }

    public final Bundle q(int i, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelG = g();
        parcelG.writeInt(i);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        int i2 = tj8.a;
        parcelG.writeInt(1);
        bundle.writeToParcel(parcelG, 0);
        parcelG.writeInt(1);
        bundle2.writeToParcel(parcelG, 0);
        Parcel parcelH = h(parcelG, 901);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle3 = (Bundle) tj8.a(parcelH);
        parcelH.recycle();
        return bundle3;
    }

    public final void r(String str, Bundle bundle, jr8 jr8Var) {
        Parcel parcelG = g();
        parcelG.writeInt(25);
        parcelG.writeString(str);
        int i = tj8.a;
        parcelG.writeInt(1);
        bundle.writeToParcel(parcelG, 0);
        parcelG.writeStrongBinder(jr8Var);
        try {
            this.e.transact(2101, parcelG, null, 1);
        } finally {
            parcelG.recycle();
        }
    }
}
