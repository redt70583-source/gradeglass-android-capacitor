package app.gradeglass.companion;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import org.json.JSONArray;

@CapacitorPlugin(name = "WidgetBridge")
public class WidgetBridgePlugin extends Plugin {
    public static final String PREFS_NAME = "gradeglass_widgets";
    public static final String KEY_SNAPSHOT = "snapshot_json";
    public static final String KEY_PENDING_ACTIONS = "pending_actions_json";
    public static final String KEY_PENDING_DEEPLINK = "pending_deeplink_url";
    public static final String ACTION_WIDGET_UPDATED = "app.gradeglass.companion.WIDGET_SNAPSHOT_UPDATED";

    private SharedPreferences prefs() {
        return getContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    @PluginMethod
    public void pushSnapshot(PluginCall call) {
        String json = call.getString("json", "{}");
        prefs().edit().putString(KEY_SNAPSHOT, json).apply();
        Intent broadcast = new Intent(ACTION_WIDGET_UPDATED);
        broadcast.setPackage(getContext().getPackageName());
        getContext().sendBroadcast(broadcast);
        JSObject ret = new JSObject();
        ret.put("ok", true);
        call.resolve(ret);
    }

    @PluginMethod
    public void drainPendingActions(PluginCall call) {
        SharedPreferences p = prefs();
        String raw = p.getString(KEY_PENDING_ACTIONS, "[]");
        p.edit().putString(KEY_PENDING_ACTIONS, "[]").apply();
        JSArray arr;
        try {
            arr = new JSArray(new JSONArray(raw).toString());
        } catch (Exception e) {
            arr = new JSArray();
        }
        JSObject ret = new JSObject();
        ret.put("actions", arr);
        call.resolve(ret);
    }

    @PluginMethod
    public void getPendingDeepLink(PluginCall call) {
        SharedPreferences p = prefs();
        String url = p.getString(KEY_PENDING_DEEPLINK, "");
        if (url != null && !url.isEmpty()) {
            p.edit().remove(KEY_PENDING_DEEPLINK).apply();
        }
        JSObject ret = new JSObject();
        ret.put("url", url != null ? url : "");
        call.resolve(ret);
    }
}
