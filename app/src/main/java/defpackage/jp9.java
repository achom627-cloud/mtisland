package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.Image;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jp9 implements rk9 {
    public static final vu8 h;
    public boolean a;
    public boolean b;
    public boolean c;
    public final Context d;
    public final e00 e;
    public final v6a f;
    public p9a g;

    static {
        ns8 ns8Var = us8.V;
        Object[] objArr = {"com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite"};
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                b66.d(kq5.n("at index ", i));
                return;
            }
        }
        h = new vu8(2, objArr);
    }

    public jp9(Context context, e00 e00Var, v6a v6aVar) {
        this.d = context;
        this.e = e00Var;
        this.f = v6aVar;
    }

    @Override // defpackage.rk9
    public final boolean a() throws it4 {
        boolean z;
        if (this.g != null) {
            return this.b;
        }
        Context context = this.d;
        int iA = gm2.a(context, "com.google.mlkit.dynamite.barcode");
        v6a v6aVar = this.f;
        if (iA > 0) {
            this.b = true;
            try {
                this.g = c(gm2.c, "com.google.mlkit.dynamite.barcode", "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e) {
                throw new it4("Failed to create thick barcode scanner.", e);
            } catch (cm2 e2) {
                throw new it4("Failed to load the bundled barcode module.", e2);
            }
        } else {
            this.b = false;
            my2[] my2VarArr = pd5.a;
            cf3.b.getClass();
            int iA2 = cf3.a(context);
            vu8 vu8Var = h;
            if (iA2 >= 221500000) {
                try {
                    w5a w5aVarA = new v38(context, v38.j, rm.a, af3.b).a(new op9(pd5.b(pd5.d, vu8Var), 0));
                    g68 g68Var = g68.g0;
                    w5aVarA.getClass();
                    w5aVarA.a(q87.a, g68Var);
                    z = ((ru4) u8a.a(w5aVarA)).U;
                } catch (InterruptedException | ExecutionException e3) {
                    Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e3);
                    z = false;
                }
            } else {
                try {
                    ns8 ns8VarListIterator = vu8Var.listIterator(0);
                    while (ns8VarListIterator.hasNext()) {
                        gm2.c(context, gm2.b, (String) ns8VarListIterator.next());
                    }
                    z = true;
                } catch (cm2 unused) {
                    z = false;
                }
            }
            if (!z) {
                if (!this.c) {
                    Object[] objArr = {"barcode", "tflite_dynamite"};
                    for (int i = 0; i < 2; i++) {
                        if (objArr[i] == null) {
                            b66.d(kq5.n("at index ", i));
                            return false;
                        }
                    }
                    pd5.a(context, new vu8(2, objArr));
                    this.c = true;
                }
                qm8.b(v6aVar, aw9.X);
                throw new it4("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.g = c(gm2.b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | cm2 e4) {
                qm8.b(v6aVar, aw9.Y);
                throw new it4("Failed to create thin barcode scanner.", e4);
            }
        }
        qm8.b(v6aVar, aw9.V);
        return this.b;
    }

    @Override // defpackage.rk9
    public final ArrayList b(ew3 ew3Var) throws it4 {
        e95 e95Var;
        if (this.g == null) {
            a();
        }
        p9a p9aVar = this.g;
        ni9.e(p9aVar);
        if (!this.a) {
            try {
                p9aVar.f(p9aVar.d(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new it4("Failed to init barcode scanner.", e);
            }
        }
        int rowStride = ew3Var.c;
        int i = 0;
        if (ew3Var.f == 35) {
            Image.Plane[] planeArrA = ew3Var.a();
            ni9.e(planeArrA);
            rowStride = planeArrA[0].getRowStride();
        }
        int i2 = ew3Var.f;
        int i3 = ew3Var.d;
        int iA = v19.a(ew3Var.e);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i4 = ew3Var.f;
        if (i4 != -1) {
            if (i4 != 17) {
                if (i4 == 35) {
                    e95Var = new e95(ew3Var.b != null ? (Image) ew3Var.b.V : null);
                } else if (i4 != 842094169) {
                    throw new it4(kq5.n("Unsupported image format: ", ew3Var.f), 3);
                }
            }
            ni9.e(null);
            throw null;
        }
        Bitmap bitmap = ew3Var.a;
        ni9.e(bitmap);
        e95Var = new e95(bitmap);
        try {
            Parcel parcelD = p9aVar.d();
            int i5 = tq8.a;
            parcelD.writeStrongBinder(e95Var);
            parcelD.writeInt(1);
            int iM = lz9.m(parcelD, 20293);
            lz9.l(parcelD, 1, 4);
            parcelD.writeInt(i2);
            lz9.l(parcelD, 2, 4);
            parcelD.writeInt(rowStride);
            lz9.l(parcelD, 3, 4);
            parcelD.writeInt(i3);
            lz9.l(parcelD, 4, 4);
            parcelD.writeInt(iA);
            lz9.l(parcelD, 5, 8);
            parcelD.writeLong(jElapsedRealtime);
            lz9.n(parcelD, iM);
            Parcel parcelE = p9aVar.e(parcelD, 3);
            ArrayList arrayListCreateTypedArrayList = parcelE.createTypedArrayList(e9a.CREATOR);
            parcelE.recycle();
            ArrayList arrayList = new ArrayList();
            int size = arrayListCreateTypedArrayList.size();
            while (i < size) {
                Object obj = arrayListCreateTypedArrayList.get(i);
                i++;
                arrayList.add(new jz(new th7(15, (e9a) obj)));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new it4("Failed to run barcode scanner.", e2);
        }
    }

    public final p9a c(fm2 fm2Var, String str, String str2) {
        IInterface r9aVar;
        Context context = this.d;
        IBinder iBinderB = gm2.c(context, fm2Var, str).b(str2);
        int i = t9a.e;
        p9a p9aVar = null;
        if (iBinderB == null) {
            r9aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
            r9aVar = iInterfaceQueryLocalInterface instanceof v9a ? (v9a) iInterfaceQueryLocalInterface : new r9a(iBinderB, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator", 2);
        }
        e95 e95Var = new e95(context);
        int i2 = this.e.a;
        r9a r9aVar2 = (r9a) r9aVar;
        Parcel parcelD = r9aVar2.d();
        int i3 = tq8.a;
        parcelD.writeStrongBinder(e95Var);
        parcelD.writeInt(1);
        int iM = lz9.m(parcelD, 20293);
        lz9.l(parcelD, 1, 4);
        parcelD.writeInt(i2);
        lz9.l(parcelD, 2, 4);
        parcelD.writeInt(0);
        lz9.n(parcelD, iM);
        Parcel parcelE = r9aVar2.e(parcelD, 1);
        IBinder strongBinder = parcelE.readStrongBinder();
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            p9aVar = iInterfaceQueryLocalInterface2 instanceof p9a ? (p9a) iInterfaceQueryLocalInterface2 : new p9a(strongBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner", 2);
        }
        parcelE.recycle();
        return p9aVar;
    }

    @Override // defpackage.rk9
    public final void zzb() {
        p9a p9aVar = this.g;
        if (p9aVar != null) {
            try {
                p9aVar.f(p9aVar.d(), 2);
            } catch (RemoteException e) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e);
            }
            this.g = null;
            this.a = false;
        }
    }
}
