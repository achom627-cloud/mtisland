package defpackage;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b15 extends f15 {
    public final Class k;

    public b15(Class cls) {
        super(true);
        if (!Parcelable.class.isAssignableFrom(cls)) {
            e83.g(cls, " does not implement Parcelable.");
            throw null;
        }
        try {
            this.k = Class.forName("[L" + cls.getName() + ';');
        } catch (ClassNotFoundException e) {
            e83.r(e);
            throw null;
        }
    }

    @Override // defpackage.f15
    public final Object a(String str, Bundle bundle) {
        bundle.getClass();
        return (Parcelable[]) bundle.get(str);
    }

    @Override // defpackage.f15
    public final String b() {
        return this.k.getName();
    }

    @Override // defpackage.f15
    public final Object d(String str) {
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    @Override // defpackage.f15
    public final void e(Bundle bundle, String str, Object obj) {
        Parcelable[] parcelableArr = (Parcelable[]) obj;
        str.getClass();
        this.k.cast(parcelableArr);
        bundle.putParcelableArray(str, parcelableArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !b15.class.equals(obj.getClass())) {
            return false;
        }
        return oz3.d(this.k, ((b15) obj).k);
    }

    @Override // defpackage.f15
    public final boolean f(Object obj, Object obj2) {
        return bt.h((Parcelable[]) obj, (Parcelable[]) obj2);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
