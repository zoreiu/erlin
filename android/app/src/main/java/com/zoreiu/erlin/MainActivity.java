package com.zoreiu.erlin;

import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (bridge == null) return;

                bridge.getWebView().evaluateJavascript(
                    "(function() {" +
                    "const visible = e => !!e && e.getClientRects().length > 0 && getComputedStyle(e).visibility !== 'hidden';" +
                    "const masks = Array.from(document.querySelectorAll('.modal-mask:not(.hidden), .ui-dlg-mask:not(.hidden)')).filter(visible);" +
                    "masks.sort((a, b) => (parseInt(getComputedStyle(a).zIndex, 10) || 0) - (parseInt(getComputedStyle(b).zIndex, 10) || 0));" +
                    "if (masks.length) {" +
                    "const mask = masks[masks.length - 1];" +
                    "const buttons = Array.from(mask.querySelectorAll('button')).filter(visible);" +
                    "const dismiss = buttons.find(b => /取消|关闭|完成|返回|×|✕|✖/.test((b.innerText || '').trim()) || /cancel|close|back/i.test(b.id));" +
                    "if (dismiss) { dismiss.click(); return; }" +
                    "return;" +
                    "}" +
                    "const headers = Array.from(document.querySelectorAll('.app-screen:not(.hidden) .app-header')).filter(visible);" +
                    "const header = headers[headers.length - 1];" +
                    "if (header) {" +
                    "const buttons = Array.from(header.querySelectorAll('button')).filter(visible);" +
                    "const back = buttons.find(b => /返回|后退|完成/.test((b.innerText || '').trim()) || /back/i.test(b.getAttribute('aria-label') || '')) || buttons[0];" +
                    "if (back) { back.click(); return; }" +
                    "}" +
                    "const desktop = document.getElementById('desktop');" +
                    "if (desktop && desktop.classList.contains('hidden') && typeof window.goHome === 'function') window.goHome();" +
                    "})();",
                    null
                );
            }
        });
    }
}
