package defpackage;

import android.content.Context;
import android.media.Image;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jh implements rk9 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    @Override // defpackage.rk9
    public boolean a() throws it4 {
        cd8 jb8Var;
        v6a v6aVar = (v6a) this.c;
        Context context = (Context) this.e;
        if (((ma8) this.d) != null) {
            return false;
        }
        try {
            IBinder iBinderB = gm2.c(context, gm2.b, "com.google.android.gms.vision.dynamite").b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
            int i = gc8.e;
            if (iBinderB == null) {
                jb8Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                jb8Var = iInterfaceQueryLocalInterface instanceof cd8 ? (cd8) iInterfaceQueryLocalInterface : new jb8(iBinderB, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", 2);
            }
            ma8 ma8VarI = ((jb8) jb8Var).i(new e95(context), (d98) this.b);
            this.d = ma8VarI;
            if (ma8VarI == null && !this.a) {
                Log.d("LegacyBarcodeScanner", "Request optional module download.");
                my2[] my2VarArr = pd5.a;
                int i2 = i48.Z;
                Object[] objArr = {"barcode"};
                j69.c(1, objArr);
                pd5.a(context, new h88(1, objArr));
                this.a = true;
                qm8.b(v6aVar, aw9.X);
                throw new it4("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            qm8.b(v6aVar, aw9.V);
            return false;
        } catch (RemoteException e) {
            throw new it4("Failed to create legacy barcode detector.", e);
        } catch (cm2 e2) {
            throw new it4("Failed to load deprecated vision dynamite module.", e2);
        }
    }

    @Override // defpackage.rk9
    public ArrayList b(ew3 ew3Var) throws it4 {
        y1a[] y1aVarArrI;
        if (((ma8) this.d) == null) {
            a();
        }
        ma8 ma8Var = (ma8) this.d;
        if (ma8Var == null) {
            throw new it4("Error initializing the legacy barcode scanner.", 14);
        }
        vd8 vd8Var = new vd8(ew3Var.c, ew3Var.d, 0, v19.a(ew3Var.e), 0L);
        try {
            int i = ew3Var.f;
            if (i == -1) {
                e95 e95Var = new e95(ew3Var.a);
                Parcel parcelD = ma8Var.d();
                int i2 = tq8.a;
                parcelD.writeStrongBinder(e95Var);
                parcelD.writeInt(1);
                vd8Var.writeToParcel(parcelD, 0);
                Parcel parcelE = ma8Var.e(parcelD, 2);
                y1a[] y1aVarArr = (y1a[]) parcelE.createTypedArray(y1a.CREATOR);
                parcelE.recycle();
                y1aVarArrI = y1aVarArr;
            } else if (i == 17) {
                y1aVarArrI = ma8Var.i(new e95(null), vd8Var);
            } else if (i == 35) {
                Image.Plane[] planeArrA = ew3Var.a();
                ni9.e(planeArrA);
                vd8Var.U = planeArrA[0].getRowStride();
                y1aVarArrI = ma8Var.i(new e95(planeArrA[0].getBuffer()), vd8Var);
            } else {
                if (i != 842094169) {
                    throw new it4("Unsupported image format: " + ew3Var.f, 3);
                }
                y1aVarArrI = ma8Var.i(new e95(b5a.b(ew3Var)), vd8Var);
            }
            ArrayList arrayList = new ArrayList();
            for (y1a y1aVar : y1aVarArrI) {
                arrayList.add(new jz(new zw7(15, y1aVar)));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new it4("Failed to detect with legacy barcode detector", e);
        }
    }

    public boolean c(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentD;
        int i6;
        int i7;
        int[] iArr3;
        NestedScrollView nestedScrollView = (NestedScrollView) this.d;
        if (this.a && (viewParentD = d(i5)) != null) {
            if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    i6 = iArr[0];
                    i7 = iArr[1];
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (iArr2 == null) {
                    if (((int[]) this.e) == null) {
                        this.e = new int[2];
                    }
                    int[] iArr4 = (int[]) this.e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParentD instanceof k25) {
                    ((k25) viewParentD).c(nestedScrollView, i, i2, i3, i4, i5, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i3;
                    iArr3[1] = iArr3[1] + i4;
                    if (viewParentD instanceof j25) {
                        ((j25) viewParentD).d(nestedScrollView, i, i2, i3, i4, i5);
                    } else if (i5 == 0) {
                        try {
                            viewParentD.onNestedScroll(nestedScrollView, i, i2, i3, i4);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParentD + " does not implement interface method onNestedScroll", e);
                        }
                    }
                }
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i6;
                    iArr[1] = iArr[1] - i7;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public ViewParent d(int i) {
        if (i == 0) {
            return (ViewParent) this.b;
        }
        if (i != 1) {
            return null;
        }
        return (ViewParent) this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int e(ds1 ds1Var, uc ucVar, boolean z) {
        int i;
        Object[] objArr;
        int i2;
        int i3;
        gk3 gk3Var = (gk3) this.c;
        jk3 jk3Var = (jk3) this.e;
        if (this.a) {
            return 0;
        }
        try {
            this.a = true;
            x8a x8aVarT = ((o83) this.d).t(ds1Var, ucVar);
            wg4 wg4Var = (wg4) x8aVarT.W;
            int iG = wg4Var.g();
            while (true) {
                if (i >= iG) {
                    objArr = true;
                    break;
                }
                lq5 lq5Var = (lq5) wg4Var.h(i);
                i = (lq5Var.d || lq5Var.h) ? 0 : i + 1;
                objArr = false;
                break;
            }
            int iG2 = wg4Var.g();
            for (int i4 = 0; i4 < iG2; i4++) {
                lq5 lq5Var2 = (lq5) wg4Var.h(i4);
                if (objArr != false || ag9.c(lq5Var2)) {
                    ((u64) this.b).A(lq5Var2.c, (jk3) this.e, lq5Var2.i, true);
                    if (!jk3Var.U.i()) {
                        gk3Var.a(lq5Var2.a, jk3Var, ag9.c(lq5Var2));
                        jk3Var.clear();
                    }
                }
            }
            boolean zB = gk3Var.b(x8aVarT, z);
            if (x8aVarT.V) {
                i2 = 0;
                break;
            }
            int iG3 = wg4Var.g();
            int i5 = 0;
            while (true) {
                if (i5 >= iG3) {
                    i2 = 0;
                    break;
                }
                lq5 lq5Var3 = (lq5) wg4Var.h(i5);
                if (!p95.c(ag9.i(lq5Var3, true), 0L) && lq5Var3.c()) {
                    i2 = 1;
                    break;
                }
                i5++;
            }
            int iG4 = wg4Var.g();
            for (int i6 = 0; i6 < iG4; i6++) {
                if (((lq5) wg4Var.h(i6)).c()) {
                    i3 = 1;
                    return (zB ? 1 : 0) | (i2 << 1) | (i3 << 2);
                }
            }
            i3 = 0;
            return (zB ? 1 : 0) | (i2 << 1) | (i3 << 2);
        } finally {
            this.a = false;
        }
    }

    public synchronized void f() {
        try {
            if (this.a) {
                return;
            }
            this.a = true;
            Context context = (Context) this.e;
            if (context != null) {
                ((hh) this.c).b(context);
                context.unregisterComponentCallbacks((ih) this.d);
            }
            ((WeakReference) this.b).clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void g(int i, int i2) {
        if (i < 0.0f) {
            yv3.a("Index should be non-negative (" + i + ")");
        }
        ((gi5) this.b).i(i);
        ((p84) this.e).b(i);
        ((gi5) this.c).i(i2);
    }

    @Override // defpackage.rk9
    public void zzb() {
        ma8 ma8Var = (ma8) this.d;
        if (ma8Var != null) {
            try {
                ma8Var.f(ma8Var.d(), 3);
            } catch (RemoteException e) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e);
            }
            this.d = null;
        }
    }
}
