package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wf0 {
    public final ix5 a;
    public final he7 b;
    public final zf0 c;
    public final ix5 d;
    public final lc0 e;
    public final Object f;
    public ArrayList g;
    public final LinkedHashMap h;
    public final LinkedHashMap i;
    public final int j;
    public final e06 k;
    public final g77 l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean, int] */
    public wf0(ix5 ix5Var, he7 he7Var, Context context, PackageManager packageManager, zf0 zf0Var, ix5 ix5Var2, hj0 hj0Var, t04 t04Var) {
        ix5Var.getClass();
        he7Var.getClass();
        packageManager.getClass();
        zf0Var.getClass();
        ix5Var2.getClass();
        hj0Var.getClass();
        t04Var.getClass();
        this.a = ix5Var;
        this.b = he7Var;
        this.c = zf0Var;
        this.d = ix5Var2;
        lc0 lc0VarA = l69.a(e69.h(new y37(t04Var), he7Var.f).F(new cr1("Camera2DeviceCache")));
        this.e = lc0VarA;
        this.f = new Object();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        int iHasSystemFeature = packageManager.hasSystemFeature("android.hardware.camera");
        int i = packageManager.hasSystemFeature("android.hardware.camera.front") ? iHasSystemFeature + 1 : iHasSystemFeature;
        this.j = i;
        Log.d("CXCP", "Camera2DeviceCache: Expected minimum camera count = " + i);
        hj0Var.a(fj0.V, new b0(7, this));
        t13 t13VarI = pz9.i(pz9.d(new o(this, null, 24)));
        lz6 lz6Var = new lz6(0L, Long.MAX_VALUE);
        sf sfVarA = b0a.a(t13VarI, 1);
        dq6 dq6VarA = es9.a(1, sfVarA.b, (f90) sfVarA.d);
        this.k = new e06(dq6VarA, t7a.d(lc0VarA, (xq1) sfVarA.e, oz3.d(lz6Var, jq6.a) ? jr1.U : jr1.X, new hf(lz6Var, (t13) sfVarA.c, dq6VarA, es9.a, (rp1) null)));
        this.l = new g77(new o8(12, this));
    }

    public static final void a(wf0 wf0Var, cv5 cv5Var, String str, boolean z) {
        ArrayList arrayList;
        Object obj;
        synchronized (wf0Var.f) {
            arrayList = wf0Var.g;
        }
        int i = 0;
        ArrayList arrayListD = null;
        if (z) {
            if (arrayList != null && !arrayList.isEmpty()) {
                int size = arrayList.size();
                do {
                    if (i >= size) {
                        Log.i("CXCP", "New camera " + str + " detected");
                        arrayListD = wf0Var.d();
                        break;
                    }
                    obj = arrayList.get(i);
                    i++;
                } while (!oz3.d(((ii0) obj).a, str));
            } else {
                Log.i("CXCP", "New camera " + str + " detected");
                arrayListD = wf0Var.d();
                break;
            }
        } else {
            if (z) {
                ev2.m();
                return;
            }
            if (arrayList == null) {
                Log.i("CXCP", "Unavailable camera " + str + " detected");
                arrayListD = wf0Var.d();
                break;
            }
            if (!arrayList.isEmpty()) {
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (oz3.d(((ii0) obj2).a, str)) {
                        Log.i("CXCP", "Unavailable camera " + str + " detected");
                        arrayListD = wf0Var.d();
                        break;
                    }
                }
            }
        }
        if (arrayListD != null && (arrayListD.size() >= wf0Var.j || arrayList == null)) {
            arrayList = arrayListD;
        }
        if (arrayList != null) {
            e(cv5Var, arrayList);
        }
    }

    public static void e(cv5 cv5Var, ArrayList arrayList) {
        Log.d("CXCP", "Emitting camera ID list: " + arrayList);
        if (e58.x(cv5Var, arrayList) instanceof b91) {
            Log.e("CXCP", "Failed to send camera ID list: " + arrayList + '!');
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, sp1 sp1Var) {
        tf0 tf0Var;
        eb2 eb2Var;
        if (sp1Var instanceof tf0) {
            tf0Var = (tf0) sp1Var;
            int i = tf0Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tf0Var.b0 = i - Integer.MIN_VALUE;
            } else {
                tf0Var = new tf0(this, sp1Var);
            }
        } else {
            tf0Var = new tf0(this, sp1Var);
        }
        Object objI = tf0Var.Z;
        hr1 hr1Var = hr1.U;
        int i2 = tf0Var.b0;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(objI);
            if (Build.VERSION.SDK_INT < 35) {
                return null;
            }
            synchronized (this.f) {
                try {
                    LinkedHashMap linkedHashMap = this.h;
                    ii0 ii0Var = new ii0(str);
                    Object objB = linkedHashMap.get(ii0Var);
                    if (objB == null) {
                        objB = t7a.b(this.e, this.b.d, new uf0(str, this, rp1Var, 0), 2);
                        linkedHashMap.put(ii0Var, objB);
                    }
                    eb2Var = (eb2) objB;
                } catch (Throwable th) {
                    throw th;
                }
            }
            tf0Var.X = str;
            tf0Var.Y = eb2Var;
            tf0Var.b0 = 1;
            objI = eb2Var.I(tf0Var);
            if (objI == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            eb2 eb2Var2 = tf0Var.Y;
            String str2 = tf0Var.X;
            fy9.e(objI);
            eb2Var = eb2Var2;
            str = str2;
        }
        t8 t8Var = (t8) objI;
        if (t8Var != null) {
            return t8Var;
        }
        Log.d("CXCP", "Removing null CameraDeviceSetupCompat from cache for " + ((Object) ii0.b(str)));
        synchronized (this.f) {
            this.h.remove(new ii0(str), eb2Var);
        }
        return t8Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, sp1 sp1Var) {
        vf0 vf0Var;
        eb2 eb2Var;
        if (sp1Var instanceof vf0) {
            vf0Var = (vf0) sp1Var;
            int i = vf0Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                vf0Var.b0 = i - Integer.MIN_VALUE;
            } else {
                vf0Var = new vf0(this, sp1Var);
            }
        } else {
            vf0Var = new vf0(this, sp1Var);
        }
        Object objI = vf0Var.Z;
        hr1 hr1Var = hr1.U;
        int i2 = vf0Var.b0;
        rp1 rp1Var = null;
        int i3 = 1;
        if (i2 == 0) {
            fy9.e(objI);
            synchronized (this.f) {
                try {
                    LinkedHashMap linkedHashMap = this.i;
                    ii0 ii0Var = new ii0(str);
                    Object objB = linkedHashMap.get(ii0Var);
                    if (objB == null) {
                        objB = t7a.b(this.e, this.b.d, new uf0(str, this, rp1Var, i3), 2);
                        linkedHashMap.put(ii0Var, objB);
                    }
                    eb2Var = (eb2) objB;
                } catch (Throwable th) {
                    throw th;
                }
            }
            vf0Var.X = str;
            vf0Var.Y = eb2Var;
            vf0Var.b0 = 1;
            objI = eb2Var.I(vf0Var);
            if (objI == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            eb2 eb2Var2 = vf0Var.Y;
            String str2 = vf0Var.X;
            fy9.e(objI);
            eb2Var = eb2Var2;
            str = str2;
        }
        yf0 yf0Var = (yf0) objI;
        if (yf0Var != null) {
            return yf0Var;
        }
        Log.d("CXCP", "Removing null camera2DeviceSetupWrapper from cache for " + ((Object) ii0.b(str)));
        synchronized (this.f) {
            this.i.remove(new ii0(str), eb2Var);
        }
        return yf0Var;
    }

    public final ArrayList d() {
        try {
            String[] cameraIdList = ((CameraManager) this.a.get()).getCameraIdList();
            cameraIdList.getClass();
            ArrayList arrayList = new ArrayList();
            for (String str : cameraIdList) {
                str.getClass();
                ii0.a(str);
                arrayList.add(new ii0(str));
            }
            if (arrayList.size() < this.j) {
                Log.w("CXCP", "Failed to query camera ID list: Invalid list returned: " + arrayList + '.');
                return arrayList;
            }
            synchronized (this.f) {
                this.g = arrayList;
            }
            Log.i("CXCP", "Loaded CameraIdList " + arrayList);
            return arrayList;
        } catch (CameraAccessException e) {
            Log.w("CXCP", "Failed to query CameraManager#getCameraIdList!", e);
            return null;
        } catch (ArrayIndexOutOfBoundsException e2) {
            Log.w("CXCP", "Failed to query CameraManager#getCameraIdList!Unexpected ArrayIndexOutOfBoundsException thrown by framework.", e2);
            return null;
        } catch (NullPointerException e3) {
            Log.w("CXCP", "Failed to query CameraManager#getCameraIdList!Null was returned by framework.", e3);
            return null;
        }
    }
}
