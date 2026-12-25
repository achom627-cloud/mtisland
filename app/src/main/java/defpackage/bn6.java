package defpackage;

import android.content.Context;
import android.util.Base64;
import com.pryshedko.mtisland.model.room.MIRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bn6 {
    public static final fa6 c = new fa6(23);
    public static final List d = qz8.l("ColorCombinationSingle", "ColorCombinationOneDayNight", "ColorCombination", "ColorCombinationPlayer");
    public static final Set e;
    public static final Set f;
    public static final g77 g;
    public static final Set h;
    public static final List i;
    public static final Set j;
    public static final Set k;
    public final Context a;
    public final MIRepository b;

    static {
        ez ezVar = ez.W;
        ez ezVar2 = ez.X;
        ez ezVar3 = ez.Z;
        ez ezVar4 = ez.a0;
        e = bt.K(new ez[]{ezVar, ezVar2, ezVar3, ezVar4});
        f = bt.K(new ez[]{ez.Y, ezVar3, ezVar4});
        g = new g77(new cm6(2));
        h = bt.K(new String[]{"FIRST_START_DATA", "CONFIGURATION_FINISHED", "USER_HAVE_SEEN_REVIEW", "DONATION_SECTION_HIDDEN", "DAY_NIGHT_COLORS_HINT_HIDDEN", "NEW_USER_HINTS", "WAS_CARDS_MIGRATED", "NO_CARDS_COUNT", "GESTURES_MIGRATED", "BRIGHTNESS_MAX_LEVEL", "REDUCE_ANIMATIONS", "NOTIFICATIONS_HEADS_UP_ORIGINAL", "NOTIFICATIONS_HEADS_UP_REPAIRED", "SWIPE_TOP_LONG_PRESS", "PRESS_GESTURE_ID", "PRESS_PACKAGE_NAME", "PRESS_BROADCAST_ACTION", "PRESS_BROADCAST_KEY", "PRESS_BROADCAST_VALUE", "OVERRIDE_DOUBLE_TAP_PRESS", "DOUBLE_TAP_GESTURE_ID", "DOUBLE_TAP_PACKAGE_NAME", "DOUBLE_TAP_BROADCAST_ACTION", "DOUBLE_TAP_BROADCAST_KEY", "DOUBLE_TAP_BROADCAST_VALUE"});
        i = qz8.l("HINT_HIDDEN_", "SELECT_VIEW_MODE_");
        j = wm6.g("DYNAMIC_CARD_ACTION");
        k = bt.K(new String[]{"ICON_SHAPE", "COMBINATION_ID"});
    }

    public bn6(Context context, MIRepository mIRepository) {
        mIRepository.getClass();
        this.a = context;
        this.b = mIRepository;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:43:0x0206  */
    /* JADX WARN: Code duplicated, block: B:47:0x0278 A[LOOP:0: B:45:0x0272->B:47:0x0278, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0278, please report this as an issue */
    public static final Object a(bn6 bn6Var, sp1 sp1Var) {
        zm6 zm6Var;
        n83 n83Var;
        MIRepository mIRepository;
        JSONObject jSONObject;
        int i2;
        Set set;
        fa6 fa6Var;
        Map map;
        JSONObject jSONObject2;
        n83 n83Var2;
        String str;
        List list;
        String str2;
        JSONObject jSONObjectPut;
        JSONObject jSONObject3;
        Map map2;
        Object objK;
        String str3;
        Set set2;
        List list2;
        String str4;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        fa6 fa6Var2;
        JSONObject jSONObjectPut2;
        JSONObject jSONObjectC;
        String str5;
        Object objK2;
        JSONObject jSONObject6;
        n83 n83Var3;
        Map map3;
        JSONObject jSONObject7;
        MIRepository mIRepository2 = bn6Var.b;
        Context context = bn6Var.a;
        if (sp1Var instanceof zm6) {
            zm6Var = (zm6) sp1Var;
            int i3 = zm6Var.i0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zm6Var.i0 = i3 - Integer.MIN_VALUE;
            } else {
                zm6Var = new zm6(bn6Var, sp1Var);
            }
        } else {
            zm6Var = new zm6(bn6Var, sp1Var);
        }
        Object obj = zm6Var.g0;
        int i4 = zm6Var.i0;
        String str6 = "proto";
        fa6 fa6Var3 = c;
        hr1 hr1Var = hr1.U;
        if (i4 == 0) {
            fy9.e(obj);
            n83 n83VarH0 = mIRepository2.e().h0();
            t13 t13VarV = ((ov1) ((zm4) q72.a(context)).U).v();
            zm6Var.X = n83VarH0;
            zm6Var.i0 = 1;
            Object objK3 = pz9.k(t13VarV, zm6Var);
            if (objK3 != hr1Var) {
                n83Var = n83VarH0;
                obj = objK3;
            }
            return hr1Var;
        }
        if (i4 == 1) {
            n83 n83Var4 = zm6Var.X;
            fy9.e(obj);
            n83Var = n83Var4;
        } else {
            if (i4 == 2) {
                fa6Var = zm6Var.f0;
                String str7 = zm6Var.e0;
                jSONObject = zm6Var.d0;
                String str8 = zm6Var.c0;
                JSONObject jSONObject8 = zm6Var.b0;
                set = zm6Var.a0;
                List list3 = zm6Var.Z;
                Map map4 = zm6Var.Y;
                n83 n83Var5 = zm6Var.X;
                fy9.e(obj);
                map = map4;
                jSONObject2 = jSONObject8;
                n83Var2 = n83Var5;
                str = str8;
                list = list3;
                mIRepository = mIRepository2;
                str2 = str7;
                i2 = 2;
                byte[] bArrC = ((z9) obj).c();
                fa6Var.getClass();
                jSONObjectPut = jSONObject2.put(str, jSONObject.put(str2, Base64.encodeToString(bArrC, i2)));
                jSONObject3 = new JSONObject();
                t13 t13VarV2 = q72.b(context).v();
                zm6Var.X = n83Var2;
                map2 = map;
                zm6Var.Y = map2;
                zm6Var.Z = list;
                zm6Var.a0 = set;
                zm6Var.b0 = jSONObjectPut;
                zm6Var.c0 = "events";
                zm6Var.d0 = jSONObject3;
                zm6Var.e0 = "proto";
                zm6Var.f0 = fa6Var3;
                zm6Var.i0 = 3;
                objK = pz9.k(t13VarV2, zm6Var);
                if (objK != hr1Var) {
                    Set set3 = set;
                    str3 = "events";
                    set2 = set3;
                    list2 = list;
                    str4 = "proto";
                    jSONObject4 = jSONObjectPut;
                    obj = objK;
                    jSONObject5 = jSONObject3;
                    fa6Var2 = fa6Var3;
                    byte[] bArrC2 = ((x9) obj).c();
                    fa6Var2.getClass();
                    jSONObjectPut2 = jSONObject4.put(str3, jSONObject5.put(str4, Base64.encodeToString(bArrC2, 2))).put("dynamic_cards", c(list2, n83Var2, set2, true));
                    jSONObjectC = c(list2, n83Var2, set2, false);
                    t13 t13VarV3 = q72.c(context).v();
                    zm6Var.X = n83Var2;
                    zm6Var.Y = map2;
                    zm6Var.Z = null;
                    zm6Var.a0 = null;
                    zm6Var.b0 = jSONObjectPut2;
                    str5 = "gestures";
                    zm6Var.c0 = "gestures";
                    zm6Var.d0 = jSONObjectC;
                    zm6Var.e0 = "proto";
                    zm6Var.f0 = fa6Var3;
                    zm6Var.i0 = 4;
                    objK2 = pz9.k(t13VarV3, zm6Var);
                    if (objK2 != hr1Var) {
                        jSONObject6 = jSONObjectPut2;
                        obj = objK2;
                        n83Var3 = n83Var2;
                        map3 = map2;
                    }
                }
                return hr1Var;
            }
            if (i4 == 3) {
                fa6Var2 = zm6Var.f0;
                str4 = zm6Var.e0;
                JSONObject jSONObject9 = zm6Var.d0;
                String str9 = zm6Var.c0;
                jSONObject4 = zm6Var.b0;
                set2 = zm6Var.a0;
                list2 = zm6Var.Z;
                Map map5 = zm6Var.Y;
                n83 n83Var6 = zm6Var.X;
                fy9.e(obj);
                mIRepository = mIRepository2;
                jSONObject5 = jSONObject9;
                map2 = map5;
                n83Var2 = n83Var6;
                str3 = str9;
                byte[] bArrC3 = ((x9) obj).c();
                fa6Var2.getClass();
                jSONObjectPut2 = jSONObject4.put(str3, jSONObject5.put(str4, Base64.encodeToString(bArrC3, 2))).put("dynamic_cards", c(list2, n83Var2, set2, true));
                jSONObjectC = c(list2, n83Var2, set2, false);
                t13 t13VarV4 = q72.c(context).v();
                zm6Var.X = n83Var2;
                zm6Var.Y = map2;
                zm6Var.Z = null;
                zm6Var.a0 = null;
                zm6Var.b0 = jSONObjectPut2;
                str5 = "gestures";
                zm6Var.c0 = "gestures";
                zm6Var.d0 = jSONObjectC;
                zm6Var.e0 = "proto";
                zm6Var.f0 = fa6Var3;
                zm6Var.i0 = 4;
                objK2 = pz9.k(t13VarV4, zm6Var);
                if (objK2 != hr1Var) {
                    jSONObject6 = jSONObjectPut2;
                    obj = objK2;
                    n83Var3 = n83Var2;
                    map3 = map2;
                }
                return hr1Var;
            }
            if (i4 != 4) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fa6Var3 = zm6Var.f0;
            str6 = zm6Var.e0;
            jSONObjectC = zm6Var.d0;
            str5 = zm6Var.c0;
            jSONObject6 = zm6Var.b0;
            map3 = zm6Var.Y;
            n83Var3 = zm6Var.X;
            fy9.e(obj);
            mIRepository = mIRepository2;
        }
        byte[] bArrC4 = ((v9) obj).c();
        fa6Var3.getClass();
        JSONObject jSONObjectPut3 = jSONObject6.put(str5, jSONObjectC.put(str6, Base64.encodeToString(bArrC4, 2)).put("prefs", d(map3, ez.Y))).put("notifications", new JSONObject().put("prefs", d(map3, ez.Z)).put("notification_apps", new JSONArray((Collection) fa6.c(n83Var3, "SELECT * FROM NotificationApp")))).put("appearance", new JSONObject().put("prefs", d(map3, ez.a0)));
        jSONObject7 = new JSONObject();
        for (String str10 : d) {
            jSONObject7.put(str10, new JSONArray((Collection) fa6.c(n83Var3, "SELECT * FROM " + str10)));
        }
        JSONObject jSONObjectPut4 = new JSONObject().put("format", 1).put("app", context.getPackageName()).put("versionCode", 209).put("dbVersion", mIRepository.e().h0().r()).put("created", System.currentTimeMillis()).put("sections", jSONObjectPut3).put("colors", jSONObject7);
        jSONObjectPut4.getClass();
        return jSONObjectPut4;
        Map mapA = ((dy4) obj).a();
        ArrayList arrayListC = fa6.c(n83Var, "SELECT * FROM CardItem");
        ArrayList arrayList = new ArrayList();
        int size = arrayListC.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayListC.get(i5);
            i5++;
            if (((JSONObject) obj2).optLong("card_is_dynamic") == 1) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
        int size2 = arrayList.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj3 = arrayList.get(i6);
            i6++;
            arrayList2.add(new Long(((JSONObject) obj3).optLong("card_id")));
            mIRepository2 = mIRepository2;
            arrayList = arrayList;
        }
        mIRepository = mIRepository2;
        Set setR0 = df1.r0(arrayList2);
        JSONObject jSONObject10 = new JSONObject();
        jSONObject = new JSONObject();
        t13 t13VarV5 = q72.d(context).v();
        zm6Var.X = n83Var;
        zm6Var.Y = mapA;
        zm6Var.Z = arrayListC;
        zm6Var.a0 = setR0;
        zm6Var.b0 = jSONObject10;
        zm6Var.c0 = "profiles";
        zm6Var.d0 = jSONObject;
        zm6Var.e0 = "proto";
        zm6Var.f0 = fa6Var3;
        i2 = 2;
        zm6Var.i0 = 2;
        Object objK4 = pz9.k(t13VarV5, zm6Var);
        if (objK4 != hr1Var) {
            set = setR0;
            fa6Var = fa6Var3;
            map = mapA;
            jSONObject2 = jSONObject10;
            n83Var2 = n83Var;
            str = "profiles";
            list = arrayListC;
            obj = objK4;
            str2 = "proto";
            byte[] bArrC5 = ((z9) obj).c();
            fa6Var.getClass();
            jSONObjectPut = jSONObject2.put(str, jSONObject.put(str2, Base64.encodeToString(bArrC5, i2)));
            jSONObject3 = new JSONObject();
            t13 t13VarV6 = q72.b(context).v();
            zm6Var.X = n83Var2;
            map2 = map;
            zm6Var.Y = map2;
            zm6Var.Z = list;
            zm6Var.a0 = set;
            zm6Var.b0 = jSONObjectPut;
            zm6Var.c0 = "events";
            zm6Var.d0 = jSONObject3;
            zm6Var.e0 = "proto";
            zm6Var.f0 = fa6Var3;
            zm6Var.i0 = 3;
            objK = pz9.k(t13VarV6, zm6Var);
            if (objK != hr1Var) {
                Set set4 = set;
                str3 = "events";
                set2 = set4;
                list2 = list;
                str4 = "proto";
                jSONObject4 = jSONObjectPut;
                obj = objK;
                jSONObject5 = jSONObject3;
                fa6Var2 = fa6Var3;
                byte[] bArrC6 = ((x9) obj).c();
                fa6Var2.getClass();
                jSONObjectPut2 = jSONObject4.put(str3, jSONObject5.put(str4, Base64.encodeToString(bArrC6, 2))).put("dynamic_cards", c(list2, n83Var2, set2, true));
                jSONObjectC = c(list2, n83Var2, set2, false);
                t13 t13VarV7 = q72.c(context).v();
                zm6Var.X = n83Var2;
                zm6Var.Y = map2;
                zm6Var.Z = null;
                zm6Var.a0 = null;
                zm6Var.b0 = jSONObjectPut2;
                str5 = "gestures";
                zm6Var.c0 = "gestures";
                zm6Var.d0 = jSONObjectC;
                zm6Var.e0 = "proto";
                zm6Var.f0 = fa6Var3;
                zm6Var.i0 = 4;
                objK2 = pz9.k(t13VarV7, zm6Var);
                if (objK2 != hr1Var) {
                    jSONObject6 = jSONObjectPut2;
                    obj = objK2;
                    n83Var3 = n83Var2;
                    map3 = map2;
                    byte[] bArrC7 = ((v9) obj).c();
                    fa6Var3.getClass();
                    JSONObject jSONObjectPut5 = jSONObject6.put(str5, jSONObjectC.put(str6, Base64.encodeToString(bArrC7, 2)).put("prefs", d(map3, ez.Y))).put("notifications", new JSONObject().put("prefs", d(map3, ez.Z)).put("notification_apps", new JSONArray((Collection) fa6.c(n83Var3, "SELECT * FROM NotificationApp")))).put("appearance", new JSONObject().put("prefs", d(map3, ez.a0)));
                    jSONObject7 = new JSONObject();
                    while (r2.hasNext()) {
                        jSONObject7.put(str10, new JSONArray((Collection) fa6.c(n83Var3, "SELECT * FROM " + str10)));
                    }
                    JSONObject jSONObjectPut6 = new JSONObject().put("format", 1).put("app", context.getPackageName()).put("versionCode", 209).put("dbVersion", mIRepository.e().h0().r()).put("created", System.currentTimeMillis()).put("sections", jSONObjectPut5).put("colors", jSONObject7);
                    jSONObjectPut6.getClass();
                    return jSONObjectPut6;
                }
            }
        }
        return hr1Var;
    }

    public static final void b(bn6 bn6Var, n83 n83Var, JSONObject jSONObject, boolean z) throws JSONException, IOException {
        Long l;
        bn6Var.getClass();
        ArrayList arrayListC = fa6.c(n83Var, "SELECT card_id FROM CardItem WHERE card_is_dynamic = " + (z ? 1 : 0));
        ArrayList arrayList = new ArrayList(ye1.r(arrayListC, 10));
        int size = arrayListC.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListC.get(i2);
            i2++;
            arrayList.add(Long.valueOf(((JSONObject) obj).optLong("card_id")));
        }
        if (!arrayList.isEmpty()) {
            String strO = df1.O(arrayList, ",", null, null, null, 62);
            n83Var.m("DELETE FROM Shortcut WHERE card_id IN (" + strO + ")");
            n83Var.m("DELETE FROM UnselectedApp WHERE card_id IN (" + strO + ")");
            StringBuilder sb = new StringBuilder("DELETE FROM CardItem WHERE card_is_dynamic = ");
            sb.append(z ? 1 : 0);
            n83Var.m(sb.toString());
        }
        HashMap map = new HashMap();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cards");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    long jF = fa6.f(n83Var, "CardItem", jSONObjectOptJSONObject, wm6.g("card_id"));
                    if (jF > 0) {
                        map.put(Long.valueOf(jSONObjectOptJSONObject.optLong("card_id")), Long.valueOf(jF));
                    }
                }
            }
        }
        for (ch5 ch5Var : qz8.l(new ch5("Shortcut", "shortcuts"), new ch5("UnselectedApp", "card_apps"))) {
            String str = (String) ch5Var.U;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray((String) ch5Var.V);
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i4 = 0; i4 < length2; i4++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i4);
                    if (jSONObjectOptJSONObject2 != null && (l = (Long) map.get(Long.valueOf(jSONObjectOptJSONObject2.optLong("card_id")))) != null) {
                        jSONObjectOptJSONObject2.put("card_id", l.longValue());
                        fa6.f(n83Var, str, jSONObjectOptJSONObject2, wm6.g("id"));
                    }
                }
            }
        }
    }

    public static final JSONObject c(List list, n83 n83Var, Set set, boolean z) throws JSONException, IOException {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (set.contains(Long.valueOf(((JSONObject) obj).optLong("card_id"))) == z) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList2.add(Long.valueOf(((JSONObject) obj2).optLong("card_id")));
        }
        Set setR0 = df1.r0(arrayList2);
        JSONObject jSONObjectPut = new JSONObject().put("cards", new JSONArray((Collection) arrayList));
        ArrayList arrayListC = fa6.c(n83Var, "SELECT * FROM Shortcut");
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayListC.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = arrayListC.get(i4);
            i4++;
            if (setR0.contains(Long.valueOf(((JSONObject) obj3).optLong("card_id")))) {
                arrayList3.add(obj3);
            }
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("shortcuts", new JSONArray((Collection) arrayList3));
        ArrayList arrayListC2 = fa6.c(n83Var, "SELECT * FROM UnselectedApp");
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayListC2.size();
        while (i2 < size3) {
            Object obj4 = arrayListC2.get(i2);
            i2++;
            if (setR0.contains(Long.valueOf(((JSONObject) obj4).optLong("card_id")))) {
                arrayList4.add(obj4);
            }
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("card_apps", new JSONArray((Collection) arrayList4));
        jSONObjectPut3.getClass();
        return jSONObjectPut3;
    }

    public static JSONObject d(Map map, ez ezVar) throws JSONException {
        JSONObject jSONObjectPut;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            bs5 bs5Var = (bs5) entry.getKey();
            Object value = entry.getValue();
            if (e(bs5Var.a) == ezVar) {
                if (value instanceof Boolean) {
                    jSONObjectPut = new JSONObject().put("t", "b").put("v", ((Boolean) value).booleanValue());
                } else if (value instanceof Integer) {
                    jSONObjectPut = new JSONObject().put("t", "i").put("v", ((Number) value).intValue());
                } else if (value instanceof Long) {
                    jSONObjectPut = new JSONObject().put("t", "l").put("v", ((Number) value).longValue());
                } else if (value instanceof Float) {
                    jSONObjectPut = new JSONObject().put("t", "f").put("v", ((Number) value).floatValue());
                } else if (value instanceof Double) {
                    jSONObjectPut = new JSONObject().put("t", "d").put("v", ((Number) value).doubleValue());
                } else if (value instanceof String) {
                    jSONObjectPut = new JSONObject().put("t", "s").put("v", value);
                } else if (value instanceof Set) {
                    JSONObject jSONObjectPut2 = new JSONObject().put("t", "ss");
                    Iterable iterable = (Iterable) value;
                    ArrayList arrayList = new ArrayList(ye1.r(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(it.next()));
                    }
                    jSONObjectPut = jSONObjectPut2.put("v", new JSONArray((Collection) arrayList));
                } else {
                    jSONObjectPut = null;
                }
                if (jSONObjectPut != null) {
                    jSONObject.put(bs5Var.a, jSONObjectPut);
                }
            }
        }
        return jSONObject;
    }

    public static ez e(String str) {
        if (!((Set) g.getValue()).contains(str) || h.contains(str)) {
            return null;
        }
        List list = i;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (y27.t(str, (String) it.next(), false)) {
                    return null;
                }
            }
        }
        if (j.contains(str)) {
            return ez.Y;
        }
        return (y27.t(str, "NOTIFICATIONS_", false) || k.contains(str)) ? ez.Z : ez.a0;
    }
}
